package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

@SideExclusive(Side.CLIENT)
public class ModelLoadingQueryEvent extends Event implements IModBusEvent {

    private final @NotNull List<@NotNull Function<@NotNull ResourceLocation, @Nullable UnbakedModel>> resolvers = new ArrayList<>();

    public void registerResolver(@NotNull Function<@NotNull ResourceLocation, @Nullable UnbakedModel> resolver) {
        this.resolvers.add(resolver);
    }

    public @Nullable UnbakedModel resolve(@NotNull ResourceLocation id) {
        for (Function<ResourceLocation, UnbakedModel> resolver : this.resolvers) {
            UnbakedModel model = resolver.apply(id);
            if (model != null) {
                return model;
            }
        }
        return null;
    }

}
