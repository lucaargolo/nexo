package dev.lucaargolo.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.FeatureRegisteredEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.command.SimpleCommand;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class CommandTest {

    private CommandTest() {
    }

    public static void register(@NotNull Nexo nexo) {
        nexo.on(FeatureRegisteredEvent.class, event -> {
            if (event.value() instanceof CommandBase command) {
                if (nexo.getFeature(Feature.Type.COMMAND, command.location()) != command) {
                    throw new IllegalStateException("Command feature was not available from its registration event: " + command.location());
                }
                nexo.getLogger().info("Command feature registered: {}", command.location());
            }
            return true;
        });

        dev.lucaargolo.nexo.api.role.Role testRole = new dev.lucaargolo.nexo.api.role.Role() {};
        IntegerData number = nexo.registerFeature(new IntegerData(0), NexoTestMod.id("command_number"));
        SimpleCommand.Builder server = SimpleCommand.server("nexo_test_server").role(() -> testRole);
        server.literal("test").executes(command -> {
           if (command.role() != testRole) {
               throw new IllegalStateException("Command unit role was not propagated");
           }
           CommandBase mcc = Objects.requireNonNull(nexo.getFeature(Feature.Type.COMMAND, Location.of("minecraft", "time")), "Vanilla time command was not found");
           command.send(Text.literal("server test time=" + mcc.location()));
           return 1;
        });
        server.literal("range")
                .argument("minimum", number)
                .argument("maximum", number)
                .executes(command -> {
                    int minimum = command.argument("minimum", number);
                    int maximum = command.argument("maximum", number);
                    command.send(Text.literal("server range=" + minimum + ".." + maximum));
                    return 1;
                });
        server.literal("who").requires(Objects::nonNull).executes(command -> {
            command.send(Text.literal("server entity=" + Objects.requireNonNull(command.entity()).feature().location()));
            return 1;
        });
        SimpleCommand serverCommand = server.build();
        if (serverCommand.role() != testRole) {
            throw new IllegalStateException("Command feature role was not set");
        }
        nexo.registerFeature(serverCommand, NexoTestMod.id("server_commands"));

        SimpleCommand.Builder serverExtension = SimpleCommand.server("nexo_test_server");
        serverExtension.literal("extension")
                .executes(command -> {
                    command.send(Text.literal("server extension side=" + command.side() + " world=" + (command.world() != null)));
                    return 1;
                })
                .parent()
                .literal("fluent")
                .executes(command -> {
                    command.send(Text.literal("server fluent"));
                    return 1;
                });
        if (serverExtension.root() != serverExtension) {
            throw new IllegalStateException("Builder root mismatch");
        }
        nexo.registerFeature(serverExtension.build(), NexoTestMod.id("server_command_extension"));

        SimpleCommand.Builder vanillaExtension = SimpleCommand.server("time");
        vanillaExtension.literal("nexo_test").executes(command -> {
            CommandBase timeCommand = Objects.requireNonNull(nexo.getFeature(Feature.Type.COMMAND, Location.of("minecraft", "time")), "Vanilla time command was not found");
            command.send(Text.literal("vanilla extension time=" + timeCommand.location()));
            return 1;
        });
        nexo.registerFeature(vanillaExtension.build(), NexoTestMod.id("vanilla_command_extension"));

        SimpleCommand clientCommand = SimpleCommand.client("nexo_test_client")
                .literal("range", range -> range
                        .argument("minimum", number)
                        .argument("maximum", number)
                        .executes(command -> {
                            int minimum = command.argument("minimum", number);
                            int maximum = command.argument("maximum", number);
                            command.send(Text.literal("client range=" + minimum + ".." + maximum));
                            return 1;
                        }))
                .literal("who", who -> who.requires(Objects::nonNull).executes(command -> {
                    command.send(Text.literal("client entity=" + Objects.requireNonNull(command.entity()).feature().location()));
                    return 1;
                }))
                .build();
        nexo.registerFeature(clientCommand, NexoTestMod.id("client_commands"));
    }

}
