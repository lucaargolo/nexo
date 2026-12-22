package dev.lucaargolo.nexo.feature.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorSettings;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.concurrent.ConcurrentHashMap;

public class MinecraftWorld extends WorldBase {

    private static final Map<Location, WorldBase> CLIENT_WORLDS = new ConcurrentHashMap<>();

    private MinecraftWorld(@NotNull NexoMinecraft nexo, @NotNull Holder<LevelStem> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.WORLD, holder));
        MinecraftFeature.WORLD.identifyMinecraft(nexo, this, holder);
    }

    private MinecraftWorld(@NotNull NexoMinecraft nexo, @NotNull Location location) {
        super(() -> null);
        MinecraftFeature.WORLD.identify(nexo, this, location, true);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

    @Override
    public @NotNull List<@NotNull Tag> tags() {
        Holder<LevelStem> holder = identity(this).holder();
        return holder == null ? List.of() : holder.tags().map(key -> new Tag(NexoMinecraft.id(key.location()))).toList();
    }

    public static WorldBase register(NexoMinecraft nexo, WorldBase world) {
        ResourceLocation id = NexoMinecraft.rl(world.location());
        nexo.getRegistryHandler().registerDynamicFeature(Registries.DIMENSION_TYPE, id, MinecraftFeature.WORLD.craft(nexo, DimensionType.class, world));
        nexo.getRegistryHandler().registerDynamicFeature(Registries.LEVEL_STEM, id, MinecraftFeature.WORLD.craft(nexo, world));
        return world;
    }

    public static WorldBase index(NexoMinecraft nexo, Holder<LevelStem> holder) {
        return new MinecraftWorld(nexo, holder);
    }

    public static void syncClient(@NotNull NexoMinecraft nexo, @NotNull Collection<ResourceKey<Level>> levels) {
        clearClient();
        for (ResourceKey<Level> key : levels) {
            Location location = NexoMinecraft.id(key.location());
            if (MinecraftFeature.WORLD.lookup(location) == null) {
                MinecraftWorld world = new MinecraftWorld(nexo, location);
                if (MinecraftFeature.WORLD.index(world) == world) {
                    CLIENT_WORLDS.put(location, world);
                }
            }
        }
    }

    public static void clearClient() {
        CLIENT_WORLDS.forEach(MinecraftFeature.WORLD::unindex);
        CLIENT_WORLDS.clear();
    }

    public static DimensionType craftType(NexoMinecraft nexo, WorldBase world) {
        return new DimensionType(
                OptionalLong.empty(),
                true,
                false,
                false,
                true,
                1.0,
                true,
                false,
                -64,
                384,
                384,
                BlockTags.INFINIBURN_OVERWORLD,
                BuiltinDimensionTypes.OVERWORLD_EFFECTS,
                0.0F,
                new DimensionType.MonsterSettings(false, true, UniformInt.of(0, 7), 0)
        );
    }

    public static LevelStem craftStem(NexoMinecraft nexo, WorldBase world) {
        ResourceLocation id = NexoMinecraft.rl(world.location());
        ResourceKey<DimensionType> key = ResourceKey.create(Registries.DIMENSION_TYPE, id);
        Holder<DimensionType> type = nexo.getRegistryHandler().getDynamicFeature(key);
        Holder<Biome> biomeHolder = nexo.getRegistryHandler().getDynamicFeature(Biomes.THE_VOID);
        FlatLevelGeneratorSettings settings = new FlatLevelGeneratorSettings(Optional.empty(), biomeHolder, List.of());
        FlatLevelSource source = new FlatLevelSource(settings);
        return new LevelStem(type, source);
    }

    private static @NotNull MinecraftFeature.Identity<LevelStem> identity(@NotNull WorldBase world) {
        if (!(world.identity() instanceof MinecraftFeature.Identity<?> identity)) {
            throw new IllegalStateException("World " + world.location() + " does not have a valid world identity");
        }
        Class<MinecraftFeature.Identity<LevelStem>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
