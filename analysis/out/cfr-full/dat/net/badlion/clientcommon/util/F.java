/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.Us;
import net.badlion.a.db;

public class F {
    private final double cDE;
    private final double cDF;
    private final double dc;

    public F(double d2, int n2) {
        this.dc = d2;
        int n3 = F.ig(n2);
        this.cDE = (double)db.minecraft.UH() / (double)n3;
        this.cDF = (double)db.minecraft.UI() / (double)n3;
    }

    public static int ig(int n2) {
        Us us2 = db.minecraft;
        int n3 = us2.UH();
        int n4 = us2.UI();
        int n5 = 1;
        boolean bl2 = us2.isUnicode();
        int n6 = n2;
        if (n6 == 0) {
            n6 = 1000;
        }
        while (n5 < n6 && n3 / (n5 + 1) >= 320 && n4 / (n5 + 1) >= 240) {
            ++n5;
        }
        if (bl2 && n5 % 2 != 0 && n5 != 1) {
            --n5;
        }
        return n5;
    }

    public double bAF() {
        return this.cDF - this.cDF * this.dc;
    }

    public double bAG() {
        return this.cDE - this.cDE * this.dc;
    }
}

