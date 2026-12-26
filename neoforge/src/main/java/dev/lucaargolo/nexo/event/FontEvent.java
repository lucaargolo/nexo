package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.gui.font.GlyphRenderTypes;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;

@SideExclusive(Side.CLIENT)
public final class FontEvent {

    private FontEvent() {
    }

    public static final class Reload extends Event {

        private final @NotNull FontManager fontManager;

        public Reload(@NotNull FontManager fontManager) {
            this.fontManager = fontManager;
        }

        public @NotNull FontManager fontManager() {
            return this.fontManager;
        }

    }

    public static final class GlyphTypes extends Event {

        private final @NotNull ResourceLocation fontId;
        private @NotNull GlyphRenderTypes renderTypes;

        public GlyphTypes(@NotNull ResourceLocation fontId, @NotNull GlyphRenderTypes renderTypes) {
            this.fontId = fontId;
            this.renderTypes = renderTypes;
        }

        public @NotNull ResourceLocation fontId() {
            return this.fontId;
        }

        public @NotNull GlyphRenderTypes renderTypes() {
            return this.renderTypes;
        }

        public void renderTypes(@NotNull GlyphRenderTypes renderTypes) {
            this.renderTypes = renderTypes;
        }

    }

}
