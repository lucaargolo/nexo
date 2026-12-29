package dev.lucaargolo.nexo.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftSpawnCategories;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftSpawnCategoriesImpl implements MinecraftSpawnCategories {

    private final @NotNull Key<Key.SpawnCategory> monster;
    private final @NotNull Key<Key.SpawnCategory> creature;
    private final @NotNull Key<Key.SpawnCategory> ambient;
    private final @NotNull Key<Key.SpawnCategory> axolotls;
    private final @NotNull Key<Key.SpawnCategory> undergroundWaterCreature;
    private final @NotNull Key<Key.SpawnCategory> waterCreature;
    private final @NotNull Key<Key.SpawnCategory> waterAmbient;
    private final @NotNull Key<Key.SpawnCategory> misc;

    public MinecraftSpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
        this.monster = nexo.createKey("minecraft", "monster");
        this.creature = nexo.createKey("minecraft", "creature");
        this.ambient = nexo.createKey("minecraft", "ambient");
        this.axolotls = nexo.createKey("minecraft", "axolotls");
        this.undergroundWaterCreature = nexo.createKey("minecraft", "underground_water_creature");
        this.waterCreature = nexo.createKey("minecraft", "water_creature");
        this.waterAmbient = nexo.createKey("minecraft", "water_ambient");
        this.misc = nexo.createKey("minecraft", "misc");
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> monster() {
        return this.monster;
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> creature() {
        return this.creature;
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> ambient() {
        return this.ambient;
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> axolotls() {
        return this.axolotls;
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> undergroundWaterCreature() {
        return this.undergroundWaterCreature;
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> waterCreature() {
        return this.waterCreature;
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> waterAmbient() {
        return this.waterAmbient;
    }

    @Override
    public @NotNull Key<Key.SpawnCategory> misc() {
        return this.misc;
    }

}
