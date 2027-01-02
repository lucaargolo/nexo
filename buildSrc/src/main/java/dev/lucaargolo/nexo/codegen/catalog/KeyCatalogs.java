package dev.lucaargolo.nexo.codegen.catalog;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameClassInfo;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameIndex;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.KeyCatalogMeta;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.TagSpec;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class KeyCatalogs {

    private static final String TAG_ARCHIVE_PREFIX = "data/minecraft/tags/";

    private static final Map<String, List<String>> ARCHIVE_TAG_DIRS = Map.of(
            "blockTags", List.of("block", "blocks"), "itemTags", List.of("item", "items"),
            "fluidTags", List.of("fluid", "fluids"), "entityTags", List.of("entity_type", "entity_types"),
            "biomeTags", List.of("worldgen/biome"), "structureTags", List.of("worldgen/structure", "worldgen/configured_structure_feature")
    );

    private static final List<String> BLOCK_STATE_CLASSES = List.of(
            "net.minecraft.world.level.block.state.BlockBehaviour", "net.minecraft.world.level.block.state.BlockBehaviour$BlockStateBase",
            "net.minecraft.world.level.block.state.BlockState", "net.minecraft.block.Block", "net.minecraft.block.state.IBlockState",
            "net.minecraft.block.state.BlockState", "net.minecraft.block.state.BlockStateContainer$StateImplementation"
    );

    private KeyCatalogs() {}

    // --- Keys ---

    public static List<VersionedKeySpec> generateKeySpecs(Map<String, GameIndex> indexesByVersion, List<VersionSnapshot> snapshots, String currentVersion) {
        Map<String, Map<String, Set<String>>> idsByRelease = new LinkedHashMap<>();
        snapshots.forEach(s -> idsByRelease.put(s.version(), extractKeyIds(indexesByVersion.get(s.version()), s)));
        Map<String, Set<String>> currentIds = idsByRelease.getOrDefault(currentVersion, Map.of());
        List<VersionedKeySpec> specs = new ArrayList<>();
        for (KeyCatalogMeta meta : VersionSnapshot.KEY_CATALOG_SPECS) {
            Map<String, List<KeyEntry>> entries = new LinkedHashMap<>();
            idsByRelease.forEach((ver, byAcc) -> {
                List<KeyEntry> keys = new ArrayList<>();
                Set<String> cur = currentIds.getOrDefault(meta.accessor(), Set.of());
                for (String id : new TreeSet<>(byAcc.getOrDefault(meta.accessor(), Set.of()))) {
                    String method = "blockSounds".equals(meta.accessor()) && "break".equals(id) ? "breakSound" : MinecraftNaming.toMethodName(id);
                    String target = resolveKeyTarget(meta.accessor(), id, cur);
                    keys.add(new KeyEntry(method, id, target));
                }
                entries.put(ver, List.copyOf(keys));
            });
            specs.add(new VersionedKeySpec(meta.accessor(), meta.nestedName(), meta.keyType(), Map.copyOf(entries)));
        }
        return specs;
    }

    public static Map<String, String> resolveActiveKeys(VersionedKeySpec spec, String release, String currentVersion) {
        Set<String> curIds = new HashSet<>();
        spec.entries().getOrDefault(currentVersion, List.of()).forEach(e -> curIds.add(e.id()));
        Map<String, String> result = new LinkedHashMap<>();
        spec.entries().getOrDefault(release, List.of()).forEach(e -> result.put(e.id(), curIds.contains(e.targetId()) ? e.targetId() : null));
        return result;
    }

    // --- Tags ---

    public static Map<String, Set<String>> loadMcmetaTagIds(File cache, String version, JsonObject registries) throws IOException {
        Map<String, Set<String>> result = new LinkedHashMap<>();
        Map<String, String> presentKeys = new LinkedHashMap<>();
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            Set<String> ids = new TreeSet<>();
            if ("recipeTags".equals(spec.key()) && registries.has("recipe_type")) {
                registries.getAsJsonArray("recipe_type").forEach(e -> ids.add(MinecraftNaming.stripMinecraft(e.getAsString())));
            } else if (supportsTagFileSource(spec)) {
                String key = findSummaryTagKey(registries, spec.mcmetaKey().substring(4));
                if (key != null) {
                    presentKeys.put(spec.key(), key);
                    registries.getAsJsonArray(key).forEach(e -> ids.add(MinecraftNaming.stripMinecraft(e.getAsString())));
                }
            }
            result.put(spec.key(), Collections.unmodifiableSet(ids));
        }
        Map<String, Set<String>> archive = null;
        for (TagSpec spec : VersionSnapshot.TAG_SPECS) {
            if (!supportsTagFileSource(spec) || !result.get(spec.key()).isEmpty()) {
                continue;
            }
            if (archive == null) {
                archive = loadCachedArchiveTagIds(cache, version);
            }
            Set<String> ids = archive.getOrDefault(spec.key(), Set.of());
            if (ids.isEmpty() && presentKeys.containsKey(spec.key())) {
                throw new IOException("Empty tag registry '" + presentKeys.get(spec.key()) + "' for " + version);
            }
            result.put(spec.key(), ids);
        }
        return Collections.unmodifiableMap(result);
    }

    public static Map<String, Set<String>> readReportTagIds(JsonObject registries, File archiveJar) throws IOException {
        Map<String, Set<String>> result = new LinkedHashMap<>();
        Map<String, Map<String, Set<String>>> scanned = scanArchiveTags(archiveJar, false);
        VersionSnapshot.TAG_SPECS.forEach(s -> result.put(s.key(), Collections.unmodifiableSet(new TreeSet<>(scanned.get(s.key()).keySet()))));
        Set<String> recipes = new TreeSet<>();
        if (registries.has("minecraft:recipe_type")) {
            registries.getAsJsonObject("minecraft:recipe_type").getAsJsonObject("entries").keySet().forEach(id -> recipes.add(MinecraftNaming.stripMinecraft(id)));
        }
        result.put("recipeTags", Collections.unmodifiableSet(recipes));
        return Collections.unmodifiableMap(result);
    }

    public static Map<String, Set<String>> loadTagContents(File cache, VersionSnapshot snapshot, TagSpec spec) throws IOException {
        Set<String> expected = supportsTagFileSource(spec) ? snapshot.catalogs().tags().getOrDefault(spec.key(), Set.of()) : Set.of();
        if (expected.isEmpty()) {
            return Map.of();
        }
        File summaryFile = new File(new File(cache, "mcmeta-tags"), snapshot.version() + "-" + spec.key() + ".json");
        if (summaryFile.isFile()) {
            Map<String, Set<String>> res = new TreeMap<>();
            MinecraftDownloads.readJson(summaryFile).entrySet().forEach(e -> {
                JsonElement val = e.getValue();
                res.put(MinecraftNaming.stripMinecraft(e.getKey()), parseTagValues(val.isJsonObject() ? val.getAsJsonObject().getAsJsonArray("values") : val.getAsJsonArray()));
            });
            if (res.keySet().containsAll(expected)) {
                return Collections.unmodifiableMap(res);
            }
        }
        for (File candidate : List.of(new File(cache, "client-" + snapshot.version() + ".jar"), new File(cache, "server-" + snapshot.version() + ".jar"))) {
            if (candidate.isFile()) {
                Map<String, Set<String>> contents = scanArchiveTags(candidate, true).getOrDefault(spec.key(), Map.of());
                if (contents.keySet().containsAll(expected)) {
                    return contents;
                }
            }
        }
        throw new IOException("Missing complete tag contents for " + spec.key() + " in " + snapshot.version());
    }

    public static boolean supportsTagFileSource(TagSpec spec) {
        return spec.mcmetaKey() != null && spec.mcmetaKey().startsWith("tag/");
    }

    // --- Legacy Key Evidence ---

    public static Set<String> readLegacySoundChannels(ReleaseMappings mappings) throws IOException {
        String cls = "net.minecraft.client.settings.GameSettings$Options";
        if (mappings.classEntryName(cls) == null) {
            return Set.of();
        }
        ClassNode options = ReleaseMappings.parseClass(mappings.readClassBytes(cls));
        Set<String> channels = new TreeSet<>();
        String optType = "L" + options.name + ";";
        for (MethodNode m : options.methods) {
            if (!"<clinit>".equals(m.name)) {
                continue;
            }
            String ch = "";
            boolean hasLabel = false;
            for (AbstractInsnNode insn : m.instructions) {
                if (insn instanceof TypeInsnNode a && a.getOpcode() == Opcodes.NEW && a.desc.equals(options.name)) {
                    ch = "";
                    hasLabel = false;
                } else if (insn instanceof LdcInsnNode ldc) {
                    if ("MUSIC".equals(ldc.cst)) {
                        ch = "music";
                    } else if ("SOUND".equals(ldc.cst)) {
                        ch = "sound";
                    } else if (!ch.isEmpty() && ("options." + ch).equals(ldc.cst)) {
                        hasLabel = true;
                    }
                } else if (insn instanceof FieldInsnNode p && p.getOpcode() == Opcodes.PUTSTATIC && p.owner.equals(options.name) && p.desc.equals(optType)) {
                    if (hasLabel) {
                        channels.add(ch);
                    }
                    ch = "";
                    hasLabel = false;
                }
            }
        }
        return Set.copyOf(channels);
    }

    public static Set<String> readLegacyBlockKeys(ReleaseMappings mappings) throws IOException {
        Set<String> keys = new TreeSet<>();
        String mapColor = mappings.internalName("net.minecraft.block.material.MapColor");
        if (mapColor != null && mappings.classEntryName("net.minecraft.item.ItemMap") != null) {
            for (MethodNode m : ReleaseMappings.parseClass(mappings.readClassBytes("net.minecraft.item.ItemMap")).methods) {
                for (AbstractInsnNode insn : m.instructions) {
                    if (insn instanceof FieldInsnNode f && f.owner.equals(mapColor)) {
                        keys.add("map");
                    }
                }
            }
        }
        if (mappings.classEntryName("net.minecraft.block.Block$SoundType") == null && mappings.classEntryName("net.minecraft.block.Block") != null) {
            Set<String> types = new TreeSet<>();
            ReleaseMappings.parseClass(mappings.readClassBytes("net.minecraft.block.Block")).fields.forEach(f -> {
                if (f.desc.startsWith("L")) {
                    types.add(f.desc.substring(1, f.desc.length() - 1));
                }
            });
            try (ZipFile jar = new ZipFile(mappings.clientJar())) {
                for (String type : types) {
                    ZipEntry entry = jar.getEntry(type + ".class");
                    if (entry == null) {
                        continue;
                    }
                    Set<String> sounds = new TreeSet<>();
                    for (MethodNode m : ReleaseMappings.parseClass(MinecraftDownloads.readEntry(jar, entry)).methods) {
                        for (AbstractInsnNode insn : m.instructions) {
                            if (insn instanceof LdcInsnNode l && l.cst instanceof String v) {
                                if (v.startsWith("dig.")) {
                                    sounds.add("break");
                                }
                                if (v.startsWith("step.")) {
                                    sounds.add("step");
                                }
                            }
                        }
                    }
                    if (sounds.size() == 2) {
                        keys.addAll(sounds);
                    }
                }
            }
        }
        return Set.copyOf(keys);
    }

    // --- Key Extractors ---

    private static String resolveKeyTarget(String accessor, String id, Set<String> cur) {
        if (cur.contains(id)) {
            return id;
        }
        if ("modelTransforms".equals(accessor)) {
            if (("thirdperson".equals(id) || "firstperson".equals(id)) && cur.contains(id + "_righthand")) {
                return id + "_righthand";
            }
            if (id.endsWith("_righthand")) {
                String base = id.substring(0, id.length() - "_righthand".length());
                if (cur.contains(base)) {
                    return base;
                }
            }
        } else if ("soundChannels".equals(accessor)) {
            if ("sound".equals(id) && cur.contains("master")) {
                return "master";
            }
            if ("master".equals(id) && cur.contains("sound")) {
                return "sound";
            }
        }
        return id;
    }

    private static Map<String, Set<String>> extractKeyIds(GameIndex idx, VersionSnapshot snap) {
        Map<String, Set<String>> res = new LinkedHashMap<>();
        res.put("blockShapes", collectMethods(idx, BLOCK_STATE_CLASSES, Map.of(
                "outline", List.of("getShape", "getBoundingBox", "getSelectedBoundingBox", "getSelectedBoundingBoxFromPool"),
                "collision", List.of("getCollisionShape", "getCollisionBoundingBox", "getCollisionBoundingBoxFromPool"),
                "occlusion", List.of("getOcclusionShape", "getFaceOcclusionShape", "getAmbientOcclusionLightValue", "getLightOpacity"),
                "interaction", List.of("getInteractionShape", "getRaytraceShape"),
                "support", List.of("getBlockSupportShape"), "visual", List.of("getVisualShape")
        )));
        res.put("blockSounds", extractBlockSounds(idx));
        res.put("blockColors", idx.legacyBlockKeys().contains("map")
                || hasMethod(idx, BLOCK_STATE_CLASSES, "getMapColor", "defaultMapColor", "getMaterialColor") ? Set.of("map") : Set.of());
        res.put("blockMobilities", extractBlockMobilities(idx));
        res.put("itemRarities", extractEnumKeys(idx, "net.minecraft.world.item.Rarity", "net.minecraft.item.EnumRarity", "net.minecraft.item.Rarity"));
        res.put("fluidSounds", extractFluidSounds(idx, snap));
        res.put("soundChannels", extractSoundChannels(idx));
        res.put("biomeColors", extractBiomeColors(idx));
        res.put("biomeSounds", extractBiomeSounds(idx));
        res.put("biomePrecipitations", extractBiomePrecipitations(idx));
        res.put("spawnCategories", extractEnumKeys(idx,
                "net.minecraft.world.entity.MobCategory", "net.minecraft.entity.EnumCreatureType",
                "net.minecraft.entity.EntityClassification", "net.minecraft.entity.MobCategory", "net.minecraft.entity.SpawnGroup"));
        res.put("renderLayers", extractRenderLayers(idx));
        res.put("modelTransforms", extractModelTransforms(idx));
        res.put("modelLights", extractModelLights(idx));
        res.put("lightLayers", extractEnumKeys(idx,
                "net.minecraft.world.level.LightLayer", "net.minecraft.world.EnumSkyBlock",
                "net.minecraft.world.EnumLightType", "net.minecraft.world.LightType"));
        List<String> sigCls = new ArrayList<>(BLOCK_STATE_CLASSES);
        sigCls.addAll(List.of("net.minecraft.world.level.Level", "net.minecraft.world.World"));
        res.put("signals", collectMethods(idx, sigCls, Map.of(
                "redstone_weak", List.of("getSignal", "getWeakPower", "isProvidingWeakPower"),
                "redstone_strong", List.of("getDirectSignal", "getStrongPower", "isProvidingStrongPower"),
                "analog", List.of("getAnalogOutputSignal", "getComparatorInputOverride")
        )));
        return res;
    }

    private static Set<String> extractBlockSounds(GameIndex idx) {
        Set<String> r = new TreeSet<>(idx.legacyBlockKeys());
        r.retainAll(Set.of("break", "step"));
        List<String> cls = List.of("net.minecraft.world.level.block.SoundType", "net.minecraft.block.SoundType", "net.minecraft.block.Block$SoundType");
        List<String> setCls = List.of("net.minecraft.world.level.block.sounds.BlockSoundCollection", "net.minecraft.world.level.block.sounds.BlockSoundSet");
        Map.of("break", List.of("getBreakSound", "getDigResourcePath", "breakSound"),
                "step", List.of("getStepSound", "stepSound"), "place", List.of("getPlaceSound", "placeSound"),
                "hit", List.of("getHitSound", "hitSound"), "fall", List.of("getFallSound", "fallSound"))
                .forEach((k, names) -> {
                    String last = names.get(names.size() - 1);
                    if (hasMethod(idx, cls, names.subList(0, names.size() - 1).toArray(new String[0])) || hasMember(idx, setCls, last)) {
                        r.add(k);
                    }
                });
        return r;
    }

    private static Set<String> extractBlockMobilities(GameIndex idx) {
        Set<String> r = new TreeSet<>();
        for (String id : extractEnumKeys(idx,
                "net.minecraft.world.level.material.PushReaction", "net.minecraft.block.material.EnumPushReaction", "net.minecraft.block.material.PushReaction")) {
            r.add(switch (id) {
                case "push_pull" -> "normal";
                case "push" -> "push_only";
                case "popped" -> "destroy";
                case "immoveable" -> "block";
                case "ignore_entity" -> "ignore";
                default -> id;
            });
        }
        GameClassInfo mat = idx.classes().get("net.minecraft.block.material.Material");
        GameClassInfo blk = idx.classes().get("net.minecraft.block.Block");
        if (mat != null && blk != null && mat.fields().contains("mobilityFlag") && mat.methods().contains("getMaterialMobility")
                && mat.methods().contains("setNoPushMobility") && mat.methods().contains("setImmovableMobility") && blk.methods().contains("getMobilityFlag")) {
            r.addAll(List.of("normal", "destroy", "block"));
        }
        return r;
    }

    private static Set<String> extractFluidSounds(GameIndex idx, VersionSnapshot snap) {
        List<String> cls = List.of("net.minecraft.sounds.SoundEvents", "net.minecraft.init.SoundEvents", "net.minecraft.util.SoundEvents");
        Set<String> r = new TreeSet<>();
        if (hasField(idx, cls, "BUCKET_FILL", "ITEM_BUCKET_FILL")) {
            r.add("fill");
        }
        if (hasField(idx, cls, "BUCKET_EMPTY", "ITEM_BUCKET_EMPTY")) {
            r.add("empty");
        }
        if (hasField(idx, cls, "FIRE_EXTINGUISH", "BLOCK_FIRE_EXTINGUISH", "GENERIC_EXTINGUISH_FIRE", "ENTITY_GENERIC_EXTINGUISH_FIRE", "LAVA_EXTINGUISH")) {
            r.add("vaporize");
        }
        if (!hasClass(idx, cls.toArray(new String[0]))) {
            Map<String, String> leg = Map.of("random.fizz", "vaporize", "item.bucket.empty", "empty", "item.bucket.fill", "fill");
            snap.catalogs().features().getOrDefault("sounds", Set.of()).stream().filter(leg::containsKey).map(leg::get).forEach(r::add);
        }
        return r;
    }

    private static Set<String> extractSoundChannels(GameIndex idx) {
        Set<String> r = new TreeSet<>();
        for (String f : selfTypedFields(idx, "net.minecraft.sounds.SoundSource", "net.minecraft.client.audio.SoundCategory",
                "net.minecraft.sounds.SoundCategory", "net.minecraft.util.SoundCategory")) {
            String id = MinecraftNaming.toSnakeId(f);
            r.add("mobs".equals(id) ? "hostile" : ("animals".equals(id) ? "neutral" : id));
        }
        return r.isEmpty() ? new TreeSet<>(idx.legacySoundChannels()) : r;
    }

    private static Set<String> extractBiomeColors(GameIndex idx) {
        List<String> cls = List.of("net.minecraft.world.level.biome.BiomeSpecialEffects", "net.minecraft.world.level.biome.Biome",
                "net.minecraft.world.biome.Biome", "net.minecraft.world.biome.BiomeGenBase");
        List<String> env = List.of("net.minecraft.world.attribute.EnvironmentAttributes");
        List<String> dim = List.of("net.minecraft.world.World", "net.minecraft.world.level.Level",
                "net.minecraft.world.dimension.Dimension", "net.minecraft.world.level.dimension.Dimension", "net.minecraft.world.level.dimension.DimensionType");
        Set<String> r = new TreeSet<>();
        Map<String, List<String>> members = Map.of(
                "fog", List.of("fogColor", "getFogColor"), "water", List.of("waterColor", "getWaterColor", "waterColorMultiplier"),
                "water_fog", List.of("waterFogColor", "getWaterFogColor"), "sky", List.of("skyColor", "getSkyColor", "getSkyColorByTemp"),
                "foliage", List.of("foliageColor", "foliageColorOverride", "getFoliageColorOverride", "getFoliageColorAtPos", "getFoliageColor", "getBiomeFoliageColor"),
                "grass", List.of("grassColor", "grassColorOverride", "getGrassColorOverride", "getGrassColorAtPos", "getGrassColor", "getBiomeGrassColor"),
                "dry_foliage", List.of("dryFoliageColor", "dryFoliageColorOverride", "getDryFoliageColorOverride", "getDryFoliageColor")
        );
        Map<String, String> envFields = Map.of("fog", "FOG_COLOR", "water", "WATER_COLOR", "water_fog", "WATER_FOG_COLOR", "sky", "SKY_COLOR");
        members.forEach((k, ms) -> {
            if (hasMember(idx, cls, ms.toArray(new String[0])) || (envFields.containsKey(k) && hasField(idx, env, envFields.get(k)))
                    || ("fog".equals(k) && hasMember(idx, dim, "fogColor", "getFogColor"))) {
                r.add(k);
            }
        });
        return r;
    }

    private static Set<String> extractBiomeSounds(GameIndex idx) {
        List<String> cls = List.of("net.minecraft.world.level.biome.BiomeSpecialEffects", "net.minecraft.world.level.biome.Biome",
                "net.minecraft.world.biome.Biome", "net.minecraft.world.attribute.EnvironmentAttributes");
        Set<String> r = new TreeSet<>();
        Map.of("music", List.of("backgroundMusic", "getBackgroundMusic", "music", "BACKGROUND_MUSIC"),
                "ambient", List.of("ambientLoopSoundEvent", "getAmbientLoopSoundEvent", "getAmbientLoop", "ambientSound", "AMBIENT_SOUNDS"),
                "mood", List.of("ambientMoodSettings", "getAmbientMoodSettings", "getAmbientMood", "moodSound", "AMBIENT_SOUNDS"),
                "additions", List.of("ambientAdditionsSettings", "getAmbientAdditionsSettings", "getAmbientAdditions", "additionsSound", "AMBIENT_SOUNDS"))
                .forEach((k, ms) -> {
                    if (hasMember(idx, cls, ms.toArray(new String[0])) || ("music".equals(k) && hasClass(idx,
                            "net.minecraft.client.audio.MusicTicker", "net.minecraft.client.sounds.MusicManager", "net.minecraft.client.sounds.MusicManager$Music"))) {
                        r.add(k);
                    }
                });
        return r;
    }

    private static Set<String> extractBiomePrecipitations(GameIndex idx) {
        Set<String> r = new TreeSet<>(extractEnumKeys(idx,
                "net.minecraft.world.level.biome.Biome$Precipitation", "net.minecraft.world.biome.Biome$Precipitation", "net.minecraft.world.biome.Biome$RainType"));
        for (String cls : List.of("net.minecraft.world.biome.BiomeGenBase", "net.minecraft.world.biome.Biome")) {
            GameClassInfo b = idx.classes().get(cls);
            if (b != null && b.fields().contains("enableRain") && b.fields().contains("enableSnow") && b.methods().contains("getEnableSnow")) {
                r.addAll(List.of("none", "rain", "snow"));
                break;
            }
        }
        return r;
    }

    private static Set<String> extractRenderLayers(GameIndex idx) {
        List<String> cls = List.of(
                "net.minecraft.util.EnumWorldBlockLayer", "net.minecraft.util.BlockRenderLayer", "net.minecraft.world.level.BlockLayer",
                "net.minecraft.client.renderer.BlockRenderLayer", "net.minecraft.client.renderer.RenderType",
                "net.minecraft.client.renderer.rendertype.RenderTypes", "net.minecraft.client.renderer.chunk.ChunkSectionLayer"
        );
        Set<String> valid = Set.of("solid", "cutout", "cutout_mipped", "translucent", "tripwire");
        Set<String> r = new TreeSet<>();
        selfTypedFields(idx, cls.toArray(new String[0])).stream().map(MinecraftNaming::toSnakeId).filter(valid::contains).forEach(r::add);
        Map<String, String> methods = Map.of("solid", "solid", "cutout", "cutout", "cutoutMipped", "cutout_mipped", "translucent", "translucent", "tripwire", "tripwire");
        cls.stream().map(idx.classes()::get).filter(i -> i != null).forEach(info -> methods.forEach((m, id) -> {
            if (info.methods().contains(m)) {
                r.add(id);
            }
        }));
        GameClassInfo block = idx.classes().get("net.minecraft.block.Block");
        if (block != null && block.methods().contains("getRenderBlockPass") && !hasClass(idx, cls.toArray(new String[0]))) {
            r.addAll(List.of("cutout", "translucent"));
        }
        return r;
    }

    private static Set<String> extractModelTransforms(GameIndex idx) {
        String[] cls = {
            "net.minecraft.world.item.ItemDisplayContext", "net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType",
            "net.minecraft.client.renderer.model.ItemCameraTransforms$TransformType", "net.minecraft.client.renderer.block.model.ItemTransforms$TransformType",
            "net.minecraft.client.renderer.model.ItemTransforms$TransformType"
        };
        Set<String> r = new TreeSet<>();
        for (String f : selfTypedFields(idx, cls)) {
            r.add(MinecraftNaming.toSnakeId(f).replace("third_person", "thirdperson").replace("first_person", "firstperson")
                    .replace("_left_hand", "_lefthand").replace("_right_hand", "_righthand"));
        }
        if (!hasClass(idx, cls)) {
            if (hasMethod(idx, List.of("net.minecraft.client.renderer.ItemRenderer"), "renderItemInFirstPerson")) {
                r.add("firstperson");
            }
            if (hasMethod(idx, List.of("net.minecraft.client.renderer.ItemRenderer"), "renderItem")) {
                r.add("thirdperson");
            }
            if (hasMethod(idx, List.of("net.minecraft.client.renderer.entity.RenderItem"), "renderItemIntoGUI", "renderItemAndEffectIntoGUI")) {
                r.add("gui");
            }
            if (hasMethod(idx, List.of("net.minecraft.client.renderer.entity.RenderItem"), "renderDroppedItem")) {
                r.add("ground");
            }
            if (hasMethod(idx, List.of("net.minecraft.client.renderer.tileentity.RenderItemFrame"), "renderFrameItemAsBlock", "doRender")) {
                r.add("fixed");
            }
        }
        return r;
    }

    private static Set<String> extractModelLights(GameIndex idx) {
        if (hasClass(idx, "net.minecraft.client.renderer.block.model.BlockModel", "net.minecraft.client.renderer.model.BlockModel",
                "net.minecraft.client.renderer.block.model.ItemCameraTransforms", "net.minecraft.client.renderer.model.ItemCameraTransforms",
                "net.minecraft.client.renderer.block.model.ItemTransforms", "net.minecraft.client.renderer.model.ItemTransforms",
                "net.minecraft.client.resources.model.UnbakedModel")) {
            return Set.of("gui", "block");
        }
        return collectMethods(idx, List.of("net.minecraft.client.renderer.RenderHelper"),
                Map.of("block", List.of("enableStandardItemLighting"), "gui", List.of("enableGUIStandardItemLighting")));
    }

    private static Set<String> collectMethods(GameIndex idx, List<String> classes, Map<String, List<String>> spec) {
        Set<String> r = new TreeSet<>();
        spec.forEach((k, ms) -> {
            if (hasMethod(idx, classes, ms.toArray(new String[0]))) {
                r.add(k);
            }
        });
        return r;
    }

    private static Set<String> extractEnumKeys(GameIndex idx, String... classes) {
        Set<String> r = new TreeSet<>();
        selfTypedFields(idx, classes).forEach(f -> r.add(MinecraftNaming.toSnakeId(f)));
        return r;
    }

    private static Set<String> selfTypedFields(GameIndex idx, String... classes) {
        Set<String> r = new TreeSet<>();
        for (String cls : classes) {
            GameClassInfo info = idx.classes().get(cls);
            if (info != null) {
                info.fields().stream()
                        .filter(f -> !"$VALUES".equals(f) && !f.startsWith("field_") && !f.startsWith("func_") && cls.equals(info.fieldTypes().get(f)))
                        .forEach(r::add);
            }
        }
        return r;
    }

    private static boolean hasClass(GameIndex idx, String... classes) {
        return List.of(classes).stream().anyMatch(idx.classes()::containsKey);
    }

    private static boolean hasMethod(GameIndex idx, List<String> classes, String... names) {
        return classes.stream().map(idx.classes()::get).filter(i -> i != null).anyMatch(i -> List.of(names).stream().anyMatch(i.methods()::contains));
    }

    private static boolean hasField(GameIndex idx, List<String> classes, String... names) {
        return classes.stream().map(idx.classes()::get).filter(i -> i != null).anyMatch(i -> List.of(names).stream().anyMatch(i.fields()::contains));
    }

    private static boolean hasMember(GameIndex idx, List<String> classes, String... names) {
        return hasField(idx, classes, names) || hasMethod(idx, classes, names);
    }

    // --- Tag Helpers ---

    private static Map<String, Map<String, Set<String>>> scanArchiveTags(File archiveJar, boolean parseContents) throws IOException {
        Map<String, Map<String, Set<String>>> result = new LinkedHashMap<>();
        VersionSnapshot.TAG_SPECS.forEach(s -> result.put(s.key(), new TreeMap<>()));
        try (ZipFile zip = new ZipFile(archiveJar)) {
            for (Enumeration<? extends ZipEntry> en = zip.entries(); en.hasMoreElements();) {
                ZipEntry e = en.nextElement();
                String name = e.getName();
                if (e.isDirectory() || !name.startsWith(TAG_ARCHIVE_PREFIX) || !name.endsWith(".json")) {
                    continue;
                }
                String rel = name.substring(TAG_ARCHIVE_PREFIX.length(), name.length() - 5);
                for (var dirEntry : ARCHIVE_TAG_DIRS.entrySet()) {
                    for (String dir : dirEntry.getValue()) {
                        if (rel.startsWith(dir + "/") && rel.length() > dir.length() + 1) {
                            String tagId = rel.substring(dir.length() + 1);
                            result.get(dirEntry.getKey()).put(tagId, parseContents
                                    ? parseTagValues(MinecraftDownloads.readJsonBytes(MinecraftDownloads.readEntry(zip, e)).getAsJsonArray("values"))
                                    : Set.of());
                            break;
                        }
                    }
                }
            }
        }
        return result;
    }

    private static Map<String, Set<String>> loadCachedArchiveTagIds(File cache, String version) throws IOException {
        for (File c : List.of(new File(cache, "client-" + version + ".jar"), new File(cache, "server-" + version + ".jar"))) {
            if (c.isFile()) {
                Map<String, Map<String, Set<String>>> scanned = scanArchiveTags(c, false);
                if (scanned.values().stream().anyMatch(m -> !m.isEmpty())) {
                    Map<String, Set<String>> out = new LinkedHashMap<>();
                    scanned.forEach((k, v) -> out.put(k, Collections.unmodifiableSet(new TreeSet<>(v.keySet()))));
                    return out;
                }
            }
        }
        return Map.of();
    }

    private static String findSummaryTagKey(JsonObject registries, String path) {
        if (registries.has("tag/" + path)) {
            return "tag/" + path;
        }
        if ("worldgen/structure".equals(path)) {
            for (String k : WorldCatalogs.STRUCTURE_SUMMARY_KEYS) {
                if (registries.has("tag/" + k)) {
                    return "tag/" + k;
                }
            }
        }
        return null;
    }

    private static Set<String> parseTagValues(JsonArray array) {
        Set<String> vals = new LinkedHashSet<>();
        for (JsonElement v : array) {
            String raw = v.isJsonObject() ? v.getAsJsonObject().get("id").getAsString() : v.getAsString();
            boolean ref = raw.startsWith("#");
            vals.add((ref ? "#" : "") + MinecraftNaming.stripMinecraft(ref ? raw.substring(1) : raw));
        }
        return Collections.unmodifiableSet(vals);
    }

    public record KeyEntry(String method, String id, String targetId) {}

    public record VersionedKeySpec(String accessor, String nestedName, String keyType, Map<String, List<KeyEntry>> entries) {}

}
