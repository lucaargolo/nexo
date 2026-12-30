package dev.lucaargolo.nexo.api.feature.recipe;

import dev.lucaargolo.nexo.api.feature.DataInitializer;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.TickerProvider;
import dev.lucaargolo.nexo.api.feature.VaultFactory;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public abstract class RecipeBase extends Feature<RecipeBase, RecipeUnit>
        implements VaultFactory<RecipeUnit>, TickerProvider<RecipeUnit>, DataInitializer {

    public RecipeBase(@NotNull Feature.Identity<?> identity) {
        super(identity);
    }

    public RecipeBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
    }

    @Override
    public final @NotNull Type<RecipeBase, RecipeUnit> type() {
        return Type.RECIPE;
    }

    public abstract boolean matches(@NotNull RecipeUnit recipe, @Nullable WorldUnit world);

    public abstract boolean craft(@NotNull RecipeUnit recipe, @Nullable WorldUnit world, boolean simulate);

    public boolean canCraft(@NotNull RecipeUnit recipe, @Nullable WorldUnit world) {
        return this.matches(recipe, world) && this.craft(recipe, world, true);
    }

}
