package dev.lucaargolo.nexo.mixed;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public interface BlockElementRotationMixed {

    @Nullable Vector3f nexo$getEulerRotation();

    void nexo$setEulerRotation(@NotNull Vector3f euler);
}
