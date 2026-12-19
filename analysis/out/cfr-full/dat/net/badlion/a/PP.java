/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.OR;
import net.badlion.a.Pk;
import net.badlion.a.Po;

public class Pp
extends Pk<Integer[]> {
    private final Po[] aFD;

    public Pp(String string, int n2) {
        super(string);
        this.aFD = new Po[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.aFD[i2] = new Po(string + "[" + i2 + "]");
        }
    }

    protected void a(int n2, Integer[] integerArray) {
        for (int i2 = 0; i2 < integerArray.length; ++i2) {
            this.aFD[i2].a(n2, integerArray[i2]);
        }
    }

    @Override
    public void b(OR oR2) {
        for (Po po2 : this.aFD) {
            po2.b(oR2);
        }
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.a(n2, (Integer[])object);
    }
}

