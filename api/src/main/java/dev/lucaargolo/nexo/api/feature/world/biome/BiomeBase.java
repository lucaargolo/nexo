package dev.lucaargolo.nexo.api.feature.world.biome;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.world.biome.BiomeUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public abstract class BiomeBase extends Feature<BiomeBase, BiomeUnit> {

    public BiomeBase() {

    }

    public BiomeBase(@NotNull Supplier<Role> role) {
        super(role);
    }

    @Override
    public final @NotNull Type<BiomeBase, BiomeUnit> type() {
        return Type.BIOME;
    }

    public float temperature() {
        return 10.0F;
    }

    public float humidity() {
        return 0.5F;
    }

    public @NotNull Precipitation precipitation() {
        if (humidity() <= 0.0F) {
            return Precipitation.NONE;
        }
        return temperature() < 0.0F ? Precipitation.SNOW : Precipitation.RAIN;
    }

    public int fogColor() {
        return 0xC0D8FF;
    }

    public int waterColor() {
        return 0x3F76E4;
    }

    public int waterFogColor() {
        return 0x050533;
    }

    public int skyColor() {
        return 0x78A7FF;
    }

    public @Nullable Integer foliageColor() {
        return null;
    }

    public @Nullable Integer grassColor() {
        return null;
    }

    public @Nullable SoundBase ambientSound() {
        return null;
    }

    public @Nullable BlockBase surface() {
        return null;
    }

    public @Nullable BlockBase subsurface() {
        return null;
    }

    public int surfaceDepth() {
        return 3;
    }

    public @NotNull List<@NotNull Spawn> spawns() {
        return List.of();
    }

    public @NotNull List<@NotNull Placement> placements() {
        return List.of();
    }

    public enum Precipitation {
        NONE,
        RAIN,
        SNOW
    }

    public sealed interface Placement {

        @NotNull Location world();

        record Replace(@NotNull Location world, @NotNull Location targetBiome, double proportion) implements Placement {

            public Replace {
                if (!(proportion > 0 && proportion <= 1)) {
                    throw new IllegalArgumentException("Expected a proportion in (0, 1]");
                }
            }

        }

        record Climate(
                @NotNull Location world,
                float temperature,
                float humidity,
                float elevation,
                float ruggedness,
                float depth
        ) implements Placement {

            public Climate(@NotNull Location world, float temperature, float humidity) {
                this(world, temperature, humidity, 0.0F, 0.0F, 0.0F);
            }

        }

    }

    public record Spawn(
            @NotNull Location entity,
            @NotNull Category category,
            int weight,
            int minCount,
            int maxCount
    ) {

        public Spawn {
            Objects.requireNonNull(entity, "entity");
            Objects.requireNonNull(category, "category");
            if (weight < 1) {
                throw new IllegalArgumentException("Spawn weight must be positive");
            }
            if (minCount < 1 || maxCount < minCount) {
                throw new IllegalArgumentException("Invalid spawn group count range");
            }
        }

        public enum Category {
            CREATURE,
            MONSTER,
            AMBIENT,
            WATER,
            MISC
        }

    }

}
