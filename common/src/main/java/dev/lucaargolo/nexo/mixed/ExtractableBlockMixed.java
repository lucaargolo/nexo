package dev.lucaargolo.nexo.mixed;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface ExtractableBlockMixed {

    boolean nexo$canHarvest(@NotNull BlockState state, @Nullable Player player);

}
