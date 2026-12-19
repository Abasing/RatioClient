/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
import org.lwjgl.opengl.GL11;

public class bfn {
    private static final jy a = new jy("textures/map/map_background.png");
    private static final jy b = new jy("textures/misc/underwater.png");
    private final ave c;
    private zx d;
    private float e;
    private float f;
    private final biu g;
    private final bjh h;
    private int i = -1;

    public bfn(ave ave2) {
        this.c = ave2;
        this.g = ave2.af();
        this.h = ave2.ag();
    }

    public void a(pr pr2, zx zx2, bgr.b b2) {
        if (zx2 == null) {
            return;
        }
        zw zw2 = zx2.b();
        afh cfr_renamed_0 = afh.a(zw2);
        bfl.E();
        if (this.h.a(zx2)) {
            bfl.a(2.0f, 2.0f, 2.0f);
            if (this.a(cfr_renamed_0)) {
                bfl.a(false);
            }
        }
        this.h.a(zx2, pr2, b2);
        if (this.a(cfr_renamed_0)) {
            bfl.a(true);
        }
        bfl.F();
    }

    private boolean a(afh afh2) {
        return afh2 != null && afh2.m() == adf.d;
    }

    private void a(float f2, float f3) {
        bfl.E();
        bfl.b(f2, 1.0f, 0.0f, 0.0f);
        bfl.b(f3, 0.0f, 1.0f, 0.0f);
        avc.b();
        bfl.F();
    }

    private void a(bet bet2) {
        int n2 = this.c.f.b(new cj(bet2.s, bet2.t + (double)bet2.aS(), bet2.u), 0);
        float cfr_renamed_0 = n2 & 0xFFFF;
        float cfr_renamed_2 = n2 >> 16;
        bqs.a(bqs.r, cfr_renamed_0, cfr_renamed_2);
    }

    private void a(bew bew2, float f2) {
        cfr_renamed_1 = bew2.i + (bew2.g - bew2.i) * f2;
        cfr_renamed_1 = bew2.h + (bew2.f - bew2.h) * f2;
        bfl.b((bew2.z - cfr_renamed_1) * 0.1f, 1.0f, 0.0f, 0.0f);
        bfl.b((bew2.y - cfr_renamed_1) * 0.1f, 0.0f, 1.0f, 0.0f);
    }

    private float c(float f2) {
        cfr_renamed_1 = 1.0f - f2 / 45.0f + 0.1f;
        cfr_renamed_1 = ns.a(cfr_renamed_1, 0.0f, 1.0f);
        cfr_renamed_1 = -ns.b(cfr_renamed_1 * (float)Math.PI) * 0.5f + 0.5f;
        return cfr_renamed_1;
    }

