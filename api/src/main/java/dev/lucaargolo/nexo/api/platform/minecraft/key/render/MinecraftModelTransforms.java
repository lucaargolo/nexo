package dev.lucaargolo.nexo.api.platform.minecraft.key.render;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftModelTransforms {

    default @Nullable Key<Key.ModelTransform> none() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> thirdpersonLefthand() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> thirdpersonRighthand() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> firstpersonLefthand() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> firstpersonRighthand() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> head() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> gui() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> ground() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> fixed() {
        return null;
    }

    default @Nullable Key<Key.ModelTransform> onShelf() {
        return null;
    }

}
