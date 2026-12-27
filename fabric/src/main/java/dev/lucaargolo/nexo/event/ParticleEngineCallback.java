package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.Camera;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public final class ParticleEngineCallback {

    public static final Event<Create> CREATE = EventFactory.createArrayBacked(Create.class, callbacks -> (particle, x, y, z, xSpeed, ySpeed, zSpeed) -> {
        for (Create callback : callbacks) {
            callback.onCreate(particle, x, y, z, xSpeed, ySpeed, zSpeed);
        }
    });

    public static final Event<Tick> TICK = EventFactory.createArrayBacked(Tick.class, callbacks -> () -> {
        for (Tick callback : callbacks) {
            callback.onTick();
        }
    });

    public static final Event<Clear> CLEAR = EventFactory.createArrayBacked(Clear.class, callbacks -> () -> {
        for (Clear callback : callbacks) {
            callback.onClear();
        }
    });

    public static final Event<Render> RENDER = EventFactory.createArrayBacked(Render.class, callbacks -> (camera, partialTick) -> {
        for (Render callback : callbacks) {
            callback.onRender(camera, partialTick);
        }
    });

    private ParticleEngineCallback() {
    }

    public interface Create {

        void onCreate(
                @NotNull ParticleBase particle,
                double x,
                double y,
                double z,
                double xSpeed,
                double ySpeed,
                double zSpeed
        );

    }

    public interface Tick {

        void onTick();

    }

    public interface Clear {

        void onClear();

    }

    public interface Render {

        void onRender(@NotNull Camera camera, float partialTick);

    }

}
