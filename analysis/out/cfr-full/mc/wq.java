/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class wq
extends pk
implements wv {
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private afh g;
    private int h;
    private boolean i;
    public int a;
    public int b;
    public pk c;
    private int ar;
    private int as;
    private double at = 2.0;
    private int au;

    public wq(adm adm2) {
        super(adm2);
        this.j = 10.0;
        this.a(0.5f, 0.5f);
    }

    public wq(adm adm2, double d2, double d3, double d4) {
        super(adm2);
        this.j = 10.0;
        this.a(0.5f, 0.5f);
        this.b(d2, d3, d4);
    }

    public wq(adm adm2, pr pr2, pr pr3, float f2, float f3) {
        super(adm2);
        this.j = 10.0;
        this.c = pr2;
        if (pr2 instanceof wn) {
            this.a = 1;
        }
        this.t = pr2.t + (double)pr2.aS() - (double)0.1f;
        double d2 = pr3.s - pr2.s;
        cfr_renamed_1 = pr3.aR().b + (double)(pr3.K / 3.0f) - this.t;
        cfr_renamed_1 = pr3.u - pr2.u;
        cfr_renamed_1 = ns.a(d2 * d2 + cfr_renamed_1 * cfr_renamed_1);
        if (cfr_renamed_1 < 1.0E-7) {
            return;
        }
        float cfr_renamed_0 = (float)(ns.b(cfr_renamed_1, d2) * 180.0 / 3.1415927410125732) - 90.0f;
        float cfr_renamed_2 = (float)(-(ns.b(cfr_renamed_1, cfr_renamed_1) * 180.0 / 3.1415927410125732));
        cfr_renamed_1 = d2 / cfr_renamed_1;
        cfr_renamed_1 = cfr_renamed_1 / cfr_renamed_1;
        this.b(pr2.s + cfr_renamed_1, this.t, pr2.u + cfr_renamed_1, cfr_renamed_0, cfr_renamed_2);
        float cfr_renamed_4 = (float)(cfr_renamed_1 * (double)0.2f);
        this.c(d2, cfr_renamed_1 + (double)cfr_renamed_4, cfr_renamed_1, f2, f3);
    }

    public wq(adm adm2, pr pr2, float f2) {
        super(adm2);
        this.j = 10.0;
        this.c = pr2;
        if (pr2 instanceof wn) {
            this.a = 1;
        }
        this.a(0.5f, 0.5f);
        this.b(pr2.s, pr2.t + (double)pr2.aS(), pr2.u, pr2.y, pr2.z);
        this.s -= (double)(ns.b(this.y / 180.0f * (float)Math.PI) * 0.16f);
        this.t -= (double)0.1f;
        this.u -= (double)(ns.a(this.y / 180.0f * (float)Math.PI) * 0.16f);
        this.b(this.s, this.t, this.u);
        this.v = -ns.a(this.y / 180.0f * (float)Math.PI) * ns.b(this.z / 180.0f * (float)Math.PI);
        this.x = ns.b(this.y / 180.0f * (float)Math.PI) * ns.b(this.z / 180.0f * (float)Math.PI);
        this.w = -ns.a(this.z / 180.0f * (float)Math.PI);
        this.c(this.v, this.w, this.x, f2 * 1.5f, 1.0f);
    }

    @Override
    protected void h() {
        this.ac.a(16, Byte.valueOf((byte)0));
    }

    @Override
    public void c(double d2, double d3, double d4, float f2, float f3) {
        cfr_renamed_1 = ns.a(d2 * d2 + d3 * d3 + d4 * d4);
        d2 /= (double)cfr_renamed_1;
        d3 /= (double)cfr_renamed_1;
        d4 /= (double)cfr_renamed_1;
        d2 += this.V.nextGaussian() * (double)(this.V.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)f3;
        d3 += this.V.nextGaussian() * (double)(this.V.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)f3;
        d4 += this.V.nextGaussian() * (double)(this.V.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)f3;
        this.v = d2 *= (double)f2;
        this.w = d3 *= (double)f2;
        this.x = d4 *= (double)f2;
        cfr_renamed_1 = ns.a(d2 * d2 + d4 * d4);
        this.A = this.y = (float)(ns.b(d2, d4) * 180.0 / 3.1415927410125732);
        this.B = this.z = (float)(ns.b(d3, cfr_renamed_1) * 180.0 / 3.1415927410125732);
        this.ar = 0;
    }

    @Override
    public void a(double d2, double d3, double d4, float f2, float f3, int n2, boolean bl2) {
        this.b(d2, d3, d4);
        this.b(f2, f3);
    }

    @Override
    public void i(double d2, double d3, double d4) {
        this.v = d2;
        this.w = d3;
        this.x = d4;
        if (this.B == 0.0f && this.A == 0.0f) {
            float f2 = ns.a(d2 * d2 + d4 * d4);
            this.A = this.y = (float)(ns.b(d2, d4) * 180.0 / 3.1415927410125732);
            this.B = this.z = (float)(ns.b(d3, f2) * 180.0 / 3.1415927410125732);
            this.B = this.z;
            this.A = this.y;
            this.b(this.s, this.t, this.u, this.y, this.z);
            this.ar = 0;
        }
    }

    @Override
    public void t_() {
        float f2;
        float cfr_renamed_7;
        Object cfr_renamed_11;
        int cfr_renamed_12;
        Object object;
        afh afh2;
        super.t_();
        if (this.B == 0.0f && this.A == 0.0f) {
            float f3 = ns.a(this.v * this.v + this.x * this.x);
            this.A = this.y = (float)(ns.b(this.v, this.x) * 180.0 / 3.1415927410125732);
            this.B = this.z = (float)(ns.b(this.w, f3) * 180.0 / 3.1415927410125732);
        }
        if ((afh2 = (cfr_renamed_1 = this.o.p(cfr_renamed_1 = new cj(this.d, this.e, this.f))).c()).t() != arm.a) {
            afh2.a((adq)this.o, cfr_renamed_1);
            object = afh2.a(this.o, cfr_renamed_1, cfr_renamed_1);
            if (object != null && ((aug)object).a(new aui(this.s, this.t, this.u))) {
                this.i = true;
            }
        }
        if (this.b > 0) {
            --this.b;
        }
        if (this.i) {
            int cfr_renamed_0 = afh2.c(cfr_renamed_1);
            if (afh2 != this.g || cfr_renamed_0 != this.h) {
                this.i = false;
                this.v *= (double)(this.V.nextFloat() * 0.2f);
                this.w *= (double)(this.V.nextFloat() * 0.2f);
                this.x *= (double)(this.V.nextFloat() * 0.2f);
                this.ar = 0;
                this.as = 0;
            } else {
                ++this.ar;
                if (this.ar >= 1200) {
                    this.J();
                }
            }
            return;
        }
        ++this.as;
        object = new aui(this.s, this.t, this.u);
        aui cfr_renamed_2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
        auh cfr_renamed_4 = this.o.a((aui)object, cfr_renamed_2, false, true, false);
        object = new aui(this.s, this.t, this.u);
        cfr_renamed_2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
        if (cfr_renamed_4 != null) {
            cfr_renamed_2 = new aui(cfr_renamed_4.c.a, cfr_renamed_4.c.b, cfr_renamed_4.c.c);
        }
        cfr_renamed_1 = null;
        List<pk> cfr_renamed_5 = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
        double cfr_renamed_6 = 0.0;
        for (cfr_renamed_12 = 0; cfr_renamed_12 < cfr_renamed_5.size(); ++cfr_renamed_12) {
            cfr_renamed_11 = cfr_renamed_5.get(cfr_renamed_12);
            if (!((pk)cfr_renamed_11).ad() || cfr_renamed_11 == this.c && this.as < 5) continue;
            cfr_renamed_7 = 0.3f;
            object2 = ((pk)cfr_renamed_11).aR().b(cfr_renamed_7, cfr_renamed_7, cfr_renamed_7);
            auh cfr_renamed_8 = ((aug)object2).a((aui)object, cfr_renamed_2);
            if (cfr_renamed_8 == null || !((cfr_renamed_1 = ((aui)object).g(cfr_renamed_8.c)) < cfr_renamed_6) && cfr_renamed_6 != 0.0) continue;
            cfr_renamed_1 = cfr_renamed_11;
            cfr_renamed_6 = cfr_renamed_1;
        }
        if (cfr_renamed_1 != null) {
            cfr_renamed_4 = new auh((pk)cfr_renamed_1);
        }
        if (cfr_renamed_4 != null && cfr_renamed_4.d != null && cfr_renamed_4.d instanceof wn) {
            wn wn2 = (wn)cfr_renamed_4.d;
            if (wn2.bA.a || this.c instanceof wn && !((wn)this.c).a(wn2)) {
                cfr_renamed_4 = null;
            }
        }
        if (cfr_renamed_4 != null) {
            if (cfr_renamed_4.d != null) {
                float f4 = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
                int cfr_renamed_9 = ns.f((double)f4 * this.at);
                if (this.l()) {
                    cfr_renamed_9 += this.V.nextInt(cfr_renamed_9 / 2 + 2);
                }
                ow cfr_renamed_10 = this.c == null ? ow.a(this, (pk)this) : ow.a(this, this.c);
                if (this.at() && !(cfr_renamed_4.d instanceof vo)) {
                    cfr_renamed_4.d.e(5);
                }
                if (cfr_renamed_4.d.a(cfr_renamed_10, (float)cfr_renamed_9)) {
                    if (cfr_renamed_4.d instanceof pr) {
                        Object object2 = (pr)cfr_renamed_4.d;
                        if (!this.o.D) {
                            ((pr)object2).o(((pr)object2).bv() + 1);
                        }
                        if (this.au > 0 && (cfr_renamed_1 = ns.a(this.v * this.v + this.x * this.x)) > 0.0f) {
                            cfr_renamed_4.d.g(this.v * (double)this.au * (double)0.6f / (double)cfr_renamed_1, 0.1, this.x * (double)this.au * (double)0.6f / (double)cfr_renamed_1);
                        }
                        if (this.c instanceof pr) {
                            ack.a((pr)object2, this.c);
                            ack.b((pr)this.c, (pk)object2);
                        }
                        if (this.c != null && cfr_renamed_4.d != this.c && cfr_renamed_4.d instanceof wn && this.c instanceof lf) {
                            ((lf)this.c).a.a(new gm(6, 0.0f));
                        }
                    }
                    this.a("random.bowhit", 1.0f, 1.2f / (this.V.nextFloat() * 0.2f + 0.9f));
                    if (!(cfr_renamed_4.d instanceof vo)) {
                        this.J();
                    }
                } else {
                    this.v *= (double)-0.1f;
                    this.w *= (double)-0.1f;
                    this.x *= (double)-0.1f;
                    this.y += 180.0f;
                    this.A += 180.0f;
                    this.as = 0;
                }
            } else {
                cj cj2 = cfr_renamed_4.a();
                this.d = cj2.n();
                this.e = cj2.o();
                this.f = cj2.p();
                cfr_renamed_11 = this.o.p(cj2);
                this.g = cfr_renamed_11.c();
                this.h = this.g.c((alz)cfr_renamed_11);
                this.v = (float)(cfr_renamed_4.c.a - this.s);
                this.w = (float)(cfr_renamed_4.c.b - this.t);
                this.x = (float)(cfr_renamed_4.c.c - this.u);
                cfr_renamed_7 = ns.a(this.v * this.v + this.w * this.w + this.x * this.x);
                this.s -= this.v / (double)cfr_renamed_7 * (double)0.05f;
                this.t -= this.w / (double)cfr_renamed_7 * (double)0.05f;
                this.u -= this.x / (double)cfr_renamed_7 * (double)0.05f;
                this.a("random.bowhit", 1.0f, 1.2f / (this.V.nextFloat() * 0.2f + 0.9f));
                this.i = true;
                this.b = 7;
                this.a(false);
                if (this.g.t() != arm.a) {
                    this.g.a(this.o, cj2, (alz)cfr_renamed_11, this);
                }
            }
        }
        if (this.l()) {
            for (cfr_renamed_12 = 0; cfr_renamed_12 < 4; ++cfr_renamed_12) {
                this.o.a(cy.j, this.s + this.v * (double)cfr_renamed_12 / 4.0, this.t + this.w * (double)cfr_renamed_12 / 4.0, this.u + this.x * (double)cfr_renamed_12 / 4.0, -this.v, -this.w + 0.2, -this.x, new int[0]);
            }
        }
        this.s += this.v;
        this.t += this.w;
        this.u += this.x;
        float f5 = ns.a(this.v * this.v + this.x * this.x);
        this.y = (float)(ns.b(this.v, this.x) * 180.0 / 3.1415927410125732);
        this.z = (float)(ns.b(this.w, f5) * 180.0 / 3.1415927410125732);
        while (this.z - this.B < -180.0f) {
            this.B -= 360.0f;
        }
        while (this.z - this.B >= 180.0f) {
            this.B += 360.0f;
        }
        while (this.y - this.A < -180.0f) {
            this.A -= 360.0f;
        }
        while (this.y - this.A >= 180.0f) {
            this.A += 360.0f;
        }
        this.z = this.B + (this.z - this.B) * 0.2f;
        this.y = this.A + (this.y - this.A) * 0.2f;
        f2 = 0.99f;
        cfr_renamed_1 = 0.05f;
        if (this.V()) {
            for (int i2 = 0; i2 < 4; ++i2) {
                float f6 = 0.25f;
                this.o.a(cy.e, this.s - this.v * (double)f6, this.t - this.w * (double)f6, this.u - this.x * (double)f6, this.v, this.w, this.x, new int[0]);
            }
            f2 = 0.6f;
        }
        if (this.U()) {
            this.N();
        }
        this.v *= (double)f2;
        this.w *= (double)f2;
        this.x *= (double)f2;
        this.w -= (double)cfr_renamed_1;
        this.b(this.s, this.t, this.u);
        this.Q();
    }

    @Override
    public void b(dn dn2) {
        dn2.a("xTile", (short)this.d);
        dn2.a("yTile", (short)this.e);
        dn2.a("zTile", (short)this.f);
        dn2.a("life", (short)this.ar);
        jy jy2 = (jy)afh.c.c(this.g);
        dn2.a("inTile", jy2 == null ? "" : jy2.toString());
        dn2.a("inData", (byte)this.h);
        dn2.a("shake", (byte)this.b);
        dn2.a("inGround", (byte)(this.i ? (char)'\u0001' : '\u0000'));
        dn2.a("pickup", (byte)this.a);
        dn2.a("damage", this.at);
    }

    @Override
    public void a(dn dn2) {
        this.d = dn2.e("xTile");
        this.e = dn2.e("yTile");
        this.f = dn2.e("zTile");
        this.ar = dn2.e("life");
        this.g = dn2.b("inTile", 8) ? afh.b(dn2.j("inTile")) : afh.c(dn2.d("inTile") & 0xFF);
        this.h = dn2.d("inData") & 0xFF;
        this.b = dn2.d("shake") & 0xFF;
        boolean bl2 = this.i = dn2.d("inGround") == 1;
        if (dn2.b("damage", 99)) {
            this.at = dn2.i("damage");
        }
        if (dn2.b("pickup", 99)) {
            this.a = dn2.d("pickup");
        } else if (dn2.b("player", 99)) {
            this.a = dn2.n("player") ? 1 : 0;
        }
    }

    @Override
    public void d(wn wn2) {
        boolean bl2;
        if (this.o.D || !this.i || this.b > 0) {
            return;
        }
        boolean bl3 = bl2 = this.a == 1 || this.a == 2 && wn2.bA.d;
        if (this.a == 1 && !wn2.bi.a(new zx(zy.g, 1))) {
            bl2 = false;
        }
        if (bl2) {
            this.a("random.pop", 0.2f, ((this.V.nextFloat() - this.V.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            wn2.a(this, 1);
            this.J();
        }
    }

    @Override
    protected boolean s_() {
        return false;
    }

    public void b(double d2) {
        this.at = d2;
    }

    public double j() {
        return this.at;
    }

    public void a(int n2) {
        this.au = n2;
    }

    @Override
    public boolean aD() {
        return false;
    }

    @Override
    public float aS() {
        return 0.0f;
    }

    public void a(boolean bl2) {
        byte by = this.ac.a(16);
        if (bl2) {
            this.ac.b(16, (byte)(by | 1));
        } else {
            this.ac.b(16, (byte)(by & 0xFFFFFFFE));
        }
    }

    public boolean l() {
        byte by = this.ac.a(16);
        return (by & 1) != 0;
    }
}

