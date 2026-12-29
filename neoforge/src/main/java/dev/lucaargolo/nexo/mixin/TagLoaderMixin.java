package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.event.TagBuildEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagLoader;
import net.neoforged.neoforge.common.NeoForge;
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
        TagBuildEvent.Before event = new TagBuildEvent.Before(this.directory, builders);
        NeoForge.EVENT_BUS.post(event);
        this.nexo$pendingRemovals = event.pendingRemovals();
    }

    @Inject(method = "build(Ljava/util/Map;)Ljava/util/Map;", at = @At("RETURN"), cancellable = true)
    private void nexo$afterBuild(Map<ResourceLocation, List<TagLoader.EntryWithSource>> builders, CallbackInfoReturnable<Map<ResourceLocation, Collection<T>>> cir) {
        Object removals = this.nexo$pendingRemovals;
        this.nexo$pendingRemovals = null;
        Map<ResourceLocation, Collection<Object>> built = Nexo.<Map<ResourceLocation, Collection<Object>>>type(Map.class).cast(cir.getReturnValue());
        TagBuildEvent.After event = new TagBuildEvent.After(this.directory, built, removals);
        NeoForge.EVENT_BUS.post(event);
        if (event.built() != built) {
            cir.setReturnValue(Nexo.<Map<ResourceLocation, Collection<T>>>type(Map.class).cast(event.built()));
        }
    }

}
