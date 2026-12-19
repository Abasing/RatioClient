/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;

public interface Wb {
    public Wb aZ(int var1, int var2);

    public Wb b(float var1, float var2, float var3, int var4, int var5, int var6);

    public void b(float var1, float var2, float var3, int var4, int var5, int var6, float var7);

    public Wb b(String var1, float var2, float var3, float var4, int var5, int var6, int var7);

    public Wb a(String var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8, int var9);

    public void t(float var1, float var2, float var3);

    public void cj(float var1);

    public void ck(float var1);

    public void cl(float var1);

    public float aeW();

    public float aeX();

    public float aeY();

    public float aeZ();

    public float afa();

    public float afb();

    public void a(String var1, Wb var2);

    public void d(float var1, boolean var2);

    default public void a(float f2, boolean bl2, aCN aCN2) {
        this.d(f2, bl2);
    }

    public boolean JV();
}

