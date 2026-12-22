package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.api.util.Location;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.renderer.texture.SpriteContents;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@SideExclusive(Side.CLIENT)
public interface InjectOnAtlasStitchCallback {

    Event<InjectOnAtlasStitchCallback> EVENT = EventFactory.createArrayBacked(InjectOnAtlasStitchCallback.class, callbacks -> (atlas) -> {
        List<SpriteContents> list = new ArrayList<>();
        for (InjectOnAtlasStitchCallback callback : callbacks) {
            list.addAll(callback.onStitch(atlas));
        }
        return list;
    });

    @NotNull List<@NotNull SpriteContents> onStitch(@NotNull Location atlas);

}
