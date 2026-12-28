package dev.lucaargolo.nexo.platform.minecraft.resource.language;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.language.MinecraftLanguages;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.LanguageResource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftLanguagesImpl implements MinecraftLanguages {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftLanguagesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable LanguageResource afZa() {
        return get("lang/af_za.json");
    }

    @Override
    public @Nullable LanguageResource arSa() {
        return get("lang/ar_sa.json");
    }

    @Override
    public @Nullable LanguageResource astEs() {
        return get("lang/ast_es.json");
    }

    @Override
    public @Nullable LanguageResource azAz() {
        return get("lang/az_az.json");
    }

    @Override
    public @Nullable LanguageResource baRu() {
        return get("lang/ba_ru.json");
    }

    @Override
    public @Nullable LanguageResource bar() {
        return get("lang/bar.json");
    }

    @Override
    public @Nullable LanguageResource beBy() {
        return get("lang/be_by.json");
    }

    @Override
    public @Nullable LanguageResource beLatn() {
        return get("lang/be_latn.json");
    }

    @Override
    public @Nullable LanguageResource bgBg() {
        return get("lang/bg_bg.json");
    }

    @Override
    public @Nullable LanguageResource brFr() {
        return get("lang/br_fr.json");
    }

    @Override
    public @Nullable LanguageResource brb() {
        return get("lang/brb.json");
    }

    @Override
    public @Nullable LanguageResource bsBa() {
        return get("lang/bs_ba.json");
    }

    @Override
    public @Nullable LanguageResource caEs() {
        return get("lang/ca_es.json");
    }

    @Override
    public @Nullable LanguageResource cbkZam() {
        return get("lang/cbk_zam.json");
    }

    @Override
    public @Nullable LanguageResource csCz() {
        return get("lang/cs_cz.json");
    }

    @Override
    public @Nullable LanguageResource cvCu() {
        return get("lang/cv_cu.json");
    }

    @Override
    public @Nullable LanguageResource cyGb() {
        return get("lang/cy_gb.json");
    }

    @Override
    public @Nullable LanguageResource daDk() {
        return get("lang/da_dk.json");
    }

    @Override
    public @Nullable LanguageResource deAt() {
        return get("lang/de_at.json");
    }

    @Override
    public @Nullable LanguageResource deCh() {
        return get("lang/de_ch.json");
    }

    @Override
    public @Nullable LanguageResource deDe() {
        return get("lang/de_de.json");
    }

    @Override
    public @Nullable LanguageResource elGr() {
        return get("lang/el_gr.json");
    }

    @Override
    public @Nullable LanguageResource enAu() {
        return get("lang/en_au.json");
    }

    @Override
    public @Nullable LanguageResource enCa() {
        return get("lang/en_ca.json");
    }

    @Override
    public @Nullable LanguageResource enGb() {
        return get("lang/en_gb.json");
    }

    @Override
    public @Nullable LanguageResource enNz() {
        return get("lang/en_nz.json");
    }

    @Override
    public @Nullable LanguageResource enPt() {
        return get("lang/en_pt.json");
    }

    @Override
    public @Nullable LanguageResource enUd() {
        return get("lang/en_ud.json");
    }

    @Override
    public @Nullable LanguageResource enUs() {
        return get("lang/en_us.json");
    }

    @Override
    public @Nullable LanguageResource enp() {
        return get("lang/enp.json");
    }

    @Override
    public @Nullable LanguageResource enws() {
        return get("lang/enws.json");
    }

    @Override
    public @Nullable LanguageResource eoUy() {
        return get("lang/eo_uy.json");
    }

    @Override
    public @Nullable LanguageResource esAr() {
        return get("lang/es_ar.json");
    }

    @Override
    public @Nullable LanguageResource esCl() {
        return get("lang/es_cl.json");
    }

    @Override
    public @Nullable LanguageResource esEc() {
        return get("lang/es_ec.json");
    }

    @Override
    public @Nullable LanguageResource esEs() {
        return get("lang/es_es.json");
    }

    @Override
    public @Nullable LanguageResource esMx() {
        return get("lang/es_mx.json");
    }

    @Override
    public @Nullable LanguageResource esUy() {
        return get("lang/es_uy.json");
    }

    @Override
    public @Nullable LanguageResource esVe() {
        return get("lang/es_ve.json");
    }

    @Override
    public @Nullable LanguageResource esan() {
        return get("lang/esan.json");
    }

    @Override
    public @Nullable LanguageResource etEe() {
        return get("lang/et_ee.json");
    }

    @Override
    public @Nullable LanguageResource euEs() {
        return get("lang/eu_es.json");
    }

    @Override
    public @Nullable LanguageResource faIr() {
        return get("lang/fa_ir.json");
    }

    @Override
    public @Nullable LanguageResource fiFi() {
        return get("lang/fi_fi.json");
    }

    @Override
    public @Nullable LanguageResource filPh() {
        return get("lang/fil_ph.json");
    }

    @Override
    public @Nullable LanguageResource foFo() {
        return get("lang/fo_fo.json");
    }

    @Override
    public @Nullable LanguageResource frCa() {
        return get("lang/fr_ca.json");
    }

    @Override
    public @Nullable LanguageResource frCh() {
        return get("lang/fr_ch.json");
    }

    @Override
    public @Nullable LanguageResource frFr() {
        return get("lang/fr_fr.json");
    }

    @Override
    public @Nullable LanguageResource fraDe() {
        return get("lang/fra_de.json");
    }

    @Override
    public @Nullable LanguageResource furIt() {
        return get("lang/fur_it.json");
    }

    @Override
    public @Nullable LanguageResource fyNl() {
        return get("lang/fy_nl.json");
    }

    @Override
    public @Nullable LanguageResource gaIe() {
        return get("lang/ga_ie.json");
    }

    @Override
    public @Nullable LanguageResource gdGb() {
        return get("lang/gd_gb.json");
    }

    @Override
    public @Nullable LanguageResource glEs() {
        return get("lang/gl_es.json");
    }

    @Override
    public @Nullable LanguageResource goFr() {
        return get("lang/go_fr.json");
    }

    @Override
    public @Nullable LanguageResource gotDe() {
        return get("lang/got_de.json");
    }

    @Override
    public @Nullable LanguageResource halUa() {
        return get("lang/hal_ua.json");
    }

    @Override
    public @Nullable LanguageResource hawUs() {
        return get("lang/haw_us.json");
    }

    @Override
    public @Nullable LanguageResource heIl() {
        return get("lang/he_il.json");
    }

    @Override
    public @Nullable LanguageResource hiIn() {
        return get("lang/hi_in.json");
    }

    @Override
    public @Nullable LanguageResource hnNo() {
        return get("lang/hn_no.json");
    }

    @Override
    public @Nullable LanguageResource hrHr() {
        return get("lang/hr_hr.json");
    }

    @Override
    public @Nullable LanguageResource huHu() {
        return get("lang/hu_hu.json");
    }

    @Override
    public @Nullable LanguageResource hyAm() {
        return get("lang/hy_am.json");
    }

    @Override
    public @Nullable LanguageResource idId() {
        return get("lang/id_id.json");
    }

    @Override
    public @Nullable LanguageResource igNg() {
        return get("lang/ig_ng.json");
    }

    @Override
    public @Nullable LanguageResource ioEn() {
        return get("lang/io_en.json");
    }

    @Override
    public @Nullable LanguageResource isIs() {
        return get("lang/is_is.json");
    }

    @Override
    public @Nullable LanguageResource isv() {
        return get("lang/isv.json");
    }

    @Override
    public @Nullable LanguageResource itIt() {
        return get("lang/it_it.json");
    }

    @Override
    public @Nullable LanguageResource jaJp() {
        return get("lang/ja_jp.json");
    }

    @Override
    public @Nullable LanguageResource jboEn() {
        return get("lang/jbo_en.json");
    }

    @Override
    public @Nullable LanguageResource jvId() {
        return get("lang/jv_id.json");
    }

    @Override
    public @Nullable LanguageResource kaGe() {
        return get("lang/ka_ge.json");
    }

    @Override
    public @Nullable LanguageResource kkKz() {
        return get("lang/kk_kz.json");
    }

    @Override
    public @Nullable LanguageResource knIn() {
        return get("lang/kn_in.json");
    }

    @Override
    public @Nullable LanguageResource koKr() {
        return get("lang/ko_kr.json");
    }

    @Override
    public @Nullable LanguageResource ksh() {
        return get("lang/ksh.json");
    }

    @Override
    public @Nullable LanguageResource kwGb() {
        return get("lang/kw_gb.json");
    }

    @Override
    public @Nullable LanguageResource kyKg() {
        return get("lang/ky_kg.json");
    }

    @Override
    public @Nullable LanguageResource laLa() {
        return get("lang/la_la.json");
    }

    @Override
    public @Nullable LanguageResource lbLu() {
        return get("lang/lb_lu.json");
    }

    @Override
    public @Nullable LanguageResource liLi() {
        return get("lang/li_li.json");
    }

    @Override
    public @Nullable LanguageResource lmo() {
        return get("lang/lmo.json");
    }

    @Override
    public @Nullable LanguageResource loLa() {
        return get("lang/lo_la.json");
    }

    @Override
    public @Nullable LanguageResource lolUs() {
        return get("lang/lol_us.json");
    }

    @Override
    public @Nullable LanguageResource ltLt() {
        return get("lang/lt_lt.json");
    }

    @Override
    public @Nullable LanguageResource lvLv() {
        return get("lang/lv_lv.json");
    }

    @Override
    public @Nullable LanguageResource lzh() {
        return get("lang/lzh.json");
    }

    @Override
    public @Nullable LanguageResource mkMk() {
        return get("lang/mk_mk.json");
    }

    @Override
    public @Nullable LanguageResource mnMn() {
        return get("lang/mn_mn.json");
    }

    @Override
    public @Nullable LanguageResource msMy() {
        return get("lang/ms_my.json");
    }

    @Override
    public @Nullable LanguageResource mtMt() {
        return get("lang/mt_mt.json");
    }

    @Override
    public @Nullable LanguageResource nah() {
        return get("lang/nah.json");
    }

    @Override
    public @Nullable LanguageResource ndsDe() {
        return get("lang/nds_de.json");
    }

    @Override
    public @Nullable LanguageResource nlBe() {
        return get("lang/nl_be.json");
    }

    @Override
    public @Nullable LanguageResource nlNl() {
        return get("lang/nl_nl.json");
    }

    @Override
    public @Nullable LanguageResource nnNo() {
        return get("lang/nn_no.json");
    }

    @Override
    public @Nullable LanguageResource noNo() {
        return get("lang/no_no.json");
    }

    @Override
    public @Nullable LanguageResource ocFr() {
        return get("lang/oc_fr.json");
    }

    @Override
    public @Nullable LanguageResource ovd() {
        return get("lang/ovd.json");
    }

    @Override
    public @Nullable LanguageResource plPl() {
        return get("lang/pl_pl.json");
    }

    @Override
    public @Nullable LanguageResource pls() {
        return get("lang/pls.json");
    }

    @Override
    public @Nullable LanguageResource ptBr() {
        return get("lang/pt_br.json");
    }

    @Override
    public @Nullable LanguageResource ptPt() {
        return get("lang/pt_pt.json");
    }

    @Override
    public @Nullable LanguageResource qcbEs() {
        return get("lang/qcb_es.json");
    }

    @Override
    public @Nullable LanguageResource qid() {
        return get("lang/qid.json");
    }

    @Override
    public @Nullable LanguageResource qyaAa() {
        return get("lang/qya_aa.json");
    }

    @Override
    public @Nullable LanguageResource roRo() {
        return get("lang/ro_ro.json");
    }

    @Override
    public @Nullable LanguageResource rpr() {
        return get("lang/rpr.json");
    }

    @Override
    public @Nullable LanguageResource ruRu() {
        return get("lang/ru_ru.json");
    }

    @Override
    public @Nullable LanguageResource ryUa() {
        return get("lang/ry_ua.json");
    }

    @Override
    public @Nullable LanguageResource sahSah() {
        return get("lang/sah_sah.json");
    }

    @Override
    public @Nullable LanguageResource seNo() {
        return get("lang/se_no.json");
    }

    @Override
    public @Nullable LanguageResource skSk() {
        return get("lang/sk_sk.json");
    }

    @Override
    public @Nullable LanguageResource slSi() {
        return get("lang/sl_si.json");
    }

    @Override
    public @Nullable LanguageResource soSo() {
        return get("lang/so_so.json");
    }

    @Override
    public @Nullable LanguageResource sqAl() {
        return get("lang/sq_al.json");
    }

    @Override
    public @Nullable LanguageResource srCs() {
        return get("lang/sr_cs.json");
    }

    @Override
    public @Nullable LanguageResource srSp() {
        return get("lang/sr_sp.json");
    }

    @Override
    public @Nullable LanguageResource svSe() {
        return get("lang/sv_se.json");
    }

    @Override
    public @Nullable LanguageResource sxu() {
        return get("lang/sxu.json");
    }

    @Override
    public @Nullable LanguageResource szl() {
        return get("lang/szl.json");
    }

    @Override
    public @Nullable LanguageResource taIn() {
        return get("lang/ta_in.json");
    }

    @Override
    public @Nullable LanguageResource thTh() {
        return get("lang/th_th.json");
    }

    @Override
    public @Nullable LanguageResource tlPh() {
        return get("lang/tl_ph.json");
    }

    @Override
    public @Nullable LanguageResource tlhAa() {
        return get("lang/tlh_aa.json");
    }

    @Override
    public @Nullable LanguageResource tok() {
        return get("lang/tok.json");
    }

    @Override
    public @Nullable LanguageResource trTr() {
        return get("lang/tr_tr.json");
    }

    @Override
    public @Nullable LanguageResource ttRu() {
        return get("lang/tt_ru.json");
    }

    @Override
    public @Nullable LanguageResource tzoMx() {
        return get("lang/tzo_mx.json");
    }

    @Override
    public @Nullable LanguageResource ukUa() {
        return get("lang/uk_ua.json");
    }

    @Override
    public @Nullable LanguageResource uzUz() {
        return get("lang/uz_uz.json");
    }

    @Override
    public @Nullable LanguageResource valEs() {
        return get("lang/val_es.json");
    }

    @Override
    public @Nullable LanguageResource vecIt() {
        return get("lang/vec_it.json");
    }

    @Override
    public @Nullable LanguageResource viVn() {
        return get("lang/vi_vn.json");
    }

    @Override
    public @Nullable LanguageResource vpVl() {
        return get("lang/vp_vl.json");
    }

    @Override
    public @Nullable LanguageResource vro() {
        return get("lang/vro.json");
    }

    @Override
    public @Nullable LanguageResource yiDe() {
        return get("lang/yi_de.json");
    }

    @Override
    public @Nullable LanguageResource yoNg() {
        return get("lang/yo_ng.json");
    }

    @Override
    public @Nullable LanguageResource zhCn() {
        return get("lang/zh_cn.json");
    }

    @Override
    public @Nullable LanguageResource zhHk() {
        return get("lang/zh_hk.json");
    }

    @Override
    public @Nullable LanguageResource zhTw() {
        return get("lang/zh_tw.json");
    }

    @Override
    public @Nullable LanguageResource zlmArab() {
        return get("lang/zlm_arab.json");
    }

    private @Nullable LanguageResource get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.LANGUAGE, Location.of("minecraft", path));
    }

}
