package dev.lucaargolo.nexo.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.role.MinecraftRoleType;
import io.netty.buffer.Unpooled;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;


import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

public class MinecraftData<D> extends DataBase<D> {

    private final @NotNull NexoMinecraft nexo;

    private MinecraftData(@NotNull NexoMinecraft nexo, @NotNull Holder<?> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.DATA, holder));
        Class<Holder<DataComponentType<?>>> holderType = Nexo.type(Holder.class);
        this.identify(nexo, new Identity(nexo.getRegistryHandler(), holderType.cast(holder)));
        this.nexo = nexo;
    }

    @Override
    public @NotNull D initial() {
        throw new UnsupportedOperationException("Cannot get initial value from MinecraftData");
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull D value) {
        RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.buffer(), nexo.getRegistryHandler().access());
        componentType().streamCodec().encode(buf, value);
        return buf.nioBuffer();
    }

    @Override
    public @NotNull D read(@NotNull ByteBuffer buffer) {
        RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.wrappedBuffer(buffer), nexo.getRegistryHandler().access());
        return componentType().streamCodec().decode(buf);
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull D value) {
        Codec<D> codec = componentType().codec();
        if (codec != null) {
            return codec.encodeStart(nexo.getRegistryHandler().access().createSerializationContext(JsonOps.INSTANCE), value).getOrThrow();
        }
        JsonObject json = new JsonObject();
        ByteBuffer encoded = Base64.getEncoder().encode(this.write(value));
        json.addProperty("data", StandardCharsets.UTF_8.decode(encoded).toString());
        return json;
    }

    @Override
    public @NotNull D deserialize(@NotNull JsonElement element) {
        Codec<D> codec = componentType().codec();
        if (codec != null) {
            return codec.parse(nexo.getRegistryHandler().access().createSerializationContext(JsonOps.INSTANCE), element).getOrThrow();
        }
        JsonObject json = element.getAsJsonObject();
        String encoded = json.getAsJsonPrimitive("data").getAsString();
        byte[] decoded = Base64.getDecoder().decode(encoded);
        return this.read(ByteBuffer.wrap(decoded));
    }

    @Override
    public @NotNull List<@NotNull Tag> tags() {
        return identity(this).holder().tags().map(key -> new Tag(NexoMinecraft.id(key.location()))).toList();
    }

    private @NotNull DataComponentType<D> componentType() {
        Class<DataComponentType<D>> clazz = Nexo.type(DataComponentType.class);
        return clazz.cast(identity(this).value());
    }

    public @NotNull DataComponentType<D> component() {
        return this.componentType();
    }

    public static final class Initial<D> extends MinecraftData<D> {

        private final @NotNull D initial;

        public Initial(@NotNull NexoMinecraft nexo, @NotNull Holder<?> holder, @NotNull D initial) {
            super(nexo, holder);
            this.initial = initial;
        }

        @Override
        public @NotNull D initial() {
            return this.initial;
        }

    }

    public static DataBase<?> register(NexoMinecraft nexo, DataBase<?> data) {
        ResourceLocation id = NexoMinecraft.rl(data.location());
        Holder<DataComponentType<?>> holder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.DATA_COMPONENT_TYPE, id, MinecraftFeature.DATA.craft(nexo, data));
        identity(data).bind(holder);
        nexo.getRegistryHandler().registerDataAttachment(data);
        return data;
    }

    public static DataBase<?> index(NexoMinecraft nexo, Holder<DataComponentType<?>> holder) {
        return new MinecraftData<>(nexo, holder);
    }

    public static <T> DataComponentType<T> craft(NexoMinecraft nexo, DataBase<T> data) {
        DataComponentType.Builder<T> builder = DataComponentType.builder();
        if (data.persistent()) {
            Codec<T> codec = NexoMinecraft.codec(data);
            builder.persistent(codec);
        }
        if (data.synced()) {
            StreamCodec<RegistryFriendlyByteBuf, T> codec = NexoMinecraft.packetCodec(data);
            builder.networkSynchronized(codec);
        }
        return builder.build();
    }

    private static @NotNull Identity identity(@NotNull DataBase<?> data) {
        if (!(data.identity() instanceof Identity identity)) {
            throw new IllegalStateException("Data " + data.location() + " does not have a Minecraft data identity");
        }
        return identity;
    }

    public static final class Identity extends MinecraftFeature.Identity<DataComponentType<?>> {

        public Identity(@NotNull MinecraftRegistryHandler authority, @NotNull Location location) {
            super(authority, location);
        }

        private Identity(@NotNull MinecraftRegistryHandler authority, @NotNull Holder<DataComponentType<?>> holder) {
            super(authority, holder);
        }

    }

}
