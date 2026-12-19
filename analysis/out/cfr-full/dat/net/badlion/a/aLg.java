/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.alf;
import net.badlion.a.db;

public class alg {
    public static void a(double d2, double d3, List<String> list) {
        int n2 = 0;
        for (String string : list) {
            int n3 = db.minecraft.UO().cq(string);
            if (n3 <= n2) continue;
            n2 = n3;
        }
        double d4 = d2 + 12.0;
        double d5 = d3 - 12.0;
        int n4 = 8;
        if (list.size() > 1) {
            n4 = list.size() * 10;
        }
        alg.u((int)d4, (int)d5, n2, n4);
        double d6 = d5;
        boolean bl2 = true;
        for (String string : list) {
            alf.c(string, d4, d6, 1.0, alf.a.SHADOW);
            if (bl2) {
                d6 += 2.0;
                bl2 = false;
            }
            d6 += 10.0;
        }
    }

    private static void u(int n2, int n3, int n4, int n5) {
        int n6 = -267386864;
        db.iY.h(n2 - 3, n3 - 4, n2 + n4 + 3, n3 - 3, n6, n6);
        db.iY.h(n2 - 3, n3 + n5 + 3, n2 + n4 + 3, n3 + n5 + 4, n6, n6);
        db.iY.h(n2 - 3, n3 - 3, n2 + n4 + 3, n3 + n5 + 3, n6, n6);
        db.iY.h(n2 - 4, n3 - 3, n2 - 3, n3 + n5 + 3, n6, n6);
        db.iY.h(n2 + n4 + 3, n3 - 3, n2 + n4 + 4, n3 + n5 + 3, n6, n6);
        int n7 = 0x505000FF;
        int n8 = (n7 & 0xFEFEFE) >> 1 | n7 & 0xFF000000;
        db.iY.h(n2 - 3, n3 - 3 + 1, n2 - 3 + 1, n3 + n5 + 3 - 1, n7, n8);
        db.iY.h(n2 + n4 + 2, n3 - 3 + 1, n2 + n4 + 3, n3 + n5 + 3 - 1, n7, n8);
        db.iY.h(n2 - 3, n3 - 3, n2 + n4 + 3, n3 - 3 + 1, n7, n7);
        db.iY.h(n2 - 3, n3 + n5 + 2, n2 + n4 + 3, n3 + n5 + 3, n8, n8);
    }
}

