package dev.lucaargolo.nexo.event;

import com.google.common.collect.Multimap;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class RecipeInjectEvent extends Event {

    private @NotNull Multimap<RecipeType<?>, RecipeHolder<?>> byType;
    private @NotNull Map<ResourceLocation, RecipeHolder<?>> byName;

    public RecipeInjectEvent(
            @NotNull Multimap<RecipeType<?>, RecipeHolder<?>> byType,
            @NotNull Map<ResourceLocation, RecipeHolder<?>> byName
    ) {
        this.byType = byType;
        this.byName = byName;
    }

    public @NotNull Multimap<RecipeType<?>, RecipeHolder<?>> byType() {
        return this.byType;
    }

    public @NotNull Map<ResourceLocation, RecipeHolder<?>> byName() {
        return this.byName;
    }

    public void apply(@NotNull MinecraftRecipe.InjectionResult result) {
        this.byType = result.byType();
        this.byName = result.byName();
    }

}
