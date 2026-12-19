/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.Aw;
import net.badlion.a.Dz;
import net.badlion.a.Hc;
import net.badlion.a.IH;
import net.badlion.a.LC;
import net.badlion.a.YB;
import net.badlion.a.YC;
import net.badlion.a.Yl;
import net.badlion.a.ais;
import net.badlion.a.dO;
import net.badlion.a.db;
import net.badlion.a.eh;
import net.badlion.a.gb;
import net.badlion.a.gc;
import net.badlion.a.nd;
import net.badlion.a.nq;
import net.badlion.a.oW;
import net.badlion.a.rM;
import net.badlion.a.rP;
import net.badlion.a.rh;
import net.badlion.a.ry;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;

public abstract class qW
extends yM {
    protected final String ED;

    public qW(String string) {
        this.aM(true);
        this.ED = string;
    }

    protected Collection<zu<?>> au(boolean bl2) {
        Yl yl2 = db.getInstance().getActiveModProfile();
        return Arrays.asList(((zt)new zt().bT("profile-menu-line" + (bl2 ? "-side" : ""))).d(new zu[]{((AO)new AO(LC.b("New Profile", new Object[0])).f(() -> {
            db.getInstance().getModProfileManager().aob();
            this.close();
            yM yM2 = db.getInstance().fI().k(qW.rb());
            yM2.b(this.zH());
        })).bT("profile-menu-button" + (bl2 ? "-side" : "")), ((AO)new AO(LC.b("Presets", new Object[0])).f(() -> {
            this.close();
            yM yM2 = db.getInstance().fI().a(ry.class, true);
            yM2.g(qW.rb());
        })).bT("profile-menu-button" + (bl2 ? "-side" : "")), ((AO)new AO(LC.b("Search", new Object[0])).f(() -> {
            this.close();
            yM yM2 = db.getInstance().fI().a(rM.class, true);
            yM2.g(qW.rb());
        })).bT("profile-menu-button" + (bl2 ? "-side" : "")), ((AO)new AO(LC.b("Uploaded", new Object[0])).f(() -> {
            this.close();
            yM yM2 = db.getInstance().fI().a(rP.class, true);
            yM2.g(qW.rb());
        })).bT("profile-menu-button" + (bl2 ? "-side" : "")), ((AO)new AO(LC.b("Open Folder", new Object[0])).f(() -> db.minecraft.k(db.getInstance().getModProfileManager().aoo()))).bT("profile-menu-button" + (bl2 ? "-side" : ""))}), ((zt)new zt().bT("profile-menu-line")).d(new zu[]{new Ah(LC.b("Default Mod Mode", new Object[0])).bT("profile-menu-text"), ((zt)new zt().bT("profile-menu-select-button-container")).d(new zu[]{((IH)new IH(LC.b("Graphics", new Object[0])).s(() -> yl2.getDefaultModMode() == gb.GRAPHICS).f(() -> yl2.setDefaultModMode(gb.GRAPHICS))).bT("profile-menu-select-button"), ((IH)new IH(LC.b("Text", new Object[0])).s(() -> yl2.getDefaultModMode() == gb.TEXT).f(() -> yl2.setDefaultModMode(gb.TEXT))).bT("profile-menu-select-button")})}), ((zt)new zt().bT("profile-menu-line")).d(new zu[]{new Ah(LC.b("Hide Mods in F3", new Object[0])).bT("profile-menu-text"), new Aw(yl2.getHideModsInF3()).bT("profile-menu-switch")}), this.a(yl2));
    }

    protected final Collection<zV.a> vJ() {
        return this.bo(null);
    }

    protected Collection<zV.a> bo(String string) {
        ArrayList<zV.a> arrayList = new ArrayList<zV.a>();
        YC yC2 = db.getInstance().getModProfileManager();
        for (YB yB2 : yC2.wa()) {
            arrayList.add(new zV.a(yB2.getName(), this.a(yB2, string)));
        }
        return arrayList;
    }

    protected Hc<?> a(YB yB2, String string) {
        db.getInstance().getModProfileManager().n(yB2);
        Hc hc2 = new Hc(yB2);
        if (string != null) {
            hc2.bT(string);
        }
        return hc2;
    }

    public zu<?> a(Yl yl2) {
        eh eh2 = yl2.getTextModeSettings();
        dO dO2 = yl2.getGraphicModeSettings();
        return ((zt)new zt().bT("profile-menu-settings-container")).d(new zu[]{((Ab)((Ab)new Ab().c("profile-menu-settings-sub-container", this.ED + "-sub-container")).bT("profile-menu-settings-sub-container-first")).d(new zu[]{((Ab)new Ab().bT("profile-menu-settings-sub-container-header")).d(new zu[]{new Ah(LC.b("Text Mode", new Object[0])).c("profile-menu-text", this.ED + "-label")}), ((zt)new zt().bT("profile-menu-settings-sub-container-main")).d(new zu[]{((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Text Shadow", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Aw(eh2.jp(), mutableBoolean -> db.jn.clearCache()).bT("profile-menu-switch")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Badlion Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Aw(eh2.iG()).bT("profile-menu-switch")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Vanilla Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Aw(eh2.jq(), mutableBoolean -> db.jn.clearCache()).bT("profile-menu-switch")}), ((zt)new zt().c("profile-menu-settings-line-3", this.ED + "-line-3")).d(new zu[]{new Ah(LC.b("Brackets", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Ar((Function<Boolean, Boolean>)((Function)bl2 -> {
            eh2.jQ().setEnabled((boolean)bl2);
            return bl2;
        }), eh2.jQ().isEnabled()).bT("profile-menu-checkbox"), new AY(eh2.jQ()).bT("profile-menu-color-picker")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Prefix", new Object[0])).c("profile-menu-text", this.ED + "-label"), new AY(eh2.jJ()).bT("profile-menu-color-picker")}), ((zt)new zt().c("profile-menu-settings-line-3", this.ED + "-line-3")).d(new zu[]{new Ah(LC.b("Prefix Brackets", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Ar((Function<Boolean, Boolean>)((Function)bl2 -> {
            eh2.jj().setEnabled((boolean)bl2);
            return bl2;
        }), eh2.jj().isEnabled()).bT("profile-menu-checkbox"), new AY(eh2.jj()).bT("profile-menu-color-picker")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Value", new Object[0])).c("profile-menu-text", this.ED + "-label"), new AY(eh2.jK()).bT("profile-menu-color-picker")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Dz<gc>(eh2.jO().getValue(), gc.values(), gc2 -> eh2.jO().setValue((gc)((Object)gc2)), gc2 -> gc2.getExampleString()).bT("profile-menu-dropdown")})})}), ((Ab)new Ab().c("profile-menu-settings-sub-container", this.ED + "-sub-container")).d(new zu[]{((Ab)new Ab().bT("profile-menu-settings-sub-container-header")).d(new zu[]{new Ah(LC.b("Graphics", new Object[0])).c("profile-menu-text", this.ED + "-label")}), ((zt)new zt().bT("profile-menu-settings-sub-container-main")).d(new zu[]{((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Text Shadow", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Aw(dO2.jp(), mutableBoolean -> db.jn.clearCache()).bT("profile-menu-switch")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Badlion Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Aw(dO2.iG()).bT("profile-menu-switch")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Vanilla Font", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Aw(dO2.jq(), mutableBoolean -> db.jn.clearCache()).bT("profile-menu-switch")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Background", new Object[0])).c("profile-menu-text", this.ED + "-label"), new AY(dO2.jg(), true, true, true).bT("profile-menu-color-picker")}), ((zt)new zt().c("profile-menu-settings-line", this.ED + "-line")).d(new zu[]{new Ah(LC.b("Text", new Object[0])).c("profile-menu-text", this.ED + "-label"), new AY(dO2.ji()).bT("profile-menu-color-picker")}), ((zt)new zt().c("profile-menu-settings-line-3", this.ED + "-line-3")).d(new zu[]{new Ah(LC.b("Brackets", new Object[0])).c("profile-menu-text", this.ED + "-label"), new Ar((Function<Boolean, Boolean>)((Function)bl2 -> {
            dO2.jj().setEnabled((boolean)bl2);
            return bl2;
        }), dO2.jj().isEnabled()).bT("profile-menu-checkbox"), new AY(dO2.jj()).bT("profile-menu-color-picker")})})})});
    }

    public static Class<? extends qW> rb() {
        if (db.minecraft.kA() != null) {
            if (ais.aDz()) {
                return oW.class;
            }
            nd nd2 = db.getInstance().fu().hl();
            if (nd2 != null) {
                return nd2 == nd.CENTER ? nq.class : rh.class;
            }
        }
        return nq.class;
    }

    public void sF() {
    }
}

