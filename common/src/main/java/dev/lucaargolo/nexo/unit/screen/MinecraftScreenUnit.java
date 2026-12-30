package dev.lucaargolo.nexo.unit.screen;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.input.Input;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2f;
import org.joml.Vector3i;

public class MinecraftScreenUnit<D> extends ScreenUnit<D> implements MinecraftUnit<MinecraftScreen.ScreenCrafter<D>> {

    private final @NotNull Vector2f mouse = new Vector2f();
    private @NotNull D data;
    private @Nullable Unit<?> owner;
    private double previousMouseX = Double.NaN;
    private double previousMouseY = Double.NaN;

    public MinecraftScreenUnit(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<D> feature, @Nullable Role role) {
        super(nexo.minecraft(), feature, role);
        this.data = feature.data().initial();
    }

    @Override
    public @NotNull Vector2f mouse() {
        return mouse;
    }

    @Override
    public @NotNull D data() {
        return this.data;
    }

    @Override
    public @Nullable Unit<?> owner() {
        return this.owner;
    }

    @Override
    public @Nullable MinecraftScreen.ScreenCrafter<D> get() {
        return null;
    }

    @Override
    public int width() {
        return 0;
    }

    @Override
    public int height() {
        return 0;
    }

    @Override
    public boolean open(@NotNull EntityUnit entity, @NotNull D data, @Nullable Unit<?> owner) {
        return false;
    }

    @Override
    public void build() {
        previousMouseX = Double.NaN;
        previousMouseY = Double.NaN;
        super.build();
    }

    public void handleMouseMoved(double mouseX, double mouseY) {
        double deltaX = Double.isNaN(previousMouseX) ? 0.0 : mouseX - previousMouseX;
        double deltaY = Double.isNaN(previousMouseY) ? 0.0 : mouseY - previousMouseY;
        this.handleMouseDragged(mouseX, mouseY, deltaX, deltaY);
    }

    public boolean handleMouseDragged(double mouseX, double mouseY, double deltaX, double deltaY) {
        this.previousMouseX = mouseX;
        this.previousMouseY = mouseY;
        this.mouse.set((float) mouseX, (float) mouseY);
        boolean handledX = deltaX != 0.0 && this.inputMove(Input.Axis.MOUSE_X, (float) deltaX);
        boolean handledY = deltaY != 0.0 && this.inputMove(Input.Axis.MOUSE_Y, (float) deltaY);
        return handledX || handledY;
    }

    protected void setContext(@NotNull D data, @Nullable Unit<?> owner) {
        this.data = data;
        this.owner = owner;
    }

    public static void encodeOwner(@NotNull RegistryFriendlyByteBuf buf, @NotNull Player player, @Nullable Unit<?> owner) {
        if (owner instanceof MinecraftBlockUnit block) {
            Vector3i position = block.position();
            if (position != null) {
                buf.writeEnum(OwnerType.BLOCK);
                buf.writeLong(BlockPos.asLong(position.x, position.y, position.z));
                return;
            }
        } else if (owner instanceof MinecraftEntityUnit<?> entity) {
            buf.writeEnum(OwnerType.ENTITY);
            buf.writeVarInt(entity.get().getId());
            return;
        } else if (owner instanceof MinecraftItemUnit item) {
            ItemStack stack = item.get();
            Inventory inventory = player.getInventory();
            int slot = -1;
            for (int i = 0; i < inventory.getContainerSize(); i++) {
                if (inventory.getItem(i) == stack) {
                    slot = i;
                    break;
                }
            }
            buf.writeEnum(OwnerType.ITEM);
            if (slot >= 0) {
                buf.writeBoolean(true);
                buf.writeVarInt(slot);
            } else {
                buf.writeBoolean(false);
                ItemStack.OPTIONAL_STREAM_CODEC.encode(buf, stack);
            }
            return;
        }
        buf.writeEnum(OwnerType.NULL);
    }

    public static @Nullable Unit<?> decodeOwner(@NotNull NexoMinecraft nexo, @NotNull RegistryFriendlyByteBuf buf, @NotNull Player player) {
        Level level = player.level();
        OwnerType type = buf.readEnum(OwnerType.class);
        return switch (type) {
            case BLOCK -> nexo.blockToUnit(level, buf.readBlockPos());
            case ENTITY -> {
                Entity entity = level.getEntity(buf.readVarInt());
                yield entity != null ? nexo.entityToUnit(entity) : null;
            }
            case ITEM -> {
                ItemStack stack;
                if (buf.readBoolean()) {
                    int slot = buf.readVarInt();
                    Inventory inventory = player.getInventory();
                    stack = slot >= 0 && slot < inventory.getContainerSize() ? inventory.getItem(slot) : ItemStack.EMPTY;
                } else {
                    stack = ItemStack.OPTIONAL_STREAM_CODEC.decode(buf);
                }
                yield nexo.stackToUnit(stack);
            }
            default -> null;
        };
    }

    private enum OwnerType {
        NULL,
        BLOCK,
        ENTITY,
        ITEM
    }

}
