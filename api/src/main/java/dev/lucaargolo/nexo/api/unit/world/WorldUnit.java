package dev.lucaargolo.nexo.api.unit.world;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.Universe;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.api.util.Raycast;
import dev.lucaargolo.nexo.api.util.math.Box;
import dev.lucaargolo.nexo.api.util.math.Shape;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.random.RandomGenerator;

@ApiStatus.NonExtendable
public abstract class WorldUnit extends Unit<WorldBase> implements SideProvider, DataProvider<WorldUnit>, PacketReceiver {

    @ApiStatus.Internal
    protected WorldUnit(@NotNull Nexo.Platform platform, @NotNull WorldBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @NotNull Universe universe();

    public abstract @NotNull Collection<@NotNull EntityUnit> players();

    public abstract @Nullable BiomeBase getBiome(@NotNull Vector3i pos);

    public abstract @Nullable Vector3i findBiome(@NotNull Feature.Identity<? extends BiomeBase> biome, @NotNull Vector3i origin, int radius);

    public abstract @Nullable Vector3i findStructure(@NotNull Feature.Identity<? extends StructureBase> structure, @NotNull Vector3i origin, int radius);

    public abstract @NotNull Collection<@NotNull StructureUnit> structures(@NotNull Vector3i min, @NotNull Vector3i max);

    public @NotNull Collection<@NotNull StructureUnit> structures(@NotNull Vector3i pos) {
        return structures(pos, pos);
    }

    public abstract @Nullable DecorationUnit getDecoration(@NotNull Vector3i pos);

    public abstract @NotNull Collection<@NotNull DecorationUnit> decorations(@NotNull Vector3i min, @NotNull Vector3i max);

    public abstract boolean place(@NotNull Feature.Identity<? extends DecorationBase> decoration, @NotNull Vector3i origin, @NotNull RandomGenerator random);

    public abstract int surfaceY(int x, int z);

    public abstract int minY();

    public abstract int maxY();

    public abstract long seed();

    public abstract @Nullable BlockUnit getBlock(@NotNull Vector3i pos);

    public abstract boolean setBlock(@NotNull Vector3i pos, @NotNull BlockUnit block);

    public abstract @Nullable FluidUnit getFluid(@NotNull Vector3i pos);

    public abstract boolean setFluid(@NotNull Vector3i pos, @Nullable FluidUnit fluid);

    public abstract @NotNull Light light(@NotNull Key<Key.LightLayer> layer, @NotNull Vector3i pos);

    public abstract @NotNull Light light(@NotNull Vector3i pos);

    public abstract float signal(@NotNull Key<Key.Signal> type, @NotNull Vector3i pos, @Nullable Orientation side);

    public float signal(@NotNull Key<Key.Signal> type, @NotNull Vector3i pos) {
        return this.signal(type, pos, null);
    }

    public abstract boolean collides(@NotNull Box box, @Nullable EntityUnit ignored);

    public boolean collides(@NotNull Box box) {
        return this.collides(box, null);
    }

    public boolean collides(@NotNull Shape shape, @Nullable EntityUnit ignored) {
        for (Box box : shape.boxes()) {
            if (this.collides(box, ignored)) {
                return true;
            }
        }
        return false;
    }

    public boolean collides(@NotNull Shape shape) {
        return this.collides(shape, null);
    }

    public abstract @Nullable Raycast.Hit raycast(
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter,
            @NotNull Feature.Type<?, ?> @NotNull ... types
    );

    public @Nullable Raycast.Hit raycast(@NotNull Vector3d start, @NotNull Vector3d end, @NotNull Feature.Type<?, ?> @NotNull ... types) {
        return raycast(start, end, unit -> true, types);
    }

    public abstract @NotNull Collection<@NotNull RecipeBase> recipes();

    public abstract @NotNull Collection<@NotNull RecipeBase> recipes(@NotNull Feature.Tag tag);

    public abstract @NotNull Collection<@NotNull RecipeBase> recipes(@NotNull Class<? extends Role> role);

    public abstract @NotNull Optional<@NotNull RecipeUnit> findRecipe(@NotNull Feature.Tag tag, @NotNull VaultProvider vaults);

    public abstract @NotNull List<@NotNull RecipeUnit> findRecipes(@NotNull Feature.Tag tag, @NotNull VaultProvider vaults);

    public abstract @NotNull Optional<@NotNull RecipeUnit> findRecipe(@NotNull Class<? extends Role> role, @NotNull VaultProvider vaults);

    public abstract @NotNull List<@NotNull RecipeUnit> findRecipes(@NotNull Class<? extends Role> role, @NotNull VaultProvider vaults);

    public abstract @NotNull Collection<@NotNull LootBase> loots();

    public abstract @NotNull Collection<@NotNull LootBase> loots(@NotNull Feature.Tag tag);

    public abstract @NotNull Collection<@NotNull LootBase> loots(@NotNull Class<? extends Role> role);

    public abstract @NotNull Optional<@NotNull LootBase> loot(@NotNull Location location);

    public abstract @Nullable LootUnit loot(@NotNull Feature.Identity<? extends LootBase> loot, @NotNull VaultProvider vaults, @Nullable Role role);

    public @Nullable LootUnit loot(@NotNull Feature.Identity<? extends LootBase> loot, @NotNull VaultProvider vaults) {
        LootBase resolved = loot.orElse(null);
        return resolved != null ? this.loot(loot, vaults, resolved.role()) : null;
    }

    public abstract @Nullable SoundUnit playSound(
            @Nullable EntityUnit except,
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @NotNull Vector3d pos,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    );

    public @Nullable SoundUnit playSound(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @NotNull Vector3d pos,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch
    ) {
        return playSound(null, sound, pos, channel, volume, pitch, false);
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, @NotNull Vector3d pos, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(null, sound, pos, resolved.channel(), volume, pitch, false) : null;
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, @NotNull Vector3d pos) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(null, sound, pos, resolved.channel(), 1.0F, 1.0F, false) : null;
    }

