package dev.lucaargolo.nexo.mixin.test;

import dev.lucaargolo.nexo.MinecraftTestHandler;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.GraphicsStatus;
import net.minecraft.client.NarratorStatus;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.tutorial.TutorialSteps;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Options.class)
public abstract class OptionsMixin {

    @Shadow
    public boolean pauseOnLostFocus;

    @Shadow
    public boolean onboardAccessibility;

    @Shadow
    public boolean skipMultiplayerWarning;

    @Shadow
    public boolean joinedFirstServer;

    @Shadow
    public TutorialSteps tutorialStep;

    @Shadow
    public int overrideWidth;

    @Shadow
    public int overrideHeight;

    @Shadow
    public abstract OptionInstance<Boolean> enableVsync();

    @Shadow
    public abstract OptionInstance<Boolean> fullscreen();

    @Shadow
    public abstract OptionInstance<NarratorStatus> narrator();

    @Shadow
    public abstract OptionInstance<Integer> renderDistance();

    @Shadow
    public abstract OptionInstance<Integer> simulationDistance();

    @Shadow
    public abstract OptionInstance<Integer> framerateLimit();

    @Shadow
    public abstract OptionInstance<Integer> fov();

    @Shadow
    public abstract OptionInstance<Integer> guiScale();

    @Shadow
    public abstract OptionInstance<CloudStatus> cloudStatus();

    @Shadow
    public abstract OptionInstance<GraphicsStatus> graphicsMode();

    @Shadow
    public abstract OptionInstance<Boolean> ambientOcclusion();

    @Shadow
    public abstract OptionInstance<Boolean> entityShadows();

    @Shadow
    public abstract OptionInstance<Boolean> bobView();

    @Shadow
    public abstract OptionInstance<Double> fovEffectScale();

    @Shadow
    public abstract OptionInstance<Double> screenEffectScale();

    @Shadow
    public abstract OptionInstance<Double> darknessEffectScale();

    @Shadow
    public abstract OptionInstance<Double> glintStrength();

    @Shadow
    public abstract OptionInstance<Integer> mipmapLevels();

    @Inject(method = "load", at = @At("RETURN"))
    private void nexo$configureHeadlessOptions(CallbackInfo ci) {
        this.pauseOnLostFocus = false;
        this.onboardAccessibility = false;
        this.skipMultiplayerWarning = true;
        this.joinedFirstServer = true;
        this.tutorialStep = TutorialSteps.NONE;
        this.overrideWidth = MinecraftTestHandler.configuredWidth();
        this.overrideHeight = MinecraftTestHandler.configuredHeight();
        this.enableVsync().set(false);
        this.fullscreen().set(false);
        this.narrator().set(NarratorStatus.OFF);
        this.renderDistance().set(8);
        this.simulationDistance().set(8);
        this.framerateLimit().set(260);
        this.fov().set(70);
        this.guiScale().set(2);
        this.cloudStatus().set(CloudStatus.OFF);
        this.graphicsMode().set(GraphicsStatus.FANCY);
        this.ambientOcclusion().set(false);
        this.entityShadows().set(false);
        this.bobView().set(false);
        this.fovEffectScale().set(0.0);
        this.screenEffectScale().set(0.0);
        this.darknessEffectScale().set(0.0);
        this.glintStrength().set(0.0);
        this.mipmapLevels().set(0);
    }

}
