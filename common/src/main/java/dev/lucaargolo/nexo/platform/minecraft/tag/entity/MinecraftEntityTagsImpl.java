package dev.lucaargolo.nexo.platform.minecraft.tag.entity;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.entity.MinecraftEntityTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftEntityTagsImpl implements MinecraftEntityTags {

    @Override
    public @Nullable Feature.Tag aquatic() {
        return get("aquatic");
    }

    @Override
    public @Nullable Feature.Tag arrows() {
        return get("arrows");
    }

    @Override
    public @Nullable Feature.Tag arthropod() {
        return get("arthropod");
    }

    @Override
    public @Nullable Feature.Tag axolotlAlwaysHostiles() {
        return get("axolotl_always_hostiles");
    }

    @Override
    public @Nullable Feature.Tag axolotlHuntTargets() {
        return get("axolotl_hunt_targets");
    }

    @Override
    public @Nullable Feature.Tag beehiveInhabitors() {
        return get("beehive_inhabitors");
    }

    @Override
    public @Nullable Feature.Tag canBreatheUnderWater() {
        return get("can_breathe_under_water");
    }

    @Override
    public @Nullable Feature.Tag canTurnInBoats() {
        return get("can_turn_in_boats");
    }

    @Override
    public @Nullable Feature.Tag deflectsProjectiles() {
        return get("deflects_projectiles");
    }

    @Override
    public @Nullable Feature.Tag dismountsUnderwater() {
        return get("dismounts_underwater");
    }

    @Override
    public @Nullable Feature.Tag fallDamageImmune() {
        return get("fall_damage_immune");
    }

    @Override
    public @Nullable Feature.Tag freezeHurtsExtraTypes() {
        return get("freeze_hurts_extra_types");
    }

    @Override
    public @Nullable Feature.Tag freezeImmuneEntityTypes() {
        return get("freeze_immune_entity_types");
    }

    @Override
    public @Nullable Feature.Tag frogFood() {
        return get("frog_food");
    }

    @Override
    public @Nullable Feature.Tag ignoresPoisonAndRegen() {
        return get("ignores_poison_and_regen");
    }

    @Override
    public @Nullable Feature.Tag illager() {
        return get("illager");
    }

    @Override
    public @Nullable Feature.Tag illagerFriends() {
        return get("illager_friends");
    }

    @Override
    public @Nullable Feature.Tag immuneToInfested() {
        return get("immune_to_infested");
    }

    @Override
    public @Nullable Feature.Tag immuneToOozing() {
        return get("immune_to_oozing");
    }

    @Override
    public @Nullable Feature.Tag impactProjectiles() {
        return get("impact_projectiles");
    }

    @Override
    public @Nullable Feature.Tag invertedHealingAndHarm() {
        return get("inverted_healing_and_harm");
    }

    @Override
    public @Nullable Feature.Tag noAngerFromWindCharge() {
        return get("no_anger_from_wind_charge");
    }

    @Override
    public @Nullable Feature.Tag nonControllingRider() {
        return get("non_controlling_rider");
    }

    @Override
    public @Nullable Feature.Tag notScaryForPufferfish() {
        return get("not_scary_for_pufferfish");
    }

    @Override
    public @Nullable Feature.Tag powderSnowWalkableMobs() {
        return get("powder_snow_walkable_mobs");
    }

    @Override
    public @Nullable Feature.Tag raiders() {
        return get("raiders");
    }

    @Override
    public @Nullable Feature.Tag redirectableProjectile() {
        return get("redirectable_projectile");
    }

    @Override
    public @Nullable Feature.Tag sensitiveToBaneOfArthropods() {
        return get("sensitive_to_bane_of_arthropods");
    }

    @Override
    public @Nullable Feature.Tag sensitiveToImpaling() {
        return get("sensitive_to_impaling");
    }

    @Override
    public @Nullable Feature.Tag sensitiveToSmite() {
        return get("sensitive_to_smite");
    }

    @Override
    public @Nullable Feature.Tag skeletons() {
        return get("skeletons");
    }

    @Override
    public @Nullable Feature.Tag undead() {
        return get("undead");
    }

    @Override
    public @Nullable Feature.Tag witherFriends() {
        return get("wither_friends");
    }

    @Override
    public @Nullable Feature.Tag zombies() {
        return get("zombies");
    }

    private static @NotNull Feature.Tag get(@NotNull String id) {
        return Feature.Tag.of("minecraft", id);
    }

}
