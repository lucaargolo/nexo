package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.util.Side;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class FabricMinecraftTestHandler extends MinecraftTestHandler {

    private static final String KNOT_CLIENT = "net.fabricmc.loader.impl.launch.knot.KnotClient";
    private static final String KNOT_SERVER = "net.fabricmc.loader.impl.launch.knot.KnotServer";

    public FabricMinecraftTestHandler(@NotNull FabricNexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    protected @NotNull ProcessBuilder createWorkerProcess(
            @NotNull Side side,
            @NotNull Path runDir,
            @NotNull Map<String, String> properties,
            int clientIndex
    ) {
        List<String> command = buildBaseWorkerCommand(side, properties, arg -> {
            if (arg.startsWith("-Dfabric.dli.env=")) {
                return "-Dfabric.dli.env=" + (side == Side.CLIENT ? "client" : "server");
            }
            if (arg.startsWith("-Dfabric.dli.main=")) {
                return "-Dfabric.dli.main=" + (side == Side.CLIENT ? KNOT_CLIENT : KNOT_SERVER);
            }
            return arg;
        });

        String sunCommand = System.getProperty("sun.java.command", "");
        String[] parts = sunCommand.isBlank() ? new String[0] : sunCommand.split("\\s+");
        String mainClass = parts.length > 0 ? parts[0] : (side == Side.CLIENT ? KNOT_CLIENT : KNOT_SERVER);
        if (mainClass.endsWith("KnotClient") && side == Side.SERVER) {
            mainClass = KNOT_SERVER;
        } else if (mainClass.endsWith("KnotServer") && side == Side.CLIENT) {
            mainClass = KNOT_CLIENT;
        }
        command.add(mainClass);

        if (side == Side.CLIENT) {
            for (int i = 1; i < parts.length; i++) {
                String token = parts[i];
                if ((token.equals("--gameDir") || token.equals("--username") || token.equals("--uuid")) && i + 1 < parts.length) {
                    i++;
                    continue;
                }
                if (token.equals("--nogui")) {
                    continue;
                }
                command.add(token);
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

}
