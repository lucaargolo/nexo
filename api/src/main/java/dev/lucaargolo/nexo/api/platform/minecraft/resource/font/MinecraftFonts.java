package dev.lucaargolo.nexo.api.platform.minecraft.resource.font;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftFonts {

    default @Nullable Resource<Font> alt() {
        return null;
    }

    default @Nullable Resource<Font> standard() {
        return null;
    }

    default @Nullable Resource<Font> illageralt() {
        return null;
    }

    default @Nullable Resource<Font> uniform() {
        return null;
    }

}
