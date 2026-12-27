package dev.lucaargolo.nexo.mixin.render;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.render.model.NexoBakedModel;
import dev.lucaargolo.nexo.render.model.NexoUnbakedModel;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {

    @Unique
    private static final Key<Key.ModelLight> GUI_LOCATION = Key.create("minecraft", "gui");

    @Inject(
            method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;IIII)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V"
            ),
            locals = LocalCapture.CAPTURE_FAILHARD
    )
    private void nexo$applyCustomItemLight(
            LivingEntity entity,
            Level level,
            ItemStack stack,
            int x,
            int y,
            int seed,
            int guiOffset,
            CallbackInfo ci,
            BakedModel bakedModel,
            boolean flatLight
    ) {
        Vector3f dir = nexo$guiLight(bakedModel);
        if (dir != null) {
            if (dir.lengthSquared() > 1.0E-6F) {
                Vector3f guiDir = new Vector3f(dir.x, -dir.y, dir.z).normalize();
                RenderSystem.setShaderLights(guiDir, new Vector3f());
            } else {
                RenderSystem.setShaderLights(new Vector3f(), new Vector3f());
            }
        }
    }

    @Inject(
            method = "renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;IIII)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/GuiGraphics;flush()V",
                    shift = At.Shift.AFTER
            ),
            locals = LocalCapture.CAPTURE_FAILHARD
    )
    private void nexo$restoreDefaultItemLight(
            LivingEntity entity,
            Level level,
            ItemStack stack,
            int x,
            int y,
            int seed,
            int guiOffset,
            CallbackInfo ci,
            BakedModel bakedModel,
            boolean flatLight
    ) {
        if (nexo$guiLight(bakedModel) != null && !flatLight) {
            Lighting.setupFor3DItems();
        }
    }

    @Unique
    private static @Nullable Vector3f nexo$guiLight(BakedModel bakedModel) {
        if (bakedModel instanceof NexoBakedModel<?, ?> nexoModel) {
            return nexoModel.light(GUI_LOCATION);
        }
        if (bakedModel instanceof NexoUnbakedModel.NexoBuiltInModel builtInModel) {
            return builtInModel.light(GUI_LOCATION);
        }
        return null;
    }

}
