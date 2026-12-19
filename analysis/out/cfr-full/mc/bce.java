/*
 * Decompiled with CFR 0.152.
 */
public class bce
extends bbo {
    public bct a;
    public bct b;
    public bct c;
    public bct d;
    public bct e;
    public bct f;
    public bct g;
    public bct h;
    public bct i;
    public bct j;
    public bct k;

    public bce() {
        float f2 = 0.0f;
        int cfr_renamed_0 = 15;
        this.a = new bct(this, 32, 4);
        this.a.a(-4.0f, -4.0f, -8.0f, 8, 8, 8, f2);
        this.a.a(0.0f, cfr_renamed_0, -3.0f);
        this.b = new bct(this, 0, 0);
        this.b.a(-3.0f, -3.0f, -3.0f, 6, 6, 6, f2);
        this.b.a(0.0f, cfr_renamed_0, 0.0f);
        this.c = new bct(this, 0, 12);
        this.c.a(-5.0f, -4.0f, -6.0f, 10, 8, 12, f2);
        this.c.a(0.0f, cfr_renamed_0, 9.0f);
        this.d = new bct(this, 18, 0);
        this.d.a(-15.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.d.a(-4.0f, cfr_renamed_0, 2.0f);
        this.e = new bct(this, 18, 0);
        this.e.a(-1.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.e.a(4.0f, cfr_renamed_0, 2.0f);
        this.f = new bct(this, 18, 0);
        this.f.a(-15.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.f.a(-4.0f, cfr_renamed_0, 1.0f);
        this.g = new bct(this, 18, 0);
        this.g.a(-1.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.g.a(4.0f, cfr_renamed_0, 1.0f);
        this.h = new bct(this, 18, 0);
        this.h.a(-15.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.h.a(-4.0f, cfr_renamed_0, 0.0f);
        this.i = new bct(this, 18, 0);
        this.i.a(-1.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.i.a(4.0f, cfr_renamed_0, 0.0f);
        this.j = new bct(this, 18, 0);
        this.j.a(-15.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.j.a(-4.0f, cfr_renamed_0, -1.0f);
        this.k = new bct(this, 18, 0);
        this.k.a(-1.0f, -1.0f, -1.0f, 16, 2, 2, f2);
        this.k.a(4.0f, cfr_renamed_0, -1.0f);
    }

    @Override
    public void a(pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a(f2, f3, f4, f5, f6, f7, pk2);
        this.a.a(f7);
        this.b.a(f7);
        this.c.a(f7);
        this.d.a(f7);
        this.e.a(f7);
        this.f.a(f7);
        this.g.a(f7);
        this.h.a(f7);
        this.i.a(f7);
        this.j.a(f7);
        this.k.a(f7);
    }

    @Override
    public void a(float f2, float f3, float f4, float f5, float f6, float f7, pk pk2) {
        this.a.g = f5 / 57.295776f;
        this.a.f = f6 / 57.295776f;
        float f8 = 0.7853982f;
        this.d.h = -f8;
        this.e.h = f8;
        this.f.h = -f8 * 0.74f;
        this.g.h = f8 * 0.74f;
        this.h.h = -f8 * 0.74f;
        this.i.h = f8 * 0.74f;
        this.j.h = -f8;
        this.k.h = f8;
        cfr_renamed_1 = -0.0f;
        cfr_renamed_1 = 0.3926991f;
        this.d.g = cfr_renamed_1 * 2.0f + cfr_renamed_1;
        this.e.g = -cfr_renamed_1 * 2.0f - cfr_renamed_1;
        this.f.g = cfr_renamed_1 * 1.0f + cfr_renamed_1;
        this.g.g = -cfr_renamed_1 * 1.0f - cfr_renamed_1;
        this.h.g = -cfr_renamed_1 * 1.0f + cfr_renamed_1;
        this.i.g = cfr_renamed_1 * 1.0f - cfr_renamed_1;
        this.j.g = -cfr_renamed_1 * 2.0f + cfr_renamed_1;
        this.k.g = cfr_renamed_1 * 2.0f - cfr_renamed_1;
        cfr_renamed_1 = -(ns.b(f2 * 0.6662f * 2.0f + 0.0f) * 0.4f) * f3;
        cfr_renamed_1 = -(ns.b(f2 * 0.6662f * 2.0f + (float)Math.PI) * 0.4f) * f3;
        cfr_renamed_1 = -(ns.b(f2 * 0.6662f * 2.0f + 1.5707964f) * 0.4f) * f3;
        cfr_renamed_1 = -(ns.b(f2 * 0.6662f * 2.0f + 4.712389f) * 0.4f) * f3;
        cfr_renamed_1 = Math.abs(ns.a(f2 * 0.6662f + 0.0f) * 0.4f) * f3;
        cfr_renamed_1 = Math.abs(ns.a(f2 * 0.6662f + (float)Math.PI) * 0.4f) * f3;
        cfr_renamed_1 = Math.abs(ns.a(f2 * 0.6662f + 1.5707964f) * 0.4f) * f3;
        cfr_renamed_1 = Math.abs(ns.a(f2 * 0.6662f + 4.712389f) * 0.4f) * f3;
        this.d.g += cfr_renamed_1;
        this.e.g += -cfr_renamed_1;
        this.f.g += cfr_renamed_1;
        this.g.g += -cfr_renamed_1;
        this.h.g += cfr_renamed_1;
        this.i.g += -cfr_renamed_1;
        this.j.g += cfr_renamed_1;
        this.k.g += -cfr_renamed_1;
        this.d.h += cfr_renamed_1;
        this.e.h += -cfr_renamed_1;
        this.f.h += cfr_renamed_1;
        this.g.h += -cfr_renamed_1;
        this.h.h += cfr_renamed_1;
        this.i.h += -cfr_renamed_1;
        this.j.h += cfr_renamed_1;
        this.k.h += -cfr_renamed_1;
    }
}

