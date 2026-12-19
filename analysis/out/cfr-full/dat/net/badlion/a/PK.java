/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL20
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.OR;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL20;

public abstract class Pk<T> {
    private static final Logger LOGGER = LogManager.getLogger(Pk.class);
    private static final int aFz = -1;
    protected final String name;
    protected final List<Integer> aFA = new ArrayList<Integer>();
    protected T aFB;

    public Pk(String string) {
        this.name = string;
    }

    public void b(OR oR2) {
        if (!oR2.RJ()) {
            return;
        }
        int n2 = GL20.glGetUniformLocation((int)oR2.RI(), (CharSequence)this.name);
        if (n2 == -1) {
            LOGGER.error("Did not find uniform " + this.name + " found in shader: " + GL20.glGetProgramInfoLog((int)oR2.RI(), (int)1024));
        }
        this.aFA.add(n2);
    }

    public void r(T t2) {
        this.c(t2, true);
    }

    public void c(T t2, boolean bl2) {
        if (bl2 || !t2.equals(this.aFB)) {
            this.aFB = t2;
            for (Integer n2 : this.aFA) {
                this.d(n2, t2);
            }
        }
    }

    protected abstract void d(int var1, T var2);

    public String getName() {
        return this.name;
    }
}

