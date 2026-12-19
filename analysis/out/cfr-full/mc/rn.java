/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;

public class rn
extends rd {
    private py a;
    private double b;
    private asx c;
    private te d;
    private boolean e;
    private List<te> f = Lists.newArrayList();

    public rn(py py2, double d2, boolean bl2) {
        this.a = py2;
        this.b = d2;
        this.e = bl2;
        this.a(1);
        if (!(py2.s() instanceof sv)) {
            throw new IllegalArgumentException("Unsupported mob for MoveThroughVillageGoal");
        }
    }

    @Override
    public boolean a() {
        this.f();
        if (this.e && this.a.o.w()) {
            return false;
        }
        tf tf2 = this.a.o.ae().a(new cj(this.a), 0);
        if (tf2 == null) {
            return false;
        }
        this.d = this.a(tf2);
        if (this.d == null) {
            return false;
        }
        sv cfr_renamed_0 = (sv)this.a.s();
        boolean cfr_renamed_2 = cfr_renamed_0.g();
        cfr_renamed_0.b(false);
        this.c = cfr_renamed_0.a(this.d.d());
        cfr_renamed_0.b(cfr_renamed_2);
        if (this.c != null) {
            return true;
        }
        aui cfr_renamed_4 = tc.a(this.a, 10, 7, new aui(this.d.d().n(), this.d.d().o(), this.d.d().p()));
        if (cfr_renamed_4 == null) {
            return false;
        }
        cfr_renamed_0.b(false);
        this.c = this.a.s().a(cfr_renamed_4.a, cfr_renamed_4.b, cfr_renamed_4.c);
        cfr_renamed_0.b(cfr_renamed_2);
        return this.c != null;
    }

    @Override
    public boolean b() {
        if (this.a.s().m()) {
            return false;
        }
        float f2 = this.a.J + 4.0f;
        return this.a.b(this.d.d()) > (double)(f2 * f2);
    }

    @Override
    public void c() {
        this.a.s().a(this.c, this.b);
    }

    @Override
    public void d() {
        if (this.a.s().m() || this.a.b(this.d.d()) < 16.0) {
            this.f.add(this.d);
        }
    }

    private te a(tf tf2) {
        te cfr_renamed_4 = null;
        int cfr_renamed_0 = Integer.MAX_VALUE;
        List<te> cfr_renamed_2 = tf2.f();
        for (te te2 : cfr_renamed_2) {
            int n2 = te2.b(ns.c(this.a.s), ns.c(this.a.t), ns.c(this.a.u));
            if (n2 >= cfr_renamed_0 || this.a(te2)) continue;
            cfr_renamed_4 = te2;
            cfr_renamed_0 = n2;
        }
        return cfr_renamed_4;
    }

    private boolean a(te te2) {
        for (te te3 : this.f) {
            if (!te2.d().equals(te3.d())) continue;
            return true;
        }
        return false;
    }

    private void f() {
        if (this.f.size() > 15) {
            this.f.remove(0);
        }
    }
}

