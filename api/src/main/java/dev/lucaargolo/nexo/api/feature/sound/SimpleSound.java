package dev.lucaargolo.nexo.api.feature.sound;

import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class SimpleSound extends SoundBase {

    private final @NotNull List<@NotNull Clip> clips;
    private final @NotNull SoundChannel channel;
    private final @Nullable Text subtitle;
    private final @Nullable Float fixedRange;
    private final @NotNull List<@NotNull Tag> tags;

    protected SimpleSound(
            @NotNull Supplier<Role> role,
            @NotNull List<@NotNull Clip> clips,
            @NotNull SoundChannel channel,
            @Nullable Text subtitle,
            @Nullable Float fixedRange,
            @NotNull List<@NotNull Tag> tags
    ) {
        super(role);
        this.clips = List.copyOf(Objects.requireNonNull(clips, "clips"));
        this.channel = Objects.requireNonNull(channel, "channel");
        this.subtitle = subtitle;
        this.fixedRange = fixedRange;
        this.tags = List.copyOf(Objects.requireNonNull(tags, "tags"));
    }

    @Override
    public @NotNull List<@NotNull Clip> clips() {
        return clips;
    }

    @Override
    public @NotNull SoundChannel channel() {
        return channel;
    }

    @Override
    public @Nullable Text subtitle() {
        return subtitle;
    }

    @Override
    public @Nullable Float fixedRange() {
        return fixedRange;
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        return tags;
    }

    public static @NotNull SimpleSound of(@NotNull Location audio) {
        return builder().clip(audio).build();
    }

    public static @NotNull SimpleSound of(@NotNull Location audio, @NotNull SoundChannel channel) {
        return builder().clip(audio).channel(channel).build();
    }

    public static @NotNull SimpleSound silent() {
        return builder().build();
    }

    public static @NotNull Builder builder() {
        return new Builder(() -> null);
    }

    public static @NotNull Builder builder(@NotNull Supplier<Role> role) {
        return new Builder(role);
    }

    public static final class Builder {

        private final @NotNull Supplier<Role> role;
        private final @NotNull List<@NotNull Clip> clips = new ArrayList<>();
        private @NotNull SoundChannel channel = SoundChannel.MASTER;
        private @Nullable Text subtitle;
        private @Nullable Float fixedRange;
        private final @NotNull List<@NotNull Tag> tags = new ArrayList<>();

        private Builder(@NotNull Supplier<Role> role) {
            this.role = Objects.requireNonNull(role, "role");
        }

        public @NotNull Builder channel(@NotNull SoundChannel channel) {
            this.channel = Objects.requireNonNull(channel, "channel");
            return this;
        }

        public @NotNull Builder subtitle(@Nullable Text subtitle) {
            this.subtitle = subtitle;
            return this;
        }

        public @NotNull Builder fixedRange(@Nullable Float fixedRange) {
            if (fixedRange != null && fixedRange <= 0.0F) {
                throw new IllegalArgumentException("fixedRange must be positive: " + fixedRange);
            }
            this.fixedRange = fixedRange;
            return this;
        }

        public @NotNull Builder clip(@NotNull Clip clip) {
            this.clips.add(Objects.requireNonNull(clip, "clip"));
            return this;
        }

        public @NotNull Builder clip(@NotNull Location audio) {
            return clip(Clip.of(audio));
        }

        public @NotNull Builder clip(@NotNull Location audio, float volume, float pitch) {
            return clip(Clip.of(audio, volume, pitch));
        }

        public @NotNull Builder clip(@NotNull Location audio, float volume, float pitch, int weight) {
            return clip(Clip.of(audio, volume, pitch, weight));
        }

        public @NotNull Builder streaming(@NotNull Location audio) {
            return clip(Clip.streaming(audio));
        }

        public @NotNull Builder tag(@NotNull Tag tag) {
            this.tags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull SimpleSound build() {
            return new SimpleSound(role, clips, channel, subtitle, fixedRange, tags);
        }

    }

}
