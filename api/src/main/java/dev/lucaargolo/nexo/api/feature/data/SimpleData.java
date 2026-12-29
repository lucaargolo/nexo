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

    public static final @NotNull DataBase<UUID> UUID = ArrayData.LONG.map(
            () -> new UUID(0L, 0L),
            a -> new UUID(a[0], a[1]),
            u -> new Long[]{u.getMostSignificantBits(), u.getLeastSignificantBits()}
    );

    public static final @NotNull DataBase<Location> LOCATION = ArrayData.STRING.map(
            () -> Location.of(Nexo.MOD_ID, "empty"),
            a -> Location.of(a[0], a[1]),
            l -> new String[]{l.namespace(), l.path()}
    );

    public static final @NotNull DataBase<Vector2i> VECTOR2I = ArrayData.INT.map(Vector2i::new, a -> new Vector2i(a[0], a[1]), v -> new Integer[]{v.x, v.y});

    public static final @NotNull DataBase<Vector3i> VECTOR3I = ArrayData.INT.map(
            Vector3i::new,
            a -> new Vector3i(a[0], a[1], a[2]),
            v -> new Integer[]{v.x, v.y, v.z}
    );

    public static final @NotNull DataBase<Vector4i> VECTOR4I = ArrayData.INT.map(
            Vector4i::new,
            a -> new Vector4i(a[0], a[1], a[2], a[3]),
            v -> new Integer[]{v.x, v.y, v.z, v.w}
    );

    public static final @NotNull DataBase<Vector2f> VECTOR2F = ArrayData.FLOAT.map(Vector2f::new, a -> new Vector2f(a[0], a[1]), v -> new Float[]{v.x, v.y});

    public static final @NotNull DataBase<Vector3f> VECTOR3F = ArrayData.FLOAT.map(
            Vector3f::new,
            a -> new Vector3f(a[0], a[1], a[2]),
            v -> new Float[]{v.x, v.y, v.z}
    );

    public static final @NotNull DataBase<Vector4f> VECTOR4F = ArrayData.FLOAT.map(
            Vector4f::new,
            a -> new Vector4f(a[0], a[1], a[2], a[3]),
            v -> new Float[]{v.x, v.y, v.z, v.w}
    );

    public static final @NotNull DataBase<Vector2d> VECTOR2D = ArrayData.DOUBLE.map(Vector2d::new, a -> new Vector2d(a[0], a[1]), v -> new Double[]{v.x, v.y});

    public static final @NotNull DataBase<Vector3d> VECTOR3D = ArrayData.DOUBLE.map(
            Vector3d::new,
            a -> new Vector3d(a[0], a[1], a[2]),
            v -> new Double[]{v.x, v.y, v.z}
    );

    public static final @NotNull DataBase<Vector4d> VECTOR4D = ArrayData.DOUBLE.map(
            Vector4d::new,
            a -> new Vector4d(a[0], a[1], a[2], a[3]),
            v -> new Double[]{v.x, v.y, v.z, v.w}
    );

    public static final @NotNull DataBase<Quaternionf> QUATERNIONF = ArrayData.FLOAT.map(
            Quaternionf::new,
            a -> new Quaternionf(a[0], a[1], a[2], a[3]),
            q -> new Float[]{q.x, q.y, q.z, q.w}
    );

    public static final @NotNull DataBase<Quaterniond> QUATERNIOND = ArrayData.DOUBLE.map(
            Quaterniond::new,
            a -> new Quaterniond(a[0], a[1], a[2], a[3]),
            q -> new Double[]{q.x, q.y, q.z, q.w}
    );

    public static final @NotNull DataBase<Matrix2f> MATRIX2F = ArrayData.FLOAT.map(
            Matrix2f::new,
            a -> new Matrix2f(a[0], a[1], a[2], a[3]),
            m -> new Float[]{m.m00(), m.m01(), m.m10(), m.m11()}
    );

    public static final @NotNull DataBase<Matrix3f> MATRIX3F = ArrayData.FLOAT.map(
            Matrix3f::new,
            a -> new Matrix3f(a[0], a[1], a[2], a[3], a[4], a[5], a[6], a[7], a[8]),
            m -> new Float[]{
                    m.m00(), m.m01(), m.m02(),
                    m.m10(), m.m11(), m.m12(),
                    m.m20(), m.m21(), m.m22()
            }
    );

    public static final @NotNull DataBase<Matrix4f> MATRIX4F = ArrayData.FLOAT.map(
            Matrix4f::new,
            a -> new Matrix4f(
                    a[0], a[1], a[2], a[3],
                    a[4], a[5], a[6], a[7],
                    a[8], a[9], a[10], a[11],
                    a[12], a[13], a[14], a[15]
            ),
            m -> new Float[]{
                    m.m00(), m.m01(), m.m02(), m.m03(),
                    m.m10(), m.m11(), m.m12(), m.m13(),
                    m.m20(), m.m21(), m.m22(), m.m23(),
                    m.m30(), m.m31(), m.m32(), m.m33()
            }
    );

    public static final @NotNull DataBase<Matrix2d> MATRIX2D = ArrayData.DOUBLE.map(
            Matrix2d::new,
            a -> new Matrix2d(a[0], a[1], a[2], a[3]),
            m -> new Double[]{m.m00(), m.m01(), m.m10(), m.m11()}
    );

    public static final @NotNull DataBase<Matrix3d> MATRIX3D = ArrayData.DOUBLE.map(
            Matrix3d::new,
            a -> new Matrix3d(a[0], a[1], a[2], a[3], a[4], a[5], a[6], a[7], a[8]),
            m -> new Double[]{
                    m.m00(), m.m01(), m.m02(),
                    m.m10(), m.m11(), m.m12(),
                    m.m20(), m.m21(), m.m22()
            }
    );

    public static final @NotNull DataBase<Matrix4d> MATRIX4D = ArrayData.DOUBLE.map(
            Matrix4d::new,
            a -> new Matrix4d(
                    a[0], a[1], a[2], a[3],
                    a[4], a[5], a[6], a[7],
                    a[8], a[9], a[10], a[11],
                    a[12], a[13], a[14], a[15]
            ),
            m -> new Double[]{
                    m.m00(), m.m01(), m.m02(), m.m03(),
                    m.m10(), m.m11(), m.m12(), m.m13(),
                    m.m20(), m.m21(), m.m22(), m.m23(),
                    m.m30(), m.m31(), m.m32(), m.m33()
            }
    );

    private final @NotNull T initial;
    private final @NotNull List<@NotNull Entry<T, ?>> entries;
    private final @NotNull Function<@NotNull ByteBuffer, @NotNull T> reader;
    private final @NotNull Function<@NotNull JsonObject, @NotNull T> deserializer;
    private final boolean persistent;
    private final boolean synced;
    private final @NotNull List<@NotNull Tag> tags;

    protected SimpleData(
            @NotNull Supplier<Role> role,
            @NotNull T initial,
            @NotNull List<@NotNull Entry<T, ?>> entries,
            @NotNull Function<@NotNull ByteBuffer, @NotNull T> reader,
            @NotNull Function<@NotNull JsonObject, @NotNull T> deserializer,
            boolean persistent,
            boolean synced,
            @NotNull List<@NotNull Tag> tags
    ) {
        super(role);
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

        public <A> @NotNull Step1<T, A> field(@NotNull String name, @NotNull DataBase<A> data, @NotNull Function<@NotNull T, @NotNull A> getter) {
            return new Step1<>(this, this.add(name, data, getter, false));
        }

        public <A> @NotNull Step1<T, @Nullable A> nullableField(@NotNull String name, @NotNull DataBase<A> data, @NotNull Function<@NotNull T, @Nullable A> getter) {
            return new Step1<>(this, this.add(name, data, getter, true));
        }

        public @NotNull Builder<T> tag(@NotNull Tag tag) {
            this.tags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull SimpleData<T> build() {
            if (this.reader == null || this.deserializer == null) {
                throw new IllegalStateException("Data factory must be configured via apply(...)");
            }
            return new SimpleData<>(this.role, this.initial, this.entries, this.reader, this.deserializer, this.persistent, this.synced, this.tags);
        }

        private <F> @NotNull Entry<T, F> add(@NotNull String name, @NotNull DataBase<F> data, @NotNull Function<@NotNull T, @Nullable F> getter, boolean nullable) {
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

        public <B> @NotNull Step2<T, A, B> field(@NotNull String name, @NotNull DataBase<B> data, @NotNull Function<@NotNull T, @NotNull B> getter) {
            return new Step2<>(this.builder, this.a, this.builder.add(name, data, getter, false));
        }

        public <B> @NotNull Step2<T, A, @Nullable B> nullableField(
                @NotNull String name,
                @NotNull DataBase<B> data,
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

        public <C> @NotNull Step3<T, A, B, C> field(@NotNull String name, @NotNull DataBase<C> data, @NotNull Function<@NotNull T, @NotNull C> getter) {
            return new Step3<>(this.builder, this.a, this.b, this.builder.add(name, data, getter, false));
        }

        public <C> @NotNull Step3<T, A, B, @Nullable C> nullableField(
                @NotNull String name,
                @NotNull DataBase<C> data,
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

        public <D> @NotNull Step4<T, A, B, C, D> field(@NotNull String name, @NotNull DataBase<D> data, @NotNull Function<@NotNull T, @NotNull D> getter) {
            return new Step4<>(this.builder, this.a, this.b, this.c, this.builder.add(name, data, getter, false));
        }

        public <D> @NotNull Step4<T, A, B, C, @Nullable D> nullableField(
                @NotNull String name,
                @NotNull DataBase<D> data,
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

        public <E> @NotNull Step5<T, A, B, C, D, E> field(@NotNull String name, @NotNull DataBase<E> data, @NotNull Function<@NotNull T, @NotNull E> getter) {
            return new Step5<>(this.builder, this.a, this.b, this.c, this.d, this.builder.add(name, data, getter, false));
        }

        public <E> @NotNull Step5<T, A, B, C, D, @Nullable E> nullableField(
                @NotNull String name,
                @NotNull DataBase<E> data,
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

        public <F> @NotNull Step6<T, A, B, C, D, E, F> field(@NotNull String name, @NotNull DataBase<F> data, @NotNull Function<@NotNull T, @NotNull F> getter) {
            return new Step6<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.builder.add(name, data, getter, false));
        }

        public <F> @NotNull Step6<T, A, B, C, D, E, @Nullable F> nullableField(
                @NotNull String name,
                @NotNull DataBase<F> data,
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

        public <G> @NotNull Step7<T, A, B, C, D, E, F, G> field(@NotNull String name, @NotNull DataBase<G> data, @NotNull Function<@NotNull T, @NotNull G> getter) {
            return new Step7<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.builder.add(name, data, getter, false));
        }

        public <G> @NotNull Step7<T, A, B, C, D, E, F, @Nullable G> nullableField(
                @NotNull String name,
                @NotNull DataBase<G> data,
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
                @NotNull DataBase<H> data,
                @NotNull Function<@NotNull T, @NotNull H> getter
        ) {
            return new Step8<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.builder.add(name, data, getter, false));
        }

        public <H> @NotNull Step8<T, A, B, C, D, E, F, G, @Nullable H> nullableField(
                @NotNull String name,
                @NotNull DataBase<H> data,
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
                @NotNull DataBase<I> data,
                @NotNull Function<@NotNull T, @NotNull I> getter
        ) {
            return new Step9<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.builder.add(name, data, getter, false));
        }

        public <I> @NotNull Step9<T, A, B, C, D, E, F, G, H, @Nullable I> nullableField(
                @NotNull String name,
                @NotNull DataBase<I> data,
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
                @NotNull DataBase<J> data,
                @NotNull Function<@NotNull T, @NotNull J> getter
        ) {
            return new Step10<>(this.builder, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.builder.add(name, data, getter, false));
        }

        public <J> @NotNull Step10<T, A, B, C, D, E, F, G, H, I, @Nullable J> nullableField(
                @NotNull String name,
                @NotNull DataBase<J> data,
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
                @NotNull DataBase<K> data,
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
                @NotNull DataBase<K> data,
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
                @NotNull DataBase<L> data,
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
                @NotNull DataBase<L> data,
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

    protected record Entry<T, F>(@NotNull String name, @NotNull DataBase<F> data, @NotNull Function<@NotNull T, @Nullable F> getter, boolean nullable) {

        private @NotNull ByteBuffer write(@NotNull T value) {
            F fieldValue = this.getter.apply(value);
            if (!this.nullable) {
                return this.data.write(Objects.requireNonNull(fieldValue, "Data field '" + this.name + "' cannot be null"));
            }
            if (fieldValue == null) {
                ByteBuffer buffer = ByteBuffer.allocate(Byte.BYTES);
                buffer.put((byte) 0);
                buffer.flip();
                return buffer;
            }
            ByteBuffer inner = this.data.write(fieldValue);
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
            return this.data.read(buffer);
        }

        private @NotNull JsonElement serialize(@NotNull T value) {
            F fieldValue = this.getter.apply(value);
            if (fieldValue == null) {
                if (!this.nullable) {
                    throw new NullPointerException("Data field '" + this.name + "' cannot be null");
                }
                return JsonNull.INSTANCE;
            }
            return this.data.serialize(fieldValue);
        }

        private @Nullable F deserialize(@NotNull JsonObject obj) {
            JsonElement element = obj.get(this.name);
            if (element == null || element.isJsonNull()) {
                if (!this.nullable) {
                    throw new IllegalArgumentException("Data field '" + this.name + "' cannot be null");
                }
                return null;
            }
            return this.data.deserialize(element);
        }

    }

}
