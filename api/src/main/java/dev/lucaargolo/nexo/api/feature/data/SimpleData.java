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

    public static final @NotNull DataBase<Vector2i> VECTOR2I = ArrayData.INT.map(
            Vector2i::new,
            a -> new Vector2i(a[0], a[1]),
            v -> new Integer[]{v.x, v.y}
    );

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

    public static final @NotNull DataBase<Vector2f> VECTOR2F = ArrayData.FLOAT.map(
            Vector2f::new,
            a -> new Vector2f(a[0], a[1]),
            v -> new Float[]{v.x, v.y}
    );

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

    public static final @NotNull DataBase<Vector2d> VECTOR2D = ArrayData.DOUBLE.map(
            Vector2d::new,
            a -> new Vector2d(a[0], a[1]),
            v -> new Double[]{v.x, v.y}
    );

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
    private final @NotNull Function<Object[], @NotNull T> factory;
    private final boolean persistent;
    private final boolean synced;
    private final @NotNull List<@NotNull Tag> tags;

    protected SimpleData(
            @NotNull Supplier<Role> role,
            @NotNull T initial,
            @NotNull List<@NotNull Entry<T, ?>> entries,
            @NotNull Function<Object[], @NotNull T> factory,
            boolean persistent,
            boolean synced,
            @NotNull List<@NotNull Tag> tags
    ) {
        super(role);
        this.initial = Objects.requireNonNull(initial, "initial");
        this.entries = List.copyOf(Objects.requireNonNull(entries, "entries"));
        this.factory = Objects.requireNonNull(factory, "factory");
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
        Object[] values = new Object[this.entries.size()];
        for (int i = 0; i < this.entries.size(); i++) {
            values[i] = this.entries.get(i).read(buffer);
        }
        return this.factory.apply(values);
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
        JsonObject obj = element.getAsJsonObject();
        Object[] values = new Object[this.entries.size()];
        for (int i = 0; i < this.entries.size(); i++) {
            Entry<T, ?> entry = this.entries.get(i);
            values[i] = entry.deserialize(obj.get(entry.name()));
        }
        return this.factory.apply(values);
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        return this.tags;
    }

    public static <T> @NotNull Builder<T> builder(@NotNull T initial) {
        return new Builder<>(initial);
    }

    @SuppressWarnings({"unchecked", "TypeParameterUnusedInFormals", "NullAway"})
    private static <F> @NotNull F unchecked(@Nullable Object value) {
        return (F) value;
    }

    @FunctionalInterface
    public interface Factory3<A, B, C, R> {

        @NotNull R apply(@NotNull A a, @NotNull B b, @NotNull C c);

    }

    @FunctionalInterface
    public interface Factory4<A, B, C, D, R> {

        @NotNull R apply(@NotNull A a, @NotNull B b, @NotNull C c, @NotNull D d);

    }

    @FunctionalInterface
    public interface Factory5<A, B, C, D, E, R> {

        @NotNull R apply(@NotNull A a, @NotNull B b, @NotNull C c, @NotNull D d, @NotNull E e);

    }

    @FunctionalInterface
    public interface Factory6<A, B, C, D, E, F, R> {

        @NotNull R apply(
                @NotNull A a,
                @NotNull B b,
                @NotNull C c,
                @NotNull D d,
                @NotNull E e,
                @NotNull F f
        );

    }

    @FunctionalInterface
    public interface Factory7<A, B, C, D, E, F, G, R> {

        @NotNull R apply(
                @NotNull A a,
                @NotNull B b,
                @NotNull C c,
                @NotNull D d,
                @NotNull E e,
                @NotNull F f,
                @NotNull G g
        );

    }

    @FunctionalInterface
    public interface Factory8<A, B, C, D, E, F, G, H, R> {

        @NotNull R apply(
                @NotNull A a,
                @NotNull B b,
                @NotNull C c,
                @NotNull D d,
                @NotNull E e,
                @NotNull F f,
                @NotNull G g,
                @NotNull H h
        );

    }

    @FunctionalInterface
    public interface Factory9<A, B, C, D, E, F, G, H, I, R> {

        @NotNull R apply(
                @NotNull A a,
                @NotNull B b,
                @NotNull C c,
                @NotNull D d,
                @NotNull E e,
                @NotNull F f,
                @NotNull G g,
                @NotNull H h,
                @NotNull I i
        );

    }

    @FunctionalInterface
    public interface Factory10<A, B, C, D, E, F, G, H, I, J, R> {

        @NotNull R apply(
                @NotNull A a,
                @NotNull B b,
                @NotNull C c,
                @NotNull D d,
                @NotNull E e,
                @NotNull F f,
                @NotNull G g,
                @NotNull H h,
                @NotNull I i,
                @NotNull J j
        );

    }

    @FunctionalInterface
    public interface Factory11<A, B, C, D, E, F, G, H, I, J, K, R> {

        @NotNull R apply(
                @NotNull A a,
                @NotNull B b,
                @NotNull C c,
                @NotNull D d,
                @NotNull E e,
                @NotNull F f,
                @NotNull G g,
                @NotNull H h,
                @NotNull I i,
                @NotNull J j,
                @NotNull K k
        );

    }

    @FunctionalInterface
    public interface Factory12<A, B, C, D, E, F, G, H, I, J, K, L, R> {

        @NotNull R apply(
                @NotNull A a,
                @NotNull B b,
                @NotNull C c,
                @NotNull D d,
                @NotNull E e,
                @NotNull F f,
                @NotNull G g,
                @NotNull H h,
                @NotNull I i,
                @NotNull J j,
                @NotNull K k,
                @NotNull L l
        );

    }

    public static final class Builder<T> {

        private final @NotNull T initial;
        private final @NotNull List<@NotNull Entry<T, ?>> entries = new ArrayList<>();
        private final @NotNull Set<@NotNull String> names = new HashSet<>();
        private @Nullable Function<Object[], @NotNull T> factory;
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
                @NotNull DataBase<A> data,
                @NotNull Function<@NotNull T, @NotNull A> getter
        ) {
            this.add(name, data, getter, false);
            return new Step1<>(this);
        }

        public <A> @NotNull Step1<T, @Nullable A> nullableField(
                @NotNull String name,
                @NotNull DataBase<A> data,
                @NotNull Function<@NotNull T, @Nullable A> getter
        ) {
            this.add(name, data, getter, true);
            return new Step1<>(this);
        }

        public @NotNull Builder<T> tag(@NotNull Tag tag) {
            this.tags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull SimpleData<T> build() {
            if (this.factory == null) {
                throw new IllegalStateException("Data factory must be configured via apply(...)");
            }
            return new SimpleData<>(this.role, this.initial, this.entries, this.factory, this.persistent, this.synced, this.tags);
        }

        private <F> void add(
                @NotNull String name,
                @NotNull DataBase<F> data,
                @NotNull Function<@NotNull T, @Nullable F> getter,
                boolean nullable
        ) {
            Objects.requireNonNull(name, "name");
            Objects.requireNonNull(data, "data");
            Objects.requireNonNull(getter, "getter");
            if (!this.names.add(name)) {
                throw new IllegalArgumentException("Duplicate data field: " + name);
            }
            this.entries.add(new Entry<>(name, data, getter, nullable));
        }

        private @NotNull Builder<T> withFactory(@NotNull Function<Object[], @NotNull T> factory) {
            this.factory = Objects.requireNonNull(factory, "factory");
            return this;
        }

    }

    public static final class Step1<T, A> {

        private final @NotNull Builder<T> builder;

        private Step1(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <B> @NotNull Step2<T, A, B> field(
                @NotNull String name,
                @NotNull DataBase<B> data,
                @NotNull Function<@NotNull T, @NotNull B> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step2<>(this.builder);
        }

        public <B> @NotNull Step2<T, A, @Nullable B> nullableField(
                @NotNull String name,
                @NotNull DataBase<B> data,
                @NotNull Function<@NotNull T, @Nullable B> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step2<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Function<A, @NotNull T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0])));
        }

    }

    public static final class Step2<T, A, B> {

        private final @NotNull Builder<T> builder;

        private Step2(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <C> @NotNull Step3<T, A, B, C> field(
                @NotNull String name,
                @NotNull DataBase<C> data,
                @NotNull Function<@NotNull T, @NotNull C> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step3<>(this.builder);
        }

        public <C> @NotNull Step3<T, A, B, @Nullable C> nullableField(
                @NotNull String name,
                @NotNull DataBase<C> data,
                @NotNull Function<@NotNull T, @Nullable C> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step3<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull BiFunction<A, B, @NotNull T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1])));
        }

    }

    public static final class Step3<T, A, B, C> {

        private final @NotNull Builder<T> builder;

        private Step3(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <D> @NotNull Step4<T, A, B, C, D> field(
                @NotNull String name,
                @NotNull DataBase<D> data,
                @NotNull Function<@NotNull T, @NotNull D> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step4<>(this.builder);
        }

        public <D> @NotNull Step4<T, A, B, C, @Nullable D> nullableField(
                @NotNull String name,
                @NotNull DataBase<D> data,
                @NotNull Function<@NotNull T, @Nullable D> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step4<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory3<A, B, C, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2])));
        }

    }

    public static final class Step4<T, A, B, C, D> {

        private final @NotNull Builder<T> builder;

        private Step4(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <E> @NotNull Step5<T, A, B, C, D, E> field(
                @NotNull String name,
                @NotNull DataBase<E> data,
                @NotNull Function<@NotNull T, @NotNull E> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step5<>(this.builder);
        }

        public <E> @NotNull Step5<T, A, B, C, D, @Nullable E> nullableField(
                @NotNull String name,
                @NotNull DataBase<E> data,
                @NotNull Function<@NotNull T, @Nullable E> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step5<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory4<A, B, C, D, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3])));
        }

    }

    public static final class Step5<T, A, B, C, D, E> {

        private final @NotNull Builder<T> builder;

        private Step5(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <F> @NotNull Step6<T, A, B, C, D, E, F> field(
                @NotNull String name,
                @NotNull DataBase<F> data,
                @NotNull Function<@NotNull T, @NotNull F> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step6<>(this.builder);
        }

        public <F> @NotNull Step6<T, A, B, C, D, E, @Nullable F> nullableField(
                @NotNull String name,
                @NotNull DataBase<F> data,
                @NotNull Function<@NotNull T, @Nullable F> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step6<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory5<A, B, C, D, E, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4])));
        }

    }

    public static final class Step6<T, A, B, C, D, E, F> {

        private final @NotNull Builder<T> builder;

        private Step6(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <G> @NotNull Step7<T, A, B, C, D, E, F, G> field(
                @NotNull String name,
                @NotNull DataBase<G> data,
                @NotNull Function<@NotNull T, @NotNull G> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step7<>(this.builder);
        }

        public <G> @NotNull Step7<T, A, B, C, D, E, F, @Nullable G> nullableField(
                @NotNull String name,
                @NotNull DataBase<G> data,
                @NotNull Function<@NotNull T, @Nullable G> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step7<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory6<A, B, C, D, E, F, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4]), unchecked(v[5])));
        }

    }

    public static final class Step7<T, A, B, C, D, E, F, G> {

        private final @NotNull Builder<T> builder;

        private Step7(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <H> @NotNull Step8<T, A, B, C, D, E, F, G, H> field(
                @NotNull String name,
                @NotNull DataBase<H> data,
                @NotNull Function<@NotNull T, @NotNull H> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step8<>(this.builder);
        }

        public <H> @NotNull Step8<T, A, B, C, D, E, F, G, @Nullable H> nullableField(
                @NotNull String name,
                @NotNull DataBase<H> data,
                @NotNull Function<@NotNull T, @Nullable H> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step8<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory7<A, B, C, D, E, F, G, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4]), unchecked(v[5]), unchecked(v[6])));
        }

    }

    public static final class Step8<T, A, B, C, D, E, F, G, H> {

        private final @NotNull Builder<T> builder;

        private Step8(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <I> @NotNull Step9<T, A, B, C, D, E, F, G, H, I> field(
                @NotNull String name,
                @NotNull DataBase<I> data,
                @NotNull Function<@NotNull T, @NotNull I> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step9<>(this.builder);
        }

        public <I> @NotNull Step9<T, A, B, C, D, E, F, G, H, @Nullable I> nullableField(
                @NotNull String name,
                @NotNull DataBase<I> data,
                @NotNull Function<@NotNull T, @Nullable I> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step9<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory8<A, B, C, D, E, F, G, H, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4]), unchecked(v[5]), unchecked(v[6]), unchecked(v[7])));
        }

    }

    public static final class Step9<T, A, B, C, D, E, F, G, H, I> {

        private final @NotNull Builder<T> builder;

        private Step9(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <J> @NotNull Step10<T, A, B, C, D, E, F, G, H, I, J> field(
                @NotNull String name,
                @NotNull DataBase<J> data,
                @NotNull Function<@NotNull T, @NotNull J> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step10<>(this.builder);
        }

        public <J> @NotNull Step10<T, A, B, C, D, E, F, G, H, I, @Nullable J> nullableField(
                @NotNull String name,
                @NotNull DataBase<J> data,
                @NotNull Function<@NotNull T, @Nullable J> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step10<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory9<A, B, C, D, E, F, G, H, I, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4]), unchecked(v[5]), unchecked(v[6]), unchecked(v[7]), unchecked(v[8])));
        }

    }

    public static final class Step10<T, A, B, C, D, E, F, G, H, I, J> {

        private final @NotNull Builder<T> builder;

        private Step10(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <K> @NotNull Step11<T, A, B, C, D, E, F, G, H, I, J, K> field(
                @NotNull String name,
                @NotNull DataBase<K> data,
                @NotNull Function<@NotNull T, @NotNull K> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step11<>(this.builder);
        }

        public <K> @NotNull Step11<T, A, B, C, D, E, F, G, H, I, J, @Nullable K> nullableField(
                @NotNull String name,
                @NotNull DataBase<K> data,
                @NotNull Function<@NotNull T, @Nullable K> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step11<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory10<A, B, C, D, E, F, G, H, I, J, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4]), unchecked(v[5]), unchecked(v[6]), unchecked(v[7]), unchecked(v[8]), unchecked(v[9])));
        }

    }

    public static final class Step11<T, A, B, C, D, E, F, G, H, I, J, K> {

        private final @NotNull Builder<T> builder;

        private Step11(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public <L> @NotNull Step12<T, A, B, C, D, E, F, G, H, I, J, K, L> field(
                @NotNull String name,
                @NotNull DataBase<L> data,
                @NotNull Function<@NotNull T, @NotNull L> getter
        ) {
            this.builder.add(name, data, getter, false);
            return new Step12<>(this.builder);
        }

        public <L> @NotNull Step12<T, A, B, C, D, E, F, G, H, I, J, K, @Nullable L> nullableField(
                @NotNull String name,
                @NotNull DataBase<L> data,
                @NotNull Function<@NotNull T, @Nullable L> getter
        ) {
            this.builder.add(name, data, getter, true);
            return new Step12<>(this.builder);
        }

        public @NotNull Builder<T> apply(@NotNull Factory11<A, B, C, D, E, F, G, H, I, J, K, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4]), unchecked(v[5]), unchecked(v[6]), unchecked(v[7]), unchecked(v[8]), unchecked(v[9]), unchecked(v[10])));
        }

    }

    public static final class Step12<T, A, B, C, D, E, F, G, H, I, J, K, L> {

        private final @NotNull Builder<T> builder;

        private Step12(@NotNull Builder<T> builder) {
            this.builder = builder;
        }

        public @NotNull Builder<T> apply(@NotNull Factory12<A, B, C, D, E, F, G, H, I, J, K, L, T> factory) {
            return this.builder.withFactory(v -> factory.apply(unchecked(v[0]), unchecked(v[1]), unchecked(v[2]), unchecked(v[3]), unchecked(v[4]), unchecked(v[5]), unchecked(v[6]), unchecked(v[7]), unchecked(v[8]), unchecked(v[9]), unchecked(v[10]), unchecked(v[11])));
        }

    }

    private record Entry<T, F>(
            @NotNull String name,
            @NotNull DataBase<F> data,
            @NotNull Function<@NotNull T, @Nullable F> getter,
            boolean nullable
    ) {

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

        private @Nullable Object read(@NotNull ByteBuffer buffer) {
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

        private @Nullable Object deserialize(@Nullable JsonElement element) {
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
