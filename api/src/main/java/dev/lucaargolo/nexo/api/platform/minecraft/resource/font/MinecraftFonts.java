package dev.lucaargolo.nexo.api.platform.minecraft.resource.font;

import dev.lucaargolo.nexo.api.resource.font.FontResource;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftFonts {

    default @Nullable FontResource alt() {
        return null;
    }

    default @Nullable FontResource standard() {
        return null;
    }

    default @Nullable FontResource illageralt() {
        return null;
    }

    default @Nullable FontResource uniform() {
        return null;
    }

}
