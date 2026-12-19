/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ak;
import net.badlion.a.Ay;
import net.badlion.a.Fi;
import net.badlion.a.Gv;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Jc;
import net.badlion.a.Kb;
import net.badlion.a.Kp;
import net.badlion.a.Ku;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.No;
import net.badlion.a.Np;
import net.badlion.a.Ns;
import net.badlion.a.WY;
import net.badlion.a.Ws;
import net.badlion.a.aCN;
import net.badlion.a.ayV;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.jn;
import net.badlion.a.mk;
import net.badlion.a.pJ;
import net.badlion.a.qM;
import net.badlion.a.qk;
import net.badlion.a.wx;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.yZ;
import net.badlion.a.yd;
import net.badlion.a.ye;
import net.badlion.a.yk;
import net.badlion.a.yo;
import net.badlion.a.yr;
import net.badlion.a.ys;
import net.badlion.a.zC;
import net.badlion.a.za;
import net.badlion.a.zd;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.cef.b;
import net.badlion.clientcommon.util.m;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class yc
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(yc.class);
    public static boolean Sv = false;
    private static boolean Sw = false;
    private static boolean Sx = true;
    private static boolean Sy = false;
    private static boolean Sz = false;
    private static boolean SA = false;
    private final zC SB;
    private final Gv<?> SD;
    private final zt SF;
    private final zt SG;
    private final zt SI;
    private final zt SJ;
    protected AC<?> SK;
    protected II SL;
    protected zu<?> SM;
    private boolean init = false;
    private int Lk;
    private int step;

    public yc() {
        this.aI(false);
        this.aN(true);
        this.aM(true);
        if (!db.getInstance().fu().hK().booleanValue()) {
            Sx = false;
        }
        zu[] zuArray = new zu[2];
        zu[] zuArray2 = new zu[4];
        this.SG = this.ys();
        zuArray2[0] = this.SG;
        this.SI = this.yr();
        zuArray2[1] = this.SI;
        this.SJ = this.yo();
        zuArray2[2] = this.SJ;
        zu[] zuArray3 = new zu[1];
        zu[] zuArray4 = new zu[1];
        this.SD = this.yu();
        zuArray4[0] = this.SD;
        this.SB = (zC)((zC)new zC().bT("amm-slider-container")).d(new yd(this)).d(zuArray4);
        zuArray3[0] = this.SB;
        zuArray2[3] = ((zt)new zt().bT("full-screen-right-anchor")).d(zuArray3);
        zuArray[0] = this.yn().d(zuArray2);
        this.SF = this.yt();
        zuArray[1] = this.SF;
        this.c(zuArray);
        this.bQ("title-menu");
        this.yx();
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public static void ym() {
        Sw = true;
    }

    protected zu<?> yn() {
        return new zt().bT("full-screen-anchor-corners");
    }

    protected zt yo() {
        return (zt)((zt)new zt().bT("full-screen-bottomleft-anchor")).y(m.bAi() ? this.yp() : this.yq());
    }

    protected zu<?> yp() {
        return ((AC)((AC)new AC("amm-advent", gP.we).f(() -> {
            dE dE2 = db.getInstance().fu();
            dE2.b(System.currentTimeMillis());
            db.minecraft.dI("https://client.badlion.net/advent-calendar");
        })).c(() -> {
            dE dE2 = db.getInstance().fu();
            Long l2 = dE2.hV();
            if (l2 == null) {
                return true;
            }
            Date date = new Date(l2);
            return !m.l(date);
        })).c(new yZ(300L, 100L));
    }

    protected zu<?> yq() {
        this.SM = ((Ah)new Ah(LC.b("Badlion Client {0}", db.minecraft.getVersionName())).bT("amm-client-version")).c(new yZ(300L, 100L));
        return this.SM;
    }

    protected zt yr() {
        String string = db.minecraft.lT().getUsername();
        boolean bl2 = string.startsWith("BadlionEvent");
        return (zt)((zt)new zt().bT("full-screen-right-anchor")).d(new zu[]{bl2 ? null : ((Ak)((Ak)new Ak(db.minecraft.lT()).bT("amm-alt")).c(new yZ(300L, 100L))).c(new za(100.0f, 0.0f, 500L))});
    }

    protected zt ys() {
        zu[] zuArray = new zu[1];
        this.SL = (II)new II(LC.b("Advanced Settings", new Object[0]), new String[0]).a(IJ.a.LEFT);
        this.SK = (AC)((zu)((AC)((AC)((AC)new AC("lite-top-left-icon", gP.vA).c(new yZ(300L, 100L))).c(new za(-100.0f, 0.0f, 500L))).f(() -> {
            yQ yQ2 = db.getInstance().fI();
            yQ2.k(ys.class);
            this.X(true);
        })).b(Ae.a.BOTH)).y(this.SL);
        zuArray[0] = this.SK;
        return (zt)((zt)new zt().bT("full-screen-topleft-anchor")).d(zuArray);
    }

    public void X(boolean bl2) {
        this.SM.bj(bl2);
        this.SK.f(bl2, true);
        if (!bl2) {
            this.SL.cD(true);
        }
    }

    protected zt yt() {
        return this.bB("");
    }

    protected final zt bB(String string) {
        Ws ws2 = db.jd.abP().u(yQ.Aj());
        int n2 = 0;
        long l2 = 20L;
        return (zt)((zt)new zt().bT("full-screen-anchor-center-top")).d(new zu[]{((Fi)((Fi)((Fi)new Fi(true).bT("amm-logo")).c(new yZ(300L, 200L))).c(new za(0.0f, -100.0f, 500L, 100L))).aE(100.0f).aH(1), this.yv(), ((AO)((AO)new AO(string + "amm-big", LC.b("Singleplayer", new Object[0])).c(new yZ(300L, 100L + (long)n2 * l2))).c(new za(0.0f, 100.0f, 500L, (long)n2++ * l2))).f(() -> {
            db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Singleplayer").Qr());
            this.close();
            db.minecraft.k(db.jd.abP().o(ws2));
        }), ((AO)((AO)((AO)new AO(string + "amm-big", LC.b("Multiplayer", new Object[0])).c(new yZ(300L, 100L + (long)n2 * l2))).c(new za(0.0f, 100.0f, 500L, (long)n2++ * l2))).f(() -> {
            this.close();
            db.getInstance().fI().k(pJ.class);
            db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Multiplayer Menu").Qr());
        })).y((zu<?>)((zt)new zt().a(new Kp(1.0f), new Kp(1.0f))).y((zu<?>)((Ay)((Ay)((Ay)((Ay)new Ay().bU("default-outline default-rounding")).a(new Ku(130.0f * Kb.DISPLAY_MULTIPLIER))).a(new Kp(56.0f), new Kp(50.0f))).d((zu)((Ab)((Ab)new Ab().a(new aCN(-13026502))).M(1.0f)).L(1.0f), (zu)((Ae)((Ae)new Ae(gP.vt).a(WY.WHITE.getModColor())).a(new Kp(26.0f), new Kp(26.0f))).m(15.0f * Kb.DISPLAY_MULTIPLIER, 12.0f * Kb.DISPLAY_MULTIPLIER))).f(() -> {
            if (MG.dh("ShowPixelhostButton") || !b.gE()) {
                db.getInstance().fn().a(No.POCKETHOST_BROWSER, new JsonObject());
                db.minecraft.dI("https://badlion.pockethost.app/");
            } else {
                db.getInstance().fn().a(No.POCKETHOST_SERVERMOD, new JsonObject());
                db.getInstance().fI().c(new ayV(null, "https://badlion.pockethost.app/"), true);
            }
        }))), db.getInstance().fR() ? ((AO)((AO)new AO(string + "amm-big", LC.b("Realms", new Object[0])).c(new yZ(300L, 100L + (long)n2 * l2))).c(new za(0.0f, 100.0f, 500L, (long)n2++ * l2))).f(() -> {
            this.close();
            db.getInstance().getWrapper().openRealmsMenu();
        }) : null, ((zt)new zt().bT("amm-small-btn-anchor")).d(new zu[]{((AO)((AO)new AO(string + "amm-small", LC.b("BLC Options", new Object[0])).c(new yZ(300L, 100L + (long)n2 * l2))).c(new za(0.0f, 100.0f, 500L, (long)n2 * l2))).f(() -> {
            yM yM2 = db.getInstance().fI().a(wx.rb(), true);
            yM2.g(yQ.Aj());
            this.close();
        }), ((AO)((AO)((AO)new AO(string + "amm-small", LC.b("Cosmetics", new Object[0])).c(new yZ(300L, 100L + (long)n2 * l2))).c(new za(0.0f, 100.0f, 500L, (long)n2++ * l2))).a(db.getInstance().eY().bsP() ? new Jc() : null)).f(() -> {
            this.close();
            jn.a a2 = jn.a.YOUR_COSMETICS;
            if (MG.dh("cosmetics_landing_page_store")) {
                a2 = jn.a.STORE;
            }
            yM yM2 = yQ.a(yQ.Aj(), a2);
            db.getInstance().fI().a(yM2, true);
            db.getInstance().eY().hh(false);
            yc.a(a2);
        }), ((AO)((AO)new AO(string + "amm-small", LC.b("Options", new Object[0])).c(new yZ(300L, 100L + (long)n2 * l2))).c(new za(0.0f, 100.0f, 500L, (long)n2 * l2))).f(() -> {
            this.close();
            db.minecraft.k(db.jd.abP().m(ws2));
        }), ((AO)((AO)new AO(string + "amm-small", LC.b("Quit Game", new Object[0])).c(new yZ(300L, 100L + (long)n2 * l2))).c(new za(0.0f, 100.0f, 500L, (long)n2 * l2))).f(() -> db.minecraft.shutdown())})});
    }

    public static void a(jn.a a2) {
        db.getInstance().fn().a(No.CLIENT_COSMETIC_WEB_STORE_OPEN, new Np().d("glowing_button", MG.dh("new_cosmetics_glowing_button")).d("landing_page", a2.getNiceName()).Qr());
    }

    protected Gv<?> yu() {
        return (Gv)((Gv)new Gv(40.0f).bT("amm-image-ad")).aH(2);
    }

    protected zu<?> yv() {
        return ((Ah)((Ah)new Ah("BADLION CLIENT").bT("amm-logo-text")).c(new yZ(300L, 100L))).c(new za(0.0f, -100.0f, 500L));
    }

    protected void yw() {
        this.close();
        db.getInstance().fI().k(yQ.Al());
    }

    protected void yx() {
    }

    @Override
    public void open() {
        super.open();
        if (Sx) {
            this.yz();
        }
        if (Sv) {
            db.getInstance().fI().l(yo.class);
            return;
        }
        dE dE2 = db.getInstance().fu();
        if (!Sw) {
            Set<String> set = db.getInstance().fu().hs();
            HashSet<String> hashSet = new HashSet<String>();
            if (yk.imagePanels != null) {
                for (ye ye2 : yk.imagePanels.mainImagePanels) {
                    if (ye2.yR() || ye2.getTextureKey() == null) continue;
                    hashSet.add(ye2.yQ());
                }
            }
            boolean bl2 = false;
            int n2 = dE2.gZ();
            if (n2 > 1 && !set.equals(hashSet) || bl2) {
                this.yw();
            }
            Sw = true;
            return;
        }
        this.yB();
        db.getInstance().fm().SO();
        if (db.getInstance().fh().o(this)) {
            return;
        }
        if (db.getInstance().fh().n(this)) {
            return;
        }
        this.yD().ifPresent(yr2 -> db.getInstance().fI().c((yM)yr2, true));
        if (dE2.gZ() == 1 && !qM.LF) {
            db.getInstance().fI().c(new qM(), true);
            qM.LF = true;
        }
        if (db.getInstance().fr().isVersionDeprecated()) {
            db.getInstance().fI().a((yM)new qk(LC.b("Supported Versions", new Object[0]), LC.b("This Minecraft version of the Badlion Client will be removed on March 12th 2024, please upgrade to the latest version. Thank you!", new Object[0]), LC.b("Ok", new Object[0]), null, null), true);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.init && yk.imagePanels != null) {
            for (ye n3 : yk.imagePanels.bottomRightPanels) {
                this.SD.a(n3.getTextureKey().nz(), () -> {
                    try {
                        String string = ye2.bC("bottomright");
                        if (string != null && !string.isEmpty()) {
                            db.minecraft.dI(string);
                        }
                    }
                    catch (Exception exception) {
                        LOGGER.catching((Throwable)exception);
                    }
                });
            }
            boolean n2 = yk.imagePanels.bottomRightPanels.size() == 0;
            this.SD.bj(n2);
            this.init = true;
        }
        if (this.init) {
            int n2 = 140;
            if (!this.SD.Fe().isEmpty()) {
                int n3 = this.step % this.SD.Fe().size();
                String string = this.SD.Fe().get(n3);
                if (db.jl.md(string)) {
                    ++this.Lk;
                }
            }
            if (this.Lk >= n2) {
                this.vH();
                this.Lk = 0;
            }
        }
    }

    @Override
    public void render() {
        mk mk2;
        if (Sx && ((mk2 = db.getInstance().fI().r(mk.class)) == null || mk2.rA())) {
            this.yy();
            Sx = false;
        }
        super.render();
    }

    private void vH() {
        ++this.step;
        this.SD.aI(this.step);
    }

    private void yy() {
        this.m(this.SF);
        this.m(this.SG);
        this.m(this.SI);
        this.m(this.SJ);
    }

    private void m(zu<?> zu2) {
        for (zu<?> zu3 : zu2.getChildren()) {
            zu3.AY();
            this.m(zu3);
        }
    }

    private void yz() {
        this.n(this.SF);
        this.n(this.SG);
        this.n(this.SI);
        this.n(this.SJ);
    }

    private void n(zu<?> zu2) {
        for (zu<?> zu3 : zu2.getChildren()) {
            if (zu3 instanceof zd) {
                ((zd)((Object)zu3)).setOpacity(0.0f);
            }
            this.n(zu3);
        }
    }

    private boolean yA() {
        return true;
    }

    private void yB() {
        dE dE2 = db.getInstance().fu();
        if (dE2.hY().isFalse()) {
            if (dE2.gZ() > 1) {
                db.getInstance().fI().f(new qk(LC.b("Raw Mouse Input", new Object[0]), LC.b("We recently added a new setting; 'Raw Mouse Input'!\nThis setting improves the accuracy of your mouse input and removes any previously added mouse acceleration.\n\nThe annoying bug from Vanilla Minecraft that would sometimes make your mouse spin randomly is also resolved by having this setting enabled.\n\nYou can disable this, although not recommended, in the 'General' category in the settings menu.", new Object[0]), LC.b("Continue", new Object[0]), null, null));
            }
            dE2.hY().setValue(true);
        }
    }

    private void yC() {
        dE dE2 = db.getInstance().fu();
        if (!dE2.cfr_renamed_4().booleanValue() && dE2.gZ() >= 3) {
            db.getInstance().fI().a((yM)new qk(LC.b("Store & Premium Survey", new Object[0]), LC.b("Your feedback is valuable to us as we continue to grow and improve. That's why we've created this Store and Premium survey to hear directly from you.", new Object[0]), LC.b("Enter", new Object[0]), LC.b("No Thanks", new Object[0]), bl2 -> {
                if (bl2.booleanValue()) {
                    db.minecraft.dI("https://www.surveymonkey.com/r/5TTKD85");
                }
            }).ar(false), true);
            dE2.cfr_renamed_4().setValue(true);
        }
    }

    private Optional<yr> yD() {
        JsonObject jsonObject = db.getInstance().fv().bpS();
        if (!jsonObject.has("name")) {
            return Optional.empty();
        }
        String string = jsonObject.get("name").getAsString();
        if (db.getInstance().fu().gR().equals(string)) {
            return Optional.empty();
        }
        return Optional.of(new yr(this, jsonObject));
    }

    static /* synthetic */ zC a(yc yc2) {
        return yc2.SB;
    }
}

