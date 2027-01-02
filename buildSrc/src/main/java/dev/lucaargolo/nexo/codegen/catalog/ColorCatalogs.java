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
                String method = MinecraftNaming.toMethodName(id);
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
                    out.add(c + "_text");
                }
            }
            return;
        }
        if (hasClass(idx, "net.minecraft.client.gui.FontRenderer", "net.minecraft.client.gui.Font")) {
            LEGACY_TEXT_COLORS.forEach(c -> out.add(c + "_text"));
        }
    }

    private static void extractDyeColors(GameIndex idx, Set<String> out) {
        Set<String> enumColors = extractEnumConstants(idx, DYE_COLOR_CLASSES);
        boolean hasFirework = hasMethod(idx, DYE_COLOR_CLASSES, "getFireworkColor") || hasClass(idx, FIREWORK_CLASSES);
        boolean hasSignText = hasMethod(idx, DYE_COLOR_CLASSES, "getTextColor");
        if (!enumColors.isEmpty()) {
            for (String c : enumColors) {
                out.add(c + "_dye");
                if (hasFirework) {
                    out.add(c + "_firework");
                }
                if (hasSignText) {
                    out.add(c + "_sign");
                }
            }
            return;
        }
        if (hasClass(idx, "net.minecraft.item.ItemDye")) {
            for (String c : LEGACY_DYE_COLORS) {
                out.add(c + "_dye");
                if (hasFirework) {
                    out.add(c + "_firework");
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
                out.add(snake + "_map");
            }
        }
    }

    private static String canonicalTargetId(String id, Set<String> currentIds) {
        if (currentIds.contains(id)) {
            return id;
        }
        if ("silver_dye".equals(id)) {
            return "light_gray_dye";
        }
        if ("silver_firework".equals(id)) {
            return "light_gray_firework";
        }
        if ("silver_sign".equals(id)) {
            return "light_gray_sign";
        }
        if (id.endsWith("_map")) {
            String base = id.substring(0, id.length() - 4);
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
                String mapped = "terracotta_" + clayColor + "_map";
                if (currentIds.contains(mapped)) {
                    return mapped;
                }
            }
            String alias = LEGACY_MAP_COLOR_ALIASES.get(base);
            if (alias != null && currentIds.contains(alias + "_map")) {
                return alias + "_map";
            }
            if (currentIds.contains(base + "_map")) {
                return base + "_map";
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
