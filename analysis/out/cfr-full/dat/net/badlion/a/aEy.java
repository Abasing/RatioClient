/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.adV;
import net.badlion.a.aeD;
import net.badlion.a.aeq;
import net.badlion.a.aev;

public class aey {
    private final aeD aZA = new aeD();
    private final aeD aZB = new aeD();
    private final adV aZC;
    private boolean aZD;

    public aey(adV adV2) {
        this.aZC = adV2;
    }

    public aeD avr() {
        this.aZD = true;
        return this.aZA;
    }

    public aeD avs() {
        this.aZD = true;
        return this.aZB;
    }

    public boolean avt() {
        boolean bl2 = this.aZD;
        this.aZD = false;
        return bl2;
    }

    public adV auV() {
        return this.aZC;
    }

    public void a(int n2, aev aev2) {
        aev2.a(this.aZC.auT() * 63 * 16 * 8, this.aZC.auU() * 63 * 16 * 8, 1.0f, () -> this.aZA.eQ(n2));
    }

    public void b(int n2, aev aev2) {
        aev2.a(this.aZC.auT() * 63 * 16 * 8, this.aZC.auU() * 63 * 16 * 8, (float)aeq.ava() / 255.0f, () -> this.aZB.eQ(n2));
    }

    public void eO(boolean bl2) {
        this.aZA.eO(bl2);
        this.aZB.eO(bl2);
    }

    public void avu() {
        this.aZB.avH();
        this.aZA.flip();
        this.aZB.flip();
    }

    public void delete() {
        this.aZA.delete();
        this.aZB.delete();
    }
}

