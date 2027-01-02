package dev.lucaargolo.nexo;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.NexoException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public abstract class NexoModDiscoveryHandler {

    private static final String MOD_JSON = "nexo.mod.json";

    protected final @NotNull Map<String, Nexo.Mod> mods = new ConcurrentHashMap<>();
    protected final @NotNull Nexo nexo;

    private final Map<String, URLClassLoader> loaders = new HashMap<>();
    private final Map<String, JarFile> modJars = new ConcurrentHashMap<>();
    private final List<ModDescriptor> discoveredMods = new ArrayList<>();
    private boolean discoveryComplete;
    private boolean modsInitialized;

    public NexoModDiscoveryHandler(@NotNull Nexo nexo) {
        this.nexo = nexo;
    }

    public final @NotNull Collection<Nexo.Mod> getMods() {
        return List.copyOf(mods.values());
    }

    public abstract void init();

    public final @Nullable Nexo.Mod getMod(@NotNull String id) {
        return mods.get(id);
    }

    public final void initializeMods() {
        if (!this.discoveryComplete) {
            throw new IllegalStateException("Nexo mods cannot be initialized before discovery completes");
        }
        if (this.modsInitialized) {
            return;
        }
        this.modsInitialized = true;

        ClassLoader parentCl = NexoModDiscoveryHandler.class.getClassLoader();
        int initialized = 0;
        for (ModDescriptor descriptor : this.discoveredMods) {
            if (descriptor.entrypoint != null && !descriptor.entrypoint.isEmpty()) {
                instantiateMod(loadEntrypoint(descriptor, parentCl), nexo);
                initialized++;
            }
        }
        NexoMinecraft.LOGGER.info("Nexo mod initialization complete: {} mods initialized", initialized);
    }

    public final byte @Nullable [] readModResource(@NotNull Nexo.Mod mod, @NotNull String resource) throws IOException {
        Path modPath = mod.path();
        if (Files.isDirectory(modPath)) {
            Path file = modPath.resolve(resource);
            if (Files.isRegularFile(file)) {
                return Files.readAllBytes(file);
            }
            URL resourceUrl = Thread.currentThread().getContextClassLoader().getResource(resource);
            if (resourceUrl != null) {
                try (InputStream is = resourceUrl.openStream()) {
                    return is.readAllBytes();
                }
            }
            return null;
        }
        JarFile jar = this.modJars.get(mod.value());
        if (jar == null) {
            JarFile opened = new JarFile(modPath.toFile());
            JarFile existing = this.modJars.putIfAbsent(mod.value(), opened);
            if (existing != null) {
                opened.close();
                jar = existing;
            } else {
                jar = opened;
            }
        }
        JarEntry entry = jar.getJarEntry(resource);
        if (entry == null || entry.isDirectory()) {
            return null;
        }
        try (InputStream is = jar.getInputStream(entry)) {
            return is.readAllBytes();
        }
    }

    protected final void init(@NotNull Collection<@NotNull Path> jarPaths, @NotNull Collection<@NotNull Path> dirPaths) {
        if (this.discoveryComplete) {
            throw new IllegalStateException("Nexo mod discovery has already completed");
        }

        List<ModDescriptor> descriptors = new ArrayList<>();
        jarPaths.parallelStream()
                .map(NexoModDiscoveryHandler::scanJarForModJson)
                .filter(Objects::nonNull)
                .forEachOrdered(descriptors::add);
        for (Path dirPath : dirPaths) {
            scanDirectoryForModJson(dirPath, descriptors);
        }

        int discovered = 0;
        for (ModDescriptor descriptor : descriptors) {
            NexoMinecraft.LOGGER.info("Discovered Nexo mod {} ({}) at {}", descriptor.id, descriptor.name, descriptor.sourcePath);
            discovered++;
            if (mods.containsKey(descriptor.id)) {
                continue;
            }

            Nexo.Mod mod = new Nexo.Mod(descriptor.id, descriptor.name, descriptor.description, descriptor.version, descriptor.authors, descriptor.sourcePath);
            mods.put(descriptor.id, mod);
            this.discoveredMods.add(descriptor);
        }

        this.discoveryComplete = true;
        NexoMinecraft.LOGGER.info("Nexo mod scan complete: {} entries, {} mods discovered", jarPaths.size() + dirPaths.size(), discovered);
    }

    private Class<?> loadEntrypoint(ModDescriptor descriptor, ClassLoader parentCl) {
        try {
            if (Files.isRegularFile(descriptor.sourcePath)) {
                // JAR: create a classloader for this JAR
                URL url = descriptor.sourcePath.toUri().toURL();
                URLClassLoader previous = this.loaders.remove(descriptor.id);
                if (previous != null) {
                    try {
                        previous.close();
                    } catch (IOException exception) {
                        NexoMinecraft.LOGGER.warn("Failed to close classloader for mod {}", descriptor.id, exception);
                    }
                }
                URLClassLoader jarLoader = new URLClassLoader(new URL[]{url}, parentCl);
                this.loaders.put(descriptor.id, jarLoader);
                return jarLoader.loadClass(descriptor.entrypoint);
            } else {
                // Directory: class should be on the system classpath
                return Class.forName(descriptor.entrypoint, false, parentCl);
            }
        } catch (Exception e) {
            throw new NexoException("Failed to find Nexo mod entrypoint", e);
        }
    }

    protected static void addPath(@NotNull Path path, @NotNull Collection<@NotNull Path> jars, @NotNull Collection<@NotNull Path> dirs) {
        try {
            if (Files.isDirectory(path)) {
                dirs.add(path);
            } else if (path.getFileName() != null && path.getFileName().toString().endsWith(".jar") && Files.isRegularFile(path)) {
                jars.add(path);
            }
        } catch (SecurityException | UnsupportedOperationException exception) {
            NexoMinecraft.LOGGER.warn("Failed to inspect Nexo mod discovery path {}", path, exception);
        }
    }

    private static @Nullable ModDescriptor scanJarForModJson(Path jarPath) {
        try (JarFile jar = new JarFile(jarPath.toFile())) {
            JarEntry entry = jar.getJarEntry(MOD_JSON);
            if (entry != null) {
                try (InputStream is = jar.getInputStream(entry); InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                    JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
                    return parseModDescriptor(json, jarPath);
                }
            }
        } catch (IOException e) {
            NexoMinecraft.LOGGER.warn("Failed to scan JAR for {}: {}", jarPath, e.getMessage());
        }
        return null;
    }

    private static void scanDirectoryForModJson(Path dirPath, List<ModDescriptor> descriptors) {
        Path jsonPath = dirPath.resolve(MOD_JSON);
        if (Files.isRegularFile(jsonPath)) {
            try (InputStreamReader reader = new InputStreamReader(Files.newInputStream(jsonPath), StandardCharsets.UTF_8)) {
                JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
                ModDescriptor descriptor = parseModDescriptor(json, dirPath);
                descriptors.add(descriptor);
            } catch (IOException e) {
                NexoMinecraft.LOGGER.warn("Failed to read {}: {}", jsonPath, e.getMessage());
            }
        }
    }

    private static ModDescriptor parseModDescriptor(JsonObject json, Path sourcePath) {
        try {
            String id = json.get("id").getAsString();
            String name = json.has("name") ? json.get("name").getAsString() : "";
            String description = json.has("description") ? json.get("description").getAsString() : "";
            String version = json.has("version") ? json.get("version").getAsString() : "0.0.0";
            String entrypoint = json.has("entrypoint") ? json.get("entrypoint").getAsString() : "";

            String[] authors;
            if (json.has("authors") && json.get("authors").isJsonArray()) {
                JsonArray authorsArray = json.getAsJsonArray("authors");
                authors = new String[authorsArray.size()];
                for (int i = 0; i < authorsArray.size(); i++) {
                    authors[i] = authorsArray.get(i).getAsString();
                }
            } else {
                authors = new String[0];
            }

            return new ModDescriptor(id, name, description, version, Arrays.asList(authors), entrypoint, sourcePath);
        } catch (Exception e) {
            throw new NexoException("Failed to parse Nexo mod descriptor", e);
        }
    }

    private static void instantiateMod(Class<?> modClass, Nexo nexo) {
        try {
            try {
                Constructor<?> ctor = modClass.getDeclaredConstructor(Nexo.class);
                ctor.setAccessible(true);
                ctor.newInstance(nexo);
            } catch (NoSuchMethodException e) {
                Constructor<?> ctor = modClass.getDeclaredConstructor();
                ctor.setAccessible(true);
                ctor.newInstance();
            }
        } catch (Exception e) {
            throw new NexoException("Failed to instantiate Nexo mod", e);
        }
    }

    private record ModDescriptor(String id, String name, String description, String version, List<String> authors, String entrypoint, Path sourcePath) {}

}
