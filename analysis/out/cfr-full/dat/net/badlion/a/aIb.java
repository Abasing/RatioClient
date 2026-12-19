/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.agw;
import net.badlion.a.ahU;
import net.badlion.a.aia;

public class aib
extends aia {
    private final agw bgp;
    private final double bgq;
    private final float bgr;
    private final float bgs;
    private final int gr;

    public aib(long l2, long l3, agw agw2, double d2, float f2, float f3, int n2) {
        super(l2, l3);
        this.bgp = agw2;
        this.bgq = d2;
        this.bgr = f2;
        this.bgs = f3;
        this.gr = n2;
    }

    @Override
    public Collection<aia.a> aBU() {
        ArrayList<aia.a> arrayList = new ArrayList<aia.a>();
        long l2 = this.startTime;
        long l3 = (this.endTime - this.startTime) / (long)this.gr;
        double d2 = Math.toRadians(this.bgr);
        double d3 = Math.toRadians(this.bgs);
        double d4 = d2;
        for (int i2 = 0; i2 < this.gr; ++i2) {
            double d5 = this.bgq * Math.cos(d4);
            double d6 = this.bgq * Math.sin(d4);
            double d7 = Math.toDegrees(d4);
            agw agw2 = new agw(this.bgp.bdI.x + d5, this.bgp.bdI.y, this.bgp.bdI.z + d6, (float)d7 + 90.0f, this.bgp.bdJ.aAd(), ahU.aBC());
            arrayList.add(new aia.a(l2, agw2));
            d4 += d3 / (double)(this.gr - 1);
            l2 += l3;
        }
        return arrayList;
    }
}

