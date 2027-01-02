package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft188Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft190PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft190Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Minecraft188Platform.Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft180Platform.Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Keys keys;
    private @Nullable Colors colors;

    public Minecraft190PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.9";
    }

    @Override
    public int dataVersion() {
        return 169;
    }

    @Override
    public int assetVersion() {
        return 2;
    }

    @Override
    public @NotNull Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Items items() {
        if (this.items == null) {
            this.items = new ItemsImpl(this.nexo);
        }
        return this.items;
    }

    @Override
    public @NotNull Minecraft100Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft100PlatformImpl.FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft131Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft131PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Entities entities() {
        if (this.entities == null) {
            this.entities = new EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Particles particles() {
        if (this.particles == null) {
            this.particles = new ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Loots loots() {
        if (this.loots == null) {
            this.loots = new LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft188Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft188PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Structures structures() {
        if (this.structures == null) {
            this.structures = new StructuresImpl(this.nexo);
        }
        return this.structures;
    }

    @Override
    public @NotNull Minecraft100Platform.Worlds worlds() {
        if (this.worlds == null) {
            this.worlds = new Minecraft100PlatformImpl.WorldsImpl(this.nexo);
        }
        return this.worlds;
    }

    @Override
    public @NotNull Minecraft180Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft180PlatformImpl.CommandsImpl(this.nexo);
        }
        return this.commands;
    }

    @Override
    public @NotNull Minecraft100Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft100PlatformImpl.DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft100Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl();
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft180Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft180PlatformImpl.ShadersImpl(this.nexo);
        }
        return this.shaders;
    }

    @Override
    public @NotNull Images images() {
        if (this.images == null) {
            this.images = new ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Models models() {
        if (this.models == null) {
            this.models = new ModelsImpl(this.nexo);
        }
        return this.models;
    }

    @Override
    public @NotNull Minecraft110Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft110PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Languages languages() {
        if (this.languages == null) {
            this.languages = new LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft100Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft100PlatformImpl.TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Keys keys() {
        if (this.keys == null) {
            this.keys = new KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(449, Minecraft190PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(624, Minecraft190PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(110, Minecraft190PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(549, Minecraft190PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(72, Minecraft190PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(433, Minecraft190PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(88, Minecraft190PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(92, Minecraft188PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(10, Minecraft190PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(54, Minecraft180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(10, Minecraft190PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyBlocksMap(map);
        putSame(map,
                "beetroots", "chain_command_block", "chorus_flower", "chorus_plant", "dirt_path", "end_gateway", "end_rod", "end_stone_bricks",
                "frosted_ice", "purpur_block", "purpur_pillar", "purpur_slab", "purpur_stairs", "repeating_command_block", "structure_block"
        );
        map.put("end_bricks", "end_stone_bricks");
        map.put("grass_path", "dirt_path");
        map.put("purpur_double_slab", "purpur_slab");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyItemsMap(map);
        removeAll(map,
                "bat_spawn_egg", "blaze_spawn_egg", "cave_spider_spawn_egg", "chicken_spawn_egg", "cow_spawn_egg", "creeper_spawn_egg", "ender_dragon_spawn_egg", "enderman_spawn_egg",
                "endermite_spawn_egg", "ghast_spawn_egg", "guardian_spawn_egg", "horse_spawn_egg", "iron_golem_spawn_egg", "magma_cube_spawn_egg", "mooshroom_spawn_egg", "ocelot_spawn_egg",
                "pig_spawn_egg", "rabbit_spawn_egg", "sheep_spawn_egg", "silverfish_spawn_egg", "skeleton_spawn_egg", "slime_spawn_egg", "snow_golem_spawn_egg", "spider_spawn_egg",
                "squid_spawn_egg", "villager_spawn_egg", "witch_spawn_egg", "wolf_spawn_egg", "zombie_spawn_egg", "zombified_piglin_spawn_egg"
        );
        putSame(map,
                "acacia_boat", "beetroot", "beetroot_seeds", "beetroot_soup", "birch_boat", "chain_command_block", "chorus_flower", "chorus_fruit",
                "chorus_plant", "dark_oak_boat", "dirt_path", "dragon_breath", "elytra", "end_crystal", "end_rod", "end_stone_bricks",
                "jungle_boat", "lingering_potion", "popped_chorus_fruit", "purpur_block", "purpur_pillar", "purpur_slab", "purpur_stairs", "repeating_command_block",
                "shield", "spectral_arrow", "splash_potion", "spruce_boat", "tipped_arrow"
        );
        map.put("chorus_fruit_popped", "popped_chorus_fruit");
        map.put("end_bricks", "end_stone_bricks");
        map.put("grass_path", "dirt_path");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft182PlatformImpl.applyEntitiesMap(map);
        putSame(map, "dragon_fireball", "experience_orb", "shulker");
        map.put("Dragon Fireball", "dragon_fireball");
        map.put("Shulker", "shulker");
        map.put("XPOrb", "experience_orb");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "ambient.cave", "block.anvil.break", "block.anvil.destroy", "block.anvil.fall", "block.anvil.hit", "block.anvil.land", "block.anvil.place", "block.anvil.step",
                "block.anvil.use", "block.brewing_stand.brew", "block.chest.close", "block.chest.locked", "block.chest.open", "block.chorus_flower.death", "block.chorus_flower.grow", "block.comparator.click",
                "block.dispenser.dispense", "block.dispenser.fail", "block.dispenser.launch", "block.end_gateway.spawn", "block.ender_chest.close", "block.ender_chest.open", "block.fence_gate.close", "block.fence_gate.open",
                "block.fire.ambient", "block.fire.extinguish", "block.furnace.fire_crackle", "block.glass.break", "block.glass.fall", "block.glass.hit", "block.glass.place", "block.glass.step",
                "block.grass.break", "block.grass.fall", "block.grass.hit", "block.grass.place", "block.grass.step", "block.gravel.break", "block.gravel.fall", "block.gravel.hit",
                "block.gravel.place", "block.gravel.step", "block.iron_door.close", "block.iron_door.open", "block.iron_trapdoor.close", "block.iron_trapdoor.open", "block.ladder.break", "block.ladder.fall",
                "block.ladder.hit", "block.ladder.place", "block.ladder.step", "block.lava.ambient", "block.lava.extinguish", "block.lava.pop", "block.lever.click", "block.lily_pad.place",
                "block.metal.break", "block.metal.fall", "block.metal.hit", "block.metal.place", "block.metal.step", "block.metal_pressure_plate.click_off", "block.metal_pressure_plate.click_on", "block.note_block.basedrum",
                "block.note_block.bass", "block.note_block.harp", "block.note_block.hat", "block.note_block.pling", "block.note_block.snare", "block.piston.contract", "block.piston.extend", "block.portal.ambient",
                "block.portal.travel", "block.portal.trigger", "block.redstone_torch.burnout", "block.sand.break", "block.sand.fall", "block.sand.hit", "block.sand.place", "block.sand.step",
                "block.slime_block.break", "block.slime_block.fall", "block.slime_block.hit", "block.slime_block.place", "block.slime_block.step", "block.snow.break", "block.snow.fall", "block.snow.hit",
                "block.snow.place", "block.snow.step", "block.stone.break", "block.stone.fall", "block.stone.hit", "block.stone.place", "block.stone.step", "block.stone_button.click_off",
                "block.stone_button.click_on", "block.stone_pressure_plate.click_off", "block.stone_pressure_plate.click_on", "block.tripwire.attach"
        );
        putSame(map,
                "block.tripwire.click_off", "block.tripwire.click_on", "block.tripwire.detach", "block.water.ambient", "block.wood.break", "block.wood.fall", "block.wood.hit", "block.wood.place",
                "block.wood.step", "block.wooden_button.click_off", "block.wooden_button.click_on", "block.wooden_door.close", "block.wooden_door.open", "block.wooden_pressure_plate.click_off", "block.wooden_pressure_plate.click_on", "block.wooden_trapdoor.close",
                "block.wooden_trapdoor.open", "block.wool.break", "block.wool.fall", "block.wool.hit", "block.wool.place", "block.wool.step", "enchant.thorns.hit", "entity.armor_stand.break",
                "entity.armor_stand.fall", "entity.armor_stand.hit", "entity.armor_stand.place", "entity.arrow.hit", "entity.arrow.hit_player", "entity.arrow.shoot", "entity.bat.ambient", "entity.bat.death",
                "entity.bat.hurt", "entity.bat.loop", "entity.bat.takeoff", "entity.blaze.ambient", "entity.blaze.burn", "entity.blaze.death", "entity.blaze.hurt", "entity.blaze.shoot",
                "entity.cat.ambient", "entity.cat.death", "entity.cat.hiss", "entity.cat.hurt", "entity.cat.purr", "entity.cat.purreow", "entity.chicken.ambient", "entity.chicken.death",
                "entity.chicken.egg", "entity.chicken.hurt", "entity.chicken.step", "entity.cow.ambient", "entity.cow.death", "entity.cow.hurt", "entity.cow.milk", "entity.cow.step",
                "entity.creeper.death", "entity.creeper.hurt", "entity.creeper.primed", "entity.donkey.ambient", "entity.donkey.angry", "entity.donkey.chest", "entity.donkey.death", "entity.donkey.hurt",
                "entity.dragon_fireball.explode", "entity.egg.throw", "entity.elder_guardian.ambient", "entity.elder_guardian.ambient_land", "entity.elder_guardian.curse", "entity.elder_guardian.death", "entity.elder_guardian.death_land", "entity.elder_guardian.hurt",
                "entity.elder_guardian.hurt_land", "entity.ender_dragon.ambient", "entity.ender_dragon.death", "entity.ender_dragon.flap", "entity.ender_dragon.growl", "entity.ender_dragon.hurt", "entity.ender_dragon.shoot", "entity.ender_eye.launch",
                "entity.ender_pearl.throw", "entity.enderman.ambient", "entity.enderman.death", "entity.enderman.hurt", "entity.enderman.scream", "entity.enderman.stare", "entity.enderman.teleport", "entity.endermite.ambient",
                "entity.endermite.death", "entity.endermite.hurt", "entity.endermite.step", "entity.experience_bottle.throw", "entity.experience_orb.pickup", "entity.firework_rocket.blast", "entity.firework_rocket.blast_far", "entity.firework_rocket.large_blast",
                "entity.firework_rocket.large_blast_far", "entity.firework_rocket.launch", "entity.firework_rocket.shoot", "entity.firework_rocket.twinkle"
        );
        putSame(map,
                "entity.firework_rocket.twinkle_far", "entity.fishing_bobber.splash", "entity.fishing_bobber.throw", "entity.generic.big_fall", "entity.generic.burn", "entity.generic.death", "entity.generic.drink", "entity.generic.eat",
                "entity.generic.explode", "entity.generic.extinguish_fire", "entity.generic.hurt", "entity.generic.small_fall", "entity.generic.splash", "entity.generic.swim", "entity.ghast.ambient", "entity.ghast.death",
                "entity.ghast.hurt", "entity.ghast.scream", "entity.ghast.shoot", "entity.ghast.warn", "entity.guardian.ambient", "entity.guardian.ambient_land", "entity.guardian.attack", "entity.guardian.death",
                "entity.guardian.death_land", "entity.guardian.flop", "entity.guardian.hurt", "entity.guardian.hurt_land", "entity.horse.ambient", "entity.horse.angry", "entity.horse.armor", "entity.horse.breathe",
                "entity.horse.death", "entity.horse.eat", "entity.horse.gallop", "entity.horse.hurt", "entity.horse.jump", "entity.horse.land", "entity.horse.saddle", "entity.horse.step",
                "entity.horse.step_wood", "entity.hostile.big_fall", "entity.hostile.death", "entity.hostile.hurt", "entity.hostile.small_fall", "entity.hostile.splash", "entity.hostile.swim", "entity.iron_golem.attack",
                "entity.iron_golem.death", "entity.iron_golem.hurt", "entity.iron_golem.step", "entity.item.break", "entity.item.pickup", "entity.item_frame.add_item", "entity.item_frame.break", "entity.item_frame.place",
                "entity.item_frame.remove_item", "entity.item_frame.rotate_item", "entity.leash_knot.break", "entity.leash_knot.place", "entity.lightning_bolt.impact", "entity.lightning_bolt.thunder", "entity.lingering_potion.throw", "entity.magma_cube.death",
                "entity.magma_cube.death_small", "entity.magma_cube.hurt", "entity.magma_cube.hurt_small", "entity.magma_cube.jump", "entity.magma_cube.squish", "entity.magma_cube.squish_small", "entity.minecart.inside", "entity.minecart.riding",
                "entity.mooshroom.shear", "entity.mule.ambient", "entity.mule.death", "entity.mule.hurt", "entity.painting.break", "entity.painting.place", "entity.pig.ambient", "entity.pig.death",
                "entity.pig.hurt", "entity.pig.saddle", "entity.pig.step", "entity.player.attack.crit", "entity.player.attack.knockback", "entity.player.attack.nodamage", "entity.player.attack.strong", "entity.player.attack.sweep",
                "entity.player.attack.weak", "entity.player.big_fall", "entity.player.breath", "entity.player.burp", "entity.player.death", "entity.player.hurt", "entity.player.levelup", "entity.player.small_fall",
                "entity.player.splash", "entity.player.swim", "entity.rabbit.ambient", "entity.rabbit.attack"
        );
        putSame(map,
                "entity.rabbit.death", "entity.rabbit.hurt", "entity.rabbit.jump", "entity.sheep.ambient", "entity.sheep.death", "entity.sheep.hurt", "entity.sheep.shear", "entity.sheep.step",
                "entity.shulker.ambient", "entity.shulker.close", "entity.shulker.death", "entity.shulker.hurt", "entity.shulker.hurt_closed", "entity.shulker.open", "entity.shulker.shoot", "entity.shulker.teleport",
                "entity.shulker_bullet.hit", "entity.shulker_bullet.hurt", "entity.silverfish.ambient", "entity.silverfish.death", "entity.silverfish.hurt", "entity.silverfish.step", "entity.skeleton.ambient", "entity.skeleton.death",
                "entity.skeleton.hurt", "entity.skeleton.shoot", "entity.skeleton.step", "entity.skeleton_horse.ambient", "entity.skeleton_horse.death", "entity.skeleton_horse.hurt", "entity.slime.attack", "entity.slime.death",
                "entity.slime.death_small", "entity.slime.hurt", "entity.slime.hurt_small", "entity.slime.jump", "entity.slime.jump_small", "entity.slime.squish", "entity.slime.squish_small", "entity.snow_golem.ambient",
                "entity.snow_golem.death", "entity.snow_golem.hurt", "entity.snow_golem.shoot", "entity.snowball.throw", "entity.spider.ambient", "entity.spider.death", "entity.spider.hurt", "entity.spider.step",
                "entity.splash_potion.break", "entity.splash_potion.throw", "entity.squid.ambient", "entity.squid.death", "entity.squid.hurt", "entity.tnt.primed", "entity.villager.ambient", "entity.villager.death",
                "entity.villager.hurt", "entity.villager.no", "entity.villager.trade", "entity.villager.yes", "entity.witch.ambient", "entity.witch.death", "entity.witch.drink", "entity.witch.hurt",
                "entity.witch.throw", "entity.wither.ambient", "entity.wither.break_block", "entity.wither.death", "entity.wither.hurt", "entity.wither.shoot", "entity.wither.spawn", "entity.wolf.ambient",
                "entity.wolf.death", "entity.wolf.growl", "entity.wolf.howl", "entity.wolf.hurt", "entity.wolf.pant", "entity.wolf.shake", "entity.wolf.step", "entity.wolf.whine",
                "entity.zombie.ambient", "entity.zombie.attack_iron_door", "entity.zombie.attack_wooden_door", "entity.zombie.break_wooden_door", "entity.zombie.death", "entity.zombie.hurt", "entity.zombie.infect", "entity.zombie.step",
                "entity.zombie_horse.ambient", "entity.zombie_horse.death", "entity.zombie_horse.hurt", "entity.zombie_villager.ambient", "entity.zombie_villager.converted", "entity.zombie_villager.cure", "entity.zombie_villager.death", "entity.zombie_villager.hurt",
                "entity.zombie_villager.step", "entity.zombified_piglin.ambient", "entity.zombified_piglin.angry", "entity.zombified_piglin.death"
        );
        putSame(map,
                "entity.zombified_piglin.hurt", "item.armor.equip_chain", "item.armor.equip_diamond", "item.armor.equip_generic", "item.armor.equip_gold", "item.armor.equip_iron", "item.armor.equip_leather", "item.bottle.fill",
                "item.bottle.fill_dragonbreath", "item.bucket.empty", "item.bucket.empty_lava", "item.bucket.fill", "item.bucket.fill_lava", "item.chorus_fruit.teleport", "item.elytra.flying", "item.firecharge.use",
                "item.flintandsteel.use", "item.hoe.till", "item.shield.block", "item.shield.break", "item.shovel.flatten", "music.creative", "music.credits", "music.dragon",
                "music.end", "music.game", "music.menu", "music.nether.nether_wastes", "music_disc.11", "music_disc.13", "music_disc.blocks", "music_disc.cat",
                "music_disc.chirp", "music_disc.far", "music_disc.mall", "music_disc.mellohi", "music_disc.stal", "music_disc.strad", "music_disc.wait", "music_disc.ward",
                "ui.button.click", "weather.rain", "weather.rain.above"
        );
        map.put("block.cloth.break", "block.wool.break");
        map.put("block.cloth.fall", "block.wool.fall");
        map.put("block.cloth.hit", "block.wool.hit");
        map.put("block.cloth.place", "block.wool.place");
        map.put("block.cloth.step", "block.wool.step");
        map.put("block.enderchest.close", "block.ender_chest.close");
        map.put("block.enderchest.open", "block.ender_chest.open");
        map.put("block.metal_pressureplate.click_off", "block.metal_pressure_plate.click_off");
        map.put("block.metal_pressureplate.click_on", "block.metal_pressure_plate.click_on");
        map.put("block.note.basedrum", "block.note_block.basedrum");
        map.put("block.note.bass", "block.note_block.bass");
        map.put("block.note.harp", "block.note_block.harp");
        map.put("block.note.hat", "block.note_block.hat");
        map.put("block.note.pling", "block.note_block.pling");
        map.put("block.note.snare", "block.note_block.snare");
        map.put("block.slime.break", "block.slime_block.break");
        map.put("block.slime.fall", "block.slime_block.fall");
        map.put("block.slime.hit", "block.slime_block.hit");
        map.put("block.slime.place", "block.slime_block.place");
        map.put("block.slime.step", "block.slime_block.step");
        map.put("block.stone_pressureplate.click_off", "block.stone_pressure_plate.click_off");
        map.put("block.stone_pressureplate.click_on", "block.stone_pressure_plate.click_on");
        map.put("block.waterlily.place", "block.lily_pad.place");
        map.put("block.wood_button.click_off", "block.wooden_button.click_off");
        map.put("block.wood_button.click_on", "block.wooden_button.click_on");
        map.put("block.wood_pressureplate.click_off", "block.wooden_pressure_plate.click_off");
        map.put("block.wood_pressureplate.click_on", "block.wooden_pressure_plate.click_on");
        map.put("entity.armorstand.break", "entity.armor_stand.break");
        map.put("entity.armorstand.fall", "entity.armor_stand.fall");
        map.put("entity.armorstand.hit", "entity.armor_stand.hit");
        map.put("entity.armorstand.place", "entity.armor_stand.place");
        map.put("entity.bobber.splash", "entity.fishing_bobber.splash");
        map.put("entity.bobber.throw", "entity.fishing_bobber.throw");
        map.put("entity.enderdragon.ambient", "entity.ender_dragon.ambient");
        map.put("entity.enderdragon.death", "entity.ender_dragon.death");
        map.put("entity.enderdragon.flap", "entity.ender_dragon.flap");
        map.put("entity.enderdragon.growl", "entity.ender_dragon.growl");
        map.put("entity.enderdragon.hurt", "entity.ender_dragon.hurt");
        map.put("entity.enderdragon.shoot", "entity.ender_dragon.shoot");
        map.put("entity.enderdragon_fireball.explode", "entity.dragon_fireball.explode");
        map.put("entity.endereye.launch", "entity.ender_eye.launch");
        map.put("entity.endermen.ambient", "entity.enderman.ambient");
        map.put("entity.endermen.death", "entity.enderman.death");
        map.put("entity.endermen.hurt", "entity.enderman.hurt");
        map.put("entity.endermen.scream", "entity.enderman.scream");
        map.put("entity.endermen.stare", "entity.enderman.stare");
        map.put("entity.endermen.teleport", "entity.enderman.teleport");
        map.put("entity.enderpearl.throw", "entity.ender_pearl.throw");
        map.put("entity.experience_orb.touch", "entity.experience_orb.pickup");
        map.put("entity.firework.blast", "entity.firework_rocket.blast");
        map.put("entity.firework.blast_far", "entity.firework_rocket.blast_far");
        map.put("entity.firework.large_blast", "entity.firework_rocket.large_blast");
        map.put("entity.firework.large_blast_far", "entity.firework_rocket.large_blast_far");
        map.put("entity.firework.launch", "entity.firework_rocket.launch");
        map.put("entity.firework.shoot", "entity.firework_rocket.shoot");
        map.put("entity.firework.twinkle", "entity.firework_rocket.twinkle");
        map.put("entity.firework.twinkle_far", "entity.firework_rocket.twinkle_far");
        map.put("entity.irongolem.attack", "entity.iron_golem.attack");
        map.put("entity.irongolem.death", "entity.iron_golem.death");
        map.put("entity.irongolem.hurt", "entity.iron_golem.hurt");
        map.put("entity.irongolem.step", "entity.iron_golem.step");
        map.put("entity.itemframe.add_item", "entity.item_frame.add_item");
        map.put("entity.itemframe.break", "entity.item_frame.break");
        map.put("entity.itemframe.place", "entity.item_frame.place");
        map.put("entity.itemframe.remove_item", "entity.item_frame.remove_item");
        map.put("entity.itemframe.rotate_item", "entity.item_frame.rotate_item");
        map.put("entity.leashknot.break", "entity.leash_knot.break");
        map.put("entity.leashknot.place", "entity.leash_knot.place");
        map.put("entity.lightning.impact", "entity.lightning_bolt.impact");
        map.put("entity.lightning.thunder", "entity.lightning_bolt.thunder");
        map.put("entity.lingeringpotion.throw", "entity.lingering_potion.throw");
        map.put("entity.magmacube.death", "entity.magma_cube.death");
        map.put("entity.magmacube.hurt", "entity.magma_cube.hurt");
        map.put("entity.magmacube.jump", "entity.magma_cube.jump");
        map.put("entity.magmacube.squish", "entity.magma_cube.squish");
        map.put("entity.small_magmacube.death", "entity.magma_cube.death_small");
        map.put("entity.small_magmacube.hurt", "entity.magma_cube.hurt_small");
        map.put("entity.small_magmacube.squish", "entity.magma_cube.squish_small");
        map.put("entity.small_slime.death", "entity.slime.death_small");
        map.put("entity.small_slime.hurt", "entity.slime.hurt_small");
        map.put("entity.small_slime.jump", "entity.slime.jump_small");
        map.put("entity.small_slime.squish", "entity.slime.squish_small");
        map.put("entity.snowman.ambient", "entity.snow_golem.ambient");
        map.put("entity.snowman.death", "entity.snow_golem.death");
        map.put("entity.snowman.hurt", "entity.snow_golem.hurt");
        map.put("entity.snowman.shoot", "entity.snow_golem.shoot");
        map.put("entity.villager.trading", "entity.villager.trade");
        map.put("entity.zombie.attack_door_wood", "entity.zombie.attack_wooden_door");
        map.put("entity.zombie.break_door_wood", "entity.zombie.break_wooden_door");
        map.put("entity.zombie_pig.ambient", "entity.zombified_piglin.ambient");
        map.put("entity.zombie_pig.angry", "entity.zombified_piglin.angry");
        map.put("entity.zombie_pig.death", "entity.zombified_piglin.death");
        map.put("entity.zombie_pig.hurt", "entity.zombified_piglin.hurt");
        map.put("music.nether", "music.nether.nether_wastes");
        map.put("record.11", "music_disc.11");
        map.put("record.13", "music_disc.13");
        map.put("record.blocks", "music_disc.blocks");
        map.put("record.cat", "music_disc.cat");
        map.put("record.chirp", "music_disc.chirp");
        map.put("record.far", "music_disc.far");
        map.put("record.mall", "music_disc.mall");
        map.put("record.mellohi", "music_disc.mellohi");
        map.put("record.stal", "music_disc.stal");
        map.put("record.strad", "music_disc.strad");
        map.put("record.wait", "music_disc.wait");
        map.put("record.ward", "music_disc.ward");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyParticlesMap(map);
        removeAll(map, "blockcrack_", "blockdust_", "iconcrack_");
        putSame(map, "damage_indicator", "dragon_breath", "end_rod", "sweep_attack");
        map.put("blockcrack", "block");
        map.put("blockdust", "block");
        map.put("damageIndicator", "damage_indicator");
        map.put("dragonbreath", "dragon_breath");
        map.put("endRod", "end_rod");
        map.put("iconcrack", "item");
        map.put("sweepAttack", "sweep_attack");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyLootsMap(map);
        removeAll(map, "chests/jungle_temple_dispenser", "entities/armor_stand", "entities/ender_dragon", "entities/villager", "entities/wither", "entities/wither_boss");
        putSame(map,
                "blocks/beetroots", "blocks/chorus_flower", "blocks/chorus_plant", "blocks/dirt_path", "blocks/end_rod", "blocks/end_stone_bricks", "blocks/frosted_ice", "blocks/purpur_block",
                "blocks/purpur_pillar", "blocks/purpur_slab", "blocks/purpur_stairs", "chests/end_city_treasure", "chests/igloo_chest", "entities/elder_guardian", "entities/sheep/black", "entities/sheep/blue",
                "entities/sheep/brown", "entities/sheep/cyan", "entities/sheep/gray", "entities/sheep/green", "entities/sheep/light_blue", "entities/sheep/light_gray", "entities/sheep/lime", "entities/sheep/magenta",
                "entities/sheep/orange", "entities/sheep/pink", "entities/sheep/purple", "entities/sheep/red", "entities/sheep/white", "entities/sheep/yellow", "entities/shulker", "entities/skeleton_horse",
                "entities/wither_skeleton", "entities/zombie_horse"
        );
        map.put("entities/sheep/silver", "entities/sheep/light_gray");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyBiomesMap(map);
        removeAll(map,
                "badlands_plateau", "dark_forest_hills", "desert_lakes", "giant_spruce_taiga", "giant_spruce_taiga_hills", "giant_tree_taiga", "giant_tree_taiga_hills", "gravelly_mountains",
                "modified_badlands_plateau", "modified_gravelly_mountains", "modified_jungle", "modified_jungle_edge", "modified_wooded_badlands_plateau", "mountain_edge", "mountains", "mushroom_field_shore",
                "shattered_savanna", "shattered_savanna_plateau", "snowy_mountains", "snowy_taiga_hills", "snowy_taiga_mountains", "snowy_tundra", "stone_shore", "swamp_hills",
                "taiga_mountains", "tall_birch_forest", "tall_birch_hills", "wooded_badlands_plateau", "wooded_hills", "wooded_mountains"
        );
        putSame(map, "the_void");
        map.put("beaches", "beach");
        map.put("cold_beach", "snowy_beach");
        map.put("extreme_hills", "windswept_hills");
        map.put("extreme_hills_with_trees", "windswept_forest");
        map.put("forest_hills", "forest");
        map.put("hell", "nether_wastes");
        map.put("ice_flats", "snowy_plains");
        map.put("ice_mountains", "snowy_plains");
        map.put("mesa", "badlands");
        map.put("mesa_clear_rock", "badlands");
        map.put("mesa_rock", "wooded_badlands");
        map.put("mushroom_island", "mushroom_fields");
        map.put("mushroom_island_shore", "mushroom_fields");
        map.put("mutated_birch_forest", "old_growth_birch_forest");
        map.put("mutated_birch_forest_hills", "old_growth_birch_forest");
        map.put("mutated_desert", "desert");
        map.put("mutated_extreme_hills", "windswept_gravelly_hills");
        map.put("mutated_extreme_hills_with_trees", "windswept_gravelly_hills");
        map.put("mutated_forest", "flower_forest");
        map.put("mutated_ice_flats", "ice_spikes");
        map.put("mutated_jungle", "jungle");
        map.put("mutated_jungle_edge", "sparse_jungle");
        map.put("mutated_mesa", "eroded_badlands");
        map.put("mutated_mesa_clear_rock", "badlands");
        map.put("mutated_mesa_rock", "wooded_badlands");
        map.put("mutated_plains", "sunflower_plains");
        map.put("mutated_redwood_taiga", "old_growth_spruce_taiga");
        map.put("mutated_redwood_taiga_hills", "old_growth_spruce_taiga");
        map.put("mutated_roofed_forest", "dark_forest");
        map.put("mutated_savanna", "windswept_savanna");
        map.put("mutated_savanna_rock", "windswept_savanna");
        map.put("mutated_swampland", "swamp");
        map.put("mutated_taiga", "taiga");
        map.put("mutated_taiga_cold", "snowy_taiga");
        map.put("redwood_taiga", "old_growth_pine_taiga");
        map.put("redwood_taiga_hills", "old_growth_pine_taiga");
        map.put("roofed_forest", "dark_forest");
        map.put("savanna_rock", "savanna_plateau");
        map.put("sky", "the_end");
        map.put("smaller_extreme_hills", "windswept_hills");
        map.put("stone_beach", "stony_shore");
        map.put("swampland", "swamp");
        map.put("taiga_cold", "snowy_taiga");
        map.put("taiga_cold_hills", "snowy_taiga");
        map.put("void", "the_void");
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft180PlatformImpl.applyStructuresMap(map);
        putSame(map, "end_city", "igloo");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft172PlatformImpl.applyDataMap(map);
        map.put("generic.armor", "generic/armor");
        map.put("generic.attack_speed", "generic/attack_speed");
        map.put("generic.luck", "generic/luck");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable SoundsItem item;
        private @Nullable SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft100Platform.SoundsUi ui;
        private @Nullable SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft100PlatformImpl.SoundsAmbientImpl(this.nexo);
            }
            return this.ambient;
        }

        @Override
        public @NotNull SoundsBlock block() {
            if (this.block == null) {
                this.block = new SoundsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull SoundsEnchant enchant() {
            if (this.enchant == null) {
                this.enchant = new SoundsEnchantImpl(this.nexo);
            }
            return this.enchant;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull SoundsItem item() {
            if (this.item == null) {
                this.item = new SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull SoundsMusic music() {
            if (this.music == null) {
                this.music = new SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft172PlatformImpl.SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft100PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft172Platform.LootsGameplay gameplay;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull LootsBlock block() {
            if (this.block == null) {
                this.block = new LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft172Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft172PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft161Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable Minecraft161Platform.ImagesModels models;
        private @Nullable Minecraft161Platform.ImagesPainting painting;
        private @Nullable Minecraft161Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ImagesBlock block() {
            if (this.block == null) {
                this.block = new ImagesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new Minecraft161PlatformImpl.ImagesColormapImpl(this.nexo);
            }
            return this.colormap;
        }

        @Override
        public @NotNull Minecraft174Platform.ImagesEffect effect() {
            if (this.effect == null) {
                this.effect = new Minecraft174PlatformImpl.ImagesEffectImpl(this.nexo);
            }
            return this.effect;
        }

        @Override
        public @NotNull ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new ImagesEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft161PlatformImpl.ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft161PlatformImpl.ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull ImagesItem item() {
            if (this.item == null) {
                this.item = new ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft161PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft180Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft180PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft161PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft161PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft161PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

    }

    static class ModelsImpl implements Models {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ModelsBlock block() {
            if (this.block == null) {
                this.block = new ModelsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull ModelsItem item() {
            if (this.item == null) {
                this.item = new ModelsItemImpl(this.nexo);
            }
            return this.item;
        }

    }

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.BlockShapes blockShape;
        private @Nullable BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable FluidSounds fluidSound;
        private @Nullable SoundChannels soundChannel;
        private @Nullable Minecraft100Platform.BiomeColors biomeColor;
        private @Nullable Minecraft172Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft142Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft180Platform.RenderLayers renderLayer;
        private @Nullable ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft150Platform.Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new BlockSoundsImpl(this.nexo);
            }
            return this.blockSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockColors blockColor() {
            if (this.blockColor == null) {
                this.blockColor = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
            }
            return this.blockColor;
        }

        @Override
        public @NotNull BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new BlockMobilitiesImpl(this.nexo);
            }
            return this.blockMobility;
        }

        @Override
        public @NotNull Minecraft100Platform.ItemRarities itemRarity() {
            if (this.itemRarity == null) {
                this.itemRarity = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
            }
            return this.itemRarity;
        }

        @Override
        public @NotNull FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull Minecraft172Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
            }
            return this.biomeSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation() {
            if (this.biomePrecipitation == null) {
                this.biomePrecipitation = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
            }
            return this.biomePrecipitation;
        }

        @Override
        public @NotNull Minecraft142Platform.SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
            }
            return this.spawnCategory;
        }

        @Override
        public @NotNull Minecraft180Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new ModelTransformsImpl(this.nexo);
            }
            return this.modelTransform;
        }

        @Override
        public @NotNull Minecraft100Platform.ModelLights modelLight() {
            if (this.modelLight == null) {
                this.modelLight = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
            }
            return this.modelLight;
        }

        @Override
        public @NotNull Minecraft100Platform.LightLayers lightLayer() {
            if (this.lightLayer == null) {
                this.lightLayer = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
            }
            return this.lightLayer;
        }

        @Override
        public @NotNull Minecraft150Platform.Signals signal() {
            if (this.signal == null) {
                this.signal = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
            }
            return this.signal;
        }

    }

    static class ColorsImpl implements Colors {

        private @Nullable Minecraft100Platform.ColorsDye dye;
        private @Nullable Minecraft146Platform.ColorsFirework firework;
        private @Nullable ColorsMap map;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull Minecraft100Platform.ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new Minecraft100PlatformImpl.ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull Minecraft146Platform.ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new Minecraft146PlatformImpl.ColorsFireworkImpl();
            }
            return this.firework;
        }

        @Override
        public @NotNull ColorsMap map() {
            if (this.map == null) {
                this.map = new ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class BlocksImpl extends Minecraft180PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> beetroots() {
            return get("beetroots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chainCommandBlock() {
            return get("chain_command_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chorusFlower() {
            return get("chorus_flower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chorusPlant() {
            return get("chorus_plant");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dirtPath() {
            return get("dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endGateway() {
            return get("end_gateway");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endRod() {
            return get("end_rod");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBricks() {
            return get("end_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> frostedIce() {
            return get("frosted_ice");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurBlock() {
            return get("purpur_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurPillar() {
            return get("purpur_pillar");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurSlab() {
            return get("purpur_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpurStairs() {
            return get("purpur_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> repeatingCommandBlock() {
            return get("repeating_command_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> structureBlock() {
            return get("structure_block");
        }

    }

    static class ItemsImpl extends Minecraft180PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaBoat() {
            return get("acacia_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beetroot() {
            return get("beetroot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beetrootSeeds() {
            return get("beetroot_seeds");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beetrootSoup() {
            return get("beetroot_soup");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchBoat() {
            return get("birch_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chainCommandBlock() {
            return get("chain_command_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chorusFlower() {
            return get("chorus_flower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chorusFruit() {
            return get("chorus_fruit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chorusPlant() {
            return get("chorus_plant");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakBoat() {
            return get("dark_oak_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dirtPath() {
            return get("dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dragonBreath() {
            return get("dragon_breath");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> elytra() {
            return get("elytra");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endCrystal() {
            return get("end_crystal");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endRod() {
            return get("end_rod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBricks() {
            return get("end_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleBoat() {
            return get("jungle_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lingeringPotion() {
            return get("lingering_potion");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poppedChorusFruit() {
            return get("popped_chorus_fruit");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurBlock() {
            return get("purpur_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurPillar() {
            return get("purpur_pillar");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurSlab() {
            return get("purpur_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpurStairs() {
            return get("purpur_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> repeatingCommandBlock() {
            return get("repeating_command_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shield() {
            return get("shield");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spectralArrow() {
            return get("spectral_arrow");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> splashPotion() {
            return get("splash_potion");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceBoat() {
            return get("spruce_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tippedArrow() {
            return get("tipped_arrow");
        }

    }

    static class EntitiesImpl extends Minecraft182PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> dragonFireball() {
            return get("dragon_fireball");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> experienceOrb() {
            return get("experience_orb");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> shulker() {
            return get("shulker");
        }

    }

    static class SoundsBlockImpl extends Minecraft172PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilBreak() {
            return get("block.anvil.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilFall() {
            return get("block.anvil.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilHit() {
            return get("block.anvil.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilPlace() {
            return get("block.anvil.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> anvilStep() {
            return get("block.anvil.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brewingStandBrew() {
            return get("block.brewing_stand.brew");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chestLocked() {
            return get("block.chest.locked");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chorusFlowerDeath() {
            return get("block.chorus_flower.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chorusFlowerGrow() {
            return get("block.chorus_flower.grow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> comparatorClick() {
            return get("block.comparator.click");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dispenserDispense() {
            return get("block.dispenser.dispense");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dispenserFail() {
            return get("block.dispenser.fail");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dispenserLaunch() {
            return get("block.dispenser.launch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endGatewaySpawn() {
            return get("block.end_gateway.spawn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderChestClose() {
            return get("block.ender_chest.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderChestOpen() {
            return get("block.ender_chest.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fenceGateClose() {
            return get("block.fence_gate.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fenceGateOpen() {
            return get("block.fence_gate.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireExtinguish() {
            return get("block.fire.extinguish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> furnaceFireCrackle() {
            return get("block.furnace.fire_crackle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glassFall() {
            return get("block.glass.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glassHit() {
            return get("block.glass.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glassPlace() {
            return get("block.glass.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glassStep() {
            return get("block.glass.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> grassFall() {
            return get("block.grass.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> grassHit() {
            return get("block.grass.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> grassPlace() {
            return get("block.grass.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gravelFall() {
            return get("block.gravel.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gravelHit() {
            return get("block.gravel.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gravelPlace() {
            return get("block.gravel.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironDoorClose() {
            return get("block.iron_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironDoorOpen() {
            return get("block.iron_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironTrapdoorClose() {
            return get("block.iron_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironTrapdoorOpen() {
            return get("block.iron_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ladderBreak() {
            return get("block.ladder.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ladderFall() {
            return get("block.ladder.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ladderHit() {
            return get("block.ladder.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ladderPlace() {
            return get("block.ladder.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leverClick() {
            return get("block.lever.click");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lilyPadPlace() {
            return get("block.lily_pad.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> metalBreak() {
            return get("block.metal.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> metalFall() {
            return get("block.metal.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> metalHit() {
            return get("block.metal.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> metalPlace() {
            return get("block.metal.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> metalStep() {
            return get("block.metal.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> metalPressurePlateClickOff() {
            return get("block.metal_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> metalPressurePlateClickOn() {
            return get("block.metal_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> redstoneTorchBurnout() {
            return get("block.redstone_torch.burnout");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sandFall() {
            return get("block.sand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sandHit() {
            return get("block.sand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sandPlace() {
            return get("block.sand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeBlockBreak() {
            return get("block.slime_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeBlockFall() {
            return get("block.slime_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeBlockHit() {
            return get("block.slime_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeBlockPlace() {
            return get("block.slime_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeBlockStep() {
            return get("block.slime_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowFall() {
            return get("block.snow.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowHit() {
            return get("block.snow.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowPlace() {
            return get("block.snow.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stoneFall() {
            return get("block.stone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stoneHit() {
            return get("block.stone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stonePlace() {
            return get("block.stone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stoneButtonClickOff() {
            return get("block.stone_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stoneButtonClickOn() {
            return get("block.stone_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stonePressurePlateClickOff() {
            return get("block.stone_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stonePressurePlateClickOn() {
            return get("block.stone_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tripwireAttach() {
            return get("block.tripwire.attach");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tripwireClickOff() {
            return get("block.tripwire.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tripwireClickOn() {
            return get("block.tripwire.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tripwireDetach() {
            return get("block.tripwire.detach");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodFall() {
            return get("block.wood.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodHit() {
            return get("block.wood.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodPlace() {
            return get("block.wood.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenButtonClickOff() {
            return get("block.wooden_button.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenButtonClickOn() {
            return get("block.wooden_button.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenPressurePlateClickOff() {
            return get("block.wooden_pressure_plate.click_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenPressurePlateClickOn() {
            return get("block.wooden_pressure_plate.click_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenTrapdoorClose() {
            return get("block.wooden_trapdoor.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenTrapdoorOpen() {
            return get("block.wooden_trapdoor.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woolFall() {
            return get("block.wool.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woolHit() {
            return get("block.wool.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woolPlace() {
            return get("block.wool.place");
        }

    }

    static class SoundsEnchantImpl implements SoundsEnchant {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsEnchantImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> thornsHit() {
            return get("enchant.thorns.hit");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsEntityImpl extends Minecraft180PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorStandBreak() {
            return get("entity.armor_stand.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorStandFall() {
            return get("entity.armor_stand.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorStandHit() {
            return get("entity.armor_stand.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorStandPlace() {
            return get("entity.armor_stand.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blazeBurn() {
            return get("entity.blaze.burn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blazeShoot() {
            return get("entity.blaze.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catDeath() {
            return get("entity.cat.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenDeath() {
            return get("entity.chicken.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowDeath() {
            return get("entity.cow.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowMilk() {
            return get("entity.cow.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> donkeyChest() {
            return get("entity.donkey.chest");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dragonFireballExplode() {
            return get("entity.dragon_fireball.explode");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eggThrow() {
            return get("entity.egg.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianAmbientLand() {
            return get("entity.elder_guardian.ambient_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianDeathLand() {
            return get("entity.elder_guardian.death_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elderGuardianHurtLand() {
            return get("entity.elder_guardian.hurt_land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderDragonAmbient() {
            return get("entity.ender_dragon.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderDragonShoot() {
            return get("entity.ender_dragon.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderEyeLaunch() {
            return get("entity.ender_eye.launch");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> enderPearlThrow() {
            return get("entity.ender_pearl.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermiteAmbient() {
            return get("entity.endermite.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermiteDeath() {
            return get("entity.endermite.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermiteHurt() {
            return get("entity.endermite.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermiteStep() {
            return get("entity.endermite.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> experienceBottleThrow() {
            return get("entity.experience_bottle.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketShoot() {
            return get("entity.firework_rocket.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fishingBobberSplash() {
            return get("entity.fishing_bobber.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fishingBobberThrow() {
            return get("entity.fishing_bobber.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericBurn() {
            return get("entity.generic.burn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericExtinguishFire() {
            return get("entity.generic.extinguish_fire");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseEat() {
            return get("entity.horse.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemFrameAddItem() {
            return get("entity.item_frame.add_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemFrameBreak() {
            return get("entity.item_frame.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemFramePlace() {
            return get("entity.item_frame.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemFrameRemoveItem() {
            return get("entity.item_frame.remove_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemFrameRotateItem() {
            return get("entity.item_frame.rotate_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leashKnotBreak() {
            return get("entity.leash_knot.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leashKnotPlace() {
            return get("entity.leash_knot.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lightningBoltImpact() {
            return get("entity.lightning_bolt.impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lingeringPotionThrow() {
            return get("entity.lingering_potion.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> magmaCubeDeath() {
            return get("entity.magma_cube.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> magmaCubeDeathSmall() {
            return get("entity.magma_cube.death_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> magmaCubeHurt() {
            return get("entity.magma_cube.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> magmaCubeHurtSmall() {
            return get("entity.magma_cube.hurt_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mooshroomShear() {
            return get("entity.mooshroom.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muleAmbient() {
            return get("entity.mule.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muleDeath() {
            return get("entity.mule.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> muleHurt() {
            return get("entity.mule.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> paintingBreak() {
            return get("entity.painting.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> paintingPlace() {
            return get("entity.painting.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigHurt() {
            return get("entity.pig.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigSaddle() {
            return get("entity.pig.saddle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerAttackCrit() {
            return get("entity.player.attack.crit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerAttackKnockback() {
            return get("entity.player.attack.knockback");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerAttackNodamage() {
            return get("entity.player.attack.nodamage");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerAttackStrong() {
            return get("entity.player.attack.strong");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerAttackSweep() {
            return get("entity.player.attack.sweep");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerAttackWeak() {
            return get("entity.player.attack.weak");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerBreath() {
            return get("entity.player.breath");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rabbitAttack() {
            return get("entity.rabbit.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sheepDeath() {
            return get("entity.sheep.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sheepHurt() {
            return get("entity.sheep.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerAmbient() {
            return get("entity.shulker.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerClose() {
            return get("entity.shulker.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerDeath() {
            return get("entity.shulker.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerHurt() {
            return get("entity.shulker.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerHurtClosed() {
            return get("entity.shulker.hurt_closed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerOpen() {
            return get("entity.shulker.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerShoot() {
            return get("entity.shulker.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerTeleport() {
            return get("entity.shulker.teleport");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerBulletHit() {
            return get("entity.shulker_bullet.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shulkerBulletHurt() {
            return get("entity.shulker_bullet.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonShoot() {
            return get("entity.skeleton.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeDeath() {
            return get("entity.slime.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeDeathSmall() {
            return get("entity.slime.death_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeHurt() {
            return get("entity.slime.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeHurtSmall() {
            return get("entity.slime.hurt_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeJump() {
            return get("entity.slime.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeJumpSmall() {
            return get("entity.slime.jump_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeSquishSmall() {
            return get("entity.slime.squish_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowGolemAmbient() {
            return get("entity.snow_golem.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowGolemDeath() {
            return get("entity.snow_golem.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowGolemHurt() {
            return get("entity.snow_golem.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowGolemShoot() {
            return get("entity.snow_golem.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> snowballThrow() {
            return get("entity.snowball.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spiderHurt() {
            return get("entity.spider.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> splashPotionThrow() {
            return get("entity.splash_potion.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> squidAmbient() {
            return get("entity.squid.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> squidDeath() {
            return get("entity.squid.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> squidHurt() {
            return get("entity.squid.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witchAmbient() {
            return get("entity.witch.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witchDeath() {
            return get("entity.witch.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witchDrink() {
            return get("entity.witch.drink");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witchHurt() {
            return get("entity.witch.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witchThrow() {
            return get("entity.witch.throw");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witherBreakBlock() {
            return get("entity.wither.break_block");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieVillagerAmbient() {
            return get("entity.zombie_villager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieVillagerDeath() {
            return get("entity.zombie_villager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieVillagerHurt() {
            return get("entity.zombie_villager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieVillagerStep() {
            return get("entity.zombie_villager.step");
        }

    }

    static class SoundsItemImpl extends Minecraft180PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipChain() {
            return get("item.armor.equip_chain");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipDiamond() {
            return get("item.armor.equip_diamond");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipGeneric() {
            return get("item.armor.equip_generic");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipGold() {
            return get("item.armor.equip_gold");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipIron() {
            return get("item.armor.equip_iron");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipLeather() {
            return get("item.armor.equip_leather");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bottleFill() {
            return get("item.bottle.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bottleFillDragonbreath() {
            return get("item.bottle.fill_dragonbreath");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketEmpty() {
            return get("item.bucket.empty");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketEmptyLava() {
            return get("item.bucket.empty_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketFill() {
            return get("item.bucket.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketFillLava() {
            return get("item.bucket.fill_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chorusFruitTeleport() {
            return get("item.chorus_fruit.teleport");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> elytraFlying() {
            return get("item.elytra.flying");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hoeTill() {
            return get("item.hoe.till");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shieldBlock() {
            return get("item.shield.block");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shieldBreak() {
            return get("item.shield.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shovelFlatten() {
            return get("item.shovel.flatten");
        }

    }

    static class SoundsMusicImpl extends Minecraft172PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherNetherWastes() {
            return get("music.nether.nether_wastes");
        }

    }

    static class SoundsWeatherImpl extends Minecraft100PlatformImpl.SoundsWeatherImpl implements SoundsWeather {

        public SoundsWeatherImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rainAbove() {
            return get("weather.rain.above");
        }

    }

    static class ParticlesImpl extends Minecraft180PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> damageIndicator() {
            return get("damage_indicator");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dragonBreath() {
            return get("dragon_breath");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> endRod() {
            return get("end_rod");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sweepAttack() {
            return get("sweep_attack");
        }

    }

    static class LootsBlockImpl extends Minecraft180PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> beetroots() {
            return get("blocks/beetroots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chorusFlower() {
            return get("blocks/chorus_flower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chorusPlant() {
            return get("blocks/chorus_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dirtPath() {
            return get("blocks/dirt_path");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endRod() {
            return get("blocks/end_rod");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endStoneBricks() {
            return get("blocks/end_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> frostedIce() {
            return get("blocks/frosted_ice");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpurBlock() {
            return get("blocks/purpur_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpurPillar() {
            return get("blocks/purpur_pillar");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpurSlab() {
            return get("blocks/purpur_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpurStairs() {
            return get("blocks/purpur_stairs");
        }

    }

    static class LootsChestImpl extends Minecraft161PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endCityTreasure() {
            return get("chests/end_city_treasure");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> iglooChest() {
            return get("chests/igloo_chest");
        }

    }

    static class LootsEntityImpl extends Minecraft180PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> elderGuardian() {
            return get("entities/elder_guardian");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepBlack() {
            return get("entities/sheep/black");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepBlue() {
            return get("entities/sheep/blue");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepBrown() {
            return get("entities/sheep/brown");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepCyan() {
            return get("entities/sheep/cyan");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepGray() {
            return get("entities/sheep/gray");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepGreen() {
            return get("entities/sheep/green");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepLightBlue() {
            return get("entities/sheep/light_blue");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepLightGray() {
            return get("entities/sheep/light_gray");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepLime() {
            return get("entities/sheep/lime");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepMagenta() {
            return get("entities/sheep/magenta");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepOrange() {
            return get("entities/sheep/orange");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepPink() {
            return get("entities/sheep/pink");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepPurple() {
            return get("entities/sheep/purple");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepRed() {
            return get("entities/sheep/red");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepWhite() {
            return get("entities/sheep/white");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheepYellow() {
            return get("entities/sheep/yellow");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shulker() {
            return get("entities/shulker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> skeletonHorse() {
            return get("entities/skeleton_horse");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> witherSkeleton() {
            return get("entities/wither_skeleton");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombieHorse() {
            return get("entities/zombie_horse");
        }

    }

    static class BiomesImpl extends Minecraft180PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> theVoid() {
            return get("the_void");
        }

    }

    static class StructuresImpl extends Minecraft180PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> endCity() {
            return get("end_city");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> igloo() {
            return get("igloo");
        }

    }

    static class AttributesImpl extends Minecraft172PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericArmor() {
            return getDouble("generic/armor");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericAttackSpeed() {
            return getDouble("generic/attack_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericLuck() {
            return getDouble("generic/luck");
        }

    }

    static class ImagesBlockImpl extends Minecraft180PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage0() {
            return get("textures/block/beetroots_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage1() {
            return get("textures/block/beetroots_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage2() {
            return get("textures/block/beetroots_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootsStage3() {
            return get("textures/block/beetroots_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> chainCommandBlockBack() {
            return get("textures/block/chain_command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> chainCommandBlockConditional() {
            return get("textures/block/chain_command_block_conditional.png");
        }

        @Override
        public @Nullable Resource<Image> chainCommandBlockFront() {
            return get("textures/block/chain_command_block_front.png");
        }

        @Override
        public @Nullable Resource<Image> chainCommandBlockSide() {
            return get("textures/block/chain_command_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> chorusFlower() {
            return get("textures/block/chorus_flower.png");
        }

        @Override
        public @Nullable Resource<Image> chorusFlowerDead() {
            return get("textures/block/chorus_flower_dead.png");
        }

        @Override
        public @Nullable Resource<Image> chorusPlant() {
            return get("textures/block/chorus_plant.png");
        }

        @Override
        public @Nullable Resource<Image> commandBlockBack() {
            return get("textures/block/command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> commandBlockConditional() {
            return get("textures/block/command_block_conditional.png");
        }

        @Override
        public @Nullable Resource<Image> commandBlockFront() {
            return get("textures/block/command_block_front.png");
        }

        @Override
        public @Nullable Resource<Image> commandBlockSide() {
            return get("textures/block/command_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> debug() {
            return get("textures/block/debug.png");
        }

        @Override
        public @Nullable Resource<Image> debug2() {
            return get("textures/block/debug2.png");
        }

        @Override
        public @Nullable Resource<Image> endBricks() {
            return get("textures/block/end_stone_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> endRod() {
            return get("textures/block/end_rod.png");
        }

        @Override
        public @Nullable Resource<Image> frostedIce0() {
            return get("textures/block/frosted_ice_0.png");
        }

        @Override
        public @Nullable Resource<Image> frostedIce1() {
            return get("textures/block/frosted_ice_1.png");
        }

        @Override
        public @Nullable Resource<Image> frostedIce2() {
            return get("textures/block/frosted_ice_2.png");
        }

        @Override
        public @Nullable Resource<Image> frostedIce3() {
            return get("textures/block/frosted_ice_3.png");
        }

        @Override
        public @Nullable Resource<Image> grassPathSide() {
            return get("textures/block/dirt_path_side.png");
        }

        @Override
        public @Nullable Resource<Image> grassPathTop() {
            return get("textures/block/dirt_path_top.png");
        }

        @Override
        public @Nullable Resource<Image> purpurBlock() {
            return get("textures/block/purpur_block.png");
        }

        @Override
        public @Nullable Resource<Image> purpurPillar() {
            return get("textures/block/purpur_pillar.png");
        }

        @Override
        public @Nullable Resource<Image> purpurPillarTop() {
            return get("textures/block/purpur_pillar_top.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDustDot() {
            return get("textures/block/redstone_dust_dot.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDustLine0() {
            return get("textures/block/redstone_dust_line0.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDustLine1() {
            return get("textures/block/redstone_dust_line1.png");
        }

        @Override
        public @Nullable Resource<Image> redstoneDustOverlay() {
            return get("textures/block/redstone_dust_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> repeatingCommandBlockBack() {
            return get("textures/block/repeating_command_block_back.png");
        }

        @Override
        public @Nullable Resource<Image> repeatingCommandBlockConditional() {
            return get("textures/block/repeating_command_block_conditional.png");
        }

        @Override
        public @Nullable Resource<Image> repeatingCommandBlockFront() {
            return get("textures/block/repeating_command_block_front.png");
        }

        @Override
        public @Nullable Resource<Image> repeatingCommandBlockSide() {
            return get("textures/block/repeating_command_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> structureBlock() {
            return get("textures/block/structure_block.png");
        }

        @Override
        public @Nullable Resource<Image> structureBlockCorner() {
            return get("textures/block/structure_block_corner.png");
        }

        @Override
        public @Nullable Resource<Image> structureBlockData() {
            return get("textures/block/structure_block_data.png");
        }

        @Override
        public @Nullable Resource<Image> structureBlockLoad() {
            return get("textures/block/structure_block_load.png");
        }

        @Override
        public @Nullable Resource<Image> structureBlockSave() {
            return get("textures/block/structure_block_save.png");
        }

        @Override
        public @Nullable Resource<Image> waterOverlay() {
            return get("textures/block/water_overlay.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft180PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> boatBoatAcacia() {
            return get("textures/entity/boat/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> boatBoatBirch() {
            return get("textures/entity/boat/birch.png");
        }

        @Override
        public @Nullable Resource<Image> boatBoatDarkoak() {
            return get("textures/entity/boat/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> boatBoatJungle() {
            return get("textures/entity/boat/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> boatBoatOak() {
            return get("textures/entity/boat/oak.png");
        }

        @Override
        public @Nullable Resource<Image> boatBoatSpruce() {
            return get("textures/entity/boat/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> elytra() {
            return get("textures/entity/elytra.png");
        }

        @Override
        public @Nullable Resource<Image> endGatewayBeam() {
            return get("textures/entity/end_gateway_beam.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonDragonFireball() {
            return get("textures/entity/enderdragon/dragon_fireball.png");
        }

        @Override
        public @Nullable Resource<Image> projectilesArrow() {
            return get("textures/entity/projectiles/arrow.png");
        }

        @Override
        public @Nullable Resource<Image> projectilesSpectralArrow() {
            return get("textures/entity/projectiles/spectral_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> projectilesTippedArrow() {
            return get("textures/entity/projectiles/tipped_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> shieldBase() {
            return get("textures/entity/shield/base.png");
        }

        @Override
        public @Nullable Resource<Image> shieldBorder() {
            return get("textures/entity/shield/border.png");
        }

        @Override
        public @Nullable Resource<Image> shieldBricks() {
            return get("textures/entity/shield/bricks.png");
        }

        @Override
        public @Nullable Resource<Image> shieldCircle() {
            return get("textures/entity/shield/circle.png");
        }

        @Override
        public @Nullable Resource<Image> shieldCreeper() {
            return get("textures/entity/shield/creeper.png");
        }

        @Override
        public @Nullable Resource<Image> shieldCross() {
            return get("textures/entity/shield/cross.png");
        }

        @Override
        public @Nullable Resource<Image> shieldCurlyBorder() {
            return get("textures/entity/shield/curly_border.png");
        }

        @Override
        public @Nullable Resource<Image> shieldDiagonalLeft() {
            return get("textures/entity/shield/diagonal_left.png");
        }

        @Override
        public @Nullable Resource<Image> shieldDiagonalRight() {
            return get("textures/entity/shield/diagonal_right.png");
        }

        @Override
        public @Nullable Resource<Image> shieldDiagonalUpLeft() {
            return get("textures/entity/shield/diagonal_up_left.png");
        }

        @Override
        public @Nullable Resource<Image> shieldDiagonalUpRight() {
            return get("textures/entity/shield/diagonal_up_right.png");
        }

        @Override
        public @Nullable Resource<Image> shieldFlower() {
            return get("textures/entity/shield/flower.png");
        }

        @Override
        public @Nullable Resource<Image> shieldGradient() {
            return get("textures/entity/shield/gradient.png");
        }

        @Override
        public @Nullable Resource<Image> shieldGradientUp() {
            return get("textures/entity/shield/gradient_up.png");
        }

        @Override
        public @Nullable Resource<Image> shieldHalfHorizontal() {
            return get("textures/entity/shield/half_horizontal.png");
        }

        @Override
        public @Nullable Resource<Image> shieldHalfHorizontalBottom() {
            return get("textures/entity/shield/half_horizontal_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> shieldHalfVertical() {
            return get("textures/entity/shield/half_vertical.png");
        }

        @Override
        public @Nullable Resource<Image> shieldHalfVerticalRight() {
            return get("textures/entity/shield/half_vertical_right.png");
        }

        @Override
        public @Nullable Resource<Image> shieldMojang() {
            return get("textures/entity/shield/mojang.png");
        }

        @Override
        public @Nullable Resource<Image> shieldRhombus() {
            return get("textures/entity/shield/rhombus.png");
        }

        @Override
        public @Nullable Resource<Image> shieldSkull() {
            return get("textures/entity/shield/skull.png");
        }

        @Override
        public @Nullable Resource<Image> shieldSmallStripes() {
            return get("textures/entity/shield/small_stripes.png");
        }

        @Override
        public @Nullable Resource<Image> shieldSquareBottomLeft() {
            return get("textures/entity/shield/square_bottom_left.png");
        }

        @Override
        public @Nullable Resource<Image> shieldSquareBottomRight() {
            return get("textures/entity/shield/square_bottom_right.png");
        }

        @Override
        public @Nullable Resource<Image> shieldSquareTopLeft() {
            return get("textures/entity/shield/square_top_left.png");
        }

        @Override
        public @Nullable Resource<Image> shieldSquareTopRight() {
            return get("textures/entity/shield/square_top_right.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStraightCross() {
            return get("textures/entity/shield/straight_cross.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeBottom() {
            return get("textures/entity/shield/stripe_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeCenter() {
            return get("textures/entity/shield/stripe_center.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeDownleft() {
            return get("textures/entity/shield/stripe_downleft.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeDownright() {
            return get("textures/entity/shield/stripe_downright.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeLeft() {
            return get("textures/entity/shield/stripe_left.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeMiddle() {
            return get("textures/entity/shield/stripe_middle.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeRight() {
            return get("textures/entity/shield/stripe_right.png");
        }

        @Override
        public @Nullable Resource<Image> shieldStripeTop() {
            return get("textures/entity/shield/stripe_top.png");
        }

        @Override
        public @Nullable Resource<Image> shieldTriangleBottom() {
            return get("textures/entity/shield/triangle_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> shieldTriangleTop() {
            return get("textures/entity/shield/triangle_top.png");
        }

        @Override
        public @Nullable Resource<Image> shieldTrianglesBottom() {
            return get("textures/entity/shield/triangles_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> shieldTrianglesTop() {
            return get("textures/entity/shield/triangles_top.png");
        }

        @Override
        public @Nullable Resource<Image> shieldBase2() {
            return get("textures/entity/shield_base.png");
        }

        @Override
        public @Nullable Resource<Image> shieldBaseNopattern() {
            return get("textures/entity/shield_base_nopattern.png");
        }

        @Override
        public @Nullable Resource<Image> shulkerEndergolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shulkerSpark() {
            return get("textures/entity/shulker/spark.png");
        }

        @Override
        public @Nullable Resource<Image> sweep() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerZombieButcher() {
            return get("textures/entity/zombie_villager/profession/butcher.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerZombieFarmer() {
            return get("textures/entity/zombie_villager/profession/farmer.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerZombieLibrarian() {
            return get("textures/entity/zombie_villager/profession/librarian.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerZombiePriest() {
            return get("textures/entity/zombie_villager/profession/cleric.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerZombieSmith() {
            return get("textures/entity/zombie_villager/profession/weaponsmith.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerZombieVillager() {
            return get("textures/entity/zombie_villager/zombie_villager.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft180PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> worldSelection() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft180PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaBoat() {
            return get("textures/item/acacia_boat.png");
        }

        @Override
        public @Nullable Resource<Image> beetroot() {
            return get("textures/item/beetroot.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootSeeds() {
            return get("textures/item/beetroot_seeds.png");
        }

        @Override
        public @Nullable Resource<Image> beetrootSoup() {
            return get("textures/item/beetroot_soup.png");
        }

        @Override
        public @Nullable Resource<Image> birchBoat() {
            return get("textures/item/birch_boat.png");
        }

        @Override
        public @Nullable Resource<Image> brokenElytra() {
            return get("textures/item/broken_elytra.png");
        }

        @Override
        public @Nullable Resource<Image> chorusFruit() {
            return get("textures/item/chorus_fruit.png");
        }

        @Override
        public @Nullable Resource<Image> chorusFruitPopped() {
            return get("textures/item/popped_chorus_fruit.png");
        }

        @Override
        public @Nullable Resource<Image> clock00() {
            return get("textures/item/clock_00.png");
        }

        @Override
        public @Nullable Resource<Image> clock01() {
            return get("textures/item/clock_01.png");
        }

        @Override
        public @Nullable Resource<Image> clock02() {
            return get("textures/item/clock_02.png");
        }

        @Override
        public @Nullable Resource<Image> clock03() {
            return get("textures/item/clock_03.png");
        }

        @Override
        public @Nullable Resource<Image> clock04() {
            return get("textures/item/clock_04.png");
        }

        @Override
        public @Nullable Resource<Image> clock05() {
            return get("textures/item/clock_05.png");
        }

        @Override
        public @Nullable Resource<Image> clock06() {
            return get("textures/item/clock_06.png");
        }

        @Override
        public @Nullable Resource<Image> clock07() {
            return get("textures/item/clock_07.png");
        }

        @Override
        public @Nullable Resource<Image> clock08() {
            return get("textures/item/clock_08.png");
        }

        @Override
        public @Nullable Resource<Image> clock09() {
            return get("textures/item/clock_09.png");
        }

        @Override
        public @Nullable Resource<Image> clock10() {
            return get("textures/item/clock_10.png");
        }

        @Override
        public @Nullable Resource<Image> clock11() {
            return get("textures/item/clock_11.png");
        }

        @Override
        public @Nullable Resource<Image> clock12() {
            return get("textures/item/clock_12.png");
        }

        @Override
        public @Nullable Resource<Image> clock13() {
            return get("textures/item/clock_13.png");
        }

        @Override
        public @Nullable Resource<Image> clock14() {
            return get("textures/item/clock_14.png");
        }

        @Override
        public @Nullable Resource<Image> clock15() {
            return get("textures/item/clock_15.png");
        }

        @Override
        public @Nullable Resource<Image> clock16() {
            return get("textures/item/clock_16.png");
        }

        @Override
        public @Nullable Resource<Image> clock17() {
            return get("textures/item/clock_17.png");
        }

        @Override
        public @Nullable Resource<Image> clock18() {
            return get("textures/item/clock_18.png");
        }

        @Override
        public @Nullable Resource<Image> clock19() {
            return get("textures/item/clock_19.png");
        }

        @Override
        public @Nullable Resource<Image> clock20() {
            return get("textures/item/clock_20.png");
        }

        @Override
        public @Nullable Resource<Image> clock21() {
            return get("textures/item/clock_21.png");
        }

        @Override
        public @Nullable Resource<Image> clock22() {
            return get("textures/item/clock_22.png");
        }

        @Override
        public @Nullable Resource<Image> clock23() {
            return get("textures/item/clock_23.png");
        }

        @Override
        public @Nullable Resource<Image> clock24() {
            return get("textures/item/clock_24.png");
        }

        @Override
        public @Nullable Resource<Image> clock25() {
            return get("textures/item/clock_25.png");
        }

        @Override
        public @Nullable Resource<Image> clock26() {
            return get("textures/item/clock_26.png");
        }

        @Override
        public @Nullable Resource<Image> clock27() {
            return get("textures/item/clock_27.png");
        }

        @Override
        public @Nullable Resource<Image> clock28() {
            return get("textures/item/clock_28.png");
        }

        @Override
        public @Nullable Resource<Image> clock29() {
            return get("textures/item/clock_29.png");
        }

        @Override
        public @Nullable Resource<Image> clock30() {
            return get("textures/item/clock_30.png");
        }

        @Override
        public @Nullable Resource<Image> clock31() {
            return get("textures/item/clock_31.png");
        }

        @Override
        public @Nullable Resource<Image> clock32() {
            return get("textures/item/clock_32.png");
        }

        @Override
        public @Nullable Resource<Image> clock33() {
            return get("textures/item/clock_33.png");
        }

        @Override
        public @Nullable Resource<Image> clock34() {
            return get("textures/item/clock_34.png");
        }

        @Override
        public @Nullable Resource<Image> clock35() {
            return get("textures/item/clock_35.png");
        }

        @Override
        public @Nullable Resource<Image> clock36() {
            return get("textures/item/clock_36.png");
        }

        @Override
        public @Nullable Resource<Image> clock37() {
            return get("textures/item/clock_37.png");
        }

        @Override
        public @Nullable Resource<Image> clock38() {
            return get("textures/item/clock_38.png");
        }

        @Override
        public @Nullable Resource<Image> clock39() {
            return get("textures/item/clock_39.png");
        }

        @Override
        public @Nullable Resource<Image> clock40() {
            return get("textures/item/clock_40.png");
        }

        @Override
        public @Nullable Resource<Image> clock41() {
            return get("textures/item/clock_41.png");
        }

        @Override
        public @Nullable Resource<Image> clock42() {
            return get("textures/item/clock_42.png");
        }

        @Override
        public @Nullable Resource<Image> clock43() {
            return get("textures/item/clock_43.png");
        }

        @Override
        public @Nullable Resource<Image> clock44() {
            return get("textures/item/clock_44.png");
        }

        @Override
        public @Nullable Resource<Image> clock45() {
            return get("textures/item/clock_45.png");
        }

        @Override
        public @Nullable Resource<Image> clock46() {
            return get("textures/item/clock_46.png");
        }

        @Override
        public @Nullable Resource<Image> clock47() {
            return get("textures/item/clock_47.png");
        }

        @Override
        public @Nullable Resource<Image> clock48() {
            return get("textures/item/clock_48.png");
        }

        @Override
        public @Nullable Resource<Image> clock49() {
            return get("textures/item/clock_49.png");
        }

        @Override
        public @Nullable Resource<Image> clock50() {
            return get("textures/item/clock_50.png");
        }

        @Override
        public @Nullable Resource<Image> clock51() {
            return get("textures/item/clock_51.png");
        }

        @Override
        public @Nullable Resource<Image> clock52() {
            return get("textures/item/clock_52.png");
        }

        @Override
        public @Nullable Resource<Image> clock53() {
            return get("textures/item/clock_53.png");
        }

        @Override
        public @Nullable Resource<Image> clock54() {
            return get("textures/item/clock_54.png");
        }

        @Override
        public @Nullable Resource<Image> clock55() {
            return get("textures/item/clock_55.png");
        }

        @Override
        public @Nullable Resource<Image> clock56() {
            return get("textures/item/clock_56.png");
        }

        @Override
        public @Nullable Resource<Image> clock57() {
            return get("textures/item/clock_57.png");
        }

        @Override
        public @Nullable Resource<Image> clock58() {
            return get("textures/item/clock_58.png");
        }

        @Override
        public @Nullable Resource<Image> clock59() {
            return get("textures/item/clock_59.png");
        }

        @Override
        public @Nullable Resource<Image> clock60() {
            return get("textures/item/clock_60.png");
        }

        @Override
        public @Nullable Resource<Image> clock61() {
            return get("textures/item/clock_61.png");
        }

        @Override
        public @Nullable Resource<Image> clock62() {
            return get("textures/item/clock_62.png");
        }

        @Override
        public @Nullable Resource<Image> clock63() {
            return get("textures/item/clock_63.png");
        }

        @Override
        public @Nullable Resource<Image> compass00() {
            return get("textures/item/compass_00.png");
        }

        @Override
        public @Nullable Resource<Image> compass01() {
            return get("textures/item/compass_01.png");
        }

        @Override
        public @Nullable Resource<Image> compass02() {
            return get("textures/item/compass_02.png");
        }

        @Override
        public @Nullable Resource<Image> compass03() {
            return get("textures/item/compass_03.png");
        }

        @Override
        public @Nullable Resource<Image> compass04() {
            return get("textures/item/compass_04.png");
        }

        @Override
        public @Nullable Resource<Image> compass05() {
            return get("textures/item/compass_05.png");
        }

        @Override
        public @Nullable Resource<Image> compass06() {
            return get("textures/item/compass_06.png");
        }

        @Override
        public @Nullable Resource<Image> compass07() {
            return get("textures/item/compass_07.png");
        }

        @Override
        public @Nullable Resource<Image> compass08() {
            return get("textures/item/compass_08.png");
        }

        @Override
        public @Nullable Resource<Image> compass09() {
            return get("textures/item/compass_09.png");
        }

        @Override
        public @Nullable Resource<Image> compass10() {
            return get("textures/item/compass_10.png");
        }

        @Override
        public @Nullable Resource<Image> compass11() {
            return get("textures/item/compass_11.png");
        }

        @Override
        public @Nullable Resource<Image> compass12() {
            return get("textures/item/compass_12.png");
        }

        @Override
        public @Nullable Resource<Image> compass13() {
            return get("textures/item/compass_13.png");
        }

        @Override
        public @Nullable Resource<Image> compass14() {
            return get("textures/item/compass_14.png");
        }

        @Override
        public @Nullable Resource<Image> compass15() {
            return get("textures/item/compass_15.png");
        }

        @Override
        public @Nullable Resource<Image> compass16() {
            return get("textures/item/compass_16.png");
        }

        @Override
        public @Nullable Resource<Image> compass17() {
            return get("textures/item/compass_17.png");
        }

        @Override
        public @Nullable Resource<Image> compass18() {
            return get("textures/item/compass_18.png");
        }

        @Override
        public @Nullable Resource<Image> compass19() {
            return get("textures/item/compass_19.png");
        }

        @Override
        public @Nullable Resource<Image> compass20() {
            return get("textures/item/compass_20.png");
        }

        @Override
        public @Nullable Resource<Image> compass21() {
            return get("textures/item/compass_21.png");
        }

        @Override
        public @Nullable Resource<Image> compass22() {
            return get("textures/item/compass_22.png");
        }

        @Override
        public @Nullable Resource<Image> compass23() {
            return get("textures/item/compass_23.png");
        }

        @Override
        public @Nullable Resource<Image> compass24() {
            return get("textures/item/compass_24.png");
        }

        @Override
        public @Nullable Resource<Image> compass25() {
            return get("textures/item/compass_25.png");
        }

        @Override
        public @Nullable Resource<Image> compass26() {
            return get("textures/item/compass_26.png");
        }

        @Override
        public @Nullable Resource<Image> compass27() {
            return get("textures/item/compass_27.png");
        }

        @Override
        public @Nullable Resource<Image> compass28() {
            return get("textures/item/compass_28.png");
        }

        @Override
        public @Nullable Resource<Image> compass29() {
            return get("textures/item/compass_29.png");
        }

        @Override
        public @Nullable Resource<Image> compass30() {
            return get("textures/item/compass_30.png");
        }

        @Override
        public @Nullable Resource<Image> compass31() {
            return get("textures/item/compass_31.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakBoat() {
            return get("textures/item/dark_oak_boat.png");
        }

        @Override
        public @Nullable Resource<Image> dragonBreath() {
            return get("textures/item/dragon_breath.png");
        }

        @Override
        public @Nullable Resource<Image> elytra() {
            return get("textures/item/elytra.png");
        }

        @Override
        public @Nullable Resource<Image> emptyArmorSlotShield() {
            return get("textures/item/empty_armor_slot_shield.png");
        }

        @Override
        public @Nullable Resource<Image> endCrystal() {
            return get("textures/item/end_crystal.png");
        }

        @Override
        public @Nullable Resource<Image> jungleBoat() {
            return get("textures/item/jungle_boat.png");
        }

        @Override
        public @Nullable Resource<Image> oakBoat() {
            return get("textures/item/oak_boat.png");
        }

        @Override
        public @Nullable Resource<Image> potionBottleLingering() {
            return get("textures/item/lingering_potion.png");
        }

        @Override
        public @Nullable Resource<Image> spectralArrow() {
            return get("textures/item/spectral_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> spruceBoat() {
            return get("textures/item/spruce_boat.png");
        }

        @Override
        public @Nullable Resource<Image> tippedArrowBase() {
            return get("textures/item/tipped_arrow_base.png");
        }

        @Override
        public @Nullable Resource<Image> tippedArrowHead() {
            return get("textures/item/tipped_arrow_head.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft182PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaFenceSide() {
            return get("models/block/acacia_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> beetrootsStage0() {
            return get("models/block/beetroots_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> beetrootsStage1() {
            return get("models/block/beetroots_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> beetrootsStage2() {
            return get("models/block/beetroots_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> beetrootsStage3() {
            return get("models/block/beetroots_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> birchFenceSide() {
            return get("models/block/birch_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlassPaneNoside() {
            return get("models/block/black_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlassPaneNosideAlt() {
            return get("models/block/black_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlassPanePost() {
            return get("models/block/black_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlassPaneSide() {
            return get("models/block/black_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlassPaneSideAlt() {
            return get("models/block/black_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> block() {
            return get("models/block/block.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlassPaneNoside() {
            return get("models/block/blue_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlassPaneNosideAlt() {
            return get("models/block/blue_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlassPanePost() {
            return get("models/block/blue_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlassPaneSide() {
            return get("models/block/blue_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlassPaneSideAlt() {
            return get("models/block/blue_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottle0() {
            return get("models/block/brewing_stand_bottle0.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottle1() {
            return get("models/block/brewing_stand_bottle1.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStandBottle2() {
            return get("models/block/brewing_stand_bottle2.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStandEmpty0() {
            return get("models/block/brewing_stand_empty0.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStandEmpty1() {
            return get("models/block/brewing_stand_empty1.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStandEmpty2() {
            return get("models/block/brewing_stand_empty2.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlassPaneNoside() {
            return get("models/block/brown_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlassPaneNosideAlt() {
            return get("models/block/brown_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlassPanePost() {
            return get("models/block/brown_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlassPaneSide() {
            return get("models/block/brown_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlassPaneSideAlt() {
            return get("models/block/brown_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> chainCommandBlock() {
            return get("models/block/chain_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> chainCommandBlockConditional() {
            return get("models/block/chain_command_block_conditional.json");
        }

        @Override
        public @Nullable Resource<Model> chorusFlower() {
            return get("models/block/chorus_flower.json");
        }

        @Override
        public @Nullable Resource<Model> chorusFlowerDead() {
            return get("models/block/chorus_flower_dead.json");
        }

        @Override
        public @Nullable Resource<Model> chorusPlant() {
            return get("models/block/chorus_plant.json");
        }

        @Override
        public @Nullable Resource<Model> chorusPlantNoside() {
            return get("models/block/chorus_plant_noside.json");
        }

        @Override
        public @Nullable Resource<Model> chorusPlantNoside1() {
            return get("models/block/chorus_plant_noside1.json");
        }

        @Override
        public @Nullable Resource<Model> chorusPlantNoside2() {
            return get("models/block/chorus_plant_noside2.json");
        }

        @Override
        public @Nullable Resource<Model> chorusPlantNoside3() {
            return get("models/block/chorus_plant_noside3.json");
        }

        @Override
        public @Nullable Resource<Model> chorusPlantSide() {
            return get("models/block/chorus_plant_side.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneWallSide() {
            return get("models/block/cobblestone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> commandBlockConditional() {
            return get("models/block/command_block_conditional.json");
        }

        @Override
        public @Nullable Resource<Model> cubeDirectional() {
            return get("models/block/cube_directional.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlassPaneNoside() {
            return get("models/block/cyan_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlassPaneNosideAlt() {
            return get("models/block/cyan_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlassPanePost() {
            return get("models/block/cyan_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlassPaneSide() {
            return get("models/block/cyan_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlassPaneSideAlt() {
            return get("models/block/cyan_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakFenceSide() {
            return get("models/block/dark_oak_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> endBricks() {
            return get("models/block/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> endRod() {
            return get("models/block/end_rod.json");
        }

        @Override
        public @Nullable Resource<Model> fenceSide() {
            return get("models/block/fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> fireFloor0() {
            return get("models/block/fire_floor0.json");
        }

        @Override
        public @Nullable Resource<Model> fireFloor1() {
            return get("models/block/fire_floor1.json");
        }

        @Override
        public @Nullable Resource<Model> fireSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireSide0() {
            return get("models/block/fire_side0.json");
        }

        @Override
        public @Nullable Resource<Model> fireSide1() {
            return get("models/block/fire_side1.json");
        }

        @Override
        public @Nullable Resource<Model> fireSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireSideAlt0() {
            return get("models/block/fire_side_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> fireSideAlt1() {
            return get("models/block/fire_side_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> fireUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireUp0() {
            return get("models/block/fire_up0.json");
        }

        @Override
        public @Nullable Resource<Model> fireUp1() {
            return get("models/block/fire_up1.json");
        }

        @Override
        public @Nullable Resource<Model> fireUpAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireUpAlt0() {
            return get("models/block/fire_up_alt0.json");
        }

        @Override
        public @Nullable Resource<Model> fireUpAlt1() {
            return get("models/block/fire_up_alt1.json");
        }

        @Override
        public @Nullable Resource<Model> frostedIce0() {
            return get("models/block/frosted_ice_0.json");
        }

        @Override
        public @Nullable Resource<Model> frostedIce1() {
            return get("models/block/frosted_ice_1.json");
        }

        @Override
        public @Nullable Resource<Model> frostedIce2() {
            return get("models/block/frosted_ice_2.json");
        }

        @Override
        public @Nullable Resource<Model> frostedIce3() {
            return get("models/block/frosted_ice_3.json");
        }

        @Override
        public @Nullable Resource<Model> glassPaneNoside() {
            return get("models/block/glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> glassPaneNosideAlt() {
            return get("models/block/glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> glassPanePost() {
            return get("models/block/glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> glassPaneSide() {
            return get("models/block/glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> glassPaneSideAlt() {
            return get("models/block/glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> grassPath() {
            return get("models/block/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlassPaneNoside() {
            return get("models/block/gray_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlassPaneNosideAlt() {
            return get("models/block/gray_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlassPanePost() {
            return get("models/block/gray_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlassPaneSide() {
            return get("models/block/gray_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlassPaneSideAlt() {
            return get("models/block/gray_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlassPaneNoside() {
            return get("models/block/green_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlassPaneNosideAlt() {
            return get("models/block/green_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlassPanePost() {
            return get("models/block/green_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlassPaneSide() {
            return get("models/block/green_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlassPaneSideAlt() {
            return get("models/block/green_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> halfSlabPurpur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironBarsCap() {
            return get("models/block/iron_bars_cap.json");
        }

        @Override
        public @Nullable Resource<Model> ironBarsCapAlt() {
            return get("models/block/iron_bars_cap_alt.json");
        }

        @Override
        public @Nullable Resource<Model> ironBarsPost() {
            return get("models/block/iron_bars_post.json");
        }

        @Override
        public @Nullable Resource<Model> ironBarsPostEnds() {
            return get("models/block/iron_bars_post_ends.json");
        }

        @Override
        public @Nullable Resource<Model> ironBarsSide() {
            return get("models/block/iron_bars_side.json");
        }

        @Override
        public @Nullable Resource<Model> ironBarsSideAlt() {
            return get("models/block/iron_bars_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> jungleFenceSide() {
            return get("models/block/jungle_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlassPaneNoside() {
            return get("models/block/light_blue_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlassPaneNosideAlt() {
            return get("models/block/light_blue_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlassPanePost() {
            return get("models/block/light_blue_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlassPaneSide() {
            return get("models/block/light_blue_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlassPaneSideAlt() {
            return get("models/block/light_blue_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlassPaneNoside() {
            return get("models/block/lime_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlassPaneNosideAlt() {
            return get("models/block/lime_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlassPanePost() {
            return get("models/block/lime_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlassPaneSide() {
            return get("models/block/lime_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlassPaneSideAlt() {
            return get("models/block/lime_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlassPaneNoside() {
            return get("models/block/magenta_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlassPaneNosideAlt() {
            return get("models/block/magenta_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlassPanePost() {
            return get("models/block/magenta_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlassPaneSide() {
            return get("models/block/magenta_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlassPaneSideAlt() {
            return get("models/block/magenta_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneWallPost() {
            return get("models/block/mossy_cobblestone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneWallSide() {
            return get("models/block/mossy_cobblestone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickFenceSide() {
            return get("models/block/nether_brick_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceSide() {
            return get("models/block/oak_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlassPaneNoside() {
            return get("models/block/orange_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlassPaneNosideAlt() {
            return get("models/block/orange_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlassPanePost() {
            return get("models/block/orange_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlassPaneSide() {
            return get("models/block/orange_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlassPaneSideAlt() {
            return get("models/block/orange_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> paneNoside() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneNosideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> panePost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paneSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlassPaneNoside() {
            return get("models/block/pink_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlassPaneNosideAlt() {
            return get("models/block/pink_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlassPanePost() {
            return get("models/block/pink_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlassPaneSide() {
            return get("models/block/pink_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlassPaneSideAlt() {
            return get("models/block/pink_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlassPaneNoside() {
            return get("models/block/purple_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlassPaneNosideAlt() {
            return get("models/block/purple_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlassPanePost() {
            return get("models/block/purple_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlassPaneSide() {
            return get("models/block/purple_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlassPaneSideAlt() {
            return get("models/block/purple_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> purpurBlock() {
            return get("models/block/purpur_block.json");
        }

        @Override
        public @Nullable Resource<Model> purpurInnerStairs() {
            return get("models/block/purpur_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> purpurOuterStairs() {
            return get("models/block/purpur_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> purpurPillarTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpurStairs() {
            return get("models/block/purpur_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlassPaneNoside() {
            return get("models/block/red_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlassPaneNosideAlt() {
            return get("models/block/red_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlassPanePost() {
            return get("models/block/red_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlassPaneSide() {
            return get("models/block/red_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlassPaneSideAlt() {
            return get("models/block/red_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneDot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneSide0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneSide1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneSideAlt0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneSideAlt1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redstoneUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> repeatingCommandBlock() {
            return get("models/block/repeating_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> repeatingCommandBlockConditional() {
            return get("models/block/repeating_command_block_conditional.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedGlassPaneNoside() {
            return get("models/block/light_gray_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedGlassPaneNosideAlt() {
            return get("models/block/light_gray_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedGlassPanePost() {
            return get("models/block/light_gray_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedGlassPaneSide() {
            return get("models/block/light_gray_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> silverStainedGlassPaneSideAlt() {
            return get("models/block/light_gray_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> spruceFenceSide() {
            return get("models/block/spruce_fence_side.json");
        }

        @Override
        public @Nullable Resource<Model> structureBlock() {
            return get("models/block/structure_block.json");
        }

        @Override
        public @Nullable Resource<Model> structureBlockCorner() {
            return get("models/block/structure_block_corner.json");
        }

        @Override
        public @Nullable Resource<Model> structureBlockData() {
            return get("models/block/structure_block_data.json");
        }

        @Override
        public @Nullable Resource<Model> structureBlockLoad() {
            return get("models/block/structure_block_load.json");
        }

        @Override
        public @Nullable Resource<Model> structureBlockSave() {
            return get("models/block/structure_block_save.json");
        }

        @Override
        public @Nullable Resource<Model> thinBlock() {
            return get("models/block/thin_block.json");
        }

        @Override
        public @Nullable Resource<Model> tintedCross() {
            return get("models/block/tinted_cross.json");
        }

        @Override
        public @Nullable Resource<Model> upperSlabPurpur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlassPaneNoside() {
            return get("models/block/white_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlassPaneNosideAlt() {
            return get("models/block/white_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlassPanePost() {
            return get("models/block/white_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlassPaneSide() {
            return get("models/block/white_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlassPaneSideAlt() {
            return get("models/block/white_stained_glass_pane_side_alt.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlassPaneNoside() {
            return get("models/block/yellow_stained_glass_pane_noside.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt() {
            return get("models/block/yellow_stained_glass_pane_noside_alt.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlassPanePost() {
            return get("models/block/yellow_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlassPaneSide() {
            return get("models/block/yellow_stained_glass_pane_side.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlassPaneSideAlt() {
            return get("models/block/yellow_stained_glass_pane_side_alt.json");
        }

    }

    static class ModelsItemImpl extends Minecraft180PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaBoat() {
            return get("models/item/acacia_boat.json");
        }

        @Override
        public @Nullable Resource<Model> beetroot() {
            return get("models/item/beetroot.json");
        }

        @Override
        public @Nullable Resource<Model> beetrootSeeds() {
            return get("models/item/beetroot_seeds.json");
        }

        @Override
        public @Nullable Resource<Model> beetrootSoup() {
            return get("models/item/beetroot_soup.json");
        }

        @Override
        public @Nullable Resource<Model> birchBoat() {
            return get("models/item/birch_boat.json");
        }

        @Override
        public @Nullable Resource<Model> bottleLingering() {
            return get("models/item/lingering_potion.json");
        }

        @Override
        public @Nullable Resource<Model> brokenElytra() {
            return get("models/item/broken_elytra.json");
        }

        @Override
        public @Nullable Resource<Model> chainCommandBlock() {
            return get("models/item/chain_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> chorusFlower() {
            return get("models/item/chorus_flower.json");
        }

        @Override
        public @Nullable Resource<Model> chorusFruit() {
            return get("models/item/chorus_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> chorusFruitPopped() {
            return get("models/item/popped_chorus_fruit.json");
        }

        @Override
        public @Nullable Resource<Model> chorusPlant() {
            return get("models/item/chorus_plant.json");
        }

        @Override
        public @Nullable Resource<Model> clock01() {
            return get("models/item/clock_01.json");
        }

        @Override
        public @Nullable Resource<Model> clock02() {
            return get("models/item/clock_02.json");
        }

        @Override
        public @Nullable Resource<Model> clock03() {
            return get("models/item/clock_03.json");
        }

        @Override
        public @Nullable Resource<Model> clock04() {
            return get("models/item/clock_04.json");
        }

        @Override
        public @Nullable Resource<Model> clock05() {
            return get("models/item/clock_05.json");
        }

        @Override
        public @Nullable Resource<Model> clock06() {
            return get("models/item/clock_06.json");
        }

        @Override
        public @Nullable Resource<Model> clock07() {
            return get("models/item/clock_07.json");
        }

        @Override
        public @Nullable Resource<Model> clock08() {
            return get("models/item/clock_08.json");
        }

        @Override
        public @Nullable Resource<Model> clock09() {
            return get("models/item/clock_09.json");
        }

        @Override
        public @Nullable Resource<Model> clock10() {
            return get("models/item/clock_10.json");
        }

        @Override
        public @Nullable Resource<Model> clock11() {
            return get("models/item/clock_11.json");
        }

        @Override
        public @Nullable Resource<Model> clock12() {
            return get("models/item/clock_12.json");
        }

        @Override
        public @Nullable Resource<Model> clock13() {
            return get("models/item/clock_13.json");
        }

        @Override
        public @Nullable Resource<Model> clock14() {
            return get("models/item/clock_14.json");
        }

        @Override
        public @Nullable Resource<Model> clock15() {
            return get("models/item/clock_15.json");
        }

        @Override
        public @Nullable Resource<Model> clock16() {
            return get("models/item/clock_16.json");
        }

        @Override
        public @Nullable Resource<Model> clock17() {
            return get("models/item/clock_17.json");
        }

        @Override
        public @Nullable Resource<Model> clock18() {
            return get("models/item/clock_18.json");
        }

        @Override
        public @Nullable Resource<Model> clock19() {
            return get("models/item/clock_19.json");
        }

        @Override
        public @Nullable Resource<Model> clock20() {
            return get("models/item/clock_20.json");
        }

        @Override
        public @Nullable Resource<Model> clock21() {
            return get("models/item/clock_21.json");
        }

        @Override
        public @Nullable Resource<Model> clock22() {
            return get("models/item/clock_22.json");
        }

        @Override
        public @Nullable Resource<Model> clock23() {
            return get("models/item/clock_23.json");
        }

        @Override
        public @Nullable Resource<Model> clock24() {
            return get("models/item/clock_24.json");
        }

        @Override
        public @Nullable Resource<Model> clock25() {
            return get("models/item/clock_25.json");
        }

        @Override
        public @Nullable Resource<Model> clock26() {
            return get("models/item/clock_26.json");
        }

        @Override
        public @Nullable Resource<Model> clock27() {
            return get("models/item/clock_27.json");
        }

        @Override
        public @Nullable Resource<Model> clock28() {
            return get("models/item/clock_28.json");
        }

        @Override
        public @Nullable Resource<Model> clock29() {
            return get("models/item/clock_29.json");
        }

        @Override
        public @Nullable Resource<Model> clock30() {
            return get("models/item/clock_30.json");
        }

        @Override
        public @Nullable Resource<Model> clock31() {
            return get("models/item/clock_31.json");
        }

        @Override
        public @Nullable Resource<Model> clock32() {
            return get("models/item/clock_32.json");
        }

        @Override
        public @Nullable Resource<Model> clock33() {
            return get("models/item/clock_33.json");
        }

        @Override
        public @Nullable Resource<Model> clock34() {
            return get("models/item/clock_34.json");
        }

        @Override
        public @Nullable Resource<Model> clock35() {
            return get("models/item/clock_35.json");
        }

        @Override
        public @Nullable Resource<Model> clock36() {
            return get("models/item/clock_36.json");
        }

        @Override
        public @Nullable Resource<Model> clock37() {
            return get("models/item/clock_37.json");
        }

        @Override
        public @Nullable Resource<Model> clock38() {
            return get("models/item/clock_38.json");
        }

        @Override
        public @Nullable Resource<Model> clock39() {
            return get("models/item/clock_39.json");
        }

        @Override
        public @Nullable Resource<Model> clock40() {
            return get("models/item/clock_40.json");
        }

        @Override
        public @Nullable Resource<Model> clock41() {
            return get("models/item/clock_41.json");
        }

        @Override
        public @Nullable Resource<Model> clock42() {
            return get("models/item/clock_42.json");
        }

        @Override
        public @Nullable Resource<Model> clock43() {
            return get("models/item/clock_43.json");
        }

        @Override
        public @Nullable Resource<Model> clock44() {
            return get("models/item/clock_44.json");
        }

        @Override
        public @Nullable Resource<Model> clock45() {
            return get("models/item/clock_45.json");
        }

        @Override
        public @Nullable Resource<Model> clock46() {
            return get("models/item/clock_46.json");
        }

        @Override
        public @Nullable Resource<Model> clock47() {
            return get("models/item/clock_47.json");
        }

        @Override
        public @Nullable Resource<Model> clock48() {
            return get("models/item/clock_48.json");
        }

        @Override
        public @Nullable Resource<Model> clock49() {
            return get("models/item/clock_49.json");
        }

        @Override
        public @Nullable Resource<Model> clock50() {
            return get("models/item/clock_50.json");
        }

        @Override
        public @Nullable Resource<Model> clock51() {
            return get("models/item/clock_51.json");
        }

        @Override
        public @Nullable Resource<Model> clock52() {
            return get("models/item/clock_52.json");
        }

        @Override
        public @Nullable Resource<Model> clock53() {
            return get("models/item/clock_53.json");
        }

        @Override
        public @Nullable Resource<Model> clock54() {
            return get("models/item/clock_54.json");
        }

        @Override
        public @Nullable Resource<Model> clock55() {
            return get("models/item/clock_55.json");
        }

        @Override
        public @Nullable Resource<Model> clock56() {
            return get("models/item/clock_56.json");
        }

        @Override
        public @Nullable Resource<Model> clock57() {
            return get("models/item/clock_57.json");
        }

        @Override
        public @Nullable Resource<Model> clock58() {
            return get("models/item/clock_58.json");
        }

        @Override
        public @Nullable Resource<Model> clock59() {
            return get("models/item/clock_59.json");
        }

        @Override
        public @Nullable Resource<Model> clock60() {
            return get("models/item/clock_60.json");
        }

        @Override
        public @Nullable Resource<Model> clock61() {
            return get("models/item/clock_61.json");
        }

        @Override
        public @Nullable Resource<Model> clock62() {
            return get("models/item/clock_62.json");
        }

        @Override
        public @Nullable Resource<Model> clock63() {
            return get("models/item/clock_63.json");
        }

        @Override
        public @Nullable Resource<Model> compass00() {
            return get("models/item/compass_00.json");
        }

        @Override
        public @Nullable Resource<Model> compass01() {
            return get("models/item/compass_01.json");
        }

        @Override
        public @Nullable Resource<Model> compass02() {
            return get("models/item/compass_02.json");
        }

        @Override
        public @Nullable Resource<Model> compass03() {
            return get("models/item/compass_03.json");
        }

        @Override
        public @Nullable Resource<Model> compass04() {
            return get("models/item/compass_04.json");
        }

        @Override
        public @Nullable Resource<Model> compass05() {
            return get("models/item/compass_05.json");
        }

        @Override
        public @Nullable Resource<Model> compass06() {
            return get("models/item/compass_06.json");
        }

        @Override
        public @Nullable Resource<Model> compass07() {
            return get("models/item/compass_07.json");
        }

        @Override
        public @Nullable Resource<Model> compass08() {
            return get("models/item/compass_08.json");
        }

        @Override
        public @Nullable Resource<Model> compass09() {
            return get("models/item/compass_09.json");
        }

        @Override
        public @Nullable Resource<Model> compass10() {
            return get("models/item/compass_10.json");
        }

        @Override
        public @Nullable Resource<Model> compass11() {
            return get("models/item/compass_11.json");
        }

        @Override
        public @Nullable Resource<Model> compass12() {
            return get("models/item/compass_12.json");
        }

        @Override
        public @Nullable Resource<Model> compass13() {
            return get("models/item/compass_13.json");
        }

        @Override
        public @Nullable Resource<Model> compass14() {
            return get("models/item/compass_14.json");
        }

        @Override
        public @Nullable Resource<Model> compass15() {
            return get("models/item/compass_15.json");
        }

        @Override
        public @Nullable Resource<Model> compass17() {
            return get("models/item/compass_17.json");
        }

        @Override
        public @Nullable Resource<Model> compass18() {
            return get("models/item/compass_18.json");
        }

        @Override
        public @Nullable Resource<Model> compass19() {
            return get("models/item/compass_19.json");
        }

        @Override
        public @Nullable Resource<Model> compass20() {
            return get("models/item/compass_20.json");
        }

        @Override
        public @Nullable Resource<Model> compass21() {
            return get("models/item/compass_21.json");
        }

        @Override
        public @Nullable Resource<Model> compass22() {
            return get("models/item/compass_22.json");
        }

        @Override
        public @Nullable Resource<Model> compass23() {
            return get("models/item/compass_23.json");
        }

        @Override
        public @Nullable Resource<Model> compass24() {
            return get("models/item/compass_24.json");
        }

        @Override
        public @Nullable Resource<Model> compass25() {
            return get("models/item/compass_25.json");
        }

        @Override
        public @Nullable Resource<Model> compass26() {
            return get("models/item/compass_26.json");
        }

        @Override
        public @Nullable Resource<Model> compass27() {
            return get("models/item/compass_27.json");
        }

        @Override
        public @Nullable Resource<Model> compass28() {
            return get("models/item/compass_28.json");
        }

        @Override
        public @Nullable Resource<Model> compass29() {
            return get("models/item/compass_29.json");
        }

        @Override
        public @Nullable Resource<Model> compass30() {
            return get("models/item/compass_30.json");
        }

        @Override
        public @Nullable Resource<Model> compass31() {
            return get("models/item/compass_31.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakBoat() {
            return get("models/item/dark_oak_boat.json");
        }

        @Override
        public @Nullable Resource<Model> dragonBreath() {
            return get("models/item/dragon_breath.json");
        }

        @Override
        public @Nullable Resource<Model> elytra() {
            return get("models/item/elytra.json");
        }

        @Override
        public @Nullable Resource<Model> endBricks() {
            return get("models/item/end_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> endCrystal() {
            return get("models/item/end_crystal.json");
        }

        @Override
        public @Nullable Resource<Model> endRod() {
            return get("models/item/end_rod.json");
        }

        @Override
        public @Nullable Resource<Model> generated() {
            return get("models/item/generated.json");
        }

        @Override
        public @Nullable Resource<Model> grassPath() {
            return get("models/item/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> handheld() {
            return get("models/item/handheld.json");
        }

        @Override
        public @Nullable Resource<Model> handheldRod() {
            return get("models/item/handheld_rod.json");
        }

        @Override
        public @Nullable Resource<Model> jungleBoat() {
            return get("models/item/jungle_boat.json");
        }

        @Override
        public @Nullable Resource<Model> purpurBlock() {
            return get("models/item/purpur_block.json");
        }

        @Override
        public @Nullable Resource<Model> purpurPillar() {
            return get("models/item/purpur_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> purpurSlab() {
            return get("models/item/purpur_slab.json");
        }

        @Override
        public @Nullable Resource<Model> purpurStairs() {
            return get("models/item/purpur_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> repeatingCommandBlock() {
            return get("models/item/repeating_command_block.json");
        }

        @Override
        public @Nullable Resource<Model> shield() {
            return get("models/item/shield.json");
        }

        @Override
        public @Nullable Resource<Model> shieldBlocking() {
            return get("models/item/shield_blocking.json");
        }

        @Override
        public @Nullable Resource<Model> skull() {
            return get("models/item/skeleton_skull.json");
        }

        @Override
        public @Nullable Resource<Model> skullDragon() {
            return get("models/item/dragon_head.json");
        }

        @Override
        public @Nullable Resource<Model> spectralArrow() {
            return get("models/item/spectral_arrow.json");
        }

        @Override
        public @Nullable Resource<Model> spruceBoat() {
            return get("models/item/spruce_boat.json");
        }

        @Override
        public @Nullable Resource<Model> structureBlock() {
            return get("models/item/structure_block.json");
        }

        @Override
        public @Nullable Resource<Model> tippedArrow() {
            return get("models/item/tipped_arrow.json");
        }

    }

    static class LanguagesImpl extends Minecraft180PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> beBy() {
            return get("lang/be_by.json");
        }

        @Override
        public @Nullable Resource<Language> brFr() {
            return get("lang/br_fr.json");
        }

        @Override
        public @Nullable Resource<Language> enNz() {
            return get("lang/en_nz.json");
        }

        @Override
        public @Nullable Resource<Language> enUd() {
            return get("lang/en_ud.json");
        }

        @Override
        public @Nullable Resource<Language> foFo() {
            return get("lang/fo_fo.json");
        }

        @Override
        public @Nullable Resource<Language> fyNl() {
            return get("lang/fy_nl.json");
        }

        @Override
        public @Nullable Resource<Language> gdGb() {
            return get("lang/gd_gb.json");
        }

        @Override
        public @Nullable Resource<Language> jboEn() {
            return get("lang/jbo_en.json");
        }

        @Override
        public @Nullable Resource<Language> kshDe() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> liLi() {
            return get("lang/li_li.json");
        }

        @Override
        public @Nullable Resource<Language> lolUs() {
            return get("lang/lol_us.json");
        }

        @Override
        public @Nullable Resource<Language> mkMk() {
            return get("lang/mk_mk.json");
        }

        @Override
        public @Nullable Resource<Language> soSo() {
            return get("lang/so_so.json");
        }

        @Override
        public @Nullable Resource<Language> sqAl() {
            return get("lang/sq_al.json");
        }

        @Override
        public @Nullable Resource<Language> tzlTzl() {
            return null;
        }

    }

    static class BlockSoundsImpl extends Minecraft142PlatformImpl.BlockSoundsImpl implements BlockSounds {

        public BlockSoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockSound> fall() {
            return this.nexo.createKey("minecraft", "fall");
        }

        @Override
        public @NotNull Key<Key.BlockSound> hit() {
            return this.nexo.createKey("minecraft", "hit");
        }

    }

    static class BlockMobilitiesImpl extends Minecraft100PlatformImpl.BlockMobilitiesImpl implements BlockMobilities {

        public BlockMobilitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.BlockMobility> ignore() {
            return this.nexo.createKey("minecraft", "ignore");
        }

    }

    static class FluidSoundsImpl extends Minecraft100PlatformImpl.FluidSoundsImpl implements FluidSounds {

        public FluidSoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.FluidSound> empty() {
            return this.nexo.createKey("minecraft", "empty");
        }

        @Override
        public @NotNull Key<Key.FluidSound> fill() {
            return this.nexo.createKey("minecraft", "fill");
        }

    }

    static class SoundChannelsImpl extends Minecraft172PlatformImpl.SoundChannelsImpl implements SoundChannels {

        public SoundChannelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SoundChannel> voice() {
            return this.nexo.createKey("minecraft", "voice");
        }

    }

    static class ModelTransformsImpl implements ModelTransforms {

        protected final @NotNull NexoMinecraft nexo;

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstpersonLefthand() {
            return this.nexo.createKey("minecraft", "firstperson_lefthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstpersonRighthand() {
            return this.nexo.createKey("minecraft", "firstperson_righthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> fixed() {
            return this.nexo.createKey("minecraft", "fixed");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> ground() {
            return this.nexo.createKey("minecraft", "ground");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> gui() {
            return this.nexo.createKey("minecraft", "gui");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> head() {
            return this.nexo.createKey("minecraft", "head");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> none() {
            return this.nexo.createKey("minecraft", "none");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdpersonLefthand() {
            return this.nexo.createKey("minecraft", "thirdperson_lefthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdpersonRighthand() {
            return this.nexo.createKey("minecraft", "thirdperson_righthand");
        }

    }

    static class ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color adobe() {
            return MinecraftColors.resolve("map/color_orange");
        }

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("map/color_black");
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("map/color_blue");
        }

        @Override
        public @Nullable Color brown() {
            return MinecraftColors.resolve("map/color_brown");
        }

        @Override
        public @Nullable Color clay() {
            return MinecraftColors.resolve("map/clay");
        }

        @Override
        public @Nullable Color cloth() {
            return MinecraftColors.resolve("map/wool");
        }

        @Override
        public @Nullable Color cyan() {
            return MinecraftColors.resolve("map/color_cyan");
        }

        @Override
        public @Nullable Color diamond() {
            return MinecraftColors.resolve("map/diamond");
        }

        @Override
        public @Nullable Color dirt() {
            return MinecraftColors.resolve("map/dirt");
        }

        @Override
        public @Nullable Color emerald() {
            return MinecraftColors.resolve("map/emerald");
        }

        @Override
        public @Nullable Color foliage() {
            return MinecraftColors.resolve("map/plant");
        }

        @Override
        public @Nullable Color gold() {
            return MinecraftColors.resolve("map/gold");
        }

        @Override
        public @Nullable Color grass() {
            return MinecraftColors.resolve("map/grass");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("map/color_gray");
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("map/color_green");
        }

        @Override
        public @Nullable Color ice() {
            return MinecraftColors.resolve("map/ice");
        }

        @Override
        public @Nullable Color iron() {
            return MinecraftColors.resolve("map/metal");
        }

        @Override
        public @Nullable Color lapis() {
            return MinecraftColors.resolve("map/lapis");
        }

        @Override
        public @Nullable Color lightBlue() {
            return MinecraftColors.resolve("map/color_light_blue");
        }

        @Override
        public @Nullable Color lime() {
            return MinecraftColors.resolve("map/color_light_green");
        }

        @Override
        public @Nullable Color magenta() {
            return MinecraftColors.resolve("map/color_magenta");
        }

        @Override
        public @Nullable Color netherrack() {
            return MinecraftColors.resolve("map/nether");
        }

        @Override
        public @Nullable Color obsidian() {
            return MinecraftColors.resolve("map/podzol");
        }

        @Override
        public @Nullable Color pink() {
            return MinecraftColors.resolve("map/color_pink");
        }

        @Override
        public @Nullable Color purple() {
            return MinecraftColors.resolve("map/color_purple");
        }

        @Override
        public @Nullable Color quartz() {
            return MinecraftColors.resolve("map/quartz");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("map/color_red");
        }

        @Override
        public @Nullable Color sand() {
            return MinecraftColors.resolve("map/sand");
        }

        @Override
        public @Nullable Color silver() {
            return MinecraftColors.resolve("map/color_light_gray");
        }

        @Override
        public @Nullable Color snow() {
            return MinecraftColors.resolve("map/snow");
        }

        @Override
        public @Nullable Color stone() {
            return MinecraftColors.resolve("map/stone");
        }

        @Override
        public @Nullable Color tnt() {
            return MinecraftColors.resolve("map/fire");
        }

        @Override
        public @Nullable Color water() {
            return MinecraftColors.resolve("map/water");
        }

        @Override
        public @Nullable Color wood() {
            return MinecraftColors.resolve("map/wood");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("map/color_yellow");
        }

    }

}
