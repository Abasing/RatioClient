/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.Us;
import net.badlion.a.db;
import net.badlion.a.yQ;

public class cb {
    private int scaleFactor;
    private double cDE;
    private double cDF;

    public cb() {
        Us us2 = db.minecraft;
        this.scaleFactor = cb.b(us2);
        this.cDE = (double)us2.UH() / (double)this.scaleFactor;
        this.cDF = (double)us2.UI() / (double)this.scaleFactor;
    }

    public int getScaleFactor() {
        return this.scaleFactor;
    }

    public int bCO() {
        return (int)Math.ceil(this.cDE);
    }

    public int bCP() {
        return (int)Math.ceil(this.cDF);
    }

    public float bCQ() {
        return (float)Math.ceil(this.cDE);
    }

    public float bCR() {
        return (float)Math.ceil(this.cDF);
    }

    public static int bCS() {
        Us us2 = db.minecraft;
        return cb.b(us2);
    }

    public static int bCT() {
        Us us2 = db.minecraft;
        return cb.b(us2);
    }

    public static int bCU() {
        return (int)Math.ceil(cb.bCV());
    }

    public static double bCV() {
        Us us2 = db.minecraft;
        int n2 = cb.b(us2);
        return (double)us2.UH() / (double)n2;
    }

    public static int bCW() {
        return (int)Math.ceil(cb.bCX());
    }

    public static double bCX() {
        Us us2 = db.minecraft;
        int n2 = cb.b(us2);
        return (double)us2.UI() / (double)n2;
    }

    private static int b(Us us2) {
        int n2;
        int n3 = us2.UH();
        int n4 = us2.UI();
        boolean bl2 = us2.isUnicode();
        int n5 = us2.getGameSettings().aho();
        if (db.getInstance().fr().is1_16AndUp()) {
            for (n2 = 1; n2 != n5 && n2 < n3 && n2 < n4 && n3 / (n2 + 1) >= 320 && n4 / (n2 + 1) >= 240; ++n2) {
            }
            if (bl2 && n2 % 2 != 0) {
                ++n2;
            }
            return n2;
        }
        if (n5 == 0) {
            n5 = 1000;
        }
        while (n2 < n5 && n3 / (n2 + 1) >= 320 && n4 / (n2 + 1) >= 240) {
            ++n2;
        }
        if (bl2 && n2 % 2 != 0 && n2 != 1) {
            --n2;
        }
        return n2;
    }

    public static int kY() {
        int n2 = db.minecraft.kY();
        n2 = yQ.aD(n2);
        n2 = (double)cb.bCT() <= 2.0 ? (int)((double)n2 / 2.0) : (n2 /= cb.bCT());
        return n2;
    }

    public static int kZ() {
        int n2 = db.minecraft.UG() - db.minecraft.kZ();
        n2 = yQ.aE(n2);
        n2 = (double)cb.bCT() <= 2.0 ? (int)((double)n2 / 2.0) : (n2 /= cb.bCT());
        return n2;
    }
}

