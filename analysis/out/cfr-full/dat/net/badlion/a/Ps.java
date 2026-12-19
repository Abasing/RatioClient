/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.FloatBuffer;
import net.badlion.a.Pk;
import net.badlion.a.db;

public class Ps
extends Pk<FloatBuffer> {
    private final boolean aFG;

    public Ps(String string) {
        this(string, false);
    }

    public Ps(String string, boolean bl2) {
        super(string);
        this.aFG = bl2;
    }

    protected void e(int n2, FloatBuffer floatBuffer) {
        db.jh.glUniformMatrix4(n2, this.aFG, floatBuffer);
    }

    @Override
    protected /* synthetic */ void d(int n2, Object object) {
        this.e(n2, (FloatBuffer)object);
    }
}

