package dev.lucaargolo.nexo.api.feature.world;

import dev.lucaargolo.nexo.api.feature.DataInitializer;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.TickerProvider;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeProvider;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public abstract class WorldBase extends Feature<WorldBase, WorldUnit> implements TickerProvider<WorldUnit>, DataInitializer {

    public WorldBase(@NotNull Feature.Identity<?> identity) {
        super(identity);
    }

    public WorldBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
    }

    @Override
    public final @NotNull Type<WorldBase, WorldUnit> type() {
        return Type.WORLD;
    }

    public int minY() {
        return -64;
    }

    public int maxY() {
        return 320;
    }

    public int seaLevel() {
        return 63;
    }

    public boolean hasSkyLight() {
        return true;
    }

    public boolean hasCeiling() {
        return false;
    }

    public float ambientLight() {
        return 0.0F;
    }

    public @Nullable Long fixedTime() {
        return null;
    }

    public double coordinateScale() {
        return 1.0;
    }

    public @NotNull SkyType skyType() {
        return SkyType.NORMAL;
    }

    public @Nullable BiomeProvider biomeProvider() {
        return null;
    }

    public @NotNull TerrainGenerator terrainGenerator() {
        return TerrainGenerator.voidWorld();
    }

    public enum SkyType {
        NORMAL,
        DARK,
        VOID
    }

}
