package dev.lucaargolo.nexo.platform.minecraft.resource.font;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.font.MinecraftFonts;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftFontsImpl implements MinecraftFonts {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftFontsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable Resource<Font> alt() {
        return get("font/alt.json");
    }

    @Override
    public @Nullable Resource<Font> standard() {
        return get("font/default.json");
    }

    @Override
    public @Nullable Resource<Font> illageralt() {
        return get("font/illageralt.json");
    }

    @Override
    public @Nullable Resource<Font> uniform() {
        return get("font/uniform.json");
    }

    private @Nullable Resource<Font> get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.FONT, Location.of("minecraft", path));
    }

}
