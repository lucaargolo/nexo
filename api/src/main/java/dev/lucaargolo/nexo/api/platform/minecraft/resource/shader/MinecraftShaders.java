package dev.lucaargolo.nexo.api.platform.minecraft.resource.shader;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftShaders {

    default @Nullable Resource<Shader> animateSprite() {
        return null;
    }

    default @Nullable Resource<Shader> animateSpriteBlit() {
        return null;
    }

    default @Nullable Resource<Shader> animateSpriteInterpolate() {
        return null;
    }

    default @Nullable Resource<Shader> blitClouds() {
        return null;
    }

    default @Nullable Resource<Shader> blitDepthBounds() {
        return null;
    }

    default @Nullable Resource<Shader> blitScreen() {
        return null;
    }

    default @Nullable Resource<Shader> block() {
        return null;
    }

    default @Nullable Resource<Shader> clouds() {
        return null;
    }

    default @Nullable Resource<Shader> debugPoint() {
        return null;
    }

    default @Nullable Resource<Shader> entity() {
        return null;
    }

    default @Nullable Resource<Shader> glint() {
        return null;
    }

    default @Nullable Resource<Shader> gui() {
        return null;
    }

    default @Nullable Resource<Shader> integrateDepth() {
        return null;
    }

    default @Nullable Resource<Shader> item() {
        return null;
    }

    default @Nullable Resource<Shader> lightmap() {
        return null;
    }

    default @Nullable Resource<Shader> oitComposite() {
        return null;
    }

    default @Nullable Resource<Shader> oitDepthBoundsCull() {
        return null;
    }

    default @Nullable Resource<Shader> panorama() {
        return null;
    }

    default @Nullable Resource<Shader> particle() {
        return null;
    }

    default @Nullable Resource<Shader> position() {
        return null;
    }

    default @Nullable Resource<Shader> positionColor() {
        return null;
    }

    default @Nullable Resource<Shader> positionColorLightmap() {
        return null;
    }

    default @Nullable Resource<Shader> positionColorTexLightmap() {
        return null;
    }

    default @Nullable Resource<Shader> positionTex() {
        return null;
    }

    default @Nullable Resource<Shader> positionTexColor() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeArmorCutoutNoCull() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeArmorEntityGlint() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeBeaconBeam() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeBreezeWind() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeClouds() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeCrumbling() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeCutout() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeCutoutMipped() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEndGateway() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEndPortal() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEnergySwirl() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityAlpha() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityCutout() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityCutoutNoCull() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityCutoutNoCullZOffset() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityDecal() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityGlint() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityGlintDirect() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityNoOutline() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityShadow() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntitySmoothCutout() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntitySolid() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityTranslucent() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityTranslucentCull() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEntityTranslucentEmissive() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeEyes() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeGlint() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeGlintTranslucent() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeGui() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeGuiGhostRecipeOverlay() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeGuiOverlay() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeGuiTextHighlight() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeItemEntityTranslucentCull() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeLeash() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeLightning() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeLines() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeOutline() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeSolid() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeText() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTextBackground() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTextIntensity() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTextIntensitySeeThrough() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTextSeeThrough() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTranslucent() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTranslucentMovingBlock() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeTripwire() {
        return null;
    }

    default @Nullable Resource<Shader> rendertypeWaterMask() {
        return null;
    }

    default @Nullable Resource<Shader> screentriangle() {
        return null;
    }

    default @Nullable Resource<Shader> sky() {
        return null;
    }

    default @Nullable Resource<Shader> skyOccluder() {
        return null;
    }

    default @Nullable Resource<Shader> stars() {
        return null;
    }

    default @Nullable Resource<Shader> terrain() {
        return null;
    }

    default @Nullable Resource<Shader> text() {
        return null;
    }

    default @Nullable Resource<Shader> worldBorder() {
        return null;
    }

}
