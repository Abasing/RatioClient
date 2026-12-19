/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Dz;
import net.badlion.a.Fe;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.dH;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.kW;
import net.badlion.a.lr;
import net.badlion.a.qH;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class lq
extends qH {
    public lq() {
        super(false);
        this.g(kW.class);
        dH dH2 = db.getInstance().fu().hS();
        gm gm2 = db.getInstance().fu().iw();
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Data Pack Editor Settings", new Object[0])).bT("popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))});
        zu[] zuArray2 = new zu[3];
        zu[] zuArray3 = new zu[2];
        zuArray3[0] = new Ah(LC.b("Color Mode", new Object[0])).bT("data-pack-menu-settings-label");
        zuArray3[1] = new Dz<dH.a>(dH2.iO(), dH.a.values(), dH2::a, dH.a::getName).bT("data-pack-menu-settings-dropdown");
        zuArray2[0] = ((zt)new zt().bT("data-pack-menu-settings-anchor")).d(zuArray3);
        zu[] zuArray4 = new zu[3];
        zuArray4[0] = new Ah(LC.b("Font Size", new Object[0])).bT("data-pack-menu-settings-label");
        Ah ah2 = (Ah)new Ah(String.valueOf(dH2.iP().getValue())).bT("data-pack-menu-settings-label");
        zuArray4[1] = ah2;
        zuArray4[2] = ((Iw)((Iw)new Iw((iq2, f2) -> {
            dH2.iP().setValue((int)f2);
            ah2.ca(String.valueOf((int)f2));
        }).D(15.0f, 40.0f)).aN(dH2.iP().getValue().intValue())).bT("data-pack-menu-settings-slider");
        zuArray2[1] = ((zt)new zt().bT("data-pack-menu-settings-anchor")).d(zuArray4);
        zuArray2[2] = ((zt)new zt().bT("data-pack-menu-settings-anchor")).d(new zu[]{new Ah(LC.b("Open Editor", new Object[0])).bT("data-pack-menu-settings-label"), ((AC)new AC(gP.vL).bT("data-pack-menu-settings-label")).f(() -> {
            qk qk2 = new qk(LC.b("Reset keybind", new Object[0]), LC.b("Are you sure you want to reset the keybind for \"{0}.\"", "Data Pack Editor"), LC.b("Confirm", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.CONFIRM, bl2 -> {
                if (bl2.booleanValue()) {
                    gm2.reset();
                }
            });
            db.getInstance().fI().a((yM)qk2, true);
        }), new Fe(gm2, LC.b("BLC Menu's", new Object[0])).bT("data-pack-menu-settings-dropdown")});
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor data-pack-menu-settings-popup")).d(zuArray2);
        zuArray[2] = ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Close", new Object[0])).bT("popup-menu-btn")).f(new lr(this))});
        Object t2 = ((Ab)new Ab().bT("popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

