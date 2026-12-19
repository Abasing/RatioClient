/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.JD;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Xv;
import net.badlion.a.aeL;
import net.badlion.a.aeN;
import net.badlion.a.aeO;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.a.gP;
import net.badlion.a.nz;
import net.badlion.a.yM;
import net.badlion.a.zJ;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class ny
extends yM {
    private static int GZ = 0;
    private static int Ha = -1;
    private final zt Hb;
    private final zJ Hc;
    private final List<aeN> Hd;

    public ny(List<aeN> list) {
        if (Ha != list.size()) {
            GZ = 0;
            Ha = list.size();
        }
        aeN aeN2 = list.get(GZ);
        this.Hd = list;
        zu[] zuArray = new zu[2];
        zuArray[0] = new Aa("jei", aeN2.BB().getDisplayName() + LC.b(" Recipe", new Object[0]), new zu[0]);
        zu[] zuArray2 = new zu[3];
        this.Hb = (zt)((zt)new zt().bT("jei-crafting-grid")).l(this.d(aeN2));
        zuArray2[0] = this.Hb;
        zuArray2[1] = ((zu)new Ae(gP.xs).bx(true)).bT("jei-crafting-arrow");
        zu[] zuArray3 = new zu[1];
        this.Hc = new zJ(aeN2);
        zuArray3[0] = this.Hc;
        zuArray2[2] = ((Ab)new Ab().bT("jei-crafting-result")).d(zuArray3);
        zuArray[1] = ((Ab)new Ab().bT("jei-crafting-content-container")).d(zuArray2);
        Object t2 = ((zt)new zt().bT("jei-crafting-main-container")).d(zuArray);
        this.aM(true);
        this.zy().v((zu<?>)t2);
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
        this.qr();
        db.getInstance().fI().k(nz.class);
    }

    public ny(aeN aeN2) {
        this(ny.c(aeN2));
    }

    private static List<aeN> c(aeN aeN2) {
        ArrayList<aeN> arrayList = new ArrayList<aeN>();
        arrayList.add(aeN2);
        if (aeN2.avZ() != null) {
            arrayList.addAll(aeN2.avZ());
        }
        return arrayList;
    }

    @Override
    public boolean a(char c2, int n2, boolean bl2, boolean bl3) {
        if (this.sR().awe().mh() != Xv.a.KEY_UNKNOWN && this.sR().awe().aa(n2)) {
            JD jD2 = db.getInstance().fI().Ae();
            if (this.Hc == null || !this.Hc.Q(jD2.getX(), jD2.getY())) {
                for (zu<?> zu2 : this.Hb.getChildren()) {
                    for (zu<?> zu3 : zu2.getChildren()) {
                        if (((zJ)zu3).Q(jD2.getX(), jD2.getY())) break;
                    }
                }
            }
        }
        return super.a(c2, n2, bl2, bl3);
    }

    public zJ sQ() {
        return this.Hc;
    }

    private Collection<zu<?>> d(aeN aeN2) {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        for (int i2 = 0; i2 < 3; ++i2) {
            aeL aeL2 = aeN2.avY();
            for (int i3 = 0; i3 < 3; ++i3) {
                Object object;
                Object t2 = new Ab().bT("jei-crafting-grid-slot");
                if (n2 < aeL2.avT().length && i3 < aeL2.avU()) {
                    object = aeL2.avT()[n2];
                    if (object == null) {
                        ((zu)t2).y(new zJ(null));
                    } else {
                        String string = object.kC().aap() + "_" + object.aaI();
                        aeN aeN3 = this.sR().fI(string);
                        Object t3 = new zJ(aeN3 == null ? new aeN((Vg)object, null) : aeN3).bT("jei-crafting-item");
                        ((zu)t2).y((zu<?>)t3);
                    }
                    ++n2;
                } else {
                    object = new zJ(null).bT("jei-crafting-item");
                    ((zu)t2).y((zu<?>)object);
                }
                arrayList.add((zu<?>)t2);
            }
        }
        return arrayList;
    }

    @Override
    public void render() {
        if (!db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled()) {
            db.iW.s(0.0f, 0.0f, -100.0f);
            gI.a(0.0f, 0.0f, (float)db.minecraft.UH(), (float)db.minecraft.UI(), this.TW.HJ());
            db.iW.s(0.0f, 0.0f, 100.0f);
        }
        super.render();
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Hd.size() > 1 && this.zO() >= 30) {
            ++GZ;
            GZ %= this.Hd.size();
            db.getInstance().fI().o(ny.class);
            db.getInstance().fI().f(new ny(this.Hd));
        }
    }

    private aeO sR() {
        return db.getInstance().getWrapper().getActiveModProfile().getJustEnoughItems();
    }
}

