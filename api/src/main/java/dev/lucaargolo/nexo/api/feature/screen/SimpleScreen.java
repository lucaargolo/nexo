package dev.lucaargolo.nexo.api.feature.screen;

import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.render.Text;

public class SimpleScreen extends ScreenBase<Text> {

    public SimpleScreen() {
        super(TextData.TEXT);
    }

}
