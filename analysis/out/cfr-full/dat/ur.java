/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ack
 *  afi
 *  arm
 *  auh
 *  cj
 *  cy
 *  jy
 *  na
 *  ns
 *  oa
 *  ow
 *  pp
 *  us
 *  zd
 *  zp$a
 *  zy
 */
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.badlion.a.UI;
import net.badlion.a.UN;
import net.badlion.a.UR;
import net.badlion.a.afB;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.client.Wrapper;

public class ur
extends pk {
    private static final List<us> d = Arrays.asList(new us(new zx((zw)zy.T), 10).a(0.9f), new us(new zx(zy.aF), 10), new us(new zx(zy.aX), 10), new us(new zx((zw)zy.bz), 10), new us(new zx(zy.F), 5), new us(new zx(zy.aR), 2).a(0.9f), new us(new zx(zy.z), 10), new us(new zx(zy.y), 5), new us(new zx(zy.aW, 10, zd.p.b()), 1), new us(new zx((afh)afi.bR), 10), new us(new zx(zy.bt), 10));
    private static final List<us> e = Arrays.asList(new us(new zx(afi.bx), 1), new us(new zx(zy.co), 1), new us(new zx(zy.aA), 1), new us(new zx((zw)zy.f), 1).a(0.25f).a(), new us(new zx(zy.aR), 1).a(0.25f).a(), new us(new zx(zy.aL), 1).a());
    private static final List<us> f = Arrays.asList(new us(new zx(zy.aU, 1, zp.a.a.a()), 60), new us(new zx(zy.aU, 1, zp.a.b.a()), 25), new us(new zx(zy.aU, 1, zp.a.c.a()), 2), new us(new zx(zy.aU, 1, zp.a.d.a()), 13));
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private afh ar;
    private boolean as;
    public int a;
    public wn b;
    private int at;
    private int au;
    private int av;
    private int aw;
    private int ax;
    private float ay;
    public pk c;
    private int az;
    private double aA;
    private double aB;
    private double aC;
    private double aD;
    private double aE;
    private double aF;
    private double aG;
    private double aH;
    private boolean hasHitWater = false;
    private boolean hasHitGround;
    private boolean hasHitEntity;

    public static List<us> j() {
        return f;
    }

    public ur(adm adm2) {
        super(adm2);
        this.a(0.25f, 0.25f);
        this.ah = true;
    }

    public ur(adm adm2, double d2, double d3, double d4, wn wn2) {
        this(adm2);
        this.b(d2, d3, d4);
        this.ah = true;
        this.b = wn2;
        if (this.isThePlayerAngler()) {
            ais.bhK.E(this.getBadlionEntity());
        }
        wn2.bG = this;
    }

    public ur(adm adm2, wn wn2) {
        super(adm2);
        this.ah = true;
        this.b = wn2;
        this.b.bG = this;
        this.a(0.25f, 0.25f);
        this.b(wn2.s, wn2.t + (double)wn2.aS(), wn2.u, wn2.y, wn2.z);
        this.s -= (double)(ns.b((float)(this.y / 180.0f * (float)Math.PI)) * 0.16f);
        this.t -= (double)0.1f;
        this.u -= (double)(ns.a((float)(this.y / 180.0f * (float)Math.PI)) * 0.16f);
        this.b(this.s, this.t, this.u);
        float f2 = 0.4f;
        this.v = -ns.a((float)(this.y / 180.0f * (float)Math.PI)) * ns.b((float)(this.z / 180.0f * (float)Math.PI)) * f2;
        this.x = ns.b((float)(this.y / 180.0f * (float)Math.PI)) * ns.b((float)(this.z / 180.0f * (float)Math.PI)) * f2;
        this.w = -ns.a((float)(this.z / 180.0f * (float)Math.PI)) * f2;
        this.c(this.v, this.w, this.x, 1.5f, 1.0f);
    }

    @Override
    protected void h() {
    }

    @Override
    public boolean a(double d2) {
        double d3 = this.aR().a() * 4.0;
        if (Double.isNaN(d3)) {
            d3 = 4.0;
        }
        return d2 < (d3 *= 64.0) * d3;
    }

    public void c(double d2, double d3, double d4, float f2, float f3) {
        float f4 = ns.a((double)(d2 * d2 + d3 * d3 + d4 * d4));
        d2 /= (double)f4;
        d3 /= (double)f4;
        d4 /= (double)f4;
        d2 += this.V.nextGaussian() * (double)0.0075f * (double)f3;
        d3 += this.V.nextGaussian() * (double)0.0075f * (double)f3;
        d4 += this.V.nextGaussian() * (double)0.0075f * (double)f3;
        this.v = d2 *= (double)f2;
        this.w = d3 *= (double)f2;
        this.x = d4 *= (double)f2;
        float f5 = ns.a((double)(d2 * d2 + d4 * d4));
        this.A = this.y = (float)(ns.b((double)d2, (double)d4) * 180.0 / 3.1415927410125732);
        this.B = this.z = (float)(ns.b((double)d3, (double)f5) * 180.0 / 3.1415927410125732);
        this.at = 0;
    }

    @Override
    public void a(double d2, double d3, double d4, float f2, float f3, int n2, boolean bl2) {
        this.aA = d2;
        this.aB = d3;
        this.aC = d4;
        this.aD = f2;
        this.aE = f3;
        this.az = n2;
        this.v = this.aF;
        this.w = this.aG;
        this.x = this.aH;
    }

    @Override
    public void i(double d2, double d3, double d4) {
        this.aF = this.v = d2;
        this.aG = this.w = d3;
        this.aH = this.x = d4;
    }

    @Override
    public void t_() {
        super.t_();
        if (this.az > 0) {
            double d2 = this.s + (this.aA - this.s) / (double)this.az;
            double d3 = this.t + (this.aB - this.t) / (double)this.az;
            double d4 = this.u + (this.aC - this.u) / (double)this.az;
            double d5 = ns.g((double)(this.aD - (double)this.y));
            this.y = (float)((double)this.y + d5 / (double)this.az);
            this.z = (float)((double)this.z + (this.aE - (double)this.z) / (double)this.az);
            --this.az;
            this.b(d2, d3, d4);
            this.b(this.y, this.z);
        } else {
            Object object;
            if (!this.o.D) {
                object = this.b.bZ();
                if (this.b.I || !this.b.ai() || object == null || ((zx)object).b() != zy.aR || this.h(this.b) > 1024.0) {
                    this.J();
                    this.b.bG = null;
                    return;
                }
                if (this.c != null) {
                    if (!this.c.I) {
                        this.s = this.c.s;
                        double d6 = this.c.K;
                        this.t = this.c.aR().b + d6 * 0.8;
                        this.u = this.c.u;
                        return;
                    }
                    this.c = null;
                }
            }
            if (this.a > 0) {
                --this.a;
            }
            if (this.as) {
                if (this.o.p(new cj(this.g, this.h, this.i)).c() == this.ar) {
                    ++this.at;
                    if (this.at == 1200) {
                        this.J();
                    }
                    return;
                }
                this.as = false;
                this.v *= (double)(this.V.nextFloat() * 0.2f);
                this.w *= (double)(this.V.nextFloat() * 0.2f);
                this.x *= (double)(this.V.nextFloat() * 0.2f);
                this.at = 0;
                this.au = 0;
            } else {
                ++this.au;
            }
            object = new aui(this.s, this.t, this.u);
            aui aui2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
            auh auh2 = this.o.a((aui)object, aui2);
            object = new aui(this.s, this.t, this.u);
            aui2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
            if (auh2 != null) {
                aui2 = new aui(auh2.c.a, auh2.c.b, auh2.c.c);
            }
            pk pk2 = null;
            List<pk> list = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
            double d7 = 0.0;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                double d8;
                pk pk3 = list.get(i2);
                if (!pk3.ad() || pk3 == this.b && this.au < 5) continue;
                float f2 = 0.3f;
                aug aug2 = pk3.aR().b(f2, f2, f2);
                auh auh3 = aug2.a((aui)object, aui2);
                if (auh3 == null || !((d8 = ((aui)object).g(auh3.c)) < d7) && d7 != 0.0) continue;
                pk2 = pk3;
                d7 = d8;
            }
            if (pk2 != null) {
                auh2 = new auh(pk2);
            }
            if (auh2 != null) {
                if (auh2.d != null) {
                    if (auh2.d.a(ow.a((pk)this, (pk)this.b), 0.0f)) {
                        this.c = auh2.d;
                    }
                    if (this.o.D && !this.hasHitEntity) {
                        this.hasHitEntity = true;
                        Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity(), auh2.d.getBadlionEntity());
                    }
                } else {
                    if (!this.hasHitGround && this.o.D) {
                        this.hasHitGround = true;
                        Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity());
                    }
                    this.as = true;
                }
            }
            if (!this.as) {
                double d9;
                this.d(this.v, this.w, this.x);
                float f3 = ns.a((double)(this.v * this.v + this.x * this.x));
                this.y = (float)(ns.b((double)this.v, (double)this.x) * 180.0 / 3.1415927410125732);
                this.z = (float)(ns.b((double)this.w, (double)f3) * 180.0 / 3.1415927410125732);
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
                float f4 = 0.92f;
                if (this.C || this.D) {
                    f4 = 0.5f;
                }
                int n2 = 5;
                double d10 = 0.0;
                for (int i3 = 0; i3 < n2; ++i3) {
                    aug aug3 = this.aR();
                    double d11 = aug3.e - aug3.b;
                    double d12 = aug3.b + d11 * (double)i3 / (double)n2;
                    d9 = aug3.b + d11 * (double)(i3 + 1) / (double)n2;
                    aug aug4 = new aug(aug3.a, d12, aug3.c, aug3.d, d9, aug3.f);
                    if (!this.o.b(aug4, arm.h)) continue;
                    d10 += 1.0 / (double)n2;
                }
                if (this.isThePlayerAngler() && !this.hasHitWater && (d10 > 0.0 || this.at())) {
                    ais.bhK.aOc();
                    ais.bhK.fC(this.at());
                    this.hasHitWater = true;
                }
                if (!this.o.D && d10 > 0.0) {
                    le le2 = (le)this.o;
                    int n3 = 1;
                    cj cj2 = new cj((pk)this).a();
                    if (this.V.nextFloat() < 0.25f && this.o.C(cj2)) {
                        n3 = 2;
                    }
                    if (this.V.nextFloat() < 0.5f && !this.o.i(cj2)) {
                        --n3;
                    }
                    if (this.av > 0) {
                        --this.av;
                        if (this.av <= 0) {
                            this.aw = 0;
                            this.ax = 0;
                        }
                    } else if (this.ax > 0) {
                        this.ax -= n3;
                        if (this.ax <= 0) {
                            this.w -= (double)0.2f;
                            this.a("random.splash", 0.25f, 1.0f + (this.V.nextFloat() - this.V.nextFloat()) * 0.4f);
                            float f5 = ns.c((double)this.aR().b);
                            le2.a(cy.e, this.s, (double)(f5 + 1.0f), this.u, (int)(1.0f + this.J * 20.0f), (double)this.J, 0.0, (double)this.J, (double)0.2f, new int[0]);
                            le2.a(cy.g, this.s, (double)(f5 + 1.0f), this.u, (int)(1.0f + this.J * 20.0f), (double)this.J, 0.0, (double)this.J, (double)0.2f, new int[0]);
                            this.av = ns.a((Random)this.V, (int)10, (int)30);
                        } else {
                            double d13;
                            this.ay = (float)((double)this.ay + this.V.nextGaussian() * 4.0);
                            float f6 = this.ay * ((float)Math.PI / 180);
                            float f7 = ns.a((float)f6);
                            float f8 = ns.b((float)f6);
                            d9 = this.s + (double)(f7 * (float)this.ax * 0.1f);
                            double d14 = (float)ns.c((double)this.aR().b) + 1.0f;
                            afh afh2 = le2.p(new cj((int)d9, (int)d14 - 1, (int)(d13 = this.u + (double)(f8 * (float)this.ax * 0.1f)))).c();
                            if (afh2 == afi.j || afh2 == afi.i) {
                                if (this.V.nextFloat() < 0.15f) {
                                    le2.a(cy.e, d9, d14 - (double)0.1f, d13, 1, (double)f7, 0.1, (double)f8, 0.0, new int[0]);
                                }
                                float f9 = f7 * 0.04f;
                                float f10 = f8 * 0.04f;
                                le2.a(cy.g, d9, d14, d13, 0, (double)f10, 0.01, (double)(-f9), 1.0, new int[0]);
                                le2.a(cy.g, d9, d14, d13, 0, (double)(-f10), 0.01, (double)f9, 1.0, new int[0]);
                            }
                        }
                    } else if (this.aw > 0) {
                        this.aw -= n3;
                        float f11 = 0.15f;
                        if (this.aw < 20) {
                            f11 = (float)((double)f11 + (double)(20 - this.aw) * 0.05);
                        } else if (this.aw < 40) {
                            f11 = (float)((double)f11 + (double)(40 - this.aw) * 0.02);
                        } else if (this.aw < 60) {
                            f11 = (float)((double)f11 + (double)(60 - this.aw) * 0.01);
                        }
                        if (this.V.nextFloat() < f11) {
                            double d15;
                            double d16;
                            float f12 = ns.a((Random)this.V, (float)0.0f, (float)360.0f) * ((float)Math.PI / 180);
                            float f13 = ns.a((Random)this.V, (float)25.0f, (float)60.0f);
                            d9 = this.s + (double)(ns.a((float)f12) * f13 * 0.1f);
                            afh afh3 = le2.p(new cj((int)d9, (int)(d16 = (double)((float)ns.c((double)this.aR().b) + 1.0f)) - 1, (int)(d15 = this.u + (double)(ns.b((float)f12) * f13 * 0.1f)))).c();
                            if (afh3 == afi.j || afh3 == afi.i) {
                                le2.a(cy.f, d9, d16, d15, 2 + this.V.nextInt(2), (double)0.1f, 0.0, (double)0.1f, 0.0, new int[0]);
                            }
                        }
                        if (this.aw <= 0) {
                            this.ay = ns.a((Random)this.V, (float)0.0f, (float)360.0f);
                            this.ax = ns.a((Random)this.V, (int)20, (int)80);
                        }
                    } else {
                        this.aw = ns.a((Random)this.V, (int)100, (int)900);
                        this.aw -= ack.h((pr)this.b) * 20 * 5;
                    }
                    if (this.av > 0) {
                        this.w -= (double)(this.V.nextFloat() * this.V.nextFloat() * this.V.nextFloat()) * 0.2;
                    }
                }
                double d17 = d10 * 2.0 - 1.0;
                this.w += (double)0.04f * d17;
                if (d10 > 0.0) {
                    f4 = (float)((double)f4 * 0.9);
                    this.w *= 0.8;
                }
                this.v *= (double)f4;
                this.w *= (double)f4;
                this.x *= (double)f4;
                this.b(this.s, this.t, this.u);
            }
        }
        if (this.c instanceof wn && this.c != this.b) {
            db.getInstance().getWrapper().getActiveModProfile().getOofMod().axv().a(this.b.getBadlionEntity(), ((wn)this.c).getBadlionEntity(), afB.ROD);
        }
    }

    @Override
    public void b(dn dn2) {
        dn2.a("xTile", (short)this.g);
        dn2.a("yTile", (short)this.h);
        dn2.a("zTile", (short)this.i);
        jy jy2 = (jy)afh.c.c((Object)this.ar);
        dn2.a("inTile", jy2 == null ? "" : jy2.toString());
        dn2.a("shake", (byte)this.a);
        dn2.a("inGround", (byte)(this.as ? 1 : 0));
    }

    @Override
    public void a(dn dn2) {
        this.g = dn2.e("xTile");
        this.h = dn2.e("yTile");
        this.i = dn2.e("zTile");
        this.ar = dn2.b("inTile", 8) ? afh.b(dn2.j("inTile")) : afh.c(dn2.d("inTile") & 0xFF);
        this.a = dn2.d("shake") & 0xFF;
        this.as = dn2.d("inGround") == 1;
    }

    public int l() {
        if (this.o.D) {
            if (!this.hasHitEntity && !this.hasHitGround) {
                Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UN)this.getBadlionEntity());
            }
            return 0;
        }
        int n2 = 0;
        if (this.c != null) {
            double d2 = this.b.s - this.s;
            double d3 = this.b.t - this.t;
            double d4 = this.b.u - this.u;
            double d5 = ns.a((double)(d2 * d2 + d3 * d3 + d4 * d4));
            double d6 = 0.1;
            this.c.v += d2 * d6;
            this.c.w += d3 * d6 + (double)ns.a((double)d5) * 0.08;
            this.c.x += d4 * d6;
            n2 = 3;
        } else if (this.av > 0) {
            uz uz2 = new uz(this.o, this.s, this.t, this.u, this.m());
            double d7 = this.b.s - this.s;
            double d8 = this.b.t - this.t;
            double d9 = this.b.u - this.u;
            double d10 = ns.a((double)(d7 * d7 + d8 * d8 + d9 * d9));
            double d11 = 0.1;
            uz2.v = d7 * d11;
            uz2.w = d8 * d11 + (double)ns.a((double)d10) * 0.08;
            uz2.x = d9 * d11;
            this.o.d(uz2);
            this.b.o.d((pk)new pp(this.b.o, this.b.s, this.b.t + 0.5, this.b.u + 0.5, this.V.nextInt(6) + 1));
            n2 = 1;
        }
        if (this.as) {
            n2 = 2;
        }
        this.J();
        this.b.bG = null;
        return n2;
    }

    private zx m() {
        float f2 = this.o.s.nextFloat();
        int n2 = ack.g((pr)this.b);
        int n3 = ack.h((pr)this.b);
        float f3 = 0.1f - (float)n2 * 0.025f - (float)n3 * 0.01f;
        float f4 = 0.05f + (float)n2 * 0.01f - (float)n3 * 0.01f;
        f3 = ns.a((float)f3, (float)0.0f, (float)1.0f);
        f4 = ns.a((float)f4, (float)0.0f, (float)1.0f);
        if (f2 < f3) {
            this.b.b(na.D);
            return ((us)oa.a((Random)this.V, d)).a(this.V);
        }
        if ((f2 -= f3) < f4) {
            this.b.b(na.E);
            return ((us)oa.a((Random)this.V, e)).a(this.V);
        }
        float f5 = f2 - f4;
        this.b.b(na.C);
        return ((us)oa.a((Random)this.V, f)).a(this.V);
    }

    @Override
    public void J() {
        super.J();
        if (this.isThePlayerAngler()) {
            ais.bhK.E((UI)null);
        }
        if (this.b != null) {
            this.b.bG = null;
        }
    }

    public boolean isThePlayerAngler() {
        bew bew2 = ave.A().h;
        return this.b != null && this.b.aK() != null && bew2 != null && this.b.aK().equals(bew2.aK());
    }
}

