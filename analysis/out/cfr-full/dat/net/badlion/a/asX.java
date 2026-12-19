/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.UX;
import net.badlion.a.UY;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vn;
import net.badlion.a.WY;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.XX;
import net.badlion.a.Xl;
import net.badlion.a.asO;
import net.badlion.a.asQ;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aY;
import net.badlion.clientcommon.util.ab;

public class asX {
    private static final aY<XX> bYl = aY.v(() -> db.minecraft.UW().d(UX.OAK_PLANKS));
    private static final aY<XX> bYm = aY.v(() -> db.minecraft.UW().d(UX.STONE));
    private static final aY<XX> bYn = aY.v(() -> db.minecraft.UW().d(UX.DIRT));
    private static final aY<XX> bYo = aY.v(() -> db.minecraft.UW().d(UX.HAY_BLOCK));
    private static final aY<XX> bYp = aY.v(() -> db.minecraft.UW().d(db.getInstance().fr().is1_14AndUp() ? UX.SEAGRASS : UX.LEAVES));
    private static final DecimalFormat bJk = new DecimalFormat("#.##");
    private asQ survival;

    public void c(asQ asQ2) {
        this.survival = asQ2;
    }

    public void d(Vg vg2, List<Xl> list) {
        float f2;
        int n2;
        boolean bl2 = db.minecraft.getGameSettings().ahq();
        Wr wr2 = db.minecraft.US();
        ArrayList<Xl> arrayList = new ArrayList<Xl>();
        if (this.survival.bbI().isTrue() && vg2.abf()) {
            n2 = vg2.abg();
            arrayList.add(ab.a(LC.b("{0} Harvest Level", " " + n2), WY.DARK_GREEN));
        }
        if (this.survival.bbJ().isTrue() && (f2 = this.am(vg2)) > 0.0f) {
            arrayList.add(ab.a(LC.b("{0} Mining Efficiency", " " + f2), WY.DARK_GREEN));
        }
        if ((this.survival.bbD().isTrue() || wr2 != null && wr2.afJ() == Wk.ENCHANTMENT && this.survival.bbH().isTrue()) && !vg2.aaR() && (n2 = vg2.kC().k(vg2)) > 0) {
            arrayList.add(ab.a(LC.b("{0} Enchantability", " " + n2), WY.DARK_GREEN));
            if (this.survival.bbK().isTrue() && wr2 != null && wr2.afJ() == Wk.ENCHANTMENT) {
                for (int i2 = 0; i2 <= 2; ++i2) {
                    arrayList.add(ab.mp(LC.b("Enchant Level {0}", "" + (i2 + 1))));
                    asO.b b2 = asO.b(vg2, i2);
                    for (Map.Entry<asO.a, Float> entry : b2.bbp().entrySet()) {
                        int n3 = entry.getKey().getLevel();
                        arrayList.add(ab.mp(entry.getKey().bbo().cL(n3).ajq() + " " + bJk.format(entry.getValue()) + "%"));
                    }
                }
            }
        }
        if ((this.survival.bbE().isTrue() || wr2 != null && wr2.afJ() == Wk.ANVIL && this.survival.bbL().isTrue()) && (n2 = vg2.abi()) > 0) {
            arrayList.add(ab.a(" " + LC.b("Repair Cost {0}", n2), WY.DARK_GREEN));
        }
        if (this.survival.bbG().isTrue() && !bl2 && vg2.aaT() && (vg2.aaS() || this.survival.bbF().isTrue())) {
            arrayList.add(ab.p("item.durability", new Object[]{vg2.aaH() - vg2.aaI(), vg2.aaH(), WY.WHITE}));
        }
        if (!arrayList.isEmpty()) {
            n2 = this.a(bl2, list.size(), vg2);
            list.addAll(n2, arrayList);
        }
    }

    private float am(Vg vg2) {
        int n2;
        Ve ve2 = vg2.kC();
        XX xX2 = null;
        float f2 = 0.0f;
        if (ve2.a(Vn.PICKAXE)) {
            xX2 = bYm.get();
        } else if (ve2.a(Vn.AXE)) {
            xX2 = bYl.get();
        } else if (ve2.a(Vn.HOE)) {
            xX2 = bYo.get();
        } else if (ve2.a(Vn.SHOVEL)) {
            xX2 = bYn.get();
        } else if (ve2.a(Vn.SHEARS)) {
            xX2 = bYp.get();
        } else if (ve2.a(Vn.TIERED_ITEM)) {
            f2 = vg2.abh();
        }
        if (xX2 != null) {
            f2 = vg2.a(xX2);
        }
        if (f2 > 1.0f && (n2 = vg2.b(UY.EFFICIENCY)) > 0) {
            f2 += (float)(n2 * n2 + 1);
        }
        return f2;
    }

    private int a(boolean bl2, int n2, Vg vg2) {
        int n3 = 0;
        if (bl2) {
            ++n3;
            if (vg2.aaM()) {
                ++n3;
            }
            if (vg2.aaS()) {
                ++n3;
            }
        }
        return Math.max(0, n2 - n3);
    }
}

