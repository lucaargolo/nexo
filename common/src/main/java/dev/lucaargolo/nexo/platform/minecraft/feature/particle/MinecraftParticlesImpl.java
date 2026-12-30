package dev.lucaargolo.nexo.platform.minecraft.feature.particle;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.particle.MinecraftParticles;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftParticlesImpl implements MinecraftParticles {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftParticlesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> angryVillager() {
        return get("angry_villager");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> ash() {
        return get("ash");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> block() {
        return get("block");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> blockMarker() {
        return get("block_marker");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> bubble() {
        return get("bubble");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> bubbleColumnUp() {
        return get("bubble_column_up");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> bubblePop() {
        return get("bubble_pop");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> campfireCosySmoke() {
        return get("campfire_cosy_smoke");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> campfireSignalSmoke() {
        return get("campfire_signal_smoke");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> cherryLeaves() {
        return get("cherry_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> cloud() {
        return get("cloud");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> composter() {
        return get("composter");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> crimsonSpore() {
        return get("crimson_spore");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> crit() {
        return get("crit");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> currentDown() {
        return get("current_down");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> damageIndicator() {
        return get("damage_indicator");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> dolphin() {
        return get("dolphin");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> dragonBreath() {
        return get("dragon_breath");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> drippingDripstoneLava() {
        return get("dripping_dripstone_lava");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> drippingDripstoneWater() {
        return get("dripping_dripstone_water");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> drippingHoney() {
        return get("dripping_honey");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> drippingLava() {
        return get("dripping_lava");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> drippingObsidianTear() {
        return get("dripping_obsidian_tear");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> drippingWater() {
        return get("dripping_water");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> dust() {
        return get("dust");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> dustColorTransition() {
        return get("dust_color_transition");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> dustPillar() {
        return get("dust_pillar");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> dustPlume() {
        return get("dust_plume");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> effect() {
        return get("effect");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> eggCrack() {
        return get("egg_crack");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> elderGuardian() {
        return get("elder_guardian");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> electricSpark() {
        return get("electric_spark");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> enchant() {
        return get("enchant");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> enchantedHit() {
        return get("enchanted_hit");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> endRod() {
        return get("end_rod");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> entityEffect() {
        return get("entity_effect");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> explosion() {
        return get("explosion");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> explosionEmitter() {
        return get("explosion_emitter");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingDripstoneLava() {
        return get("falling_dripstone_lava");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingDripstoneWater() {
        return get("falling_dripstone_water");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingDust() {
        return get("falling_dust");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingHoney() {
        return get("falling_honey");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingLava() {
        return get("falling_lava");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingNectar() {
        return get("falling_nectar");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingObsidianTear() {
        return get("falling_obsidian_tear");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingSporeBlossom() {
        return get("falling_spore_blossom");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fallingWater() {
        return get("falling_water");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> firework() {
        return get("firework");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> fishing() {
        return get("fishing");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> flame() {
        return get("flame");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> flash() {
        return get("flash");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> glow() {
        return get("glow");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> glowSquidInk() {
        return get("glow_squid_ink");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> gust() {
        return get("gust");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> gustEmitterLarge() {
        return get("gust_emitter_large");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> gustEmitterSmall() {
        return get("gust_emitter_small");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> happyVillager() {
        return get("happy_villager");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> heart() {
        return get("heart");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> infested() {
        return get("infested");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> instantEffect() {
        return get("instant_effect");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> item() {
        return get("item");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> itemCobweb() {
        return get("item_cobweb");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> itemSlime() {
        return get("item_slime");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> itemSnowball() {
        return get("item_snowball");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> landingHoney() {
        return get("landing_honey");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> landingLava() {
        return get("landing_lava");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> landingObsidianTear() {
        return get("landing_obsidian_tear");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> largeSmoke() {
        return get("large_smoke");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> lava() {
        return get("lava");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> mycelium() {
        return get("mycelium");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> nautilus() {
        return get("nautilus");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> note() {
        return get("note");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> ominousSpawning() {
        return get("ominous_spawning");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> poof() {
        return get("poof");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> portal() {
        return get("portal");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> raidOmen() {
        return get("raid_omen");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> rain() {
        return get("rain");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> reversePortal() {
        return get("reverse_portal");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> scrape() {
        return get("scrape");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> sculkCharge() {
        return get("sculk_charge");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> sculkChargePop() {
        return get("sculk_charge_pop");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> sculkSoul() {
        return get("sculk_soul");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> shriek() {
        return get("shriek");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> smallFlame() {
        return get("small_flame");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> smallGust() {
        return get("small_gust");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> smoke() {
        return get("smoke");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> sneeze() {
        return get("sneeze");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> snowflake() {
        return get("snowflake");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> sonicBoom() {
        return get("sonic_boom");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> soul() {
        return get("soul");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> soulFireFlame() {
        return get("soul_fire_flame");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> spit() {
        return get("spit");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> splash() {
        return get("splash");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> sporeBlossomAir() {
        return get("spore_blossom_air");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> squidInk() {
        return get("squid_ink");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> sweepAttack() {
        return get("sweep_attack");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> totemOfUndying() {
        return get("totem_of_undying");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> trialOmen() {
        return get("trial_omen");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> trialSpawnerDetection() {
        return get("trial_spawner_detection");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> trialSpawnerDetectionOminous() {
        return get("trial_spawner_detection_ominous");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> underwater() {
        return get("underwater");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> vaultConnection() {
        return get("vault_connection");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> vibration() {
        return get("vibration");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> warpedSpore() {
        return get("warped_spore");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> waxOff() {
        return get("wax_off");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> waxOn() {
        return get("wax_on");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> whiteAsh() {
        return get("white_ash");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> whiteSmoke() {
        return get("white_smoke");
    }

    @Override
    public @NotNull Feature.Identity<ParticleBase> witch() {
        return get("witch");
    }

    private @NotNull Feature.Identity<ParticleBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", id));
    }

}
