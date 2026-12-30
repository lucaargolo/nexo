package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface DataInitializer {

    @NotNull List<Feature.@NotNull Identity<? extends DataBase<?>>> initialData();

}
