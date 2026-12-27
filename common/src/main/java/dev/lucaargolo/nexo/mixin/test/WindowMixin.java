package dev.lucaargolo.nexo.mixin.test;

import com.mojang.blaze3d.platform.DisplayData;
import com.mojang.blaze3d.platform.ScreenManager;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.WindowEventHandler;
import dev.lucaargolo.nexo.MinecraftTestHandler;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Window.class)
public abstract class WindowMixin {

    @Shadow
    @Final
    private long window;

    @Shadow
    private boolean fullscreen;

    @Shadow
    private boolean vsync;

    @Shadow
    private int width;

    @Shadow
    private int height;

    @Shadow
    private int framebufferWidth;

    @Shadow
    private int framebufferHeight;

    @Inject(method = "<init>", at = @At(value = "INVOKE", target = "Lorg/lwjgl/glfw/GLFW;glfwCreateWindow(IILjava/lang/CharSequence;JJ)J", remap = false), require = 0)
    private void nexo$hideHeadlessWindow(
            WindowEventHandler eventHandler,
            ScreenManager screenManager,
            DisplayData displayData,
            String preferredFullscreenVideoMode,
            String title,
            CallbackInfo ci
    ) {
        this.fullscreen = false;
        this.vsync = false;
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_FOCUSED, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_FOCUS_ON_SHOW, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_RESIZABLE, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_COCOA_RETINA_FRAMEBUFFER, GLFW.GLFW_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_SCALE_TO_MONITOR, GLFW.GLFW_FALSE);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void nexo$ensureHeadlessWindowHidden(
            WindowEventHandler eventHandler,
            ScreenManager screenManager,
            DisplayData displayData,
            String preferredFullscreenVideoMode,
            String title,
            CallbackInfo ci
    ) {
        if (this.window != 0L) {
            this.fullscreen = false;
            this.vsync = false;
            this.width = MinecraftTestHandler.targetWidth();
            this.height = MinecraftTestHandler.targetHeight();
            this.framebufferWidth = this.width;
            this.framebufferHeight = this.height;
            GLFW.glfwHideWindow(this.window);
        }
    }

    @Inject(method = "refreshFramebufferSize", at = @At("RETURN"))
    private void nexo$forceExactFramebufferSize(CallbackInfo ci) {
        this.width = MinecraftTestHandler.targetWidth();
        this.height = MinecraftTestHandler.targetHeight();
        this.framebufferWidth = this.width;
        this.framebufferHeight = this.height;
    }

    @Inject(method = "onFramebufferResize", at = @At("HEAD"), cancellable = true)
    private void nexo$lockFramebufferResize(long window, int width, int height, CallbackInfo ci) {
        int targetWidth = MinecraftTestHandler.targetWidth();
        int targetHeight = MinecraftTestHandler.targetHeight();
        if (width != targetWidth || height != targetHeight) {
            this.width = targetWidth;
            this.height = targetHeight;
            this.framebufferWidth = targetWidth;
            this.framebufferHeight = targetHeight;
            ci.cancel();
        }
    }

    @Inject(method = "onResize", at = @At("HEAD"), cancellable = true)
    private void nexo$lockWindowResize(long window, int width, int height, CallbackInfo ci) {
        this.width = MinecraftTestHandler.targetWidth();
        this.height = MinecraftTestHandler.targetHeight();
        ci.cancel();
    }

    @Inject(method = "calculateScale", at = @At("HEAD"), cancellable = true)
    private void nexo$lockGuiScale(int guiScale, boolean forceUnicode, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(Math.max(1, guiScale));
    }

}
