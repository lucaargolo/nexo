package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.NeoForgeAttachmentData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.neoforged.neoforge.attachment.AttachmentHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;

public class NeoForgeMinecraftWorldUnit extends MinecraftWorldUnit {

    public NeoForgeMinecraftWorldUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull WorldBase feature,
            @Nullable Role role,
            @NotNull Level level,
            @Nullable WorldGenLevel region,
            @Nullable BoundingBox bounds
    ) {
        super(nexo, feature, role, level, region, bounds);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        CompoundTag tag = new CompoundTag();
        CompoundTag attachments = this.level.serializeAttachments(this.level.registryAccess());
        if (attachments != null) {
            tag.put(AttachmentHolder.ATTACHMENTS_NBT_KEY, attachments);
        }
        return NeoForgeAttachmentData.data(this.nexo, this.level, List.of(), tag, MinecraftFeature.DATA.convert(this.nexo, DataComponents.CUSTOM_DATA));
    }

    @Override
    public @Nullable <D> D getBaseData(@NotNull DataBase<D> data) {
        return NeoForgeAttachmentData.getData(this.nexo, this.feature.initialData(), this.level, data);
    }

    @Override
    public @Nullable <D> D getData(@NotNull DataBase<D> data) {
        return NeoForgeAttachmentData.applyModifiers(this.nexo, this.level, data, this.getBaseData(data));
    }

    @Override
    public <D> @NotNull WorldUnit setData(@NotNull DataBase<D> data, @Nullable D d) {
        NeoForgeAttachmentData.setData(this.nexo, writableLevel(), data, d);
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull DataBase<D> data) {
        return NeoForgeAttachmentData.getModifiers(this.nexo, this.level, data);
    }

    @Override
    public <D> @NotNull WorldUnit addModifier(@NotNull DataBase<D> data, @NotNull DataModifier<D> modifier) {
        NeoForgeAttachmentData.addModifier(this.nexo, writableLevel(), data, modifier);
        return this;
    }

    @Override
    public <D> @NotNull WorldUnit removeModifier(@NotNull DataBase<D> data, @NotNull Location id) {
        NeoForgeAttachmentData.removeModifier(this.nexo, writableLevel(), data, id);
        return this;
    }

    @Override
    public <D> @NotNull WorldUnit clearModifiers(@NotNull DataBase<D> data) {
        NeoForgeAttachmentData.clearModifiers(this.nexo, writableLevel(), data);
        return this;
    }

}
