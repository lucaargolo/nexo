package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.api.util.Location;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@SideExclusive(Side.CLIENT)
public class InjectOnAtlasStitchEvent extends Event implements IModBusEvent {

    private final @NotNull List<@NotNull SpriteContents> injected = new ArrayList<>();

    private final @NotNull Location atlas;

    public InjectOnAtlasStitchEvent(@NotNull Location atlas) {
        this.atlas = atlas;
    }

    public @NotNull List<@NotNull SpriteContents> injected() {
        return injected;
    }

    public @NotNull Location atlas() {
        return atlas;
    }

}
