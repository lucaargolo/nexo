package dev.lucaargolo.nexo.platform.minecraft.resource.shader;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.shader.MinecraftShaders;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftShadersImpl implements MinecraftShaders {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftShadersImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable Resource<Shader> blitScreen() {
        return get("shaders/core/blit_screen");
    }

    @Override
    public @Nullable Resource<Shader> particle() {
        return get("shaders/core/particle");
    }

    @Override
    public @Nullable Resource<Shader> position() {
        return get("shaders/core/position");
    }

    @Override
    public @Nullable Resource<Shader> positionColor() {
        return get("shaders/core/position_color");
    }

    @Override
    public @Nullable Resource<Shader> positionColorLightmap() {
        return get("shaders/core/position_color_lightmap");
    }

    @Override
    public @Nullable Resource<Shader> positionColorTexLightmap() {
        return get("shaders/core/position_color_tex_lightmap");
    }

    @Override
    public @Nullable Resource<Shader> positionTex() {
        return get("shaders/core/position_tex");
    }

    @Override
    public @Nullable Resource<Shader> positionTexColor() {
        return get("shaders/core/position_tex_color");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeArmorCutoutNoCull() {
        return get("shaders/core/rendertype_armor_cutout_no_cull");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeArmorEntityGlint() {
        return get("shaders/core/rendertype_armor_entity_glint");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeBeaconBeam() {
        return get("shaders/core/rendertype_beacon_beam");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeBreezeWind() {
        return get("shaders/core/rendertype_breeze_wind");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeClouds() {
        return get("shaders/core/rendertype_clouds");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeCrumbling() {
        return get("shaders/core/rendertype_crumbling");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeCutout() {
        return get("shaders/core/rendertype_cutout");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeCutoutMipped() {
        return get("shaders/core/rendertype_cutout_mipped");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEndGateway() {
        return get("shaders/core/rendertype_end_gateway");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEndPortal() {
        return get("shaders/core/rendertype_end_portal");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEnergySwirl() {
        return get("shaders/core/rendertype_energy_swirl");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityAlpha() {
        return get("shaders/core/rendertype_entity_alpha");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityCutout() {
        return get("shaders/core/rendertype_entity_cutout");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityCutoutNoCull() {
        return get("shaders/core/rendertype_entity_cutout_no_cull");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityCutoutNoCullZOffset() {
        return get("shaders/core/rendertype_entity_cutout_no_cull_z_offset");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityDecal() {
        return get("shaders/core/rendertype_entity_decal");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityGlint() {
        return get("shaders/core/rendertype_entity_glint");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityGlintDirect() {
        return get("shaders/core/rendertype_entity_glint_direct");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityNoOutline() {
        return get("shaders/core/rendertype_entity_no_outline");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityShadow() {
        return get("shaders/core/rendertype_entity_shadow");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntitySmoothCutout() {
        return get("shaders/core/rendertype_entity_smooth_cutout");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntitySolid() {
        return get("shaders/core/rendertype_entity_solid");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityTranslucent() {
        return get("shaders/core/rendertype_entity_translucent");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityTranslucentCull() {
        return get("shaders/core/rendertype_entity_translucent_cull");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEntityTranslucentEmissive() {
        return get("shaders/core/rendertype_entity_translucent_emissive");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeEyes() {
        return get("shaders/core/rendertype_eyes");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeGlint() {
        return get("shaders/core/rendertype_glint");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeGlintTranslucent() {
        return get("shaders/core/rendertype_glint_translucent");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeGui() {
        return get("shaders/core/rendertype_gui");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeGuiGhostRecipeOverlay() {
        return get("shaders/core/rendertype_gui_ghost_recipe_overlay");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeGuiOverlay() {
        return get("shaders/core/rendertype_gui_overlay");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeGuiTextHighlight() {
        return get("shaders/core/rendertype_gui_text_highlight");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeItemEntityTranslucentCull() {
        return get("shaders/core/rendertype_item_entity_translucent_cull");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeLeash() {
        return get("shaders/core/rendertype_leash");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeLightning() {
        return get("shaders/core/rendertype_lightning");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeLines() {
        return get("shaders/core/rendertype_lines");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeOutline() {
        return get("shaders/core/rendertype_outline");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeSolid() {
        return get("shaders/core/rendertype_solid");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeText() {
        return get("shaders/core/rendertype_text");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTextBackground() {
        return get("shaders/core/rendertype_text_background");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough() {
        return get("shaders/core/rendertype_text_background_see_through");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTextIntensity() {
        return get("shaders/core/rendertype_text_intensity");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTextIntensitySeeThrough() {
        return get("shaders/core/rendertype_text_intensity_see_through");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTextSeeThrough() {
        return get("shaders/core/rendertype_text_see_through");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTranslucent() {
        return get("shaders/core/rendertype_translucent");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTranslucentMovingBlock() {
        return get("shaders/core/rendertype_translucent_moving_block");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeTripwire() {
        return get("shaders/core/rendertype_tripwire");
    }

    @Override
    public @Nullable Resource<Shader> rendertypeWaterMask() {
        return get("shaders/core/rendertype_water_mask");
    }

    private @Nullable Resource<Shader> get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.SHADER, Location.of("minecraft", path));
    }

}
