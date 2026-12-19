/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.a;

import net.badlion.a.NH;
import net.badlion.a.NJ;
import net.badlion.a.NN;
import net.badlion.a.PM;
import net.badlion.a.UP;
import net.badlion.a.aCU;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class Of
extends NN {
    private static final PM aDf = NJ.dk("heart_double_dot");

    public Of(UP uP2, aCU aCU2, Vector4f vector4f) {
        super(uP2, aCU2);
        this.aCo.set((Vector4fc)vector4f);
        this.aCl = 20;
    }

    @Override
    public void bL(float f2) {
        super.bL(f2);
        NH.a(aDf, this.aCn);
    }

    @Override
    public void a(Vector3fc vector3fc) {
        super.a(vector3fc);
        this.size *= 0.5f;
    }

    @Override
    public void tick() {
        super.tick();
        this.aCj.mul(0.995f);
        this.aCo.w = Math.max(0.0f, this.aCo.w - 1.0f / (float)this.aCl);
    }
}

