/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  cj
 *  pp
 *  vj
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.Uw;
import net.badlion.a.Ux;
import net.badlion.a.Uy;
import net.badlion.a.Xk;

public class n
implements Ux {
    private final pk cf;

    public n(pk pk2) {
        this.cf = pk2;
    }

    @Override
    public Uw cz() {
        aug aug2 = this.cf.aR();
        return new Uw(aug2.a, aug2.b, aug2.c, aug2.d, aug2.e, aug2.f);
    }

    @Override
    public void a(List<Uw> list, Uw uw2, Xk xk2) {
        aug aug2 = new aug(uw2.minX, uw2.minY, uw2.minZ, uw2.maxX, uw2.maxY, uw2.maxZ);
        cj cj2 = new cj(xk2.getX(), xk2.getY(), xk2.getZ());
        alz alz2 = this.cf.o.p(cj2);
        ArrayList<aug> arrayList = new ArrayList<aug>();
        alz2.c().a(this.cf.o, cj2, alz2, aug2, arrayList, this.cf);
        for (aug aug3 : arrayList) {
            list.add(new Uw(aug3.a, aug3.b, aug3.c, aug3.d, aug3.e, aug3.f, true));
        }
    }

    @Override
    public void a(Uw uw2, Xk xk2, Uy uy2) {
        aug aug2 = new aug(uw2.minX, uw2.minY, uw2.minZ, uw2.maxX, uw2.maxY, uw2.maxZ);
        cj cj2 = new cj(xk2.getX(), xk2.getY(), xk2.getZ());
        alz alz2 = this.cf.o.p(cj2);
        ArrayList<aug> arrayList = new ArrayList<aug>();
        alz2.c().a(this.cf.o, cj2, alz2, aug2, arrayList, this.cf);
        int n2 = arrayList.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            aug aug3 = (aug)arrayList.get(i2);
            uy2.c(new Uw(aug3.a, aug3.b, aug3.c, aug3.d, aug3.e, aug3.f, true));
        }
    }

    @Override
    public void m(double d2, double d3, double d4) {
        this.cf.a(this.cf.aR().c(d2, d3, d4));
        this.cf.badlionResetPositionToBB();
    }

    @Override
    public void b(boolean bl2, boolean bl3, boolean bl4) {
        this.cf.v = bl2 ? 0.0 : this.cf.v;
        this.cf.w = bl3 ? 0.0 : this.cf.w;
        this.cf.x = bl4 ? 0.0 : this.cf.x;
    }

    public static boolean v(pk pk2) {
        return pk2 instanceof pp || pk2 instanceof vj || pk2 instanceof uz || pk2 instanceof beb;
    }
}

