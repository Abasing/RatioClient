/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.Gc;
import net.badlion.a.Kb;
import net.badlion.a.LC;
import net.badlion.a.Vg;
import net.badlion.a.Xv;
import net.badlion.a.apr;
import net.badlion.a.aps;
import net.badlion.a.apt;
import net.badlion.a.apu;
import net.badlion.a.db;
import net.badlion.a.oF;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class oE
extends yM {
    private static apt Ia;
    private boolean Ib = false;
    private final MutableBoolean Ic = new MutableBoolean(false);
    private final Aw Id;
    private Long Ie = 0L;
    public boolean If = false;

    public oE(Map<apt, apu> map) {
        this.aH(false);
        this.aI(false);
        zt zt2 = (zt)new zt().bT("sba-fw");
        zu[] zuArray = new zu[4];
        zuArray[0] = new Ah(LC.b("Click a warp point to travel there!", new Object[0])).bT("sba-fw-top-line");
        zuArray[1] = new Ah(LC.b("Must have the specific scroll unlocked.", new Object[0])).bT("sba-fw-second-line");
        zu[] zuArray2 = new zu[2];
        zuArray2[0] = new Ah(LC.b("Advanced Mode", new Object[0])).bT("sba-fw-toggle-text");
        this.Id = (Aw)new Aw(this.Ic, new oF(this)).bT("sba-fw-toggle");
        zuArray2[1] = this.Id;
        zuArray[2] = ((zt)new zt().bT("sba-fw-first-anchor")).d(zuArray2);
        zuArray[3] = ((zt)new zt().bT("sba-fw-second-anchor")).d(new zu[]{new Ah(LC.b("Double Warp", new Object[0])).bT("sba-fw-toggle-text"), new Aw(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyWarpMenuDoubleWarp).bT("sba-fw-toggle")});
        zt2.d(zuArray);
        float f2 = db.minecraft.UI() - 200;
        f2 -= f2 % 100.0f;
        float f3 = f2 / 8.0f * 12.0f;
        float f4 = db.minecraft.UH();
        if (f3 > f4) {
            f3 = f4;
            f3 -= f3 % 100.0f;
            f2 = f3 / 12.0f * 8.0f;
        }
        Kb kb2 = db.getInstance().fu().hy();
        zt zt3 = (zt)((zt)new zt().p(f3 /= kb2.getScaleFactor(), f2 /= kb2.getScaleFactor())).bT("sba-fw-island-anchor");
        EnumMap<aps, apu> enumMap = new EnumMap<aps, apu>(aps.class);
        for (Map.Entry<apt, apu> entry : map.entrySet()) {
            aps aps2 = entry.getKey().getIsland();
            apu apu2 = (apu)((Object)enumMap.get((Object)aps2));
            apu apu3 = entry.getValue();
            if (apu2 != null && apu3.ordinal() <= apu2.ordinal()) continue;
            enumMap.put(aps2, apu3);
        }
        for (Map.Entry<apt, apu> entry : enumMap.entrySet()) {
            float f5 = ((aps)((Object)entry.getKey())).getX();
            float f6 = ((aps)((Object)entry.getKey())).getY();
            float f7 = ((aps)((Object)entry.getKey())).getW();
            float f8 = ((aps)((Object)entry.getKey())).getH();
            zt3.y((zu)((Gc)new Gc((aps)((Object)entry.getKey()), entry.getValue(), map).n(f5, f6)).p(f7, f8 *= (f7 *= f3)));
        }
        this.c(zt3, zt2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void render() {
        db.iY.i(0, 0, db.minecraft.UH(), db.minecraft.UI(), -1072689136, -804253680);
        super.render();
    }

    @Override
    public void tick() {
        super.tick();
        if (db.minecraft.US() != null && db.minecraft.US().afN() && !this.Ib) {
            Vg vg2 = db.minecraft.US().afP().cJ(50);
            if (!vg2.isEmpty() && apr.bFG) {
                this.If = true;
                if (vg2.aaW()) {
                    this.Ib = true;
                    this.Ic.setValue(true);
                } else if (vg2.aaX()) {
                    this.Ib = true;
                    this.Ic.setValue(false);
                }
                this.Id.L(this.Ic);
            } else {
                this.If = false;
            }
        }
    }

    public boolean tw() {
        return this.Ie + 350L > System.currentTimeMillis();
    }

    public static apt tx() {
        return Ia;
    }

    public static void a(apt apt2) {
        Ia = apt2;
    }

    public MutableBoolean ty() {
        return this.Ic;
    }

    @Override
    public boolean a(char c2, int n2, boolean bl2, boolean bl3) {
        if (n2 == db.jG.j(Xv.a.KEY_ESCAPE)) {
            db.minecraft.UP().Zi();
            if (this.isOpen()) {
                this.close(false);
            }
            return true;
        }
        return false;
    }

    static /* synthetic */ boolean a(oE oE2) {
        return oE2.Ib;
    }

    static /* synthetic */ Long a(oE oE2, Long l2) {
        oE2.Ie = l2;
        return oE2.Ie;
    }
}

