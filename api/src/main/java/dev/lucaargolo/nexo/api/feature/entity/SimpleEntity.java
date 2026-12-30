package dev.lucaargolo.nexo.api.feature.entity;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

public class SimpleEntity extends EntityBase {

    private final @Nullable Renderer<Graphics3D, EntityUnit> renderer;

    public SimpleEntity(@NotNull Identity<?> identity, @Nullable Renderer<Graphics3D, EntityUnit> renderer) {
        super(identity);
        this.renderer = renderer;
    }

    public SimpleEntity(@NotNull Identity<?> identity, @NotNull Supplier<Role> role, @Nullable Renderer<Graphics3D, EntityUnit> renderer) {
        super(identity, role);
        this.renderer = renderer;
    }

    @Override
    public @Nullable Renderer<Graphics3D, EntityUnit> renderer() {
        return renderer;
    }

    @Override
    public @NotNull List<@NotNull Identity<? extends DataBase<?>>> initialData() {
        return List.of();
    }

}
