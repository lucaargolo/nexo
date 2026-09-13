package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.event.WorldDimensionsBakeCallback;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.WorldDimensions;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(WorldDimensions.class)
public class WorldDimensionsMixin {

    @Shadow
    @Final
    private @NotNull Map<@NotNull ResourceKey<@NotNull LevelStem>, @NotNull LevelStem> dimensions;

    @Inject(at = @At("RETURN"), method = "bake")
    private void nexo$indexBakedRegistry(
            @NotNull Registry<@NotNull LevelStem> pStemRegistry,
            @NotNull CallbackInfoReturnable<WorldDimensions.Complete> cir
    ) {
        @NotNull WorldDimensions.Complete complete = cir.getReturnValue();
        @NotNull Registry<@NotNull LevelStem> registry = complete.dimensions();
        WorldDimensionsBakeCallback.EVENT.invoker().onBake(registry, dimensions);
    }

}
