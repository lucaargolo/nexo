package dev.lucaargolo.nexo.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.event.DynamicRegistrySetupEvent;
import dev.lucaargolo.nexo.util.DynamicRegistryViewImpl;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.NeoForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

@Mixin(RegistryDataLoader.class)
public class RegistryDataLoaderMixin {

    @Inject(
            method = "load(Lnet/minecraft/resources/RegistryDataLoader$LoadingFunction;Lnet/minecraft/core/RegistryAccess;Ljava/util/List;)Lnet/minecraft/core/RegistryAccess$Frozen;",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/List;forEach(Ljava/util/function/Consumer;)V",
                    ordinal = 0
            )
    )
    private static void nexo$registerDynamicFeatures(
            RegistryDataLoader.LoadingFunction loadingFunction,
            RegistryAccess registryAccess,
            List<RegistryDataLoader.RegistryData<?>> registryData,
            CallbackInfoReturnable<RegistryAccess.Frozen> cir,
            @Local(ordinal = 1) List<RegistryDataLoader.Loader<?>> loaders
    ) {
        if (!(loadingFunction instanceof MinecraftRegistryHandler.ResourceLoadingFunction)) {
            return;
        }

        Map<ResourceKey<? extends Registry<?>>, Registry<?>> registries = new IdentityHashMap<>(loaders.size());

        for (RegistryDataLoader.Loader<?> entry : loaders) {
            registries.put(entry.registry().key(), entry.registry());
        }

        NeoForge.EVENT_BUS.post(new DynamicRegistrySetupEvent(new DynamicRegistryViewImpl(registries), registryAccess));
    }

}
