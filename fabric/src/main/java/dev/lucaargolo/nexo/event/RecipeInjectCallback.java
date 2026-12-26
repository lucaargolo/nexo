package dev.lucaargolo.nexo.event;

import com.google.common.collect.Multimap;
import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public interface RecipeInjectCallback {

    Event<RecipeInjectCallback> EVENT = EventFactory.createArrayBacked(RecipeInjectCallback.class, callbacks -> (byType, byName) -> {
        MinecraftRecipe.InjectionResult current = new MinecraftRecipe.InjectionResult(byType, byName);
        for (RecipeInjectCallback callback : callbacks) {
            current = callback.onInject(current.byType(), current.byName());
        }
        return current;
    });

    @NotNull MinecraftRecipe.InjectionResult onInject(
            @NotNull Multimap<RecipeType<?>, RecipeHolder<?>> byType,
            @NotNull Map<ResourceLocation, RecipeHolder<?>> byName
    );

}
