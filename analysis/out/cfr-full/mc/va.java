/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.server.MinecraftServer;

public abstract class va
extends pk
implements op {
    private boolean a;
    private String b;
    private static final int[][][] c = new int[][][]{new int[][]{{0, 0, -1}, {0, 0, 1}}, new int[][]{{-1, 0, 0}, {1, 0, 0}}, new int[][]{{-1, -1, 0}, {1, 0, 0}}, new int[][]{{-1, 0, 0}, {1, -1, 0}}, new int[][]{{0, 0, -1}, {0, -1, 1}}, new int[][]{{0, -1, -1}, {0, 0, 1}}, new int[][]{{0, 0, 1}, {1, 0, 0}}, new int[][]{{0, 0, 1}, {-1, 0, 0}}, new int[][]{{0, 0, -1}, {-1, 0, 0}}, new int[][]{{0, 0, -1}, {1, 0, 0}}};
    private int d;
    private double e;
    private double f;
    private double g;
    private double h;
    private double i;
    private double ar;
    private double as;
    private double at;

    public va(adm adm2) {
        super(adm2);
        this.k = true;
        this.a(0.98f, 0.7f);
    }

    public static va a(adm adm2, double d2, double d3, double d4, a a2) {
        switch (a2) {
            case b: {
                return new vb(adm2, d2, d3, d4);
            }
            case c: {
                return new ve(adm2, d2, d3, d4);
            }
            case d: {
                return new vi(adm2, d2, d3, d4);
            }
            case e: {
                return new vh(adm2, d2, d3, d4);
            }
            case f: {
                return new vf(adm2, d2, d3, d4);
            }
            case g: {
                return new vc(adm2, d2, d3, d4);
            }
        }
        return new vg(adm2, d2, d3, d4);
    }

    @Override
    protected boolean s_() {
        return false;
    }

    @Override
    protected void h() {
        this.ac.a(17, new Integer(0));
        this.ac.a(18, new Integer(1));
        this.ac.a(19, new Float(0.0f));
        this.ac.a(20, new Integer(0));
        this.ac.a(21, new Integer(6));
        this.ac.a(22, Byte.valueOf((byte)0));
    }

    @Override
    public aug j(pk pk2) {
        if (pk2.ae()) {
            return pk2.aR();
        }
        return null;
    }

    @Override
    public aug S() {
        return null;
    }

    @Override
    public boolean ae() {
        return true;
    }

    public va(adm adm2, double d2, double d3, double d4) {
        this(adm2);
        this.b(d2, d3, d4);
        this.v = 0.0;
        this.w = 0.0;
        this.x = 0.0;
        this.p = d2;
        this.q = d3;
        this.r = d4;
    }

    @Override
    public double an() {
        return 0.0;
    }

    @Override
    public boolean a(ow ow2, float f2) {
        if (this.o.D || this.I) {
            return true;
        }
        if (this.b(ow2)) {
            return false;
        }
        this.k(-this.r());
        this.j(10);
        this.ac();
        this.a(this.p() + f2 * 10.0f);
        boolean bl2 = cfr_renamed_1 = ow2.j() instanceof wn && ((wn)ow2.j()).bA.d;
        if (cfr_renamed_1 || this.p() > 40.0f) {
            if (this.l != null) {
                this.l.a((pk)null);
            }
            if (!cfr_renamed_1 || this.l_()) {
                this.a(ow2);
            } else {
                this.J();
            }
        }
        return true;
    }

    public void a(ow ow2) {
        this.J();
        if (this.o.Q().b("doEntityDrops")) {
            zx zx2 = new zx(zy.az, 1);
            if (this.b != null) {
                zx2.c(this.b);
            }
            this.a(zx2, 0.0f);
        }
    }

    @Override
    public void ar() {
        this.k(-this.r());
        this.j(10);
        this.a(this.p() + this.p() * 10.0f);
    }

    @Override
    public boolean ad() {
        return !this.I;
    }

    @Override
    public void J() {
        super.J();
    }

    @Override
    public void t_() {
        int cfr_renamed_0;
        if (this.q() > 0) {
            this.j(this.q() - 1);
        }
        if (this.p() > 0.0f) {
            this.a(this.p() - 1.0f);
        }
        if (this.t < -64.0) {
            this.O();
        }
        if (!this.o.D && this.o instanceof le) {
            this.o.B.a("portal");
            MinecraftServer minecraftServer = ((le)this.o).r();
            cfr_renamed_0 = this.L();
            if (this.ak) {
                if (minecraftServer.C()) {
                    if (this.m == null && this.al++ >= cfr_renamed_0) {
                        this.al = cfr_renamed_0;
                        this.aj = this.aq();
                        int n2 = this.o.t.q() == -1 ? 0 : -1;
                        this.c(n2);
                    }
                    this.ak = false;
                }
            } else {
                if (this.al > 0) {
                    this.al -= 4;
                }
                if (this.al < 0) {
                    this.al = 0;
                }
            }
            if (this.aj > 0) {
                --this.aj;
            }
            this.o.B.b();
        }
        if (this.o.D) {
            if (this.d > 0) {
                double d2 = this.s + (this.e - this.s) / (double)this.d;
                cfr_renamed_1 = this.t + (this.f - this.t) / (double)this.d;
                cfr_renamed_1 = this.u + (this.g - this.u) / (double)this.d;
                cfr_renamed_1 = ns.g(this.h - (double)this.y);
                this.y = (float)((double)this.y + cfr_renamed_1 / (double)this.d);
                this.z = (float)((double)this.z + (this.i - (double)this.z) / (double)this.d);
                --this.d;
                this.b(d2, cfr_renamed_1, cfr_renamed_1);
                this.b(this.y, this.z);
            } else {
                this.b(this.s, this.t, this.u);
                this.b(this.y, this.z);
            }
            return;
        }
        this.p = this.s;
        this.q = this.t;
        this.r = this.u;
        this.w -= (double)0.04f;
        int n3 = ns.c(this.s);
        if (afe.e(this.o, new cj(n3, (cfr_renamed_0 = ns.c(this.t)) - 1, n2 = ns.c(this.u)))) {
            --cfr_renamed_0;
        }
        if (afe.d(cfr_renamed_1 = this.o.p(cfr_renamed_1 = new cj(n3, cfr_renamed_0, n2)))) {
            this.a(cfr_renamed_1, cfr_renamed_1);
            if (cfr_renamed_1.c() == afi.cs) {
                this.a(n3, cfr_renamed_0, n2, cfr_renamed_1.b(ais.N));
            }
        } else {
            this.n();
        }
        this.Q();
        this.z = 0.0f;
        double cfr_renamed_2 = this.p - this.s;
        double cfr_renamed_4 = this.r - this.u;
        if (cfr_renamed_2 * cfr_renamed_2 + cfr_renamed_4 * cfr_renamed_4 > 0.001) {
            this.y = (float)(ns.b(cfr_renamed_4, cfr_renamed_2) * 180.0 / Math.PI);
            if (this.a) {
                this.y += 180.0f;
            }
        }
        if ((cfr_renamed_1 = (double)ns.g(this.y - this.A)) < -170.0 || cfr_renamed_1 >= 170.0) {
            this.y += 180.0f;
            this.a = !this.a;
        }
        this.b(this.y, this.z);
        for (pk pk2 : this.o.b(this, this.aR().b(0.2f, 0.0, 0.2f))) {
            if (pk2 == this.l || !pk2.ae() || !(pk2 instanceof va)) continue;
            pk2.i(this);
        }
        if (this.l != null && this.l.I) {
            if (this.l.m == this) {
                this.l.m = null;
            }
            this.l = null;
        }
        this.W();
    }

    protected double m() {
        return 0.4;
    }

    public void a(int n2, int n3, int n4, boolean bl2) {
    }

    protected void n() {
        double d2 = this.m();
        this.v = ns.a(this.v, -d2, d2);
        this.x = ns.a(this.x, -d2, d2);
        if (this.C) {
            this.v *= 0.5;
            this.w *= 0.5;
            this.x *= 0.5;
        }
        this.d(this.v, this.w, this.x);
        if (!this.C) {
            this.v *= (double)0.95f;
            this.w *= (double)0.95f;
            this.x *= (double)0.95f;
        }
    }

    protected void a(cj cj2, alz alz2) {
        double d2;
        this.O = 0.0f;
        aui aui2 = this.k(this.s, this.t, this.u);
        this.t = cj2.o();
        boolean cfr_renamed_0 = false;
        boolean cfr_renamed_2 = false;
        afe cfr_renamed_4 = (afe)alz2.c();
        if (cfr_renamed_4 == afi.D) {
            cfr_renamed_0 = alz2.b(ais.N);
            cfr_renamed_2 = !cfr_renamed_0;
        }
        double cfr_renamed_5 = 0.0078125;
        afe.b cfr_renamed_6 = alz2.b(cfr_renamed_4.n());
        switch (cfr_renamed_6) {
            case c: {
                this.v -= 0.0078125;
                this.t += 1.0;
                break;
            }
            case d: {
                this.v += 0.0078125;
                this.t += 1.0;
                break;
            }
            case e: {
                this.x += 0.0078125;
                this.t += 1.0;
                break;
            }
            case f: {
                this.x -= 0.0078125;
                this.t += 1.0;
            }
        }
        int[][] cfr_renamed_7 = c[cfr_renamed_6.a()];
        double cfr_renamed_8 = cfr_renamed_7[1][0] - cfr_renamed_7[0][0];
        double cfr_renamed_9 = cfr_renamed_7[1][2] - cfr_renamed_7[0][2];
        double cfr_renamed_10 = Math.sqrt(cfr_renamed_8 * cfr_renamed_8 + cfr_renamed_9 * cfr_renamed_9);
        double cfr_renamed_11 = this.v * cfr_renamed_8 + this.x * cfr_renamed_9;
        if (cfr_renamed_11 < 0.0) {
            cfr_renamed_8 = -cfr_renamed_8;
            cfr_renamed_9 = -cfr_renamed_9;
        }
        if ((d2 = Math.sqrt(this.v * this.v + this.x * this.x)) > 2.0) {
            d2 = 2.0;
        }
        this.v = d2 * cfr_renamed_8 / cfr_renamed_10;
        this.x = d2 * cfr_renamed_9 / cfr_renamed_10;
        if (this.l instanceof pr && (cfr_renamed_1 = (double)((pr)this.l).ba) > 0.0) {
            cfr_renamed_1 = -Math.sin(this.l.y * (float)Math.PI / 180.0f);
            cfr_renamed_1 = Math.cos(this.l.y * (float)Math.PI / 180.0f);
            cfr_renamed_1 = this.v * this.v + this.x * this.x;
            if (cfr_renamed_1 < 0.01) {
                this.v += cfr_renamed_1 * 0.1;
                this.x += cfr_renamed_1 * 0.1;
                cfr_renamed_2 = false;
            }
        }
        if (cfr_renamed_2) {
            cfr_renamed_1 = Math.sqrt(this.v * this.v + this.x * this.x);
            if (cfr_renamed_1 < 0.03) {
                this.v *= 0.0;
                this.w *= 0.0;
                this.x *= 0.0;
            } else {
                this.v *= 0.5;
                this.w *= 0.0;
                this.x *= 0.5;
            }
        }
        cfr_renamed_1 = 0.0;
        cfr_renamed_1 = (double)cj2.n() + 0.5 + (double)cfr_renamed_7[0][0] * 0.5;
        cfr_renamed_1 = (double)cj2.p() + 0.5 + (double)cfr_renamed_7[0][2] * 0.5;
        cfr_renamed_1 = (double)cj2.n() + 0.5 + (double)cfr_renamed_7[1][0] * 0.5;
        cfr_renamed_1 = (double)cj2.p() + 0.5 + (double)cfr_renamed_7[1][2] * 0.5;
        cfr_renamed_8 = cfr_renamed_1 - cfr_renamed_1;
        cfr_renamed_9 = cfr_renamed_1 - cfr_renamed_1;
        if (cfr_renamed_8 == 0.0) {
            this.s = (double)cj2.n() + 0.5;
            cfr_renamed_1 = this.u - (double)cj2.p();
        } else if (cfr_renamed_9 == 0.0) {
            this.u = (double)cj2.p() + 0.5;
            cfr_renamed_1 = this.s - (double)cj2.n();
        } else {
            cfr_renamed_1 = this.s - cfr_renamed_1;
            cfr_renamed_1 = this.u - cfr_renamed_1;
            cfr_renamed_1 = (cfr_renamed_1 * cfr_renamed_8 + cfr_renamed_1 * cfr_renamed_9) * 2.0;
        }
        this.s = cfr_renamed_1 + cfr_renamed_8 * cfr_renamed_1;
        this.u = cfr_renamed_1 + cfr_renamed_9 * cfr_renamed_1;
        this.b(this.s, this.t, this.u);
        cfr_renamed_1 = this.v;
        cfr_renamed_1 = this.x;
        if (this.l != null) {
            cfr_renamed_1 *= 0.75;
            cfr_renamed_1 *= 0.75;
        }
        cfr_renamed_1 = this.m();
        cfr_renamed_1 = ns.a(cfr_renamed_1, -cfr_renamed_1, cfr_renamed_1);
        cfr_renamed_1 = ns.a(cfr_renamed_1, -cfr_renamed_1, cfr_renamed_1);
        this.d(cfr_renamed_1, 0.0, cfr_renamed_1);
        if (cfr_renamed_7[0][1] != 0 && ns.c(this.s) - cj2.n() == cfr_renamed_7[0][0] && ns.c(this.u) - cj2.p() == cfr_renamed_7[0][2]) {
            this.b(this.s, this.t + (double)cfr_renamed_7[0][1], this.u);
        } else if (cfr_renamed_7[1][1] != 0 && ns.c(this.s) - cj2.n() == cfr_renamed_7[1][0] && ns.c(this.u) - cj2.p() == cfr_renamed_7[1][2]) {
            this.b(this.s, this.t + (double)cfr_renamed_7[1][1], this.u);
        }
        this.o();
        aui cfr_renamed_12 = this.k(this.s, this.t, this.u);
        if (cfr_renamed_12 != null && aui2 != null) {
            cfr_renamed_1 = (aui2.b - cfr_renamed_12.b) * 0.05;
            d2 = Math.sqrt(this.v * this.v + this.x * this.x);
            if (d2 > 0.0) {
                this.v = this.v / d2 * (d2 + cfr_renamed_1);
                this.x = this.x / d2 * (d2 + cfr_renamed_1);
            }
            this.b(this.s, cfr_renamed_12.b, this.u);
        }
        int cfr_renamed_3 = ns.c(this.s);
        int cfr_renamed_13 = ns.c(this.u);
        if (cfr_renamed_3 != cj2.n() || cfr_renamed_13 != cj2.p()) {
            d2 = Math.sqrt(this.v * this.v + this.x * this.x);
            this.v = d2 * (double)(cfr_renamed_3 - cj2.n());
            this.x = d2 * (double)(cfr_renamed_13 - cj2.p());
        }
        if (cfr_renamed_0) {
            cfr_renamed_1 = Math.sqrt(this.v * this.v + this.x * this.x);
            if (cfr_renamed_1 > 0.01) {
                cfr_renamed_1 = 0.06;
                this.v += this.v / cfr_renamed_1 * cfr_renamed_1;
                this.x += this.x / cfr_renamed_1 * cfr_renamed_1;
            } else if (cfr_renamed_6 == afe.b.b) {
                if (this.o.p(cj2.e()).c().v()) {
                    this.v = 0.02;
                } else if (this.o.p(cj2.f()).c().v()) {
                    this.v = -0.02;
                }
            } else if (cfr_renamed_6 == afe.b.a) {
                if (this.o.p(cj2.c()).c().v()) {
                    this.x = 0.02;
                } else if (this.o.p(cj2.d()).c().v()) {
                    this.x = -0.02;
                }
            }
        }
    }

    protected void o() {
        if (this.l != null) {
            this.v *= (double)0.997f;
            this.w *= 0.0;
            this.x *= (double)0.997f;
        } else {
            this.v *= (double)0.96f;
            this.w *= 0.0;
            this.x *= (double)0.96f;
        }
    }

    @Override
    public void b(double d2, double d3, double d4) {
        this.s = d2;
        this.t = d3;
        this.u = d4;
        float f2 = this.J / 2.0f;
        cfr_renamed_1 = this.K;
        this.a(new aug(d2 - (double)f2, d3, d4 - (double)f2, d2 + (double)f2, d3 + (double)cfr_renamed_1, d4 + (double)f2));
    }

    public aui a(double d2, double cfr_renamed_17, double d3, double d4) {
        int n2 = ns.c(d2);
        if (afe.e(this.o, new cj(n2, (cfr_renamed_1 = ns.c(cfr_renamed_17)) - 1, cfr_renamed_1 = ns.c(d3)))) {
            --cfr_renamed_1;
        }
        if (afe.d(cfr_renamed_1 = this.o.p(new cj(n2, cfr_renamed_1, cfr_renamed_1)))) {
            afe.b b2 = cfr_renamed_1.b(((afe)cfr_renamed_1.c()).n());
            double cfr_renamed_17 = cfr_renamed_1;
            if (b2.c()) {
                cfr_renamed_17 = cfr_renamed_1 + 1;
            }
            int[][] cfr_renamed_2 = c[b2.a()];
            double cfr_renamed_4 = cfr_renamed_2[1][0] - cfr_renamed_2[0][0];
            double cfr_renamed_5 = cfr_renamed_2[1][2] - cfr_renamed_2[0][2];
            double cfr_renamed_6 = Math.sqrt(cfr_renamed_4 * cfr_renamed_4 + cfr_renamed_5 * cfr_renamed_5);
            if (cfr_renamed_2[0][1] != 0 && ns.c(d2 += (cfr_renamed_4 /= cfr_renamed_6) * d4) - n2 == cfr_renamed_2[0][0] && ns.c(d3 += (cfr_renamed_5 /= cfr_renamed_6) * d4) - cfr_renamed_1 == cfr_renamed_2[0][2]) {
                cfr_renamed_17 += (double)cfr_renamed_2[0][1];
            } else if (cfr_renamed_2[1][1] != 0 && ns.c(d2) - n2 == cfr_renamed_2[1][0] && ns.c(d3) - cfr_renamed_1 == cfr_renamed_2[1][2]) {
                cfr_renamed_17 += (double)cfr_renamed_2[1][1];
            }
            return this.k(d2, cfr_renamed_17, d3);
        }
        return null;
    }

    public aui k(double d22, double d3, double cfr_renamed_51) {
        int n2 = ns.c(d22);
        if (afe.e(this.o, new cj(n2, (cfr_renamed_1 = ns.c(d3)) - 1, n3 = ns.c(cfr_renamed_51)))) {
            --cfr_renamed_1;
        }
        if (afe.d(cfr_renamed_1 = this.o.p(new cj(n2, cfr_renamed_1, n3)))) {
            double cfr_renamed_51;
            double d22;
            afe.b b2 = cfr_renamed_1.b(((afe)cfr_renamed_1.c()).n());
            int[][] cfr_renamed_0 = c[b2.a()];
            double cfr_renamed_2 = 0.0;
            double cfr_renamed_4 = (double)n2 + 0.5 + (double)cfr_renamed_0[0][0] * 0.5;
            double cfr_renamed_5 = (double)cfr_renamed_1 + 0.0625 + (double)cfr_renamed_0[0][1] * 0.5;
            double cfr_renamed_6 = (double)n3 + 0.5 + (double)cfr_renamed_0[0][2] * 0.5;
            double cfr_renamed_7 = (double)n2 + 0.5 + (double)cfr_renamed_0[1][0] * 0.5;
            double cfr_renamed_8 = (double)cfr_renamed_1 + 0.0625 + (double)cfr_renamed_0[1][1] * 0.5;
            double cfr_renamed_9 = (double)n3 + 0.5 + (double)cfr_renamed_0[1][2] * 0.5;
            double cfr_renamed_10 = cfr_renamed_7 - cfr_renamed_4;
            double cfr_renamed_11 = (cfr_renamed_8 - cfr_renamed_5) * 2.0;
            double cfr_renamed_12 = cfr_renamed_9 - cfr_renamed_6;
            if (cfr_renamed_10 == 0.0) {
                d22 = (double)n2 + 0.5;
                cfr_renamed_2 = cfr_renamed_51 - (double)n3;
            } else if (cfr_renamed_12 == 0.0) {
                int n3;
                cfr_renamed_51 = (double)n3 + 0.5;
                cfr_renamed_2 = d22 - (double)n2;
            } else {
                double cfr_renamed_13 = d22 - cfr_renamed_4;
                double cfr_renamed_14 = cfr_renamed_51 - cfr_renamed_6;
                cfr_renamed_2 = (cfr_renamed_13 * cfr_renamed_10 + cfr_renamed_14 * cfr_renamed_12) * 2.0;
            }
            d22 = cfr_renamed_4 + cfr_renamed_10 * cfr_renamed_2;
            d3 = cfr_renamed_5 + cfr_renamed_11 * cfr_renamed_2;
            cfr_renamed_51 = cfr_renamed_6 + cfr_renamed_12 * cfr_renamed_2;
            if (cfr_renamed_11 < 0.0) {
                d3 += 1.0;
            }
            if (cfr_renamed_11 > 0.0) {
                d3 += 0.5;
            }
            return new aui(d22, d3, cfr_renamed_51);
        }
        return null;
    }

    @Override
    protected void a(dn dn22) {
        if (dn22.n("CustomDisplayTile")) {
            int n2 = dn22.f("DisplayData");
            if (dn22.b("DisplayTile", 8)) {
                afh afh2 = afh.b(dn22.j("DisplayTile"));
                if (afh2 == null) {
                    this.a(afi.a.Q());
                } else {
                    this.a(afh2.a(n2));
                }
            } else {
                dn dn22;
                afh cfr_renamed_0 = afh.c(dn22.f("DisplayTile"));
                if (cfr_renamed_0 == null) {
                    this.a(afi.a.Q());
                } else {
                    this.a(cfr_renamed_0.a(n2));
                }
            }
            this.l(dn22.f("DisplayOffset"));
        }
        if (dn22.b("CustomName", 8) && dn22.j("CustomName").length() > 0) {
            this.b = dn22.j("CustomName");
        }
    }

    @Override
    protected void b(dn dn2) {
        if (this.x()) {
            dn2.a("CustomDisplayTile", true);
            alz alz2 = this.t();
            jy cfr_renamed_0 = (jy)afh.c.c(alz2.c());
            dn2.a("DisplayTile", cfr_renamed_0 == null ? "" : cfr_renamed_0.toString());
            dn2.a("DisplayData", alz2.c().c(alz2));
            dn2.a("DisplayOffset", this.v());
        }
        if (this.b != null && this.b.length() > 0) {
            dn2.a("CustomName", this.b);
        }
    }

    @Override
    public void i(pk pk2) {
        if (this.o.D) {
            return;
        }
        if (pk2.T || this.T) {
            return;
        }
        if (pk2 == this.l) {
            return;
        }
        if (pk2 instanceof pr && !(pk2 instanceof wn) && !(pk2 instanceof ty) && this.s() == va$a.a && this.v * this.v + this.x * this.x > 0.01 && this.l == null && pk2.m == null) {
            pk2.a(this);
        }
        if ((d2 = (cfr_renamed_1 = pk2.s - this.s) * cfr_renamed_1 + (cfr_renamed_1 = pk2.u - this.u) * cfr_renamed_1) >= (double)1.0E-4f) {
            double d2 = ns.a(d2);
            cfr_renamed_1 /= d2;
            cfr_renamed_1 /= d2;
            cfr_renamed_1 = 1.0 / d2;
            if (cfr_renamed_1 > 1.0) {
                cfr_renamed_1 = 1.0;
            }
            cfr_renamed_1 *= cfr_renamed_1;
            cfr_renamed_1 *= cfr_renamed_1;
            cfr_renamed_1 *= (double)0.1f;
            cfr_renamed_1 *= (double)0.1f;
            cfr_renamed_1 *= (double)(1.0f - this.U);
            cfr_renamed_1 *= (double)(1.0f - this.U);
            cfr_renamed_1 *= 0.5;
            cfr_renamed_1 *= 0.5;
            if (pk2 instanceof va) {
                cfr_renamed_1 = pk2.s - this.s;
                cfr_renamed_1 = pk2.u - this.u;
                aui aui2 = new aui(cfr_renamed_1, 0.0, cfr_renamed_1).a();
                double cfr_renamed_0 = Math.abs(aui2.b(cfr_renamed_1 = new aui(ns.b(this.y * (float)Math.PI / 180.0f), 0.0, ns.a(this.y * (float)Math.PI / 180.0f)).a()));
                if (cfr_renamed_0 < (double)0.8f) {
                    return;
                }
                double cfr_renamed_2 = pk2.v + this.v;
                double cfr_renamed_4 = pk2.x + this.x;
                if (((va)pk2).s() == va$a.c && this.s() != va$a.c) {
                    this.v *= (double)0.2f;
                    this.x *= (double)0.2f;
                    this.g(pk2.v - cfr_renamed_1, 0.0, pk2.x - cfr_renamed_1);
                    pk2.v *= (double)0.95f;
                    pk2.x *= (double)0.95f;
                } else if (((va)pk2).s() != va$a.c && this.s() == va$a.c) {
                    pk2.v *= (double)0.2f;
                    pk2.x *= (double)0.2f;
                    pk2.g(this.v + cfr_renamed_1, 0.0, this.x + cfr_renamed_1);
                    this.v *= (double)0.95f;
                    this.x *= (double)0.95f;
                } else {
                    this.v *= (double)0.2f;
                    this.x *= (double)0.2f;
                    this.g((cfr_renamed_2 /= 2.0) - cfr_renamed_1, 0.0, (cfr_renamed_4 /= 2.0) - cfr_renamed_1);
                    pk2.v *= (double)0.2f;
                    pk2.x *= (double)0.2f;
                    pk2.g(cfr_renamed_2 + cfr_renamed_1, 0.0, cfr_renamed_4 + cfr_renamed_1);
                }
            } else {
                this.g(-cfr_renamed_1, 0.0, -cfr_renamed_1);
                pk2.g(cfr_renamed_1 / 4.0, 0.0, cfr_renamed_1 / 4.0);
            }
        }
    }

    @Override
    public void a(double d2, double d3, double d4, float f2, float f3, int n2, boolean bl2) {
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = f2;
        this.i = f3;
        this.d = n2 + 2;
        this.v = this.ar;
        this.w = this.as;
        this.x = this.at;
    }

    @Override
    public void i(double d2, double d3, double d4) {
        this.ar = this.v = d2;
        this.as = this.w = d3;
        this.at = this.x = d4;
    }

    public void a(float f2) {
        this.ac.b(19, Float.valueOf(f2));
    }

    public float p() {
        return this.ac.d(19);
    }

    public void j(int n2) {
        this.ac.b(17, n2);
    }

    public int q() {
        return this.ac.c(17);
    }

    public void k(int n2) {
        this.ac.b(18, n2);
    }

    public int r() {
        return this.ac.c(18);
    }

    public abstract a s();

    public alz t() {
        if (!this.x()) {
            return this.u();
        }
        return afh.d(this.H().c(20));
    }

    public alz u() {
        return afi.a.Q();
    }

    public int v() {
        if (!this.x()) {
            return this.w();
        }
        return this.H().c(21);
    }

    public int w() {
        return 6;
    }

    public void a(alz alz2) {
        this.H().b(20, afh.f(alz2));
        this.a(true);
    }

    public void l(int n2) {
        this.H().b(21, n2);
        this.a(true);
    }

    public boolean x() {
        return this.H().a(22) == 1;
    }

    public void a(boolean bl2) {
        this.H().b(22, (byte)(bl2 ? (char)'\u0001' : '\u0000'));
    }

    @Override
    public void a(String string) {
        this.b = string;
    }

    @Override
    public String e_() {
        if (this.b != null) {
            return this.b;
        }
        return super.e_();
    }

    @Override
    public boolean l_() {
        return this.b != null;
    }

    @Override
    public String aM() {
        return this.b;
    }

    @Override
    public eu f_() {
        if (this.l_()) {
            fa fa2 = new fa(this.b);
            fa2.b().a(this.aQ());
            fa2.b().a(this.aK().toString());
            return fa2;
        }
        fb fb2 = new fb(this.e_(), new Object[0]);
        fb2.b().a(this.aQ());
        fb2.b().a(this.aK().toString());
        return fb2;
    }

    public static enum a {
        a(0, "MinecartRideable"),
        b(1, "MinecartChest"),
        c(2, "MinecartFurnace"),
        d(3, "MinecartTNT"),
        e(4, "MinecartSpawner"),
        f(5, "MinecartHopper"),
        g(6, "MinecartCommandBlock");

        private static final Map<Integer, a> h;
        private final int i;
        private final String j;

        private a(int n3, String string2) {
            this.i = n3;
            this.j = string2;
        }

        public int a() {
            return this.i;
        }

        public String b() {
            return this.j;
        }

        public static a a(int n2) {
            a a2 = h.get(n2);
            return a2 == null ? a : a2;
        }

        static {
            h = Maps.newHashMap();
            for (a a2 : va$a.values()) {
                h.put(a2.a(), a2);
            }
        }
    }
}

