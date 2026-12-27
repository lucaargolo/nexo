package dev.lucaargolo.nexo.mixin.test;

import dev.lucaargolo.nexo.MinecraftTestHandler;
import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {

    @Shadow
    @Final
    private Quaternionf rotation;

    @Shadow
    @Final
    private Vector3f forwards;

    @Shadow
    @Final
    private Vector3f up;

    @Shadow
    @Final
    private Vector3f left;

    @Shadow
    protected abstract void setRotation(float yRot, float xRot);

    @Shadow
    protected abstract void setPosition(double x, double y, double z);

    @Shadow
    protected abstract void move(float zoom, float dy, float dx);

    @Inject(method = "setup", at = @At("RETURN"))
    private void nexo$applyTestCamera(
            BlockGetter level,
            Entity entity,
            boolean detached,
            boolean thirdPersonReverse,
            float partialTick,
            CallbackInfo ci
    ) {
        if (!MinecraftTestHandler.hasCameraOverride()) {
            return;
        }
        float yaw = MinecraftTestHandler.cameraYaw();
        float pitch = MinecraftTestHandler.cameraPitch();
        float roll = MinecraftTestHandler.cameraRoll();
        if (detached && thirdPersonReverse) {
            this.setRotation(yaw + 180.0F, -pitch);
        } else {
            this.setRotation(yaw, pitch);
        }
        if (roll != 0.0F) {
            this.rotation.rotateZ((float) Math.toRadians(roll));
            new Vector3f(0.0F, 0.0F, 1.0F).rotate(this.rotation, this.forwards);
            new Vector3f(0.0F, 1.0F, 0.0F).rotate(this.rotation, this.up);
            new Vector3f(1.0F, 0.0F, 0.0F).rotate(this.rotation, this.left);
        }
        this.setPosition(MinecraftTestHandler.cameraX(), MinecraftTestHandler.cameraY(), MinecraftTestHandler.cameraZ());
        if (detached) {
            this.move(-4.0F, 0.0F, 0.0F);
        }
    }

}
