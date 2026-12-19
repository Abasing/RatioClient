/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.a;

import net.badlion.a.Pf;
import org.joml.Vector4f;

public class co
implements Pf {
    @Override
    public float q(float f2) {
        return ave.A().f.d(f2);
    }

    @Override
    public float r(float f2) {
        return ave.A().f.j(f2);
    }

    @Override
    public float s(float f2) {
        return ave.A().f.c(f2);
    }

    @Override
    public int eo() {
        return ave.A().f.x();
    }

    @Override
    public long ep() {
        return ave.A().f.L();
    }

    @Override
    public Vector4f t(float f2) {
        aui aui2 = ave.A().f.a(ave.A().ac(), f2);
        return new Vector4f((float)aui2.a, (float)aui2.b, (float)aui2.c, 1.0f);
    }
}

