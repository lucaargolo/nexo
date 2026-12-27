package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.FabricMinecraftRegistryHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.util.Location;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.impl.attachment.AttachmentTargetImpl;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@SuppressWarnings("UnstableApiUsage")
public final class FabricAttachmentData {

    public static final @NotNull AttachmentType<MinecraftDataModifiers.Store> MODIFIER_ATTACHMENT = AttachmentRegistry.create(
            NexoMinecraft.rl(MinecraftDataModifiers.LOCATION),
            builder -> {
                builder.initializer(() -> MinecraftDataModifiers.Store.EMPTY);
                builder.persistent(MinecraftDataModifiers.CODEC);
                builder.copyOnDeath();
                builder.syncWith(MinecraftDataModifiers.STREAM_CODEC, AttachmentSyncPredicate.all());
            }
    );

    private FabricAttachmentData() {
    }

    public static @NotNull List<@NotNull DataBase<?>> data(
            @NotNull NexoMinecraft nexo,
            @NotNull AttachmentTarget target,
            @NotNull List<@NotNull DataBase<?>> additionalData,
            @NotNull CompoundTag tag,
            @NotNull DataBase<?> serializedData
    ) {
        List<@NotNull DataBase<?>> list = new ArrayList<>();
        CompoundTag attachmentTag = tag.contains(AttachmentTarget.NBT_ATTACHMENT_KEY) ? tag.getCompound(AttachmentTarget.NBT_ATTACHMENT_KEY) : null;
        Map<AttachmentType<?>, ?> attachments = ((AttachmentTargetImpl) target).fabric_getAttachments();
        if (attachments != null) {
            for (AttachmentType<?> type : attachments.keySet()) {
                DataBase<?> data = ((FabricMinecraftRegistryHandler) nexo.getRegistryHandler()).getAttachmentData(type);
                if (data != null) {
                    list.add(data);
                    if (attachmentTag != null) {
                        attachmentTag.remove(type.identifier().toString());
                    }
                }
            }
        }
        if (attachmentTag != null) {
            attachmentTag.remove(NexoMinecraft.rl(MinecraftDataModifiers.LOCATION).toString());
            if (attachmentTag.isEmpty()) {
                tag.remove(AttachmentTarget.NBT_ATTACHMENT_KEY);
            }
        }
        list.addAll(additionalData);
        if (!tag.isEmpty()) {
            list.add(serializedData);
        }
        return list;
    }

    public static @Nullable <D> D getData(
            @NotNull NexoMinecraft nexo,
            @NotNull List<@NotNull DataBase<?>> initialData,
            @NotNull AttachmentTarget target,
            @NotNull DataBase<D> data
    ) {
        AttachmentType<D> type = ((FabricMinecraftRegistryHandler) nexo.getRegistryHandler()).getDataAttachment(data);
        return initialData.contains(data) ? target.getAttachedOrCreate(type) : target.getAttached(type);
    }

    public static <D> void setData(
            @NotNull NexoMinecraft nexo,
            @NotNull AttachmentTarget target,
            @NotNull DataBase<D> data,
            @Nullable D value
    ) {
        AttachmentType<D> type = ((FabricMinecraftRegistryHandler) nexo.getRegistryHandler()).getDataAttachment(data);
        target.setAttached(type, value);
    }

    public static @Nullable MinecraftDataModifiers.Store getModifierStore(@NotNull NexoMinecraft nexo, @NotNull AttachmentTarget target) {
        return target.getAttached(MODIFIER_ATTACHMENT);
    }

    public static void setModifierStore(
            @NotNull NexoMinecraft nexo,
            @NotNull AttachmentTarget target,
            @NotNull MinecraftDataModifiers.Store store
    ) {
        target.setAttached(MODIFIER_ATTACHMENT, store.isEmpty() ? null : store);
    }

    public static <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(
            @NotNull NexoMinecraft nexo,
            @NotNull AttachmentTarget target,
            @NotNull DataBase<D> data
    ) {
        return MinecraftDataModifiers.getModifiers(target, getModifierStore(nexo, target), data);
    }

    public static <D> @Nullable D applyModifiers(
            @NotNull NexoMinecraft nexo,
            @NotNull AttachmentTarget target,
            @NotNull DataBase<D> data,
            @Nullable D base
    ) {
        return MinecraftDataModifiers.apply(target, getModifierStore(nexo, target), data, base);
    }

    public static <D> void addModifier(
            @NotNull NexoMinecraft nexo,
            @NotNull AttachmentTarget target,
            @NotNull DataBase<D> data,
            @NotNull DataModifier<D> modifier
    ) {
        MinecraftDataModifiers.Store store = getModifierStore(nexo, target);
        if (modifier.persistent()) {
            MinecraftDataModifiers.removeTransient(target, data, modifier.id());
            MinecraftDataModifiers.Store next = (store != null ? store : MinecraftDataModifiers.Store.EMPTY).with(data.location(), modifier);
            setModifierStore(nexo, target, next);
        } else {
            if (store != null) {
                setModifierStore(nexo, target, store.without(data.location(), modifier.id()));
            }
            MinecraftDataModifiers.addTransient(target, data, modifier);
        }
    }

    public static <D> void removeModifier(
            @NotNull NexoMinecraft nexo,
            @NotNull AttachmentTarget target,
            @NotNull DataBase<D> data,
            @NotNull Location id
    ) {
        MinecraftDataModifiers.removeTransient(target, data, id);
        MinecraftDataModifiers.Store store = getModifierStore(nexo, target);
        if (store != null) {
            setModifierStore(nexo, target, store.without(data.location(), id));
        }
    }

    public static <D> void clearModifiers(@NotNull NexoMinecraft nexo, @NotNull AttachmentTarget target, @NotNull DataBase<D> data) {
        MinecraftDataModifiers.clearTransient(target, data);
        MinecraftDataModifiers.Store store = getModifierStore(nexo, target);
        if (store != null) {
            setModifierStore(nexo, target, store.withoutAll(data.location()));
        }
    }

}
