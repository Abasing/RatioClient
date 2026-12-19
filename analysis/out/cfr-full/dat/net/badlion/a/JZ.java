/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Locale;
import net.badlion.a.AB;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Dz;
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.aCU;
import net.badlion.a.aDg;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class jZ
extends qH {
    private final aCU Cf;
    private final JsonObject globalData;
    private boolean Cj = false;
    private Ah<?> Ck;
    private final MutableDouble Cl;
    private final MutableDouble Cg;
    private Ah<?> Ch;
    private boolean Ci = false;

    public jZ(JsonObject jsonObject, String string, String string2, aCU aCU2) {
        Object v2;
        this.globalData = jsonObject;
        this.Cf = aCU2;
        String string3 = "";
        if (db.eX()) {
            string3 = "lite";
        }
        this.Cl = this.globalData.has("shield_height") ? new MutableDouble(this.globalData.get("shield_height").getAsDouble()) : new MutableDouble(0.0);
        this.Cg = new MutableDouble((double)aCU2.Cv() * 100.0);
        Ab ab2 = (Ab)((Ab)new Ab().bT("popup-menu")).bT(string3 + "-popup-menu");
        zu[] zuArray = new zu[4];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(string3 + "-popup-menu-header")).d(new zu[]{((Ah)new Ah(string).bT("popup-menu-header-title")).bT(string3 + "-popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))});
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ah)new Ah(string2).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), new Dz<aDg>(aDg.fromGlobalData(this.globalData), aDg.values(), aDg2 -> {
            this.globalData.addProperty("location", aDg2.name());
            this.Cj = true;
        }).bT("popup-menu-dropdown")});
        if (!aCU2.brr()) {
            v2 = null;
        } else {
            zu[] zuArray2 = new zu[2];
            zuArray2[0] = ((Ah)new Ah(LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (Ah)new Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            zuArray2[1] = this.Ch;
            v2 = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray2);
        }
        zuArray[2] = v2;
        zuArray[3] = !aCU2.brr() ? null : ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ir)new Ir((iq2, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        Object t2 = ab2.d(zuArray);
        if (this.Cf.brv() == aNH.SHIELD) {
            zu[] zuArray3 = new zu[2];
            zu[] zuArray4 = new zu[2];
            zuArray4[0] = ((Ah)new Ah(LC.b("Height", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label");
            this.Ck = (Ah)((Ah)new Ah(String.format(Locale.ROOT, "%.2f", this.Cl.getValue())).bT("popup-menu-right-text")).bT(string3 + "-lite-popup-menu-right-text");
            zuArray4[1] = this.Ck;
            zuArray3[0] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray4);
            zuArray3[1] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ir)new Ir((iq2, f2) -> {
                this.Cl.setValue((double)f2);
                this.Ck.ca(String.format(Locale.ROOT, "%.2f", this.Cl.getValue()));
                this.Cj = true;
            }).D(-0.5f, 1.5f)).aR(0.01f).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider")});
            ((zu)t2).d(zuArray3);
        }
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Cf.brr()) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
        }
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (this.Cj) {
            if (this.Cf.brv() == aNH.SHIELD) {
                this.globalData.addProperty("shield_height", (Number)this.Cl.getValue());
            }
            db.getInstance().eY().a(this.Cf.brv(), this.globalData);
        }
        if (this.Ci) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
            db.getInstance().eY().P(this.Cf);
        }
    }
}

