package dev.lucaargolo.nexo.api.platform;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft124Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft125Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft132Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft151Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft152Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft164Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft175Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft176Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft178Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft179Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1710Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft181Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft182Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft184Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft185Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft186Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft188Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft189Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft191Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1101Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1102Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1111Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1121Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1122Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1141Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1143Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1152Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1164Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1171Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1181Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1182Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1191Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1192Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1194Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1201Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1202Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1203Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1205Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1211Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1213Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1217Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft12111Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2612Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2620Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2630Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2640Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2641Platform;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftPlatform extends Nexo.Platform {

    @NotNull String loader();

    @NotNull String loaderVersion();

    default boolean isLoader(@NotNull String loader) {
        return loader().equalsIgnoreCase(loader);
    }

    @NotNull Minecraft100Platform v100();

    @NotNull Minecraft110Platform v110();

    @NotNull Minecraft121Platform v121();

    @NotNull Minecraft124Platform v124();

    @NotNull Minecraft125Platform v125();

    @NotNull Minecraft131Platform v131();

    @NotNull Minecraft132Platform v132();

    @NotNull Minecraft142Platform v142();

    @NotNull Minecraft144Platform v144();

    @NotNull Minecraft146Platform v146();

    @NotNull Minecraft150Platform v150();

    @NotNull Minecraft151Platform v151();

    @NotNull Minecraft152Platform v152();

    @NotNull Minecraft161Platform v161();

    @NotNull Minecraft162Platform v162();

    @NotNull Minecraft164Platform v164();

    @NotNull Minecraft172Platform v172();

    @NotNull Minecraft174Platform v174();

    @NotNull Minecraft175Platform v175();

    @NotNull Minecraft176Platform v176();

    @NotNull Minecraft178Platform v178();

    @NotNull Minecraft179Platform v179();

    @NotNull Minecraft1710Platform v1710();

    @NotNull Minecraft180Platform v180();

    @NotNull Minecraft181Platform v181();

    @NotNull Minecraft182Platform v182();

    @NotNull Minecraft184Platform v184();

    @NotNull Minecraft185Platform v185();

    @NotNull Minecraft186Platform v186();

    @NotNull Minecraft188Platform v188();

    @NotNull Minecraft189Platform v189();

    @NotNull Minecraft190Platform v190();

    @NotNull Minecraft191Platform v191();

    @NotNull Minecraft193Platform v193();

    @NotNull Minecraft1100Platform v1100();

    @NotNull Minecraft1101Platform v1101();

    @NotNull Minecraft1102Platform v1102();

    @NotNull Minecraft1110Platform v1110();

    @NotNull Minecraft1111Platform v1111();

    @NotNull Minecraft1120Platform v1120();

    @NotNull Minecraft1121Platform v1121();

    @NotNull Minecraft1122Platform v1122();

    @NotNull Minecraft1130Platform v1130();

    @NotNull Minecraft1131Platform v1131();

    @NotNull Minecraft1140Platform v1140();

    @NotNull Minecraft1141Platform v1141();

    @NotNull Minecraft1142Platform v1142();

    @NotNull Minecraft1143Platform v1143();

    @NotNull Minecraft1144Platform v1144();

    @NotNull Minecraft1150Platform v1150();

    @NotNull Minecraft1152Platform v1152();

    @NotNull Minecraft1160Platform v1160();

    @NotNull Minecraft1162Platform v1162();

    @NotNull Minecraft1164Platform v1164();

    @NotNull Minecraft1170Platform v1170();

    @NotNull Minecraft1171Platform v1171();

    @NotNull Minecraft1180Platform v1180();

    @NotNull Minecraft1181Platform v1181();

    @NotNull Minecraft1182Platform v1182();

    @NotNull Minecraft1190Platform v1190();

    @NotNull Minecraft1191Platform v1191();

    @NotNull Minecraft1192Platform v1192();

    @NotNull Minecraft1193Platform v1193();

    @NotNull Minecraft1194Platform v1194();

    @NotNull Minecraft1200Platform v1200();

    @NotNull Minecraft1201Platform v1201();

    @NotNull Minecraft1202Platform v1202();

    @NotNull Minecraft1203Platform v1203();

    @NotNull Minecraft1205Platform v1205();

    @NotNull Minecraft1210Platform v1210();

    @NotNull Minecraft1211Platform v1211();

    @NotNull Minecraft1212Platform v1212();

    @NotNull Minecraft1213Platform v1213();

    @NotNull Minecraft1214Platform v1214();

    @NotNull Minecraft1215Platform v1215();

    @NotNull Minecraft1216Platform v1216();

    @NotNull Minecraft1217Platform v1217();

    @NotNull Minecraft1219Platform v1219();

    @NotNull Minecraft12111Platform v12111();

    @NotNull Minecraft2610Platform v2610();

    @NotNull Minecraft2612Platform v2612();

    @NotNull Minecraft2620Platform v2620();

    @NotNull Minecraft2630Platform v2630();

    @NotNull Minecraft2640Platform v2640();

    @NotNull Minecraft2641Platform v2641();

    @ApiStatus.NonExtendable
    interface Versioned extends Nexo.Platform {

        int dataVersion();

        int assetVersion();

        <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Identity<T> feature(@NotNull Feature.Type<T, U> type, @NotNull Location location);

        <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Tag tag(@NotNull Feature.Type<T, U> type, @NotNull Location location);

    }

}
