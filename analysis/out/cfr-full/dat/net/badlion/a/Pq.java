/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.OR;
import net.badlion.a.Pk;
import net.badlion.a.Pr;
import org.joml.Matrix4f;

public class Pq
extends Pk<Matrix4f[]> {
    private final Pr[] aFE;

    public Pq(String string, int n2) {
        super(string);
        this.aFE = new Pr[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.aFE[i2] = new Pr(string + "[" + i2 + "]");
        }
    }

    protected void a(int n2, Matrix4f[] matrix4fArray) {
        for (int i2 = 0; i2 < matrix4fArray.length; ++i2) {
            this.aFE[i2].b(n2, matrix4fArray[i2]);
        }
    }

    @Override
    public void b(OR oR2) {
        for (Pr pr2 : this.aFE) {
            pr2.b(oR2);
        }
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.a(n2, (Matrix4f[])object);
    }
}

