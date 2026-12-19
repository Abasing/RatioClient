/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3fc
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.Pk;
import org.joml.Vector3fc;
import org.lwjgl.opengl.GL20;

public class Pu
extends Pk<Vector3fc> {
    public Pu(String string) {
        super(string);
    }

    public void m(float f2, float f3, float f4) {
        for (Integer n2 : this.aFA) {
            this.a(n2, f2, f3, f4);
        }
    }

    protected void a(int n2, Vector3fc vector3fc) {
        this.a(n2, vector3fc.x(), vector3fc.y(), vector3fc.z());
    }

    protected void a(int n2, float f2, float f3, float f4) {
        GL20.glUniform3f((int)n2, (float)f2, (float)f3, (float)f4);
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.a(n2, (Vector3fc)object);
    }
}

