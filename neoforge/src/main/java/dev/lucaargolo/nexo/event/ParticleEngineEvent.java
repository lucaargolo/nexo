package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public final class ParticleEngineEvent {

    private ParticleEngineEvent() {
    }

    public static final class Create extends Event {

        private final @NotNull ParticleBase particle;
        private final double x;
        private final double y;
        private final double z;
        private final double xSpeed;
        private final double ySpeed;
        private final double zSpeed;

        public Create(
                @NotNull ParticleBase particle,
                double x,
                double y,
                double z,
                double xSpeed,
                double ySpeed,
                double zSpeed
        ) {
            this.particle = particle;
            this.x = x;
            this.y = y;
            this.z = z;
            this.xSpeed = xSpeed;
            this.ySpeed = ySpeed;
            this.zSpeed = zSpeed;
        }

        public @NotNull ParticleBase particle() {
            return this.particle;
        }

        public double x() {
            return this.x;
        }

        public double y() {
            return this.y;
        }

        public double z() {
            return this.z;
        }

        public double xSpeed() {
            return this.xSpeed;
        }

        public double ySpeed() {
            return this.ySpeed;
        }

        public double zSpeed() {
            return this.zSpeed;
        }

    }

    public static final class Tick extends Event {

        public Tick() {
        }

    }

    public static final class Clear extends Event {

        public Clear() {
        }

    }

}
