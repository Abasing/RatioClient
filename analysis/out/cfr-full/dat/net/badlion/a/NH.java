/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EN;
import net.badlion.a.Es;
import net.badlion.a.IH;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Jc;
import net.badlion.a.Jd;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.Yv;
import net.badlion.a.aHj;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.lB;
import net.badlion.a.mx;
import net.badlion.a.nc;
import net.badlion.a.nf;
import net.badlion.a.ng;
import net.badlion.a.ni;
import net.badlion.a.np;
import net.badlion.a.wD;
import net.badlion.a.wF;
import net.badlion.a.wx;
import net.badlion.a.yM;
import net.badlion.a.yf;
import net.badlion.a.zu;
import net.badlion.clientcommon.cef.b;
import net.badlion.clientcommon.util.co;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class nh<T extends nh<?>>
extends Es<T> {
    private Ab<?> GP;
    private final EN<?> BI;
    private aHj GQ;

    public nh() {
        this(false, false);
    }

    public nh(boolean bl2) {
        this(bl2, false);
    }

    public nh(boolean bl2, boolean bl3) {
        boolean bl4 = db.minecraft.kA() != null;
        ArrayList<aHj> arrayList = bl4 ? new ArrayList<aHj>(Arrays.asList(aHj.MODS, aHj.SETTINGS, aHj.PROFILES, aHj.PREMIUM)) : new ArrayList<aHj>(Arrays.asList(aHj.SETTINGS, aHj.PROFILES));
        zu[] zuArray = new zu[2];
        zuArray[0] = new ng(true, "skyblock", null, new zu[0]);
        Object t2 = new Ab().bT("blc4-center-igm-submenu-container");
        zuArray[1] = t2;
        ((nh)this.bT("lite-center-igm-container")).d(zuArray);
        MutableBoolean mutableBoolean = db.getInstance().fu().iv();
        boolean bl5 = mutableBoolean != null && mutableBoolean.isTrue();
        boolean bl6 = bl5 && MG.dh("premium_glowing_1sttime_opened");
        for (aHj aHj2 : arrayList) {
            IH<?> iH2 = ((IH)new IH("blc4-center-igm-submenu", (String)null, aHj2.getName()).f(() -> {
                JsonObject jsonObject;
                if (aHj2 == aHj.PROFILES) {
                    db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Profiles").Qr());
                }
                if (aHj2 == aHj.PREMIUM && bl5) {
                    mutableBoolean.setValue(false);
                    jsonObject = new JsonObject();
                    jsonObject.addProperty("glow_shown", Boolean.valueOf(bl6));
                    db.getInstance().fn().a(No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, jsonObject);
                }
                this.Hv.close();
                jsonObject = aHj2.getMenuSupplier().get();
                yM yM2 = db.getInstance().fI().k((Class<? extends yM>)jsonObject).aY(true);
                yM yM3 = !bl4 ? new yf() : this.Hv.zH();
                yM2.b(yM3);
                if (aHj2 == aHj.MODS && this.GQ == aHj.MODS && yM2 instanceof nc) {
                    nc nc2 = (nc)yM2;
                    if (nc.Gl != null) {
                        nc2.ah(true);
                    }
                }
            })).s(this.b(aHj2));
            if (aHj2 == aHj.PREMIUM) {
                iH2.bT("center-igm-submenu-premium-btn");
                if (bl5) {
                    Jc jc2 = new Jc().a(Jd.NEW_USER);
                    String string = "premiumModMenuBttnNewlySubbedB";
                    if (bl6) {
                        string = "premiumModMenuBttnNewlySubbed";
                        jc2.h(0.2f, 0.4f, 0.8f);
                    }
                    iH2.bV(string);
                    iH2.a(jc2);
                }
            }
            ((zu)t2).y(iH2);
        }
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = bl3 ? ((AC)new AC("blc4-igm-hamburger", gP.vA).f(() -> {
            MutableBoolean mutableBoolean;
            mutableBoolean.setValue(!(mutableBoolean = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares()).booleanValue());
            if (this.Hv instanceof nc) {
                nc nc2 = (nc)this.Hv;
                if (nc2.sm() != null && nc2.sm().isSupportingModSquareSizes()) {
                    nc2.sf();
                }
                nc2.sa();
            }
        })).y((zu<?>)new II(LC.b("Toggle Mod Square Sizes", new Object[0]), new String[0]).a(IJ.a.MOUSE_BOTTOM)) : null;
        this.BI = (EN)new EN().bT("blc4-center-igm-search" + (bl3 ? "-mods" : ""));
        zuArray2[1] = this.BI;
        ((zu)t2).d(zuArray2);
        if (!bl2) {
            zu[] zuArray3 = new zu[1];
            this.GP = (Ab)new Ab().bT("center-igm-filter-box");
            zuArray3[0] = this.GP;
            this.d(zuArray3);
        }
    }

    public void a(wD wD2) {
        this.GP.d(new zu[]{new Ah(LC.b("Overview", new Object[0])).bT("blc4-center-igm-tab-title")});
        for (wF wF2 : wF.settings()) {
            if (wF2 == wF.NONE) continue;
            this.GP.y((zu<?>)new ni(wF2.getLiteTexture(), wF2.getName()).s(() -> wx.xx() == wF2).f(() -> {
                wD2.b(wF2);
                nc nc2 = db.getInstance().fI().r(nc.rb());
                if (nc2 != null) {
                    nc2.sd();
                }
            }));
        }
    }

    public void sr() {
        this.GP.d(new zu[]{new Ah(LC.b("Filter", new Object[0])).bT("blc4-center-igm-tab-title")});
        for (Yv yv2 : Yv.values()) {
            this.GP.y((zu<?>)new ni(yv2.getTexture(), yv2.getName()).s(() -> np.Gf == yv2).f(() -> {
                np.Gf = yv2;
                nc nc2 = db.getInstance().fI().r(nc.rb());
                if (nc2 != null) {
                    nc2.sa();
                }
            }));
        }
    }

    public void ss() {
        this.am(true);
    }

    public void am(boolean bl2) {
        zu<?> zu2;
        if (db.minecraft.kA() == null) {
            return;
        }
        if (bl2 && (zu2 = mx.ai(false)) != null) {
            this.GP.d(new zu[]{zu2, ((AO)new AO(LC.b("Edit GUI", new Object[0])).bT("lite-center-igm-left-button-margin")).f(() -> {
                nc.Gt = this.BI.Eg().DU();
                db.getInstance().fI().l(lB.qS());
            })});
            return;
        }
        if (MG.dh("web_menu") && this.GQ == aHj.SETTINGS && b.gE()) {
            this.GP.y((zu<?>)((AO)new AO("Settings **").bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> {
                db.getInstance().fI().o(this.Hv.getClass());
                db.getInstance().fI().d(new nf());
            }));
        }
        this.GP.d(new zu[]{((AO)new AO(LC.b("Edit GUI", new Object[0])).bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> {
            nc.Gt = this.BI.Eg().DU();
            db.getInstance().fI().l(lB.qS());
        })});
    }

    @Override
    public Ab<?> st() {
        return this.GP;
    }

    @Override
    public void aW(String string) {
    }

    @Override
    public EN<?> sk() {
        return this.BI;
    }

    @Override
    public void a(aHj aHj2) {
        this.GQ = aHj2;
    }

    private co<Boolean> b(aHj aHj2) {
        return () -> this.GQ == aHj2;
    }

    @Override
    public void init() {
        super.init();
        if (!db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            this.Hv.aO(false);
        }
    }
}

