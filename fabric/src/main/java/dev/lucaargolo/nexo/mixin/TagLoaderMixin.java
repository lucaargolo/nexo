package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.event.TagBuildCallback;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagLoader;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Mixin(TagLoader.class)
public abstract class TagLoaderMixin<T> {

    @Shadow
    @Final
    private String directory;

    @Unique
    private @Nullable Object nexo$pendingRemovals;

    @Inject(method = "build(Ljava/util/Map;)Ljava/util/Map;", at = @At("HEAD"))
    private void nexo$beforeBuild(
            Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders,
            CallbackInfoReturnable<Map<ResourceLocation, Collection<T>>> cir
    ) {
        this.nexo$pendingRemovals = TagBuildCallback.BEFORE.invoker().beforeBuild(this.directory, builders);
    }

    @SuppressWarnings("unchecked")
    @Inject(method = "build(Ljava/util/Map;)Ljava/util/Map;", at = @At("RETURN"), cancellable = true)
    private void nexo$afterBuild(
            Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders,
            CallbackInfoReturnable<Map<ResourceLocation, Collection<T>>> cir
    ) {
        Object removals = this.nexo$pendingRemovals;
        this.nexo$pendingRemovals = null;
        Map<ResourceLocation, Collection<Object>> built = (Map<ResourceLocation, Collection<Object>>) (Map<?, ?>) cir.getReturnValue();
        Map<ResourceLocation, Collection<Object>> result = TagBuildCallback.AFTER.invoker().afterBuild(this.directory, built, removals);
        if (result != built) {
            cir.setReturnValue((Map<ResourceLocation, Collection<T>>) (Map<?, ?>) result);
        }
    }

}
