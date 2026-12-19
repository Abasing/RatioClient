/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.Pk;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL20;

public class Pv
extends Pk<Vector4f> {
    public Pv(String string) {
        super(string);
    }

    public void x(float f2, float f3, float f4, float f5) {
        for (Integer n2 : this.aFA) {
            this.a(n2, Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5));
        }
    }

    protected void a(int n2, Vector4f vector4f) {
        this.a(n2, Float.valueOf(vector4f.x), Float.valueOf(vector4f.y), Float.valueOf(vector4f.z), Float.valueOf(vector4f.w));
    }

    protected void a(int n2, Float f2, Float f3, Float f4, Float f5) {
        GL20.glUniform4f((int)n2, (float)f2.floatValue(), (float)f3.floatValue(), (float)f4.floatValue(), (float)f5.floatValue());
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.a(n2, (Vector4f)object);
    }
}

