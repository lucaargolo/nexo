package dev.lucaargolo.nexo.mixin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public final class NexoMixinPlugin implements IMixinConfigPlugin {

    private static final String TEST_MIXIN_PACKAGE = "dev.lucaargolo.nexo.mixin.test.";

    @Override
    public void onLoad(@NotNull String mixinPackage) {
    }

    @Override
    public @Nullable String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(@NotNull String targetClassName, @NotNull String mixinClassName) {
        if (mixinClassName.startsWith(TEST_MIXIN_PACKAGE)) {
            String value = System.getProperty("nexo.test");
            return value != null && !value.isBlank() && !"false".equalsIgnoreCase(value.trim());
        }
        return true;
    }

    @Override
    public void acceptTargets(@NotNull Set<String> myTargets, @NotNull Set<String> otherTargets) {
    }

    @Override
    public @Nullable List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(
            @NotNull String targetClassName,
            @NotNull ClassNode targetClass,
            @NotNull String mixinClassName,
            @NotNull IMixinInfo mixinInfo
    ) {
    }

    @Override
    public void postApply(
            @NotNull String targetClassName,
            @NotNull ClassNode targetClass,
            @NotNull String mixinClassName,
            @NotNull IMixinInfo mixinInfo
    ) {
    }

}
