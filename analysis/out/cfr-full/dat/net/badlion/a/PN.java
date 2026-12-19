/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.OR;
import net.badlion.a.Pk;
import net.badlion.a.Pm;

public class Pn
extends Pk<Float[]> {
    private final Pm[] aFC;

    public Pn(String string, int n2) {
        super(string);
        this.aFC = new Pm[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.aFC[i2] = new Pm(string + "[" + i2 + "]");
        }
    }

    protected void a(int n2, Float[] floatArray) {
        for (int i2 = 0; i2 < floatArray.length; ++i2) {
            this.aFC[i2].a(n2, floatArray[i2]);
        }
    }

    @Override
    public void b(OR oR2) {
        for (Pm pm2 : this.aFC) {
            pm2.b(oR2);
        }
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.a(n2, (Float[])object);
    }
}

