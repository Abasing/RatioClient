/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IR;
import net.badlion.a.Kc;
import net.badlion.a.gG;
import net.badlion.a.zu;

public interface Kd {
    public boolean a(Kc var1);

    public void c(IR var1);

    public void a(IR var1);

    public void nO();

    public void tick();

    public void J(boolean var1);

    public boolean a(int var1, int var2, int var3, a var4);

    public boolean m(int var1, int var2, int var3);

    public boolean n(int var1, int var2, int var3);

    public void G(int var1, int var2);

    public boolean d(int var1, int var2, boolean var3);

    public boolean aj(int var1);

    default public boolean a(char c2, int n2, boolean bl2) {
        return this.d(c2, n2);
    }

    public boolean d(char var1, int var2);

    public boolean e(char var1, int var2);

    public gG.a B(int var1, int var2);

    public zu<?> nP();

    public void o(int var1, int var2, int var3);

    public boolean H(int var1, int var2);

    public void nQ();

    public static enum a {
        PRESS,
        RELEASE,
        DRAG;

    }
}

