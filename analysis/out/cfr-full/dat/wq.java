/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ack
 *  adq
 *  alz
 *  arm
 *  auh
 *  cj
 *  cy
 *  ff
 *  gm
 *  jy
 *  lf
 *  ns
 *  ow
 *  wv
 *  zy
 */
import java.util.List;
import net.badlion.a.UR;
import net.badlion.a.aCU;
import net.badlion.a.afB;
import net.badlion.a.db;

public class wq
extends pk
implements wv {
    public int d = -1;
    public int e = -1;
    public int f = -1;
    private afh g;
    private int h;
    public boolean i;
    public int a;
    public int b;
    public pk c;
    private int ar;
    private int as;
    private double at = 2.0;
    private int au;
    public aCU customCosmetic;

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
            this.customCosmetic = db.getInstance().eY().bsA().K(pr2.aK());
            this.a = 1;
        }
        this.t = pr2.t + (double)pr2.aS() - (double)0.1f;
        double d2 = pr3.s - pr2.s;
        double d3 = pr3.aR().b + (double)(pr3.K / 3.0f) - this.t;
        double d4 = pr3.u - pr2.u;
        double d5 = ns.a((double)(d2 * d2 + d4 * d4));
        if (d5 >= 1.0E-7) {
            float f4 = (float)(ns.b((double)d4, (double)d2) * 180.0 / Math.PI) - 90.0f;
            float f5 = (float)(-(ns.b((double)d3, (double)d5) * 180.0 / Math.PI));
            double d6 = d2 / d5;
            double d7 = d4 / d5;
            this.b(pr2.s + d6, this.t, pr2.u + d7, f4, f5);
            float f6 = (float)(d5 * (double)0.2f);
            this.c(d2, d3 + (double)f6, d4, f2, f3);
        }
    }

    public wq(adm adm2, pr pr2, float f2) {
        super(adm2);
        this.j = 10.0;
        this.c = pr2;
        if (pr2 instanceof wn) {
            this.customCosmetic = db.getInstance().eY().bsA().K(pr2.aK());
            this.a = 1;
        }
        this.a(0.5f, 0.5f);
        this.b(pr2.s, pr2.t + (double)pr2.aS(), pr2.u, pr2.y, pr2.z);
        this.s -= (double)(ns.b((float)(this.y / 180.0f * (float)Math.PI)) * 0.16f);
        this.t -= (double)0.1f;
        this.u -= (double)(ns.a((float)(this.y / 180.0f * (float)Math.PI)) * 0.16f);
        this.b(this.s, this.t, this.u);
        this.v = -ns.a((float)(this.y / 180.0f * (float)Math.PI)) * ns.b((float)(this.z / 180.0f * (float)Math.PI));
        this.x = ns.b((float)(this.y / 180.0f * (float)Math.PI)) * ns.b((float)(this.z / 180.0f * (float)Math.PI));
        this.w = -ns.a((float)(this.z / 180.0f * (float)Math.PI));
        this.c(this.v, this.w, this.x, f2 * 1.5f, 1.0f);
    }

    @Override
    protected void h() {
        this.ac.a(16, Byte.valueOf((byte)0));
    }

    public void c(double d2, double d3, double d4, float f2, float f3) {
        float f4 = ns.a((double)(d2 * d2 + d3 * d3 + d4 * d4));
        d2 /= (double)f4;
        d3 /= (double)f4;
        d4 /= (double)f4;
        d2 += this.V.nextGaussian() * (double)(this.V.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)f3;
        d3 += this.V.nextGaussian() * (double)(this.V.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)f3;
        d4 += this.V.nextGaussian() * (double)(this.V.nextBoolean() ? -1 : 1) * (double)0.0075f * (double)f3;
        this.v = d2 *= (double)f2;
        this.w = d3 *= (double)f2;
        this.x = d4 *= (double)f2;
        float f5 = ns.a((double)(d2 * d2 + d4 * d4));
        this.A = this.y = (float)(ns.b((double)d2, (double)d4) * 180.0 / Math.PI);
        this.B = this.z = (float)(ns.b((double)d3, (double)f5) * 180.0 / Math.PI);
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
            float f2 = ns.a((double)(d2 * d2 + d4 * d4));
            this.A = this.y = (float)(ns.b((double)d2, (double)d4) * 180.0 / Math.PI);
            this.B = this.z = (float)(ns.b((double)d3, (double)f2) * 180.0 / Math.PI);
            this.B = this.z;
            this.A = this.y;
            this.b(this.s, this.t, this.u, this.y, this.z);
            this.ar = 0;
        }
    }

    @Override
    public void t_() {
        Object object;
        cj cj2;
        alz alz2;
        afh afh2;
        super.t_();
        if (this.B == 0.0f && this.A == 0.0f) {
            float f2 = ns.a((double)(this.v * this.v + this.x * this.x));
            this.A = this.y = (float)(ns.b((double)this.v, (double)this.x) * 180.0 / Math.PI);
            this.B = this.z = (float)(ns.b((double)this.w, (double)f2) * 180.0 / Math.PI);
        }
        if ((afh2 = (alz2 = this.o.p(cj2 = new cj(this.d, this.e, this.f))).c()).t() != arm.a) {
            afh2.a((adq)this.o, cj2);
            object = afh2.a(this.o, cj2, alz2);
            if (object != null && ((aug)object).a(new aui(this.s, this.t, this.u))) {
                this.i = true;
            }
        }
        if (this.b > 0) {
            --this.b;
        }
        if (this.i) {
            int n2 = afh2.c(alz2);
            if (afh2 == this.g && n2 == this.h) {
                ++this.ar;
                if (this.ar >= 1200) {
                    this.J();
                }
            } else {
                this.i = false;
                this.v *= (double)(this.V.nextFloat() * 0.2f);
                this.w *= (double)(this.V.nextFloat() * 0.2f);
                this.x *= (double)(this.V.nextFloat() * 0.2f);
                this.ar = 0;
                this.as = 0;
            }
        } else {
            Object object2;
            pk pk2;
            int n3;
            ++this.as;
            object = new aui(this.s, this.t, this.u);
            aui aui2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
            auh auh2 = this.o.a((aui)object, aui2, false, true, false);
            object = new aui(this.s, this.t, this.u);
            aui2 = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
            if (auh2 != null) {
                aui2 = new aui(auh2.c.a, auh2.c.b, auh2.c.c);
            }
            pk pk3 = null;
            List<pk> list = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
            double d2 = 0.0;
            for (n3 = 0; n3 < list.size(); ++n3) {
                double d3;
                pk2 = list.get(n3);
                if (!pk2.ad() || pk2 == this.c && this.as < 5) continue;
                float f3 = 0.3f;
                object2 = pk2.aR().b(f3, f3, f3);
                auh auh3 = ((aug)object2).a((aui)object, aui2);
                if (auh3 == null || !((d3 = ((aui)object).g(auh3.c)) < d2) && d2 != 0.0) continue;
                pk3 = pk2;
                d2 = d3;
            }
            if (pk3 != null) {
                auh2 = new auh(pk3);
            }
            if (auh2 != null && auh2.d != null && auh2.d instanceof wn) {
                wn wn2 = (wn)auh2.d;
                if (wn2.bA.a || this.c instanceof wn && !((wn)this.c).a(wn2)) {
                    auh2 = null;
                }
                if (this.c instanceof wn && auh2 != null) {
                    db.getInstance().getWrapper().getActiveModProfile().getOofMod().axv().a(((wn)this.c).getBadlionEntity(), wn2.getBadlionEntity(), afB.ARROW);
                }
            }
            if (auh2 != null) {
                if (auh2.d != null) {
                    float f4 = ns.a((double)(this.v * this.v + this.w * this.w + this.x * this.x));
                    int n4 = ns.f((double)((double)f4 * this.at));
                    if (this.l()) {
                        n4 += this.V.nextInt(n4 / 2 + 2);
                    }
                    ow ow2 = this.c == null ? ow.a((wq)this, (pk)this) : ow.a((wq)this, (pk)this.c);
                    if (this.at() && !(auh2.d instanceof vo)) {
                        auh2.d.e(5);
                    }
                    if (auh2.d.a(ow2, (float)n4)) {
                        if (auh2.d instanceof pr) {
                            float f5;
                            object2 = (pr)auh2.d;
                            if (!this.o.D) {
                                ((pr)object2).o(((pr)object2).bv() + 1);
                                if (object2 instanceof wn) {
                                    ((pr)object2).getCosmeticRenderData().ai(this.customCosmetic);
                                    ((pr)object2).getCosmeticRenderData().bud();
                                }
                            }
                            if (this.au > 0 && (f5 = ns.a((double)(this.v * this.v + this.x * this.x))) > 0.0f) {
                                auh2.d.g(this.v * (double)this.au * (double)0.6f / (double)f5, 0.1, this.x * (double)this.au * (double)0.6f / (double)f5);
                            }
                            if (this.c instanceof pr) {
                                ack.a((pr)object2, (pk)this.c);
                                ack.b((pr)((pr)this.c), (pk)object2);
                            }
                            if (this.c != null && auh2.d != this.c && auh2.d instanceof wn && this.c instanceof lf) {
                                ((lf)this.c).a.a((ff)new gm(6, 0.0f));
                            }
                        }
                        this.a("random.bowhit", 1.0f, 1.2f / (this.V.nextFloat() * 0.2f + 0.9f));
                        if (!(auh2.d instanceof vo)) {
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
                    if (this.o.D) {
                        db.getInstance().getWrapper().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity(), auh2.d.getBadlionEntity());
                    }
                } else {
                    n3 = this.g == null ? 1 : 0;
                    pk2 = auh2.a();
                    this.d = pk2.n();
                    this.e = pk2.o();
                    this.f = pk2.p();
                    alz alz3 = this.o.p((cj)pk2);
                    this.g = alz3.c();
                    this.h = this.g.c(alz3);
                    this.v = (float)(auh2.c.a - this.s);
                    this.w = (float)(auh2.c.b - this.t);
                    this.x = (float)(auh2.c.c - this.u);
                    float f6 = ns.a((double)(this.v * this.v + this.w * this.w + this.x * this.x));
                    this.s -= this.v / (double)f6 * (double)0.05f;
                    this.t -= this.w / (double)f6 * (double)0.05f;
                    this.u -= this.x / (double)f6 * (double)0.05f;
                    this.a("random.bowhit", 1.0f, 1.2f / (this.V.nextFloat() * 0.2f + 0.9f));
                    this.i = true;
                    this.b = 7;
                    this.a(false);
                    if (this.g.t() != arm.a) {
                        this.g.a(this.o, (cj)pk2, alz3, this);
                    }
                    if (n3 != 0 && this.e().D) {
                        db.getInstance().getWrapper().getActiveModProfile().getPvpInfo().a((UR)this.getBadlionEntity());
                    }
                }
            }
            if (this.l()) {
                for (n3 = 0; n3 < 4; ++n3) {
                    this.o.a(cy.j, this.s + this.v * (double)n3 / 4.0, this.t + this.w * (double)n3 / 4.0, this.u + this.x * (double)n3 / 4.0, -this.v, -this.w + 0.2, -this.x, new int[0]);
                }
            }
            this.s += this.v;
            this.t += this.w;
            this.u += this.x;
            float f7 = ns.a((double)(this.v * this.v + this.x * this.x));
            this.y = (float)(ns.b((double)this.v, (double)this.x) * 180.0 / Math.PI);
            this.z = (float)(ns.b((double)this.w, (double)f7) * 180.0 / Math.PI);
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
            float f8 = 0.99f;
            float f9 = 0.05f;
            if (this.V()) {
                for (int i2 = 0; i2 < 4; ++i2) {
                    float f10 = 0.25f;
                    this.o.a(cy.e, this.s - this.v * (double)f10, this.t - this.w * (double)f10, this.u - this.x * (double)f10, this.v, this.w, this.x, new int[0]);
                }
                f8 = 0.6f;
            }
            if (this.U()) {
                this.N();
            }
            this.v *= (double)f8;
            this.w *= (double)f8;
            this.x *= (double)f8;
            this.w -= (double)f9;
            this.b(this.s, this.t, this.u);
            this.Q();
        }
    }

    @Override
    public void b(dn dn2) {
        dn2.a("xTile", (short)this.d);
        dn2.a("yTile", (short)this.e);
        dn2.a("zTile", (short)this.f);
        dn2.a("life", (short)this.ar);
        jy jy2 = (jy)afh.c.c((Object)this.g);
        dn2.a("inTile", jy2 == null ? "" : jy2.toString());
        dn2.a("inData", (byte)this.h);
        dn2.a("shake", (byte)this.b);
        dn2.a("inGround", (byte)(this.i ? 1 : 0));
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
        if (!this.o.D && this.i && this.b <= 0) {
            boolean bl2;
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
        byte by2 = this.ac.a(16);
        if (bl2) {
            this.ac.b(16, (byte)(by2 | 1));
        } else {
            this.ac.b(16, (byte)(by2 & 0xFFFFFFFE));
        }
    }

    public boolean l() {
        byte by2 = this.ac.a(16);
        return (by2 & 1) != 0;
    }

    public boolean isStuck() {
        return this.i || this.as == 0;
    }
}

