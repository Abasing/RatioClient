/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.AO;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Wr;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.tV;
import net.badlion.a.tW;
import net.badlion.a.zt;
import net.badlion.a.zu;

public abstract class tU
extends qH {
    protected Aa<?> Oq;
    protected String title;
    protected String Or;
    protected String Os;
    private boolean Ot;

    public tU(String string, String string2, String string3) {
        this(string, string2, string3, false);
    }

    public tU(String string, String string2, String string3, boolean bl2) {
        this.title = string;
        this.Or = string2;
        this.Os = string3;
        this.Ot = bl2;
        this.aM(true);
    }

    protected void setup() {
        zu[] zuArray = new zu[1];
        zu[] zuArray2 = new zu[3];
        this.Oq = new Aa(this.title, new zu[0]).BU();
        zuArray2[0] = this.Oq;
        zuArray2[1] = ((Ab)new Ab().bT("replay-edit-popup-center-container")).l(this.wI());
        zuArray2[2] = ((Ab)new Ab().bT("replay-edit-popup-bottom-container")).l(this.wJ());
        zuArray[0] = ((zt)new zt().bT("replay-edit-popup-main-container" + (this.Ot ? "-corner" : ""))).d(zuArray2);
        zt zt2 = (zt)((zt)new zt().bT("replay-edit-popup-container" + (this.Ot ? "-corner" : ""))).d(zuArray);
        this.p(zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        db.minecraft.k((Wr)null);
    }

    public abstract Collection<zu<?>> wI();

    public Collection<zu<?>> wJ() {
        return Arrays.asList(((AO)new AO(this.Or).f(new tV(this))).bT("replay-edit-popup-button"), ((AO)new AO(this.Os).f(new tW(this))).bT("replay-edit-popup-button"));
    }

    public void wK() {
        this.close();
    }

    public void wL() {
        this.close();
    }
}

