/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector2f
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.Pk;
import org.joml.Vector2f;
import org.lwjgl.opengl.GL20;

public class Pt
extends Pk<Vector2f> {
    public Pt(String string) {
        super(string);
    }

    public void K(float f2, float f3) {
        for (Integer n2 : this.aFA) {
            this.a(n2, Float.valueOf(f2), Float.valueOf(f3));
        }
    }

    protected void a(int n2, Vector2f vector2f) {
        this.a(n2, Float.valueOf(vector2f.x), Float.valueOf(vector2f.y));
    }

    protected void a(int n2, Float f2, Float f3) {
        GL20.glUniform2f((int)n2, (float)f2.floatValue(), (float)f3.floatValue());
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.a(n2, (Vector2f)object);
    }
}

