/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  arm
 *  cj
 *  cj$a
 *  ff
 *  is
 *  is$a
 *  org.apache.logging.log4j.LogManager
 *  wm
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.Yc;
import net.badlion.a.aOu;
import net.badlion.a.aQG;
import net.badlion.a.aY;
import net.badlion.a.awE;
import net.badlion.a.awI;
import net.badlion.a.awP;
import net.badlion.a.bY;
import net.badlion.a.bZ;
import net.badlion.a.bb;
import net.badlion.a.be;
import net.badlion.a.bj;
import net.badlion.a.bk;
import net.badlion.a.ce;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;

public class aZ
implements awI {
    public static final aZ fq = new aZ();
    private final ave minecraft = ave.A();
    private boolean fr = false;
    private ce fs = null;
    private byte[][][] ft = null;
    private Map<cj, Integer> fu = new HashMap<cj, Integer>();

    @Override
    public boolean dU() {
        this.fr = !this.fr && this.fs != null;
        return this.fr;
    }

    @Override
    public boolean dV() {
        return this.fr;
    }

    @Override
    public void a(awP awP2) {
        this.fr = false;
        this.fs = (ce)awP2;
        this.refresh();
    }

    @Override
    public boolean a(Yc yc2, UP uP2) {
        adm adm2 = ((aQG)yc2).bJN();
        wn wn2 = ((aOu)uP2).bJf();
        if (adm2 instanceof bdb && wn2 instanceof bew) {
            return this.a((bdb)adm2, (bew)wn2);
        }
        return false;
    }

    @Override
    public void refresh() {
        this.ft = this.fs != null ? new byte[this.fs.eh().getWidth()][this.fs.U()][this.fs.eh().getLength()] : (byte[][][])null;
        this.fu.clear();
    }

    private boolean a(bdb bdb2, bew bew2) {
        awE awE2 = db.getInstance().getWrapper().getActiveModProfile().getSchematica();
        double d2 = awE.ckV.x - (double)this.fs.em().getX();
        double d3 = awE.ckV.y - (double)this.fs.em().getY();
        double d4 = awE.ckV.z - (double)this.fs.em().getZ();
        int n2 = (int)Math.floor(d2);
        int n3 = (int)Math.floor(d3);
        int n4 = (int)Math.floor(d4);
        int n5 = awE2.placeDistance.intValue();
        int n6 = Math.max(0, n2 - n5);
        int n7 = Math.min(this.fs.eh().getWidth() - 1, n2 + n5);
        int n8 = Math.max(0, n3 - n5);
        int n9 = Math.min(this.fs.U() - 1, n3 + n5);
        int n10 = Math.max(0, n4 - n5);
        int n11 = Math.min(this.fs.eh().getLength() - 1, n4 + n5);
        if (n6 > n7 || n8 > n9 || n10 > n11) {
            return false;
        }
        int n12 = bew2.bi.c;
        boolean bl2 = bew2.av();
        switch (this.fs.ej()) {
            case ALL: {
                break;
            }
            case SINGLE_LAYER: {
                if (this.fs.el() > n9 || this.fs.el() < n8) {
                    return false;
                }
                n8 = n9 = this.fs.el();
                break;
            }
            case ALL_BELOW: {
                if (this.fs.el() < n8) {
                    return false;
                }
                n9 = this.fs.el();
            }
        }
        this.a(bew2, true);
        double d5 = (double)this.minecraft.c.d() - 0.1;
        double d6 = d5 * d5;
        for (cj.a a2 : cj.b((cj)new cj(n6, n8, n10), (cj)new cj(n7, n9, n11))) {
            if (a2.d(d2, d3, d4) > d6) continue;
            try {
                if (!this.a(awE2, bdb2, bew2, (cj)a2)) continue;
                return this.a(bew2, n12, bl2, true);
            }
            catch (Exception exception) {
                LogManager.getLogger().error("Could not place block!", (Throwable)exception);
                return this.a(bew2, n12, bl2, false);
            }
        }
        return this.a(bew2, n12, bl2, true);
    }

    private boolean a(bew bew2, int n2, boolean bl2, boolean bl3) {
        bew2.bi.c = n2;
        this.a(bew2, bl2);
        return bl3;
    }

    private boolean a(awE awE2, bdb bdb2, bew bew2, cj cj2) {
        int n2;
        int n3;
        int n4 = cj2.n();
        if (this.ft[n4][n3 = cj2.o()][n2 = cj2.p()] > 0) {
            byte[] byArray = this.ft[n4][n3];
            int n5 = n2;
            byArray[n5] = (byte)(byArray[n5] - 1);
            return false;
        }
        int n6 = this.fs.em().getX() + n4;
        int n7 = this.fs.em().getY() + n3;
        int n8 = this.fs.em().getZ() + n2;
        cj cj3 = new cj(n6, n7, n8);
        alz alz2 = this.fs.p(cj2);
        alz alz3 = bdb2.p(cj3);
        afh afh2 = alz3.c();
        if (bY.a(alz2, alz3)) {
            bb bb2 = be.fw.e(afh2);
            if (bb2 != null) {
                this.ft[n4][n3][n2] = (byte)awE2.timeout.intValue();
                Integer n9 = this.fu.get(cj3);
                if (n9 == null) {
                    n9 = 0;
                } else if (n9 >= 10) {
                    return false;
                }
                LogManager.getLogger().trace("Trying to sync block at {} {}", (Object)cj3, (Object)n9);
                boolean bl2 = bb2.a(bew2, this.fs, cj2, bdb2, cj3);
                if (bl2) {
                    this.fu.put(cj3, n9 + 1);
                }
                return bl2;
            }
            return false;
        }
        if (awE2.destroyBlocks.isTrue() && !bdb2.d(cj3) && this.minecraft.c.h()) {
            this.minecraft.c.b(cj3, cq.a);
            this.ft[n4][n3][n2] = (byte)awE2.timeout.intValue();
            return !awE2.destroyInstantly.isTrue();
        }
        if (this.fs.d(cj2)) {
            return false;
        }
        if (!afh2.a((adm)bdb2, cj3)) {
            return false;
        }
        zx zx2 = bZ.a(alz2, this.fs, cj2);
        if (zx2 == null || zx2.b() == null) {
            LogManager.getLogger().debug("{} is missing a mapping!", (Object)alz2);
            return false;
        }
        if (this.a(awE2, bdb2, bew2, cj3, alz2, zx2)) {
            this.ft[n4][n3][n2] = (byte)awE2.timeout.intValue();
            return !awE2.placeInstantly.isTrue();
        }
        return false;
    }

    private boolean a(adm adm2, cj cj2, cq cq2) {
        cj cj3 = cj2.a(cq2);
        alz alz2 = adm2.p(cj3);
        afh afh2 = alz2.c();
        return afh2 != null && afh2.t() != arm.a && !(afh2 instanceof ahv) && !afh2.a(adm2, cj3);
    }

    private List<cq> a(awE awE2, adm adm2, cj cj2) {
        if (!awE2.placeAdjacent.isTrue()) {
            return Arrays.asList(cq.n);
        }
        ArrayList<cq> arrayList = new ArrayList<cq>();
        for (cq cq2 : cq.n) {
            if (!this.a(adm2, cj2, cq2)) continue;
            arrayList.add(cq2);
        }
        return arrayList;
    }

    private boolean a(awE awE2, bdb bdb2, bew bew2, cj cj2, alz alz2, zx zx2) {
        int n2;
        float f2;
        float f3;
        float f4;
        cq cq2;
        if (zx2.b() instanceof yv) {
            return false;
        }
        bj bj2 = bk.fE.a(alz2, zx2);
        if (bj2 != null && !bj2.b(alz2, bew2, cj2, bdb2)) {
            return false;
        }
        List<cq> list = this.a(awE2, bdb2, cj2);
        if (list.size() == 0) {
            return false;
        }
        if (bj2 != null) {
            List<cq> list2 = bj2.a(list, alz2);
            if (list2.size() == 0) {
                return false;
            }
            cq2 = list2.get(0);
            f4 = bj2.k(alz2);
            f3 = bj2.l(alz2);
            f2 = bj2.m(alz2);
            n2 = bj2.d(alz2);
        } else {
            cq2 = list.get(0);
            f4 = 0.5f;
            f3 = 0.5f;
            f2 = 0.5f;
            n2 = 0;
        }
        if (!this.a(awE2, bew2.bi, zx2)) {
            return false;
        }
        return this.a(awE2, bdb2, bew2, cj2, cq2, f4, f3, f2, n2);
    }

    private boolean a(awE awE2, bdb bdb2, bew bew2, cj cj2, cq cq2, float f2, float f3, float f4, int n2) {
        zx zx2 = bew2.bZ();
        if (!this.minecraft.c.h() && zx2 != null && zx2.b <= n2) {
            return false;
        }
        cj cj3 = cj2.a(cq2);
        cq cq3 = cq2.d();
        aui aui2 = new aui((float)cj3.n() + f2, (float)cj3.o() + f3, (float)cj3.p() + f4);
        boolean bl2 = this.a(awE2, bdb2, bew2, zx2, cj3, cq3, aui2);
        for (int i2 = 0; bl2 && i2 < n2; ++i2) {
            bl2 = this.a(awE2, bdb2, bew2, zx2, cj3, cq3, aui2);
        }
        if (zx2 != null && zx2.b == 0 && bl2) {
            bew2.bi.a[bew2.bi.c] = null;
        }
        return bl2;
    }

    private boolean a(awE awE2, bdb bdb2, bew bew2, zx zx2, cj cj2, cq cq2, aui aui2) {
        boolean bl2;
        if (awE2.headRotationEnabled.isTrue()) {
            aY.b(aui2, bew2);
        }
        if (bl2 = this.minecraft.c.a(bew2, bdb2, zx2, cj2, cq2, aui2)) {
            bew2.bw();
        }
        return bl2;
    }

    private void a(bew bew2, boolean bl2) {
        bew2.c(bl2);
        bew2.a.a((ff)new is((pk)bew2, bl2 ? is.a.a : is.a.b));
    }

    private boolean a(awE awE2, wm wm2, zx zx2) {
        return this.a(awE2, wm2, zx2, true);
    }

    private boolean a(awE awE2, wm wm2, zx zx2, boolean bl2) {
        int n2 = this.a(wm2, zx2);
        if (this.minecraft.c.h() && (n2 < 0 || n2 >= 9) && awE2.clf.size() > 0) {
            wm2.c = this.a(awE2);
            wm2.a(wm2.c, zx2.k());
            this.minecraft.c.a(wm2.a(wm2.c), 36 + wm2.c);
            return true;
        }
        if (n2 >= 0 && n2 < 9) {
            wm2.c = n2;
            return true;
        }
        if (bl2 && n2 >= 9 && n2 < 36 && this.a(awE2, n2)) {
            return this.a(awE2, wm2, zx2, false);
        }
        return false;
    }

    private int a(wm wm2, zx zx2) {
        for (int i2 = 0; i2 < wm2.a.length; ++i2) {
            if (wm2.a[i2] == null || !wm2.a[i2].a(zx2)) continue;
            return i2;
        }
        return -1;
    }

    private boolean a(awE awE2, int n2) {
        if (awE2.clf.size() > 0) {
            int n3 = this.a(awE2);
            this.k(n2, n3);
            return true;
        }
        return false;
    }

    private int a(awE awE2) {
        Integer n2 = awE2.clf.poll();
        if (n2 == null) {
            return 8;
        }
        int n3 = n2 % 9;
        awE2.clf.offer(n3);
        return n3;
    }

    private void k(int n2, int n3) {
        this.minecraft.c.a(this.minecraft.h.bj.d, n2, n3, 2, this.minecraft.h);
    }
}

