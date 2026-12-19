/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  cj
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.bf;
import net.badlion.a.bg;
import net.badlion.a.bh;
import net.badlion.a.bi;

public class bj {
    private final bi fy;
    private final bh fz;
    private bg fA;
    private bg fB;
    private bg fC;
    private bf fD;

    public bj() {
        this(null, null);
    }

    public bj(bi bi2) {
        this(bi2, null);
    }

    public bj(bh bh2) {
        this(null, bh2);
    }

    public bj(bi bi2, bh bh2) {
        this.fy = bi2;
        this.fz = bh2;
        this.fA = null;
        this.fB = null;
        this.fC = null;
    }

    public bj a(bg bg2) {
        this.fA = bg2;
        return this;
    }

    public bj b(bg bg2) {
        this.fB = bg2;
        return this;
    }

    public bj c(bg bg2) {
        this.fC = bg2;
        return this;
    }

    public bj a(bf bf2) {
        this.fD = bf2;
        return this;
    }

    public float k(alz alz2) {
        if (this.fA != null) {
            return this.fA.e(alz2);
        }
        return 0.5f;
    }

    public float l(alz alz2) {
        if (this.fB != null) {
            return this.fB.e(alz2);
        }
        return 0.5f;
    }

    public float m(alz alz2) {
        if (this.fC != null) {
            return this.fC.e(alz2);
        }
        return 0.5f;
    }

    public int d(alz alz2) {
        if (this.fD != null) {
            return this.fD.d(alz2);
        }
        return 0;
    }

    public boolean b(alz alz2, wn wn2, cj cj2, adm adm2) {
        return this.fy == null || this.fy.a(alz2, wn2, cj2, adm2);
    }

    public List<cq> a(List<cq> list, alz alz2) {
        List<cq> list2 = this.fz != null ? this.fz.a(list, alz2) : new ArrayList<cq>(list);
        Iterator<cq> iterator = list2.iterator();
        while (iterator.hasNext()) {
            cq cq2 = iterator.next();
            if (this.fB == null) continue;
            float f2 = this.fB.e(alz2);
            if ((double)f2 < 0.5 && cq2 == cq.b) {
                iterator.remove();
                continue;
            }
            if (!((double)f2 > 0.5) || cq2 != cq.a) continue;
            iterator.remove();
        }
        return list2;
    }
}

