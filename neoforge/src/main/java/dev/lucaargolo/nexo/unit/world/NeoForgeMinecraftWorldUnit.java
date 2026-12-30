package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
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
    public @Nullable <D> D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? NeoForgeAttachmentData.getData(this.nexo, this.feature.initialData(), this.level, resolved) : null;
    }

    @Override
    public @Nullable <D> D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? NeoForgeAttachmentData.applyModifiers(this.nexo, this.level, resolved, this.getBaseData(data)) : null;
    }

    @Override
    public <D> @NotNull WorldUnit setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D d) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            NeoForgeAttachmentData.setData(this.nexo, writableLevel(), resolved, d);
        }
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? NeoForgeAttachmentData.getModifiers(this.nexo, this.level, resolved) : List.of();
    }

    @Override
    public <D> @NotNull WorldUnit addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            NeoForgeAttachmentData.addModifier(this.nexo, writableLevel(), resolved, modifier);
        }
        return this;
    }

    @Override
    public <D> @NotNull WorldUnit removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            NeoForgeAttachmentData.removeModifier(this.nexo, writableLevel(), resolved, id);
        }
        return this;
    }

    @Override
    public <D> @NotNull WorldUnit clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            NeoForgeAttachmentData.clearModifiers(this.nexo, writableLevel(), resolved);
        }
        return this;
    }

}
