package dev.lucaargolo.nexo.api.platform.minecraft.feature.entity;

import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftEntities {

    default @NotNull Feature.Identity<EntityBase> acaciaBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "acacia_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> acaciaChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "acacia_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> allay() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "allay"));
    }

    default @NotNull Feature.Identity<EntityBase> areaEffectCloud() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "area_effect_cloud"));
    }

    default @NotNull Feature.Identity<EntityBase> armadillo() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "armadillo"));
    }

    default @NotNull Feature.Identity<EntityBase> armorStand() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "armor_stand"));
    }

    default @NotNull Feature.Identity<EntityBase> arrow() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "arrow"));
    }

    default @NotNull Feature.Identity<EntityBase> axolotl() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "axolotl"));
    }

    default @NotNull Feature.Identity<EntityBase> bambooChestRaft() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bamboo_chest_raft"));
    }

    default @NotNull Feature.Identity<EntityBase> bambooRaft() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bamboo_raft"));
    }

    default @NotNull Feature.Identity<EntityBase> bat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bat"));
    }

    default @NotNull Feature.Identity<EntityBase> bee() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bee"));
    }

    default @NotNull Feature.Identity<EntityBase> birchBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "birch_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> birchChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "birch_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> blaze() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "blaze"));
    }

    default @NotNull Feature.Identity<EntityBase> blockDisplay() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "block_display"));
    }

    default @NotNull Feature.Identity<EntityBase> boat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "boat"));
    }

    default @NotNull Feature.Identity<EntityBase> bogged() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "bogged"));
    }

    default @NotNull Feature.Identity<EntityBase> breeze() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "breeze"));
    }

    default @NotNull Feature.Identity<EntityBase> breezeWindCharge() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "breeze_wind_charge"));
    }

    default @NotNull Feature.Identity<EntityBase> camel() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "camel"));
    }

    default @NotNull Feature.Identity<EntityBase> camelHusk() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "camel_husk"));
    }

    default @NotNull Feature.Identity<EntityBase> cat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cat"));
    }

    default @NotNull Feature.Identity<EntityBase> caveSpider() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cave_spider"));
    }

    default @NotNull Feature.Identity<EntityBase> cherryBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cherry_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> cherryChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cherry_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> chestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> chestMinecart() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "chest_minecart"));
    }

    default @NotNull Feature.Identity<EntityBase> chicken() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "chicken"));
    }

    default @NotNull Feature.Identity<EntityBase> cod() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cod"));
    }

    default @NotNull Feature.Identity<EntityBase> commandBlockMinecart() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "command_block_minecart"));
    }

    default @NotNull Feature.Identity<EntityBase> copperGolem() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "copper_golem"));
    }

    default @NotNull Feature.Identity<EntityBase> cow() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cow"));
    }

    default @NotNull Feature.Identity<EntityBase> creaking() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "creaking"));
    }

    default @NotNull Feature.Identity<EntityBase> creeper() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "creeper"));
    }

    default @NotNull Feature.Identity<EntityBase> cushion() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cushion"));
    }

    default @NotNull Feature.Identity<EntityBase> darkOakBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dark_oak_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> darkOakChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dark_oak_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> dolphin() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dolphin"));
    }

    default @NotNull Feature.Identity<EntityBase> donkey() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "donkey"));
    }

    default @NotNull Feature.Identity<EntityBase> dragonFireball() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "dragon_fireball"));
    }

    default @NotNull Feature.Identity<EntityBase> drowned() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "drowned"));
    }

    default @NotNull Feature.Identity<EntityBase> egg() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "egg"));
    }

    default @NotNull Feature.Identity<EntityBase> elderGuardian() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "elder_guardian"));
    }

    default @NotNull Feature.Identity<EntityBase> endCrystal() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "end_crystal"));
    }

    default @NotNull Feature.Identity<EntityBase> enderDragon() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ender_dragon"));
    }

    default @NotNull Feature.Identity<EntityBase> enderPearl() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ender_pearl"));
    }

    default @NotNull Feature.Identity<EntityBase> enderman() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "enderman"));
    }

    default @NotNull Feature.Identity<EntityBase> endermite() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "endermite"));
    }

    default @NotNull Feature.Identity<EntityBase> evoker() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "evoker"));
    }

    default @NotNull Feature.Identity<EntityBase> evokerFangs() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "evoker_fangs"));
    }

    default @NotNull Feature.Identity<EntityBase> experienceBottle() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "experience_bottle"));
    }

    default @NotNull Feature.Identity<EntityBase> experienceOrb() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "experience_orb"));
    }

    default @NotNull Feature.Identity<EntityBase> eyeOfEnder() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "eye_of_ender"));
    }

    default @NotNull Feature.Identity<EntityBase> fallingBlock() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "falling_block"));
    }

    default @NotNull Feature.Identity<EntityBase> fireball() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "fireball"));
    }

    default @NotNull Feature.Identity<EntityBase> fireworkRocket() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "firework_rocket"));
    }

    default @NotNull Feature.Identity<EntityBase> fishingBobber() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "fishing_bobber"));
    }

    default @NotNull Feature.Identity<EntityBase> fox() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "fox"));
    }

    default @NotNull Feature.Identity<EntityBase> frog() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "frog"));
    }

    default @NotNull Feature.Identity<EntityBase> frostbite() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "frostbite"));
    }

    default @NotNull Feature.Identity<EntityBase> furnaceMinecart() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "furnace_minecart"));
    }

    default @NotNull Feature.Identity<EntityBase> ghast() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ghast"));
    }

    default @NotNull Feature.Identity<EntityBase> giant() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "giant"));
    }

    default @NotNull Feature.Identity<EntityBase> glowItemFrame() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "glow_item_frame"));
    }

    default @NotNull Feature.Identity<EntityBase> glowSquid() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "glow_squid"));
    }

    default @NotNull Feature.Identity<EntityBase> goat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "goat"));
    }

    default @NotNull Feature.Identity<EntityBase> guardian() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "guardian"));
    }

    default @NotNull Feature.Identity<EntityBase> happyGhast() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "happy_ghast"));
    }

    default @NotNull Feature.Identity<EntityBase> hoglin() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "hoglin"));
    }

    default @NotNull Feature.Identity<EntityBase> hopperMinecart() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "hopper_minecart"));
    }

    default @NotNull Feature.Identity<EntityBase> horse() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "horse"));
    }

    default @NotNull Feature.Identity<EntityBase> husk() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "husk"));
    }

    default @NotNull Feature.Identity<EntityBase> iceBall() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ice_ball"));
    }

    default @NotNull Feature.Identity<EntityBase> illusioner() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "illusioner"));
    }

    default @NotNull Feature.Identity<EntityBase> interaction() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "interaction"));
    }

    default @NotNull Feature.Identity<EntityBase> ironGolem() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "iron_golem"));
    }

    default @NotNull Feature.Identity<EntityBase> item() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "item"));
    }

    default @NotNull Feature.Identity<EntityBase> itemDisplay() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "item_display"));
    }

    default @NotNull Feature.Identity<EntityBase> itemFrame() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "item_frame"));
    }

    default @NotNull Feature.Identity<EntityBase> jungleBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "jungle_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> jungleChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "jungle_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> leashKnot() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "leash_knot"));
    }

    default @NotNull Feature.Identity<EntityBase> lightningBolt() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "lightning_bolt"));
    }

    default @NotNull Feature.Identity<EntityBase> lingeringPotion() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "lingering_potion"));
    }

    default @NotNull Feature.Identity<EntityBase> llama() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "llama"));
    }

    default @NotNull Feature.Identity<EntityBase> llamaSpit() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "llama_spit"));
    }

    default @NotNull Feature.Identity<EntityBase> magmaCube() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "magma_cube"));
    }

    default @NotNull Feature.Identity<EntityBase> mangroveBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mangrove_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> mangroveChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mangrove_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> mannequin() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mannequin"));
    }

    default @NotNull Feature.Identity<EntityBase> marker() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "marker"));
    }

    default @NotNull Feature.Identity<EntityBase> minecart() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "minecart"));
    }

    default @NotNull Feature.Identity<EntityBase> mooshroom() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mooshroom"));
    }

    default @NotNull Feature.Identity<EntityBase> mule() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mule"));
    }

    default @NotNull Feature.Identity<EntityBase> nautilus() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "nautilus"));
    }

    default @NotNull Feature.Identity<EntityBase> oakBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "oak_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> oakChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "oak_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> ocelot() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ocelot"));
    }

    default @NotNull Feature.Identity<EntityBase> ominousItemSpawner() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ominous_item_spawner"));
    }

    default @NotNull Feature.Identity<EntityBase> painting() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "painting"));
    }

    default @NotNull Feature.Identity<EntityBase> paleOakBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pale_oak_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> paleOakChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pale_oak_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> panda() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "panda"));
    }

    default @NotNull Feature.Identity<EntityBase> parched() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "parched"));
    }

    default @NotNull Feature.Identity<EntityBase> parrot() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "parrot"));
    }

    default @NotNull Feature.Identity<EntityBase> phantom() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "phantom"));
    }

    default @NotNull Feature.Identity<EntityBase> pig() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pig"));
    }

    default @NotNull Feature.Identity<EntityBase> piglin() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "piglin"));
    }

    default @NotNull Feature.Identity<EntityBase> piglinBrute() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "piglin_brute"));
    }

    default @NotNull Feature.Identity<EntityBase> pillager() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pillager"));
    }

    default @NotNull Feature.Identity<EntityBase> player() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "player"));
    }

    default @NotNull Feature.Identity<EntityBase> polarBear() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "polar_bear"));
    }

    default @NotNull Feature.Identity<EntityBase> poplarBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "poplar_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> poplarChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "poplar_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> potion() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "potion"));
    }

    default @NotNull Feature.Identity<EntityBase> pufferfish() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "pufferfish"));
    }

    default @NotNull Feature.Identity<EntityBase> rabbit() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "rabbit"));
    }

    default @NotNull Feature.Identity<EntityBase> ravager() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ravager"));
    }

    default @NotNull Feature.Identity<EntityBase> salmon() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "salmon"));
    }

    default @NotNull Feature.Identity<EntityBase> sheep() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "sheep"));
    }

    default @NotNull Feature.Identity<EntityBase> shulker() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "shulker"));
    }

    default @NotNull Feature.Identity<EntityBase> shulkerBullet() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "shulker_bullet"));
    }

    default @NotNull Feature.Identity<EntityBase> silverfish() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "silverfish"));
    }

    default @NotNull Feature.Identity<EntityBase> skeleton() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "skeleton"));
    }

    default @NotNull Feature.Identity<EntityBase> skeletonHorse() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "skeleton_horse"));
    }

    default @NotNull Feature.Identity<EntityBase> slime() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "slime"));
    }

    default @NotNull Feature.Identity<EntityBase> smallFireball() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "small_fireball"));
    }

    default @NotNull Feature.Identity<EntityBase> sniffer() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "sniffer"));
    }

    default @NotNull Feature.Identity<EntityBase> snowGolem() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "snow_golem"));
    }

    default @NotNull Feature.Identity<EntityBase> snowball() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "snowball"));
    }

    default @NotNull Feature.Identity<EntityBase> spawnerMinecart() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spawner_minecart"));
    }

    default @NotNull Feature.Identity<EntityBase> spectralArrow() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spectral_arrow"));
    }

    default @NotNull Feature.Identity<EntityBase> spider() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spider"));
    }

    default @NotNull Feature.Identity<EntityBase> splashPotion() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "splash_potion"));
    }

    default @NotNull Feature.Identity<EntityBase> spruceBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spruce_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> spruceChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "spruce_chest_boat"));
    }

    default @NotNull Feature.Identity<EntityBase> squid() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "squid"));
    }

    default @NotNull Feature.Identity<EntityBase> stray() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "stray"));
    }

    default @NotNull Feature.Identity<EntityBase> strider() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "strider"));
    }

    default @NotNull Feature.Identity<EntityBase> sulfurCube() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "sulfur_cube"));
    }

    default @NotNull Feature.Identity<EntityBase> tadpole() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "tadpole"));
    }

    default @NotNull Feature.Identity<EntityBase> textDisplay() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "text_display"));
    }

    default @NotNull Feature.Identity<EntityBase> tnt() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "tnt"));
    }

    default @NotNull Feature.Identity<EntityBase> tntMinecart() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "tnt_minecart"));
    }

    default @NotNull Feature.Identity<EntityBase> traderLlama() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "trader_llama"));
    }

    default @NotNull Feature.Identity<EntityBase> trident() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "trident"));
    }

    default @NotNull Feature.Identity<EntityBase> tropicalFish() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "tropical_fish"));
    }

    default @NotNull Feature.Identity<EntityBase> turtle() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "turtle"));
    }

    default @NotNull Feature.Identity<EntityBase> vex() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "vex"));
    }

    default @NotNull Feature.Identity<EntityBase> villager() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "villager"));
    }

    default @NotNull Feature.Identity<EntityBase> vindicator() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "vindicator"));
    }

    default @NotNull Feature.Identity<EntityBase> wanderingTrader() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "wandering_trader"));
    }

    default @NotNull Feature.Identity<EntityBase> warden() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "warden"));
    }

    default @NotNull Feature.Identity<EntityBase> windCharge() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "wind_charge"));
    }

    default @NotNull Feature.Identity<EntityBase> witch() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "witch"));
    }

    default @NotNull Feature.Identity<EntityBase> wither() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "wither"));
    }

    default @NotNull Feature.Identity<EntityBase> witherSkeleton() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "wither_skeleton"));
    }

    default @NotNull Feature.Identity<EntityBase> witherSkull() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "wither_skull"));
    }

    default @NotNull Feature.Identity<EntityBase> wolf() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "wolf"));
    }

    default @NotNull Feature.Identity<EntityBase> zoglin() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zoglin"));
    }

    default @NotNull Feature.Identity<EntityBase> zombie() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zombie"));
    }

    default @NotNull Feature.Identity<EntityBase> zombieHorse() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zombie_horse"));
    }

    default @NotNull Feature.Identity<EntityBase> zombieNautilus() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zombie_nautilus"));
    }

    default @NotNull Feature.Identity<EntityBase> zombieVillager() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zombie_villager"));
    }

    default @NotNull Feature.Identity<EntityBase> zombifiedPiglin() {
        return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zombified_piglin"));
    }

}
