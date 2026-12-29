package dev.lucaargolo.nexo.platform.minecraft.tag.entity;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.entity.MinecraftEntityTags;
import org.jetbrains.annotations.NotNull;

public final class MinecraftEntityTagsImpl implements MinecraftEntityTags {

    @Override
    public @NotNull Feature.Tag aquatic() {
        return get("aquatic");
    }

    @Override
    public @NotNull Feature.Tag arrows() {
        return get("arrows");
    }

    @Override
    public @NotNull Feature.Tag arthropod() {
        return get("arthropod");
    }

    @Override
    public @NotNull Feature.Tag axolotlAlwaysHostiles() {
        return get("axolotl_always_hostiles");
    }

    @Override
    public @NotNull Feature.Tag axolotlHuntTargets() {
        return get("axolotl_hunt_targets");
    }

    @Override
    public @NotNull Feature.Tag beehiveInhabitors() {
        return get("beehive_inhabitors");
    }

    @Override
    public @NotNull Feature.Tag canBreatheUnderWater() {
        return get("can_breathe_under_water");
    }

    @Override
    public @NotNull Feature.Tag canTurnInBoats() {
        return get("can_turn_in_boats");
    }

    @Override
    public @NotNull Feature.Tag deflectsProjectiles() {
        return get("deflects_projectiles");
    }

    @Override
    public @NotNull Feature.Tag dismountsUnderwater() {
        return get("dismounts_underwater");
    }

    @Override
    public @NotNull Feature.Tag fallDamageImmune() {
        return get("fall_damage_immune");
    }

    @Override
    public @NotNull Feature.Tag freezeHurtsExtraTypes() {
        return get("freeze_hurts_extra_types");
    }

    @Override
    public @NotNull Feature.Tag freezeImmuneEntityTypes() {
        return get("freeze_immune_entity_types");
    }

    @Override
    public @NotNull Feature.Tag frogFood() {
        return get("frog_food");
    }

    @Override
    public @NotNull Feature.Tag ignoresPoisonAndRegen() {
        return get("ignores_poison_and_regen");
    }

    @Override
    public @NotNull Feature.Tag illager() {
        return get("illager");
    }

    @Override
    public @NotNull Feature.Tag illagerFriends() {
        return get("illager_friends");
    }

    @Override
    public @NotNull Feature.Tag immuneToInfested() {
        return get("immune_to_infested");
    }

    @Override
    public @NotNull Feature.Tag immuneToOozing() {
        return get("immune_to_oozing");
    }

    @Override
    public @NotNull Feature.Tag impactProjectiles() {
        return get("impact_projectiles");
    }

    @Override
    public @NotNull Feature.Tag invertedHealingAndHarm() {
        return get("inverted_healing_and_harm");
    }

    @Override
    public @NotNull Feature.Tag noAngerFromWindCharge() {
        return get("no_anger_from_wind_charge");
    }

    @Override
    public @NotNull Feature.Tag nonControllingRider() {
        return get("non_controlling_rider");
    }

    @Override
    public @NotNull Feature.Tag notScaryForPufferfish() {
        return get("not_scary_for_pufferfish");
    }

    @Override
    public @NotNull Feature.Tag powderSnowWalkableMobs() {
        return get("powder_snow_walkable_mobs");
    }

    @Override
    public @NotNull Feature.Tag raiders() {
        return get("raiders");
    }

    @Override
    public @NotNull Feature.Tag redirectableProjectile() {
        return get("redirectable_projectile");
    }

    @Override
    public @NotNull Feature.Tag sensitiveToBaneOfArthropods() {
        return get("sensitive_to_bane_of_arthropods");
    }

    @Override
    public @NotNull Feature.Tag sensitiveToImpaling() {
        return get("sensitive_to_impaling");
    }

    @Override
    public @NotNull Feature.Tag sensitiveToSmite() {
        return get("sensitive_to_smite");
    }

    @Override
    public @NotNull Feature.Tag skeletons() {
        return get("skeletons");
    }

    @Override
    public @NotNull Feature.Tag undead() {
        return get("undead");
    }

    @Override
    public @NotNull Feature.Tag witherFriends() {
        return get("wither_friends");
    }

    @Override
    public @NotNull Feature.Tag zombies() {
        return get("zombies");
    }

    private static @NotNull Feature.Tag get(@NotNull String id) {
        return Feature.Tag.of("minecraft", id);
    }

}
