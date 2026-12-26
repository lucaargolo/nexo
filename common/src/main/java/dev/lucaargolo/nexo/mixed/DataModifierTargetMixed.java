package dev.lucaargolo.nexo.mixed;

import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public interface DataModifierTargetMixed {

    @Nullable Map<Location, Map<Location, DataModifier<?>>> nexo$transientModifiers(boolean create);

    default @Nullable MinecraftDataModifiers.Store nexo$persistentModifiers() {
        return null;
    }

}
