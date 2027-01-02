package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix2d;
import org.joml.Matrix2f;
import org.joml.Matrix3d;
import org.joml.Matrix3f;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.joml.Quaterniond;
import org.joml.Quaternionf;
import org.joml.Vector2d;
import org.joml.Vector2f;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4d;
import org.joml.Vector4f;
import org.joml.Vector4i;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class SimpleData<T> extends DataBase<T> {

    public static final @NotNull Location UUID_LOCATION = Location.of(Nexo.MOD_ID, "uuid");
    public static final @NotNull Location LOCATION_LOCATION = Location.of(Nexo.MOD_ID, "location");
    public static final @NotNull Location VECTOR2I_LOCATION = Location.of(Nexo.MOD_ID, "vector2i");
    public static final @NotNull Location VECTOR3I_LOCATION = Location.of(Nexo.MOD_ID, "vector3i");
    public static final @NotNull Location VECTOR4I_LOCATION = Location.of(Nexo.MOD_ID, "vector4i");
    public static final @NotNull Location VECTOR2F_LOCATION = Location.of(Nexo.MOD_ID, "vector2f");
    public static final @NotNull Location VECTOR3F_LOCATION = Location.of(Nexo.MOD_ID, "vector3f");
    public static final @NotNull Location VECTOR4F_LOCATION = Location.of(Nexo.MOD_ID, "vector4f");
    public static final @NotNull Location VECTOR2D_LOCATION = Location.of(Nexo.MOD_ID, "vector2d");
    public static final @NotNull Location VECTOR3D_LOCATION = Location.of(Nexo.MOD_ID, "vector3d");
    public static final @NotNull Location VECTOR4D_LOCATION = Location.of(Nexo.MOD_ID, "vector4d");
    public static final @NotNull Location QUATERNIONF_LOCATION = Location.of(Nexo.MOD_ID, "quaternionf");
    public static final @NotNull Location QUATERNIOND_LOCATION = Location.of(Nexo.MOD_ID, "quaterniond");
    public static final @NotNull Location MATRIX2F_LOCATION = Location.of(Nexo.MOD_ID, "matrix2f");
    public static final @NotNull Location MATRIX3F_LOCATION = Location.of(Nexo.MOD_ID, "matrix3f");
    public static final @NotNull Location MATRIX4F_LOCATION = Location.of(Nexo.MOD_ID, "matrix4f");
    public static final @NotNull Location MATRIX2D_LOCATION = Location.of(Nexo.MOD_ID, "matrix2d");
    public static final @NotNull Location MATRIX3D_LOCATION = Location.of(Nexo.MOD_ID, "matrix3d");
    public static final @NotNull Location MATRIX4D_LOCATION = Location.of(Nexo.MOD_ID, "matrix4d");

    private final @NotNull T initial;
    private final @NotNull List<@NotNull Entry<T, ?>> entries;
    private final @NotNull Function<@NotNull ByteBuffer, @NotNull T> reader;
    private final @NotNull Function<@NotNull JsonObject, @NotNull T> deserializer;
    private final boolean persistent;
    private final boolean synced;
    private final @NotNull List<@NotNull Tag> tags;

    protected SimpleData(
            @NotNull Identity<?> identity,
            @NotNull Supplier<Role> role,
            @NotNull T initial,
            @NotNull List<@NotNull Entry<T, ?>> entries,
            @NotNull Function<@NotNull ByteBuffer, @NotNull T> reader,
            @NotNull Function<@NotNull JsonObject, @NotNull T> deserializer,
            boolean persistent,
            boolean synced,
            @NotNull List<@NotNull Tag> tags
    ) {
        super(identity, role);
        this.initial = Objects.requireNonNull(initial, "initial");
        this.entries = List.copyOf(Objects.requireNonNull(entries, "entries"));
        this.reader = Objects.requireNonNull(reader, "reader");
        this.deserializer = Objects.requireNonNull(deserializer, "deserializer");
        this.persistent = persistent;
        this.synced = synced;
        this.tags = List.copyOf(Objects.requireNonNull(tags, "tags"));
    }

    @Override
    public @NotNull T initial() {
        return this.initial;
    }

    @Override
    public boolean persistent() {
        return this.persistent;
    }

    @Override
    public boolean synced() {
        return this.synced;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull T value) {
        ByteBuffer[] buffers = new ByteBuffer[this.entries.size()];
        int bytes = 0;
        for (int i = 0; i < this.entries.size(); i++) {
            ByteBuffer buffer = this.entries.get(i).write(value);
            buffers[i] = buffer;
            bytes += buffer.remaining();
        }
        ByteBuffer result = ByteBuffer.allocate(bytes);
        for (ByteBuffer buffer : buffers) {
            result.put(buffer);
        }
        result.flip();
        return result;
    }

    @Override
    public @NotNull T read(@NotNull ByteBuffer buffer) {
        return this.reader.apply(buffer);
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull T value) {
        JsonObject obj = new JsonObject();
        for (Entry<T, ?> entry : this.entries) {
            obj.add(entry.name(), entry.serialize(value));
        }
        return obj;
    }

    @Override
    public @NotNull T deserialize(@NotNull JsonElement element) {
        return this.deserializer.apply(element.getAsJsonObject());
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        return this.tags;
    }

    public static <T> @NotNull Builder<T> builder(@NotNull T initial) {
        return new Builder<>(initial);
    }

    public static @NotNull Identity<DataBase<UUID>> uuid(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<UUID>>>type(Identity.class).cast(nexo.features().get(Type.data(), UUID_LOCATION));
    }

    public static @NotNull Identity<DataBase<Location>> location(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Location>>>type(Identity.class).cast(nexo.features().get(Type.data(), LOCATION_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector2i>> vector2i(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector2i>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR2I_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector3i>> vector3i(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector3i>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR3I_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector4i>> vector4i(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector4i>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR4I_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector2f>> vector2f(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector2f>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR2F_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector3f>> vector3f(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector3f>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR3F_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector4f>> vector4f(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector4f>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR4F_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector2d>> vector2d(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector2d>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR2D_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector3d>> vector3d(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector3d>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR3D_LOCATION));
    }

    public static @NotNull Identity<DataBase<Vector4d>> vector4d(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Vector4d>>>type(Identity.class).cast(nexo.features().get(Type.data(), VECTOR4D_LOCATION));
    }

    public static @NotNull Identity<DataBase<Quaternionf>> quaternionf(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Quaternionf>>>type(Identity.class).cast(nexo.features().get(Type.data(), QUATERNIONF_LOCATION));
    }

    public static @NotNull Identity<DataBase<Quaterniond>> quaterniond(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Quaterniond>>>type(Identity.class).cast(nexo.features().get(Type.data(), QUATERNIOND_LOCATION));
    }

    public static @NotNull Identity<DataBase<Matrix2f>> matrix2f(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Matrix2f>>>type(Identity.class).cast(nexo.features().get(Type.data(), MATRIX2F_LOCATION));
    }

    public static @NotNull Identity<DataBase<Matrix3f>> matrix3f(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Matrix3f>>>type(Identity.class).cast(nexo.features().get(Type.data(), MATRIX3F_LOCATION));
    }

    public static @NotNull Identity<DataBase<Matrix4f>> matrix4f(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Matrix4f>>>type(Identity.class).cast(nexo.features().get(Type.data(), MATRIX4F_LOCATION));
    }

    public static @NotNull Identity<DataBase<Matrix2d>> matrix2d(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Matrix2d>>>type(Identity.class).cast(nexo.features().get(Type.data(), MATRIX2D_LOCATION));
    }

    public static @NotNull Identity<DataBase<Matrix3d>> matrix3d(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Matrix3d>>>type(Identity.class).cast(nexo.features().get(Type.data(), MATRIX3D_LOCATION));
    }

    public static @NotNull Identity<DataBase<Matrix4d>> matrix4d(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<Matrix4d>>>type(Identity.class).cast(nexo.features().get(Type.data(), MATRIX4D_LOCATION));
    }

    @FunctionalInterface
    public interface Factory3<A, B, C, R> {

        @NotNull R apply(@Nullable A a, @Nullable B b, @Nullable C c);

    }

    @FunctionalInterface
    public interface Factory4<A, B, C, D, R> {

        @NotNull R apply(@Nullable A a, @Nullable B b, @Nullable C c, @Nullable D d);

    }

    @FunctionalInterface
    public interface Factory5<A, B, C, D, E, R> {

        @NotNull R apply(@Nullable A a, @Nullable B b, @Nullable C c, @Nullable D d, @Nullable E e);

    }

    @FunctionalInterface
    public interface Factory6<A, B, C, D, E, F, R> {

        @NotNull R apply(@Nullable A a, @Nullable B b, @Nullable C c, @Nullable D d, @Nullable E e, @Nullable F f);

    }

    @FunctionalInterface
    public interface Factory7<A, B, C, D, E, F, G, R> {

        @NotNull R apply(@Nullable A a, @Nullable B b, @Nullable C c, @Nullable D d, @Nullable E e, @Nullable F f, @Nullable G g);

    }

    @FunctionalInterface
    public interface Factory8<A, B, C, D, E, F, G, H, R> {

        @NotNull R apply(@Nullable A a, @Nullable B b, @Nullable C c, @Nullable D d, @Nullable E e, @Nullable F f, @Nullable G g, @Nullable H h);

    }

    @FunctionalInterface
    public interface Factory9<A, B, C, D, E, F, G, H, I, R> {

        @NotNull R apply(@Nullable A a, @Nullable B b, @Nullable C c, @Nullable D d, @Nullable E e, @Nullable F f, @Nullable G g, @Nullable H h, @Nullable I i);

    }

    @FunctionalInterface
    public interface Factory10<A, B, C, D, E, F, G, H, I, J, R> {

        @NotNull R apply(
                @Nullable A a,
                @Nullable B b,
                @Nullable C c,
                @Nullable D d,
                @Nullable E e,
                @Nullable F f,
                @Nullable G g,
                @Nullable H h,
                @Nullable I i,
                @Nullable J j
        );

    }

    @FunctionalInterface
    public interface Factory11<A, B, C, D, E, F, G, H, I, J, K, R> {

        @NotNull R apply(
                @Nullable A a,
                @Nullable B b,
                @Nullable C c,
                @Nullable D d,
                @Nullable E e,
                @Nullable F f,
                @Nullable G g,
                @Nullable H h,
                @Nullable I i,
                @Nullable J j,
                @Nullable K k
        );

    }

    @FunctionalInterface
    public interface Factory12<A, B, C, D, E, F, G, H, I, J, K, L, R> {

        @NotNull R apply(
                @Nullable A a,
                @Nullable B b,
                @Nullable C c,
                @Nullable D d,
                @Nullable E e,
                @Nullable F f,
                @Nullable G g,
                @Nullable H h,
                @Nullable I i,
                @Nullable J j,
                @Nullable K k,
                @Nullable L l
        );

    }

    public static final class Builder<T> {

        private final @NotNull T initial;
        private final @NotNull List<@NotNull Entry<T, ?>> entries = new ArrayList<>();
        private final @NotNull Set<@NotNull String> names = new HashSet<>();
        private @Nullable Function<@NotNull ByteBuffer, @NotNull T> reader;
        private @Nullable Function<@NotNull JsonObject, @NotNull T> deserializer;
        private @NotNull Supplier<Role> role = () -> null;
        private boolean persistent = true;
        private boolean synced = true;
        private final @NotNull List<@NotNull Tag> tags = new ArrayList<>();

        private Builder(@NotNull T initial) {
            this.initial = Objects.requireNonNull(initial, "initial");
        }

        public @NotNull Builder<T> role(@NotNull Supplier<Role> role) {
            this.role = Objects.requireNonNull(role, "role");
            return this;
        }

        public @NotNull Builder<T> role(@NotNull Role role) {
            Objects.requireNonNull(role, "role");
            this.role = () -> role;
            return this;
        }

        public @NotNull Builder<T> persistent(boolean persistent) {
            this.persistent = persistent;
            return this;
        }

        public @NotNull Builder<T> synced(boolean synced) {
            this.synced = synced;
            return this;
        }

        public <A> @NotNull Step1<T, A> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<A>> data,
                @NotNull Function<@NotNull T, @NotNull A> getter
        ) {
            return new Step1<>(this, this.add(name, data, getter, false));
        }

        public <A> @NotNull Step1<T, @Nullable A> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<A>> data,
                @NotNull Function<@NotNull T, @Nullable A> getter
        ) {
            return new Step1<>(this, this.add(name, data, getter, true));
        }

        public @NotNull Builder<T> tag(@NotNull Tag tag) {
            this.tags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull SimpleData<T> build(@NotNull Identity<?> identity) {
            if (this.reader == null || this.deserializer == null) {
                throw new IllegalStateException("Data factory must be configured via apply(...)");
            }
            return new SimpleData<>(identity, this.role, this.initial, this.entries, this.reader, this.deserializer, this.persistent, this.synced, this.tags);
        }

        private <F> @NotNull Entry<T, F> add(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<F>> data,
                @NotNull Function<@NotNull T, @Nullable F> getter,
                boolean nullable
        ) {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(data, "data");
            Objects.requireNonNull(getter, "getter");
            if (!this.names.add(name)) {
                throw new IllegalArgumentException("Duplicate data field: " + name);
            }
            Entry<T, F> entry = new Entry<>(name, data, getter, nullable);
            this.entries.add(entry);
            return entry;
        }

        private @NotNull Builder<T> withCodecs(
                @NotNull Function<@NotNull ByteBuffer, @NotNull T> reader,
                @NotNull Function<@NotNull JsonObject, @NotNull T> deserializer
        ) {
            this.reader = Objects.requireNonNull(reader, "reader");
            this.deserializer = Objects.requireNonNull(deserializer, "deserializer");
            return this;
        }

    }

    public static final class Step1<T, A> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;

        private Step1(@NotNull Builder<T> builder, @NotNull Entry<T, A> a) {
            this.builder = builder;
            this.a = a;
        }

        public <B> @NotNull Step2<T, A, B> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<B>> data,
                @NotNull Function<@NotNull T, @NotNull B> getter
        ) {
            return new Step2<>(this.builder, this.a, this.builder.add(name, data, getter, false));
        }

        public <B> @NotNull Step2<T, A, @Nullable B> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<B>> data,
                @NotNull Function<@NotNull T, @Nullable B> getter
        ) {
            return new Step2<>(this.builder, this.a, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Function<A, @NotNull T> factory) {
            return this.builder.withCodecs(buf -> factory.apply(this.a.read(buf)), obj -> factory.apply(this.a.deserialize(obj)));
        }

    }

    public static final class Step2<T, A, B> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;

        private Step2(@NotNull Builder<T> builder, @NotNull Entry<T, A> a, @NotNull Entry<T, B> b) {
            this.builder = builder;
            this.a = a;
            this.b = b;
        }

        public <C> @NotNull Step3<T, A, B, C> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<C>> data,
                @NotNull Function<@NotNull T, @NotNull C> getter
        ) {
            return new Step3<>(this.builder, this.a, this.b, this.builder.add(name, data, getter, false));
        }

        public <C> @NotNull Step3<T, A, B, @Nullable C> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<C>> data,
                @NotNull Function<@NotNull T, @Nullable C> getter
        ) {
            return new Step3<>(this.builder, this.a, this.b, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull BiFunction<A, B, @NotNull T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(this.a.read(buf), this.b.read(buf)),
                    obj -> factory.apply(this.a.deserialize(obj), this.b.deserialize(obj))
            );
        }

    }

    public static final class Step3<T, A, B, C> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;

        private Step3(@NotNull Builder<T> builder, @NotNull Entry<T, A> a, @NotNull Entry<T, B> b, @NotNull Entry<T, C> c) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
        }

        public <D> @NotNull Step4<T, A, B, C, D> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<D>> data,
                @NotNull Function<@NotNull T, @NotNull D> getter
        ) {
            return new Step4<>(this.builder, this.a, this.b, this.c, this.builder.add(name, data, getter, false));
        }

        public <D> @NotNull Step4<T, A, B, C, @Nullable D> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<D>> data,
                @NotNull Function<@NotNull T, @Nullable D> getter
        ) {
            return new Step4<>(this.builder, this.a, this.b, this.c, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Factory3<A, B, C, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(this.a.read(buf), this.b.read(buf), this.c.read(buf)),
                    obj -> factory.apply(this.a.deserialize(obj), this.b.deserialize(obj), this.c.deserialize(obj))
            );
        }

    }

    public static final class Step4<T, A, B, C, D> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;

        private Step4(@NotNull Builder<T> builder, @NotNull Entry<T, A> a, @NotNull Entry<T, B> b, @NotNull Entry<T, C> c, @NotNull Entry<T, D> d) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
        }

        public <E> @NotNull Step5<T, A, B, C, D, E> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<E>> data,
                @NotNull Function<@NotNull T, @NotNull E> getter
        ) {
            return new Step5<>(this.builder, this.a, this.b, this.c, this.d, this.builder.add(name, data, getter, false));
        }

        public <E> @NotNull Step5<T, A, B, C, D, @Nullable E> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<E>> data,
                @NotNull Function<@NotNull T, @Nullable E> getter
        ) {
            return new Step5<>(this.builder, this.a, this.b, this.c, this.d, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Factory4<A, B, C, D, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(this.a.read(buf), this.b.read(buf), this.c.read(buf), this.d.read(buf)),
                    obj -> factory.apply(this.a.deserialize(obj), this.b.deserialize(obj), this.c.deserialize(obj), this.d.deserialize(obj))
            );
        }

    }

    public static final class Step5<T, A, B, C, D, E> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;

        private Step5(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
        }

        public <F> @NotNull Step6<T, A, B, C, D, E, F> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<F>> data,
                @NotNull Function<@NotNull T, @NotNull F> getter
        ) {
            return new Step6<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.builder.add(name, data, getter, false));
        }

        public <F> @NotNull Step6<T, A, B, C, D, E, @Nullable F> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<F>> data,
                @NotNull Function<@NotNull T, @Nullable F> getter
        ) {
            return new Step6<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Factory5<A, B, C, D, E, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(this.a.read(buf), this.b.read(buf), this.c.read(buf), this.d.read(buf), this.e.read(buf)),
                    obj -> factory.apply(this.a.deserialize(obj), this.b.deserialize(obj), this.c.deserialize(obj), this.d.deserialize(obj), this.e.deserialize(obj))
            );
        }

    }

    public static final class Step6<T, A, B, C, D, E, F> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;
        private final @NotNull Entry<T, F> f;

        private Step6(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e,
                @NotNull Entry<T, F> f
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
            this.f = f;
        }

        public <G> @NotNull Step7<T, A, B, C, D, E, F, G> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<G>> data,
                @NotNull Function<@NotNull T, @NotNull G> getter
        ) {
            return new Step7<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.builder.add(name, data, getter, false));
        }

        public <G> @NotNull Step7<T, A, B, C, D, E, F, @Nullable G> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<G>> data,
                @NotNull Function<@NotNull T, @Nullable G> getter
        ) {
            return new Step7<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Factory6<A, B, C, D, E, F, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(this.a.read(buf), this.b.read(buf), this.c.read(buf), this.d.read(buf), this.e.read(buf), this.f.read(buf)),
                    obj -> factory.apply(this.a.deserialize(obj), this.b.deserialize(obj), this.c.deserialize(obj), this.d.deserialize(obj), this.e.deserialize(obj), this.f.deserialize(obj))
            );
        }

    }

    public static final class Step7<T, A, B, C, D, E, F, G> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;
        private final @NotNull Entry<T, F> f;
        private final @NotNull Entry<T, G> g;

        private Step7(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e,
                @NotNull Entry<T, F> f,
                @NotNull Entry<T, G> g
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
            this.f = f;
            this.g = g;
        }

        public <H> @NotNull Step8<T, A, B, C, D, E, F, G, H> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<H>> data,
                @NotNull Function<@NotNull T, @NotNull H> getter
        ) {
            return new Step8<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.builder.add(name, data, getter, false));
        }

        public <H> @NotNull Step8<T, A, B, C, D, E, F, G, @Nullable H> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<H>> data,
                @NotNull Function<@NotNull T, @Nullable H> getter
        ) {
            return new Step8<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Factory7<A, B, C, D, E, F, G, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(this.a.read(buf), this.b.read(buf), this.c.read(buf), this.d.read(buf), this.e.read(buf), this.f.read(buf), this.g.read(buf)),
                    obj -> factory.apply(
                            this.a.deserialize(obj),
                            this.b.deserialize(obj),
                            this.c.deserialize(obj),
                            this.d.deserialize(obj),
                            this.e.deserialize(obj),
                            this.f.deserialize(obj),
                            this.g.deserialize(obj)
                    )
            );
        }

    }

    public static final class Step8<T, A, B, C, D, E, F, G, H> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;
        private final @NotNull Entry<T, F> f;
        private final @NotNull Entry<T, G> g;
        private final @NotNull Entry<T, H> h;

        private Step8(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e,
                @NotNull Entry<T, F> f,
                @NotNull Entry<T, G> g,
                @NotNull Entry<T, H> h
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
            this.f = f;
            this.g = g;
            this.h = h;
        }

        public <I> @NotNull Step9<T, A, B, C, D, E, F, G, H, I> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<I>> data,
                @NotNull Function<@NotNull T, @NotNull I> getter
        ) {
            return new Step9<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.builder.add(name, data, getter, false));
        }

        public <I> @NotNull Step9<T, A, B, C, D, E, F, G, H, @Nullable I> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<I>> data,
                @NotNull Function<@NotNull T, @Nullable I> getter
        ) {
            return new Step9<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Factory8<A, B, C, D, E, F, G, H, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(
                            this.a.read(buf),
                            this.b.read(buf),
                            this.c.read(buf),
                            this.d.read(buf),
                            this.e.read(buf),
                            this.f.read(buf),
                            this.g.read(buf),
                            this.h.read(buf)
                    ),
                    obj -> factory.apply(
                            this.a.deserialize(obj),
                            this.b.deserialize(obj),
                            this.c.deserialize(obj),
                            this.d.deserialize(obj),
                            this.e.deserialize(obj),
                            this.f.deserialize(obj),
                            this.g.deserialize(obj),
                            this.h.deserialize(obj)
                    )
            );
        }

    }

    public static final class Step9<T, A, B, C, D, E, F, G, H, I> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;
        private final @NotNull Entry<T, F> f;
        private final @NotNull Entry<T, G> g;
        private final @NotNull Entry<T, H> h;
        private final @NotNull Entry<T, I> i;

        private Step9(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e,
                @NotNull Entry<T, F> f,
                @NotNull Entry<T, G> g,
                @NotNull Entry<T, H> h,
                @NotNull Entry<T, I> i
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
            this.f = f;
            this.g = g;
            this.h = h;
            this.i = i;
        }

        public <J> @NotNull Step10<T, A, B, C, D, E, F, G, H, I, J> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<J>> data,
                @NotNull Function<@NotNull T, @NotNull J> getter
        ) {
            return new Step10<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.builder.add(name, data, getter, false));
        }

        public <J> @NotNull Step10<T, A, B, C, D, E, F, G, H, I, @Nullable J> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<J>> data,
                @NotNull Function<@NotNull T, @Nullable J> getter
        ) {
            return new Step10<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.builder.add(name, data, getter, true));
        }

        public @NotNull Builder<T> apply(@NotNull Factory9<A, B, C, D, E, F, G, H, I, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(
                            this.a.read(buf),
                            this.b.read(buf),
                            this.c.read(buf),
                            this.d.read(buf),
                            this.e.read(buf),
                            this.f.read(buf),
                            this.g.read(buf),
                            this.h.read(buf),
                            this.i.read(buf)
                    ),
                    obj -> factory.apply(
                            this.a.deserialize(obj),
                            this.b.deserialize(obj),
                            this.c.deserialize(obj),
                            this.d.deserialize(obj),
                            this.e.deserialize(obj),
                            this.f.deserialize(obj),
                            this.g.deserialize(obj),
                            this.h.deserialize(obj),
                            this.i.deserialize(obj)
                    )
            );
        }

    }

    public static final class Step10<T, A, B, C, D, E, F, G, H, I, J> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;
        private final @NotNull Entry<T, F> f;
        private final @NotNull Entry<T, G> g;
        private final @NotNull Entry<T, H> h;
        private final @NotNull Entry<T, I> i;
        private final @NotNull Entry<T, J> j;

        private Step10(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e,
                @NotNull Entry<T, F> f,
                @NotNull Entry<T, G> g,
                @NotNull Entry<T, H> h,
                @NotNull Entry<T, I> i,
                @NotNull Entry<T, J> j
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
            this.f = f;
            this.g = g;
            this.h = h;
            this.i = i;
            this.j = j;
        }

        public <K> @NotNull Step11<T, A, B, C, D, E, F, G, H, I, J, K> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<K>> data,
                @NotNull Function<@NotNull T, @NotNull K> getter
        ) {
            return new Step11<>(
                    this.builder,
                    this.a,
                    this.b,
                    this.c,
                    this.d,
                    this.e,
                    this.f,
                    this.g,
                    this.h,
                    this.i,
                    this.j,
                    this.builder.add(name, data, getter, false)
            );
        }

        public <K> @NotNull Step11<T, A, B, C, D, E, F, G, H, I, J, @Nullable K> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<K>> data,
                @NotNull Function<@NotNull T, @Nullable K> getter
        ) {
            return new Step11<>(
                    this.builder,
                    this.a,
                    this.b,
                    this.c,
                    this.d,
                    this.e,
                    this.f,
                    this.g,
                    this.h,
                    this.i,
                    this.j,
                    this.builder.add(name, data, getter, true)
            );
        }

        public @NotNull Builder<T> apply(@NotNull Factory10<A, B, C, D, E, F, G, H, I, J, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(
                            this.a.read(buf),
                            this.b.read(buf),
                            this.c.read(buf),
                            this.d.read(buf),
                            this.e.read(buf),
                            this.f.read(buf),
                            this.g.read(buf),
                            this.h.read(buf),
                            this.i.read(buf),
                            this.j.read(buf)
                    ),
                    obj -> factory.apply(
                            this.a.deserialize(obj),
                            this.b.deserialize(obj),
                            this.c.deserialize(obj),
                            this.d.deserialize(obj),
                            this.e.deserialize(obj),
                            this.f.deserialize(obj),
                            this.g.deserialize(obj),
                            this.h.deserialize(obj),
                            this.i.deserialize(obj),
                            this.j.deserialize(obj)
                    )
            );
        }

    }

    public static final class Step11<T, A, B, C, D, E, F, G, H, I, J, K> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;
        private final @NotNull Entry<T, F> f;
        private final @NotNull Entry<T, G> g;
        private final @NotNull Entry<T, H> h;
        private final @NotNull Entry<T, I> i;
        private final @NotNull Entry<T, J> j;
        private final @NotNull Entry<T, K> k;

        private Step11(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e,
                @NotNull Entry<T, F> f,
                @NotNull Entry<T, G> g,
                @NotNull Entry<T, H> h,
                @NotNull Entry<T, I> i,
                @NotNull Entry<T, J> j,
                @NotNull Entry<T, K> k
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
            this.f = f;
            this.g = g;
            this.h = h;
            this.i = i;
            this.j = j;
            this.k = k;
        }

        public <L> @NotNull Step12<T, A, B, C, D, E, F, G, H, I, J, K, L> field(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<L>> data,
                @NotNull Function<@NotNull T, @NotNull L> getter
        ) {
            return new Step12<>(
                    this.builder,
                    this.a,
                    this.b,
                    this.c,
                    this.d,
                    this.e,
                    this.f,
                    this.g,
                    this.h,
                    this.i,
                    this.j,
                    this.k,
                    this.builder.add(name, data, getter, false)
            );
        }

        public <L> @NotNull Step12<T, A, B, C, D, E, F, G, H, I, J, K, @Nullable L> nullableField(
                @NotNull String name,
                @NotNull Identity<? extends DataBase<L>> data,
                @NotNull Function<@NotNull T, @Nullable L> getter
        ) {
            return new Step12<>(
                    this.builder,
                    this.a,
                    this.b,
                    this.c,
                    this.d,
                    this.e,
                    this.f,
                    this.g,
                    this.h,
                    this.i,
                    this.j,
                    this.k,
                    this.builder.add(name, data, getter, true)
            );
        }

        public @NotNull Builder<T> apply(@NotNull Factory11<A, B, C, D, E, F, G, H, I, J, K, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(
                            this.a.read(buf),
                            this.b.read(buf),
                            this.c.read(buf),
                            this.d.read(buf),
                            this.e.read(buf),
                            this.f.read(buf),
                            this.g.read(buf),
                            this.h.read(buf),
                            this.i.read(buf),
                            this.j.read(buf),
                            this.k.read(buf)
                    ),
                    obj -> factory.apply(
                            this.a.deserialize(obj),
                            this.b.deserialize(obj),
                            this.c.deserialize(obj),
                            this.d.deserialize(obj),
                            this.e.deserialize(obj),
                            this.f.deserialize(obj),
                            this.g.deserialize(obj),
                            this.h.deserialize(obj),
                            this.i.deserialize(obj),
                            this.j.deserialize(obj),
                            this.k.deserialize(obj)
                    )
            );
        }

    }

    public static final class Step12<T, A, B, C, D, E, F, G, H, I, J, K, L> {

        private final @NotNull Builder<T> builder;
        private final @NotNull Entry<T, A> a;
        private final @NotNull Entry<T, B> b;
        private final @NotNull Entry<T, C> c;
        private final @NotNull Entry<T, D> d;
        private final @NotNull Entry<T, E> e;
        private final @NotNull Entry<T, F> f;
        private final @NotNull Entry<T, G> g;
        private final @NotNull Entry<T, H> h;
        private final @NotNull Entry<T, I> i;
        private final @NotNull Entry<T, J> j;
        private final @NotNull Entry<T, K> k;
        private final @NotNull Entry<T, L> l;

        private Step12(
                @NotNull Builder<T> builder,
                @NotNull Entry<T, A> a,
                @NotNull Entry<T, B> b,
                @NotNull Entry<T, C> c,
                @NotNull Entry<T, D> d,
                @NotNull Entry<T, E> e,
                @NotNull Entry<T, F> f,
                @NotNull Entry<T, G> g,
                @NotNull Entry<T, H> h,
                @NotNull Entry<T, I> i,
                @NotNull Entry<T, J> j,
                @NotNull Entry<T, K> k,
                @NotNull Entry<T, L> l
        ) {
            this.builder = builder;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.e = e;
            this.f = f;
            this.g = g;
            this.h = h;
            this.i = i;
            this.j = j;
            this.k = k;
            this.l = l;
        }

        public @NotNull Builder<T> apply(@NotNull Factory12<A, B, C, D, E, F, G, H, I, J, K, L, T> factory) {
            return this.builder.withCodecs(
                    buf -> factory.apply(
                            this.a.read(buf),
                            this.b.read(buf),
                            this.c.read(buf),
                            this.d.read(buf),
                            this.e.read(buf),
                            this.f.read(buf),
                            this.g.read(buf),
                            this.h.read(buf),
                            this.i.read(buf),
                            this.j.read(buf),
                            this.k.read(buf),
                            this.l.read(buf)
                    ),
                    obj -> factory.apply(
                            this.a.deserialize(obj),
                            this.b.deserialize(obj),
                            this.c.deserialize(obj),
                            this.d.deserialize(obj),
                            this.e.deserialize(obj),
                            this.f.deserialize(obj),
                            this.g.deserialize(obj),
                            this.h.deserialize(obj),
                            this.i.deserialize(obj),
                            this.j.deserialize(obj),
                            this.k.deserialize(obj),
                            this.l.deserialize(obj)
                    )
            );
        }

    }

    protected record Entry<T, F>(
            @NotNull String name,
            @NotNull Identity<? extends DataBase<F>> data,
            @NotNull Function<@NotNull T, @Nullable F> getter,
            boolean nullable
    ) {

        private @NotNull ByteBuffer write(@NotNull T value) {
            F fieldValue = this.getter.apply(value);
            if (!this.nullable) {
                return this.data.get().write(Objects.requireNonNull(fieldValue, "Data field '" + this.name + "' cannot be null"));
            }
            if (fieldValue == null) {
                ByteBuffer buffer = ByteBuffer.allocate(Byte.BYTES);
                buffer.put((byte) 0);
                buffer.flip();
                return buffer;
            }
            ByteBuffer inner = this.data.get().write(fieldValue);
            ByteBuffer buffer = ByteBuffer.allocate(Byte.BYTES + inner.remaining());
            buffer.put((byte) 1);
            buffer.put(inner);
            buffer.flip();
            return buffer;
        }

        private @Nullable F read(@NotNull ByteBuffer buffer) {
            if (this.nullable && buffer.get() == 0) {
                return null;
            }
            return this.data.get().read(buffer);
        }

        private @NotNull JsonElement serialize(@NotNull T value) {
            F fieldValue = this.getter.apply(value);
            if (fieldValue == null) {
                if (!this.nullable) {
                    throw new NullPointerException("Data field '" + this.name + "' cannot be null");
                }
                return JsonNull.INSTANCE;
            }
            return this.data.get().serialize(fieldValue);
        }

        private @Nullable F deserialize(@NotNull JsonObject obj) {
            JsonElement element = obj.get(this.name);
            if (element == null || element.isJsonNull()) {
                if (!this.nullable) {
                    throw new IllegalArgumentException("Data field '" + this.name + "' cannot be null");
                }
                return null;
            }
            return this.data.get().deserialize(element);
        }

    }

}
