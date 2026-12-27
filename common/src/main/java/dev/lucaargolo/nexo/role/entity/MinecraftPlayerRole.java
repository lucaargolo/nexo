package dev.lucaargolo.nexo.role.entity;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.role.entity.PlayerRole;
import dev.lucaargolo.nexo.feature.entity.MinecraftEntity;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;
import java.util.function.Function;

public class MinecraftPlayerRole {

    public static @Nullable MinecraftRoleType.Info<Entity, MinecraftEntity.Parameters> craft(
            @NotNull NexoMinecraft nexo,
            @NotNull EntityBase base
    ) {
        if (base.role() instanceof PlayerRole(UUID uuid, String name)) {
            Utils.Extender<Entity> extender = Utils.extend(nexo, ServerPlayer.class);
            Function<MinecraftEntity.Parameters, Entity> function = parameters -> nexo.createFakePlayer(parameters.level(), uuid, name);
            return new MinecraftRoleType.Info<>(extender, function);
        }
        return null;
    }

}
