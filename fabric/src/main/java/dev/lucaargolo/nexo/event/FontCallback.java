package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.gui.font.GlyphRenderTypes;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public final class FontCallback {

    public static final Event<Reload> RELOAD = EventFactory.createArrayBacked(Reload.class, callbacks -> fontManager -> {
        for (Reload callback : callbacks) {
            callback.onReload(fontManager);
        }
    });

    public static final Event<GlyphTypes> GLYPH_TYPES = EventFactory.createArrayBacked(GlyphTypes.class, callbacks -> (fontId, renderTypes) -> {
        GlyphRenderTypes current = renderTypes;
        for (GlyphTypes callback : callbacks) {
            current = callback.onCreate(fontId, current);
        }
        return current;
    });

    private FontCallback() {
    }

    public interface Reload {

        void onReload(@NotNull FontManager fontManager);

    }

    public interface GlyphTypes {

        @NotNull GlyphRenderTypes onCreate(@NotNull ResourceLocation fontId, @NotNull GlyphRenderTypes renderTypes);

    }

}
