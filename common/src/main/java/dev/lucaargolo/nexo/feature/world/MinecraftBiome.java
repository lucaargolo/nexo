package dev.lucaargolo.nexo.feature.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.world.BiomeBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class MinecraftBiome extends BiomeBase {

    private MinecraftBiome(@NotNull NexoMinecraft nexo, @NotNull Holder<Biome> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.BIOME, holder));
        this.identify(nexo, new MinecraftFeature.Identity<>(nexo.getRegistryHandler(), holder));
    }

    @Override
    public @NotNull List<@NotNull Tag> tags() {
        return identity(this).holder().tags().map(key -> new Tag(NexoMinecraft.id(key.location()))).toList();
    }

    public static BiomeBase register(NexoMinecraft nexo, BiomeBase biome) {
        ResourceLocation id = NexoMinecraft.rl(biome.location());
        nexo.getRegistryHandler().registerDynamicFeature(Registries.BIOME, id, MinecraftFeature.BIOME.craft(nexo, biome));
        return biome;
    }

    public static BiomeBase index(NexoMinecraft nexo, Holder<Biome> holder) {
        return new MinecraftBiome(nexo, holder);
    }

    public static Biome craft(NexoMinecraft nexo, BiomeBase biome) {
        return new Biome.BiomeBuilder()
                .temperature(0.0f)
                .downfall(0.0f)
                .specialEffects(new BiomeSpecialEffects.Builder()
                        .fogColor(0x0)
                        .waterColor(0x0)
                        .waterFogColor(0x0)
                        .skyColor(0x0)
                        .build()
                )
                .mobSpawnSettings(MobSpawnSettings.EMPTY)
                .generationSettings(BiomeGenerationSettings.EMPTY)
                .build();
    }

    private static @NotNull MinecraftFeature.Identity<Biome> identity(@NotNull BiomeBase biome) {
        if (!(biome.identity() instanceof MinecraftFeature.Identity<?> identity)) {
            throw new IllegalStateException("Biome " + biome.location() + " does not have a Minecraft biome identity");
        }
        Class<MinecraftFeature.Identity<Biome>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
