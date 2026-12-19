/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.akV;
import net.badlion.a.alG;
import net.badlion.a.alj;
import net.badlion.a.alw;

public class alb {
    private final akV bsC;

    public alb(akV akV2) {
        this.bsC = akV2;
    }

    public void a(alj alj2, alw alw2, alG alG2, double d2, double d3, double d4, double d5) {
    }

    public void b(alj alj2, alw alw2, alG alG2, double d2, double d3, double d4, double d5) {
        double d6;
        double d7;
        double d8;
        double d9;
        boolean bl2;
        if (alG2.aLA() == null) {
            return;
        }
        aCN aCN2 = alj2.a(alG2.aLA(), true);
        boolean bl3 = bl2 = alG2.aLB().aMd() == alG2.aLC().aMd();
        if (bl2) {
            d9 = alj2.e(alw2);
            d8 = alj2.d(alw2);
            d7 = d2 + alj2.aKz() + alG2.aLB().b(alj2) + alj2.c(alw2);
            d6 = d3 + alj2.aKz() + alG2.aLB().c(alj2) + alj2.c(alw2) / 2.0 - d8 / 2.0;
        } else {
            d9 = alj2.d(alw2);
            d8 = alj2.e(alw2);
            d7 = d2 + alj2.aKz() + alG2.aLB().b(alj2) + alj2.c(alw2) / 2.0 - d9 / 2.0;
            d6 = d3 + alj2.aKz() + alG2.aLB().c(alj2) + alj2.c(alw2);
        }
        this.bsC.b(d7 + alj2.e(alw2) / 2.0, d6 + alj2.e(alw2) / 2.0, d9, d8, aCN2);
    }
}

