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
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.aCU;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class ki
extends qH {
    private final aCU Cf;
    private final MutableDouble Cl;
    private final Ah<?> Ck;
    private boolean Cj = false;

    public ki(aCU aCU2) {
        this.Cf = aCU2;
        this.Cl = new MutableDouble((double)aCU2.Cv() * 100.0);
        zu[] zuArray = new zu[3];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT("lite-popup-menu-header")).d(new zu[]{((Ah)new Ah(LC.b("Saturation Settings", new Object[0])).bT("popup-menu-header-title")).bT("lite-popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))});
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = ((Ah)new Ah(LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
        this.Ck = (Ah)new Ah(String.format(Locale.ROOT, "%d", this.Cl.intValue()) + "%").bT("popup-menu-right-text");
        zuArray2[1] = this.Ck;
        zuArray[1] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray2);
        zuArray[2] = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ir)new Ir((iq2, f2) -> {
            this.Cl.setValue((double)f2);
            this.Ck.ca(String.format(Locale.ROOT, "%d", this.Cl.intValue()) + "%");
            this.Cj = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider")});
        Object t2 = ((Ab)((Ab)new Ab().bT("popup-menu")).bT("lite-popup-menu")).d(zuArray);
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        super.tick();
        this.Cf.av(this.Cl.floatValue() / 100.0f);
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (this.Cj) {
            this.Cf.av(this.Cl.floatValue() / 100.0f);
            db.getInstance().eY().P(this.Cf);
        }
    }
}

