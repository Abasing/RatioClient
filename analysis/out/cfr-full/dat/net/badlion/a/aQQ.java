/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.badlion.a;

import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.Vk;
import net.badlion.a.WY;
import net.badlion.a.XG;
import net.badlion.a.Xv;
import net.badlion.a.Yj;
import net.badlion.a.ais;
import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.r;

public class aqq
extends aqh {
    private final Set<Vk> bOo = Sets.newHashSet();
    private boolean bOp = false;
    private int bOq = 0;
    private int bOr = 0;
    private boolean bOs = false;
    private Vg bOt = null;
    private Vk bOu = null;
    private long hu = 0L;

    public aqq(aqg aqg2) {
        super(aqg2);
    }

    @Override
    public void end() {
        if (this.bOs) {
            if (this.bOp && this.bOo.size() > 1) {
                this.bNS.aWf().L(-999, (this.bOr & 3) << 2, 5);
                UZ uZ2 = (UZ)db.minecraft.UP().Zb();
                for (Vk vk2 : this.bOo) {
                    int n2 = vk2.kX();
                    if (db.getInstance().fr().is1_16AndUp() && vk2 != uZ2.cK(vk2.abs())) {
                        n2 = vk2.abs() + uZ2.ZR() - 9;
                        if (vk2.abs() < 9) {
                            n2 = vk2.abs() + uZ2.ZR() + 27;
                        }
                    }
                    this.bNS.aWf().L(n2, 1 | (this.bOr & 3) << 2, 5);
                }
                this.bNS.aWf().L(-999, 2 | (this.bOr & 3) << 2, 5);
            }
            if (!this.aWr().mT()) {
                this.bOs = false;
            }
            this.bOp = false;
            this.bOo.clear();
        }
    }

    public int a(String string, int n2, int n3, List<Vg> list) {
        return this.a(string, n2, n3, list, false);
    }

    public int a(String string, int n2, int n3, List<Vg> list, boolean bl2) {
        int n4 = 164;
        int n5 = 18 * list.size() / 9 + 2;
        int n6 = 0;
        if (string != null) {
            n5 += 10;
            n6 = 10;
        }
        if (this.aWj().G(n2, n3, n4, n5)) {
            return -1;
        }
        int n7 = !bl2 ? this.bNS.C(n2, n3, n4, n5) : -1;
        this.bNS.z(n2, n3, n4, n5);
        if (string != null) {
            this.bNS.b((Object)((Object)WY.DARK_GRAY) + string, n2 + 2, n3 + 2, false);
        }
        for (int i2 = 0; i2 < (int)Math.ceil((double)list.size() / 9.0); ++i2) {
            for (int i3 = 0; i3 < 9; ++i3) {
                int n8 = i3 + i2 * 9;
                if (n8 >= list.size()) continue;
                Vg vg2 = list.get(n8);
                int n9 = n2 + 2 + i3 * 18;
                int n10 = n3 + 2 + i2 * 18 + n6;
                if (this.aWd().bNY) {
                    this.bNS.A(n9, n10, 16, 16);
                }
                this.bNS.a(vg2, n9, n10, true);
            }
        }
        return n7;
    }

    public void a(String string, int n2, int n3, List<Vk> list, boolean bl2, boolean bl3) {
        int n4 = 164;
        int n5 = 18 * list.size() / 9 + 2;
        int n6 = 0;
        if (string != null) {
            n5 += 10;
            n6 = 10;
        }
        if (this.aWj().G(n2, n3, n4, n5)) {
            return;
        }
        if (this.aWd().bNY) {
            this.bNS.z(n2, n3, n4, n5);
            if (string != null) {
                this.bNS.b((Object)((Object)WY.DARK_GRAY) + string, n2 + 2, n3 + 2, false);
            }
        }
        if (bl2 && bl3) {
            ais.bhk.fn(-1);
            if (!ais.bhk.aEZ()) {
                ais.bhk.a((Vk)null);
            }
        }
        for (int i2 = 0; i2 < (int)Math.ceil((double)list.size() / 9.0); ++i2) {
            for (int i3 = 0; i3 < 9; ++i3) {
                Vg vg2;
                int n7;
                int n8;
                int n9 = i3 + i2 * 9;
                if (n9 >= list.size()) continue;
                Vk vk2 = list.get(n9);
                Vg vg3 = vk2.la();
                int n10 = n2 + 2 + i3 * 18;
                int n11 = n3 + 2 + i2 * 18 + n6;
                if (this.aWd().bNY) {
                    this.bNS.A(n10, n11, 16, 16);
                }
                String string2 = null;
                if (bl2) {
                    Vg vg4 = db.minecraft.UP().YF().abj();
                    if (this.bOp && this.bOo.size() > 1 && this.bOo.contains(vk2) && !vg4.isEmpty()) {
                        if (this.bOo.size() == 1) {
                            return;
                        }
                        if (this.a(vk2, vg4, false)) {
                            vg3 = vg4.aaL();
                            this.a(this.bOr, vg3, vk2.la().getStackSize());
                            if (vg3.getStackSize() > vg3.getMaxStackSize()) {
                                string2 = (Object)((Object)WY.YELLOW) + "" + vg3.getMaxStackSize();
                                vg3.cQ(vg3.getMaxStackSize());
                            }
                            if (vg3.getStackSize() > vk2.n(vg3)) {
                                string2 = (Object)((Object)WY.YELLOW) + "" + vk2.n(vg3);
                                vg3.cQ(vk2.n(vg3));
                            }
                        } else {
                            this.bOo.remove(vk2);
                            this.aWx();
                        }
                    }
                }
                int n12 = this.bNS.a(vg3, n10, n11, true);
                if (string2 != null) {
                    n8 = n2 + 17 - this.bNS.cq(string2);
                    n7 = n3 + 9;
                    db.iW.s(0.0f, 0.0f, 60.0f);
                    this.bNS.b(string2, n8, n7, true);
                    db.iW.s(0.0f, 0.0f, -60.0f);
                }
                if (bl2) {
                    if (this.bNS.D(n10, n11, 16, 16) && this.aWr().mT()) {
                        Vg vg5 = db.minecraft.UP().YF().abj();
                        if (!this.bOp && !vg5.isEmpty()) {
                            this.bOp = true;
                            this.bOo.clear();
                            if (db.minecraft.cG(0)) {
                                this.bOr = 0;
                            } else if (db.minecraft.cG(1)) {
                                this.bOr = 1;
                            }
                        }
                        if (this.bOp && vg5.getStackSize() > this.bOo.size() && this.a(vk2, vg5, false)) {
                            this.bOo.add(vk2);
                            this.aWx();
                        }
                    }
                    if (this.bOp && this.bOo.contains(vk2)) {
                        this.bNS.f(n10, n11, 16, 16, -2130706434);
                    }
                }
                if (bl2 && bl3) {
                    ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                    n7 = vk2.abs();
                    if (n7 <= 8) {
                        n7 += 36;
                    }
                    if (ais2.aDA().contains(n7) && ais2.aCE()) {
                        db.iW.color(1.0f, 1.0f, 1.0f, 0.5f);
                        db.iW.adZ();
                        db.minecraft.UM().q(r.blm);
                        db.iY.c(n10, n11, 0.0f, 0.0f, 16, 16, 16.0f, 16.0f);
                        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        db.iW.aea();
                    }
                    if (this.bNS.D(n10, n11, 16, 16)) {
                        ais.bhk.fn(n7);
                    }
                }
                if (bl2 && this.bNS.aWf().afN() && this.bNS.D(n10, n11, 16, 16)) {
                    this.bNS.aWf().setHoveredSlot(vk2.kX());
                }
                if (!bl2 || n12 == -1 || !this.bNS.aWf().afN() || this.bOp && this.bOo.size() > 1) continue;
                n8 = vk2.kX();
                if (db.getInstance().fr().is1_16AndUp() && bl3) {
                    UZ uZ2 = (UZ)db.minecraft.UP().Zb();
                    n8 = n9;
                    n8 += uZ2.ZR();
                }
                if (this.bOu == vk2 && System.currentTimeMillis() - this.hu < 250L) {
                    if (this.aWs().isShiftDown()) {
                        if (vk2.abt() != null && this.bOt != null && !this.bOt.isEmpty()) {
                            for (int i4 = 0; i4 < (int)Math.ceil((double)list.size() / 9.0); ++i4) {
                                for (int i5 = 0; i5 < 9; ++i5) {
                                    int n13 = i5 + i4 * 9;
                                    if (n13 >= list.size()) continue;
                                    Vk vk3 = list.get(n13);
                                    int n14 = vk3.kX();
                                    if (db.getInstance().fr().is1_16AndUp() && bl3) {
                                        UZ uZ3 = (UZ)db.minecraft.UP().Zb();
                                        n14 = n13;
                                        n14 += uZ3.ZR();
                                    }
                                    if (!vk3.abu() || !this.a(vk3, this.bOt, true)) continue;
                                    this.bNS.aWf().L(n14, n12, Yj.QUICK_MOVE.ordinal());
                                }
                            }
                        }
                    } else {
                        this.bNS.aWf().L(n8, n12, Yj.PICKUP_ALL.ordinal());
                    }
                    this.hu = 0L;
                    continue;
                }
                int n15 = Yj.PICKUP.ordinal();
                if (db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT)) {
                    n15 = Yj.QUICK_MOVE.ordinal();
                }
                if (!(vg2 = db.minecraft.UP().YF().abj()).isEmpty()) {
                    this.bOt = vk2.la().aaL();
                    this.bOu = vk2;
                }
                this.bNS.aWf().L(n8, n12, n15);
                this.hu = System.currentTimeMillis();
            }
        }
    }

    private boolean a(Vk vk2, Vg vg2, boolean bl2) {
        boolean bl3;
        boolean bl4 = bl3 = vk2 == null || !vk2.abu();
        if (vk2 != null && vk2.abu() && vg2 != null && vg2.l(vk2.la()) && this.a(vk2.la(), vg2)) {
            bl3 |= vk2.la().getStackSize() + (bl2 ? 0 : vg2.getStackSize()) <= vg2.getMaxStackSize();
        }
        return bl3;
    }

    private boolean a(Vg vg2, Vg vg3) {
        return vg2 == null && vg3 == null || vg2 != null && vg3 != null && (vg2.aaN() != null || vg3.aaN() == null) && (vg2.aaN() == null || vg2.aaN().equals(vg3.aaN()));
    }

    private void aWx() {
        Vg vg2 = db.minecraft.UP().YF().abj();
        if (!vg2.isEmpty() && this.bOp) {
            this.bOq = vg2.getStackSize();
            for (Vk vk2 : this.bOo) {
                Vg vg3 = vg2.aaL();
                int n2 = vk2.la().getStackSize();
                this.a(this.bOr, vg3, n2);
                if (vg3.getStackSize() > vg3.getMaxStackSize()) {
                    vg3.cQ(vg3.getMaxStackSize());
                }
                if (vg3.getStackSize() > vk2.n(vg3)) {
                    vg3.cQ(vk2.n(vg3));
                }
                this.bOq -= vg3.getStackSize() - n2;
            }
        }
    }

    private void a(int n2, Vg vg2, int n3) {
        switch (n2) {
            case 0: {
                vg2.cQ(XG.cx((float)vg2.getStackSize() / (float)this.bOo.size()));
                break;
            }
            case 1: {
                vg2.cQ(1);
            }
        }
        vg2.cQ(vg2.getStackSize() + n3);
    }

    public int aWy() {
        if (this.bOp && this.bOo.size() > 1) {
            return this.bOq;
        }
        return -1;
    }

    public boolean aWz() {
        return this.bOp;
    }

    public void ga(boolean bl2) {
        this.bOs = bl2;
    }
}

