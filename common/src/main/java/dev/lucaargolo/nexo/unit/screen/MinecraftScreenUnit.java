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
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2f;
import org.joml.Vector3i;

public class MinecraftScreenUnit<D> extends ScreenUnit<D> implements MinecraftUnit<MinecraftScreen.ScreenCrafter<D>> {

    private final @NotNull Vector2f mouse = new Vector2f();
    private double previousMouseX = Double.NaN;
    private double previousMouseY = Double.NaN;

    public MinecraftScreenUnit(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<D> feature, @Nullable Role role) {
        super(nexo, feature, role);
    }

    @Override
    public @Nullable MinecraftScreen.ScreenCrafter<D> get() {
        return null;
    }

    @Override
    public @NotNull Vector2f mouse() {
        return mouse;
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
        throw new UnsupportedOperationException("Opening a static Minecraft screen from the server is not supported");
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

    public static void encodeOwner(@NotNull RegistryFriendlyByteBuf buf, @Nullable Unit<?> owner) {
        if(owner instanceof MinecraftBlockUnit block) {
            Vector3i position = block.position();
            if(position != null) {
                buf.writeEnum(OwnerType.BLOCK);
                buf.writeLong(BlockPos.asLong(position.x, position.y, position.z));
                return;
            }
        }else if(owner instanceof MinecraftEntityUnit<?> entity) {
            buf.writeEnum(OwnerType.ENTITY);
            buf.writeVarInt(entity.get().getId());
            return;
        }
        buf.writeEnum(OwnerType.NULL);
    }

    public static @Nullable Unit<?> decodeOwner(@NotNull NexoMinecraft nexo, @NotNull RegistryFriendlyByteBuf buf, @NotNull Level level) {
        OwnerType type = buf.readEnum(OwnerType.class);
        return switch (type) {
            case BLOCK -> nexo.blockToUnit(level, buf.readBlockPos());
            case ENTITY -> {
                Entity entity = level.getEntity(buf.readVarInt());
                yield entity != null ? nexo.entityToUnit(entity) : null;
            }
            default -> null;
        };
    }

    private enum OwnerType {
        NULL,
        BLOCK,
        ENTITY
    }

}
