package dev.lucaargolo.nexo.codegen.catalog;

import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameClassInfo;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameIndex;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public final class ColorCatalogs {

    private static final List<String> CHAT_FORMATTING_CLASSES = List.of(
            "net.minecraft.ChatFormatting",
            "net.minecraft.util.text.TextFormatting",
            "net.minecraft.util.EnumChatFormatting",
            "net.minecraft.util.Formatting"
    );

    private static final Set<String> NON_COLOR_FORMATTING = Set.of(
            "obfuscated", "bold", "strikethrough", "underline", "underlined", "italic", "reset"
    );

    private static final List<String> LEGACY_TEXT_COLORS = List.of(
            "black", "dark_blue", "dark_green", "dark_aqua",
            "dark_red", "dark_purple", "gold", "gray",
            "dark_gray", "blue", "green", "aqua",
            "red", "light_purple", "yellow", "white"
    );

    private static final List<String> DYE_COLOR_CLASSES = List.of(
            "net.minecraft.world.item.DyeColor",
            "net.minecraft.item.DyeColor",
            "net.minecraft.item.EnumDyeColor",
            "net.minecraft.util.DyeColor"
    );

    private static final List<String> LEGACY_DYE_COLORS = List.of(
            "white", "orange", "magenta", "light_blue",
            "yellow", "lime", "pink", "gray",
            "silver", "cyan", "purple", "blue",
            "brown", "green", "red", "black"
    );

    private static final List<String> FIREWORK_CLASSES = List.of(
            "net.minecraft.world.item.FireworkRocketItem",
            "net.minecraft.item.FireworkRocketItem",
            "net.minecraft.item.ItemFirework"
    );

    private static final List<String> MAP_COLOR_CLASSES = List.of(
            "net.minecraft.world.level.material.MapColor",
            "net.minecraft.world.level.material.MaterialColor",
            "net.minecraft.block.material.MaterialColor",
            "net.minecraft.block.material.MapColor"
    );

    private static final Set<String> IGNORED_MAP_FIELDS = Set.of(
            "none", "air", "air_color", "map_color_array", "colors", "material_colors", "by_id"
    );

    private static final Map<String, String> LEGACY_MAP_COLOR_ALIASES = Map.ofEntries(
            Map.entry("cloth", "wool"),
            Map.entry("tnt", "fire"),
            Map.entry("iron", "metal"),
            Map.entry("foliage", "plant"),
            Map.entry("adobe", "color_orange"),
            Map.entry("magenta", "color_magenta"),
            Map.entry("light_blue", "color_light_blue"),
            Map.entry("yellow", "color_yellow"),
            Map.entry("lime", "color_light_green"),
            Map.entry("pink", "color_pink"),
            Map.entry("gray", "color_gray"),
            Map.entry("silver", "color_light_gray"),
            Map.entry("cyan", "color_cyan"),
            Map.entry("purple", "color_purple"),
            Map.entry("blue", "color_blue"),
            Map.entry("brown", "color_brown"),
            Map.entry("green", "color_green"),
            Map.entry("red", "color_red"),
            Map.entry("black", "color_black"),
            Map.entry("obsidian", "podzol"),
            Map.entry("netherrack", "nether")
    );

    private ColorCatalogs() {}

    public static VersionedColorSpec generateColorSpec(Map<String, GameIndex> indexesByVersion, List<VersionSnapshot> snapshots, String currentVersion) {
        Map<String, Set<String>> idsByRelease = new LinkedHashMap<>();
        snapshots.forEach(s -> idsByRelease.put(s.version(), extractColorIds(indexesByVersion.get(s.version()))));
        Set<String> currentIds = idsByRelease.getOrDefault(currentVersion, Set.of());
        Map<String, List<ColorEntry>> entries = new LinkedHashMap<>();
        idsByRelease.forEach((ver, ids) -> {
            List<ColorEntry> colors = new ArrayList<>();
            for (String id : new TreeSet<>(ids)) {
                int slash = id.indexOf('/');
                String leaf = slash >= 0 ? id.substring(slash + 1) : id;
                String method = MinecraftNaming.toMethodName(leaf);
                String target = canonicalTargetId(id, currentIds);
                colors.add(new ColorEntry(method, id, target));
            }
            entries.put(ver, List.copyOf(colors));
        });
        return new VersionedColorSpec(Map.copyOf(entries));
    }

    public static Map<String, String> resolveActiveColors(VersionedColorSpec spec, String release, String currentVersion) {
        Set<String> curIds = new HashSet<>();
        spec.entries().getOrDefault(currentVersion, List.of()).forEach(e -> curIds.add(e.id()));
        Map<String, String> result = new LinkedHashMap<>();
        spec.entries().getOrDefault(release, List.of()).forEach(e -> result.put(e.id(), curIds.contains(e.targetId()) ? e.targetId() : null));
        return result;
    }

    private static Set<String> extractColorIds(GameIndex idx) {
        if (idx == null) {
            return Set.of();
        }
        Set<String> ids = new TreeSet<>();
        extractTextColors(idx, ids);
        extractDyeColors(idx, ids);
        extractMapColors(idx, ids);
        return ids;
    }

    private static void extractTextColors(GameIndex idx, Set<String> out) {
        Set<String> enumColors = extractEnumConstants(idx, CHAT_FORMATTING_CLASSES);
        if (!enumColors.isEmpty()) {
            for (String c : enumColors) {
                if (!NON_COLOR_FORMATTING.contains(c)) {
                    out.add("text/" + c);
                }
            }
            return;
        }
        if (hasClass(idx, "net.minecraft.client.gui.FontRenderer", "net.minecraft.client.gui.Font")) {
            LEGACY_TEXT_COLORS.forEach(c -> out.add("text/" + c));
        }
    }

    private static void extractDyeColors(GameIndex idx, Set<String> out) {
        Set<String> enumColors = extractEnumConstants(idx, DYE_COLOR_CLASSES);
        boolean hasFirework = hasMethod(idx, DYE_COLOR_CLASSES, "getFireworkColor") || hasClass(idx, FIREWORK_CLASSES);
        boolean hasSignText = hasMethod(idx, DYE_COLOR_CLASSES, "getTextColor");
        if (!enumColors.isEmpty()) {
            for (String c : enumColors) {
                out.add("dye/" + c);
                if (hasFirework) {
                    out.add("firework/" + c);
                }
                if (hasSignText) {
                    out.add("sign/" + c);
                }
            }
            return;
        }
        if (hasClass(idx, "net.minecraft.item.ItemDye")) {
            for (String c : LEGACY_DYE_COLORS) {
                out.add("dye/" + c);
                if (hasFirework) {
                    out.add("firework/" + c);
                }
            }
        }
    }

    private static void extractMapColors(GameIndex idx, Set<String> out) {
        for (String cls : MAP_COLOR_CLASSES) {
            GameClassInfo info = idx.classes().get(cls);
            if (info == null) {
                continue;
            }
            for (String field : info.fields()) {
                if ("$VALUES".equals(field) || field.startsWith("field_") || field.startsWith("func_") || !cls.equals(info.fieldTypes().get(field))) {
                    continue;
                }
                String snake = MinecraftNaming.toSnakeId(field);
                if (IGNORED_MAP_FIELDS.contains(snake)) {
                    continue;
                }
                out.add("map/" + snake);
            }
        }
    }

    private static String canonicalTargetId(String id, Set<String> currentIds) {
        if (currentIds.contains(id)) {
            return id;
        }
        if ("dye/silver".equals(id)) {
            return "dye/light_gray";
        }
        if ("firework/silver".equals(id)) {
            return "firework/light_gray";
        }
        if ("sign/silver".equals(id)) {
            return "sign/light_gray";
        }
        if (id.startsWith("map/")) {
            String base = id.substring(4);
            if (base.endsWith("_color")) {
                base = base.substring(0, base.length() - 6);
            }
            if (base.endsWith("_stained_hardened_clay")) {
                String clayColor = base.substring(0, base.length() - "_stained_hardened_clay".length());
                clayColor = switch (clayColor) {
                    case "lime" -> "light_green";
                    case "silver" -> "light_gray";
                    default -> clayColor;
                };
                String mapped = "map/terracotta_" + clayColor;
                if (currentIds.contains(mapped)) {
                    return mapped;
                }
            }
            if (base.endsWith("_terracotta")) {
                String clayColor = base.substring(0, base.length() - "_terracotta".length());
                clayColor = switch (clayColor) {
                    case "lime" -> "light_green";
                    case "silver" -> "light_gray";
                    default -> clayColor;
                };
                String mapped = "map/terracotta_" + clayColor;
                if (currentIds.contains(mapped)) {
                    return mapped;
                }
            }
            if ("light_gray".equals(base) && currentIds.contains("map/color_light_gray")) {
                return "map/color_light_gray";
            }
            String alias = LEGACY_MAP_COLOR_ALIASES.get(base);
            if (alias != null && currentIds.contains("map/" + alias)) {
                return "map/" + alias;
            }
            if (currentIds.contains("map/" + base)) {
                return "map/" + base;
            }
        }
        return id;
    }

    private static Set<String> extractEnumConstants(GameIndex idx, List<String> classes) {
        Set<String> result = new TreeSet<>();
        for (String cls : classes) {
            GameClassInfo info = idx.classes().get(cls);
            if (info == null) {
                continue;
            }
            for (String field : info.fields()) {
                if ("$VALUES".equals(field) || field.startsWith("field_") || field.startsWith("func_") || !cls.equals(info.fieldTypes().get(field))) {
                    continue;
                }
                if (!field.equals(field.toUpperCase(Locale.ROOT))) {
                    continue;
                }
                result.add(MinecraftNaming.toSnakeId(field));
            }
        }
        return result;
    }

    private static boolean hasClass(GameIndex idx, String... classes) {
        return List.of(classes).stream().anyMatch(idx.classes()::containsKey);
    }

    private static boolean hasClass(GameIndex idx, List<String> classes) {
        return classes.stream().anyMatch(idx.classes()::containsKey);
    }

    private static boolean hasMethod(GameIndex idx, List<String> classes, String... names) {
        return classes.stream().map(idx.classes()::get).filter(i -> i != null).anyMatch(i -> List.of(names).stream().anyMatch(i.methods()::contains));
    }

    public record ColorEntry(String method, String id, String targetId) {}

    public record VersionedColorSpec(Map<String, List<ColorEntry>> entries) {}

}
