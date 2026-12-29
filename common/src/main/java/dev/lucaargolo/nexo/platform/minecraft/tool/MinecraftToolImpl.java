package dev.lucaargolo.nexo.platform.minecraft.tool;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.tool.MinecraftTool;
import dev.lucaargolo.nexo.api.platform.minecraft.tool.MinecraftTools;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftToolImpl implements MinecraftTool {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull TagKey<Block> mineableTag;
    private final @NotNull Block referenceBlock;

    public MinecraftToolImpl(@NotNull NexoMinecraft nexo, @NotNull TagKey<Block> mineableTag, @NotNull Block referenceBlock) {
        this.nexo = nexo;
        this.mineableTag = mineableTag;
        this.referenceBlock = referenceBlock;
    }

    @Override
    public float extractability(@Nullable ItemUnit item) {
        if (item == null) {
            return 1.0F;
        }
        ItemStack stack = ((MinecraftItemUnit) item).get();
        if (stack.isEmpty()) {
            return 1.0F;
        }
        Tool tool = stack.get(DataComponents.TOOL);
        if (tool != null) {
            float speed = this.matchingSpeed(tool);
            return speed > 0.0F ? Math.max(1.0F, speed) : 1.0F;
        }
        return Math.max(1.0F, stack.getDestroySpeed(this.referenceBlock.defaultBlockState()));
    }

    @Override
    public float extractability(@Nullable ItemUnit item, @NotNull MinecraftTools.Tier minTier) {
        if (item == null) {
            return 0.0F;
        }
        ItemStack stack = ((MinecraftItemUnit) item).get();
        if (stack.isEmpty()) {
            return 0.0F;
        }
        Tool tool = stack.get(DataComponents.TOOL);
        if (tool != null) {
            if (!this.meetsRequiredTool(tool, stack, minTier)) {
                return 0.0F;
            }
            float speed = this.matchingSpeed(tool);
            return speed > 0.0F ? speed : tool.defaultMiningSpeed();
        }
        BlockState state = (minTier == MinecraftTools.Tier.WOOD ? this.referenceBlock : tierCheckBlock(minTier)).defaultBlockState();
        return stack.isCorrectToolForDrops(state) ? stack.getDestroySpeed(state) : 0.0F;
    }

    @Override
    public boolean matches(@Nullable ItemUnit item) {
        if (item == null) {
            return false;
        }
        ItemStack stack = ((MinecraftItemUnit) item).get();
        if (stack.isEmpty()) {
            return false;
        }
        Tool tool = stack.get(DataComponents.TOOL);
        if (tool != null) {
            return this.matchesMineableRule(tool);
        }
        BlockState state = this.referenceBlock.defaultBlockState();
        return stack.isCorrectToolForDrops(state) || stack.getDestroySpeed(state) > 1.0F;
    }

    @Override
    public boolean matches(@Nullable ItemUnit item, @NotNull MinecraftTools.Tier minTier) {
        return this.extractability(item, minTier) > 0.0F;
    }

    private boolean meetsRequiredTool(@NotNull Tool tool, @NotNull ItemStack stack, @NotNull MinecraftTools.Tier minTier) {
        if (!this.matchesMineableRule(tool)) {
            return false;
        }
        if (minTier == MinecraftTools.Tier.WOOD) {
            return true;
        }
        Holder<Block> tierHolder = tierCheckBlock(minTier).defaultBlockState().getBlockHolder();
        for (Tool.Rule rule : tool.rules()) {
            if (rule.correctForDrops().isPresent() && this.holderMatches(rule.blocks(), tierHolder)) {
                if (!rule.correctForDrops().get()) {
                    return false;
                }
                break;
            }
        }
        if (minTier == MinecraftTools.Tier.NETHERITE) {
            return !(stack.getItem() instanceof TieredItem tiered) || tiered.getTier().getSpeed() >= Tiers.NETHERITE.getSpeed();
        }
        return true;
    }

    private boolean matchesMineableRule(@NotNull Tool tool) {
        Holder<Block> refHolder = this.referenceBlock.defaultBlockState().getBlockHolder();
        for (Tool.Rule rule : tool.rules()) {
            if (rule.correctForDrops().orElse(false) && this.blocksMatchMineable(rule.blocks(), refHolder)) {
                return true;
            }
        }
        return false;
    }

    private float matchingSpeed(@NotNull Tool tool) {
        Holder<Block> refHolder = this.referenceBlock.defaultBlockState().getBlockHolder();
        for (Tool.Rule rule : tool.rules()) {
            if (rule.speed().isPresent() && this.blocksMatchMineable(rule.blocks(), refHolder)) {
                return rule.speed().get();
            }
        }
        return 0.0F;
    }

    private boolean blocksMatchMineable(@NotNull HolderSet<Block> blocks, @NotNull Holder<Block> refHolder) {
        if (blocks instanceof HolderSet.Named<Block> named && named.key().equals(this.mineableTag)) {
            return true;
        }
        return this.holderMatches(blocks, refHolder);
    }

    private boolean holderMatches(@NotNull HolderSet<Block> blocks, @NotNull Holder<Block> holder) {
        if (this.nexo.getTagHandler().isBuildingBlockTags()) {
            if (blocks instanceof HolderSet.Named<Block> named) {
                return this.nexo.getTagHandler().isInBuildingBlockTag(named.key().location(), holder);
            }
            return blocks.contains(holder);
        }
        return blocks.contains(holder);
    }

    private static @NotNull Block tierCheckBlock(@NotNull MinecraftTools.Tier minTier) {
        return switch (minTier) {
            case WOOD -> Blocks.STONE;
            case STONE -> Blocks.IRON_ORE;
            case IRON -> Blocks.DIAMOND_ORE;
            case DIAMOND, NETHERITE -> Blocks.OBSIDIAN;
        };
    }

}
