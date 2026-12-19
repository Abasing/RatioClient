/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
import org.lwjgl.opengl.GL11;

public abstract class biv<T extends pk> {
    private static final jy a = new jy("textures/misc/shadow.png");
    protected final biu b;
    protected float c;
    protected float d = 1.0f;

    protected biv(biu biu2) {
        this.b = biu2;
    }

    public boolean a(T t2, bia bia2, double d2, double d3, double d4) {
        aug aug2 = ((pk)t2).aR();
        if (aug2.b() || aug2.a() == 0.0) {
            aug2 = new aug(((pk)t2).s - 2.0, ((pk)t2).t - 2.0, ((pk)t2).u - 2.0, ((pk)t2).s + 2.0, ((pk)t2).t + 2.0, ((pk)t2).u + 2.0);
        }
        return ((pk)t2).h(d2, d3, d4) && (((pk)t2).ah || bia2.a(aug2));
    }

    public void a(T t2, double d2, double d3, double d4, float f2, float f3) {
        this.a(t2, d2, d3, d4);
    }

    protected void a(T t2, double d2, double d3, double d4) {
        if (!this.b(t2)) {
            return;
        }
        this.a(t2, ((pk)t2).f_().d(), d2, d3, d4, 64);
    }

    protected boolean b(T t2) {
        return ((pk)t2).aO() && ((pk)t2).l_();
    }

    protected void a(T t2, double d2, double d3, double d4, String string, float f2, double d5) {
        this.a(t2, string, d2, d3, d4, 64);
    }

    protected abstract jy a(T var1);

    protected boolean c(T t2) {
        jy jy2 = this.a(t2);
        if (jy2 == null) {
            return false;
        }
        this.a(jy2);
        return true;
    }

    public void a(jy jy2) {
        this.b.a.a(jy2);
    }

