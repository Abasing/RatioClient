/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.alj;
import net.badlion.a.alw;
import net.badlion.clientcommon.util.p;

public class ama {
    private final p bwH;
    private final p bwI;
    private final alw bwJ;

    public ama(double d2, double d3, alw alw2) {
        this.bwH = new p(d2, p.a.LINEAR);
        this.bwI = new p(d3, p.a.LINEAR);
        this.bwJ = alw2;
    }

    public static ama a(int n2, int n3, alw alw2) {
        return new ama(n2 * 32 + alw2.bvj.x(), n3 * 32 + alw2.bvj.y(), alw2);
    }

    public double aMa() {
        return this.bwH.getValue();
    }

    public double aMb() {
        return this.bwI.getValue();
    }

    public void J(double d2) {
        this.bwH.d(d2, 0L);
    }

    public void K(double d2) {
        this.bwI.d(d2, 0L);
    }

    public void b(double d2, long l2) {
        this.bwH.d(d2, l2);
    }

    public void c(double d2, long l2) {
        this.bwI.d(d2, l2);
    }

    public int aMc() {
        return (int)((this.bwH.getValue() - (double)this.bwJ.bvj.x()) / 32.0);
    }

    public int aMd() {
        return (int)((this.bwI.getValue() - (double)this.bwJ.bvj.y()) / 32.0);
    }

    public double b(alj alj2) {
        int n2 = this.bwJ.aKT();
        int n3 = this.bwJ.aKU();
        double d2 = 0.0;
        if (n3 > n2) {
            d2 += 0.5 / (double)n2;
        }
        double d3 = (this.bwH.getValue() - (double)this.bwJ.bvj.x()) / 32.0;
        return (d2 + d3 / (double)Math.max(n2, n3)) * (100.0 - alj2.aKz() * 2.0);
    }

    public double c(alj alj2) {
        int n2 = this.bwJ.aKT();
        int n3 = this.bwJ.aKU();
        double d2 = 0.0;
        if (n2 > n3) {
            d2 += 0.5 / (double)n3;
        }
        double d3 = (this.bwI.getValue() - (double)this.bwJ.bvj.y()) / 32.0;
        return (d2 + d3 / (double)Math.max(n2, n3)) * (100.0 - alj2.aKz() * 2.0);
    }

    public boolean equals(Object object) {
        return object instanceof ama && ((ama)object).aMc() == this.aMc() && ((ama)object).aMd() == this.aMd();
    }
}

