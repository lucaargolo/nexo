package dev.lucaargolo.nexo.api.platform.minecraft.feature.particle;

import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftParticles {

    default @NotNull Feature.Identity<ParticleBase> angryVillager() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "angry_villager"));
    }

    default @NotNull Feature.Identity<ParticleBase> ash() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "ash"));
    }

    default @NotNull Feature.Identity<ParticleBase> block() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "block"));
    }

    default @NotNull Feature.Identity<ParticleBase> blockCrumble() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "block_crumble"));
    }

    default @NotNull Feature.Identity<ParticleBase> blockMarker() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "block_marker"));
    }

    default @NotNull Feature.Identity<ParticleBase> bubble() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "bubble"));
    }

    default @NotNull Feature.Identity<ParticleBase> bubbleColumnUp() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "bubble_column_up"));
    }

    default @NotNull Feature.Identity<ParticleBase> bubblePop() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "bubble_pop"));
    }

    default @NotNull Feature.Identity<ParticleBase> campfireCosySmoke() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "campfire_cosy_smoke"));
    }

    default @NotNull Feature.Identity<ParticleBase> campfireSignalSmoke() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "campfire_signal_smoke"));
    }

    default @NotNull Feature.Identity<ParticleBase> cherryLeaves() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "cherry_leaves"));
    }

    default @NotNull Feature.Identity<ParticleBase> cloud() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "cloud"));
    }

    default @NotNull Feature.Identity<ParticleBase> composter() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "composter"));
    }

    default @NotNull Feature.Identity<ParticleBase> copperFireFlame() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "copper_fire_flame"));
    }

    default @NotNull Feature.Identity<ParticleBase> crimsonSpore() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "crimson_spore"));
    }

    default @NotNull Feature.Identity<ParticleBase> crit() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "crit"));
    }

    default @NotNull Feature.Identity<ParticleBase> currentDown() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "current_down"));
    }

    default @NotNull Feature.Identity<ParticleBase> damageIndicator() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "damage_indicator"));
    }

    default @NotNull Feature.Identity<ParticleBase> dolphin() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dolphin"));
    }

    default @NotNull Feature.Identity<ParticleBase> dragonBreath() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dragon_breath"));
    }

    default @NotNull Feature.Identity<ParticleBase> drippingDripstoneLava() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_dripstone_lava"));
    }

    default @NotNull Feature.Identity<ParticleBase> drippingDripstoneWater() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_dripstone_water"));
    }

    default @NotNull Feature.Identity<ParticleBase> drippingHoney() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_honey"));
    }

    default @NotNull Feature.Identity<ParticleBase> drippingLava() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_lava"));
    }

    default @NotNull Feature.Identity<ParticleBase> drippingObsidianTear() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_obsidian_tear"));
    }

    default @NotNull Feature.Identity<ParticleBase> drippingWater() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dripping_water"));
    }

    default @NotNull Feature.Identity<ParticleBase> dust() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dust"));
    }

    default @NotNull Feature.Identity<ParticleBase> dustColorTransition() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dust_color_transition"));
    }

    default @NotNull Feature.Identity<ParticleBase> dustPillar() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dust_pillar"));
    }

    default @NotNull Feature.Identity<ParticleBase> dustPlume() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "dust_plume"));
    }

    default @NotNull Feature.Identity<ParticleBase> effect() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "effect"));
    }

    default @NotNull Feature.Identity<ParticleBase> eggCrack() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "egg_crack"));
    }

    default @NotNull Feature.Identity<ParticleBase> elderGuardian() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "elder_guardian"));
    }

    default @NotNull Feature.Identity<ParticleBase> electricSpark() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "electric_spark"));
    }

    default @NotNull Feature.Identity<ParticleBase> enchant() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "enchant"));
    }

    default @NotNull Feature.Identity<ParticleBase> enchantedHit() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "enchanted_hit"));
    }

    default @NotNull Feature.Identity<ParticleBase> endRod() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "end_rod"));
    }

    default @NotNull Feature.Identity<ParticleBase> entityEffect() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "entity_effect"));
    }

    default @NotNull Feature.Identity<ParticleBase> explosion() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "explosion"));
    }

    default @NotNull Feature.Identity<ParticleBase> explosionEmitter() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "explosion_emitter"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingDripstoneLava() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_dripstone_lava"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingDripstoneWater() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_dripstone_water"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingDust() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_dust"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingHoney() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_honey"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingLava() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_lava"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingNectar() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_nectar"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingObsidianTear() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_obsidian_tear"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingSporeBlossom() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_spore_blossom"));
    }

    default @NotNull Feature.Identity<ParticleBase> fallingWater() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "falling_water"));
    }

    default @NotNull Feature.Identity<ParticleBase> firefly() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "firefly"));
    }

    default @NotNull Feature.Identity<ParticleBase> firework() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "firework"));
    }

    default @NotNull Feature.Identity<ParticleBase> fishing() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "fishing"));
    }

    default @NotNull Feature.Identity<ParticleBase> flame() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "flame"));
    }

    default @NotNull Feature.Identity<ParticleBase> flash() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "flash"));
    }

    default @NotNull Feature.Identity<ParticleBase> freezing() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "freezing"));
    }

    default @NotNull Feature.Identity<ParticleBase> geyser() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser"));
    }

    default @NotNull Feature.Identity<ParticleBase> geyserBase() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_base"));
    }

    default @NotNull Feature.Identity<ParticleBase> geyserPlume() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_plume"));
    }

    default @NotNull Feature.Identity<ParticleBase> geyserPoof() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_poof"));
    }

    default @NotNull Feature.Identity<ParticleBase> glow() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "glow"));
    }

    default @NotNull Feature.Identity<ParticleBase> glowSquidInk() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "glow_squid_ink"));
    }

    default @NotNull Feature.Identity<ParticleBase> gust() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "gust"));
    }

    default @NotNull Feature.Identity<ParticleBase> gustEmitterLarge() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "gust_emitter_large"));
    }

    default @NotNull Feature.Identity<ParticleBase> gustEmitterSmall() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "gust_emitter_small"));
    }

    default @NotNull Feature.Identity<ParticleBase> happyVillager() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "happy_villager"));
    }

    default @NotNull Feature.Identity<ParticleBase> heart() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "heart"));
    }

    default @NotNull Feature.Identity<ParticleBase> infested() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "infested"));
    }

    default @NotNull Feature.Identity<ParticleBase> instantEffect() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "instant_effect"));
    }

    default @NotNull Feature.Identity<ParticleBase> item() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "item"));
    }

    default @NotNull Feature.Identity<ParticleBase> itemCobweb() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "item_cobweb"));
    }

    default @NotNull Feature.Identity<ParticleBase> itemSlime() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "item_slime"));
    }

    default @NotNull Feature.Identity<ParticleBase> itemSnowball() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "item_snowball"));
    }

    default @NotNull Feature.Identity<ParticleBase> landingHoney() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "landing_honey"));
    }

    default @NotNull Feature.Identity<ParticleBase> landingLava() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "landing_lava"));
    }

    default @NotNull Feature.Identity<ParticleBase> landingObsidianTear() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "landing_obsidian_tear"));
    }

    default @NotNull Feature.Identity<ParticleBase> largeSmoke() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "large_smoke"));
    }

    default @NotNull Feature.Identity<ParticleBase> lava() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "lava"));
    }

    default @NotNull Feature.Identity<ParticleBase> mycelium() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "mycelium"));
    }

    default @NotNull Feature.Identity<ParticleBase> nautilus() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "nautilus"));
    }

    default @NotNull Feature.Identity<ParticleBase> note() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "note"));
    }

    default @NotNull Feature.Identity<ParticleBase> noxiousGas() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "noxious_gas"));
    }

    default @NotNull Feature.Identity<ParticleBase> noxiousGasCloud() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "noxious_gas_cloud"));
    }

    default @NotNull Feature.Identity<ParticleBase> ominousSpawning() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "ominous_spawning"));
    }

    default @NotNull Feature.Identity<ParticleBase> orangePoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "orange_poplar_leaves"));
    }

    default @NotNull Feature.Identity<ParticleBase> paleOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "pale_oak_leaves"));
    }

    default @NotNull Feature.Identity<ParticleBase> pauseMobGrowth() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "pause_mob_growth"));
    }

    default @NotNull Feature.Identity<ParticleBase> poof() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "poof"));
    }

    default @NotNull Feature.Identity<ParticleBase> portal() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "portal"));
    }

    default @NotNull Feature.Identity<ParticleBase> raidOmen() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "raid_omen"));
    }

    default @NotNull Feature.Identity<ParticleBase> rain() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "rain"));
    }

    default @NotNull Feature.Identity<ParticleBase> redPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "red_poplar_leaves"));
    }

    default @NotNull Feature.Identity<ParticleBase> resetMobGrowth() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "reset_mob_growth"));
    }

    default @NotNull Feature.Identity<ParticleBase> reversePortal() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "reverse_portal"));
    }

    default @NotNull Feature.Identity<ParticleBase> scrape() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "scrape"));
    }

    default @NotNull Feature.Identity<ParticleBase> sculkCharge() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sculk_charge"));
    }

    default @NotNull Feature.Identity<ParticleBase> sculkChargePop() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sculk_charge_pop"));
    }

    default @NotNull Feature.Identity<ParticleBase> sculkSoul() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sculk_soul"));
    }

    default @NotNull Feature.Identity<ParticleBase> shriek() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "shriek"));
    }

    default @NotNull Feature.Identity<ParticleBase> smallFlame() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "small_flame"));
    }

    default @NotNull Feature.Identity<ParticleBase> smallGust() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "small_gust"));
    }

    default @NotNull Feature.Identity<ParticleBase> smoke() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "smoke"));
    }

    default @NotNull Feature.Identity<ParticleBase> sneeze() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sneeze"));
    }

    default @NotNull Feature.Identity<ParticleBase> snowflake() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "snowflake"));
    }

    default @NotNull Feature.Identity<ParticleBase> sonicBoom() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sonic_boom"));
    }

    default @NotNull Feature.Identity<ParticleBase> soul() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "soul"));
    }

    default @NotNull Feature.Identity<ParticleBase> soulFireFlame() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "soul_fire_flame"));
    }

    default @NotNull Feature.Identity<ParticleBase> spit() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "spit"));
    }

    default @NotNull Feature.Identity<ParticleBase> splash() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "splash"));
    }

    default @NotNull Feature.Identity<ParticleBase> sporeBlossomAir() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "spore_blossom_air"));
    }

    default @NotNull Feature.Identity<ParticleBase> squidInk() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "squid_ink"));
    }

    default @NotNull Feature.Identity<ParticleBase> sulfurBubbles() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sulfur_bubbles"));
    }

    default @NotNull Feature.Identity<ParticleBase> sulfurCubeGoo() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sulfur_cube_goo"));
    }

    default @NotNull Feature.Identity<ParticleBase> sweepAttack() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sweep_attack"));
    }

    default @NotNull Feature.Identity<ParticleBase> tintedLeaves() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "tinted_leaves"));
    }

    default @NotNull Feature.Identity<ParticleBase> totemOfUndying() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "totem_of_undying"));
    }

    default @NotNull Feature.Identity<ParticleBase> trail() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "trail"));
    }

    default @NotNull Feature.Identity<ParticleBase> trialOmen() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "trial_omen"));
    }

    default @NotNull Feature.Identity<ParticleBase> trialSpawnerDetection() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "trial_spawner_detection"));
    }

    default @NotNull Feature.Identity<ParticleBase> trialSpawnerDetectionOminous() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "trial_spawner_detection_ominous"));
    }

    default @NotNull Feature.Identity<ParticleBase> underwater() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "underwater"));
    }

    default @NotNull Feature.Identity<ParticleBase> vaultConnection() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "vault_connection"));
    }

    default @NotNull Feature.Identity<ParticleBase> vibration() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "vibration"));
    }

    default @NotNull Feature.Identity<ParticleBase> warpedSpore() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "warped_spore"));
    }

    default @NotNull Feature.Identity<ParticleBase> waxOff() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "wax_off"));
    }

    default @NotNull Feature.Identity<ParticleBase> waxOn() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "wax_on"));
    }

    default @NotNull Feature.Identity<ParticleBase> whiteAsh() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "white_ash"));
    }

    default @NotNull Feature.Identity<ParticleBase> whiteSmoke() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "white_smoke"));
    }

    default @NotNull Feature.Identity<ParticleBase> witch() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "witch"));
    }

    default @NotNull Feature.Identity<ParticleBase> yellowPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "yellow_poplar_leaves"));
    }

}
