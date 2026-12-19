/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import net.badlion.a.eS;
import net.badlion.clientcommon.util.az;

public class aub {
    private int button;
    private az showDecimal;
    private List<Long> cgI = new LinkedList<Long>();
    private double cgJ = 0.0;
    private Queue<Double> cgK = new LinkedList<Double>();
    private double cgL = 0.0;

    public aub(int n2, az az2) {
        this.button = n2;
        this.showDecimal = az2;
    }

    public void a(eS eS2) {
        if (eS2.kI() == this.button) {
            this.cgI.add(System.currentTimeMillis());
            if (this.showDecimal.booleanValue()) {
                int n2 = this.cgI.size();
                if (n2 > 1) {
                    long l2 = this.cgI.get(n2 - 1) - this.cgI.get(0);
                    if (l2 > 0L) {
                        double d2 = 1000.0 / (double)l2 * (double)n2 - 1.0;
                        this.cgK.add(d2);
                    }
                } else if (n2 == 1) {
                    this.cgJ = 1.0;
                }
                if (this.cgK.size() > 3) {
                    this.cgK.poll();
                }
                double d3 = 0.0;
                Iterator iterator = this.cgK.iterator();
                while (iterator.hasNext()) {
                    double d4 = (Double)iterator.next();
                    d3 += d4;
                }
                this.cgJ += ((d3 /= (double)this.cgK.size()) - this.cgJ) * 0.25;
                if (Double.isNaN(this.cgJ) || Double.isInfinite(this.cgJ)) {
                    this.cgJ = 0.0;
                }
                this.cgL = this.cgJ;
            }
        }
    }

    public void Cz() {
        long l2 = System.currentTimeMillis();
        ListIterator<Long> listIterator = this.cgI.listIterator();
        while (listIterator.hasNext()) {
            long l3 = listIterator.next();
            if (l2 - l3 <= 1000L) continue;
            listIterator.remove();
        }
        if (this.showDecimal.booleanValue() && this.cgI.isEmpty() && this.cgJ > 0.0) {
            this.bhF();
            double d2 = this.cgL - this.cgJ;
            this.cgJ = Math.max(0.0, this.cgJ - d2 / 4.0 - 0.1);
        }
    }

    public void bhF() {
        this.cgK.clear();
        for (int i2 = 0; i2 < 3; ++i2) {
            this.cgK.add(1.0);
        }
    }

    public double bhG() {
        if (this.showDecimal.booleanValue()) {
            return Math.floor(this.cgJ * 10.0) / 10.0;
        }
        return this.cgI.size();
    }
}

