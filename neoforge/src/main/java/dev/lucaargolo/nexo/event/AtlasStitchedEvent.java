package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public class AtlasStitchedEvent extends Event implements IModBusEvent {

    private final @NotNull TextureAtlas atlas;
    private final @NotNull SpriteLoader.Preparations preparations;

    public AtlasStitchedEvent(@NotNull TextureAtlas atlas, @NotNull SpriteLoader.Preparations preparations) {
        this.atlas = atlas;
        this.preparations = preparations;
    }

    public @NotNull TextureAtlas atlas() {
        return atlas;
    }

    public @NotNull SpriteLoader.Preparations preparations() {
        return preparations;
    }

}
