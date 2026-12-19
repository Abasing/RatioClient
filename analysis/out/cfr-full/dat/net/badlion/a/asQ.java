/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import net.badlion.a.Xw;
import net.badlion.a.Yc;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class asq {
    public static Pair<a, a> i(Vector3d vector3d) {
        double d2;
        double d3 = asq.j(vector3d);
        int n2 = 0;
        int n3 = 0;
        Vector3d vector3d2 = null;
        Vector3d vector3d3 = null;
        double d4 = 0.0;
        double d5 = Double.MAX_VALUE;
        for (int i2 = 150; i2 < 250; ++i2) {
            double d6 = Math.PI * (double)i2 / 200.0;
            Pair<Vector3d, Integer> pair = asq.U(d3, d6, vector3d.y);
            double d7 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d7 < d5)) continue;
            d5 = d7;
            d4 = d6;
            n2 = pair.getB();
            vector3d2 = pair.getA();
        }
        double d8 = 0.0;
        double d9 = Double.MAX_VALUE;
        for (int i3 = 250; i3 < 300; ++i3) {
            double d10 = Math.PI * (double)i3 / 200.0;
            Pair<Vector3d, Integer> pair = asq.U(d3, d10, vector3d.y);
            d2 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d2 < d9)) continue;
            d9 = d2;
            d8 = d10;
            n3 = pair.getB();
            vector3d3 = pair.getA();
        }
        double d11 = -Math.sin(d3) * Math.cos(d4);
        double d12 = -Math.sin(d4);
        d2 = Math.cos(d3) * Math.cos(d4);
        double d13 = -Math.sin(d3) * Math.cos(d8);
        double d14 = -Math.sin(d8);
        double d15 = Math.cos(d3) * Math.cos(d8);
        return Pair.of(new a(new Vector3d(d11 * 10.0, d12 * 10.0, d2 * 10.0), n2, vector3d2), new a(new Vector3d(d13 * 10.0, d14 * 10.0, d15 * 10.0), n3, vector3d3));
    }

    public static Pair<Vector3d, Integer> U(double d2, double d3, double d4) {
        float f2 = db.minecraft.UR().ake();
        double d5 = 1.5;
        double d6 = -Math.sin(d2) * Math.cos(d3);
        double d7 = -Math.sin(d3);
        double d8 = Math.cos(d2) * Math.cos(d3);
        Vector3d vector3d = new Vector3d(d6, d7, d8).normalize().add((double)0.00375f, (double)0.00375f, (double)0.00375f).mul(d5);
        double d9 = db.minecraft.UP().bV(f2);
        double d10 = db.minecraft.UP().bW(f2) + 1.7;
        double d11 = db.minecraft.UP().bX(f2);
        double d12 = vector3d.x;
        double d13 = vector3d.z;
        int n2 = 0;
        for (double d14 = vector3d.y; d10 > d4 || d14 > 0.0; d14 -= 0.03) {
            ++n2;
            d9 += d12;
            d10 += d14;
            d11 += d13;
            d12 *= 0.99;
            d14 *= 0.99;
            d13 *= 0.99;
        }
        return Pair.of(new Vector3d(d9, d10, d11), n2);
    }

    public static a a(Vector3d vector3d, boolean bl2) {
        double d2;
        double d3;
        double d4;
        double d5 = asq.j(vector3d);
        int n2 = 0;
        Vector3d vector3d2 = null;
        double d6 = 0.0;
        double d7 = Double.MAX_VALUE;
        for (int i2 = 100; i2 < 300; i2 += 10) {
            double d8 = Math.PI * (double)i2 / 200.0;
            Pair<Vector3d, Integer> pair = asq.a(d5, d8, bl2);
            double d9 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d9 < d7)) continue;
            d7 = d9;
            d6 = i2;
            vector3d2 = pair.getA();
            n2 = pair.getB();
        }
        for (d4 = d6 - 5.0; d4 <= d6 + 5.0; d4 += 1.0) {
            d3 = Math.PI * d4 / 200.0;
            Pair<Vector3d, Integer> pair = asq.a(d5, d3, bl2);
            d2 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d2 < d7)) continue;
            d7 = d2;
            d6 = d4;
            vector3d2 = pair.getA();
            n2 = pair.getB();
        }
        for (d4 = d6 - 0.5; d4 <= d6 + 0.5; d4 += 0.2) {
            d3 = Math.PI * d4 / 200.0;
            Pair<Vector3d, Integer> pair = asq.a(d5, d3, bl2);
            d2 = vector3d.distanceSquared((Vector3dc)pair.getA());
            if (!(d2 < d7)) continue;
            d7 = d2;
            d6 = d4;
            vector3d2 = pair.getA();
            n2 = pair.getB();
        }
        d4 = Math.PI * d6 / 200.0;
        d3 = -Math.sin(d5) * Math.cos(d4);
        double d10 = -Math.sin(d4);
        double d11 = Math.cos(d5) * Math.cos(d4);
        return new a(new Vector3d(d3 * 10.0, d10 * 10.0, d11 * 10.0), n2, vector3d2);
    }

    public static Pair<Vector3d, Integer> a(double d2, double d3, boolean bl2) {
        float f2 = db.minecraft.UR().ake();
        Yc yc2 = db.minecraft.kA();
        double d4 = 1.5;
        double d5 = -Math.sin(d2) * Math.cos(d3);
        double d6 = -Math.sin(d3);
        double d7 = Math.cos(d2) * Math.cos(d3);
        Vector3d vector3d = new Vector3d(d5, d6, d7).normalize().add((double)0.00375f, (double)0.00375f, (double)0.00375f).mul(d4);
        double d8 = db.minecraft.UP().bV(f2);
        double d9 = db.minecraft.UP().bW(f2) + 1.7;
        double d10 = db.minecraft.UP().bX(f2);
        double d11 = vector3d.x;
        double d12 = vector3d.y;
        double d13 = vector3d.z;
        int n2 = 0;
        Vector3d vector3d2 = new Vector3d(d8, d9, d10);
        while (d9 > 0.0) {
            if (!bl2 || ++n2 % 3 == 0) {
                Vector3d vector3d3 = new Vector3d(d8 + d11, d9 + d12, d10 + d13);
                Xw xw2 = yc2.a((Vector3dc)vector3d2, (Vector3dc)vector3d3);
                vector3d2 = vector3d3;
                if (xw2 != null && xw2.ajU() == Xw.a.BLOCK) {
                    d8 = xw2.ajW().x();
                    d9 = xw2.ajW().y();
                    d10 = xw2.ajW().z();
                    break;
                }
            }
            d8 += d11;
            d9 += d12;
            d10 += d13;
            d11 *= 0.99;
            d12 *= 0.99;
            d13 *= 0.99;
            d12 -= 0.03;
        }
        return Pair.of(new Vector3d(d8, d9, d10), n2);
    }

    public static double j(Vector3d vector3d) {
        float f2 = db.minecraft.UR().ake();
        double d2 = Math.atan((vector3d.x - db.minecraft.UP().bV(f2)) / (vector3d.z - db.minecraft.UP().bX(f2)));
        d2 = Math.PI - d2;
        if (db.minecraft.UP().bX(f2) > vector3d.z) {
            d2 += Math.PI;
        }
        return d2;
    }

    public static class a {
        private final Vector3d bWQ;
        private final int bWR;
        private final Vector3d bWS;

        public a(Vector3d vector3d, int n2, Vector3d vector3d2) {
            this.bWQ = vector3d;
            this.bWR = n2;
            this.bWS = vector3d2;
        }

        public Vector3d baH() {
            return this.bWQ;
        }

        public int baI() {
            return this.bWR;
        }

        public Vector3d baJ() {
            return this.bWS;
        }
    }
}

