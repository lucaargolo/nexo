package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.util.Utils;
import net.neoforged.fml.ModList;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforgespi.language.IModFileInfo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class NeoForgeNexoModDiscoveryHandler extends NexoModDiscoveryHandler {

    public NeoForgeNexoModDiscoveryHandler(NeoForgeNexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public void init() {
        Set<Path> jars = new LinkedHashSet<>();
        Set<Path> dirs = new LinkedHashSet<>();

        String legacyCp = System.getProperty("legacyClassPath");
        if (legacyCp != null) {
            for (String entry : legacyCp.split(File.pathSeparator)) {
                NexoModDiscoveryHandler.addPath(Path.of(entry), jars, dirs);
            }
        }

        String sysCp = System.getProperty("java.class.path");
        if (sysCp != null) {
            for (String entry : sysCp.split(File.pathSeparator)) {
                NexoModDiscoveryHandler.addPath(Path.of(entry), jars, dirs);
            }
        }

        Path modsDir = FMLPaths.MODSDIR.get();
        if (Files.isDirectory(modsDir)) {
            try (var stream = Files.list(modsDir)) {
                stream.filter(p -> p.getFileName().toString().endsWith(".jar"))
                      .forEach(p -> NexoModDiscoveryHandler.addPath(p, jars, dirs));
            } catch (IOException e) {
                NexoMinecraft.LOGGER.error("Failed to list NeoForge mods directory '{}'", modsDir, e);
            }
        }

        NeoForgeNexoMinecraft nexo = (NeoForgeNexoMinecraft) this.nexo;
        init(jars, dirs);
        nexo.modBus().addListener(this::onLoadComplete);
    }

    private void onLoadComplete(FMLLoadCompleteEvent event) {
        try {
            ModList modList = ModList.get();

            // Replace immutable mods list with mutable copy
            List<Object> modsList = new ArrayList<>(Utils.getField(ModList.class, "mods", modList, Nexo.<List<Object>>type(List.class)));
            Utils.setField(ModList.class, "mods", modList, modsList);

            // Replace immutable indexedMods with mutable copy
            Map<String, Object> indexedMods = new HashMap<>(Utils.getField(ModList.class, "indexedMods", modList, Nexo.<Map<String, Object>>type(Map.class)));
            Utils.setField(ModList.class, "indexedMods", modList, indexedMods);

            // Replace immutable sortedContainers (what getSortedMods() returns — the mod list screen reads this)
            List<Object> sortedContainers = new ArrayList<>(Utils.getField(ModList.class, "sortedContainers", modList, Nexo.<List<Object>>type(List.class)));
            Utils.setField(ModList.class, "sortedContainers", modList, sortedContainers);

            // Also add to sortedList (getMods() for IModInfo access)
            List<Object> sortedList = new ArrayList<>(Utils.getField(ModList.class, "sortedList", modList, Nexo.<List<Object>>type(List.class)));
            Utils.setField(ModList.class, "sortedList", modList, sortedList);

            IModFileInfo owningFile = modList.getModContainerById(Nexo.MOD_ID).orElseThrow().getModInfo().getOwningFile();
            for (Nexo.Mod mod : this.mods.values()) {
                NeoForgeNexoModContainer container = new NeoForgeNexoModContainer(mod, owningFile);
                modsList.add(container);
                indexedMods.put(mod.value(), container);
                sortedContainers.add(container);
                sortedList.add(container.getModInfo());
                NexoMinecraft.LOGGER.info("Registered Nexo mod '{}' in NeoForge ModList", mod.value());
            }
        } catch (Exception e) {
            NexoMinecraft.LOGGER.error("Failed to register Nexo mods in NeoForge ModList", e);
        }
    }
}
