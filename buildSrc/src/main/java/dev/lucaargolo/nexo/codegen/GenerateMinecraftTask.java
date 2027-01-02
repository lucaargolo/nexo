package dev.lucaargolo.nexo.codegen;

import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;
import dev.lucaargolo.nexo.codegen.catalog.WorldCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.FluidCatalogs;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings;
import dev.lucaargolo.nexo.codegen.mapping.ReleaseMappings.GameIndex;
import dev.lucaargolo.nexo.codegen.catalog.ColorCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.ColorCatalogs.VersionedColorSpec;
import dev.lucaargolo.nexo.codegen.catalog.KeyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.KeyCatalogs.VersionedKeySpec;
import dev.lucaargolo.nexo.codegen.catalog.LootCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.MetadataCatalog;
import dev.lucaargolo.nexo.codegen.catalog.CommandCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftNaming.ReleaseQualifications;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot;
import dev.lucaargolo.nexo.codegen.catalog.VersionSnapshot.DataEntries;
import dev.lucaargolo.nexo.codegen.catalog.LegacyCatalogs;
import dev.lucaargolo.nexo.codegen.catalog.SoundCatalogs;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.LoadedRelease;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.Manifest;
import dev.lucaargolo.nexo.codegen.source.MinecraftDownloads.MinecraftProcess;
import dev.lucaargolo.nexo.codegen.mapping.CatalogMappings;
import dev.lucaargolo.nexo.codegen.mapping.CatalogMappings.DataDfuContext;
import dev.lucaargolo.nexo.codegen.mapping.CatalogMappings.NormalizedResult;
import dev.lucaargolo.nexo.codegen.mapping.CatalogMappings.VersionMappings;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes.DataDfuResult;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes.DfuBatchResult;
import dev.lucaargolo.nexo.codegen.probe.DfuProbes.MetadataProbeResult;
import dev.lucaargolo.nexo.codegen.source.PlatformGenerator;
import org.gradle.api.DefaultTask;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Classpath;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.Internal;
import org.gradle.api.tasks.TaskAction;
import org.gradle.jvm.toolchain.JavaToolchainService;
import org.gradle.process.ExecOperations;

