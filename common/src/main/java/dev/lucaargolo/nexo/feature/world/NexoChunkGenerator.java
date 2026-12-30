package dev.lucaargolo.nexo.feature.world;

import com.mojang.serialization.MapCodec;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.world.TerrainGenerator;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.world.biome.NexoBiomeSource;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class NexoChunkGenerator extends ChunkGenerator {

    private static final BlockState AIR = Blocks.AIR.defaultBlockState();

    private final NexoBiomeSource source;
    private final WorldBase world;
    private final TerrainGenerator terrain;
    private final ThreadLocal<Column> columnCache = ThreadLocal.withInitial(Column::new);
    private volatile long seed;

    public NexoChunkGenerator(NexoBiomeSource source) {
        super(source);
        this.source = source;
        this.world = source.world();
        this.terrain = world.terrainGenerator();
    }

    @Override
    public @NotNull ChunkGeneratorStructureState createState(@NotNull HolderLookup<StructureSet> structures, @NotNull RandomState random, long seed) {
        this.seed = seed;
        this.source.bindSeed(seed);
        return super.createState(structures, random, seed);
    }

    @Override
    public int getGenDepth() {
        return world.maxY() - world.minY();
    }

    @Override
    public int getSeaLevel() {
        return world.seaLevel();
    }

    @Override
    public int getMinY() {
        return world.minY();
    }

    @Override
    public void applyCarvers(
            @NotNull WorldGenRegion level,
            long seed,
            @NotNull RandomState random,
            @NotNull BiomeManager manager,
            @NotNull StructureManager structures,
            @NotNull ChunkAccess chunk,
            @NotNull GenerationStep.Carving step
    ) {}

    @Override
    public void buildSurface(@NotNull WorldGenRegion level, @NotNull StructureManager structures, @NotNull RandomState random, @NotNull ChunkAccess chunk) {}

    @Override
    public void spawnOriginalMobs(@NotNull WorldGenRegion level) {}

    @Override
    public @NotNull CompletableFuture<ChunkAccess> fillFromNoise(
            @NotNull Blender blender,
            @NotNull RandomState random,
            @NotNull StructureManager structures,
            @NotNull ChunkAccess chunk
    ) {
        return CompletableFuture.supplyAsync(() -> fillChunk(chunk), Util.backgroundExecutor());
    }

    @Override
    public int getBaseHeight(int x, int z, @NotNull Heightmap.Types type, @NotNull LevelHeightAccessor level, @NotNull RandomState random) {
        Column column = columnCache.get();
        column.generate(x, z);
        for (int i = column.maxWritten; i >= column.minWritten; i--) {
            if (type.isOpaque().test(column.states[i])) {
                return getMinY() + i + 1;
            }
        }
        return getMinY();
    }

    @Override
    public @NotNull NoiseColumn getBaseColumn(int x, int z, @NotNull LevelHeightAccessor level, @NotNull RandomState random) {
        Column column = columnCache.get();
        column.generate(x, z);
        return new NoiseColumn(getMinY(), Arrays.copyOf(column.states, column.states.length));
    }

    @Override
    public void addDebugScreenInfo(List<String> info, @NotNull RandomState random, @NotNull BlockPos pos) {
        info.add("Nexo: " + world.location());
    }

    @Override
    protected @NotNull MapCodec<NexoChunkGenerator> codec() {
        return this.source.nexo().getBuiltinHandler().chunkGeneratorCodec();
    }

    private ChunkAccess fillChunk(ChunkAccess chunk) {
        Column column = columnCache.get();
        Heightmap floor = chunk.getOrCreateHeightmapUnprimed(Heightmap.Types.OCEAN_FLOOR_WG);
        Heightmap surface = chunk.getOrCreateHeightmapUnprimed(Heightmap.Types.WORLD_SURFACE_WG);
        int minY = getMinY();
        int minX = chunk.getPos().getMinBlockX();
        int minZ = chunk.getPos().getMinBlockZ();
        LevelChunkSection[] sections = chunk.getSections();
        boolean[] acquired = new boolean[sections.length];
        try {
            for (int x = 0; x < 16; x++) {
                int wx = minX + x;
                for (int z = 0; z < 16; z++) {
                    int wz = minZ + z;
                    column.generate(wx, wz);
                    if (column.minWritten > column.maxWritten) {
                        continue;
                    }
                    int startSection = column.minWritten >> 4;
                    int endSection = column.maxWritten >> 4;
                    for (int s = startSection; s <= endSection; s++) {
                        LevelChunkSection section = sections[s];
                        if (!acquired[s]) {
                            section.acquire();
                            acquired[s] = true;
                        }
                        int baseIdx = s << 4;
                        int from = Math.max(column.minWritten, baseIdx);
                        int to = Math.min(column.maxWritten, baseIdx + 15);
                        for (int i = from; i <= to; i++) {
                            BlockState state = column.states[i];
                            if (state == AIR || state.isAir()) {
                                continue;
                            }
                            int y = minY + i;
                            section.setBlockState(x, i & 15, z, state, false);
                            floor.update(x, y, z, state);
                            surface.update(x, y, z, state);
                        }
                    }
                }
            }
        } finally {
            for (int s = 0; s < sections.length; s++) {
                if (acquired[s]) {
                    sections[s].release();
                }
            }
        }
        return chunk;
    }

    public static @NotNull MapCodec<NexoChunkGenerator> codec(@NotNull MapCodec<NexoBiomeSource> biomeCodec) {
        return biomeCodec.xmap(NexoChunkGenerator::new, generator -> generator.source);
    }

    private final class Column implements TerrainGenerator.ColumnWriter {

        private final BlockState[] states = new BlockState[getGenDepth()];
        private final Map<BlockBase, BlockState> blockStates = new IdentityHashMap<>();
        private final Map<FluidBase, BlockState> fluidStates = new IdentityHashMap<>();
        private BlockBase lastBlock;
        private BlockState lastBlockState;
        private FluidBase lastFluid;
        private BlockState lastFluidState;
        private int minWritten;
        private int maxWritten = -1;

        Column() {
            Arrays.fill(states, AIR);
        }

        @Override
        public int minY() {
            return world.minY();
        }

        @Override
        public int maxY() {
            return world.maxY();
        }

        @Override
        public int seaLevel() {
            return world.seaLevel();
        }

        @Override
        public boolean isSolid(int y) {
            int index = y - minY();
            if (index < minWritten || index > maxWritten) {
                return false;
            }
            BlockState state = states[index];
            return state != AIR && !state.isAir() && state.getFluidState().isEmpty();
        }

        @Override
        public void clear(int y) {
            int index = y - minY();
            if (index >= minWritten && index <= maxWritten) {
                states[index] = AIR;
            }
        }

        @Override
        public void setBlock(int y, @NotNull Feature.Identity<? extends BlockBase> block) {
            BlockBase resolved = block.orElse(null);
            if (resolved == null) {
                return;
            }
            int index = y - minY();
            if (index >= 0 && index < states.length) {
                states[index] = resolveBlock(resolved);
                if (index < minWritten) {
                    minWritten = index;
                }
                if (index > maxWritten) {
                    maxWritten = index;
                }
            }
        }

        @Override
        public void setFluid(int y, @NotNull Feature.Identity<? extends FluidBase> fluid) {
            FluidBase resolved = fluid.orElse(null);
            if (resolved == null) {
                return;
            }
            int index = y - minY();
            if (index >= 0 && index < states.length) {
                states[index] = resolveFluid(resolved);
                if (index < minWritten) {
                    minWritten = index;
                }
                if (index > maxWritten) {
                    maxWritten = index;
                }
            }
        }

        @Override
        public void fill(int from, int to, @NotNull Feature.Identity<? extends BlockBase> block) {
            BlockBase resolved = block.orElse(null);
            if (resolved == null) {
                return;
            }
            int start = Math.max(0, from - minY());
            int end = Math.min(states.length, to - minY());
            if (start < end) {
                Arrays.fill(states, start, end, resolveBlock(resolved));
                if (start < minWritten) {
                    minWritten = start;
                }
                if (end - 1 > maxWritten) {
                    maxWritten = end - 1;
                }
            }
        }

        @Override
        public void fillFluid(int from, int to, @NotNull Feature.Identity<? extends FluidBase> fluid) {
            FluidBase resolved = fluid.orElse(null);
            if (resolved == null) {
                return;
            }
            int start = Math.max(0, from - minY());
            int end = Math.min(states.length, to - minY());
            if (start < end) {
                Arrays.fill(states, start, end, resolveFluid(resolved));
                if (start < minWritten) {
                    minWritten = start;
                }
                if (end - 1 > maxWritten) {
                    maxWritten = end - 1;
                }
            }
        }

        void generate(int x, int z) {
            if (minWritten <= maxWritten) {
                Arrays.fill(states, minWritten, maxWritten + 1, AIR);
            }
            minWritten = states.length;
            maxWritten = -1;
            terrain.generateColumn(x, z, this, source.biomeAt(x, seaLevel(), z), seed);
        }

        private BlockState resolveBlock(BlockBase block) {
            if (block == lastBlock) {
                return lastBlockState;
            }
            BlockState state = blockStates.get(block);
            if (state == null) {
                state = MinecraftFeature.BLOCK.convert(block).defaultBlockState();
                blockStates.put(block, state);
            }
            lastBlock = block;
            lastBlockState = state;
            return state;
        }

        private BlockState resolveFluid(FluidBase fluid) {
            if (fluid == lastFluid) {
                return lastFluidState;
            }
            BlockState state = fluidStates.get(fluid);
            if (state == null) {
                state = MinecraftFeature.FLUID.convert(fluid).defaultFluidState().createLegacyBlock();
                fluidStates.put(fluid, state);
            }
            lastFluid = fluid;
            lastFluidState = state;
            return state;
        }

    }

}
