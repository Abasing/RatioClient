/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.aCN;

public interface Vt {
    public int abU();

    public int cq(String var1);

    public int g(Xl var1);

    public int h(char var1);

    default public float a(char c2, Xu xu2) {
        return this.h(c2);
    }

    public List<String> l(String var1, int var2);

    public int c(String var1, float var2, float var3, int var4, boolean var5);

    default public int a(String string, float f2, float f3, int n2, boolean bl2, int n3, boolean bl3) {
        return this.c(string, f2, f3, n2, bl2);
    }

    public int a(String var1, int var2, int var3, aCN var4, boolean var5, boolean var6);

    public int a(Xl var1, float var2, float var3, int var4, boolean var5);

    public int a(String var1, float var2, float var3, int var4, boolean var5, int var6);

    public int a(Xl var1, float var2, float var3, int var4, boolean var5, int var6);

    public int a(Xl var1, int var2, int var3, int var4);

    default public int a(String string, int n2, int n3, aCN aCN2, boolean bl2) {
        return this.a(string, n2, n3, aCN2, bl2, false);
    }

    default public int a(Xl xl2, float f2, float f3, int n2, boolean bl2, int n3, boolean bl3) {
        return this.a(xl2, f2, f3, n2, bl2);
    }

    public int a(String var1, int var2, int var3, aCN var4, float var5, boolean var6);

    public int a(Xl var1, int var2, int var3, aCN var4, float var5);

    public void b(String var1, int var2, int var3, int var4);

    public int a(Xl var1, int var2, int var3, aCN var4, boolean var5);

    public int a(Xl var1, int var2, int var3, int var4, boolean var5);

    public float abV();

    public float abW();

    public byte[] abX();

    public void cU(int var1);

    public void abY();

    public void abZ();

    public float aca();

    public float acb();

    public void dD(boolean var1);

    public int dE(boolean var1);

    public boolean acc();

    public boolean acd();

    public void dF(boolean var1);

    public boolean ace();

    public boolean acf();

    public String dZ(String var1);

    default public int h(Xl xl2) {
        return this.abU();
    }
}

