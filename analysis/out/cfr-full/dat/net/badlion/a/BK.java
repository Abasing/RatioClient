/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  afn
 *  afs
 *  agg
 *  agh
 *  agp
 *  agu
 *  ahb
 *  ahh
 *  ahn
 *  ahw
 *  aiv
 *  ajg
 *  aju
 *  akf
 *  akh
 *  als
 *  alz
 *  zy
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.badlion.a.bA;
import net.badlion.a.bB;
import net.badlion.a.bC;
import net.badlion.a.bj;
import net.badlion.a.bl;
import net.badlion.a.bm;
import net.badlion.a.bn;
import net.badlion.a.bo;
import net.badlion.a.bp;
import net.badlion.a.bq;
import net.badlion.a.br;
import net.badlion.a.bs;
import net.badlion.a.bt;
import net.badlion.a.bu;
import net.badlion.a.bv;
import net.badlion.a.bw;
import net.badlion.a.bx;
import net.badlion.a.by;
import net.badlion.a.bz;

public class bk {
    public static final bk fE = new bk();
    private final Map<Class<? extends afh>, bj> fF = new LinkedHashMap<Class<? extends afh>, bj>();
    private final Map<afh, bj> fG = new HashMap<afh, bj>();
    private final Map<zw, bj> fH = new HashMap<zw, bj>();

    private void dW() {
        this.fF.clear();
        this.fG.clear();
        this.fH.clear();
        bl bl2 = new bl(this);
        bv bv2 = new bv(this);
        bw bw2 = new bw(this);
        bx bx2 = new bx(this);
        by by2 = new by(this);
        bz bz2 = new bz(this);
        bA bA2 = new bA(this);
        bB bB2 = new bB(this);
        bC bC2 = new bC(this);
        bm bm2 = new bm(this);
        bn bn2 = new bn(this);
        bo bo2 = new bo(this);
        bp bp2 = new bp(this);
        bq bq2 = new bq(this);
        br br2 = new br(this);
        bs bs2 = new bs(this);
        bt bt2 = new bt(this);
        bu bu2 = new bu(this);
        this.a(ahw.class, new bj(bn2));
        this.a(afn.class, new bj(bp2));
        this.a(afs.class, new bj(bv2));
        this.a(agg.class, new bj(bw2));
        this.a(agh.class, new bj(bl2));
        this.a(agp.class, new bj(bv2));
        this.a(agu.class, new bj(bl2));
        this.a(ahb.class, new bj(bv2));
        this.a(ahn.class, new bj(br2));
        this.a(als.class, new bj(bw2));
        this.a(aiv.class, new bj(bv2));
        this.a(ajg.class, new bj(bo2));
        this.a(ahh.class, new bj().b(bB2).a(bu2));
        this.a(aju.class, new bj(bl2).b(bC2));
        this.a(akf.class, new bj(bp2));
        this.a(akh.class, new bj(bp2).b(bm2));
        this.a(afi.cf, new bj(bx2));
        this.a(afi.bN, new bj(bq2));
        this.a(afi.bG, new bj(bv2));
        this.a(afi.au, new bj(bp2));
        this.a(afi.ay, new bj(by2, bs2));
        this.a(afi.cq, new bj(bt2));
        this.a(afi.an, new bj(bz2));
        this.a((afh)afi.bR, new bj(bp2));
        this.a(afi.ax, new bj(bp2));
        this.a(zy.ce, new bj(bv2));
        this.a(zy.bb, new bj(bv2));
        this.a(afi.C, new bj(bA2));
        this.a(afi.bF, new bj(bA2));
        this.a((afh)afi.M, new bj(bA2));
        this.a((afh)afi.K, new bj(bA2));
        this.a((afh)((Object)afi.aY), new bj(bA2));
        this.a((afh)afi.ce, new bj(bA2));
        this.a(afi.cK, new bj(bA2));
        this.a(afi.cL, new bj(bA2));
    }

    private bj a(Class<? extends afh> clazz, bj bj2) {
        if (clazz == null || bj2 == null) {
            return null;
        }
        return this.fF.put(clazz, bj2);
    }

    private bj a(afh afh2, bj bj2) {
        if (afh2 == null || bj2 == null) {
            return null;
        }
        return this.fG.put(afh2, bj2);
    }

    private bj a(zw zw2, bj bj2) {
        if (zw2 == null || bj2 == null) {
            return null;
        }
        return this.fH.put(zw2, bj2);
    }

    public bj a(alz alz2, zx zx2) {
        zw zw2 = zx2.b();
        bj bj2 = this.fH.get(zw2);
        if (bj2 != null) {
            return bj2;
        }
        afh afh2 = alz2.c();
        bj bj3 = this.fG.get(afh2);
        if (bj3 != null) {
            return bj3;
        }
        for (Class<? extends afh> clazz : this.fF.keySet()) {
            if (!clazz.isInstance(afh2)) continue;
            return this.fF.get(clazz);
        }
        return null;
    }

    static {
        fE.dW();
    }
}

