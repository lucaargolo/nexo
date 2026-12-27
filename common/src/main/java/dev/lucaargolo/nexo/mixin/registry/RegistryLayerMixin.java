package dev.lucaargolo.nexo.mixin.registry;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.RegistryDataLoader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(RegistryDataLoader.class)
public class RegistryLayerMixin {

    @WrapOperation(method = "load(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/core/RegistryAccess;Ljava/util/List;)Lnet/minecraft/core/RegistryAccess$Frozen;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/resources/RegistryDataLoader;load(Lnet/minecraft/resources/RegistryDataLoader$LoadingFunction;Lnet/minecraft/core/RegistryAccess;Ljava/util/List;)Lnet/minecraft/core/RegistryAccess$Frozen;"))
    private static RegistryAccess.Frozen nexo$loadLayer(
            RegistryDataLoader.LoadingFunction loader,
            RegistryAccess parent,
            List<RegistryDataLoader.RegistryData<?>> entries,
            Operation<RegistryAccess.Frozen> original
    ) {
        MinecraftRegistryHandler.ResourceLoadingFunction wrapped = loader::apply;
        return original.call(wrapped, parent, entries);
    }

}
