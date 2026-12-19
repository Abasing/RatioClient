/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.a;

import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public class Pb {
    private final Matrix4f aET;
    private final Vector4f[] aEU;

    public Pb(Matrix4f matrix4f) {
        this.aET = matrix4f;
        this.aEU = this.Sm();
    }

    private Vector4f[] Sm() {
        Vector4f[] vector4fArray = new Vector4f[]{new Vector4f(-1.0f, -1.0f, -1.0f, 1.0f), new Vector4f(1.0f, -1.0f, -1.0f, 1.0f), new Vector4f(1.0f, 1.0f, -1.0f, 1.0f), new Vector4f(-1.0f, 1.0f, -1.0f, 1.0f), new Vector4f(-1.0f, -1.0f, 1.0f, 1.0f), new Vector4f(1.0f, -1.0f, 1.0f, 1.0f), new Vector4f(1.0f, 1.0f, 1.0f, 1.0f), new Vector4f(-1.0f, 1.0f, 1.0f, 1.0f)};
        for (Vector4f vector4f : vector4fArray) {
            this.b(vector4f);
        }
        return vector4fArray;
    }

    public Vector4f[] I(float f2, float f3) {
        Vector4f[] vector4fArray = new Vector4f[]{this.aEU[0].lerp((Vector4fc)this.aEU[4], f2, new Vector4f()), this.aEU[1].lerp((Vector4fc)this.aEU[5], f2, new Vector4f()), this.aEU[2].lerp((Vector4fc)this.aEU[6], f2, new Vector4f()), this.aEU[3].lerp((Vector4fc)this.aEU[7], f2, new Vector4f()), this.aEU[0].lerp((Vector4fc)this.aEU[4], f3, new Vector4f()), this.aEU[1].lerp((Vector4fc)this.aEU[5], f3, new Vector4f()), this.aEU[2].lerp((Vector4fc)this.aEU[6], f3, new Vector4f()), this.aEU[3].lerp((Vector4fc)this.aEU[7], f3, new Vector4f())};
        return vector4fArray;
    }

    public Vector4f bP(float f2) {
        Vector4f vector4f = new Vector4f(0.0f, 0.0f, -1.0f, 1.0f);
        Vector4f vector4f2 = new Vector4f(0.0f, 0.0f, 1.0f, 1.0f);
        vector4f = this.b(vector4f);
        vector4f2 = this.b(vector4f2);
        return vector4f.lerp((Vector4fc)vector4f2, f2);
    }

    public float bQ(float f2) {
        Vector4f vector4f = new Vector4f(0.0f, 0.0f, -1.0f, 1.0f);
        Vector4f vector4f2 = new Vector4f(0.0f, 0.0f, 1.0f, 1.0f);
        vector4f = this.b(vector4f);
        vector4f2 = this.b(vector4f2);
        float f3 = vector4f.distance((Vector4fc)vector4f2);
        return f2 / f3;
    }

    public Vector4f b(Vector4f vector4f) {
        this.aET.transform(vector4f);
        vector4f.div(vector4f.w);
        vector4f.w = 1.0f;
        return vector4f;
    }
}

