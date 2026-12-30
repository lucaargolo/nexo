package dev.lucaargolo.nexo.api.feature.screen;

import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.render.Text;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class SimpleScreen extends ScreenBase<Text> {

    public SimpleScreen(@NotNull Identity<?> identity) {
        super(identity, TextData.get(Objects.requireNonNull(identity.nexo(), "Feature identity is not bound to a platform")));
    }

}
