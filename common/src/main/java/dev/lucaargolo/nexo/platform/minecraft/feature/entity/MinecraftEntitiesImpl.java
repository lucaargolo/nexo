package dev.lucaargolo.nexo.platform.minecraft.feature.entity;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.entity.MinecraftEntities;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftEntitiesImpl implements MinecraftEntities {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftEntitiesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> allay() {
        return get("allay");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> areaEffectCloud() {
        return get("area_effect_cloud");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> armadillo() {
        return get("armadillo");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> armorStand() {
        return get("armor_stand");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> arrow() {
        return get("arrow");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> axolotl() {
        return get("axolotl");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> bat() {
        return get("bat");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> bee() {
        return get("bee");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> blaze() {
        return get("blaze");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> blockDisplay() {
        return get("block_display");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> boat() {
        return get("boat");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> bogged() {
        return get("bogged");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> breeze() {
        return get("breeze");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> breezeWindCharge() {
        return get("breeze_wind_charge");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> camel() {
        return get("camel");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> cat() {
        return get("cat");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> caveSpider() {
        return get("cave_spider");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> chestBoat() {
        return get("chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> chestMinecart() {
        return get("chest_minecart");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> chicken() {
        return get("chicken");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> cod() {
        return get("cod");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> commandBlockMinecart() {
        return get("command_block_minecart");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> cow() {
        return get("cow");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> creeper() {
        return get("creeper");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> dolphin() {
        return get("dolphin");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> donkey() {
        return get("donkey");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> dragonFireball() {
        return get("dragon_fireball");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> drowned() {
        return get("drowned");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> egg() {
        return get("egg");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> elderGuardian() {
        return get("elder_guardian");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> endCrystal() {
        return get("end_crystal");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> enderDragon() {
        return get("ender_dragon");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> enderPearl() {
        return get("ender_pearl");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> enderman() {
        return get("enderman");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> endermite() {
        return get("endermite");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> evoker() {
        return get("evoker");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> evokerFangs() {
        return get("evoker_fangs");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> experienceBottle() {
        return get("experience_bottle");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> experienceOrb() {
        return get("experience_orb");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> eyeOfEnder() {
        return get("eye_of_ender");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> fallingBlock() {
        return get("falling_block");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> fireball() {
        return get("fireball");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> fireworkRocket() {
        return get("firework_rocket");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> fishingBobber() {
        return get("fishing_bobber");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> fox() {
        return get("fox");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> frog() {
        return get("frog");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> furnaceMinecart() {
        return get("furnace_minecart");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> ghast() {
        return get("ghast");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> giant() {
        return get("giant");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> glowItemFrame() {
        return get("glow_item_frame");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> glowSquid() {
        return get("glow_squid");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> goat() {
        return get("goat");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> guardian() {
        return get("guardian");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> hoglin() {
        return get("hoglin");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> hopperMinecart() {
        return get("hopper_minecart");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> horse() {
        return get("horse");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> husk() {
        return get("husk");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> illusioner() {
        return get("illusioner");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> interaction() {
        return get("interaction");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> ironGolem() {
        return get("iron_golem");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> item() {
        return get("item");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> itemDisplay() {
        return get("item_display");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> itemFrame() {
        return get("item_frame");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> leashKnot() {
        return get("leash_knot");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> lightningBolt() {
        return get("lightning_bolt");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> llama() {
        return get("llama");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> llamaSpit() {
        return get("llama_spit");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> magmaCube() {
        return get("magma_cube");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> marker() {
        return get("marker");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> minecart() {
        return get("minecart");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> mooshroom() {
        return get("mooshroom");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> mule() {
        return get("mule");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> ocelot() {
        return get("ocelot");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> ominousItemSpawner() {
        return get("ominous_item_spawner");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> painting() {
        return get("painting");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> panda() {
        return get("panda");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> parrot() {
        return get("parrot");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> phantom() {
        return get("phantom");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> pig() {
        return get("pig");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> piglin() {
        return get("piglin");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> piglinBrute() {
        return get("piglin_brute");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> pillager() {
        return get("pillager");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> player() {
        return get("player");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> polarBear() {
        return get("polar_bear");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> potion() {
        return get("potion");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> pufferfish() {
        return get("pufferfish");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> rabbit() {
        return get("rabbit");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> ravager() {
        return get("ravager");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> salmon() {
        return get("salmon");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> sheep() {
        return get("sheep");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> shulker() {
        return get("shulker");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> shulkerBullet() {
        return get("shulker_bullet");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> silverfish() {
        return get("silverfish");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> skeleton() {
        return get("skeleton");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> skeletonHorse() {
        return get("skeleton_horse");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> slime() {
        return get("slime");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> smallFireball() {
        return get("small_fireball");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> sniffer() {
        return get("sniffer");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> snowGolem() {
        return get("snow_golem");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> snowball() {
        return get("snowball");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> spawnerMinecart() {
        return get("spawner_minecart");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> spectralArrow() {
        return get("spectral_arrow");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> spider() {
        return get("spider");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> squid() {
        return get("squid");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> stray() {
        return get("stray");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> strider() {
        return get("strider");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> tadpole() {
        return get("tadpole");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> textDisplay() {
        return get("text_display");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> tnt() {
        return get("tnt");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> tntMinecart() {
        return get("tnt_minecart");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> traderLlama() {
        return get("trader_llama");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> trident() {
        return get("trident");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> tropicalFish() {
        return get("tropical_fish");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> turtle() {
        return get("turtle");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> vex() {
        return get("vex");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> villager() {
        return get("villager");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> vindicator() {
        return get("vindicator");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> wanderingTrader() {
        return get("wandering_trader");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> warden() {
        return get("warden");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> windCharge() {
        return get("wind_charge");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> witch() {
        return get("witch");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> wither() {
        return get("wither");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> witherSkeleton() {
        return get("wither_skeleton");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> witherSkull() {
        return get("wither_skull");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> wolf() {
        return get("wolf");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> zoglin() {
        return get("zoglin");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> zombie() {
        return get("zombie");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> zombieHorse() {
        return get("zombie_horse");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> zombieVillager() {
        return get("zombie_villager");
    }

    @Override
    public @NotNull Feature.Identity<EntityBase> zombifiedPiglin() {
        return get("zombified_piglin");
    }

    private @NotNull Feature.Identity<EntityBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.ENTITY, Location.of("minecraft", id));
    }

}
