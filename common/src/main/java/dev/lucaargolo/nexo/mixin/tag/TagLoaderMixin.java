package dev.lucaargolo.nexo.mixin.tag;

import dev.lucaargolo.nexo.MinecraftTagHandler;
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
    private void nexo$beforeBuild(Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders, CallbackInfoReturnable<Map<ResourceLocation, Collection<T>>> cir) {
        MinecraftTagHandler handler = MinecraftTagHandler.active();
        if (handler != null) {
            this.nexo$pendingRemovals = handler.beforeTagLoaderBuild(this.directory, builders);
        }
    }

    @Inject(method = "build(Ljava/util/Map;)Ljava/util/Map;", at = @At("RETURN"), cancellable = true)
    private void nexo$afterBuild(Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders, CallbackInfoReturnable<Map<ResourceLocation, Collection<T>>> cir) {
        MinecraftTagHandler handler = MinecraftTagHandler.active();
        Object removals = this.nexo$pendingRemovals;
        this.nexo$pendingRemovals = null;
        if (handler != null) {
            Map<ResourceLocation, Collection<T>> result = handler.afterTagLoaderBuild(this.directory, cir.getReturnValue(), removals);
            if (result != cir.getReturnValue()) {
                cir.setReturnValue(result);
            }
        }
    }

}
