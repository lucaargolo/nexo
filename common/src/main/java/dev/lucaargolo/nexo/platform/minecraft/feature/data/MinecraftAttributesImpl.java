package dev.lucaargolo.nexo.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.MinecraftAttributes;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftAttributesImpl implements MinecraftAttributes {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftAttributesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable DataBase<Double> armor() {
        return getDouble("generic/armor");
    }

    @Override
    public @Nullable DataBase<Double> armorToughness() {
        return getDouble("generic/armor_toughness");
    }

    @Override
    public @Nullable DataBase<Double> attackDamage() {
        return getDouble("generic/attack_damage");
    }

    @Override
    public @Nullable DataBase<Double> attackKnockback() {
        return getDouble("generic/attack_knockback");
    }

    @Override
    public @Nullable DataBase<Double> attackSpeed() {
        return getDouble("generic/attack_speed");
    }

    @Override
    public @Nullable DataBase<Double> blockBreakSpeed() {
        return getDouble("player/block_break_speed");
    }

    @Override
    public @Nullable DataBase<Double> blockInteractionRange() {
        return getDouble("player/block_interaction_range");
    }

    @Override
    public @Nullable DataBase<Double> burningTime() {
        return getDouble("generic/burning_time");
    }

    @Override
    public @Nullable DataBase<Double> entityInteractionRange() {
        return getDouble("player/entity_interaction_range");
    }

    @Override
    public @Nullable DataBase<Double> explosionKnockbackResistance() {
        return getDouble("generic/explosion_knockback_resistance");
    }

    @Override
    public @Nullable DataBase<Double> fallDamageMultiplier() {
        return getDouble("generic/fall_damage_multiplier");
    }

    @Override
    public @Nullable DataBase<Double> flyingSpeed() {
        return getDouble("generic/flying_speed");
    }

    @Override
    public @Nullable DataBase<Double> followRange() {
        return getDouble("generic/follow_range");
    }

    @Override
    public @Nullable DataBase<Double> gravity() {
        return getDouble("generic/gravity");
    }

    @Override
    public @Nullable DataBase<Double> jumpStrength() {
        return getDouble("generic/jump_strength");
    }

    @Override
    public @Nullable DataBase<Double> knockbackResistance() {
        return getDouble("generic/knockback_resistance");
    }

    @Override
    public @Nullable DataBase<Double> luck() {
        return getDouble("generic/luck");
    }

    @Override
    public @Nullable DataBase<Double> maxAbsorption() {
        return getDouble("generic/max_absorption");
    }

    @Override
    public @Nullable DataBase<Double> maxHealth() {
        return getDouble("generic/max_health");
    }

    @Override
    public @Nullable DataBase<Double> miningEfficiency() {
        return getDouble("player/mining_efficiency");
    }

    @Override
    public @Nullable DataBase<Double> movementEfficiency() {
        return getDouble("generic/movement_efficiency");
    }

    @Override
    public @Nullable DataBase<Double> movementSpeed() {
        return getDouble("generic/movement_speed");
    }

    @Override
    public @Nullable DataBase<Double> oxygenBonus() {
        return getDouble("generic/oxygen_bonus");
    }

    @Override
    public @Nullable DataBase<Double> safeFallDistance() {
        return getDouble("generic/safe_fall_distance");
    }

    @Override
    public @Nullable DataBase<Double> scale() {
        return getDouble("generic/scale");
    }

    @Override
    public @Nullable DataBase<Double> sneakingSpeed() {
        return getDouble("player/sneaking_speed");
    }

    @Override
    public @Nullable DataBase<Double> spawnReinforcements() {
        return getDouble("zombie/spawn_reinforcements");
    }

    @Override
    public @Nullable DataBase<Double> stepHeight() {
        return getDouble("generic/step_height");
    }

    @Override
    public @Nullable DataBase<Double> submergedMiningSpeed() {
        return getDouble("player/submerged_mining_speed");
    }

    @Override
    public @Nullable DataBase<Double> sweepingDamageRatio() {
        return getDouble("player/sweeping_damage_ratio");
    }

    @Override
    public @Nullable DataBase<Double> waterMovementEfficiency() {
        return getDouble("generic/water_movement_efficiency");
    }

    private @Nullable DataBase<Double> getDouble(@NotNull String id) {
        DataBase<?> data = this.nexo.getFeature(Feature.Type.data(), Location.of("minecraft", id));
        return data != null && data.initial() instanceof Double ? Nexo.<DataBase<Double>>type(DataBase.class).cast(data) : null;
    }

}
