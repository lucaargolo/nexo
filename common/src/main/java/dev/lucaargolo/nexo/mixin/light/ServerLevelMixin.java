package dev.lucaargolo.nexo.mixin.light;

import dev.lucaargolo.nexo.mixed.ExtendedLightMixed;
import dev.lucaargolo.nexo.util.ExtendedLightTracker;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin implements ExtendedLightMixed {

    @Unique
    private final @NotNull ExtendedLightTracker nexo$lightTracker = new ExtendedLightTracker();

    @Override
    public @NotNull ExtendedLightTracker nexo$lightTracker() {
        return this.nexo$lightTracker;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void nexo$tickExtendedLights(BooleanSupplier hasTimeLeft, CallbackInfo ci) {
        this.nexo$lightTracker.tickDirty(ServerLevel.class.cast(this));
    }

}
