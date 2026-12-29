package dev.lucaargolo.nexo.platform.minecraft.resource.language;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.language.MinecraftLanguages;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftLanguagesImpl implements MinecraftLanguages {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftLanguagesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable Resource<Language> afZa() {
        return get("lang/af_za.json");
    }

    @Override
    public @Nullable Resource<Language> arSa() {
        return get("lang/ar_sa.json");
    }

    @Override
    public @Nullable Resource<Language> astEs() {
        return get("lang/ast_es.json");
    }

    @Override
    public @Nullable Resource<Language> azAz() {
        return get("lang/az_az.json");
    }

    @Override
    public @Nullable Resource<Language> baRu() {
        return get("lang/ba_ru.json");
    }

    @Override
    public @Nullable Resource<Language> bar() {
        return get("lang/bar.json");
    }

    @Override
    public @Nullable Resource<Language> beBy() {
        return get("lang/be_by.json");
    }

    @Override
    public @Nullable Resource<Language> beLatn() {
        return get("lang/be_latn.json");
    }

    @Override
    public @Nullable Resource<Language> bgBg() {
        return get("lang/bg_bg.json");
    }

    @Override
    public @Nullable Resource<Language> brFr() {
        return get("lang/br_fr.json");
    }

    @Override
    public @Nullable Resource<Language> brb() {
        return get("lang/brb.json");
    }

    @Override
    public @Nullable Resource<Language> bsBa() {
        return get("lang/bs_ba.json");
    }

    @Override
    public @Nullable Resource<Language> caEs() {
        return get("lang/ca_es.json");
    }

    @Override
    public @Nullable Resource<Language> cbkZam() {
        return get("lang/cbk_zam.json");
    }

    @Override
    public @Nullable Resource<Language> csCz() {
        return get("lang/cs_cz.json");
    }

    @Override
    public @Nullable Resource<Language> cvCu() {
        return get("lang/cv_cu.json");
    }

    @Override
    public @Nullable Resource<Language> cyGb() {
        return get("lang/cy_gb.json");
    }

    @Override
    public @Nullable Resource<Language> daDk() {
        return get("lang/da_dk.json");
    }

    @Override
    public @Nullable Resource<Language> deAt() {
        return get("lang/de_at.json");
    }

    @Override
    public @Nullable Resource<Language> deCh() {
        return get("lang/de_ch.json");
    }

    @Override
    public @Nullable Resource<Language> deDe() {
        return get("lang/de_de.json");
    }

    @Override
    public @Nullable Resource<Language> elGr() {
        return get("lang/el_gr.json");
    }

    @Override
    public @Nullable Resource<Language> enAu() {
        return get("lang/en_au.json");
    }

    @Override
    public @Nullable Resource<Language> enCa() {
        return get("lang/en_ca.json");
    }

    @Override
    public @Nullable Resource<Language> enGb() {
        return get("lang/en_gb.json");
    }

    @Override
    public @Nullable Resource<Language> enNz() {
        return get("lang/en_nz.json");
    }

    @Override
    public @Nullable Resource<Language> enPt() {
        return get("lang/en_pt.json");
    }

    @Override
    public @Nullable Resource<Language> enUd() {
        return get("lang/en_ud.json");
    }

    @Override
    public @Nullable Resource<Language> enUs() {
        return get("lang/en_us.json");
    }

    @Override
    public @Nullable Resource<Language> enp() {
        return get("lang/enp.json");
    }

    @Override
    public @Nullable Resource<Language> enws() {
        return get("lang/enws.json");
    }

    @Override
    public @Nullable Resource<Language> eoUy() {
        return get("lang/eo_uy.json");
    }

    @Override
    public @Nullable Resource<Language> esAr() {
        return get("lang/es_ar.json");
    }

    @Override
    public @Nullable Resource<Language> esCl() {
        return get("lang/es_cl.json");
    }

    @Override
    public @Nullable Resource<Language> esEc() {
        return get("lang/es_ec.json");
    }

    @Override
    public @Nullable Resource<Language> esEs() {
        return get("lang/es_es.json");
    }

    @Override
    public @Nullable Resource<Language> esMx() {
        return get("lang/es_mx.json");
    }

    @Override
    public @Nullable Resource<Language> esUy() {
        return get("lang/es_uy.json");
    }

    @Override
    public @Nullable Resource<Language> esVe() {
        return get("lang/es_ve.json");
    }

    @Override
    public @Nullable Resource<Language> esan() {
        return get("lang/esan.json");
    }

    @Override
    public @Nullable Resource<Language> etEe() {
        return get("lang/et_ee.json");
    }

    @Override
    public @Nullable Resource<Language> euEs() {
        return get("lang/eu_es.json");
    }

    @Override
    public @Nullable Resource<Language> faIr() {
        return get("lang/fa_ir.json");
    }

    @Override
    public @Nullable Resource<Language> fiFi() {
        return get("lang/fi_fi.json");
    }

    @Override
    public @Nullable Resource<Language> filPh() {
        return get("lang/fil_ph.json");
    }

    @Override
    public @Nullable Resource<Language> foFo() {
        return get("lang/fo_fo.json");
    }

    @Override
    public @Nullable Resource<Language> frCa() {
        return get("lang/fr_ca.json");
    }

    @Override
    public @Nullable Resource<Language> frCh() {
        return get("lang/fr_ch.json");
    }

    @Override
    public @Nullable Resource<Language> frFr() {
        return get("lang/fr_fr.json");
    }

    @Override
    public @Nullable Resource<Language> fraDe() {
        return get("lang/fra_de.json");
    }

    @Override
    public @Nullable Resource<Language> furIt() {
        return get("lang/fur_it.json");
    }

    @Override
    public @Nullable Resource<Language> fyNl() {
        return get("lang/fy_nl.json");
    }

    @Override
    public @Nullable Resource<Language> gaIe() {
        return get("lang/ga_ie.json");
    }

    @Override
    public @Nullable Resource<Language> gdGb() {
        return get("lang/gd_gb.json");
    }

    @Override
    public @Nullable Resource<Language> glEs() {
        return get("lang/gl_es.json");
    }

    @Override
    public @Nullable Resource<Language> goFr() {
        return get("lang/go_fr.json");
    }

    @Override
    public @Nullable Resource<Language> gotDe() {
        return get("lang/got_de.json");
    }

    @Override
    public @Nullable Resource<Language> halUa() {
        return get("lang/hal_ua.json");
    }

    @Override
    public @Nullable Resource<Language> hawUs() {
        return get("lang/haw_us.json");
    }

    @Override
    public @Nullable Resource<Language> heIl() {
        return get("lang/he_il.json");
    }

    @Override
    public @Nullable Resource<Language> hiIn() {
        return get("lang/hi_in.json");
    }

    @Override
    public @Nullable Resource<Language> hnNo() {
        return get("lang/hn_no.json");
    }

    @Override
    public @Nullable Resource<Language> hrHr() {
        return get("lang/hr_hr.json");
    }

    @Override
    public @Nullable Resource<Language> huHu() {
        return get("lang/hu_hu.json");
    }

    @Override
    public @Nullable Resource<Language> hyAm() {
        return get("lang/hy_am.json");
    }

    @Override
    public @Nullable Resource<Language> idId() {
        return get("lang/id_id.json");
    }

    @Override
    public @Nullable Resource<Language> igNg() {
        return get("lang/ig_ng.json");
    }

    @Override
    public @Nullable Resource<Language> ioEn() {
        return get("lang/io_en.json");
    }

    @Override
    public @Nullable Resource<Language> isIs() {
        return get("lang/is_is.json");
    }

    @Override
    public @Nullable Resource<Language> isv() {
        return get("lang/isv.json");
    }

    @Override
    public @Nullable Resource<Language> itIt() {
        return get("lang/it_it.json");
    }

    @Override
    public @Nullable Resource<Language> jaJp() {
        return get("lang/ja_jp.json");
    }

    @Override
    public @Nullable Resource<Language> jboEn() {
        return get("lang/jbo_en.json");
    }

    @Override
    public @Nullable Resource<Language> jvId() {
        return get("lang/jv_id.json");
    }

    @Override
    public @Nullable Resource<Language> kaGe() {
        return get("lang/ka_ge.json");
    }

    @Override
    public @Nullable Resource<Language> kkKz() {
        return get("lang/kk_kz.json");
    }

    @Override
    public @Nullable Resource<Language> knIn() {
        return get("lang/kn_in.json");
    }

    @Override
    public @Nullable Resource<Language> koKr() {
        return get("lang/ko_kr.json");
    }

    @Override
    public @Nullable Resource<Language> ksh() {
        return get("lang/ksh.json");
    }

    @Override
    public @Nullable Resource<Language> kwGb() {
        return get("lang/kw_gb.json");
    }

    @Override
    public @Nullable Resource<Language> kyKg() {
        return get("lang/ky_kg.json");
    }

    @Override
    public @Nullable Resource<Language> laLa() {
        return get("lang/la_la.json");
    }

    @Override
    public @Nullable Resource<Language> lbLu() {
        return get("lang/lb_lu.json");
    }

    @Override
    public @Nullable Resource<Language> liLi() {
        return get("lang/li_li.json");
    }

    @Override
    public @Nullable Resource<Language> lmo() {
        return get("lang/lmo.json");
    }

    @Override
    public @Nullable Resource<Language> loLa() {
        return get("lang/lo_la.json");
    }

    @Override
    public @Nullable Resource<Language> lolUs() {
        return get("lang/lol_us.json");
    }

    @Override
    public @Nullable Resource<Language> ltLt() {
        return get("lang/lt_lt.json");
    }

    @Override
    public @Nullable Resource<Language> lvLv() {
        return get("lang/lv_lv.json");
    }

    @Override
    public @Nullable Resource<Language> lzh() {
        return get("lang/lzh.json");
    }

    @Override
    public @Nullable Resource<Language> mkMk() {
        return get("lang/mk_mk.json");
    }

    @Override
    public @Nullable Resource<Language> mnMn() {
        return get("lang/mn_mn.json");
    }

    @Override
    public @Nullable Resource<Language> msMy() {
        return get("lang/ms_my.json");
    }

    @Override
    public @Nullable Resource<Language> mtMt() {
        return get("lang/mt_mt.json");
    }

    @Override
    public @Nullable Resource<Language> nah() {
        return get("lang/nah.json");
    }

    @Override
    public @Nullable Resource<Language> ndsDe() {
        return get("lang/nds_de.json");
    }

    @Override
    public @Nullable Resource<Language> nlBe() {
        return get("lang/nl_be.json");
    }

    @Override
    public @Nullable Resource<Language> nlNl() {
        return get("lang/nl_nl.json");
    }

    @Override
    public @Nullable Resource<Language> nnNo() {
        return get("lang/nn_no.json");
    }

    @Override
    public @Nullable Resource<Language> noNo() {
        return get("lang/no_no.json");
    }

    @Override
    public @Nullable Resource<Language> ocFr() {
        return get("lang/oc_fr.json");
    }

    @Override
    public @Nullable Resource<Language> ovd() {
        return get("lang/ovd.json");
    }

    @Override
    public @Nullable Resource<Language> plPl() {
        return get("lang/pl_pl.json");
    }

    @Override
    public @Nullable Resource<Language> pls() {
        return get("lang/pls.json");
    }

    @Override
    public @Nullable Resource<Language> ptBr() {
        return get("lang/pt_br.json");
    }

    @Override
    public @Nullable Resource<Language> ptPt() {
        return get("lang/pt_pt.json");
    }

    @Override
    public @Nullable Resource<Language> qcbEs() {
        return get("lang/qcb_es.json");
    }

    @Override
    public @Nullable Resource<Language> qid() {
        return get("lang/qid.json");
    }

    @Override
    public @Nullable Resource<Language> qyaAa() {
        return get("lang/qya_aa.json");
    }

    @Override
    public @Nullable Resource<Language> roRo() {
        return get("lang/ro_ro.json");
    }

    @Override
    public @Nullable Resource<Language> rpr() {
        return get("lang/rpr.json");
    }

    @Override
    public @Nullable Resource<Language> ruRu() {
        return get("lang/ru_ru.json");
    }

    @Override
    public @Nullable Resource<Language> ryUa() {
        return get("lang/ry_ua.json");
    }

    @Override
    public @Nullable Resource<Language> sahSah() {
        return get("lang/sah_sah.json");
    }

    @Override
    public @Nullable Resource<Language> seNo() {
        return get("lang/se_no.json");
    }

    @Override
    public @Nullable Resource<Language> skSk() {
        return get("lang/sk_sk.json");
    }

    @Override
    public @Nullable Resource<Language> slSi() {
        return get("lang/sl_si.json");
    }

    @Override
    public @Nullable Resource<Language> soSo() {
        return get("lang/so_so.json");
    }

    @Override
    public @Nullable Resource<Language> sqAl() {
        return get("lang/sq_al.json");
    }

    @Override
    public @Nullable Resource<Language> srCs() {
        return get("lang/sr_cs.json");
    }

    @Override
    public @Nullable Resource<Language> srSp() {
        return get("lang/sr_sp.json");
    }

    @Override
    public @Nullable Resource<Language> svSe() {
        return get("lang/sv_se.json");
    }

    @Override
    public @Nullable Resource<Language> sxu() {
        return get("lang/sxu.json");
    }

    @Override
    public @Nullable Resource<Language> szl() {
        return get("lang/szl.json");
    }

    @Override
    public @Nullable Resource<Language> taIn() {
        return get("lang/ta_in.json");
    }

    @Override
    public @Nullable Resource<Language> thTh() {
        return get("lang/th_th.json");
    }

    @Override
    public @Nullable Resource<Language> tlPh() {
        return get("lang/tl_ph.json");
    }

    @Override
    public @Nullable Resource<Language> tlhAa() {
        return get("lang/tlh_aa.json");
    }

    @Override
    public @Nullable Resource<Language> tok() {
        return get("lang/tok.json");
    }

    @Override
    public @Nullable Resource<Language> trTr() {
        return get("lang/tr_tr.json");
    }

    @Override
    public @Nullable Resource<Language> ttRu() {
        return get("lang/tt_ru.json");
    }

    @Override
    public @Nullable Resource<Language> tzoMx() {
        return get("lang/tzo_mx.json");
    }

    @Override
    public @Nullable Resource<Language> ukUa() {
        return get("lang/uk_ua.json");
    }

    @Override
    public @Nullable Resource<Language> uzUz() {
        return get("lang/uz_uz.json");
    }

    @Override
    public @Nullable Resource<Language> valEs() {
        return get("lang/val_es.json");
    }

    @Override
    public @Nullable Resource<Language> vecIt() {
        return get("lang/vec_it.json");
    }

    @Override
    public @Nullable Resource<Language> viVn() {
        return get("lang/vi_vn.json");
    }

    @Override
    public @Nullable Resource<Language> vpVl() {
        return get("lang/vp_vl.json");
    }

    @Override
    public @Nullable Resource<Language> vro() {
        return get("lang/vro.json");
    }

    @Override
    public @Nullable Resource<Language> yiDe() {
        return get("lang/yi_de.json");
    }

    @Override
    public @Nullable Resource<Language> yoNg() {
        return get("lang/yo_ng.json");
    }

    @Override
    public @Nullable Resource<Language> zhCn() {
        return get("lang/zh_cn.json");
    }

    @Override
    public @Nullable Resource<Language> zhHk() {
        return get("lang/zh_hk.json");
    }

    @Override
    public @Nullable Resource<Language> zhTw() {
        return get("lang/zh_tw.json");
    }

    @Override
    public @Nullable Resource<Language> zlmArab() {
        return get("lang/zlm_arab.json");
    }

    private @Nullable Resource<Language> get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.LANGUAGE, Location.of("minecraft", path));
    }

}
