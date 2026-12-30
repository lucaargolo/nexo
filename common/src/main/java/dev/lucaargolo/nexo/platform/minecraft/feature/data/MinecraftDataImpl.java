package dev.lucaargolo.nexo.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.MinecraftData;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftDataImpl implements MinecraftData {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftDataImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> attributeModifiers() {
        return get("attribute_modifiers");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> bannerPatterns() {
        return get("banner_patterns");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> baseColor() {
        return get("base_color");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> bees() {
        return get("bees");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> blockEntityData() {
        return get("block_entity_data");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> blockState() {
        return get("block_state");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> bucketEntityData() {
        return get("bucket_entity_data");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> bundleContents() {
        return get("bundle_contents");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> canBreak() {
        return get("can_break");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> canPlaceOn() {
        return get("can_place_on");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> chargedProjectiles() {
        return get("charged_projectiles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> container() {
        return get("container");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> containerLoot() {
        return get("container_loot");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> creativeSlotLock() {
        return get("creative_slot_lock");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> customData() {
        return get("custom_data");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> customModelData() {
        return get("custom_model_data");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> customName() {
        return get("custom_name");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> damage() {
        return get("damage");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> debugStickState() {
        return get("debug_stick_state");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> dyedColor() {
        return get("dyed_color");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> enchantmentGlintOverride() {
        return get("enchantment_glint_override");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> enchantments() {
        return get("enchantments");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> entityData() {
        return get("entity_data");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> fireResistant() {
        return get("fire_resistant");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> fireworkExplosion() {
        return get("firework_explosion");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> fireworks() {
        return get("fireworks");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> food() {
        return get("food");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> hideAdditionalTooltip() {
        return get("hide_additional_tooltip");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> hideTooltip() {
        return get("hide_tooltip");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> instrument() {
        return get("instrument");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> intangibleProjectile() {
        return get("intangible_projectile");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> itemName() {
        return get("item_name");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable() {
        return get("jukebox_playable");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> lock() {
        return get("lock");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> lodestoneTracker() {
        return get("lodestone_tracker");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> lore() {
        return get("lore");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> mapColor() {
        return get("map_color");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> mapDecorations() {
        return get("map_decorations");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> mapId() {
        return get("map_id");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> mapPostProcessing() {
        return get("map_post_processing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> maxDamage() {
        return get("max_damage");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> maxStackSize() {
        return get("max_stack_size");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> noteBlockSound() {
        return get("note_block_sound");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> ominousBottleAmplifier() {
        return get("ominous_bottle_amplifier");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> potDecorations() {
        return get("pot_decorations");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> potionContents() {
        return get("potion_contents");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> profile() {
        return get("profile");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> rarity() {
        return get("rarity");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> recipes() {
        return get("recipes");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> repairCost() {
        return get("repair_cost");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> storedEnchantments() {
        return get("stored_enchantments");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> suspiciousStewEffects() {
        return get("suspicious_stew_effects");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> tool() {
        return get("tool");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> trim() {
        return get("trim");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> unbreakable() {
        return get("unbreakable");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> writableBookContent() {
        return get("writable_book_content");
    }

    @Override
    public @NotNull Feature.Identity<DataBase<?>> writtenBookContent() {
        return get("written_book_content");
    }

    private @NotNull Feature.Identity<DataBase<?>> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.data(), Location.of("minecraft", id));
    }

}
