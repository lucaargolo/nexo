package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.NexoException;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforgespi.language.*;
import net.neoforged.neoforgespi.locating.ForgeFeature;
import net.neoforged.neoforgespi.locating.IModFile;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;

import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class NeoForgeNexoModContainer extends ModContainer {

    public NeoForgeNexoModContainer(Nexo.Mod mod) {
        super(new ModInfo(mod));
    }

    @Override
    public IEventBus getEventBus() {
        return null;
    }

    private record ModInfo(Nexo.Mod mod) implements IModInfo {

        @Override
        public String getModId() {
            return mod.value();
        }

        @Override
        public String getDisplayName() {
            return mod.name();
        }

        @Override
        public String getDescription() {
            return mod.description();
        }

        @Override
        public ArtifactVersion getVersion() {
            try {
                return new DefaultArtifactVersion(mod.version());
            } catch (IllegalArgumentException e) {
                try {
                    return new DefaultArtifactVersion("0.0.0");
                } catch (IllegalArgumentException ex) {
                    NexoException nex = new NexoException("Failed to parse mod version '" + mod.version() + "', fallback '0.0.0' also failed", ex);
                    nex.addSuppressed(e);
                    throw nex;
                }
            }
        }

        @Override
        public List<? extends ModVersion> getDependencies() {
            return List.of();
        }

        @Override
        public List<? extends ForgeFeature.Bound> getForgeFeatures() {
            return List.of();
        }

        @Override
        public String getNamespace() {
            return mod.value();
        }

        @Override
        public Map<String, Object> getModProperties() {
            return Map.of();
        }

        @Override
        public Optional<URL> getUpdateURL() {
            return Optional.empty();
        }

        @Override
        public Optional<URL> getModURL() {
            return Optional.empty();
        }

        @Override
        public Optional<String> getLogoFile() {
            return Optional.empty();
        }

        @Override
        public boolean getLogoBlur() {
            return false;
        }

        @Override
        public IConfigurable getConfig() {
            return Config.INSTANCE;
        }

        @Override
        public IModFileInfo getOwningFile() {
            return new FileInfo(this);
        }

        @Override
        public IModLanguageLoader getLoader() {
            return Loader.INSTANCE;
        }

    }

    private record FileInfo(ModInfo modInfo) implements IModFileInfo {
        @Override
        public List<IModInfo> getMods() {
            return List.of(modInfo);
        }

        @Override
        public List<LanguageSpec> requiredLanguageLoaders() {
            return List.of();
        }

        @Override
        public boolean showAsResourcePack() {
            return false;
        }

        @Override
        public boolean showAsDataPack() {
            return false;
        }

        @Override
        public Map<String, Object> getFileProperties() {
            return Map.of();
        }

        @Override
        public String getLicense() {
            return "";
        }

        @Override
        public String moduleName() {
            return modInfo.mod().value();
        }

        @Override
        public String versionString() {
            return modInfo.mod().version();
        }

        @Override
        public List<String> usesServices() {
            return List.of();
        }

        @Override
        public IModFile getFile() {
            return null;
        }

        @Override
        public IConfigurable getConfig() {
            return Config.INSTANCE;
        }
    }

    private static class Loader implements IModLanguageLoader {
        static final Loader INSTANCE = new Loader();
        @Override
        public String name() {
            return "nexo";
        }
        @Override
        public String version() {
            return "1.0";
        }
        @Override
        public ModContainer loadMod(IModInfo info, ModFileScanData scanData, ModuleLayer layer) {
            throw new UnsupportedOperationException("Nexo synthetic mod containers are injected into ModList and cannot be loaded through the language loader");
        }
    }

    private static class Config implements IConfigurable {
        static final Config INSTANCE = new Config();
        @Override
        public <T> Optional<T> getConfigElement(String... keys) {
            return Optional.empty();
        }
        @Override
        public List<? extends IConfigurable> getConfigList(String... keys) {
            return List.of();
        }
    }
}
