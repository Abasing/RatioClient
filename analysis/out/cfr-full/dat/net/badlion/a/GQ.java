/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.f;
import net.badlion.a.gC;
import net.badlion.a.gD;
import net.badlion.clientcommon.util.cv;

public class gq {
    private f box;
    private double sc;
    private double sd;
    private List<f> se = new ArrayList<f>();
    private Map<gD.a, cv<gC, gD.a, Double>> sf = new HashMap<gD.a, cv<gC, gD.a, Double>>();

    gq(f f2, double d2, double d3) {
        this.box = f2;
        this.sc = d2;
        this.sd = d3;
    }

    public f mz() {
        return this.box;
    }

    public double mA() {
        return this.sc;
    }

    public double mB() {
        return this.sd;
    }

    protected void q(int n2, int n3) {
        this.sc = -((float)n2 - this.box.getX());
        this.sd = -((float)n3 - this.box.getY());
    }

    public void e(Map<gD.a, cv<gC, gD.a, Double>> map) {
        this.sf = map;
    }

    public Map<gD.a, cv<gC, gD.a, Double>> mC() {
        return this.sf;
    }

    public void c(f f2) {
        this.se.add(f2);
    }

    public List<f> mD() {
        return this.se;
    }

    public int hashCode() {
        return this.box.hashCode();
    }

    public boolean equals(Object object) {
        return object.equals(this.box) || super.equals(object);
    }
}

