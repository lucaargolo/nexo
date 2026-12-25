package dev.lucaargolo.nexo.api.unit.entity;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.Universe;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

@ApiStatus.NonExtendable
public abstract class EntityUnit extends Unit<EntityBase> implements SideProvider, DataProvider<EntityUnit>, VaultProvider, PacketReceiver {

    @ApiStatus.Internal
    protected EntityUnit(@NotNull Nexo nexo, @NotNull EntityBase feature, @Nullable Role role) {
        super(nexo, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public @Nullable Universe universe() {
        WorldUnit world = this.world();
        return world != null ? world.universe() : null;
    }

    public abstract @NotNull Vector3d position();

    public abstract boolean crouching();

    public abstract boolean infiniteResources();

    public abstract void sendMessage(@NotNull Text message, boolean overlay);

    public void sendMessage(@NotNull Text message) {
        this.sendMessage(message, false);
    }

    public abstract boolean teleport(@NotNull WorldUnit world, @NotNull Vector3d position);

    public abstract @Nullable SoundUnit playSound(@NotNull SoundBase sound, @NotNull SoundChannel channel, float volume, float pitch, boolean looping);

    public @Nullable SoundUnit playSound(@NotNull SoundBase sound, @NotNull SoundChannel channel, float volume, float pitch) {
        return playSound(sound, channel, volume, pitch, false);
    }

    public @Nullable SoundUnit playSound(@NotNull SoundBase sound, float volume, float pitch) {
        return playSound(sound, sound.channel(), volume, pitch, false);
    }

    public @Nullable SoundUnit playSound(@NotNull SoundBase sound) {
        return playSound(sound, sound.channel(), 1.0F, 1.0F, false);
    }

    public @Nullable SoundUnit sendSound(@NotNull SoundBase sound, @NotNull SoundChannel channel, float volume, float pitch, boolean looping) {
        return nexo.playSound(this, sound, channel, volume, pitch, looping);
    }

    public @Nullable SoundUnit sendSound(@NotNull SoundBase sound, float volume, float pitch) {
        return sendSound(sound, sound.channel(), volume, pitch, false);
    }

    public @Nullable SoundUnit sendSound(@NotNull SoundBase sound) {
        return sendSound(sound, sound.channel(), 1.0F, 1.0F, false);
    }

    public abstract @Nullable EmitterUnit spawnEmitter(@NotNull EmitterBase emitter, boolean force);

    public @Nullable EmitterUnit spawnEmitter(@NotNull EmitterBase emitter) {
        return spawnEmitter(emitter, false);
    }

}
