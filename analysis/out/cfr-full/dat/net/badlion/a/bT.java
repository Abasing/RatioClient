/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  avd
 *  bhq
 *  cj
 */
package net.badlion.a;

import net.badlion.a.bS;

public class bT
extends bS {
    private final int gF = avd.a((int)1);

    public bT(adm adm2, bfr bfr2, cj cj2, int n2) {
        super(adm2, bfr2, cj2, n2);
    }

    public int a(adf adf2, bhq bhq2) {
        return !bhq2.b(adf2) ? this.gF : -1;
    }

    @Override
    public void a() {
        super.a();
        avd.b((int)this.gF);
    }
}

