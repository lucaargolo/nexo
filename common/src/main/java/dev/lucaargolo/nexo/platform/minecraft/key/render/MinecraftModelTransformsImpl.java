package dev.lucaargolo.nexo.platform.minecraft.key.render;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftModelTransforms;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftModelTransformsImpl implements MinecraftModelTransforms {

    private final @NotNull Key<Key.ModelTransform> none;
    private final @NotNull Key<Key.ModelTransform> thirdpersonLefthand;
    private final @NotNull Key<Key.ModelTransform> thirdpersonRighthand;
    private final @NotNull Key<Key.ModelTransform> firstpersonLefthand;
    private final @NotNull Key<Key.ModelTransform> firstpersonRighthand;
    private final @NotNull Key<Key.ModelTransform> head;
    private final @NotNull Key<Key.ModelTransform> gui;
    private final @NotNull Key<Key.ModelTransform> ground;
    private final @NotNull Key<Key.ModelTransform> fixed;

    public MinecraftModelTransformsImpl(@NotNull NexoMinecraft nexo) {
        this.none = nexo.createKey("minecraft", "none");
        this.thirdpersonLefthand = nexo.createKey("minecraft", "thirdperson_lefthand");
        this.thirdpersonRighthand = nexo.createKey("minecraft", "thirdperson_righthand");
        this.firstpersonLefthand = nexo.createKey("minecraft", "firstperson_lefthand");
        this.firstpersonRighthand = nexo.createKey("minecraft", "firstperson_righthand");
        this.head = nexo.createKey("minecraft", "head");
        this.gui = nexo.createKey("minecraft", "gui");
        this.ground = nexo.createKey("minecraft", "ground");
        this.fixed = nexo.createKey("minecraft", "fixed");
    }

    @Override
    public @NotNull Key<Key.ModelTransform> none() {
        return this.none;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> thirdpersonLefthand() {
        return this.thirdpersonLefthand;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> thirdpersonRighthand() {
        return this.thirdpersonRighthand;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> firstpersonLefthand() {
        return this.firstpersonLefthand;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> firstpersonRighthand() {
        return this.firstpersonRighthand;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> head() {
        return this.head;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> gui() {
        return this.gui;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> ground() {
        return this.ground;
    }

    @Override
    public @NotNull Key<Key.ModelTransform> fixed() {
        return this.fixed;
    }

}
