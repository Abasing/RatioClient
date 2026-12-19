/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.AB;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Dz;
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.aCU;
import net.badlion.a.aDh;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class jY
extends qH {
    private final aCU Cf;
    private final MutableDouble Cg;
    private Ah<?> Ch;
    private boolean Ci = false;

    public jY(aCU aCU2) {
        Object v2;
        this.Cf = aCU2;
        this.Cg = new MutableDouble((double)aCU2.Cv() * 100.0);
        Ab ab2 = (Ab)((Ab)new Ab().bT("popup-menu")).bT("lite-popup-menu");
        zu[] zuArray = new zu[4];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT("lite-popup-menu-header")).d(new zu[]{((Ah)new Ah("Arm Band Settings").bT("popup-menu-header-title")).bT("lite-popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))});
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ah)new Ah("Arm Band Position").bT("popup-menu-label")).bT("lite-popup-menu-label"), new Dz<aDh.a>(aCU2.brH().bua(), aDh.a.values(), a2 -> {
            aDh aDh2 = aCU2.brH();
            aDh2.a((aDh.a)((Object)a2));
            aCU2.a(aDh2);
            db.getInstance().eY().P(aCU2);
        }, aDh.a::getName).bT("popup-menu-dropdown")});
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
}

