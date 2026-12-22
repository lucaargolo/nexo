package dev.lucaargolo.nexo.api.role.recipe;

import dev.lucaargolo.nexo.api.role.Role;
import org.jetbrains.annotations.NotNull;

public record SmeltingRole(int duration, int progress) implements Role {

    public SmeltingRole {
        if (duration < 0) {
            throw new IllegalArgumentException("Smelting duration must not be negative: " + duration);
        }
        if (progress < 0) {
            throw new IllegalArgumentException("Smelting progress must not be negative: " + progress);
        }
    }

    public SmeltingRole(int duration) {
        this(duration, 0);
    }

    public @NotNull SmeltingRole withProgress(int progress) {
        return new SmeltingRole(this.duration, progress);
    }

    public float fraction() {
        if (this.duration == 0) {
            return 1.0F;
        }
        return Math.min(1.0F, (float) this.progress / (float) this.duration);
    }

    public boolean isComplete() {
        return this.progress >= this.duration;
    }

}
