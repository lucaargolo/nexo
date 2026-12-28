package dev.lucaargolo.nexo.api.platform.minecraft.resource.shader;

import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftShaders {

    default @Nullable ShaderResource animateSprite() {
        return null;
    }

    default @Nullable ShaderResource animateSpriteBlit() {
        return null;
    }

    default @Nullable ShaderResource animateSpriteInterpolate() {
        return null;
    }

    default @Nullable ShaderResource blitClouds() {
        return null;
    }

    default @Nullable ShaderResource blitDepthBounds() {
        return null;
    }

    default @Nullable ShaderResource blitScreen() {
        return null;
    }

    default @Nullable ShaderResource block() {
        return null;
    }

    default @Nullable ShaderResource clouds() {
        return null;
    }

    default @Nullable ShaderResource debugPoint() {
        return null;
    }

    default @Nullable ShaderResource entity() {
        return null;
    }

    default @Nullable ShaderResource glint() {
        return null;
    }

    default @Nullable ShaderResource gui() {
        return null;
    }

    default @Nullable ShaderResource integrateDepth() {
        return null;
    }

    default @Nullable ShaderResource item() {
        return null;
    }

    default @Nullable ShaderResource lightmap() {
        return null;
    }

    default @Nullable ShaderResource oitComposite() {
        return null;
    }

    default @Nullable ShaderResource oitDepthBoundsCull() {
        return null;
    }

    default @Nullable ShaderResource panorama() {
        return null;
    }

    default @Nullable ShaderResource particle() {
        return null;
    }

    default @Nullable ShaderResource position() {
        return null;
    }

    default @Nullable ShaderResource positionColor() {
        return null;
    }

    default @Nullable ShaderResource positionColorLightmap() {
        return null;
    }

    default @Nullable ShaderResource positionColorTexLightmap() {
        return null;
    }

    default @Nullable ShaderResource positionTex() {
        return null;
    }

    default @Nullable ShaderResource positionTexColor() {
        return null;
    }

    default @Nullable ShaderResource rendertypeArmorCutoutNoCull() {
        return null;
    }

    default @Nullable ShaderResource rendertypeArmorEntityGlint() {
        return null;
    }

    default @Nullable ShaderResource rendertypeBeaconBeam() {
        return null;
    }

    default @Nullable ShaderResource rendertypeBreezeWind() {
        return null;
    }

    default @Nullable ShaderResource rendertypeClouds() {
        return null;
    }

    default @Nullable ShaderResource rendertypeCrumbling() {
        return null;
    }

    default @Nullable ShaderResource rendertypeCutout() {
        return null;
    }

    default @Nullable ShaderResource rendertypeCutoutMipped() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEndGateway() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEndPortal() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEnergySwirl() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityAlpha() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityCutout() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityCutoutNoCull() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityCutoutNoCullZOffset() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityDecal() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityGlint() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityGlintDirect() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityNoOutline() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityShadow() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntitySmoothCutout() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntitySolid() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityTranslucent() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityTranslucentCull() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEntityTranslucentEmissive() {
        return null;
    }

    default @Nullable ShaderResource rendertypeEyes() {
        return null;
    }

    default @Nullable ShaderResource rendertypeGlint() {
        return null;
    }

    default @Nullable ShaderResource rendertypeGlintTranslucent() {
        return null;
    }

    default @Nullable ShaderResource rendertypeGui() {
        return null;
    }

    default @Nullable ShaderResource rendertypeGuiGhostRecipeOverlay() {
        return null;
    }

    default @Nullable ShaderResource rendertypeGuiOverlay() {
        return null;
    }

    default @Nullable ShaderResource rendertypeGuiTextHighlight() {
        return null;
    }

    default @Nullable ShaderResource rendertypeItemEntityTranslucentCull() {
        return null;
    }

    default @Nullable ShaderResource rendertypeLeash() {
        return null;
    }

    default @Nullable ShaderResource rendertypeLightning() {
        return null;
    }

    default @Nullable ShaderResource rendertypeLines() {
        return null;
    }

    default @Nullable ShaderResource rendertypeOutline() {
        return null;
    }

    default @Nullable ShaderResource rendertypeSolid() {
        return null;
    }

    default @Nullable ShaderResource rendertypeText() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTextBackground() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTextBackgroundSeeThrough() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTextIntensity() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTextIntensitySeeThrough() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTextSeeThrough() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTranslucent() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTranslucentMovingBlock() {
        return null;
    }

    default @Nullable ShaderResource rendertypeTripwire() {
        return null;
    }

    default @Nullable ShaderResource rendertypeWaterMask() {
        return null;
    }

    default @Nullable ShaderResource screentriangle() {
        return null;
    }

    default @Nullable ShaderResource sky() {
        return null;
    }

    default @Nullable ShaderResource skyOccluder() {
        return null;
    }

    default @Nullable ShaderResource stars() {
        return null;
    }

    default @Nullable ShaderResource terrain() {
        return null;
    }

    default @Nullable ShaderResource text() {
        return null;
    }

    default @Nullable ShaderResource worldBorder() {
        return null;
    }

}
