package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.NexoException;
import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NeoForgeMinecraftTestHandler extends MinecraftTestHandler {

    public NeoForgeMinecraftTestHandler(@NotNull NeoForgeNexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    protected @NotNull ProcessBuilder createWorkerProcess(
            @NotNull Side side,
            @NotNull Path runDir,
            @NotNull Map<String, String> properties,
            int clientIndex
    ) {
        List<String> command = buildBaseWorkerCommand(side, properties, null);

        List<String> launchTokens = resolveLaunchTokens();
        if (launchTokens.isEmpty()) {
            throw new IllegalStateException("Could not determine NeoForge launch arguments from sun.java.command");
        }
        command.add(launchTokens.get(0));

        for (int i = 1; i < launchTokens.size(); i++) {
            String token = launchTokens.get(i);
            if (token.equals("--launchTarget") && i + 1 < launchTokens.size()) {
                command.add("--launchTarget");
                command.add(side == Side.CLIENT ? "forgeclientdev" : "forgeserverdev");
                i++;
                continue;
            }
            if ((token.equals("--gameDir") || token.equals("--username") || token.equals("--uuid")) && i + 1 < launchTokens.size()) {
                i++;
                continue;
            }
            if (side == Side.SERVER && (token.equals("--assetIndex") || token.equals("--assetsDir")
                    || token.equals("--accessToken") || token.equals("--version") || token.equals("--versionType"))
                    && i + 1 < launchTokens.size()) {
                i++;
                continue;
            }
            if (token.equals("--nogui")) {
                continue;
            }
            command.add(token);
        }

        if (side == Side.CLIENT) {
            try {
                Path configDir = runDir.resolve("config");
                Files.createDirectories(configDir);
                Files.writeString(configDir.resolve("fml.toml"), "earlyWindowControl = false\n");
            } catch (IOException exception) {
                throw new NexoException("Failed to write NeoForge headless fml.toml", exception);
            }
            command.add("--gameDir");
            command.add(runDir.toAbsolutePath().toString());
            command.add("--username");
            command.add("NexoTest" + Math.max(0, clientIndex));
        } else {
            command.add("--nogui");
        }

        ProcessBuilder builder = new ProcessBuilder(command);
        builder.directory(runDir.toFile());
        return builder;
    }

    private static @NotNull List<String> resolveLaunchTokens() {
        String sunCommand = System.getProperty("sun.java.command", "").trim();
        if (sunCommand.isEmpty()) {
            return List.of();
        }
        String[] parts = sunCommand.split("\\s+");
        if (parts.length > 0 && parts[0].equals("net.neoforged.devlaunch.Main")) {
            for (int i = 1; i < parts.length; i++) {
                String arg = parts[i].startsWith("@") ? parts[i].substring(1) : parts[i];
                Path path = Path.of(arg);
                if (Files.isRegularFile(path)) {
                    return readDevLaunchArgsFile(path);
                }
            }
            String legacyFile = System.getProperty("legacyClassPath.file");
            if (legacyFile != null) {
                Path dir = Path.of(legacyFile).getParent();
                if (dir != null) {
                    for (String candidate : List.of("testRunProgramArgs.txt", "clientRunProgramArgs.txt")) {
                        Path path = dir.resolve(candidate);
                        if (Files.isRegularFile(path)) {
                            return readDevLaunchArgsFile(path);
                        }
                    }
                }
            }
        }
        return List.of(parts);
    }

    private static @NotNull List<String> readDevLaunchArgsFile(@NotNull Path path) {
        try {
            List<String> tokens = new ArrayList<>();
            for (String line : Files.readAllLines(path)) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                tokens.add(trimmed);
            }
            return tokens;
        } catch (IOException exception) {
            throw new NexoException("Failed to read NeoForge DevLaunch args file " + path, exception);
        }
    }

}
