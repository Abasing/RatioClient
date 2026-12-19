/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.a.akp;
import net.badlion.a.eL;
import net.badlion.a.eV;
import net.badlion.a.ft;

public abstract class akn {
    private final akp brh;

    public akn(akp akp2) {
        this.brh = akp2;
    }

    public abstract void aIo();

    public abstract void aIp();

    public abstract void KO();

    public abstract void cM(float var1);

    public boolean x(UI uI2) {
        return false;
    }

    public void a(ft ft2) {
    }

    public void b(eV eV2) {
    }

    public void a(eL eL2) {
    }

    public abstract boolean isEnabled();

    public boolean a(akp akp2) {
        return this.brh == akp2;
    }
}

