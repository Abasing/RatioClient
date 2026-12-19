/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.ahD;
import net.badlion.a.ahG;
import net.badlion.a.ahL;
import net.badlion.a.ahN;
import net.badlion.a.aht;
import net.badlion.a.ahx;
import net.badlion.a.ahy;
import net.badlion.a.aim;

public class ahz
extends aht {
    private Map<ahL, Set<ahD>> bfE = new HashMap<ahL, Set<ahD>>();

    private void a(ahL ahL2, ahD ahD2) {
        Set<ahD> set = this.bfE.get(ahL2);
        if (set == null) {
            set = new LinkedHashSet<ahD>();
            this.bfE.put(ahL2, set);
        }
        set.add(ahD2);
    }

    @Override
    protected Map<ahN, ahx> o(Map<ahN, ahx> map) {
        this.bfE.clear();
        for (ahG object2 : this.Df()) {
            for (ahL ahL2 : this.aBn()) {
                if (object2.aBb().d(ahL2).isPresent()) {
                    this.a(ahL2, object2.aBb());
                }
                if (!object2.aBc().d(ahL2).isPresent()) continue;
                this.a(ahL2, object2.aBc());
            }
        }
        ahD ahD2 = this.Df().get(this.Df().size() - 1).aBc();
        HashMap<ahN, ahx> hashMap = new HashMap<ahN, ahx>();
        for (ahL ahL2 : this.aBn()) {
            aim aim2 = ahD2.d(ahL2);
            if (!aim2.isPresent()) continue;
            Object t2 = aim2.get();
            for (ahN ahN2 : ahL2.aAx()) {
                hashMap.put(ahN2, new ahx(ahN2.E(t2), 1.0, 0.0));
            }
        }
        return hashMap;
    }

    @Override
    public <T> aim<T> a(ahL<T> ahL2, long l2) {
        ahD ahD222;
        Set<ahD> set = this.bfE.get(ahL2);
        if (set == null) {
            return aim.aCm();
        }
        ahD ahD3 = null;
        ahD ahD4 = null;
        for (ahD ahD222 : set) {
            if (ahD222.getTime() == l2) {
                return ahD222.d(ahL2);
            }
            if (ahD222.getTime() < l2) {
                ahD3 = ahD222;
                continue;
            }
            if (ahD222.getTime() <= l2) continue;
            ahD4 = ahD222;
            break;
        }
        if (ahD3 == null || ahD4 == null) {
            return aim.aCm();
        }
        if (this.b(ahD3, ahD4)) {
            return ahD3.d(ahL2);
        }
        Iterator<ahD> iterator = ahD3.d(ahL2).get();
        ahD222 = ahD4.d(ahL2).get();
        double d2 = (double)(l2 - ahD3.getTime()) / (double)(ahD4.getTime() - ahD3.getTime());
        Iterator<ahD> iterator2 = iterator;
        for (ahN<Object> ahN2 : ahL2.aAx()) {
            if (!ahN2.aBw()) continue;
            double d3 = ahN2.E(iterator);
            double d4 = ahN2.E(ahD222);
            double d5 = ahN2.aBx();
            if (!Double.isNaN(d5) && (d3 = this.e(d3, d5)) < d5 / 2.0 ^ (d4 = this.e(d4, d5)) < d5 / 2.0) {
                d4 = d3 < d5 / 2.0 ? (d4 -= d5) : (d4 += d5);
            }
            double d6 = (d4 - d3) * d2 + d3;
            if (!Double.isNaN(d5)) {
                d6 = this.e(d6, d5);
            }
            iterator2 = ahN2.a(iterator2, d6);
        }
        return aim.F(iterator2);
    }

    private double e(double d2, double d3) {
        double d4 = Math.floor(d2 / d3);
        return d2 - d4 * d3;
    }

    @Override
    public ahy aBq() {
        ahz ahz2 = new ahz();
        for (ahL ahL2 : this.aBn()) {
            ahz2.f(ahL2);
        }
        return ahz2;
    }

    public boolean equals(Object object) {
        return object instanceof ahz && this.c((ahy)object);
    }
}

