package dev.lucaargolo.nexo.language;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.language.LanguageResource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class MinecraftLanguageHandler {

    private static final @NotNull String DEFAULT_LOCALE = "en_us";

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Map<Location, LanguageResource> registered = new LinkedHashMap<>();
    private volatile @NotNull String locale = DEFAULT_LOCALE;
    private volatile @NotNull Language language = new Language(DEFAULT_LOCALE, Map.of(), MinecraftLanguageHandler::minecraftTranslation);

    public MinecraftLanguageHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public @NotNull Language language() {
        return this.language;
    }

    public @Nullable String translateNexo(@NotNull String key) {
        return this.language.entries().get(key);
    }

    public void register(@NotNull LanguageResource resource) {
        this.registered.put(resource.location(), resource);
        this.rebuildEntries();
    }

    public void select(@NotNull String selectedLocale) {
        String selected = normalize(selectedLocale);
        this.locale = selected;
        this.rebuildEntries();
        this.nexo.getLogger().debug("Selected Nexo language {} with {} translations", selected, this.language.entries().size());
    }

    private void rebuildEntries() {
        List<String> fallbacks = fallbackLocales(this.locale);
        Map<String, String> merged = new LinkedHashMap<>();
        for (int index = fallbacks.size() - 1; index >= 0; index--) {
            String fallback = fallbacks.get(index);
            for (LanguageResource resource : this.registered.values()) {
                Language loaded = resource.language();
                if (loaded.locale().equals(fallback)) {
                    merged.putAll(loaded.entries());
                }
            }
        }
        this.language = new Language(this.locale, merged, MinecraftLanguageHandler::minecraftTranslation);
    }

    private static @Nullable String minecraftTranslation(@NotNull String key) {
        net.minecraft.locale.Language language = net.minecraft.locale.Language.getInstance();
        String value = language.has(key) ? language.getOrDefault(key, key) : null;
        return value == null ? null : MinecraftLanguageConversions.minecraftToNexo(value);
    }

    private static @NotNull List<String> fallbackLocales(@NotNull String locale) {
        List<String> result = new ArrayList<>(3);
        String normalized = normalize(locale);
        result.add(normalized);
        int separator = normalized.indexOf('_');
        if (separator > 0) {
            result.add(normalized.substring(0, separator));
        }
        if (!result.contains(DEFAULT_LOCALE)) {
            result.add(DEFAULT_LOCALE);
        }
        return result;
    }

    private static @NotNull String normalize(@NotNull String locale) {
        return locale.trim().toLowerCase(Locale.ROOT).replace('-', '_');
    }

}
