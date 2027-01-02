package dev.lucaargolo.nexo;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.Units;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.fluid.MinecraftFluid;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.unit.loot.MinecraftLootUnit;
import dev.lucaargolo.nexo.unit.packet.MinecraftPacketUnit;
import dev.lucaargolo.nexo.unit.recipe.MinecraftRecipeUnit;
import dev.lucaargolo.nexo.unit.screen.MinecraftScreenUnit;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class MinecraftUnits implements Units {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftUnits(@NotNull NexoMinecraft nexo) {
        this.nexo = Objects.requireNonNull(nexo, "nexo");
    }

    @Override
    public <T extends Feature<T, U>, U extends Unit<T>> @Nullable U create(@NotNull Feature.Identity<? extends T> feature) {
        Objects.requireNonNull(feature, "feature");
        T resolved = feature.orElse(null);
        if (resolved == null) {
            return null;
        }
        Unit<?> unit = switch (resolved) {
            case BlockBase block -> this.nexo.stateToUnit(MinecraftFeature.BLOCK.convert(block).defaultBlockState());
            case FluidBase fluid -> {
                Fluid minecraft = MinecraftFluid.entry(fluid) == null
                        ? MinecraftFeature.FLUID.convert(fluid)
                        : MinecraftFluid.craft(this.nexo, fluid);
                yield this.nexo.stateToUnit(minecraft.defaultFluidState());
            }
            case ItemBase item -> this.nexo.stackToUnit(MinecraftFeature.ITEM.convert(item).getDefaultInstance());
            case ScreenBase<?> screen -> this.createScreenUnit(screen);
            case RecipeBase recipe -> new MinecraftRecipeUnit(this.nexo, recipe, recipe.role(), null, null);
            case LootBase loot -> new MinecraftLootUnit(this.nexo, loot, loot.role(), null, null);
            case SoundBase sound -> this.nexo.getAudioHandler().createUnit(sound, 1.0F, 1.0F);
            case ParticleBase particle -> this.nexo.getParticleHandler().createUnit(particle);
            default -> null;
        };
        return unit != null ? Nexo.<U>type(Unit.class).cast(unit) : null;
    }

    @Override
    public <T extends Feature<T, U>, U extends Unit<T>> @Nullable U create(@NotNull Feature.Identity<? extends T> feature, @NotNull VaultProvider vaults) {
        Objects.requireNonNull(feature, "feature");
        Objects.requireNonNull(vaults, "vaults");
        T resolved = feature.orElse(null);
        if (resolved == null) {
            return null;
        }
        Unit<?> unit = switch (resolved) {
            case RecipeBase recipe -> new MinecraftRecipeUnit(this.nexo, recipe, recipe.role(), null, vaults);
            case LootBase loot -> new MinecraftLootUnit(this.nexo, loot, loot.role(), null, vaults);
            default -> null;
        };
        return unit != null ? Nexo.<U>type(Unit.class).cast(unit) : null;
    }

    @Override
    public @Nullable ItemUnit create(@NotNull Feature.Identity<? extends ItemBase> item, int amount) {
        Objects.requireNonNull(item, "item");
        if (amount < 0) {
            throw new IllegalArgumentException("Item amount must not be negative");
        }
        ItemBase resolved = item.orElse(null);
        if (resolved == null) {
            return null;
        }
        ItemStack stack = MinecraftFeature.ITEM.convert(resolved).getDefaultInstance();
        stack.setCount(amount);
        return this.nexo.stackToUnit(stack);
    }

    @Override
    public <D, R extends PacketReceiver> @Nullable PacketUnit<D, R> create(@NotNull Feature.Identity<? extends PacketBase<D, R>> packet, @NotNull D value) {
        Objects.requireNonNull(packet, "packet");
        Objects.requireNonNull(value, "value");
        PacketBase<D, R> resolved = packet.orElse(null);
        return resolved != null ? new MinecraftPacketUnit<>(this.nexo, resolved, resolved.role(), value) : null;
    }

    @Override
    public @Nullable LootUnit create(@NotNull Feature.Identity<? extends LootBase> loot, @NotNull VaultProvider vaults, @Nullable Role role) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(vaults, "vaults");
        LootBase resolved = loot.orElse(null);
        return resolved != null ? new MinecraftLootUnit(this.nexo, resolved, role, null, vaults) : null;
    }

    @Override
    public @Nullable SoundUnit create(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch) {
        Objects.requireNonNull(sound, "sound");
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? this.nexo.getAudioHandler().createUnit(resolved, volume, pitch) : null;
    }

    private <D> @NotNull ScreenUnit<D> createScreenUnit(@NotNull ScreenBase<D> screen) {
        if (screen instanceof MinecraftScreen minecraftScreen) {
            return Utils.<MinecraftScreenUnit<D>>loadPlatformClass(this.nexo, MinecraftScreenUnit.class, this.nexo, screen, screen.role(), minecraftScreen.screen());
        }
        MinecraftScreen.ScreenCrafter<D> crafter = this.nexo.getSide().isClient()
                ? Nexo.<MinecraftScreen.ScreenCrafter<D>>type(MinecraftScreen.ScreenCrafter.class).cast(MinecraftScreen.crafter(screen))
                : null;
        return Utils.<MinecraftScreenUnit<D>>loadPlatformClass(this.nexo, MinecraftScreenUnit.class, this.nexo, screen, screen.role(), crafter);
    }

}
