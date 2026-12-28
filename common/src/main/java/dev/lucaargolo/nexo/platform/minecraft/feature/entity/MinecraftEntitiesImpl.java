package dev.lucaargolo.nexo.platform.minecraft.feature.entity;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.entity.MinecraftEntities;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftEntitiesImpl implements MinecraftEntities {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftEntitiesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable EntityBase allay() {
        return get("allay");
    }

    @Override
    public @Nullable EntityBase areaEffectCloud() {
        return get("area_effect_cloud");
    }

    @Override
    public @Nullable EntityBase armadillo() {
        return get("armadillo");
    }

    @Override
    public @Nullable EntityBase armorStand() {
        return get("armor_stand");
    }

    @Override
    public @Nullable EntityBase arrow() {
        return get("arrow");
    }

    @Override
    public @Nullable EntityBase axolotl() {
        return get("axolotl");
    }

    @Override
    public @Nullable EntityBase bat() {
        return get("bat");
    }

    @Override
    public @Nullable EntityBase bee() {
        return get("bee");
    }

    @Override
    public @Nullable EntityBase blaze() {
        return get("blaze");
    }

    @Override
    public @Nullable EntityBase blockDisplay() {
        return get("block_display");
    }

    @Override
    public @Nullable EntityBase boat() {
        return get("boat");
    }

    @Override
    public @Nullable EntityBase bogged() {
        return get("bogged");
    }

    @Override
    public @Nullable EntityBase breeze() {
        return get("breeze");
    }

    @Override
    public @Nullable EntityBase breezeWindCharge() {
        return get("breeze_wind_charge");
    }

    @Override
    public @Nullable EntityBase camel() {
        return get("camel");
    }

    @Override
    public @Nullable EntityBase cat() {
        return get("cat");
    }

    @Override
    public @Nullable EntityBase caveSpider() {
        return get("cave_spider");
    }

    @Override
    public @Nullable EntityBase chestBoat() {
        return get("chest_boat");
    }

    @Override
    public @Nullable EntityBase chestMinecart() {
        return get("chest_minecart");
    }

    @Override
    public @Nullable EntityBase chicken() {
        return get("chicken");
    }

    @Override
    public @Nullable EntityBase cod() {
        return get("cod");
    }

    @Override
    public @Nullable EntityBase commandBlockMinecart() {
        return get("command_block_minecart");
    }

    @Override
    public @Nullable EntityBase cow() {
        return get("cow");
    }

    @Override
    public @Nullable EntityBase creeper() {
        return get("creeper");
    }

    @Override
    public @Nullable EntityBase dolphin() {
        return get("dolphin");
    }

    @Override
    public @Nullable EntityBase donkey() {
        return get("donkey");
    }

    @Override
    public @Nullable EntityBase dragonFireball() {
        return get("dragon_fireball");
    }

    @Override
    public @Nullable EntityBase drowned() {
        return get("drowned");
    }

    @Override
    public @Nullable EntityBase egg() {
        return get("egg");
    }

    @Override
    public @Nullable EntityBase elderGuardian() {
        return get("elder_guardian");
    }

    @Override
    public @Nullable EntityBase endCrystal() {
        return get("end_crystal");
    }

    @Override
    public @Nullable EntityBase enderDragon() {
        return get("ender_dragon");
    }

    @Override
    public @Nullable EntityBase enderPearl() {
        return get("ender_pearl");
    }

    @Override
    public @Nullable EntityBase enderman() {
        return get("enderman");
    }

    @Override
    public @Nullable EntityBase endermite() {
        return get("endermite");
    }

    @Override
    public @Nullable EntityBase evoker() {
        return get("evoker");
    }

    @Override
    public @Nullable EntityBase evokerFangs() {
        return get("evoker_fangs");
    }

    @Override
    public @Nullable EntityBase experienceBottle() {
        return get("experience_bottle");
    }

    @Override
    public @Nullable EntityBase experienceOrb() {
        return get("experience_orb");
    }

    @Override
    public @Nullable EntityBase eyeOfEnder() {
        return get("eye_of_ender");
    }

    @Override
    public @Nullable EntityBase fallingBlock() {
        return get("falling_block");
    }

    @Override
    public @Nullable EntityBase fireball() {
        return get("fireball");
    }

    @Override
    public @Nullable EntityBase fireworkRocket() {
        return get("firework_rocket");
    }

    @Override
    public @Nullable EntityBase fishingBobber() {
        return get("fishing_bobber");
    }

    @Override
    public @Nullable EntityBase fox() {
        return get("fox");
    }

    @Override
    public @Nullable EntityBase frog() {
        return get("frog");
    }

    @Override
    public @Nullable EntityBase furnaceMinecart() {
        return get("furnace_minecart");
    }

    @Override
    public @Nullable EntityBase ghast() {
        return get("ghast");
    }

    @Override
    public @Nullable EntityBase giant() {
        return get("giant");
    }

    @Override
    public @Nullable EntityBase glowItemFrame() {
        return get("glow_item_frame");
    }

    @Override
    public @Nullable EntityBase glowSquid() {
        return get("glow_squid");
    }

    @Override
    public @Nullable EntityBase goat() {
        return get("goat");
    }

    @Override
    public @Nullable EntityBase guardian() {
        return get("guardian");
    }

    @Override
    public @Nullable EntityBase hoglin() {
        return get("hoglin");
    }

    @Override
    public @Nullable EntityBase hopperMinecart() {
        return get("hopper_minecart");
    }

    @Override
    public @Nullable EntityBase horse() {
        return get("horse");
    }

    @Override
    public @Nullable EntityBase husk() {
        return get("husk");
    }

    @Override
    public @Nullable EntityBase illusioner() {
        return get("illusioner");
    }

    @Override
    public @Nullable EntityBase interaction() {
        return get("interaction");
    }

    @Override
    public @Nullable EntityBase ironGolem() {
        return get("iron_golem");
    }

    @Override
    public @Nullable EntityBase item() {
        return get("item");
    }

    @Override
    public @Nullable EntityBase itemDisplay() {
        return get("item_display");
    }

    @Override
    public @Nullable EntityBase itemFrame() {
        return get("item_frame");
    }

    @Override
    public @Nullable EntityBase leashKnot() {
        return get("leash_knot");
    }

    @Override
    public @Nullable EntityBase lightningBolt() {
        return get("lightning_bolt");
    }

    @Override
    public @Nullable EntityBase llama() {
        return get("llama");
    }

    @Override
    public @Nullable EntityBase llamaSpit() {
        return get("llama_spit");
    }

    @Override
    public @Nullable EntityBase magmaCube() {
        return get("magma_cube");
    }

    @Override
    public @Nullable EntityBase marker() {
        return get("marker");
    }

    @Override
    public @Nullable EntityBase minecart() {
        return get("minecart");
    }

    @Override
    public @Nullable EntityBase mooshroom() {
        return get("mooshroom");
    }

    @Override
    public @Nullable EntityBase mule() {
        return get("mule");
    }

    @Override
    public @Nullable EntityBase ocelot() {
        return get("ocelot");
    }

    @Override
    public @Nullable EntityBase ominousItemSpawner() {
        return get("ominous_item_spawner");
    }

    @Override
    public @Nullable EntityBase painting() {
        return get("painting");
    }

    @Override
    public @Nullable EntityBase panda() {
        return get("panda");
    }

    @Override
    public @Nullable EntityBase parrot() {
        return get("parrot");
    }

    @Override
    public @Nullable EntityBase phantom() {
        return get("phantom");
    }

    @Override
    public @Nullable EntityBase pig() {
        return get("pig");
    }

    @Override
    public @Nullable EntityBase piglin() {
        return get("piglin");
    }

    @Override
    public @Nullable EntityBase piglinBrute() {
        return get("piglin_brute");
    }

    @Override
    public @Nullable EntityBase pillager() {
        return get("pillager");
    }

    @Override
    public @Nullable EntityBase player() {
        return get("player");
    }

    @Override
    public @Nullable EntityBase polarBear() {
        return get("polar_bear");
    }

    @Override
    public @Nullable EntityBase potion() {
        return get("potion");
    }

    @Override
    public @Nullable EntityBase pufferfish() {
        return get("pufferfish");
    }

    @Override
    public @Nullable EntityBase rabbit() {
        return get("rabbit");
    }

    @Override
    public @Nullable EntityBase ravager() {
        return get("ravager");
    }

    @Override
    public @Nullable EntityBase salmon() {
        return get("salmon");
    }

    @Override
    public @Nullable EntityBase sheep() {
        return get("sheep");
    }

    @Override
    public @Nullable EntityBase shulker() {
        return get("shulker");
    }

    @Override
    public @Nullable EntityBase shulkerBullet() {
        return get("shulker_bullet");
    }

    @Override
    public @Nullable EntityBase silverfish() {
        return get("silverfish");
    }

    @Override
    public @Nullable EntityBase skeleton() {
        return get("skeleton");
    }

    @Override
    public @Nullable EntityBase skeletonHorse() {
        return get("skeleton_horse");
    }

    @Override
    public @Nullable EntityBase slime() {
        return get("slime");
    }

    @Override
    public @Nullable EntityBase smallFireball() {
        return get("small_fireball");
    }

    @Override
    public @Nullable EntityBase sniffer() {
        return get("sniffer");
    }

    @Override
    public @Nullable EntityBase snowGolem() {
        return get("snow_golem");
    }

    @Override
    public @Nullable EntityBase snowball() {
        return get("snowball");
    }

    @Override
    public @Nullable EntityBase spawnerMinecart() {
        return get("spawner_minecart");
    }

    @Override
    public @Nullable EntityBase spectralArrow() {
        return get("spectral_arrow");
    }

    @Override
    public @Nullable EntityBase spider() {
        return get("spider");
    }

    @Override
    public @Nullable EntityBase squid() {
        return get("squid");
    }

    @Override
    public @Nullable EntityBase stray() {
        return get("stray");
    }

    @Override
    public @Nullable EntityBase strider() {
        return get("strider");
    }

    @Override
    public @Nullable EntityBase tadpole() {
        return get("tadpole");
    }

    @Override
    public @Nullable EntityBase textDisplay() {
        return get("text_display");
    }

    @Override
    public @Nullable EntityBase tnt() {
        return get("tnt");
    }

    @Override
    public @Nullable EntityBase tntMinecart() {
        return get("tnt_minecart");
    }

    @Override
    public @Nullable EntityBase traderLlama() {
        return get("trader_llama");
    }

    @Override
    public @Nullable EntityBase trident() {
        return get("trident");
    }

    @Override
    public @Nullable EntityBase tropicalFish() {
        return get("tropical_fish");
    }

    @Override
    public @Nullable EntityBase turtle() {
        return get("turtle");
    }

    @Override
    public @Nullable EntityBase vex() {
        return get("vex");
    }

    @Override
    public @Nullable EntityBase villager() {
        return get("villager");
    }

    @Override
    public @Nullable EntityBase vindicator() {
        return get("vindicator");
    }

    @Override
    public @Nullable EntityBase wanderingTrader() {
        return get("wandering_trader");
    }

    @Override
    public @Nullable EntityBase warden() {
        return get("warden");
    }

    @Override
    public @Nullable EntityBase windCharge() {
        return get("wind_charge");
    }

    @Override
    public @Nullable EntityBase witch() {
        return get("witch");
    }

    @Override
    public @Nullable EntityBase wither() {
        return get("wither");
    }

    @Override
    public @Nullable EntityBase witherSkeleton() {
        return get("wither_skeleton");
    }

    @Override
    public @Nullable EntityBase witherSkull() {
        return get("wither_skull");
    }

    @Override
    public @Nullable EntityBase wolf() {
        return get("wolf");
    }

    @Override
    public @Nullable EntityBase zoglin() {
        return get("zoglin");
    }

    @Override
    public @Nullable EntityBase zombie() {
        return get("zombie");
    }

    @Override
    public @Nullable EntityBase zombieHorse() {
        return get("zombie_horse");
    }

    @Override
    public @Nullable EntityBase zombieVillager() {
        return get("zombie_villager");
    }

    @Override
    public @Nullable EntityBase zombifiedPiglin() {
        return get("zombified_piglin");
    }

    private @Nullable EntityBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.ENTITY, Location.of("minecraft", id));
    }

}
