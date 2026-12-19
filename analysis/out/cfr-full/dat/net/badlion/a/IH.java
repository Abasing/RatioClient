/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Vg;
import net.badlion.a.XG;
import net.badlion.a.db;
import net.badlion.a.zI;

public class Ih
extends zI {
    private static final int akp = 4000;
    private static final float akq = 75.0f;
    private static final double akr = 0.0015707963267948967;
    private static long aks = System.currentTimeMillis();

    public Ih(Vg vg2) {
        super(vg2);
    }

    @Override
    public void a(IR iR2) {
        long l2 = System.currentTimeMillis();
        long l3 = l2 - aks;
        if (l3 > 4000L) {
            aks = l2 - (l3 %= 4000L);
        }
        float f2 = (float)(75.0 * (XG.sin((double)l3 * 0.0015707963267948967) + 1.0) / 2.0);
        db.iW.aes();
        db.iW.s(0.0f, f2, 0.0f);
        super.a(iR2);
        db.iW.aet();
    }
}

