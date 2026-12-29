package dev.lucaargolo.nexo.feature.world.structure;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.util.Orientation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.Optional;

public final class NexoStructure extends Structure {

    private static final Orientation[] ROTATIONS = {Orientation.NORTH, Orientation.EAST, Orientation.SOUTH, Orientation.WEST};

    private final @NotNull NexoMinecraft nexo;
    private final ResourceLocation id;

    public NexoStructure(@NotNull NexoMinecraft nexo, StructureSettings settings, ResourceLocation id) {
        super(settings);
        this.nexo = nexo;
        this.id = id;
    }

    @Override
    public @NotNull StructureType<?> type() {
        return this.nexo.getBuiltinHandler().structureType();
    }

    @Override
    protected @NotNull Optional<GenerationStub> findGenerationPoint(@NotNull GenerationContext context) {
        StructureBase feature = MinecraftStructure.resolve(id);
        if (!feature.worlds().isEmpty()) {
            var worlds = context.registryAccess().registryOrThrow(Registries.LEVEL_STEM);
            boolean matchesWorld = feature.worlds().stream()
                    .anyMatch(world -> worlds.getOptional(NexoMinecraft.rl(world)).filter(stem -> stem.generator() == context.chunkGenerator()).isPresent());
            if (!matchesWorld) {
                return Optional.empty();
            }
        }
        Vector3i size = feature.size();
        int x = context.chunkPos().getMiddleBlockX();
        int z = context.chunkPos().getMiddleBlockZ();
        int min = context.heightAccessor().getMinBuildHeight();
        int max = context.heightAccessor().getMaxBuildHeight();
        int surface = context.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());
        Integer minY = feature.minY();
        if (minY != null) {
            min = Math.max(min, minY);
        }
        Integer maxY = feature.maxY();
        if (maxY != null) {
            max = Math.min(max, maxY);
        }
        if (feature.anchor() == StructureBase.Anchor.UNDERGROUND) {
            max = Math.min(max, surface - 1);
        }
        if (feature.anchor() == StructureBase.Anchor.AIR) {
            min = Math.max(min, surface + 1);
        }
        if (max - min < size.y) {
            return Optional.empty();
        }
        int y = feature.anchor() == StructureBase.Anchor.SURFACE ? surface : min + context.random().nextInt(max - min - size.y + 1);
        if (y < min || y + size.y > max) {
            return Optional.empty();
        }
        BlockPos origin = new BlockPos(x, y, z);
        long seed = context.random().nextLong() ^ id.hashCode();
        Orientation rotation = ROTATIONS[(int) seed & 3];
        return Optional.of(new GenerationStub(origin, builder -> builder.addPiece(new NexoStructurePiece(this.nexo, id, origin, size, rotation, seed))));
    }

    public static @NotNull StructureType<NexoStructure> type(@NotNull NexoMinecraft nexo) {
        MapCodec<NexoStructure> codec = RecordCodecBuilder.mapCodec(instance -> instance.group(
                settingsCodec(instance),
                ResourceLocation.CODEC.fieldOf("definition").forGetter(value -> value.id)
        ).apply(instance, (settings, id) -> new NexoStructure(nexo, settings, id)));
        return () -> codec;
    }

}
