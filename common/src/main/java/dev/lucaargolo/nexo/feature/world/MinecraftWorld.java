package dev.lucaargolo.nexo.feature.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.world.biome.NexoBiomeSource;

import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
import java.util.Map;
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
        int height = world.maxY() - world.minY();
        if (world.minY() % 16 != 0 || height % 16 != 0 || height < 16 || height > 4064 || world.minY() < -2032 || world.maxY() > 2032) {
            throw new IllegalArgumentException("World " + world.location() + " requires 16-aligned bounds within [-2032, 2032]");
        }
        ResourceLocation effects = switch (world.skyType()) {
            case NORMAL -> BuiltinDimensionTypes.OVERWORLD_EFFECTS;
            case DARK -> BuiltinDimensionTypes.NETHER_EFFECTS;
            case VOID -> BuiltinDimensionTypes.END_EFFECTS;
        };
        OptionalLong fixedTime = world.fixedTime() != null ? OptionalLong.of(world.fixedTime()) : OptionalLong.empty();
        return new DimensionType(
                fixedTime,
                world.hasSkyLight(),
                world.hasCeiling(),
                false,
                true,
                world.coordinateScale(),
                true,
                false,
                world.minY(),
                height,
                height,
                BlockTags.INFINIBURN_OVERWORLD,
                effects,
                world.ambientLight(),
                new DimensionType.MonsterSettings(false, true, UniformInt.of(0, 7), 0)
        );
    }

    public static LevelStem craftStem(NexoMinecraft nexo, WorldBase world) {
        ResourceLocation id = NexoMinecraft.rl(world.location());
        ResourceKey<DimensionType> key = ResourceKey.create(Registries.DIMENSION_TYPE, id);
        Holder<DimensionType> type = nexo.getRegistryHandler().getDynamicFeature(key);
        NexoBiomeSource source = new NexoBiomeSource(id, nexo.getRegistryHandler().lookup(Registries.BIOME));
        return new LevelStem(type, new NexoChunkGenerator(source));
    }

}
