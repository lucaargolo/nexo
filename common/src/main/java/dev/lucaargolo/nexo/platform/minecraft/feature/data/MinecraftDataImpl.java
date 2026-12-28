package dev.lucaargolo.nexo.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.MinecraftData;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftDataImpl implements MinecraftData {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftDataImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable DataBase<?> attributeModifiers() {
        return get("attribute_modifiers");
    }

    @Override
    public @Nullable DataBase<?> bannerPatterns() {
        return get("banner_patterns");
    }

    @Override
    public @Nullable DataBase<?> baseColor() {
        return get("base_color");
    }

    @Override
    public @Nullable DataBase<?> bees() {
        return get("bees");
    }

    @Override
    public @Nullable DataBase<?> blockEntityData() {
        return get("block_entity_data");
    }

    @Override
    public @Nullable DataBase<?> blockState() {
        return get("block_state");
    }

    @Override
    public @Nullable DataBase<?> bucketEntityData() {
        return get("bucket_entity_data");
    }

    @Override
    public @Nullable DataBase<?> bundleContents() {
        return get("bundle_contents");
    }

    @Override
    public @Nullable DataBase<?> canBreak() {
        return get("can_break");
    }

    @Override
    public @Nullable DataBase<?> canPlaceOn() {
        return get("can_place_on");
    }

    @Override
    public @Nullable DataBase<?> chargedProjectiles() {
        return get("charged_projectiles");
    }

    @Override
    public @Nullable DataBase<?> container() {
        return get("container");
    }

    @Override
    public @Nullable DataBase<?> containerLoot() {
        return get("container_loot");
    }

    @Override
    public @Nullable DataBase<?> creativeSlotLock() {
        return get("creative_slot_lock");
    }

    @Override
    public @Nullable DataBase<?> customData() {
        return get("custom_data");
    }

    @Override
    public @Nullable DataBase<?> customModelData() {
        return get("custom_model_data");
    }

    @Override
    public @Nullable DataBase<?> customName() {
        return get("custom_name");
    }

    @Override
    public @Nullable DataBase<?> damage() {
        return get("damage");
    }

    @Override
    public @Nullable DataBase<?> debugStickState() {
        return get("debug_stick_state");
    }

    @Override
    public @Nullable DataBase<?> dyedColor() {
        return get("dyed_color");
    }

    @Override
    public @Nullable DataBase<?> enchantmentGlintOverride() {
        return get("enchantment_glint_override");
    }

    @Override
    public @Nullable DataBase<?> enchantments() {
        return get("enchantments");
    }

    @Override
    public @Nullable DataBase<?> entityData() {
        return get("entity_data");
    }

    @Override
    public @Nullable DataBase<?> fireResistant() {
        return get("fire_resistant");
    }

    @Override
    public @Nullable DataBase<?> fireworkExplosion() {
        return get("firework_explosion");
    }

    @Override
    public @Nullable DataBase<?> fireworks() {
        return get("fireworks");
    }

    @Override
    public @Nullable DataBase<?> food() {
        return get("food");
    }

    @Override
    public @Nullable DataBase<?> hideAdditionalTooltip() {
        return get("hide_additional_tooltip");
    }

    @Override
    public @Nullable DataBase<?> hideTooltip() {
        return get("hide_tooltip");
    }

    @Override
    public @Nullable DataBase<?> instrument() {
        return get("instrument");
    }

    @Override
    public @Nullable DataBase<?> intangibleProjectile() {
        return get("intangible_projectile");
    }

    @Override
    public @Nullable DataBase<?> itemName() {
        return get("item_name");
    }

    @Override
    public @Nullable DataBase<?> jukeboxPlayable() {
        return get("jukebox_playable");
    }

    @Override
    public @Nullable DataBase<?> lock() {
        return get("lock");
    }

    @Override
    public @Nullable DataBase<?> lodestoneTracker() {
        return get("lodestone_tracker");
    }

    @Override
    public @Nullable DataBase<?> lore() {
        return get("lore");
    }

    @Override
    public @Nullable DataBase<?> mapColor() {
        return get("map_color");
    }

    @Override
    public @Nullable DataBase<?> mapDecorations() {
        return get("map_decorations");
    }

    @Override
    public @Nullable DataBase<?> mapId() {
        return get("map_id");
    }

    @Override
    public @Nullable DataBase<?> mapPostProcessing() {
        return get("map_post_processing");
    }

    @Override
    public @Nullable DataBase<?> maxDamage() {
        return get("max_damage");
    }

    @Override
    public @Nullable DataBase<?> maxStackSize() {
        return get("max_stack_size");
    }

    @Override
    public @Nullable DataBase<?> noteBlockSound() {
        return get("note_block_sound");
    }

    @Override
    public @Nullable DataBase<?> ominousBottleAmplifier() {
        return get("ominous_bottle_amplifier");
    }

    @Override
    public @Nullable DataBase<?> potDecorations() {
        return get("pot_decorations");
    }

    @Override
    public @Nullable DataBase<?> potionContents() {
        return get("potion_contents");
    }

    @Override
    public @Nullable DataBase<?> profile() {
        return get("profile");
    }

    @Override
    public @Nullable DataBase<?> rarity() {
        return get("rarity");
    }

    @Override
    public @Nullable DataBase<?> recipes() {
        return get("recipes");
    }

    @Override
    public @Nullable DataBase<?> repairCost() {
        return get("repair_cost");
    }

    @Override
    public @Nullable DataBase<?> storedEnchantments() {
        return get("stored_enchantments");
    }

    @Override
    public @Nullable DataBase<?> suspiciousStewEffects() {
        return get("suspicious_stew_effects");
    }

    @Override
    public @Nullable DataBase<?> tool() {
        return get("tool");
    }

    @Override
    public @Nullable DataBase<?> trim() {
        return get("trim");
    }

    @Override
    public @Nullable DataBase<?> unbreakable() {
        return get("unbreakable");
    }

    @Override
    public @Nullable DataBase<?> writableBookContent() {
        return get("writable_book_content");
    }

    @Override
    public @Nullable DataBase<?> writtenBookContent() {
        return get("written_book_content");
    }

    private @Nullable DataBase<?> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.data(), Location.of("minecraft", id));
    }

}
