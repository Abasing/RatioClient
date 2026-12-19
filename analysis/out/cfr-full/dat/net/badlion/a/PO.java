/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import net.badlion.a.Pk;
import org.lwjgl.opengl.GL20;

public class Po
extends Pk<Integer> {
    public Po(String string) {
        super(string);
    }

    protected void a(int n2, Integer n3) {
        GL20.glUniform1i((int)n2, (int)n3);
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.a(n2, (Integer)object);
    }
}

