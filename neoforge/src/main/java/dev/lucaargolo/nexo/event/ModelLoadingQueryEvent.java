package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SideExclusive(Side.CLIENT)
public class ModelLoadingQueryEvent extends Event implements IModBusEvent {

    private final @NotNull ResourceLocation id;
    @Nullable private UnbakedModel result;

    public ModelLoadingQueryEvent(@NotNull ResourceLocation id) {
        this.id = id;
    }

    public @NotNull ResourceLocation id() {
        return id;
    }

    public void setResult(@Nullable UnbakedModel model) {
        this.result = model;
    }

    public @Nullable UnbakedModel getResult() {
        return result;
    }

}
