/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Uw;
import net.badlion.a.Ux;
import net.badlion.a.Uy;
import net.badlion.a.XG;
import net.badlion.a.XH;

public class Uz {
    public void a(double d2, double d3, double d4, Ux ux2) {
        double d5 = d2;
        double d6 = d3;
        double d7 = d4;
        Uw uw2 = ux2.cz().t(d2, d3, d4);
        int n2 = XG.w(uw2.minX);
        int n3 = XG.w(uw2.maxX + 1.0);
        int n4 = XG.w(uw2.minY);
        int n5 = XG.w(uw2.maxY + 1.0);
        int n6 = XG.w(uw2.minZ);
        int n7 = XG.w(uw2.maxZ + 1.0);
        Uy uy2 = new Uy(ux2.cz(), d2, d3, d4);
        XH xH2 = new XH();
        for (int i2 = n2; i2 < n3; ++i2) {
            for (int i3 = n6; i3 < n7; ++i3) {
                for (int i4 = n4 - 1; i4 < n5; ++i4) {
                    xH2.Q(i2, i4, i3);
                    ux2.a(uw2, xH2, uy2);
                }
            }
        }
        d2 = uy2.x;
        d3 = uy2.y;
        d4 = uy2.z;
        ux2.m(d2, d3, d4);
        ux2.b(d5 != d2, d6 != d3, d7 != d4);
    }
}