import javax.inject.Inject;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class GenerateMinecraftTask extends DefaultTask {

    @Input
    public abstract Property<String> getMinecraftVersion();

    @Input
    public abstract Property<String> getMinecraftVersions();

    @Input
    public abstract Property<Integer> getCurrentJavaVersion();

    @Classpath
    public abstract ConfigurableFileCollection getCommonClasspath();

    @Internal
    public abstract DirectoryProperty getCacheDir();

    @Internal
    public abstract DirectoryProperty getApiOutputDir();

    @Internal
    public abstract DirectoryProperty getCommonOutputDir();

    @TaskAction
    public void generate() throws Exception {
        File cache = getCacheDir().get().getAsFile();
        Files.createDirectories(cache.toPath());

        MinecraftProcess process = new MinecraftProcess(getToolchainService(), getExecOperations());
        DfuProbes probes = new DfuProbes(process, getLogger());
        String currentVersion = getMinecraftVersion().get();
        List<String> minecraftVersions = ReleaseQualifications.parseVersions(getMinecraftVersions().get());
        String latestVersion = ReleaseQualifications.latestVersion(minecraftVersions);
        Manifest manifest = MinecraftDownloads.loadManifest(cache, currentVersion, latestVersion);
        ReleaseQualifications qualifications = ReleaseQualifications.load(manifest, currentVersion, minecraftVersions);
        LoadedRelease current = MinecraftDownloads.loadCurrentRelease(
                process, probes, getLogger(), cache, currentVersion, getCurrentJavaVersion().get(), getCommonClasspath().getFiles(),
                getCommonClasspath().getAsPath(), manifest.versionUrls()
        );
        LoadedRelease latest = latestVersion.equals(currentVersion)
                ? current
                : MinecraftDownloads.loadLatestRelease(process, probes, getLogger(), cache, latestVersion, manifest.versionUrls());
        int currentDataVersion = current.snapshot().dataVersion();
        int latestDataVersion = latest.snapshot().dataVersion();
        DataEntries currentData = current.snapshot().catalogs().data();
        DataEntries latestData = latest.snapshot().catalogs().data();
        Map<String, String> versionUrls = manifest.versionUrls();

        List<VersionSnapshot> allSnapshots = MinecraftNaming.loadAllVersionSnapshots(
                cache, versionUrls, current.snapshot(), latest.snapshot(), qualifications, manifest.releases()
        );
        Map<String, Set<String>> currentRegs = featuresOf(allSnapshots, currentVersion);
        Map<String, Set<String>> latestRegs = featuresOf(allSnapshots, latestVersion);
        Map<String, Map<String, String>> legacyParticleAliases = SoundCatalogs.loadLegacyParticleAliases(cache, versionUrls, currentRegs.get("particles"), allSnapshots);
        SoundCatalogs soundCatalog = SoundCatalogs.load(cache, versionUrls, allSnapshots, currentVersion);

        Map<String, GameIndex> gameIndexes = ReleaseMappings.loadGameIndexes(cache, versionUrls, allSnapshots);
        allSnapshots = WorldCatalogs.populateLegacyStructures(cache, versionUrls, allSnapshots, gameIndexes, currentRegs.get("structures"));
        allSnapshots = FluidCatalogs.addHistoricalProperties(cache, versionUrls, allSnapshots);

        MetadataProbeResult metadataProbe = probes.resolveLegacyMetadata(cache, latest.classpath(), latest.javaVersion(), latestDataVersion, allSnapshots);
        DfuBatchResult dfuResult = probes.resolveAllDfuRenames(
                cache, latest.classpath(), latest.javaVersion(), latestDataVersion, allSnapshots, latestRegs, metadataProbe.itemVariants()
        );
        Map<String, Map<String, String>> latestToCurrent = CatalogMappings.buildLatestToCurrentMaps(currentVersion, currentRegs, latestRegs, dfuResult);
        allSnapshots = WorldCatalogs.applyDecorations(
                cache, versionUrls, allSnapshots, currentRegs.get("decorations"), dfuResult, probes.resolveDecorationBlockStates(allSnapshots, metadataProbe)
        );
        allSnapshots = MetadataCatalog.applyMetadataCatalogs(
                allSnapshots, metadataProbe, latestToCurrent, dfuResult.renames(), currentRegs, currentData, cache, versionUrls
        );

        LootCatalogs lootAliases = LootCatalogs.deriveAliases(
                cache, versionUrls, allSnapshots, currentVersion, currentRegs.get("loots"), dfuResult.renames(), dfuResult.metaFlattening()
        );
        allSnapshots = MinecraftDownloads.applySyntheticResourceIndex(LootCatalogs.applySyntheticLoots(cache, versionUrls, allSnapshots));
        CommandCatalogs commands = new CommandCatalogs(cache, process, getLogger(), versionUrls);
        List<VersionSnapshot> emittedSnapshots = new ArrayList<>();
        for (VersionSnapshot snapshot : qualifications.select(allSnapshots, version -> true)) {
            emittedSnapshots.add(snapshot.withCommands(commands.load(snapshot.version(), currentVersion, latestVersion)));
        }
        currentRegs = featuresOf(emittedSnapshots, currentVersion);
        latestRegs = featuresOf(emittedSnapshots, latestVersion);
        List<VersionedKeySpec> keySpecs = KeyCatalogs.generateKeySpecs(gameIndexes, allSnapshots, currentVersion);
        VersionedColorSpec colorSpec = ColorCatalogs.generateColorSpec(gameIndexes, allSnapshots, currentVersion);
        Map<String, Map<String, String>> tagRenames = CatalogMappings.deriveTagRenames(cache, allSnapshots);

        DataDfuResult dataDfuResult = probes.resolveDataDfuRenames(
                cache, latest.classpath(), latest.javaVersion(), latestDataVersion, currentVersion, allSnapshots, latestData
        );
        DataDfuContext dataContext = CatalogMappings.buildDataDfuContext(currentVersion, latestVersion, currentData, dataDfuResult);

        List<VersionSnapshot> normalizedSnapshots = new ArrayList<>(emittedSnapshots.size());
        Map<String, VersionMappings> mappingsByVersion = new LinkedHashMap<>();
        for (VersionSnapshot snap : emittedSnapshots) {
            VersionMappings raw = CatalogMappings.computeVersionMappings(
                    snap, currentVersion, currentRegs, current.snapshot().catalogs(), latestRegs, latestData,
                    latestToCurrent, dfuResult, dataContext, tagRenames, legacyParticleAliases, soundCatalog, lootAliases
            );
            NormalizedResult normalized = CatalogMappings.normalize(snap, raw, LegacyCatalogs.preFlattening(snap.dataVersion()));
            normalizedSnapshots.add(normalized.snapshot());
            mappingsByVersion.put(snap.version(), normalized.mappings());
        }

        PlatformGenerator.write(
                cache, getApiOutputDir().get().getAsFile(), getCommonOutputDir().get().getAsFile(),
                normalizedSnapshots, mappingsByVersion, keySpecs, colorSpec, currentVersion
        );
        getLogger().lifecycle(
                "Qualified Minecraft releases: {} emitted, {} pending artifact support, {} artifact snapshots, {} aliases.",
                emittedSnapshots.size(), qualifications.entries().size() - emittedSnapshots.size(), allSnapshots.size(), qualifications.aliases().size()
        );
    }

    @Inject
    protected abstract JavaToolchainService getToolchainService();

    @Inject
    protected abstract ExecOperations getExecOperations();

    private static Map<String, Set<String>> featuresOf(List<VersionSnapshot> snapshots, String version) {
        return snapshots.stream().filter(s -> s.version().equals(version)).findFirst().orElseThrow().catalogs().features();
    }

}
