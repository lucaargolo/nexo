package dev.lucaargolo.nexo.api.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftAttributes {

    default @Nullable DataBase<Double> airDragModifier() {
        return null;
    }

    default @Nullable DataBase<Double> armor() {
        return null;
    }

    default @Nullable DataBase<Double> armorToughness() {
        return null;
    }

    default @Nullable DataBase<Double> attackDamage() {
        return null;
    }

    default @Nullable DataBase<Double> attackKnockback() {
        return null;
    }

    default @Nullable DataBase<Double> attackSpeed() {
        return null;
    }

    default @Nullable DataBase<Double> belowNameDistance() {
        return null;
    }

    default @Nullable DataBase<Double> blockBreakSpeed() {
        return null;
    }

    default @Nullable DataBase<Double> blockInteractionRange() {
        return null;
    }

    default @Nullable DataBase<Double> bounciness() {
        return null;
    }

    default @Nullable DataBase<Double> burningTime() {
        return null;
    }

    default @Nullable DataBase<Double> cameraDistance() {
        return null;
    }

    default @Nullable DataBase<Double> entityInteractionRange() {
        return null;
    }

    default @Nullable DataBase<Double> explosionKnockbackResistance() {
        return null;
    }

    default @Nullable DataBase<Double> fallDamageMultiplier() {
        return null;
    }

    default @Nullable DataBase<Double> flyingSpeed() {
        return null;
    }

    default @Nullable DataBase<Double> followRange() {
        return null;
    }

    default @Nullable DataBase<Double> frictionModifier() {
        return null;
    }

    default @Nullable DataBase<Double> gravity() {
        return null;
    }

    default @Nullable DataBase<Double> jumpStrength() {
        return null;
    }

    default @Nullable DataBase<Double> knockbackResistance() {
        return null;
    }

    default @Nullable DataBase<Double> luck() {
        return null;
    }

    default @Nullable DataBase<Double> maxAbsorption() {
        return null;
    }

    default @Nullable DataBase<Double> maxHealth() {
        return null;
    }

    default @Nullable DataBase<Double> miningEfficiency() {
        return null;
    }

    default @Nullable DataBase<Double> movementEfficiency() {
        return null;
    }

    default @Nullable DataBase<Double> movementSpeed() {
        return null;
    }

    default @Nullable DataBase<Double> nameTagDistance() {
        return null;
    }

    default @Nullable DataBase<Double> oxygenBonus() {
        return null;
    }

    default @Nullable DataBase<Double> safeFallDistance() {
        return null;
    }

    default @Nullable DataBase<Double> scale() {
        return null;
    }

    default @Nullable DataBase<Double> sneakingSpeed() {
        return null;
    }

    default @Nullable DataBase<Double> spawnReinforcements() {
        return null;
    }

    default @Nullable DataBase<Double> stepHeight() {
        return null;
    }

    default @Nullable DataBase<Double> submergedMiningSpeed() {
        return null;
    }

    default @Nullable DataBase<Double> sweepingDamageRatio() {
        return null;
    }

    default @Nullable DataBase<Double> temptRange() {
        return null;
    }

    default @Nullable DataBase<Double> waterMovementEfficiency() {
        return null;
    }

    default @Nullable DataBase<Double> waypointReceiveRange() {
        return null;
    }

    default @Nullable DataBase<Double> waypointTransmitRange() {
        return null;
    }

}
