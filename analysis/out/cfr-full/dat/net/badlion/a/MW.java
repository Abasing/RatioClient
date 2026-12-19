/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.At;
import net.badlion.a.FN;
import net.badlion.a.LC;
import net.badlion.a.axJ;
import net.badlion.a.db;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zu;

public class mw
extends yM {
    private final Ab<?> FI;

    public mw() {
        axJ axJ2 = db.getInstance().getActiveModProfile().getWaypoints();
        String string = axJ2.isEnabled() ? LC.b("Enabled", new Object[0]) : LC.b("Disabled", new Object[0]);
        String string2 = axJ2.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
        AO aO2 = new AO(string);
        At.a a2 = () -> {
            qk qk2 = new qk(LC.b("Reset Mod", new Object[0]), LC.b("Are you sure you want to reset {0}", axJ2.getDisplayName()), LC.b("Reset", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.DELETE, bl2 -> {
                if (bl2.booleanValue()) {
                    axJ2.reset();
                    db.getInstance().fI().m(mw.class);
                }
            });
            db.getInstance().fI().a((yM)qk2, true);
        };
        At.a a3 = () -> {
            if (!axJ2.isForceDisabled() && !axJ2.isForceEnabled()) {
                axJ2.setEnabled(!axJ2.isEnabled());
                String string = axJ2.isEnabled() ? LC.b("Enabled", new Object[0]) : LC.b("Disabled", new Object[0]);
                String string2 = axJ2.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
                String string3 = !axJ2.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
                aO2.setLabel(string);
                aO2.bU(string3);
                aO2.bT(string2);
                aO2.Bl();
            }
        };
        zu[] zuArray = new zu[3];
        zuArray[0] = new Aa(LC.b("Waypoints", new Object[0]), new zu[0]);
        this.FI = (Ab)new Ab().bT("waypoints-menu-container");
        zuArray[1] = this.FI;
        zuArray[2] = ((Ab)new Ab().bT("waypoints-menu-footer")).d(new zu[]{((Ab)new Ab().bT("waypoints-menu-footer-content")).d(new zu[]{((AO)new AO(LC.b("Reset Mod", new Object[0])).bT("cmm-mod-options-footer-reset-btn")).f(a2), ((AO)aO2.bT(string2)).f(a3)})});
        Ab ab2 = (Ab)((Ab)new Ab().bT("waypoints-menu-root")).d(zuArray);
        this.p(ab2);
        this.init();
        this.rI();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private void rI() {
        for (zu<?> object2 : this.FI.getChildren()) {
            object2.rE();
        }
        this.FI.Bi();
        axJ axJ2 = db.getInstance().getActiveModProfile().getWaypoints();
        Map<String, Map<zu<?>, String>> map = axJ2.a(this.TW, 984.0f, this::rI);
        for (Map.Entry<String, Map<zu<?>, String>> entry : map.entrySet()) {
            FN fN2 = new FN(axJ2, null, entry.getKey(), 1000.0f);
            for (Map.Entry<zu<?>, String> entry2 : entry.getValue().entrySet()) {
                fN2.a(entry2.getValue(), entry2.getKey());
            }
            this.FI.y(fN2);
            fN2.k(this);
        }
        this.FI.Bl();
    }
}

