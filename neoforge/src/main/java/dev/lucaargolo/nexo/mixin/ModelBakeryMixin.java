package dev.lucaargolo.nexo.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lucaargolo.nexo.event.ModelLoadingQueryEvent;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.fml.ModLoader;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(ModelBakery.class)
public abstract class ModelBakeryMixin {

    @Unique
    private @Nullable ModelLoadingQueryEvent nexo$modelQuery;

    @Accessor("unbakedCache")
    abstract Map<ResourceLocation, UnbakedModel> getUnbakedCache();

    @Inject(method = "getModel", at = @At("HEAD"), cancellable = true)
    private void nexo$injectCustomModel(ResourceLocation id, CallbackInfoReturnable<UnbakedModel> cir) {
        UnbakedModel custom = nexo$resolveCustomModel(id);
        if (custom != null) {
            getUnbakedCache().put(id, custom);
            cir.setReturnValue(custom);
            cir.cancel();
        }
    }

    @WrapOperation(
            method = "registerModelAndLoadDependencies",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/resources/model/ModelBakery;registerModel(Lnet/minecraft/client/resources/model/ModelResourceLocation;Lnet/minecraft/client/resources/model/UnbakedModel;)V"
            )
    )
    private void nexo$replaceBlockStateModel(ModelBakery instance, ModelResourceLocation mrl, UnbakedModel model, Operation<Void> original) {
        UnbakedModel customModel = nexo$resolveCustomModel(mrl.id());
        if (customModel != null) {
            original.call(instance, mrl, customModel);
        } else {
            original.call(instance, mrl, model);
        }
    }

    @Unique
    private @Nullable UnbakedModel nexo$resolveCustomModel(ResourceLocation id) {
        ModelLoadingQueryEvent query = this.nexo$modelQuery;
        if (query == null) {
            query = ModLoader.postEventWithReturn(new ModelLoadingQueryEvent());
            this.nexo$modelQuery = query;
        }
        return query.resolve(id);
    }

}
