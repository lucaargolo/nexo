package dev.lucaargolo.nexo.feature.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorSettings;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;

public class MinecraftWorld extends WorldBase {

    private MinecraftWorld(@NotNull NexoMinecraft nexo, @NotNull Holder<LevelStem> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.WORLD, holder));
        this.identify(nexo, new MinecraftFeature.Identity<>(nexo.getRegistryHandler(), holder));
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

    @Override
    public @NotNull List<@NotNull Tag> tags() {
        return identity(this).holder().tags().map(key -> new Tag(NexoMinecraft.id(key.location()))).toList();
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
            throw new IllegalStateException("World " + world.location() + " does not have a Minecraft world identity");
        }
        Class<MinecraftFeature.Identity<LevelStem>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
