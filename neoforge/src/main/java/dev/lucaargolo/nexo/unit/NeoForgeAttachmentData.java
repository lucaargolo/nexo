package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NeoForgeMinecraftRegistryHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.util.Location;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.attachment.AttachmentHolder;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;

public final class NeoForgeAttachmentData {

    private NeoForgeAttachmentData() {
    }

    public static @NotNull List<@NotNull DataBase<?>> data(
            @NotNull NexoMinecraft nexo,
            @NotNull IAttachmentHolder target,
            @NotNull List<@NotNull DataBase<?>> additionalData,
            @NotNull CompoundTag tag,
            @NotNull DataBase<?> serializedData
    ) {
        List<@NotNull DataBase<?>> list = ((NeoForgeMinecraftRegistryHandler) nexo.getRegistryHandler()).getAttachedData(target);
        CompoundTag attachmentTag = tag.contains(AttachmentHolder.ATTACHMENTS_NBT_KEY) ? tag.getCompound(AttachmentHolder.ATTACHMENTS_NBT_KEY) : null;
        if (attachmentTag != null) {
            for (DataBase<?> data : list) {
                AttachmentType<?> type = ((NeoForgeMinecraftRegistryHandler) nexo.getRegistryHandler()).getDataAttachment(data);
                ResourceLocation id = NeoForgeRegistries.ATTACHMENT_TYPES.getKey(type);
                if (id != null) {
                    attachmentTag.remove(id.toString());
                }
            }
            attachmentTag.remove(NexoMinecraft.rl(MinecraftDataModifiers.LOCATION).toString());
            if (attachmentTag.isEmpty()) {
                tag.remove(AttachmentHolder.ATTACHMENTS_NBT_KEY);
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
            @NotNull IAttachmentHolder target,
            @NotNull DataBase<D> data
    ) {
        AttachmentType<D> type = ((NeoForgeMinecraftRegistryHandler) nexo.getRegistryHandler()).getDataAttachment(data);
        return initialData.contains(data) ? target.getData(type) : target.getExistingDataOrNull(type);
    }

    public static <D> void setData(
            @NotNull NexoMinecraft nexo,
            @NotNull IAttachmentHolder target,
            @NotNull DataBase<D> data,
            @Nullable D value
    ) {
        AttachmentType<D> type = ((NeoForgeMinecraftRegistryHandler) nexo.getRegistryHandler()).getDataAttachment(data);
        if (value == null) {
            target.removeData(type);
        } else {
            target.setData(type, value);
        }
    }

    public static @Nullable MinecraftDataModifiers.Store getModifierStore(@NotNull NexoMinecraft nexo, @NotNull IAttachmentHolder target) {
        AttachmentType<MinecraftDataModifiers.Store> type = ((NeoForgeMinecraftRegistryHandler) nexo.getRegistryHandler()).getModifierAttachment();
        return target.getExistingDataOrNull(type);
    }

    public static void setModifierStore(
            @NotNull NexoMinecraft nexo,
            @NotNull IAttachmentHolder target,
            @NotNull MinecraftDataModifiers.Store store
    ) {
        AttachmentType<MinecraftDataModifiers.Store> type = ((NeoForgeMinecraftRegistryHandler) nexo.getRegistryHandler()).getModifierAttachment();
        if (store.isEmpty()) {
            target.removeData(type);
        } else {
            target.setData(type, store);
        }
    }

    public static <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(
            @NotNull NexoMinecraft nexo,
            @NotNull IAttachmentHolder target,
            @NotNull DataBase<D> data
    ) {
        return MinecraftDataModifiers.getModifiers(target, getModifierStore(nexo, target), data);
    }

    public static <D> @Nullable D applyModifiers(
            @NotNull NexoMinecraft nexo,
            @NotNull IAttachmentHolder target,
            @NotNull DataBase<D> data,
            @Nullable D base
    ) {
        return MinecraftDataModifiers.apply(target, getModifierStore(nexo, target), data, base);
    }

    public static <D> void addModifier(
            @NotNull NexoMinecraft nexo,
            @NotNull IAttachmentHolder target,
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
            @NotNull IAttachmentHolder target,
            @NotNull DataBase<D> data,
            @NotNull Location id
    ) {
        MinecraftDataModifiers.removeTransient(target, data, id);
        MinecraftDataModifiers.Store store = getModifierStore(nexo, target);
        if (store != null) {
            setModifierStore(nexo, target, store.without(data.location(), id));
        }
    }

    public static <D> void clearModifiers(@NotNull NexoMinecraft nexo, @NotNull IAttachmentHolder target, @NotNull DataBase<D> data) {
        MinecraftDataModifiers.clearTransient(target, data);
        MinecraftDataModifiers.Store store = getModifierStore(nexo, target);
        if (store != null) {
            setModifierStore(nexo, target, store.withoutAll(data.location()));
        }
    }

}
