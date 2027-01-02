package dev.lucaargolo.nexo.platform;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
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
import dev.lucaargolo.nexo.platform.minecraft.Minecraft100PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft110PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft121PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft124PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft125PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft131PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft132PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft142PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft144PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft146PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft150PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft151PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft152PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft161PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft162PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft164PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft172PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft174PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft175PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft176PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft178PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft179PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1710PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft180PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft181PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft182PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft184PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft185PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft186PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft188PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft189PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft190PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft191PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft193PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1100PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1101PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1102PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1110PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1111PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1120PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1121PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1122PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1130PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1131PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1140PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1141PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1142PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1143PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1144PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1150PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1152PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1160PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1162PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1164PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1170PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1171PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1180PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1181PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1182PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1190PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1191PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1192PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1193PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1194PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1200PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1201PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1202PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1203PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1205PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1210PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1211PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1212PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1213PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1214PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1215PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1216PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1217PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft1219PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft12111PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft2610PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft2612PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft2620PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft2630PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft2640PlatformImpl;
import dev.lucaargolo.nexo.platform.minecraft.Minecraft2641PlatformImpl;
import net.minecraft.SharedConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public abstract class MinecraftPlatformImpl implements MinecraftPlatform {

    protected final @NotNull NexoMinecraft nexo;
    private @Nullable Minecraft100PlatformImpl v100;
    private @Nullable Minecraft110PlatformImpl v110;
    private @Nullable Minecraft121PlatformImpl v121;
    private @Nullable Minecraft124PlatformImpl v124;
    private @Nullable Minecraft125PlatformImpl v125;
    private @Nullable Minecraft131PlatformImpl v131;
    private @Nullable Minecraft132PlatformImpl v132;
    private @Nullable Minecraft142PlatformImpl v142;
    private @Nullable Minecraft144PlatformImpl v144;
    private @Nullable Minecraft146PlatformImpl v146;
    private @Nullable Minecraft150PlatformImpl v150;
    private @Nullable Minecraft151PlatformImpl v151;
    private @Nullable Minecraft152PlatformImpl v152;
    private @Nullable Minecraft161PlatformImpl v161;
    private @Nullable Minecraft162PlatformImpl v162;
    private @Nullable Minecraft164PlatformImpl v164;
    private @Nullable Minecraft172PlatformImpl v172;
    private @Nullable Minecraft174PlatformImpl v174;
    private @Nullable Minecraft175PlatformImpl v175;
    private @Nullable Minecraft176PlatformImpl v176;
    private @Nullable Minecraft178PlatformImpl v178;
    private @Nullable Minecraft179PlatformImpl v179;
    private @Nullable Minecraft1710PlatformImpl v1710;
    private @Nullable Minecraft180PlatformImpl v180;
    private @Nullable Minecraft181PlatformImpl v181;
    private @Nullable Minecraft182PlatformImpl v182;
    private @Nullable Minecraft184PlatformImpl v184;
    private @Nullable Minecraft185PlatformImpl v185;
    private @Nullable Minecraft186PlatformImpl v186;
    private @Nullable Minecraft188PlatformImpl v188;
    private @Nullable Minecraft189PlatformImpl v189;
    private @Nullable Minecraft190PlatformImpl v190;
    private @Nullable Minecraft191PlatformImpl v191;
    private @Nullable Minecraft193PlatformImpl v193;
    private @Nullable Minecraft1100PlatformImpl v1100;
    private @Nullable Minecraft1101PlatformImpl v1101;
    private @Nullable Minecraft1102PlatformImpl v1102;
    private @Nullable Minecraft1110PlatformImpl v1110;
    private @Nullable Minecraft1111PlatformImpl v1111;
    private @Nullable Minecraft1120PlatformImpl v1120;
    private @Nullable Minecraft1121PlatformImpl v1121;
    private @Nullable Minecraft1122PlatformImpl v1122;
    private @Nullable Minecraft1130PlatformImpl v1130;
    private @Nullable Minecraft1131PlatformImpl v1131;
    private @Nullable Minecraft1140PlatformImpl v1140;
    private @Nullable Minecraft1141PlatformImpl v1141;
    private @Nullable Minecraft1142PlatformImpl v1142;
    private @Nullable Minecraft1143PlatformImpl v1143;
    private @Nullable Minecraft1144PlatformImpl v1144;
    private @Nullable Minecraft1150PlatformImpl v1150;
    private @Nullable Minecraft1152PlatformImpl v1152;
    private @Nullable Minecraft1160PlatformImpl v1160;
    private @Nullable Minecraft1162PlatformImpl v1162;
    private @Nullable Minecraft1164PlatformImpl v1164;
    private @Nullable Minecraft1170PlatformImpl v1170;
    private @Nullable Minecraft1171PlatformImpl v1171;
    private @Nullable Minecraft1180PlatformImpl v1180;
    private @Nullable Minecraft1181PlatformImpl v1181;
    private @Nullable Minecraft1182PlatformImpl v1182;
    private @Nullable Minecraft1190PlatformImpl v1190;
    private @Nullable Minecraft1191PlatformImpl v1191;
    private @Nullable Minecraft1192PlatformImpl v1192;
    private @Nullable Minecraft1193PlatformImpl v1193;
    private @Nullable Minecraft1194PlatformImpl v1194;
    private @Nullable Minecraft1200PlatformImpl v1200;
    private @Nullable Minecraft1201PlatformImpl v1201;
    private @Nullable Minecraft1202PlatformImpl v1202;
    private @Nullable Minecraft1203PlatformImpl v1203;
    private @Nullable Minecraft1205PlatformImpl v1205;
    private @Nullable Minecraft1210PlatformImpl v1210;
    private @Nullable Minecraft1211PlatformImpl v1211;
    private @Nullable Minecraft1212PlatformImpl v1212;
    private @Nullable Minecraft1213PlatformImpl v1213;
    private @Nullable Minecraft1214PlatformImpl v1214;
    private @Nullable Minecraft1215PlatformImpl v1215;
    private @Nullable Minecraft1216PlatformImpl v1216;
    private @Nullable Minecraft1217PlatformImpl v1217;
    private @Nullable Minecraft1219PlatformImpl v1219;
    private @Nullable Minecraft12111PlatformImpl v12111;
    private @Nullable Minecraft2610PlatformImpl v2610;
    private @Nullable Minecraft2612PlatformImpl v2612;
    private @Nullable Minecraft2620PlatformImpl v2620;
    private @Nullable Minecraft2630PlatformImpl v2630;
    private @Nullable Minecraft2640PlatformImpl v2640;
    private @Nullable Minecraft2641PlatformImpl v2641;

    protected MinecraftPlatformImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = Objects.requireNonNull(nexo, "nexo");
    }

    @Override
    public @NotNull Nexo nexo() {
        return this.nexo;
    }

    @Override
    public @NotNull Minecraft100Platform v100() {
        if (this.v100 == null) {
            this.v100 = new Minecraft100PlatformImpl(this.nexo, this);
        }
        return this.v100;
    }

    @Override
    public @NotNull Minecraft110Platform v110() {
        if (this.v110 == null) {
            this.v110 = new Minecraft110PlatformImpl(this.nexo, this);
        }
        return this.v110;
    }

    @Override
    public @NotNull Minecraft121Platform v121() {
        if (this.v121 == null) {
            this.v121 = new Minecraft121PlatformImpl(this.nexo, this);
        }
        return this.v121;
    }

    @Override
    public @NotNull Minecraft124Platform v124() {
        if (this.v124 == null) {
            this.v124 = new Minecraft124PlatformImpl(this.nexo, this);
        }
        return this.v124;
    }

    @Override
    public @NotNull Minecraft125Platform v125() {
        if (this.v125 == null) {
            this.v125 = new Minecraft125PlatformImpl(this.nexo, this);
        }
        return this.v125;
    }

    @Override
    public @NotNull Minecraft131Platform v131() {
        if (this.v131 == null) {
            this.v131 = new Minecraft131PlatformImpl(this.nexo, this);
        }
        return this.v131;
    }

    @Override
    public @NotNull Minecraft132Platform v132() {
        if (this.v132 == null) {
            this.v132 = new Minecraft132PlatformImpl(this.nexo, this);
        }
        return this.v132;
    }

    @Override
    public @NotNull Minecraft142Platform v142() {
        if (this.v142 == null) {
            this.v142 = new Minecraft142PlatformImpl(this.nexo, this);
        }
        return this.v142;
    }

    @Override
    public @NotNull Minecraft144Platform v144() {
        if (this.v144 == null) {
            this.v144 = new Minecraft144PlatformImpl(this.nexo, this);
        }
        return this.v144;
    }

    @Override
    public @NotNull Minecraft146Platform v146() {
        if (this.v146 == null) {
            this.v146 = new Minecraft146PlatformImpl(this.nexo, this);
        }
        return this.v146;
    }

    @Override
    public @NotNull Minecraft150Platform v150() {
        if (this.v150 == null) {
            this.v150 = new Minecraft150PlatformImpl(this.nexo, this);
        }
        return this.v150;
    }

    @Override
    public @NotNull Minecraft151Platform v151() {
        if (this.v151 == null) {
            this.v151 = new Minecraft151PlatformImpl(this.nexo, this);
        }
        return this.v151;
    }

    @Override
    public @NotNull Minecraft152Platform v152() {
        if (this.v152 == null) {
            this.v152 = new Minecraft152PlatformImpl(this.nexo, this);
        }
        return this.v152;
    }

    @Override
    public @NotNull Minecraft161Platform v161() {
        if (this.v161 == null) {
            this.v161 = new Minecraft161PlatformImpl(this.nexo, this);
        }
        return this.v161;
    }

    @Override
    public @NotNull Minecraft162Platform v162() {
        if (this.v162 == null) {
            this.v162 = new Minecraft162PlatformImpl(this.nexo, this);
        }
        return this.v162;
    }

    @Override
    public @NotNull Minecraft164Platform v164() {
        if (this.v164 == null) {
            this.v164 = new Minecraft164PlatformImpl(this.nexo, this);
        }
        return this.v164;
    }

    @Override
    public @NotNull Minecraft172Platform v172() {
        if (this.v172 == null) {
            this.v172 = new Minecraft172PlatformImpl(this.nexo, this);
        }
        return this.v172;
    }

    @Override
    public @NotNull Minecraft174Platform v174() {
        if (this.v174 == null) {
            this.v174 = new Minecraft174PlatformImpl(this.nexo, this);
        }
        return this.v174;
    }

    @Override
    public @NotNull Minecraft175Platform v175() {
        if (this.v175 == null) {
            this.v175 = new Minecraft175PlatformImpl(this.nexo, this);
        }
        return this.v175;
    }

    @Override
    public @NotNull Minecraft176Platform v176() {
        if (this.v176 == null) {
            this.v176 = new Minecraft176PlatformImpl(this.nexo, this);
        }
        return this.v176;
    }

    @Override
    public @NotNull Minecraft178Platform v178() {
        if (this.v178 == null) {
            this.v178 = new Minecraft178PlatformImpl(this.nexo, this);
        }
        return this.v178;
    }

    @Override
    public @NotNull Minecraft179Platform v179() {
        if (this.v179 == null) {
            this.v179 = new Minecraft179PlatformImpl(this.nexo, this);
        }
        return this.v179;
    }

    @Override
    public @NotNull Minecraft1710Platform v1710() {
        if (this.v1710 == null) {
            this.v1710 = new Minecraft1710PlatformImpl(this.nexo, this);
        }
        return this.v1710;
    }

    @Override
    public @NotNull Minecraft180Platform v180() {
        if (this.v180 == null) {
            this.v180 = new Minecraft180PlatformImpl(this.nexo, this);
        }
        return this.v180;
    }

    @Override
    public @NotNull Minecraft181Platform v181() {
        if (this.v181 == null) {
            this.v181 = new Minecraft181PlatformImpl(this.nexo, this);
        }
        return this.v181;
    }

    @Override
    public @NotNull Minecraft182Platform v182() {
        if (this.v182 == null) {
            this.v182 = new Minecraft182PlatformImpl(this.nexo, this);
        }
        return this.v182;
    }

    @Override
    public @NotNull Minecraft184Platform v184() {
        if (this.v184 == null) {
            this.v184 = new Minecraft184PlatformImpl(this.nexo, this);
        }
        return this.v184;
    }

    @Override
    public @NotNull Minecraft185Platform v185() {
        if (this.v185 == null) {
            this.v185 = new Minecraft185PlatformImpl(this.nexo, this);
        }
        return this.v185;
    }

    @Override
    public @NotNull Minecraft186Platform v186() {
        if (this.v186 == null) {
            this.v186 = new Minecraft186PlatformImpl(this.nexo, this);
        }
        return this.v186;
    }

    @Override
    public @NotNull Minecraft188Platform v188() {
        if (this.v188 == null) {
            this.v188 = new Minecraft188PlatformImpl(this.nexo, this);
        }
        return this.v188;
    }

    @Override
    public @NotNull Minecraft189Platform v189() {
        if (this.v189 == null) {
            this.v189 = new Minecraft189PlatformImpl(this.nexo, this);
        }
        return this.v189;
    }

    @Override
    public @NotNull Minecraft190Platform v190() {
        if (this.v190 == null) {
            this.v190 = new Minecraft190PlatformImpl(this.nexo, this);
        }
        return this.v190;
    }

    @Override
    public @NotNull Minecraft191Platform v191() {
        if (this.v191 == null) {
            this.v191 = new Minecraft191PlatformImpl(this.nexo, this);
        }
        return this.v191;
    }

    @Override
    public @NotNull Minecraft193Platform v193() {
        if (this.v193 == null) {
            this.v193 = new Minecraft193PlatformImpl(this.nexo, this);
        }
        return this.v193;
    }

    @Override
    public @NotNull Minecraft1100Platform v1100() {
        if (this.v1100 == null) {
            this.v1100 = new Minecraft1100PlatformImpl(this.nexo, this);
        }
        return this.v1100;
    }

    @Override
    public @NotNull Minecraft1101Platform v1101() {
        if (this.v1101 == null) {
            this.v1101 = new Minecraft1101PlatformImpl(this.nexo, this);
        }
        return this.v1101;
    }

    @Override
    public @NotNull Minecraft1102Platform v1102() {
        if (this.v1102 == null) {
            this.v1102 = new Minecraft1102PlatformImpl(this.nexo, this);
        }
        return this.v1102;
    }

    @Override
    public @NotNull Minecraft1110Platform v1110() {
        if (this.v1110 == null) {
            this.v1110 = new Minecraft1110PlatformImpl(this.nexo, this);
        }
        return this.v1110;
    }

    @Override
    public @NotNull Minecraft1111Platform v1111() {
        if (this.v1111 == null) {
            this.v1111 = new Minecraft1111PlatformImpl(this.nexo, this);
        }
        return this.v1111;
    }

    @Override
    public @NotNull Minecraft1120Platform v1120() {
        if (this.v1120 == null) {
            this.v1120 = new Minecraft1120PlatformImpl(this.nexo, this);
        }
        return this.v1120;
    }

    @Override
    public @NotNull Minecraft1121Platform v1121() {
        if (this.v1121 == null) {
            this.v1121 = new Minecraft1121PlatformImpl(this.nexo, this);
        }
        return this.v1121;
    }

    @Override
    public @NotNull Minecraft1122Platform v1122() {
        if (this.v1122 == null) {
            this.v1122 = new Minecraft1122PlatformImpl(this.nexo, this);
        }
        return this.v1122;
    }

    @Override
    public @NotNull Minecraft1130Platform v1130() {
        if (this.v1130 == null) {
            this.v1130 = new Minecraft1130PlatformImpl(this.nexo, this);
        }
        return this.v1130;
    }

    @Override
    public @NotNull Minecraft1131Platform v1131() {
        if (this.v1131 == null) {
            this.v1131 = new Minecraft1131PlatformImpl(this.nexo, this);
        }
        return this.v1131;
    }

    @Override
    public @NotNull Minecraft1140Platform v1140() {
        if (this.v1140 == null) {
            this.v1140 = new Minecraft1140PlatformImpl(this.nexo, this);
        }
        return this.v1140;
    }

    @Override
    public @NotNull Minecraft1141Platform v1141() {
        if (this.v1141 == null) {
            this.v1141 = new Minecraft1141PlatformImpl(this.nexo, this);
        }
        return this.v1141;
    }

    @Override
    public @NotNull Minecraft1142Platform v1142() {
        if (this.v1142 == null) {
            this.v1142 = new Minecraft1142PlatformImpl(this.nexo, this);
        }
        return this.v1142;
    }

    @Override
    public @NotNull Minecraft1143Platform v1143() {
        if (this.v1143 == null) {
            this.v1143 = new Minecraft1143PlatformImpl(this.nexo, this);
        }
        return this.v1143;
    }

    @Override
    public @NotNull Minecraft1144Platform v1144() {
        if (this.v1144 == null) {
            this.v1144 = new Minecraft1144PlatformImpl(this.nexo, this);
        }
        return this.v1144;
    }

    @Override
    public @NotNull Minecraft1150Platform v1150() {
        if (this.v1150 == null) {
            this.v1150 = new Minecraft1150PlatformImpl(this.nexo, this);
        }
        return this.v1150;
    }

    @Override
    public @NotNull Minecraft1152Platform v1152() {
        if (this.v1152 == null) {
            this.v1152 = new Minecraft1152PlatformImpl(this.nexo, this);
        }
        return this.v1152;
    }

    @Override
    public @NotNull Minecraft1160Platform v1160() {
        if (this.v1160 == null) {
            this.v1160 = new Minecraft1160PlatformImpl(this.nexo, this);
        }
        return this.v1160;
    }

    @Override
    public @NotNull Minecraft1162Platform v1162() {
        if (this.v1162 == null) {
            this.v1162 = new Minecraft1162PlatformImpl(this.nexo, this);
        }
        return this.v1162;
    }

    @Override
    public @NotNull Minecraft1164Platform v1164() {
        if (this.v1164 == null) {
            this.v1164 = new Minecraft1164PlatformImpl(this.nexo, this);
        }
        return this.v1164;
    }

    @Override
    public @NotNull Minecraft1170Platform v1170() {
        if (this.v1170 == null) {
            this.v1170 = new Minecraft1170PlatformImpl(this.nexo, this);
        }
        return this.v1170;
    }

    @Override
    public @NotNull Minecraft1171Platform v1171() {
        if (this.v1171 == null) {
            this.v1171 = new Minecraft1171PlatformImpl(this.nexo, this);
        }
        return this.v1171;
    }

    @Override
    public @NotNull Minecraft1180Platform v1180() {
        if (this.v1180 == null) {
            this.v1180 = new Minecraft1180PlatformImpl(this.nexo, this);
        }
        return this.v1180;
    }

    @Override
    public @NotNull Minecraft1181Platform v1181() {
        if (this.v1181 == null) {
            this.v1181 = new Minecraft1181PlatformImpl(this.nexo, this);
        }
        return this.v1181;
    }

    @Override
    public @NotNull Minecraft1182Platform v1182() {
        if (this.v1182 == null) {
            this.v1182 = new Minecraft1182PlatformImpl(this.nexo, this);
        }
        return this.v1182;
    }

    @Override
    public @NotNull Minecraft1190Platform v1190() {
        if (this.v1190 == null) {
            this.v1190 = new Minecraft1190PlatformImpl(this.nexo, this);
        }
        return this.v1190;
    }

    @Override
    public @NotNull Minecraft1191Platform v1191() {
        if (this.v1191 == null) {
            this.v1191 = new Minecraft1191PlatformImpl(this.nexo, this);
        }
        return this.v1191;
    }

    @Override
    public @NotNull Minecraft1192Platform v1192() {
        if (this.v1192 == null) {
            this.v1192 = new Minecraft1192PlatformImpl(this.nexo, this);
        }
        return this.v1192;
    }

    @Override
    public @NotNull Minecraft1193Platform v1193() {
        if (this.v1193 == null) {
            this.v1193 = new Minecraft1193PlatformImpl(this.nexo, this);
        }
        return this.v1193;
    }

    @Override
    public @NotNull Minecraft1194Platform v1194() {
        if (this.v1194 == null) {
            this.v1194 = new Minecraft1194PlatformImpl(this.nexo, this);
        }
        return this.v1194;
    }

    @Override
    public @NotNull Minecraft1200Platform v1200() {
        if (this.v1200 == null) {
            this.v1200 = new Minecraft1200PlatformImpl(this.nexo, this);
        }
        return this.v1200;
    }

    @Override
    public @NotNull Minecraft1201Platform v1201() {
        if (this.v1201 == null) {
            this.v1201 = new Minecraft1201PlatformImpl(this.nexo, this);
        }
        return this.v1201;
    }

    @Override
    public @NotNull Minecraft1202Platform v1202() {
        if (this.v1202 == null) {
            this.v1202 = new Minecraft1202PlatformImpl(this.nexo, this);
        }
        return this.v1202;
    }

    @Override
    public @NotNull Minecraft1203Platform v1203() {
        if (this.v1203 == null) {
            this.v1203 = new Minecraft1203PlatformImpl(this.nexo, this);
        }
        return this.v1203;
    }

    @Override
    public @NotNull Minecraft1205Platform v1205() {
        if (this.v1205 == null) {
            this.v1205 = new Minecraft1205PlatformImpl(this.nexo, this);
        }
        return this.v1205;
    }

    @Override
    public @NotNull Minecraft1210Platform v1210() {
        if (this.v1210 == null) {
            this.v1210 = new Minecraft1210PlatformImpl(this.nexo, this);
        }
        return this.v1210;
    }

    @Override
    public @NotNull Minecraft1211Platform v1211() {
        if (this.v1211 == null) {
            this.v1211 = new Minecraft1211PlatformImpl(this.nexo, this);
        }
        return this.v1211;
    }

    @Override
    public @NotNull Minecraft1212Platform v1212() {
        if (this.v1212 == null) {
            this.v1212 = new Minecraft1212PlatformImpl(this.nexo, this);
        }
        return this.v1212;
    }

    @Override
    public @NotNull Minecraft1213Platform v1213() {
        if (this.v1213 == null) {
            this.v1213 = new Minecraft1213PlatformImpl(this.nexo, this);
        }
        return this.v1213;
    }

    @Override
    public @NotNull Minecraft1214Platform v1214() {
        if (this.v1214 == null) {
            this.v1214 = new Minecraft1214PlatformImpl(this.nexo, this);
        }
        return this.v1214;
    }

    @Override
    public @NotNull Minecraft1215Platform v1215() {
        if (this.v1215 == null) {
            this.v1215 = new Minecraft1215PlatformImpl(this.nexo, this);
        }
        return this.v1215;
    }

    @Override
    public @NotNull Minecraft1216Platform v1216() {
        if (this.v1216 == null) {
            this.v1216 = new Minecraft1216PlatformImpl(this.nexo, this);
        }
        return this.v1216;
    }

    @Override
    public @NotNull Minecraft1217Platform v1217() {
        if (this.v1217 == null) {
            this.v1217 = new Minecraft1217PlatformImpl(this.nexo, this);
        }
        return this.v1217;
    }

    @Override
    public @NotNull Minecraft1219Platform v1219() {
        if (this.v1219 == null) {
            this.v1219 = new Minecraft1219PlatformImpl(this.nexo, this);
        }
        return this.v1219;
    }

    @Override
    public @NotNull Minecraft12111Platform v12111() {
        if (this.v12111 == null) {
            this.v12111 = new Minecraft12111PlatformImpl(this.nexo, this);
        }
        return this.v12111;
    }

    @Override
    public @NotNull Minecraft2610Platform v2610() {
        if (this.v2610 == null) {
            this.v2610 = new Minecraft2610PlatformImpl(this.nexo, this);
        }
        return this.v2610;
    }

    @Override
    public @NotNull Minecraft2612Platform v2612() {
        if (this.v2612 == null) {
            this.v2612 = new Minecraft2612PlatformImpl(this.nexo, this);
        }
        return this.v2612;
    }

    @Override
    public @NotNull Minecraft2620Platform v2620() {
        if (this.v2620 == null) {
            this.v2620 = new Minecraft2620PlatformImpl(this.nexo, this);
        }
        return this.v2620;
    }

    @Override
    public @NotNull Minecraft2630Platform v2630() {
        if (this.v2630 == null) {
            this.v2630 = new Minecraft2630PlatformImpl(this.nexo, this);
        }
        return this.v2630;
    }

    @Override
    public @NotNull Minecraft2640Platform v2640() {
        if (this.v2640 == null) {
            this.v2640 = new Minecraft2640PlatformImpl(this.nexo, this);
        }
        return this.v2640;
    }

    @Override
    public @NotNull Minecraft2641Platform v2641() {
        if (this.v2641 == null) {
            this.v2641 = new Minecraft2641PlatformImpl(this.nexo, this);
        }
        return this.v2641;
    }

    @Override
    public @NotNull String id() {
        return "minecraft";
    }

    @Override
    public @NotNull String name() {
        return "Minecraft";
    }

    @Override
    public @NotNull String version() {
        return SharedConstants.getCurrentVersion().getName();
    }

    @Override
    public @NotNull String toString() {
        return name() + " " + version() + " (" + loader() + " " + loaderVersion() + ")";
    }

}
