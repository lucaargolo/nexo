package dev.lucaargolo.nexo.api.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftData {

    default @NotNull Feature.Identity<DataBase<?>> additionalTradeCost() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "additional_trade_cost"));
    }

    default @NotNull Feature.Identity<DataBase<?>> attackAnimation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_animation"));
    }

    default @NotNull Feature.Identity<DataBase<?>> attackRange() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_range"));
    }

    default @NotNull Feature.Identity<DataBase<?>> attributeModifiers() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attribute_modifiers"));
    }

    default @NotNull Feature.Identity<DataBase<?>> axolotlVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "axolotl_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> bannerPatterns() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "banner_patterns"));
    }

    default @NotNull Feature.Identity<DataBase<?>> baseColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "base_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> bees() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bees"));
    }

    default @NotNull Feature.Identity<DataBase<?>> blockEntityData() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "block_entity_data"));
    }

    default @NotNull Feature.Identity<DataBase<?>> blockState() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "block_state"));
    }

    default @NotNull Feature.Identity<DataBase<?>> blockTransformer() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "block_transformer"));
    }

    default @NotNull Feature.Identity<DataBase<?>> blocksAttacks() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blocks_attacks"));
    }

    default @NotNull Feature.Identity<DataBase<?>> breakSound() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "break_sound"));
    }

    default @NotNull Feature.Identity<DataBase<?>> brewingFuel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brewing_fuel"));
    }

    default @NotNull Feature.Identity<DataBase<?>> bucketEntityData() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bucket_entity_data"));
    }

    default @NotNull Feature.Identity<DataBase<?>> bundleContents() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bundle_contents"));
    }

    default @NotNull Feature.Identity<DataBase<?>> canBreak() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "can_break"));
    }

    default @NotNull Feature.Identity<DataBase<?>> canPlaceOn() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "can_place_on"));
    }

    default @NotNull Feature.Identity<DataBase<?>> catCollar() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat_collar"));
    }

    default @NotNull Feature.Identity<DataBase<?>> catSoundVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat_sound_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> catVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> chargedProjectiles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "charged_projectiles"));
    }

    default @NotNull Feature.Identity<DataBase<?>> chickenSoundVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chicken_sound_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> chickenVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chicken_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> compostable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "compostable"));
    }

    default @NotNull Feature.Identity<DataBase<?>> consumable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "consumable"));
    }

    default @NotNull Feature.Identity<DataBase<?>> container() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "container"));
    }

    default @NotNull Feature.Identity<DataBase<?>> containerLoot() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "container_loot"));
    }

    default @NotNull Feature.Identity<DataBase<?>> cookingFuel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cooking_fuel"));
    }

    default @NotNull Feature.Identity<DataBase<?>> cowSoundVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cow_sound_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> cowVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cow_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> creativeSlotLock() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creative_slot_lock"));
    }

    default @NotNull Feature.Identity<DataBase<?>> cushionColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cushion_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> customData() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "custom_data"));
    }

    default @NotNull Feature.Identity<DataBase<?>> customModelData() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "custom_model_data"));
    }

    default @NotNull Feature.Identity<DataBase<?>> customName() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "custom_name"));
    }

    default @NotNull Feature.Identity<DataBase<?>> damage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "damage"));
    }

    default @NotNull Feature.Identity<DataBase<?>> damageResistant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "damage_resistant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> damageType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "damage_type"));
    }

    default @NotNull Feature.Identity<DataBase<?>> deathProtection() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "death_protection"));
    }

    default @NotNull Feature.Identity<DataBase<?>> debugStickState() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "debug_stick_state"));
    }

    default @NotNull Feature.Identity<DataBase<?>> dispenseBehavior() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dispense_behavior"));
    }

    default @NotNull Feature.Identity<DataBase<?>> dye() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dye"));
    }

    default @NotNull Feature.Identity<DataBase<?>> dyedColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dyed_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> enchantable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "enchantable"));
    }

    default @NotNull Feature.Identity<DataBase<?>> enchantmentGlintOverride() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "enchantment_glint_override"));
    }

    default @NotNull Feature.Identity<DataBase<?>> enchantments() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "enchantments"));
    }

    default @NotNull Feature.Identity<DataBase<?>> entityData() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "entity_data"));
    }

    default @NotNull Feature.Identity<DataBase<?>> equippable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "equippable"));
    }

    default @NotNull Feature.Identity<DataBase<?>> fireResistant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire_resistant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> fireworkExplosion() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "firework_explosion"));
    }

    default @NotNull Feature.Identity<DataBase<?>> fireworks() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fireworks"));
    }

    default @NotNull Feature.Identity<DataBase<?>> food() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "food"));
    }

    default @NotNull Feature.Identity<DataBase<?>> foxVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fox_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> frogVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "frog_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> glider() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glider"));
    }

    default @NotNull Feature.Identity<DataBase<?>> hideAdditionalTooltip() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "hide_additional_tooltip"));
    }

    default @NotNull Feature.Identity<DataBase<?>> hideTooltip() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "hide_tooltip"));
    }

    default @NotNull Feature.Identity<DataBase<?>> horseVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "horse_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> instrument() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "instrument"));
    }

    default @NotNull Feature.Identity<DataBase<?>> intangibleProjectile() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "intangible_projectile"));
    }

    default @NotNull Feature.Identity<DataBase<?>> interactAnimation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "interact_animation"));
    }

    default @NotNull Feature.Identity<DataBase<?>> itemModel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "item_model"));
    }

    default @NotNull Feature.Identity<DataBase<?>> itemName() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "item_name"));
    }

    default @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jukebox_playable"));
    }

    default @NotNull Feature.Identity<DataBase<?>> kineticWeapon() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "kinetic_weapon"));
    }

    default @NotNull Feature.Identity<DataBase<?>> llamaVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "llama_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> lock() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lock"));
    }

    default @NotNull Feature.Identity<DataBase<?>> lodestoneTracker() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lodestone_tracker"));
    }

    default @NotNull Feature.Identity<DataBase<?>> lore() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lore"));
    }

    default @NotNull Feature.Identity<DataBase<?>> mapColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "map_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> mapDecorations() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "map_decorations"));
    }

    default @NotNull Feature.Identity<DataBase<?>> mapId() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "map_id"));
    }

    default @NotNull Feature.Identity<DataBase<?>> mapPostProcessing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "map_post_processing"));
    }

    default @NotNull Feature.Identity<DataBase<?>> maxDamage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "max_damage"));
    }

    default @NotNull Feature.Identity<DataBase<?>> maxStackSize() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "max_stack_size"));
    }

    default @NotNull Feature.Identity<DataBase<?>> minimumAttackCharge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "minimum_attack_charge"));
    }

    default @NotNull Feature.Identity<DataBase<?>> mobVisibility() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mob_visibility"));
    }

    default @NotNull Feature.Identity<DataBase<?>> mooshroomVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mooshroom_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> noteBlockSound() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "note_block_sound"));
    }

    default @NotNull Feature.Identity<DataBase<?>> ominousBottleAmplifier() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ominous_bottle_amplifier"));
    }

    default @NotNull Feature.Identity<DataBase<?>> paintingVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "painting_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> parrotVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "parrot_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> piercingWeapon() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piercing_weapon"));
    }

    default @NotNull Feature.Identity<DataBase<?>> pigSoundVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pig_sound_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> pigVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pig_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> potDecorations() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pot_decorations"));
    }

    default @NotNull Feature.Identity<DataBase<?>> potionContents() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potion_contents"));
    }

    default @NotNull Feature.Identity<DataBase<?>> potionDurationScale() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potion_duration_scale"));
    }

    default @NotNull Feature.Identity<DataBase<?>> profile() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "profile"));
    }

    default @NotNull Feature.Identity<DataBase<?>> providesBannerPatterns() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_banner_patterns"));
    }

    default @NotNull Feature.Identity<DataBase<?>> providesPotteryPattern() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_pottery_pattern"));
    }

    default @NotNull Feature.Identity<DataBase<?>> providesTrimMaterial() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_trim_material"));
    }

    default @NotNull Feature.Identity<DataBase<?>> rabbitVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "rabbit_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> rarity() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "rarity"));
    }

    default @NotNull Feature.Identity<DataBase<?>> recipes() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "recipes"));
    }

    default @NotNull Feature.Identity<DataBase<?>> repairCost() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repair_cost"));
    }

    default @NotNull Feature.Identity<DataBase<?>> repairable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repairable"));
    }

    default @NotNull Feature.Identity<DataBase<?>> salmonSize() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "salmon_size"));
    }

    default @NotNull Feature.Identity<DataBase<?>> sheepColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sheep_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> shulkerColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shulker_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> signTextBack() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sign_text_back"));
    }

    default @NotNull Feature.Identity<DataBase<?>> signTextFront() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sign_text_front"));
    }

    default @NotNull Feature.Identity<DataBase<?>> storedEnchantments() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stored_enchantments"));
    }

    default @NotNull Feature.Identity<DataBase<?>> sulfurCubeContent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_cube_content"));
    }

    default @NotNull Feature.Identity<DataBase<?>> suspiciousStewEffects() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "suspicious_stew_effects"));
    }

    default @NotNull Feature.Identity<DataBase<?>> tool() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tool"));
    }

    default @NotNull Feature.Identity<DataBase<?>> tooltipDisplay() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tooltip_display"));
    }

    default @NotNull Feature.Identity<DataBase<?>> tooltipStyle() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tooltip_style"));
    }

    default @NotNull Feature.Identity<DataBase<?>> trim() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "trim"));
    }

    default @NotNull Feature.Identity<DataBase<?>> tropicalFishBaseColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish_base_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> tropicalFishPattern() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish_pattern"));
    }

    default @NotNull Feature.Identity<DataBase<?>> tropicalFishPatternColor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish_pattern_color"));
    }

    default @NotNull Feature.Identity<DataBase<?>> unbreakable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "unbreakable"));
    }

    default @NotNull Feature.Identity<DataBase<?>> useCooldown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_cooldown"));
    }

    default @NotNull Feature.Identity<DataBase<?>> useEffects() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_effects"));
    }

    default @NotNull Feature.Identity<DataBase<?>> useRemainder() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_remainder"));
    }

    default @NotNull Feature.Identity<DataBase<?>> villagerVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "villager_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> villagerFood() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "villager_food"));
    }

    default @NotNull Feature.Identity<DataBase<?>> waxed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed"));
    }

    default @NotNull Feature.Identity<DataBase<?>> weapon() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weapon"));
    }

    default @NotNull Feature.Identity<DataBase<?>> wolfCollar() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf_collar"));
    }

    default @NotNull Feature.Identity<DataBase<?>> wolfSoundVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf_sound_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> wolfVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf_variant"));
    }

    default @NotNull Feature.Identity<DataBase<?>> writableBookContent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "writable_book_content"));
    }

    default @NotNull Feature.Identity<DataBase<?>> writtenBookContent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "written_book_content"));
    }

    default @NotNull Feature.Identity<DataBase<?>> zombieNautilusVariant() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "zombie_nautilus_variant"));
    }

}
