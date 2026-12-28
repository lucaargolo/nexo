package dev.lucaargolo.nexo.platform.minecraft.feature.particle;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.particle.MinecraftParticles;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftParticlesImpl implements MinecraftParticles {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftParticlesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable ParticleBase angryVillager() {
        return get("angry_villager");
    }

    @Override
    public @Nullable ParticleBase ash() {
        return get("ash");
    }

    @Override
    public @Nullable ParticleBase block() {
        return get("block");
    }

    @Override
    public @Nullable ParticleBase blockMarker() {
        return get("block_marker");
    }

    @Override
    public @Nullable ParticleBase bubble() {
        return get("bubble");
    }

    @Override
    public @Nullable ParticleBase bubbleColumnUp() {
        return get("bubble_column_up");
    }

    @Override
    public @Nullable ParticleBase bubblePop() {
        return get("bubble_pop");
    }

    @Override
    public @Nullable ParticleBase campfireCosySmoke() {
        return get("campfire_cosy_smoke");
    }

    @Override
    public @Nullable ParticleBase campfireSignalSmoke() {
        return get("campfire_signal_smoke");
    }

    @Override
    public @Nullable ParticleBase cherryLeaves() {
        return get("cherry_leaves");
    }

    @Override
    public @Nullable ParticleBase cloud() {
        return get("cloud");
    }

    @Override
    public @Nullable ParticleBase composter() {
        return get("composter");
    }

    @Override
    public @Nullable ParticleBase crimsonSpore() {
        return get("crimson_spore");
    }

    @Override
    public @Nullable ParticleBase crit() {
        return get("crit");
    }

    @Override
    public @Nullable ParticleBase currentDown() {
        return get("current_down");
    }

    @Override
    public @Nullable ParticleBase damageIndicator() {
        return get("damage_indicator");
    }

    @Override
    public @Nullable ParticleBase dolphin() {
        return get("dolphin");
    }

    @Override
    public @Nullable ParticleBase dragonBreath() {
        return get("dragon_breath");
    }

    @Override
    public @Nullable ParticleBase drippingDripstoneLava() {
        return get("dripping_dripstone_lava");
    }

    @Override
    public @Nullable ParticleBase drippingDripstoneWater() {
        return get("dripping_dripstone_water");
    }

    @Override
    public @Nullable ParticleBase drippingHoney() {
        return get("dripping_honey");
    }

    @Override
    public @Nullable ParticleBase drippingLava() {
        return get("dripping_lava");
    }

    @Override
    public @Nullable ParticleBase drippingObsidianTear() {
        return get("dripping_obsidian_tear");
    }

    @Override
    public @Nullable ParticleBase drippingWater() {
        return get("dripping_water");
    }

    @Override
    public @Nullable ParticleBase dust() {
        return get("dust");
    }

    @Override
    public @Nullable ParticleBase dustColorTransition() {
        return get("dust_color_transition");
    }

    @Override
    public @Nullable ParticleBase dustPillar() {
        return get("dust_pillar");
    }

    @Override
    public @Nullable ParticleBase dustPlume() {
        return get("dust_plume");
    }

    @Override
    public @Nullable ParticleBase effect() {
        return get("effect");
    }

    @Override
    public @Nullable ParticleBase eggCrack() {
        return get("egg_crack");
    }

    @Override
    public @Nullable ParticleBase elderGuardian() {
        return get("elder_guardian");
    }

    @Override
    public @Nullable ParticleBase electricSpark() {
        return get("electric_spark");
    }

    @Override
    public @Nullable ParticleBase enchant() {
        return get("enchant");
    }

    @Override
    public @Nullable ParticleBase enchantedHit() {
        return get("enchanted_hit");
    }

    @Override
    public @Nullable ParticleBase endRod() {
        return get("end_rod");
    }

    @Override
    public @Nullable ParticleBase entityEffect() {
        return get("entity_effect");
    }

    @Override
    public @Nullable ParticleBase explosion() {
        return get("explosion");
    }

    @Override
    public @Nullable ParticleBase explosionEmitter() {
        return get("explosion_emitter");
    }

    @Override
    public @Nullable ParticleBase fallingDripstoneLava() {
        return get("falling_dripstone_lava");
    }

    @Override
    public @Nullable ParticleBase fallingDripstoneWater() {
        return get("falling_dripstone_water");
    }

    @Override
    public @Nullable ParticleBase fallingDust() {
        return get("falling_dust");
    }

    @Override
    public @Nullable ParticleBase fallingHoney() {
        return get("falling_honey");
    }

    @Override
    public @Nullable ParticleBase fallingLava() {
        return get("falling_lava");
    }

    @Override
    public @Nullable ParticleBase fallingNectar() {
        return get("falling_nectar");
    }

    @Override
    public @Nullable ParticleBase fallingObsidianTear() {
        return get("falling_obsidian_tear");
    }

    @Override
    public @Nullable ParticleBase fallingSporeBlossom() {
        return get("falling_spore_blossom");
    }

    @Override
    public @Nullable ParticleBase fallingWater() {
        return get("falling_water");
    }

    @Override
    public @Nullable ParticleBase firework() {
        return get("firework");
    }

    @Override
    public @Nullable ParticleBase fishing() {
        return get("fishing");
    }

    @Override
    public @Nullable ParticleBase flame() {
        return get("flame");
    }

    @Override
    public @Nullable ParticleBase flash() {
        return get("flash");
    }

    @Override
    public @Nullable ParticleBase glow() {
        return get("glow");
    }

    @Override
    public @Nullable ParticleBase glowSquidInk() {
        return get("glow_squid_ink");
    }

    @Override
    public @Nullable ParticleBase gust() {
        return get("gust");
    }

    @Override
    public @Nullable ParticleBase gustEmitterLarge() {
        return get("gust_emitter_large");
    }

    @Override
    public @Nullable ParticleBase gustEmitterSmall() {
        return get("gust_emitter_small");
    }

    @Override
    public @Nullable ParticleBase happyVillager() {
        return get("happy_villager");
    }

    @Override
    public @Nullable ParticleBase heart() {
        return get("heart");
    }

    @Override
    public @Nullable ParticleBase infested() {
        return get("infested");
    }

    @Override
    public @Nullable ParticleBase instantEffect() {
        return get("instant_effect");
    }

    @Override
    public @Nullable ParticleBase item() {
        return get("item");
    }

    @Override
    public @Nullable ParticleBase itemCobweb() {
        return get("item_cobweb");
    }

    @Override
    public @Nullable ParticleBase itemSlime() {
        return get("item_slime");
    }

    @Override
    public @Nullable ParticleBase itemSnowball() {
        return get("item_snowball");
    }

    @Override
    public @Nullable ParticleBase landingHoney() {
        return get("landing_honey");
    }

    @Override
    public @Nullable ParticleBase landingLava() {
        return get("landing_lava");
    }

    @Override
    public @Nullable ParticleBase landingObsidianTear() {
        return get("landing_obsidian_tear");
    }

    @Override
    public @Nullable ParticleBase largeSmoke() {
        return get("large_smoke");
    }

    @Override
    public @Nullable ParticleBase lava() {
        return get("lava");
    }

    @Override
    public @Nullable ParticleBase mycelium() {
        return get("mycelium");
    }

    @Override
    public @Nullable ParticleBase nautilus() {
        return get("nautilus");
    }

    @Override
    public @Nullable ParticleBase note() {
        return get("note");
    }

    @Override
    public @Nullable ParticleBase ominousSpawning() {
        return get("ominous_spawning");
    }

    @Override
    public @Nullable ParticleBase poof() {
        return get("poof");
    }

    @Override
    public @Nullable ParticleBase portal() {
        return get("portal");
    }

    @Override
    public @Nullable ParticleBase raidOmen() {
        return get("raid_omen");
    }

    @Override
    public @Nullable ParticleBase rain() {
        return get("rain");
    }

    @Override
    public @Nullable ParticleBase reversePortal() {
        return get("reverse_portal");
    }

    @Override
    public @Nullable ParticleBase scrape() {
        return get("scrape");
    }

    @Override
    public @Nullable ParticleBase sculkCharge() {
        return get("sculk_charge");
    }

    @Override
    public @Nullable ParticleBase sculkChargePop() {
        return get("sculk_charge_pop");
    }

    @Override
    public @Nullable ParticleBase sculkSoul() {
        return get("sculk_soul");
    }

    @Override
    public @Nullable ParticleBase shriek() {
        return get("shriek");
    }

    @Override
    public @Nullable ParticleBase smallFlame() {
        return get("small_flame");
    }

    @Override
    public @Nullable ParticleBase smallGust() {
        return get("small_gust");
    }

    @Override
    public @Nullable ParticleBase smoke() {
        return get("smoke");
    }

    @Override
    public @Nullable ParticleBase sneeze() {
        return get("sneeze");
    }

    @Override
    public @Nullable ParticleBase snowflake() {
        return get("snowflake");
    }

    @Override
    public @Nullable ParticleBase sonicBoom() {
        return get("sonic_boom");
    }

    @Override
    public @Nullable ParticleBase soul() {
        return get("soul");
    }

    @Override
    public @Nullable ParticleBase soulFireFlame() {
        return get("soul_fire_flame");
    }

    @Override
    public @Nullable ParticleBase spit() {
        return get("spit");
    }

    @Override
    public @Nullable ParticleBase splash() {
        return get("splash");
    }

    @Override
    public @Nullable ParticleBase sporeBlossomAir() {
        return get("spore_blossom_air");
    }

    @Override
    public @Nullable ParticleBase squidInk() {
        return get("squid_ink");
    }

    @Override
    public @Nullable ParticleBase sweepAttack() {
        return get("sweep_attack");
    }

    @Override
    public @Nullable ParticleBase totemOfUndying() {
        return get("totem_of_undying");
    }

    @Override
    public @Nullable ParticleBase trialOmen() {
        return get("trial_omen");
    }

    @Override
    public @Nullable ParticleBase trialSpawnerDetection() {
        return get("trial_spawner_detection");
    }

    @Override
    public @Nullable ParticleBase trialSpawnerDetectionOminous() {
        return get("trial_spawner_detection_ominous");
    }

    @Override
    public @Nullable ParticleBase underwater() {
        return get("underwater");
    }

    @Override
    public @Nullable ParticleBase vaultConnection() {
        return get("vault_connection");
    }

    @Override
    public @Nullable ParticleBase vibration() {
        return get("vibration");
    }

    @Override
    public @Nullable ParticleBase warpedSpore() {
        return get("warped_spore");
    }

    @Override
    public @Nullable ParticleBase waxOff() {
        return get("wax_off");
    }

    @Override
    public @Nullable ParticleBase waxOn() {
        return get("wax_on");
    }

    @Override
    public @Nullable ParticleBase whiteAsh() {
        return get("white_ash");
    }

    @Override
    public @Nullable ParticleBase whiteSmoke() {
        return get("white_smoke");
    }

    @Override
    public @Nullable ParticleBase witch() {
        return get("witch");
    }

    private @Nullable ParticleBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", id));
    }

}
