/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.List;

public class cj {
    private List<Double> cJj = new ArrayList<Double>();
    private int cJk;

    public cj(int n2) {
        this.cJk = n2;
    }

    public boolean isFull() {
        return this.cJj.size() >= this.cJk;
    }

    public void clean() {
        if (this.cJj.size() > 0) {
            ArrayList<Double> arrayList = new ArrayList<Double>();
            double d2 = Double.MAX_VALUE;
            for (double d3 : this.cJj) {
                if (!(d3 < d2)) continue;
                d2 = d3;
            }
            for (double d3 : this.cJj) {
                if (d3 != d2) {
                    arrayList.add(d3);
                    continue;
                }
                d2 = 0.0;
            }
            this.cJj = arrayList;
        }
    }

    public void add(double d2) {
        if (this.cJj.size() >= this.cJk) {
            ArrayList<Double> arrayList = new ArrayList<Double>();
            arrayList.add(d2);
            for (int i2 = 1; i2 < this.cJj.size(); ++i2) {
                arrayList.add(this.cJj.get(i2 - 1));
            }
            this.cJj = arrayList;
        } else {
            this.cJj.add(d2);
        }
    }

    public List<Double> bDe() {
        return this.cJj;
    }

    public double getAverage() {
        double d2 = 0.0;
        for (double d3 : this.cJj) {
            d2 += d3;
        }
        return d2 / (double)this.cJj.size();
    }

    public double getMax() {
        double d2 = -1.7976931348623157E308;
        for (double d3 : this.cJj) {
            if (!(d3 > d2)) continue;
            d2 = d3;
        }
        return d2;
    }

    public double bDf() {
        double d2 = 0.0;
        for (double d3 : this.cJj) {
            d2 += d3;
        }
        return d2;
    }

    public int size() {
        return this.cJj.size();
    }

    public void clear() {
        this.cJj.clear();
    }

    public double getMin() {
        double d2 = Double.MAX_VALUE;
        for (double d3 : this.cJj) {
            if (!(d3 < d2)) continue;
            d2 = d3;
        }
        return d2;
    }
}