    private void a(bln bln2) {
        bfl.E();
        bfl.b(54.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(64.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(-62.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(0.25f, -0.85f, 0.75f);
        bln2.b(this.c.h);
        bfl.F();
    }

    private void b(bln bln2) {
        bfl.E();
        bfl.b(92.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(45.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(41.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(-0.3f, -1.1f, 0.45f);
        bln2.c(this.c.h);
        bfl.F();
    }

    private void b(bet bet2) {
        this.c.P().a(bet2.i());
        biv biv2 = this.g.a(this.c.h);
        bln cfr_renamed_0 = (bln)biv2;
        if (!bet2.ax()) {
            bfl.p();
            this.a(cfr_renamed_0);
            this.b(cfr_renamed_0);
            bfl.o();
        }
    }

    private void a(bet bet2, float f2, float f3, float f4) {
        cfr_renamed_1 = -0.4f * ns.a(ns.c(f4) * (float)Math.PI);
        cfr_renamed_1 = 0.2f * ns.a(ns.c(f4) * (float)Math.PI * 2.0f);
        cfr_renamed_1 = -0.2f * ns.a(f4 * (float)Math.PI);
        bfl.b(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        cfr_renamed_1 = this.c(f2);
        bfl.b(0.0f, 0.04f, -0.72f);
        bfl.b(0.0f, f3 * -1.2f, 0.0f);
        bfl.b(0.0f, cfr_renamed_1 * -0.5f, 0.0f);
        bfl.b(90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(cfr_renamed_1 * -85.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(0.0f, 1.0f, 0.0f, 0.0f);
        this.b(bet2);
        cfr_renamed_1 = ns.a(f4 * f4 * (float)Math.PI);
        cfr_renamed_1 = ns.a(ns.c(f4) * (float)Math.PI);
        bfl.b(cfr_renamed_1 * -20.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(cfr_renamed_1 * -20.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(cfr_renamed_1 * -80.0f, 1.0f, 0.0f, 0.0f);
        bfl.a(0.38f, 0.38f, 0.38f);
        bfl.b(90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(0.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(-1.0f, -1.0f, 0.0f);
        bfl.a(0.015625f, 0.015625f, 0.015625f);
        this.c.P().a(a);
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)-1.0f);
        cfr_renamed_0.a(7, bms.g);
        cfr_renamed_0.b(-7.0, 135.0, 0.0).a(0.0, 1.0).d();
        cfr_renamed_0.b(135.0, 135.0, 0.0).a(1.0, 1.0).d();
        cfr_renamed_0.b(135.0, -7.0, 0.0).a(1.0, 0.0).d();
        cfr_renamed_0.b(-7.0, -7.0, 0.0).a(0.0, 0.0).d();
        bfx2.b();
        atg cfr_renamed_2 = zy.bd.a(this.d, this.c.f);
        if (cfr_renamed_2 != null) {
            this.c.o.k().a(cfr_renamed_2, false);
        }
    }

    private void a(bet bet2, float f2, float f3) {
        cfr_renamed_1 = -0.3f * ns.a(ns.c(f3) * (float)Math.PI);
        cfr_renamed_1 = 0.4f * ns.a(ns.c(f3) * (float)Math.PI * 2.0f);
        cfr_renamed_1 = -0.4f * ns.a(f3 * (float)Math.PI);
        bfl.b(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        bfl.b(0.64000005f, -0.6f, -0.71999997f);
        bfl.b(0.0f, f2 * -0.6f, 0.0f);
        bfl.b(45.0f, 0.0f, 1.0f, 0.0f);
        cfr_renamed_1 = ns.a(f3 * f3 * (float)Math.PI);
        cfr_renamed_1 = ns.a(ns.c(f3) * (float)Math.PI);
        bfl.b(cfr_renamed_1 * 70.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(cfr_renamed_1 * -20.0f, 0.0f, 0.0f, 1.0f);
        this.c.P().a(bet2.i());
        bfl.b(-1.0f, 3.6f, 3.5f);
        bfl.b(120.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(200.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(-135.0f, 0.0f, 1.0f, 0.0f);
        bfl.a(1.0f, 1.0f, 1.0f);
        bfl.b(5.6f, 0.0f, 0.0f);
        biv biv2 = this.g.a(this.c.h);
        bfl.p();
        bln cfr_renamed_0 = (bln)biv2;
        cfr_renamed_0.b(this.c.h);
        bfl.o();
    }

    private void d(float f2) {
        cfr_renamed_1 = -0.4f * ns.a(ns.c(f2) * (float)Math.PI);
        cfr_renamed_1 = 0.2f * ns.a(ns.c(f2) * (float)Math.PI * 2.0f);
        cfr_renamed_1 = -0.2f * ns.a(f2 * (float)Math.PI);
        bfl.b(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
    }

    private void a(bet bet2, float f2) {
        cfr_renamed_1 = (float)bet2.bR() - f2 + 1.0f;
        cfr_renamed_1 = cfr_renamed_1 / (float)this.d.l();
        cfr_renamed_1 = ns.e(ns.b(cfr_renamed_1 / 4.0f * (float)Math.PI) * 0.1f);
        if (cfr_renamed_1 >= 0.8f) {
            cfr_renamed_1 = 0.0f;
        }
        bfl.b(0.0f, cfr_renamed_1, 0.0f);
        cfr_renamed_1 = 1.0f - (float)Math.pow(cfr_renamed_1, 27.0);
        bfl.b(cfr_renamed_1 * 0.6f, cfr_renamed_1 * -0.5f, cfr_renamed_1 * 0.0f);
        bfl.b(cfr_renamed_1 * 90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(cfr_renamed_1 * 10.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(cfr_renamed_1 * 30.0f, 0.0f, 0.0f, 1.0f);
    }

    private void b(float f2, float f3) {
        bfl.b(0.56f, -0.52f, -0.71999997f);
        bfl.b(0.0f, f2 * -0.6f, 0.0f);
        bfl.b(45.0f, 0.0f, 1.0f, 0.0f);
        cfr_renamed_1 = ns.a(f3 * f3 * (float)Math.PI);
        cfr_renamed_1 = ns.a(ns.c(f3) * (float)Math.PI);
        bfl.b(cfr_renamed_1 * -20.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(cfr_renamed_1 * -20.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(cfr_renamed_1 * -80.0f, 1.0f, 0.0f, 0.0f);
        bfl.a(0.4f, 0.4f, 0.4f);
    }

    private void a(float f2, bet bet2) {
        bfl.b(-18.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(-12.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(-8.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(-0.9f, 0.2f, 0.0f);
        float f3 = (float)this.d.l() - ((float)bet2.bR() - f2 + 1.0f);
        cfr_renamed_1 = f3 / 20.0f;
        cfr_renamed_1 = (cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * 2.0f) / 3.0f;
        if (cfr_renamed_1 > 1.0f) {
            cfr_renamed_1 = 1.0f;
        }
        if (cfr_renamed_1 > 0.1f) {
            cfr_renamed_1 = ns.a((f3 - 0.1f) * 1.3f);
            cfr_renamed_1 = cfr_renamed_1 - 0.1f;
            cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1;
            bfl.b(cfr_renamed_1 * 0.0f, cfr_renamed_1 * 0.01f, cfr_renamed_1 * 0.0f);
        }
        bfl.b(cfr_renamed_1 * 0.0f, cfr_renamed_1 * 0.0f, cfr_renamed_1 * 0.1f);
        bfl.a(1.0f, 1.0f, 1.0f + cfr_renamed_1 * 0.2f);
    }

    private void d() {
        bfl.b(-0.5f, 0.2f, 0.0f);
        bfl.b(30.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(-80.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(60.0f, 0.0f, 1.0f, 0.0f);
    }

    public void a(float f2) {
        f3 = 1.0f - (this.f + (this.e - this.f) * f2);
        bew bew2 = this.c.h;
        float cfr_renamed_0 = bew2.l(f2);
        float cfr_renamed_2 = bew2.B + (bew2.z - bew2.B) * f2;
        float cfr_renamed_4 = bew2.A + (bew2.y - bew2.A) * f2;
        this.a(cfr_renamed_2, cfr_renamed_4);
        this.a(bew2);
        this.a(bew2, f2);
        bfl.B();
        bfl.E();
        if (this.d != null) {
            if (this.d.b() == zy.bd) {
                this.a(bew2, cfr_renamed_2, f3, cfr_renamed_0);
            } else if (bew2.bR() > 0) {
                aba aba2 = this.d.m();
                switch (aba2) {
                    case a: {
                        this.b(f3, 0.0f);
                        break;
                    }
                    case b: 
                    case c: {
                        this.a((bet)bew2, f2);
                        this.b(f3, 0.0f);
                        break;
                    }
                    case d: {
                        this.b(f3, 0.0f);
                        this.d();
                        break;
                    }
                    case e: {
                        this.b(f3, 0.0f);
                        this.a(f2, bew2);
                    }
                }
            } else {
                float f3;
                this.d(cfr_renamed_0);
                this.b(f3, cfr_renamed_0);
            }
            this.a((pr)bew2, this.d, bgr.b.c);
        } else if (!bew2.ax()) {
            this.a(bew2, f3, cfr_renamed_0);
        }
        bfl.F();
        bfl.C();
        avc.a();
    }

    public void b(float f2) {
        bfl.c();
        if (this.c.h.aj()) {
            alz cfr_renamed_5 = this.c.f.p(new cj(this.c.h));
            bew cfr_renamed_0 = this.c.h;
            for (int i2 = 0; i2 < 8; ++i2) {
                double d2 = cfr_renamed_0.s + (double)(((float)((i2 >> 0) % 2) - 0.5f) * cfr_renamed_0.J * 0.8f);
                cfr_renamed_1 = cfr_renamed_0.t + (double)(((float)((i2 >> 1) % 2) - 0.5f) * 0.1f);
                cfr_renamed_1 = cfr_renamed_0.u + (double)(((float)((i2 >> 2) % 2) - 0.5f) * cfr_renamed_0.J * 0.8f);
                cj cfr_renamed_2 = new cj(d2, cfr_renamed_1 + (double)cfr_renamed_0.aS(), cfr_renamed_1);
                alz cfr_renamed_4 = this.c.f.p(cfr_renamed_2);
                if (!cfr_renamed_4.c().w()) continue;
                cfr_renamed_5 = cfr_renamed_4;
            }
            if (cfr_renamed_5.c().b() != -1) {
                this.a(f2, this.c.ae().a().a(cfr_renamed_5));
            }
        }
        if (!this.c.h.v()) {
            if (this.c.h.a(arm.h)) {
                this.e(f2);
            }
            if (this.c.h.at()) {
                this.f(f2);
            }
        }
        bfl.d();
    }

    private void a(float f2, bmi bmi2) {
        this.c.P().a(bmh.g);
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        float cfr_renamed_2 = 0.1f;
        bfl.c(0.1f, 0.1f, 0.1f, 0.5f);
        bfl.E();
        float cfr_renamed_4 = -1.0f;
        float cfr_renamed_5 = 1.0f;
        float cfr_renamed_6 = -1.0f;
        float cfr_renamed_7 = 1.0f;
        float cfr_renamed_8 = -0.5f;
        float cfr_renamed_9 = bmi2.e();
        float cfr_renamed_10 = bmi2.f();
        float cfr_renamed_11 = bmi2.g();
        float cfr_renamed_12 = bmi2.h();
        cfr_renamed_0.a(7, bms.g);
        cfr_renamed_0.b(-1.0, -1.0, -0.5).a(cfr_renamed_10, cfr_renamed_12).d();
        cfr_renamed_0.b(1.0, -1.0, -0.5).a(cfr_renamed_9, cfr_renamed_12).d();
        cfr_renamed_0.b(1.0, 1.0, -0.5).a(cfr_renamed_9, cfr_renamed_11).d();
        cfr_renamed_0.b(-1.0, 1.0, -0.5).a(cfr_renamed_10, cfr_renamed_11).d();
        bfx2.b();
        bfl.F();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void e(float f2) {
        this.c.P().a(b);
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        float cfr_renamed_2 = this.c.h.c(f2);
        bfl.c(cfr_renamed_2, cfr_renamed_2, cfr_renamed_2, 0.5f);
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.E();
        float cfr_renamed_4 = 4.0f;
        float cfr_renamed_5 = -1.0f;
        float cfr_renamed_6 = 1.0f;
        float cfr_renamed_7 = -1.0f;
        float cfr_renamed_8 = 1.0f;
        float cfr_renamed_9 = -0.5f;
        float cfr_renamed_10 = -this.c.h.y / 64.0f;
        float cfr_renamed_11 = this.c.h.z / 64.0f;
        cfr_renamed_0.a(7, bms.g);
        cfr_renamed_0.b(-1.0, -1.0, -0.5).a(4.0f + cfr_renamed_10, 4.0f + cfr_renamed_11).d();
        cfr_renamed_0.b(1.0, -1.0, -0.5).a(0.0f + cfr_renamed_10, 4.0f + cfr_renamed_11).d();
        cfr_renamed_0.b(1.0, 1.0, -0.5).a(0.0f + cfr_renamed_10, 0.0f + cfr_renamed_11).d();
        cfr_renamed_0.b(-1.0, 1.0, -0.5).a(4.0f + cfr_renamed_10, 0.0f + cfr_renamed_11).d();
        bfx2.b();
        bfl.F();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.k();
    }

    private void f(float f2) {
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        bfl.c(1.0f, 1.0f, 1.0f, 0.9f);
        bfl.c(519);
        bfl.a(false);
        bfl.l();
        bfl.a(770, 771, 1, 0);
        float cfr_renamed_2 = 1.0f;
        for (int i2 = 0; i2 < 2; ++i2) {
            bfl.E();
            bmi bmi2 = this.c.T().a("minecraft:blocks/fire_layer_1");
            this.c.P().a(bmh.g);
            float cfr_renamed_4 = bmi2.e();
            float cfr_renamed_5 = bmi2.f();
            float cfr_renamed_6 = bmi2.g();
            float cfr_renamed_7 = bmi2.h();
            float cfr_renamed_8 = (0.0f - cfr_renamed_2) / 2.0f;
            float cfr_renamed_9 = cfr_renamed_8 + cfr_renamed_2;
            float cfr_renamed_10 = 0.0f - cfr_renamed_2 / 2.0f;
            float cfr_renamed_11 = cfr_renamed_10 + cfr_renamed_2;
            float cfr_renamed_12 = -0.5f;
            bfl.b((float)(-(i2 * 2 - 1)) * 0.24f, -0.3f, 0.0f);
            bfl.b((float)(i2 * 2 - 1) * 10.0f, 0.0f, 1.0f, 0.0f);
            cfr_renamed_0.a(7, bms.g);
            cfr_renamed_0.b((double)cfr_renamed_8, (double)cfr_renamed_10, (double)cfr_renamed_12).a(cfr_renamed_5, cfr_renamed_7).d();
            cfr_renamed_0.b((double)cfr_renamed_9, (double)cfr_renamed_10, (double)cfr_renamed_12).a(cfr_renamed_4, cfr_renamed_7).d();
            cfr_renamed_0.b((double)cfr_renamed_9, (double)cfr_renamed_11, (double)cfr_renamed_12).a(cfr_renamed_4, cfr_renamed_6).d();
            cfr_renamed_0.b((double)cfr_renamed_8, (double)cfr_renamed_11, (double)cfr_renamed_12).a(cfr_renamed_5, cfr_renamed_6).d();
            bfx2.b();
            bfl.F();
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.k();
        bfl.a(true);
        bfl.c(515);
    }

    public void a() {
        this.f = this.e;
        bew bew2 = this.c.h;
        zx cfr_renamed_0 = bew2.bi.h();
        boolean cfr_renamed_2 = false;
        if (this.d != null && cfr_renamed_0 != null) {
            if (!this.d.c(cfr_renamed_0)) {
                cfr_renamed_2 = true;
            }
        } else {
            cfr_renamed_2 = this.d != null || cfr_renamed_0 != null;
        }
        float cfr_renamed_4 = 0.4f;
        float cfr_renamed_5 = cfr_renamed_2 ? 0.0f : 1.0f;
        float cfr_renamed_6 = ns.a(cfr_renamed_5 - this.e, -cfr_renamed_4, cfr_renamed_4);
        this.e += cfr_renamed_6;
        if (this.e < 0.1f) {
            this.d = cfr_renamed_0;
            this.i = bew2.bi.c;
        }
    }

    public void b() {
        this.e = 0.0f;
    }

    public void c() {
        this.e = 0.0f;
    }
}

