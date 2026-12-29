package dev.lucaargolo.nexo.platform.minecraft.tool;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.tool.MinecraftTool;
import dev.lucaargolo.nexo.api.platform.minecraft.tool.MinecraftTools;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

public final class MinecraftToolsImpl implements MinecraftTools {

    private final @NotNull MinecraftTool pickaxe;
    private final @NotNull MinecraftTool axe;
    private final @NotNull MinecraftTool shovel;
    private final @NotNull MinecraftTool hoe;

    public MinecraftToolsImpl(@NotNull NexoMinecraft nexo) {
        this.pickaxe = new MinecraftToolImpl(nexo, BlockTags.MINEABLE_WITH_PICKAXE, Blocks.STONE);
        this.axe = new MinecraftToolImpl(nexo, BlockTags.MINEABLE_WITH_AXE, Blocks.OAK_PLANKS);
        this.shovel = new MinecraftToolImpl(nexo, BlockTags.MINEABLE_WITH_SHOVEL, Blocks.DIRT);
        this.hoe = new MinecraftToolImpl(nexo, BlockTags.MINEABLE_WITH_HOE, Blocks.HAY_BLOCK);
    }

    @Override
    public @NotNull MinecraftTool pickaxe() {
        return this.pickaxe;
    }

    @Override
    public @NotNull MinecraftTool axe() {
        return this.axe;
    }

    @Override
    public @NotNull MinecraftTool shovel() {
        return this.shovel;
    }

    @Override
    public @NotNull MinecraftTool hoe() {
        return this.hoe;
    }

}