    private void a(pk pk2, double d2, double d3, double d4, float f2) {
        bfl.f();
        bmh bmh2 = ave.A().T();
        bmi cfr_renamed_0 = bmh2.a("minecraft:blocks/fire_layer_0");
        bmi cfr_renamed_2 = bmh2.a("minecraft:blocks/fire_layer_1");
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        float cfr_renamed_4 = pk2.J * 1.4f;
        bfl.a(cfr_renamed_4, cfr_renamed_4, cfr_renamed_4);
        bfx cfr_renamed_5 = bfx.a();
        bfd cfr_renamed_6 = cfr_renamed_5.c();
        float cfr_renamed_7 = 0.5f;
        float cfr_renamed_8 = 0.0f;
        float cfr_renamed_9 = pk2.K / cfr_renamed_4;
        float cfr_renamed_10 = (float)(pk2.t - pk2.aR().b);
        bfl.b(-this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(0.0f, 0.0f, -0.3f + (float)((int)cfr_renamed_9) * 0.02f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        float cfr_renamed_11 = 0.0f;
        int cfr_renamed_12 = 0;
        cfr_renamed_6.a(7, bms.g);
        while (cfr_renamed_9 > 0.0f) {
            bmi bmi2 = cfr_renamed_12 % 2 == 0 ? cfr_renamed_0 : cfr_renamed_2;
            this.a(bmh.g);
            float cfr_renamed_3 = bmi2.e();
            float cfr_renamed_13 = bmi2.g();
            float cfr_renamed_14 = bmi2.f();
            float cfr_renamed_15 = bmi2.h();
            if (cfr_renamed_12 / 2 % 2 == 0) {
                float f3 = cfr_renamed_14;
                cfr_renamed_14 = cfr_renamed_3;
                cfr_renamed_3 = f3;
            }
            cfr_renamed_6.b((double)(cfr_renamed_7 - cfr_renamed_8), (double)(0.0f - cfr_renamed_10), (double)cfr_renamed_11).a(cfr_renamed_14, cfr_renamed_15).d();
            cfr_renamed_6.b((double)(-cfr_renamed_7 - cfr_renamed_8), (double)(0.0f - cfr_renamed_10), (double)cfr_renamed_11).a(cfr_renamed_3, cfr_renamed_15).d();
            cfr_renamed_6.b((double)(-cfr_renamed_7 - cfr_renamed_8), (double)(1.4f - cfr_renamed_10), (double)cfr_renamed_11).a(cfr_renamed_3, cfr_renamed_13).d();
            cfr_renamed_6.b((double)(cfr_renamed_7 - cfr_renamed_8), (double)(1.4f - cfr_renamed_10), (double)cfr_renamed_11).a(cfr_renamed_14, cfr_renamed_13).d();
            cfr_renamed_9 -= 0.45f;
            cfr_renamed_10 -= 0.45f;
            cfr_renamed_7 *= 0.9f;
            cfr_renamed_11 += 0.03f;
            ++cfr_renamed_12;
        }
        cfr_renamed_5.b();
        bfl.F();
        bfl.e();
    }

    private void c(pk pk22, double d2, double d3, double d4, float f2, float f3) {
        bfl.l();
        bfl.b(770, 771);
        this.b.a.a(a);
        adm adm2 = this.a();
        bfl.a(false);
        float cfr_renamed_0 = this.c;
        if (pk22 instanceof ps) {
            ps ps2 = (ps)pk22;
            cfr_renamed_0 *= ps2.bT();
            if (ps2.j_()) {
                cfr_renamed_0 *= 0.5f;
            }
        }
        double cfr_renamed_2 = pk22.P + (pk22.s - pk22.P) * (double)f3;
        double cfr_renamed_4 = pk22.Q + (pk22.t - pk22.Q) * (double)f3;
        double cfr_renamed_5 = pk22.R + (pk22.u - pk22.R) * (double)f3;
        int cfr_renamed_6 = ns.c(cfr_renamed_2 - (double)cfr_renamed_0);
        int cfr_renamed_7 = ns.c(cfr_renamed_2 + (double)cfr_renamed_0);
        int cfr_renamed_8 = ns.c(cfr_renamed_4 - (double)cfr_renamed_0);
        int cfr_renamed_9 = ns.c(cfr_renamed_4);
        int cfr_renamed_10 = ns.c(cfr_renamed_5 - (double)cfr_renamed_0);
        int cfr_renamed_11 = ns.c(cfr_renamed_5 + (double)cfr_renamed_0);
        double cfr_renamed_12 = d2 - cfr_renamed_2;
        double cfr_renamed_3 = d3 - cfr_renamed_4;
        double cfr_renamed_13 = d4 - cfr_renamed_5;
        bfx cfr_renamed_14 = bfx.a();
        bfd cfr_renamed_15 = cfr_renamed_14.c();
        cfr_renamed_15.a(7, bms.i);
        for (cj cj2 : cj.b(new cj(cfr_renamed_6, cfr_renamed_8, cfr_renamed_10), new cj(cfr_renamed_7, cfr_renamed_9, cfr_renamed_11))) {
            afh afh2 = adm2.p(cj2.b()).c();
            if (afh2.b() == -1 || adm2.l(cj2) <= 3) continue;
            this.a(afh2, d2, d3, d4, cj2, f2, cfr_renamed_0, cfr_renamed_12, cfr_renamed_3, cfr_renamed_13);
        }
        cfr_renamed_14.b();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.k();
        bfl.a(true);
    }

    private adm a() {
        return this.b.b;
    }

    private void a(afh afh2, double d2, double d3, double d4, cj cj2, float f2, float f3, double d5, double d6, double d7) {
        if (!afh2.d()) {
            return;
        }
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        double cfr_renamed_2 = ((double)f2 - (d3 - ((double)cj2.o() + d6)) / 2.0) * 0.5 * (double)this.a().o(cj2);
        if (cfr_renamed_2 < 0.0) {
            return;
        }
        if (cfr_renamed_2 > 1.0) {
            cfr_renamed_2 = 1.0;
        }
        double cfr_renamed_4 = (double)cj2.n() + afh2.B() + d5;
        double cfr_renamed_5 = (double)cj2.n() + afh2.C() + d5;
        double cfr_renamed_6 = (double)cj2.o() + afh2.D() + d6 + 0.015625;
        double cfr_renamed_7 = (double)cj2.p() + afh2.F() + d7;
        double cfr_renamed_8 = (double)cj2.p() + afh2.G() + d7;
        float cfr_renamed_9 = (float)((d2 - cfr_renamed_4) / 2.0 / (double)f3 + 0.5);
        float cfr_renamed_10 = (float)((d2 - cfr_renamed_5) / 2.0 / (double)f3 + 0.5);
        float cfr_renamed_11 = (float)((d4 - cfr_renamed_7) / 2.0 / (double)f3 + 0.5);
        float cfr_renamed_12 = (float)((d4 - cfr_renamed_8) / 2.0 / (double)f3 + 0.5);
        cfr_renamed_0.b(cfr_renamed_4, cfr_renamed_6, cfr_renamed_7).a(cfr_renamed_9, cfr_renamed_11).a(1.0f, 1.0f, 1.0f, (float)cfr_renamed_2).d();
        cfr_renamed_0.b(cfr_renamed_4, cfr_renamed_6, cfr_renamed_8).a(cfr_renamed_9, cfr_renamed_12).a(1.0f, 1.0f, 1.0f, (float)cfr_renamed_2).d();
        cfr_renamed_0.b(cfr_renamed_5, cfr_renamed_6, cfr_renamed_8).a(cfr_renamed_10, cfr_renamed_12).a(1.0f, 1.0f, 1.0f, (float)cfr_renamed_2).d();
        cfr_renamed_0.b(cfr_renamed_5, cfr_renamed_6, cfr_renamed_7).a(cfr_renamed_10, cfr_renamed_11).a(1.0f, 1.0f, 1.0f, (float)cfr_renamed_2).d();
    }

    public static void a(aug aug2, double d2, double d3, double d4) {
        bfl.x();
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        cfr_renamed_0.c(d2, d3, d4);
        cfr_renamed_0.a(7, bms.h);
        cfr_renamed_0.b(aug2.a, aug2.e, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.e, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.b, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.b, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.b, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.b, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.e, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.e, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.b, aug2.c).c(0.0f, -1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.b, aug2.c).c(0.0f, -1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.b, aug2.f).c(0.0f, -1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.b, aug2.f).c(0.0f, -1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.e, aug2.f).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.e, aug2.f).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.e, aug2.c).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.e, aug2.c).c(0.0f, 1.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.b, aug2.f).c(-1.0f, 0.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.e, aug2.f).c(-1.0f, 0.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.e, aug2.c).c(-1.0f, 0.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.a, aug2.b, aug2.c).c(-1.0f, 0.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.b, aug2.c).c(1.0f, 0.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.e, aug2.c).c(1.0f, 0.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.e, aug2.f).c(1.0f, 0.0f, 0.0f).d();
        cfr_renamed_0.b(aug2.d, aug2.b, aug2.f).c(1.0f, 0.0f, 0.0f).d();
        bfx2.b();
        cfr_renamed_0.c(0.0, 0.0, 0.0);
        bfl.w();
    }

    public void b(pk pk2, double d2, double d3, double d4, float f2, float f3) {
        if (this.b.g == null) {
            return;
        }
        if (this.b.g.W && this.c > 0.0f && !pk2.ax() && this.b.a() && (cfr_renamed_1 = (float)((1.0 - (cfr_renamed_1 = this.b.b(pk2.s, pk2.t, pk2.u)) / 256.0) * (double)this.d)) > 0.0f) {
            this.c(pk2, d2, d3, d4, cfr_renamed_1, f3);
        }
        if (!(!pk2.aJ() || pk2 instanceof wn && ((wn)pk2).v())) {
            this.a(pk2, d2, d3, d4, f3);
        }
    }

    public avn c() {
        return this.b.c();
    }

    protected void a(T t2, String string, double d2, double d3, double d4, int n2) {
        double d5 = ((pk)t2).h(this.b.c);
        if (d5 > (double)(n2 * n2)) {
            return;
        }
        avn cfr_renamed_0 = this.c();
        float cfr_renamed_2 = 1.6f;
        float cfr_renamed_4 = 0.016666668f * cfr_renamed_2;
        bfl.E();
        bfl.b((float)d2 + 0.0f, (float)d3 + ((pk)t2).K + 0.5f, (float)d4);
        GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        bfl.b(-this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(this.b.f, 1.0f, 0.0f, 0.0f);
        bfl.a(-cfr_renamed_4, -cfr_renamed_4, cfr_renamed_4);
        bfl.f();
        bfl.a(false);
        bfl.i();
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfx cfr_renamed_5 = bfx.a();
        bfd cfr_renamed_6 = cfr_renamed_5.c();
        int cfr_renamed_7 = 0;
        if (string.equals("deadmau5")) {
            cfr_renamed_7 = -10;
        }
        int cfr_renamed_8 = cfr_renamed_0.a(string) / 2;
        bfl.x();
        cfr_renamed_6.a(7, bms.f);
        cfr_renamed_6.b((double)(-cfr_renamed_8 - 1), (double)(-1 + cfr_renamed_7), 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
        cfr_renamed_6.b((double)(-cfr_renamed_8 - 1), (double)(8 + cfr_renamed_7), 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
        cfr_renamed_6.b((double)(cfr_renamed_8 + 1), (double)(8 + cfr_renamed_7), 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
        cfr_renamed_6.b((double)(cfr_renamed_8 + 1), (double)(-1 + cfr_renamed_7), 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
        cfr_renamed_5.b();
        bfl.w();
        cfr_renamed_0.a(string, -cfr_renamed_0.a(string) / 2, cfr_renamed_7, 0x20FFFFFF);
        bfl.j();
        bfl.a(true);
        cfr_renamed_0.a(string, -cfr_renamed_0.a(string) / 2, cfr_renamed_7, -1);
        bfl.e();
        bfl.k();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.F();
    }

    public biu d() {
        return this.b;
    }
}

