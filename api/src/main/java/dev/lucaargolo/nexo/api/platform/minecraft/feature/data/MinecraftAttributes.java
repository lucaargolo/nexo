package dev.lucaargolo.nexo.api.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftAttributes {

    default @NotNull Feature.Identity<DataBase<Double>> airDragModifier() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "air_drag_modifier"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> armor() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "armor"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> armorToughness() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "armor_toughness"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> attackDamage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_damage"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> attackKnockback() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_knockback"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> attackSpeed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_speed"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> belowNameDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "below_name_distance"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> blockBreakSpeed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "block_break_speed"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> blockInteractionRange() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "block_interaction_range"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> bounciness() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bounciness"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> burningTime() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "burning_time"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> cameraDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "camera_distance"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> entityInteractionRange() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "entity_interaction_range"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> explosionKnockbackResistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "explosion_knockback_resistance"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> fallDamageMultiplier() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fall_damage_multiplier"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> flyingSpeed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flying_speed"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> followRange() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "follow_range"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> frictionModifier() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "friction_modifier"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> gravity() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gravity"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> jumpStrength() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jump_strength"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> knockbackResistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "knockback_resistance"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> luck() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "luck"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> maxAbsorption() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "max_absorption"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> maxHealth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "max_health"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> miningEfficiency() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mining_efficiency"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> movementEfficiency() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "movement_efficiency"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> movementSpeed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "movement_speed"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> nameTagDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "name_tag_distance"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> oxygenBonus() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxygen_bonus"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> safeFallDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "safe_fall_distance"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> scale() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "scale"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> sneakingSpeed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sneaking_speed"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> spawnReinforcements() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spawn_reinforcements"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> stepHeight() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "step_height"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> submergedMiningSpeed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "submerged_mining_speed"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> sweepingDamageRatio() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sweeping_damage_ratio"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> temptRange() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tempt_range"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> waterMovementEfficiency() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "water_movement_efficiency"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> waypointReceiveRange() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waypoint_receive_range"));
    }

    default @NotNull Feature.Identity<DataBase<Double>> waypointTransmitRange() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waypoint_transmit_range"));
    }

}