    public @Nullable SoundUnit playSound(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @NotNull Vector3i pos,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch
    ) {
        return playSound(null, sound, new Vector3d(pos.x + 0.5, pos.y + 0.5, pos.z + 0.5), channel, volume, pitch, false);
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, @NotNull Vector3i pos, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(sound, pos, resolved.channel(), volume, pitch) : null;
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, @NotNull Vector3i pos) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(sound, pos, resolved.channel(), 1.0F, 1.0F) : null;
    }

    public abstract @Nullable ParticleUnit spawnParticle(
            @Nullable EntityUnit except,
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    );

    public @Nullable ParticleUnit spawnParticle(
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force
    ) {
        return spawnParticle(null, particle, pos, velocity, count, spread, force, null);
    }

    public @Nullable ParticleUnit spawnParticle(
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread
    ) {
        return spawnParticle(null, particle, pos, velocity, count, spread, false, null);
    }

    public @Nullable ParticleUnit spawnParticle(@NotNull Feature.Identity<? extends ParticleBase> particle, @NotNull Vector3d pos, @NotNull Vector3d velocity) {
        return spawnParticle(null, particle, pos, velocity, 1, new Vector3d(), false, null);
    }

    public @Nullable ParticleUnit spawnParticle(@NotNull Feature.Identity<? extends ParticleBase> particle, @NotNull Vector3d pos) {
        return spawnParticle(null, particle, pos, new Vector3d(), 1, new Vector3d(), false, null);
    }

    public @Nullable ParticleUnit spawnParticle(@NotNull Feature.Identity<? extends ParticleBase> particle, @NotNull Vector3i pos) {
        return spawnParticle(null, particle, new Vector3d(pos.x + 0.5, pos.y + 0.5, pos.z + 0.5), new Vector3d(), 1, new Vector3d(), false, null);
    }

    public abstract @Nullable EmitterUnit spawnEmitter(
            @Nullable EntityUnit except,
            @NotNull Feature.Identity<? extends EmitterBase> emitter,
            @NotNull Vector3d pos,
            boolean force
    );

    public @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, @NotNull Vector3d pos) {
        return spawnEmitter(null, emitter, pos, false);
    }

    public @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, @NotNull Vector3i pos) {
        return spawnEmitter(null, emitter, new Vector3d(pos.x + 0.5, pos.y + 0.5, pos.z + 0.5), false);
    }

}
