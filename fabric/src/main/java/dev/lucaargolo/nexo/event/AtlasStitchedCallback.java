package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.TextureAtlas;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public interface AtlasStitchedCallback {

    Event<AtlasStitchedCallback> EVENT = EventFactory.createArrayBacked(
            AtlasStitchedCallback.class,
            callbacks -> (atlas, preparations) -> {
                for (AtlasStitchedCallback callback : callbacks) {
                    callback.onStitched(atlas, preparations);
                }
            }
    );

    void onStitched(@NotNull TextureAtlas atlas, @NotNull SpriteLoader.Preparations preparations);

}
