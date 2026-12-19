/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.ahA;
import net.badlion.a.ahD;
import net.badlion.a.ahF;
import net.badlion.a.ahG;
import net.badlion.a.ahL;
import net.badlion.a.ahN;
import net.badlion.a.aht;
import net.badlion.a.ahx;
import net.badlion.a.ahy;
import net.badlion.a.aim;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ahv
extends aht {
    private static final Logger LOGGER = LogManager.getLogger(ahv.class);
    private final double bfC;
    private Map<ahN<?>, ahA.a[]> bfD = new HashMap();
    private Map<ahL<?>, List<ahD>> bfE = new HashMap();

    public ahv(double d2) {
        this.bfC = d2;
    }

    public double aBo() {
        return this.bfC;
    }

    private void a(ahL ahL2, ahD ahD2) {
        List<ahD> list = this.bfE.get(ahL2);
        if (list == null) {
            list = new ArrayList<ahD>();
            this.bfE.put(ahL2, list);
        }
        if (!list.contains(ahD2)) {
            list.add(ahD2);
        }
    }

    @Override
    protected Map<ahN, ahx> o(Map<ahN, ahx> map) {
        this.bfE.clear();
        for (ahG object : this.Df()) {
            for (ahL ahL2 : this.aBn()) {
                if (object.aBb().d(ahL2).isPresent()) {
                    this.a(ahL2, object.aBb());
                }
                if (!object.aBc().d(ahL2).isPresent()) continue;
                this.a(ahL2, object.aBc());
            }
        }
        this.aBp();
        HashMap hashMap = new HashMap();
        for (ahL ahL3 : this.aBn()) {
            for (ahN ahN2 : ahL3.aAx()) {
                ahA.a[] aArray = this.bfD.get(ahN2);
                if (aArray == null || aArray.length < 1) {
                    LOGGER.warn("Polynomials {}. Something broke skipping...", (Object)(aArray == null ? "are null" : "size is less than 1"));
                    continue;
                }
                ahA.a a2 = aArray[aArray.length - 1];
                double d2 = a2.E(1.0);
                double d3 = a2.aBt().E(1.0);
                double d4 = a2.aBt().aBt().E(1.0);
                hashMap.put(ahN2, new ahx(d2, d3, d4));
            }
        }
        return hashMap;
    }

    protected void aBp() {
        for (Map.Entry<ahL<?>, List<ahD>> entry : this.bfE.entrySet()) {
            ahL<?> ahL2 = entry.getKey();
            List<ahD> list = entry.getValue();
            for (ahN<?> ahN2 : ahL2.aAx()) {
                double d2;
                double d3;
                if (!ahN2.aBw()) continue;
                ArrayList<Double> arrayList = new ArrayList<Double>();
                if (Double.isNaN(ahN2.aBx())) {
                    for (ahD ahD2 : list) {
                        arrayList.add(this.a(ahD2, ahN2));
                    }
                } else {
                    double d4 = ahN2.aBx();
                    d3 = d4 / 2.0;
                    Iterator<ahD> iterator = list.iterator();
                    Double d5 = null;
                    Integer n2 = null;
                    while (iterator.hasNext()) {
                        ahD ahD3 = iterator.next();
                        d2 = this.e(this.a(ahD3, ahN2), d4);
                        if (d5 == null) {
                            d5 = d2;
                            n2 = (int)Math.floor(d2 / d4);
                        }
                        if (Math.abs(d2 - d5) > d3) {
                            Integer n3;
                            Integer n4;
                            if (d5 < d3) {
                                n4 = n2;
                                n3 = n2 = Integer.valueOf(n2 - 1);
                            } else {
                                n4 = n2;
                                n3 = n2 = Integer.valueOf(n2 + 1);
                            }
                        }
                        arrayList.add(d2 + (double)n2.intValue() * d4);
                        d5 = d2;
                    }
                }
                ahA.a[] aArray = new ahA.a[arrayList.size() - 1];
                for (int i2 = 0; i2 < arrayList.size() - 1; ++i2) {
                    double d6 = (Double)arrayList.get(i2);
                    double d7 = (Double)arrayList.get(i2 + 1);
                    d3 = i2 > 0 ? (Double)arrayList.get(i2 - 1) : d6;
                    d2 = i2 < list.size() - 2 ? (Double)arrayList.get(i2 + 2) : d7;
                    double d8 = this.bfC * (d7 - d3);
                    double d9 = this.bfC * (d2 - d6);
                    double[] dArray = new double[]{2.0 * d6 - 2.0 * d7 + d8 + d9, -3.0 * d6 + 3.0 * d7 - 2.0 * d8 - d9, d8, d6};
                    aArray[i2] = new ahA.a(dArray);
                }
                this.bfD.put(ahN2, aArray);
            }
        }
    }

    private double e(double d2, double d3) {
        double d4 = Math.floor(d2 / d3);
        return d2 - d4 * d3;
    }

    private <T> double a(ahD ahD2, ahN<T> ahN2) {
        return ahN2.E(ahD2.d(ahN2.aBv()).get());
    }

    @Override
    public <T> aim<T> a(ahL<T> ahL2, long l2) {
        List<ahD> list = this.bfE.get(ahL2);
        if (list == null) {
            return aim.aCm();
        }
        Object var5_4 = null;
        ahF ahF2 = null;
        ahF ahF3 = null;
        int n2 = 0;
        int n3 = 0;
        for (ahD ahD2 : list) {
            if (ahD2.getTime() == l2) {
                return ahD2.d(ahL2);
            }
            if (ahD2.getTime() < l2) {
                n2 = n3;
                ahF2 = ahD2;
                var5_4 = ahD2.d(ahL2).get();
            } else if (ahD2.getTime() > l2) {
                ahF3 = ahD2;
                break;
            }
            ++n3;
        }
        if (ahF2 == null || ahF3 == null) {
            return aim.aCm();
        }
        if (this.b((ahD)ahF2, (ahD)ahF3)) {
            return ahF2.d(ahL2);
        }
        long l3 = ahF2.getTime();
        long l4 = ahF3.getTime();
        double d2 = (double)(l2 - l3) / (double)(l4 - l3);
        Object var16_14 = var5_4;
        for (ahN<Object> ahN2 : ahL2.aAx()) {
            if (!ahN2.aBw()) continue;
            ahA.a[] aArray = this.bfD.get(ahN2);
            var16_14 = ahN2.a(var16_14, aArray[n2].E(d2));
        }
        return aim.F(var16_14);
    }

    @Override
    public ahy aBq() {
        ahv ahv2 = new ahv(this.bfC);
        for (ahL ahL2 : this.aBn()) {
            ahv2.f(ahL2);
        }
        return ahv2;
    }

    public boolean equals(Object object) {
        if (object instanceof ahv) {
            ahv ahv2 = (ahv)object;
            boolean bl2 = ahv2.bfC == this.bfC;
            boolean bl3 = this.c(ahv2);
            return bl2 && bl3;
        }
        return super.equals(object);
    }
}

