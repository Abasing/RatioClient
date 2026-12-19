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
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Ir;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.aCU;
import net.badlion.a.aNH;
import net.badlion.a.db;
import net.badlion.a.kc;
import net.badlion.a.kd;
import net.badlion.a.ke;
import net.badlion.a.kf;
import net.badlion.a.kg;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class kb
extends qH {
    private final aCU Cf;
    private final JsonObject globalData;
    private final Ah<?> Ck;
    private final MutableDouble Cl;
    private final MutableDouble Cg;
    private Ah<?> Ch;
    private boolean Ci = false;

    public kb(JsonObject jsonObject, String string, String string2, aCU aCU2) {
        Object v3;
        this.globalData = jsonObject;
        this.Cl = this.globalData.has("location") ? new MutableDouble(this.globalData.get("location").getAsDouble()) : new MutableDouble(0.0);
        String string3 = "";
        if (db.eX()) {
            string3 = "lite";
        }
        this.Cf = aCU2;
        this.Cg = new MutableDouble((double)aCU2.Cv() * 100.0);
        aNH aNH2 = aCU2.brv();
        Ab ab2 = (Ab)((Ab)new Ab().bT("popup-menu")).bT(string3 + "-popup-menu");
        zu[] zuArray = new zu[6];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(string3 + "-popup-menu-header")).d(new zu[]{((Ah)new Ah(string).bT("popup-menu-header-title")).bT(string3 + "-popup-menu-header-title"), new AB("popup-menu").f(new kc(this))});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = ((Ah)new Ah(string2).bT("popup-menu-label")).bT(string3 + "-lite-popup-menu");
        this.Ck = (Ah)((Ah)new Ah(String.format(Locale.ROOT, "%.2f", this.Cl.getValue())).bT("popup-menu-right-text")).bT(string3 + "-lite-popup-menu-right-text");
        zuArray2[1] = this.Ck;
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray2);
        zuArray[2] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{db.eX() ? ((Ir)new Ir(new kd(this)).D(-1.0f, 1.0f)).aR(0.01f).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider") : ((Iw)((Iw)((Iw)new Iw(new ke(this)).D(-2.1f, 1.0f)).aM(0.01f)).aN(this.Cl.getValue().floatValue())).bT("popup-menu-slider")});
        if (!aCU2.brr()) {
            v3 = null;
        } else {
            zu[] zuArray3 = new zu[2];
            zuArray3[0] = ((Ah)new Ah(LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (Ah)new Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            zuArray3[1] = this.Ch;
            v3 = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray3);
        }
        zuArray[3] = v3;
        zuArray[4] = !aCU2.brr() ? null : ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ir)new Ir((iq2, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        zuArray[5] = ((Ab)((Ab)new Ab().bT("popup-menu-footer")).bT(string3 + "-popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Cancel", new Object[0])).bT("popup-menu-btn")).f(new kf(this)), ((AO)((AO)new AO(LC.b("Save", new Object[0])).f(new kg(this, aNH2))).bT("popup-confirm")).bT("popup-menu-btn")});
        Object t2 = ab2.d(zuArray);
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
        if (this.Ci) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
            db.getInstance().eY().P(this.Cf);
        }
    }

    static /* synthetic */ MutableDouble a(kb kb2) {
        return kb2.Cl;
    }

    static /* synthetic */ Ah b(kb kb2) {
        return kb2.Ck;
    }

    static /* synthetic */ JsonObject c(kb kb2) {
        return kb2.globalData;
    }
}

