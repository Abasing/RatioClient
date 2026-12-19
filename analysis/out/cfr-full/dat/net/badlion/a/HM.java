/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ae;
import net.badlion.a.Ay;
import net.badlion.a.Ef;
import net.badlion.a.Fl;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.No;
import net.badlion.a.afR;
import net.badlion.a.agf;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.hA;
import net.badlion.a.hB;
import net.badlion.a.hC;
import net.badlion.a.hD;
import net.badlion.a.hE;
import net.badlion.a.hF;
import net.badlion.a.hG;
import net.badlion.a.hH;
import net.badlion.a.hI;
import net.badlion.a.hJ;
import net.badlion.a.hK;
import net.badlion.a.hP;
import net.badlion.a.hn;
import net.badlion.a.ho;
import net.badlion.a.hp;
import net.badlion.a.hq;
import net.badlion.a.hr;
import net.badlion.a.hs;
import net.badlion.a.ht;
import net.badlion.a.hu;
import net.badlion.a.hv;
import net.badlion.a.hw;
import net.badlion.a.hx;
import net.badlion.a.hy;
import net.badlion.a.hz;
import net.badlion.a.lV;
import net.badlion.a.xa;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.bf;
import net.badlion.clientcommon.util.ck;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class hm
extends yM {
    private final afR jC;
    private II Aj;
    private boolean confirmDisconnect;
    private final AO<?> Ak;
    private AC<?> Al;
    private II Am;
    private AO<?> An;
    private Ef<?> Ao;

    public hm() {
        this.aM(true);
        this.jC = db.getInstance().fC();
        agf agf2 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
        boolean bl2 = db.getInstance().fr().is1_16AndUp() && db.minecraft.Vt();
        String string = "esc-menu-button";
        String string2 = "esc-menu-large-button";
        if (db.eX()) {
            string = "lite-" + string;
            string2 = "lite-" + string2;
        }
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[2];
        zu[] zuArray3 = new zu[1];
        this.An = (AO)new AO(db.eX() ? "lite-esc-menu-reload-resources" : "esc-menu-reload-resources", LC.b("Reload Resources", new Object[0])).f(new hn(this));
        zuArray3[0] = this.An;
        zuArray2[0] = ((zt)((zt)new zt().bT("full-screen-left-anchor")).y((zu<?>)((zt)new zt().bT("full-screen-left-anchor-top")).d(new zu[]{((zt)new zt().bT("full-screen-left-top-container")).l(db.eX() ? this.oU() : this.a(bl2, agf2))}))).y((zu<?>)((zt)new zt().bT("full-screen-left-bottom-anchor")).d(zuArray3));
        zu[] zuArray4 = new zu[1];
        this.Ao = !bf.hP ? null : (Ef)new Ef().bT("escape-menu-search-field");
        zuArray4[0] = this.Ao;
        zuArray2[1] = ((zt)new zt().bT("full-screen-right-anchor-full")).d(zuArray4);
        zuArray[0] = ((zt)new zt().bT("full-screen-anchor-corners")).d(zuArray2);
        zu[] zuArray5 = new zu[1];
        zu[] zuArray6 = new zu[2];
        zuArray6[0] = ((zt)new zt().bT("esc-menu-header")).d(new Fl("esc-menu"));
        zu[] zuArray7 = new zu[11];
        zuArray7[0] = new AO(string2, LC.b("Back to Game", new Object[0])).f(new hF(this));
        zuArray7[1] = new AO(string, LC.b("Emotes", new Object[0])).f(new hG(this));
        Object t2 = ((AO)new AO(string, LC.b("Cosmetics", new Object[0])).a(db.getInstance().eY().bsP() ? new Jc() : null)).f(new hy(this));
        zuArray7[2] = t2;
        zuArray7[3] = new AO(string2, LC.b("Mods", new Object[0])).f(new hH(this));
        zuArray7[4] = new AO(string, LC.b("Server List", new Object[0])).f(new hI(this));
        zuArray7[5] = this.at(string);
        zuArray7[6] = new AO(string, LC.b("MC Options", new Object[0])).f(new hJ(this));
        zuArray7[7] = new AO(string, LC.b("BLC Options", new Object[0])).f(new hK(this));
        this.Ak = (AO)new AO(string2, db.minecraft.Vt() ? LC.b("Save and Quit", new Object[0]) : LC.b("Disconnect", new Object[0])).f(new hE(this));
        zuArray7[8] = this.Ak;
        zu zu2 = agf2.isEnabled() && (agf2.isPaused() || this.jC.isRecording()) ? (zu)new AO(this.jC.isRecording() ? string : string2, agf2.isPaused() ? LC.b("Resume Recording", new Object[0]) : LC.b("Pause Recording", new Object[0])).f(new ho(this, agf2)) : (zuArray7[9] = null);
        zuArray7[10] = agf2.isEnabled() && !agf2.isPaused() ? new AO(this.jC.isRecording() ? string : string2, this.jC.isRecording() ? LC.b("Stop Recording", new Object[0]) : LC.b("Start Recording", new Object[0])).f(new hp(this)) : null;
        zuArray6[1] = ((zt)new zt().bT("esc-menu-buttons-container")).d(zuArray7);
        zuArray5[0] = ((zt)new zt().bT("esc-menu-container")).d(zuArray6);
        zuArray[1] = ((zt)new zt().bT("full-screen-anchor-center-top")).d(zuArray5);
        this.c(zuArray);
        this.bQ("escape-menu");
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
        if (ThreadLocalRandom.current().nextFloat() < 0.1f && Calendar.getInstance().get(5) == 1 && Calendar.getInstance().get(2) == 3) {
            db.minecraft.a(ck.CREEPER_PRIMED, 0.5f);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Aj != null) {
            String string = this.jC.isRecording() ? LC.b("Stop Recording", new Object[0]) : LC.b("Start Recording", new Object[0]);
            this.Aj.cA(string);
        }
    }

    @Override
    protected void oT() {
        List<String> list = db.getInstance().getWrapper().getPermissions();
        if (list.contains("insider") || list.contains("premiumplus")) {
            return;
        }
        db.getInstance().fI().a(hP.class, false);
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.getInstance().fI().o(hP.class);
    }

    private Collection<zu<?>> oU() {
        zu[] zuArray = new zu[1];
        this.Am = (II)new II(LC.b("Extra Settings", new Object[0]), new String[0]).a(IJ.a.LEFT);
        zuArray[0] = this.Am;
        this.Al = (AC)((zu)((AC)new AC("lite-top-left-icon", gP.vA).f(new hq(this))).b(Ae.a.BOTH)).d(zuArray);
        return Collections.singletonList(this.Al);
    }

    private Collection<zu<?>> a(boolean bl2, agf agf2) {
        Object v2;
        zu[] zuArray = new zu[10];
        zuArray[0] = ((zu)((AC)new AC("top-left-icon", gP.yv).f(new hr(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Achievements", new Object[0]), new String[0]).a(IJ.a.LEFT));
        zuArray[1] = ((zu)((AC)new AC("top-left-icon", gP.yt).f(new hs(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Statistics", new Object[0]), new String[0]).a(IJ.a.LEFT));
        zuArray[2] = db.minecraft.Vt() ? ((zu)((AC)new AC("top-left-icon", gP.yu).f(new ht(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Open to LAN", new Object[0]), new String[0]).a(IJ.a.LEFT)) : null;
        zuArray[3] = ((zu)((AC)new AC("top-left-icon", gP.ww).f(new hu(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Friends", new Object[0]), new String[0]).a(IJ.a.LEFT));
        zuArray[4] = ((zu)((AC)new AC("top-left-icon", gP.yB).f(new hv(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Party Menu", new Object[0]), new String[0]).a(IJ.a.LEFT));
        zuArray[5] = ((AC)((zu)((AC)new AC("top-left-icon", gP.yC).f(new hx(this))).b(Ae.a.BOTH)).c(new hw(this))).y((zu<?>)new II(LC.b("Private Messages", new Object[0]), new String[0]).a(IJ.a.LEFT));
        zu zu2 = zuArray[6] = bl2 ? (zu)((zu)((AC)new AC("top-left-icon", gP.wc).f(new hz(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Data Pack Editor", new Object[0]), new String[0]).a(IJ.a.LEFT)) : null;
        if (agf2.isEnabled()) {
            this.Aj = (II)new II(this.jC.isRecording() ? LC.b("Stop Recording", new Object[0]) : LC.b("Start Recording", new Object[0]), new String[0]).a(IJ.a.LEFT);
            v2 = ((zu)((AC)((AC)new AC("top-left-icon", this.jC.isRecording() ? gP.xh : gP.xg).f(new hB(this))).i(new hA(this))).b(Ae.a.BOTH)).y(this.Aj);
        } else {
            v2 = null;
        }
        zuArray[7] = v2;
        zuArray[8] = ((zu)((AC)new AC("top-left-icon", gP.uM).f(new hC(this))).b(Ae.a.BOTH)).y((zu<?>)new II(xa.RK, new String[0]).a(IJ.a.LEFT));
        zuArray[9] = ((zu)((AC)new AC("top-left-icon", gP.uN).f(new hD(this))).b(Ae.a.BOTH)).y((zu<?>)new II(LC.b("Sprays", new Object[0]), new String[0]).a(IJ.a.LEFT));
        return Arrays.asList(zuArray);
    }

    private Ay<?> at(String string) {
        boolean bl2;
        String string2 = "premiumEscMenuBttn";
        Jc jc2 = new Jc().a(Jd.NEW_USER);
        MutableBoolean mutableBoolean = db.getInstance().fu().iv();
        boolean bl3 = mutableBoolean != null && mutableBoolean.isTrue();
        boolean bl4 = bl2 = bl3 && MG.dh("premium_glowing_1sttime_opened");
        if (bl2) {
            string2 = "premiumEscMenuBttnNewlySubbed";
            jc2.h(0.2f, 0.4f, 0.8f);
        } else if (bl3) {
            string2 = "premiumEscMenuBttnNewlySubbedB";
            jc2 = null;
        }
        return ((AO)((AO)new AO(string, LC.b("Premium", new Object[0])).bV(string2)).a(jc2)).f(() -> {
            this.close();
            db.getInstance().fI().k(lV.rb());
            if (bl3) {
                mutableBoolean.setValue(false);
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("glow_shown", Boolean.valueOf(bl2));
                db.getInstance().fn().a(No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, jsonObject);
            }
        });
    }

    public void X(boolean bl2) {
        this.Al.f(bl2, true);
        this.An.f(bl2, true);
        if (!bl2) {
            this.Am.cD(true);
        }
    }

    private void oV() {
        db.jg.cT();
    }

    public Ef<?> oW() {
        return this.Ao;
    }

    static /* synthetic */ void a(hm hm2) {
        hm2.oV();
    }

    static /* synthetic */ boolean b(hm hm2) {
        return hm2.confirmDisconnect;
    }

    static /* synthetic */ AO c(hm hm2) {
        return hm2.Ak;
    }

    static /* synthetic */ boolean a(hm hm2, boolean bl2) {
        hm2.confirmDisconnect = bl2;
        return hm2.confirmDisconnect;
    }

    static /* synthetic */ afR d(hm hm2) {
        return hm2.jC;
    }

    static /* synthetic */ II e(hm hm2) {
        return hm2.Aj;
    }
}

