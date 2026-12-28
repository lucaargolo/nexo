package dev.lucaargolo.nexo.platform.minecraft.resource.shader;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.shader.MinecraftShaders;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftShadersImpl implements MinecraftShaders {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftShadersImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable ShaderResource blitScreen() {
        return get("shaders/core/blit_screen");
    }

    @Override
    public @Nullable ShaderResource particle() {
        return get("shaders/core/particle");
    }

    @Override
    public @Nullable ShaderResource position() {
        return get("shaders/core/position");
    }

    @Override
    public @Nullable ShaderResource positionColor() {
        return get("shaders/core/position_color");
    }

    @Override
    public @Nullable ShaderResource positionColorLightmap() {
        return get("shaders/core/position_color_lightmap");
    }

    @Override
    public @Nullable ShaderResource positionColorTexLightmap() {
        return get("shaders/core/position_color_tex_lightmap");
    }

    @Override
    public @Nullable ShaderResource positionTex() {
        return get("shaders/core/position_tex");
    }

    @Override
    public @Nullable ShaderResource positionTexColor() {
        return get("shaders/core/position_tex_color");
    }

    @Override
    public @Nullable ShaderResource rendertypeArmorCutoutNoCull() {
        return get("shaders/core/rendertype_armor_cutout_no_cull");
    }

    @Override
    public @Nullable ShaderResource rendertypeArmorEntityGlint() {
        return get("shaders/core/rendertype_armor_entity_glint");
    }

    @Override
    public @Nullable ShaderResource rendertypeBeaconBeam() {
        return get("shaders/core/rendertype_beacon_beam");
    }

    @Override
    public @Nullable ShaderResource rendertypeBreezeWind() {
        return get("shaders/core/rendertype_breeze_wind");
    }

    @Override
    public @Nullable ShaderResource rendertypeClouds() {
        return get("shaders/core/rendertype_clouds");
    }

    @Override
    public @Nullable ShaderResource rendertypeCrumbling() {
        return get("shaders/core/rendertype_crumbling");
    }

    @Override
    public @Nullable ShaderResource rendertypeCutout() {
        return get("shaders/core/rendertype_cutout");
    }

    @Override
    public @Nullable ShaderResource rendertypeCutoutMipped() {
        return get("shaders/core/rendertype_cutout_mipped");
    }

    @Override
    public @Nullable ShaderResource rendertypeEndGateway() {
        return get("shaders/core/rendertype_end_gateway");
    }

    @Override
    public @Nullable ShaderResource rendertypeEndPortal() {
        return get("shaders/core/rendertype_end_portal");
    }

    @Override
    public @Nullable ShaderResource rendertypeEnergySwirl() {
        return get("shaders/core/rendertype_energy_swirl");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityAlpha() {
        return get("shaders/core/rendertype_entity_alpha");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityCutout() {
        return get("shaders/core/rendertype_entity_cutout");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityCutoutNoCull() {
        return get("shaders/core/rendertype_entity_cutout_no_cull");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityCutoutNoCullZOffset() {
        return get("shaders/core/rendertype_entity_cutout_no_cull_z_offset");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityDecal() {
        return get("shaders/core/rendertype_entity_decal");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityGlint() {
        return get("shaders/core/rendertype_entity_glint");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityGlintDirect() {
        return get("shaders/core/rendertype_entity_glint_direct");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityNoOutline() {
        return get("shaders/core/rendertype_entity_no_outline");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityShadow() {
        return get("shaders/core/rendertype_entity_shadow");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntitySmoothCutout() {
        return get("shaders/core/rendertype_entity_smooth_cutout");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntitySolid() {
        return get("shaders/core/rendertype_entity_solid");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityTranslucent() {
        return get("shaders/core/rendertype_entity_translucent");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityTranslucentCull() {
        return get("shaders/core/rendertype_entity_translucent_cull");
    }

    @Override
    public @Nullable ShaderResource rendertypeEntityTranslucentEmissive() {
        return get("shaders/core/rendertype_entity_translucent_emissive");
    }

    @Override
    public @Nullable ShaderResource rendertypeEyes() {
        return get("shaders/core/rendertype_eyes");
    }

    @Override
    public @Nullable ShaderResource rendertypeGlint() {
        return get("shaders/core/rendertype_glint");
    }

    @Override
    public @Nullable ShaderResource rendertypeGlintTranslucent() {
        return get("shaders/core/rendertype_glint_translucent");
    }

    @Override
    public @Nullable ShaderResource rendertypeGui() {
        return get("shaders/core/rendertype_gui");
    }

    @Override
    public @Nullable ShaderResource rendertypeGuiGhostRecipeOverlay() {
        return get("shaders/core/rendertype_gui_ghost_recipe_overlay");
    }

    @Override
    public @Nullable ShaderResource rendertypeGuiOverlay() {
        return get("shaders/core/rendertype_gui_overlay");
    }

    @Override
    public @Nullable ShaderResource rendertypeGuiTextHighlight() {
        return get("shaders/core/rendertype_gui_text_highlight");
    }

    @Override
    public @Nullable ShaderResource rendertypeItemEntityTranslucentCull() {
        return get("shaders/core/rendertype_item_entity_translucent_cull");
    }

    @Override
    public @Nullable ShaderResource rendertypeLeash() {
        return get("shaders/core/rendertype_leash");
    }

    @Override
    public @Nullable ShaderResource rendertypeLightning() {
        return get("shaders/core/rendertype_lightning");
    }

    @Override
    public @Nullable ShaderResource rendertypeLines() {
        return get("shaders/core/rendertype_lines");
    }

    @Override
    public @Nullable ShaderResource rendertypeOutline() {
        return get("shaders/core/rendertype_outline");
    }

    @Override
    public @Nullable ShaderResource rendertypeSolid() {
        return get("shaders/core/rendertype_solid");
    }

    @Override
    public @Nullable ShaderResource rendertypeText() {
        return get("shaders/core/rendertype_text");
    }

    @Override
    public @Nullable ShaderResource rendertypeTextBackground() {
        return get("shaders/core/rendertype_text_background");
    }

    @Override
    public @Nullable ShaderResource rendertypeTextBackgroundSeeThrough() {
        return get("shaders/core/rendertype_text_background_see_through");
    }

    @Override
    public @Nullable ShaderResource rendertypeTextIntensity() {
        return get("shaders/core/rendertype_text_intensity");
    }

    @Override
    public @Nullable ShaderResource rendertypeTextIntensitySeeThrough() {
        return get("shaders/core/rendertype_text_intensity_see_through");
    }

    @Override
    public @Nullable ShaderResource rendertypeTextSeeThrough() {
        return get("shaders/core/rendertype_text_see_through");
    }

    @Override
    public @Nullable ShaderResource rendertypeTranslucent() {
        return get("shaders/core/rendertype_translucent");
    }

    @Override
    public @Nullable ShaderResource rendertypeTranslucentMovingBlock() {
        return get("shaders/core/rendertype_translucent_moving_block");
    }

    @Override
    public @Nullable ShaderResource rendertypeTripwire() {
        return get("shaders/core/rendertype_tripwire");
    }

    @Override
    public @Nullable ShaderResource rendertypeWaterMask() {
        return get("shaders/core/rendertype_water_mask");
    }

    private @Nullable ShaderResource get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.SHADER, Location.of("minecraft", path));
    }

}
