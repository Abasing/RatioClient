/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;

public abstract class pk
implements m {
    private static final aug a = new aug(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    private static int b;
    private int c = b++;
    public double j = 1.0;
    public boolean k;
    public pk l;
    public pk m;
    public boolean n;
    public adm o;
    public double p;
    public double q;
    public double r;
    public double s;
    public double t;
    public double u;
    public double v;
    public double w;
    public double x;
    public float y;
    public float z;
    public float A;
    public float B;
    private aug f = a;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    protected boolean H;
    private boolean g;
    public boolean I;
    public float J = 0.6f;
    public float K = 1.8f;
    public float L;
    public float M;
    public float N;
    public float O;
    private int h = 1;
    public double P;
    public double Q;
    public double R;
    public float S;
    public boolean T;
    public float U;
    protected Random V = new Random();
    public int W;
    public int X = 1;
    private int i;
    protected boolean Y;
    public int Z;
    protected boolean aa = true;
    protected boolean ab;
    protected pz ac;
    private double ar;
    private double as;
    public boolean ad;
    public int ae;
    public int af;
    public int ag;
    public int bW;
    public int bX;
    public int bY;
    public boolean ah;
    public boolean ai;
    public int aj;
    protected boolean ak;
    protected int al;
    public int am;
    protected cj an;
    protected aui ao;
    protected cq ap;
    private boolean at;
    protected UUID aq = ns.a(this.V);
    private final n au = new n();

    public int F() {
        return this.c;
    }

    public void d(int n2) {
        this.c = n2;
    }

    public void G() {
        this.J();
    }

    public pk(adm adm2) {
        this.o = adm2;
        this.b(0.0, 0.0, 0.0);
        if (adm2 != null) {
            this.am = adm2.t.q();
        }
        this.ac = new pz(this);
        this.ac.a(0, Byte.valueOf((byte)0));
        this.ac.a(1, Short.valueOf((short)300));
        this.ac.a(3, Byte.valueOf((byte)0));
        this.ac.a(2, "");
        this.ac.a(4, Byte.valueOf((byte)0));
        this.h();
    }

    protected abstract void h();

    public pz H() {
        return this.ac;
    }

    public boolean equals(Object object) {
        if (object instanceof pk) {
            return ((pk)object).c == this.c;
        }
        return false;
    }

    public int hashCode() {
        return this.c;
    }

    protected void I() {
        if (this.o == null) {
            return;
        }
        while (this.t > 0.0 && this.t < 256.0) {
            this.b(this.s, this.t, this.u);
            if (this.o.a(this, this.aR()).isEmpty()) break;
            this.t += 1.0;
        }
        this.x = 0.0;
        this.w = 0.0;
        this.v = 0.0;
        this.z = 0.0f;
    }

    public void J() {
        this.I = true;
    }

    protected void a(float f2, float f3) {
        if (f2 != this.J || f3 != this.K) {
            cfr_renamed_1 = this.J;
            this.J = f2;
            this.K = f3;
            this.a(new aug(this.aR().a, this.aR().b, this.aR().c, this.aR().a + (double)this.J, this.aR().b + (double)this.K, this.aR().c + (double)this.J));
            if (this.J > cfr_renamed_1 && !this.aa && !this.o.D) {
                this.d(cfr_renamed_1 - this.J, 0.0, cfr_renamed_1 - this.J);
            }
        }
    }

    protected void b(float f2, float f3) {
        this.y = f2 % 360.0f;
        this.z = f3 % 360.0f;
    }

    public void b(double d2, double d3, double d4) {
        this.s = d2;
        this.t = d3;
        this.u = d4;
        float f2 = this.J / 2.0f;
        cfr_renamed_1 = this.K;
        this.a(new aug(d2 - (double)f2, d3, d4 - (double)f2, d2 + (double)f2, d3 + (double)cfr_renamed_1, d4 + (double)f2));
    }

    public void c(float f2, float f3) {
        cfr_renamed_1 = this.z;
        cfr_renamed_1 = this.y;
        this.y = (float)((double)this.y + (double)f2 * 0.15);
        this.z = (float)((double)this.z - (double)f3 * 0.15);
        this.z = ns.a(this.z, -90.0f, 90.0f);
        this.B += this.z - cfr_renamed_1;
        this.A += this.y - cfr_renamed_1;
    }

    public void t_() {
        this.K();
    }

    public void K() {
        this.o.B.a("entityBaseTick");
        if (this.m != null && this.m.I) {
            this.m = null;
        }
        this.L = this.M;
        this.p = this.s;
        this.q = this.t;
        this.r = this.u;
        this.B = this.z;
        this.A = this.y;
        if (!this.o.D && this.o instanceof le) {
            this.o.B.a("portal");
            MinecraftServer minecraftServer = ((le)this.o).r();
            int cfr_renamed_0 = this.L();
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
        this.Y();
        this.W();
        if (this.o.D) {
            this.i = 0;
        } else if (this.i > 0) {
            if (this.ab) {
                this.i -= 4;
                if (this.i < 0) {
                    this.i = 0;
                }
            } else {
                if (this.i % 20 == 0) {
                    this.a(ow.c, 1.0f);
                }
                --this.i;
            }
        }
        if (this.ab()) {
            this.M();
            this.O *= 0.5f;
        }
        if (this.t < -64.0) {
            this.O();
        }
        if (!this.o.D) {
            this.b(0, this.i > 0);
        }
        this.aa = false;
        this.o.B.b();
    }

    public int L() {
        return 0;
    }

    protected void M() {
        if (this.ab) {
            return;
        }
        this.a(ow.d, 4.0f);
        this.e(15);
    }

    public void e(int n2) {
        cfr_renamed_1 = n2 * 20;
        if (this.i < (cfr_renamed_1 = acr.a(this, cfr_renamed_1))) {
            this.i = cfr_renamed_1;
        }
    }

    public void N() {
        this.i = 0;
    }

    protected void O() {
        this.J();
    }

    public boolean c(double d2, double d3, double d4) {
        aug aug2 = this.aR().c(d2, d3, d4);
        return this.b(aug2);
    }

    private boolean b(aug aug2) {
        return this.o.a(this, aug2).isEmpty() && !this.o.d(aug2);
    }

    public void d(double cfr_renamed_42, double cfr_renamed_18, double cfr_renamed_20) {
        double d2;
        if (this.T) {
            this.a(this.aR().c(cfr_renamed_42, cfr_renamed_18, cfr_renamed_20));
            this.m();
            return;
        }
        this.o.B.a("move");
        double d3 = this.s;
        cfr_renamed_1 = this.t;
        cfr_renamed_1 = this.u;
        if (this.H) {
            this.H = false;
            cfr_renamed_42 *= 0.25;
            cfr_renamed_18 *= (double)0.05f;
            cfr_renamed_20 *= 0.25;
            this.v = 0.0;
            this.w = 0.0;
            this.x = 0.0;
        }
        double d22 = cfr_renamed_42;
        cfr_renamed_1 = cfr_renamed_18;
        d2 = cfr_renamed_20;
        boolean bl2 = cfr_renamed_1 = this.C && this.av() && this instanceof wn;
        if (cfr_renamed_1) {
            cfr_renamed_1 = 0.05;
            while (cfr_renamed_42 != 0.0 && this.o.a(this, this.aR().c(cfr_renamed_42, -1.0, 0.0)).isEmpty()) {
                cfr_renamed_42 = cfr_renamed_42 < cfr_renamed_1 && cfr_renamed_42 >= -cfr_renamed_1 ? 0.0 : (cfr_renamed_42 > 0.0 ? (cfr_renamed_42 -= cfr_renamed_1) : (cfr_renamed_42 += cfr_renamed_1));
                d22 = cfr_renamed_42;
            }
            while (cfr_renamed_20 != 0.0 && this.o.a(this, this.aR().c(0.0, -1.0, cfr_renamed_20)).isEmpty()) {
                cfr_renamed_20 = cfr_renamed_20 < cfr_renamed_1 && cfr_renamed_20 >= -cfr_renamed_1 ? 0.0 : (cfr_renamed_20 > 0.0 ? (cfr_renamed_20 -= cfr_renamed_1) : (cfr_renamed_20 += cfr_renamed_1));
                d2 = cfr_renamed_20;
            }
            while (cfr_renamed_42 != 0.0 && cfr_renamed_20 != 0.0 && this.o.a(this, this.aR().c(cfr_renamed_42, -1.0, cfr_renamed_20)).isEmpty()) {
                cfr_renamed_42 = cfr_renamed_42 < cfr_renamed_1 && cfr_renamed_42 >= -cfr_renamed_1 ? 0.0 : (cfr_renamed_42 > 0.0 ? (cfr_renamed_42 -= cfr_renamed_1) : (cfr_renamed_42 += cfr_renamed_1));
                d22 = cfr_renamed_42;
                cfr_renamed_20 = cfr_renamed_20 < cfr_renamed_1 && cfr_renamed_20 >= -cfr_renamed_1 ? 0.0 : (cfr_renamed_20 > 0.0 ? (cfr_renamed_20 -= cfr_renamed_1) : (cfr_renamed_20 += cfr_renamed_1));
                d2 = cfr_renamed_20;
            }
        }
        List<aug> list = this.o.a(this, this.aR().a(cfr_renamed_42, cfr_renamed_18, cfr_renamed_20));
        aug cfr_renamed_0 = this.aR();
        for (aug aug2 : list) {
            cfr_renamed_18 = aug2.b(this.aR(), cfr_renamed_18);
        }
        this.a(this.aR().c(0.0, cfr_renamed_18, 0.0));
        boolean cfr_renamed_2 = this.C || cfr_renamed_1 != cfr_renamed_18 && cfr_renamed_1 < 0.0;
        for (aug aug2 : list) {
            cfr_renamed_42 = aug2.a(this.aR(), cfr_renamed_42);
        }
        this.a(this.aR().c(cfr_renamed_42, 0.0, 0.0));
        for (aug aug3 : list) {
            cfr_renamed_20 = aug3.c(this.aR(), cfr_renamed_20);
        }
        this.a(this.aR().c(0.0, 0.0, cfr_renamed_20));
        if (this.S > 0.0f && cfr_renamed_2 && (d22 != cfr_renamed_42 || d2 != cfr_renamed_20)) {
            double d4 = cfr_renamed_42;
            cfr_renamed_1 = cfr_renamed_18;
            cfr_renamed_1 = cfr_renamed_20;
            aug object = this.aR();
            this.a(cfr_renamed_0);
            cfr_renamed_42 = d22;
            cfr_renamed_18 = this.S;
            cfr_renamed_20 = d2;
            List<aug> object2 = this.o.a(this, this.aR().a(cfr_renamed_42, cfr_renamed_18, cfr_renamed_20));
            aug cfr_renamed_7 = this.aR();
            aug cfr_renamed_8 = cfr_renamed_7.a(cfr_renamed_42, 0.0, cfr_renamed_20);
            double cfr_renamed_9 = cfr_renamed_18;
            for (aug aug3 : object2) {
                cfr_renamed_9 = aug3.b(cfr_renamed_8, cfr_renamed_9);
            }
            cfr_renamed_7 = cfr_renamed_7.c(0.0, cfr_renamed_9, 0.0);
            double cfr_renamed_12 = cfr_renamed_42;
            for (aug aug4 : object2) {
                cfr_renamed_12 = aug4.a(cfr_renamed_7, cfr_renamed_12);
            }
            cfr_renamed_7 = cfr_renamed_7.c(cfr_renamed_12, 0.0, 0.0);
            double cfr_renamed_13 = cfr_renamed_20;
            for (aug aug5 : object2) {
                cfr_renamed_13 = aug5.c(cfr_renamed_7, cfr_renamed_13);
            }
            cfr_renamed_7 = cfr_renamed_7.c(0.0, 0.0, cfr_renamed_13);
            aug aug4 = this.aR();
            double cfr_renamed_15 = cfr_renamed_18;
            for (aug aug6 : object2) {
                cfr_renamed_15 = aug6.b(aug4, cfr_renamed_15);
            }
            aug4 = aug4.c(0.0, cfr_renamed_15, 0.0);
            double cfr_renamed_22 = cfr_renamed_42;
            for (aug aug7 : object2) {
                cfr_renamed_22 = aug7.a(aug4, cfr_renamed_22);
            }
            aug4 = aug4.c(cfr_renamed_22, 0.0, 0.0);
            double cfr_renamed_24 = cfr_renamed_20;
            for (aug aug8 : object2) {
                cfr_renamed_24 = aug8.c(aug4, cfr_renamed_24);
            }
            aug4 = aug4.c(0.0, 0.0, cfr_renamed_24);
            double d42 = cfr_renamed_12 * cfr_renamed_12 + cfr_renamed_13 * cfr_renamed_13;
            double cfr_renamed_4 = cfr_renamed_22 * cfr_renamed_22 + cfr_renamed_24 * cfr_renamed_24;
            if (d42 > cfr_renamed_4) {
                cfr_renamed_42 = cfr_renamed_12;
                cfr_renamed_20 = cfr_renamed_13;
                cfr_renamed_18 = -cfr_renamed_9;
                this.a(cfr_renamed_7);
            } else {
                cfr_renamed_42 = cfr_renamed_22;
                cfr_renamed_20 = cfr_renamed_24;
                cfr_renamed_18 = -cfr_renamed_15;
                this.a(aug4);
            }
            for (aug aug9 : object2) {
                cfr_renamed_18 = aug9.b(this.aR(), cfr_renamed_18);
            }
            this.a(this.aR().c(0.0, cfr_renamed_18, 0.0));
            if (d4 * d4 + cfr_renamed_1 * cfr_renamed_1 >= cfr_renamed_42 * cfr_renamed_42 + cfr_renamed_20 * cfr_renamed_20) {
                cfr_renamed_42 = d4;
                cfr_renamed_18 = cfr_renamed_1;
                cfr_renamed_20 = cfr_renamed_1;
                this.a(object);
            }
        }
        this.o.B.b();
        this.o.B.a("rest");
        this.m();
        this.D = d22 != cfr_renamed_42 || d2 != cfr_renamed_20;
        this.E = cfr_renamed_1 != cfr_renamed_18;
        this.C = this.E && cfr_renamed_1 < 0.0;
        this.F = this.D || this.E;
        int n2 = ns.c(this.s);
        int cfr_renamed_26 = ns.c(this.t - (double)0.2f);
        int cfr_renamed_27 = ns.c(this.u);
        cj cfr_renamed_28 = new cj(n2, cfr_renamed_26, cfr_renamed_27);
        afh cfr_renamed_29 = this.o.p(cfr_renamed_28).c();
        if (cfr_renamed_29.t() == arm.a && ((cfr_renamed_1 = this.o.p(cfr_renamed_28.b()).c()) instanceof agt || cfr_renamed_1 instanceof akl || cfr_renamed_1 instanceof agu)) {
            cfr_renamed_29 = cfr_renamed_1;
            cfr_renamed_28 = cfr_renamed_28.b();
        }
        this.a(cfr_renamed_18, this.C, cfr_renamed_29, cfr_renamed_28);
        if (d22 != cfr_renamed_42) {
            this.v = 0.0;
        }
        if (d2 != cfr_renamed_20) {
            this.x = 0.0;
        }
        if (cfr_renamed_1 != cfr_renamed_18) {
            cfr_renamed_29.a(this.o, this);
        }
        if (this.s_() && !cfr_renamed_1 && this.m == null) {
            double cfr_renamed_5 = this.s - d3;
            double cfr_renamed_6 = this.t - cfr_renamed_1;
            double cfr_renamed_30 = this.u - cfr_renamed_1;
            if (cfr_renamed_29 != afi.au) {
                cfr_renamed_6 = 0.0;
            }
            if (cfr_renamed_29 != null && this.C) {
                cfr_renamed_29.a(this.o, cfr_renamed_28, this);
            }
            this.M = (float)((double)this.M + (double)ns.a(cfr_renamed_5 * cfr_renamed_5 + cfr_renamed_30 * cfr_renamed_30) * 0.6);
            this.N = (float)((double)this.N + (double)ns.a(cfr_renamed_5 * cfr_renamed_5 + cfr_renamed_6 * cfr_renamed_6 + cfr_renamed_30 * cfr_renamed_30) * 0.6);
            if (this.N > (float)this.h && cfr_renamed_29.t() != arm.a) {
                this.h = (int)this.N + 1;
                if (this.V()) {
                    float f2 = ns.a(this.v * this.v * (double)0.2f + this.w * this.w + this.x * this.x * (double)0.2f) * 0.35f;
                    if (f2 > 1.0f) {
                        f2 = 1.0f;
                    }
                    this.a(this.P(), f2, 1.0f + (this.V.nextFloat() - this.V.nextFloat()) * 0.4f);
                }
                this.a(cfr_renamed_28, cfr_renamed_29);
            }
        }
        try {
            this.Q();
        }
        catch (Throwable throwable) {
            b cfr_renamed_31 = b.a(throwable, "Checking entity block collision");
            c cfr_renamed_36 = cfr_renamed_31.a("Entity being checked for collision");
            this.a(cfr_renamed_36);
            throw new e(cfr_renamed_31);
        }
        boolean bl3 = this.U();
        if (this.o.e(this.aR().d(0.001, 0.001, 0.001))) {
            this.f(1);
            if (!bl3) {
                ++this.i;
                if (this.i == 0) {
                    this.e(8);
                }
            }
        } else if (this.i <= 0) {
            this.i = -this.X;
        }
        if (bl3 && this.i > 0) {
            this.a("random.fizz", 0.7f, 1.6f + (this.V.nextFloat() - this.V.nextFloat()) * 0.4f);
            this.i = -this.X;
        }
        this.o.B.b();
    }

    private void m() {
        this.s = (this.aR().a + this.aR().d) / 2.0;
        this.t = this.aR().b;
        this.u = (this.aR().c + this.aR().f) / 2.0;
    }

    protected String P() {
        return "game.neutral.swim";
    }

    protected void Q() {
        cj cj2 = new cj(this.aR().a + 0.001, this.aR().b + 0.001, this.aR().c + 0.001);
        cfr_renamed_1 = new cj(this.aR().d - 0.001, this.aR().e - 0.001, this.aR().f - 0.001);
        if (this.o.a(cj2, cfr_renamed_1)) {
            for (int i2 = cj2.n(); i2 <= cfr_renamed_1.n(); ++i2) {
                for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 <= cfr_renamed_1.o(); ++cfr_renamed_1) {
                    for (cfr_renamed_1 = cj2.p(); cfr_renamed_1 <= cfr_renamed_1.p(); ++cfr_renamed_1) {
                        cj cj3 = new cj(i2, cfr_renamed_1, cfr_renamed_1);
                        alz cfr_renamed_0 = this.o.p(cj3);
                        try {
                            cfr_renamed_0.c().a(this.o, cj3, cfr_renamed_0, this);
                            continue;
                        }
                        catch (Throwable cfr_renamed_2) {
                            b b2 = b.a(cfr_renamed_2, "Colliding entity with block");
                            c cfr_renamed_4 = b2.a("Block being collided with");
                            c.a(cfr_renamed_4, cj3, cfr_renamed_0);
                            throw new e(b2);
                        }
                    }
                }
            }
        }
    }

    protected void a(cj cj2, afh afh2) {
        afh.b b2 = afh2.H;
        if (this.o.p(cj2.a()).c() == afi.aH) {
            b2 = afi.aH.H;
            this.a(b2.c(), b2.d() * 0.15f, b2.e());
        } else if (!afh2.t().d()) {
            this.a(b2.c(), b2.d() * 0.15f, b2.e());
        }
    }

    public void a(String string, float f2, float f3) {
        if (!this.R()) {
            this.o.a(this, string, f2, f3);
        }
    }

    public boolean R() {
        return this.ac.a(4) == 1;
    }

    public void b(boolean bl2) {
        this.ac.b(4, bl2 ? (byte)1 : 0);
    }

    protected boolean s_() {
        return true;
    }

    protected void a(double d2, boolean bl2, afh afh2, cj cj2) {
        if (bl2) {
            if (this.O > 0.0f) {
                if (afh2 != null) {
                    afh2.a(this.o, cj2, this, this.O);
                } else {
                    this.e(this.O, 1.0f);
                }
                this.O = 0.0f;
            }
        } else if (d2 < 0.0) {
            this.O = (float)((double)this.O - d2);
        }
    }

    public aug S() {
        return null;
    }

    protected void f(int n2) {
        if (!this.ab) {
            this.a(ow.a, (float)n2);
        }
    }

    public final boolean T() {
        return this.ab;
    }

    public void e(float f2, float f3) {
        if (this.l != null) {
            this.l.e(f2, f3);
        }
    }

    public boolean U() {
        return this.Y || this.o.C(new cj(this.s, this.t, this.u)) || this.o.C(new cj(this.s, this.t + (double)this.K, this.u));
    }

    public boolean V() {
        return this.Y;
    }

    public boolean W() {
        if (this.o.a(this.aR().b(0.0, -0.4f, 0.0).d(0.001, 0.001, 0.001), arm.h, this)) {
            if (!this.Y && !this.aa) {
                this.X();
            }
            this.O = 0.0f;
            this.Y = true;
            this.i = 0;
        } else {
            this.Y = false;
        }
        return this.Y;
    }

    protected void X() {
        float f2 = ns.a(this.v * this.v * (double)0.2f + this.w * this.w + this.x * this.x * (double)0.2f) * 0.2f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.a(this.aa(), f2, 1.0f + (this.V.nextFloat() - this.V.nextFloat()) * 0.4f);
        cfr_renamed_1 = ns.c(this.aR().b);
        int cfr_renamed_0 = 0;
        while ((float)cfr_renamed_0 < 1.0f + this.J * 20.0f) {
            cfr_renamed_1 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            cfr_renamed_1 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            this.o.a(cy.e, this.s + (double)cfr_renamed_1, (double)(cfr_renamed_1 + 1.0f), this.u + (double)cfr_renamed_1, this.v, this.w - (double)(this.V.nextFloat() * 0.2f), this.x, new int[0]);
            ++cfr_renamed_0;
        }
        cfr_renamed_0 = 0;
        while ((float)cfr_renamed_0 < 1.0f + this.J * 20.0f) {
            cfr_renamed_1 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            cfr_renamed_1 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            this.o.a(cy.f, this.s + (double)cfr_renamed_1, (double)(cfr_renamed_1 + 1.0f), this.u + (double)cfr_renamed_1, this.v, this.w, this.x, new int[0]);
            ++cfr_renamed_0;
        }
    }

    public void Y() {
        if (this.aw() && !this.V()) {
            this.Z();
        }
    }

    protected void Z() {
        int n2 = ns.c(this.s);
        cj cfr_renamed_0 = new cj(n2, cfr_renamed_1 = ns.c(this.t - (double)0.2f), cfr_renamed_1 = ns.c(this.u));
        alz cfr_renamed_2 = this.o.p(cfr_renamed_0);
        afh cfr_renamed_4 = cfr_renamed_2.c();
        if (cfr_renamed_4.b() != -1) {
            this.o.a(cy.L, this.s + ((double)this.V.nextFloat() - 0.5) * (double)this.J, this.aR().b + 0.1, this.u + ((double)this.V.nextFloat() - 0.5) * (double)this.J, -this.v * 4.0, 1.5, -this.x * 4.0, afh.f(cfr_renamed_2));
        }
    }

    protected String aa() {
        return "game.neutral.swim.splash";
    }

    public boolean a(arm arm2) {
        double d2 = this.t + (double)this.aS();
        cj cfr_renamed_0 = new cj(this.s, d2, this.u);
        alz cfr_renamed_2 = this.o.p(cfr_renamed_0);
        afh cfr_renamed_4 = cfr_renamed_2.c();
        if (cfr_renamed_4.t() == arm2) {
            float f2 = ahv.b(cfr_renamed_2.c().c(cfr_renamed_2)) - 0.11111111f;
            cfr_renamed_1 = (float)(cfr_renamed_0.o() + 1) - f2;
            boolean bl2 = cfr_renamed_1 = d2 < (double)cfr_renamed_1;
            if (!cfr_renamed_1 && this instanceof wn) {
                return false;
            }
            return cfr_renamed_1;
        }
        return false;
    }

    public boolean ab() {
        return this.o.a(this.aR().b(-0.1f, -0.4f, -0.1f), arm.i);
    }

    public void a(float f2, float f3, float f4) {
        cfr_renamed_1 = f2 * f2 + f3 * f3;
        if (cfr_renamed_1 < 1.0E-4f) {
            return;
        }
        if ((cfr_renamed_1 = ns.c(cfr_renamed_1)) < 1.0f) {
            cfr_renamed_1 = 1.0f;
        }
        cfr_renamed_1 = f4 / cfr_renamed_1;
        cfr_renamed_1 = ns.a(this.y * (float)Math.PI / 180.0f);
        cfr_renamed_1 = ns.b(this.y * (float)Math.PI / 180.0f);
        this.v += (double)((f2 *= cfr_renamed_1) * cfr_renamed_1 - (f3 *= cfr_renamed_1) * cfr_renamed_1);
        this.x += (double)(f3 * cfr_renamed_1 + f2 * cfr_renamed_1);
    }

    public int b(float f2) {
        cj cj2 = new cj(this.s, this.t + (double)this.aS(), this.u);
        if (this.o.e(cj2)) {
            return this.o.b(cj2, 0);
        }
        return 0;
    }

    public float c(float f2) {
        cj cj2 = new cj(this.s, this.t + (double)this.aS(), this.u);
        if (this.o.e(cj2)) {
            return this.o.o(cj2);
        }
        return 0.0f;
    }

    public void a(adm adm2) {
        this.o = adm2;
    }

    public void a(double d2, double d3, double d4, float f2, float f3) {
        this.p = this.s = d2;
        this.q = this.t = d3;
        this.r = this.u = d4;
        this.A = this.y = f2;
        this.B = this.z = f3;
        double d5 = this.A - f2;
        if (d5 < -180.0) {
            this.A += 360.0f;
        }
        if (d5 >= 180.0) {
            this.A -= 360.0f;
        }
        this.b(this.s, this.t, this.u);
        this.b(f2, f3);
    }

    public void a(cj cj2, float f2, float f3) {
        this.b((double)cj2.n() + 0.5, cj2.o(), (double)cj2.p() + 0.5, f2, f3);
    }

    public void b(double d2, double d3, double d4, float f2, float f3) {
        this.p = this.s = d2;
        this.P = this.s;
        this.q = this.t = d3;
        this.Q = this.t;
        this.r = this.u = d4;
        this.R = this.u;
        this.y = f2;
        this.z = f3;
        this.b(this.s, this.t, this.u);
    }

    public float g(pk pk2) {
        float f2 = (float)(this.s - pk2.s);
        cfr_renamed_1 = (float)(this.t - pk2.t);
        cfr_renamed_1 = (float)(this.u - pk2.u);
        return ns.c(f2 * f2 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1);
    }

    public double e(double d2, double d3, double d4) {
        cfr_renamed_1 = this.s - d2;
        cfr_renamed_1 = this.t - d3;
        cfr_renamed_1 = this.u - d4;
        return cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
    }

    public double b(cj cj2) {
        return cj2.c(this.s, this.t, this.u);
    }

    public double c(cj cj2) {
        return cj2.d(this.s, this.t, this.u);
    }

    public double f(double d2, double d3, double d4) {
        cfr_renamed_1 = this.s - d2;
        cfr_renamed_1 = this.t - d3;
        cfr_renamed_1 = this.u - d4;
        return ns.a(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1);
    }

    public double h(pk pk2) {
        double d2 = this.s - pk2.s;
        cfr_renamed_1 = this.t - pk2.t;
        cfr_renamed_1 = this.u - pk2.u;
        return d2 * d2 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
    }

    public void d(wn wn2) {
    }

    public void i(pk pk2) {
        if (pk2.l == this || pk2.m == this) {
            return;
        }
        if (pk2.T || this.T) {
            return;
        }
        double d2 = pk2.s - this.s;
        cfr_renamed_1 = pk2.u - this.u;
        cfr_renamed_1 = ns.a(d2, cfr_renamed_1);
        if (cfr_renamed_1 >= (double)0.01f) {
            cfr_renamed_1 = ns.a(cfr_renamed_1);
            d2 /= cfr_renamed_1;
            cfr_renamed_1 /= cfr_renamed_1;
            cfr_renamed_1 = 1.0 / cfr_renamed_1;
            if (cfr_renamed_1 > 1.0) {
                cfr_renamed_1 = 1.0;
            }
            d2 *= cfr_renamed_1;
            cfr_renamed_1 *= cfr_renamed_1;
            d2 *= (double)0.05f;
            cfr_renamed_1 *= (double)0.05f;
            d2 *= (double)(1.0f - this.U);
            cfr_renamed_1 *= (double)(1.0f - this.U);
            if (this.l == null) {
                this.g(-d2, 0.0, -cfr_renamed_1);
            }
            if (pk2.l == null) {
                pk2.g(d2, 0.0, cfr_renamed_1);
            }
        }
    }

    public void g(double d2, double d3, double d4) {
        this.v += d2;
        this.w += d3;
        this.x += d4;
        this.ai = true;
    }

    protected void ac() {
        this.G = true;
    }

    public boolean a(ow ow2, float f2) {
        if (this.b(ow2)) {
            return false;
        }
        this.ac();
        return false;
    }

    public aui d(float f2) {
        if (f2 == 1.0f) {
            return this.f(this.z, this.y);
        }
        cfr_renamed_1 = this.B + (this.z - this.B) * f2;
        cfr_renamed_1 = this.A + (this.y - this.A) * f2;
        return this.f(cfr_renamed_1, cfr_renamed_1);
    }

    protected final aui f(float f2, float f3) {
        cfr_renamed_1 = ns.b(-f3 * ((float)Math.PI / 180) - (float)Math.PI);
        cfr_renamed_1 = ns.a(-f3 * ((float)Math.PI / 180) - (float)Math.PI);
        cfr_renamed_1 = -ns.b(-f2 * ((float)Math.PI / 180));
        cfr_renamed_1 = ns.a(-f2 * ((float)Math.PI / 180));
        return new aui(cfr_renamed_1 * cfr_renamed_1, cfr_renamed_1, cfr_renamed_1 * cfr_renamed_1);
    }

    public aui e(float f2) {
        if (f2 == 1.0f) {
            return new aui(this.s, this.t + (double)this.aS(), this.u);
        }
        double d2 = this.p + (this.s - this.p) * (double)f2;
        cfr_renamed_1 = this.q + (this.t - this.q) * (double)f2 + (double)this.aS();
        cfr_renamed_1 = this.r + (this.u - this.r) * (double)f2;
        return new aui(d2, cfr_renamed_1, cfr_renamed_1);
    }

    public auh a(double d2, float f2) {
        aui aui2 = this.e(f2);
        cfr_renamed_1 = this.d(f2);
        cfr_renamed_1 = aui2.b(cfr_renamed_1.a * d2, cfr_renamed_1.b * d2, cfr_renamed_1.c * d2);
        return this.o.a(aui2, cfr_renamed_1, false, false, true);
    }

    public boolean ad() {
        return false;
    }

    public boolean ae() {
        return false;
    }

    public void b(pk pk2, int n2) {
    }

    public boolean h(double d2, double d3, double d4) {
        cfr_renamed_1 = this.s - d2;
        cfr_renamed_1 = this.t - d3;
        cfr_renamed_1 = this.u - d4;
        cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1;
        return this.a(cfr_renamed_1);
    }

    public boolean a(double d2) {
        cfr_renamed_1 = this.aR().a();
        if (Double.isNaN(cfr_renamed_1)) {
            cfr_renamed_1 = 1.0;
        }
        return d2 < (cfr_renamed_1 *= 64.0 * this.j) * cfr_renamed_1;
    }

    public boolean c(dn dn2) {
        String string = this.ag();
        if (this.I || string == null) {
            return false;
        }
        dn2.a("id", string);
        this.e(dn2);
        return true;
    }

    public boolean d(dn dn2) {
        String string = this.ag();
        if (this.I || string == null || this.l != null) {
            return false;
        }
        dn2.a("id", string);
        this.e(dn2);
        return true;
    }

    public void e(dn dn2) {
        try {
            dn2.a("Pos", this.a(new double[]{this.s, this.t, this.u}));
            dn2.a("Motion", this.a(new double[]{this.v, this.w, this.x}));
            dn2.a("Rotation", this.a(new float[]{this.y, this.z}));
            dn2.a("FallDistance", this.O);
            dn2.a("Fire", (short)this.i);
            dn2.a("Air", (short)this.az());
            dn2.a("OnGround", this.C);
            dn2.a("Dimension", this.am);
            dn2.a("Invulnerable", this.at);
            dn2.a("PortalCooldown", this.aj);
            dn2.a("UUIDMost", this.aK().getMostSignificantBits());
            dn2.a("UUIDLeast", this.aK().getLeastSignificantBits());
            if (this.aM() != null && this.aM().length() > 0) {
                dn2.a("CustomName", this.aM());
                dn2.a("CustomNameVisible", this.aN());
            }
            this.au.b(dn2);
            if (this.R()) {
                dn2.a("Silent", this.R());
            }
            this.b(dn2);
            if (this.m != null && this.m.c(cfr_renamed_1 = new dn())) {
                dn2.a("Riding", cfr_renamed_1);
            }
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Saving entity NBT");
            c cfr_renamed_0 = b2.a("Entity being saved");
            this.a(cfr_renamed_0);
            throw new e(b2);
        }
    }

    public void f(dn dn2) {
        try {
            du du2 = dn2.c("Pos", 6);
            cfr_renamed_1 = dn2.c("Motion", 6);
            cfr_renamed_1 = dn2.c("Rotation", 5);
            this.v = cfr_renamed_1.d(0);
            this.w = cfr_renamed_1.d(1);
            this.x = cfr_renamed_1.d(2);
            if (Math.abs(this.v) > 10.0) {
                this.v = 0.0;
            }
            if (Math.abs(this.w) > 10.0) {
                this.w = 0.0;
            }
            if (Math.abs(this.x) > 10.0) {
                this.x = 0.0;
            }
            this.P = this.s = du2.d(0);
            this.p = this.s;
            this.Q = this.t = du2.d(1);
            this.q = this.t;
            this.R = this.u = du2.d(2);
            this.r = this.u;
            this.A = this.y = cfr_renamed_1.e(0);
            this.B = this.z = cfr_renamed_1.e(1);
            this.f(this.y);
            this.g(this.y);
            this.O = dn2.h("FallDistance");
            this.i = dn2.e("Fire");
            this.h(dn2.e("Air"));
            this.C = dn2.n("OnGround");
            this.am = dn2.f("Dimension");
            this.at = dn2.n("Invulnerable");
            this.aj = dn2.f("PortalCooldown");
            if (dn2.b("UUIDMost", 4) && dn2.b("UUIDLeast", 4)) {
                this.aq = new UUID(dn2.g("UUIDMost"), dn2.g("UUIDLeast"));
            } else if (dn2.b("UUID", 8)) {
                this.aq = UUID.fromString(dn2.j("UUID"));
            }
            this.b(this.s, this.t, this.u);
            this.b(this.y, this.z);
            if (dn2.b("CustomName", 8) && dn2.j("CustomName").length() > 0) {
                this.a(dn2.j("CustomName"));
            }
            this.g(dn2.n("CustomNameVisible"));
            this.au.a(dn2);
            this.b(dn2.n("Silent"));
            this.a(dn2);
            if (this.af()) {
                this.b(this.s, this.t, this.u);
            }
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Loading entity NBT");
            c cfr_renamed_0 = b2.a("Entity being loaded");
            this.a(cfr_renamed_0);
            throw new e(b2);
        }
    }

    protected boolean af() {
        return true;
    }

    protected final String ag() {
        return pm.b(this);
    }

    protected abstract void a(dn var1);

    protected abstract void b(dn var1);

    public void ah() {
    }

    protected du a(double ... dArray) {
        du du2 = new du();
        for (double d2 : dArray) {
            du2.a(new dp(d2));
        }
        return du2;
    }

    protected du a(float ... fArray) {
        du du2 = new du();
        for (float f2 : fArray) {
            du2.a(new dr(f2));
        }
        return du2;
    }

    public uz a(zw zw2, int n2) {
        return this.a(zw2, n2, 0.0f);
    }

    public uz a(zw zw2, int n2, float f2) {
        return this.a(new zx(zw2, n2, 0), f2);
    }

    public uz a(zx zx2, float f2) {
        if (zx2.b == 0 || zx2.b() == null) {
            return null;
        }
        uz uz2 = new uz(this.o, this.s, this.t + (double)f2, this.u, zx2);
        uz2.p();
        this.o.d(uz2);
        return uz2;
    }

    public boolean ai() {
        return !this.I;
    }

    public boolean aj() {
        if (this.T) {
            return false;
        }
        cj.a a2 = new cj.a(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        for (int i2 = 0; i2 < 8; ++i2) {
            cfr_renamed_1 = ns.c(this.t + (double)(((float)((i2 >> 0) % 2) - 0.5f) * 0.1f) + (double)this.aS());
            cfr_renamed_1 = ns.c(this.s + (double)(((float)((i2 >> 1) % 2) - 0.5f) * this.J * 0.8f));
            cfr_renamed_1 = ns.c(this.u + (double)(((float)((i2 >> 2) % 2) - 0.5f) * this.J * 0.8f));
            if (a2.n() == cfr_renamed_1 && a2.o() == cfr_renamed_1 && a2.p() == cfr_renamed_1) continue;
            a2.c(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
            if (!this.o.p(a2).c().w()) continue;
            return true;
        }
        return false;
    }

    public boolean e(wn wn2) {
        return false;
    }

    public aug j(pk pk2) {
        return null;
    }

    public void ak() {
        if (this.m.I) {
            this.m = null;
            return;
        }
        this.v = 0.0;
        this.w = 0.0;
        this.x = 0.0;
        this.t_();
        if (this.m == null) {
            return;
        }
        this.m.al();
        this.as += (double)(this.m.y - this.m.A);
        this.ar += (double)(this.m.z - this.m.B);
        while (this.as >= 180.0) {
            this.as -= 360.0;
        }
        while (this.as < -180.0) {
            this.as += 360.0;
        }
        while (this.ar >= 180.0) {
            this.ar -= 360.0;
        }
        while (this.ar < -180.0) {
            this.ar += 360.0;
        }
        double d2 = this.as * 0.5;
        cfr_renamed_1 = this.ar * 0.5;
        float cfr_renamed_0 = 10.0f;
        if (d2 > (double)cfr_renamed_0) {
            d2 = cfr_renamed_0;
        }
        if (d2 < (double)(-cfr_renamed_0)) {
            d2 = -cfr_renamed_0;
        }
        if (cfr_renamed_1 > (double)cfr_renamed_0) {
            cfr_renamed_1 = cfr_renamed_0;
        }
        if (cfr_renamed_1 < (double)(-cfr_renamed_0)) {
            cfr_renamed_1 = -cfr_renamed_0;
        }
        this.as -= d2;
        this.ar -= cfr_renamed_1;
    }

    public void al() {
        if (this.l == null) {
            return;
        }
        this.l.b(this.s, this.t + this.an() + this.l.am(), this.u);
    }

    public double am() {
        return 0.0;
    }

    public double an() {
        return (double)this.K * 0.75;
    }

    public void a(pk pk2) {
        this.ar = 0.0;
        this.as = 0.0;
        if (pk2 == null) {
            if (this.m != null) {
                this.b(this.m.s, this.m.aR().b + (double)this.m.K, this.m.u, this.y, this.z);
                this.m.l = null;
            }
            this.m = null;
            return;
        }
        if (this.m != null) {
            this.m.l = null;
        }
        if (pk2 != null) {
            cfr_renamed_1 = pk2.m;
            while (cfr_renamed_1 != null) {
                if (cfr_renamed_1 == this) {
                    return;
                }
                cfr_renamed_1 = cfr_renamed_1.m;
            }
        }
        this.m = pk2;
        pk2.l = this;
    }

    public void a(double d22, double d3, double d4, float f2, float f3, int n2, boolean bl2) {
        this.b(d22, d3, d4);
        this.b(f2, f3);
        List<aug> list = this.o.a(this, this.aR().d(0.03125, 0.0, 0.03125));
        if (!list.isEmpty()) {
            double d22;
            double d5 = 0.0;
            for (aug aug2 : list) {
                if (!(aug2.e > d5)) continue;
                d5 = aug2.e;
            }
            this.b(d22, d3 += d5 - this.aR().b, d4);
        }
    }

    public float ao() {
        return 0.1f;
    }

    public aui ap() {
        return null;
    }

    public void d(cj cj2) {
        if (this.aj > 0) {
            this.aj = this.aq();
            return;
        }
        if (!this.o.D && !cj2.equals(this.an)) {
            this.an = cj2;
            amd.b b2 = afi.aY.f(this.o, cj2);
            double cfr_renamed_0 = b2.b().k() == cq.a.a ? (double)b2.a().p() : (double)b2.a().n();
            double cfr_renamed_2 = b2.b().k() == cq.a.a ? this.u : this.s;
            cfr_renamed_2 = Math.abs(ns.c(cfr_renamed_2 - (double)(b2.b().e().c() == cq.b.b ? (char)'\u0001' : '\u0000'), cfr_renamed_0, cfr_renamed_0 - (double)b2.d()));
            double cfr_renamed_4 = ns.c(this.t - 1.0, (double)b2.a().o(), (double)(b2.a().o() - b2.e()));
            this.ao = new aui(cfr_renamed_2, cfr_renamed_4, 0.0);
            this.ap = b2.b();
        }
        this.ak = true;
    }

    public int aq() {
        return 300;
    }

    public void i(double d2, double d3, double d4) {
        this.v = d2;
        this.w = d3;
        this.x = d4;
    }

    public void a(byte by) {
    }

    public void ar() {
    }

    public zx[] as() {
        return null;
    }

    public void c(int n2, zx zx2) {
    }

    public boolean at() {
        boolean bl2 = this.o != null && this.o.D;
        return !this.ab && (this.i > 0 || bl2 && this.g(0));
    }

    public boolean au() {
        return this.m != null;
    }

    public boolean av() {
        return this.g(1);
    }

    public void c(boolean bl2) {
        this.b(1, bl2);
    }

    public boolean aw() {
        return this.g(3);
    }

    public void d(boolean bl2) {
        this.b(3, bl2);
    }

    public boolean ax() {
        return this.g(5);
    }

    public boolean f(wn wn2) {
        if (wn2.v()) {
            return false;
        }
        return this.ax();
    }

    public void e(boolean bl2) {
        this.b(5, bl2);
    }

    public boolean ay() {
        return this.g(4);
    }

    public void f(boolean bl2) {
        this.b(4, bl2);
    }

    protected boolean g(int n2) {
        return (this.ac.a(0) & 1 << n2) != 0;
    }

    protected void b(int n2, boolean bl2) {
        byte by = this.ac.a(0);
        if (bl2) {
            this.ac.b(0, (byte)(by | 1 << n2));
        } else {
            this.ac.b(0, (byte)(by & ~(1 << n2)));
        }
    }

    public int az() {
        return this.ac.b(1);
    }

    public void h(int n2) {
        this.ac.b(1, (short)n2);
    }

    public void a(uv uv2) {
        this.a(ow.b, 5.0f);
        ++this.i;
        if (this.i == 0) {
            this.e(8);
        }
    }

    public void a(pr pr2) {
    }

    protected boolean j(double d2, double d3, double d4) {
        cj cj2 = new cj(d2, d3, d4);
        double cfr_renamed_0 = d2 - (double)cj2.n();
        double cfr_renamed_2 = d3 - (double)cj2.o();
        double cfr_renamed_4 = d4 - (double)cj2.p();
        List<aug> cfr_renamed_5 = this.o.a(this.aR());
        if (!cfr_renamed_5.isEmpty() || this.o.u(cj2)) {
            int n2 = 3;
            double cfr_renamed_6 = 9999.0;
            if (!this.o.u(cj2.e()) && cfr_renamed_0 < cfr_renamed_6) {
                cfr_renamed_6 = cfr_renamed_0;
                n2 = 0;
            }
            if (!this.o.u(cj2.f()) && 1.0 - cfr_renamed_0 < cfr_renamed_6) {
                cfr_renamed_6 = 1.0 - cfr_renamed_0;
                n2 = 1;
            }
            if (!this.o.u(cj2.a()) && 1.0 - cfr_renamed_2 < cfr_renamed_6) {
                cfr_renamed_6 = 1.0 - cfr_renamed_2;
                n2 = 3;
            }
            if (!this.o.u(cj2.c()) && cfr_renamed_4 < cfr_renamed_6) {
                cfr_renamed_6 = cfr_renamed_4;
                n2 = 4;
            }
            if (!this.o.u(cj2.d()) && 1.0 - cfr_renamed_4 < cfr_renamed_6) {
                cfr_renamed_6 = 1.0 - cfr_renamed_4;
                n2 = 5;
            }
            float cfr_renamed_7 = this.V.nextFloat() * 0.2f + 0.1f;
            if (n2 == 0) {
                this.v = -cfr_renamed_7;
            }
            if (n2 == 1) {
                this.v = cfr_renamed_7;
            }
            if (n2 == 3) {
                this.w = cfr_renamed_7;
            }
            if (n2 == 4) {
                this.x = -cfr_renamed_7;
            }
            if (n2 == 5) {
                this.x = cfr_renamed_7;
            }
            return true;
        }
        return false;
    }

    public void aA() {
        this.H = true;
        this.O = 0.0f;
    }

    @Override
    public String e_() {
        if (this.l_()) {
            return this.aM();
        }
        String string = pm.b(this);
        if (string == null) {
            string = "generic";
        }
        return di.a("entity." + string + ".name");
    }

    public pk[] aB() {
        return null;
    }

    public boolean k(pk pk2) {
        return this == pk2;
    }

    public float aC() {
        return 0.0f;
    }

    public void f(float f2) {
    }

    public void g(float f2) {
    }

    public boolean aD() {
        return true;
    }

    public boolean l(pk pk2) {
        return false;
    }

    public String toString() {
        return String.format("%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]", this.getClass().getSimpleName(), this.e_(), this.c, this.o == null ? "~NULL~" : this.o.P().k(), this.s, this.t, this.u);
    }

    public boolean b(ow ow2) {
        return this.at && ow2 != ow.j && !ow2.u();
    }

    public void m(pk pk2) {
        this.b(pk2.s, pk2.t, pk2.u, pk2.y, pk2.z);
    }

    public void n(pk pk2) {
        dn dn2 = new dn();
        pk2.e(dn2);
        this.f(dn2);
        this.aj = pk2.aj;
        this.an = pk2.an;
        this.ao = pk2.ao;
        this.ap = pk2.ap;
    }

    public void c(int n2) {
        if (this.o.D || this.I) {
            return;
        }
        this.o.B.a("changeDimension");
        MinecraftServer minecraftServer = MinecraftServer.N();
        int cfr_renamed_0 = this.am;
        le cfr_renamed_2 = minecraftServer.a(cfr_renamed_0);
        le cfr_renamed_4 = minecraftServer.a(n2);
        this.am = n2;
        if (cfr_renamed_0 == 1 && n2 == 1) {
            cfr_renamed_4 = minecraftServer.a(0);
            this.am = 0;
        }
        this.o.e(this);
        this.I = false;
        this.o.B.a("reposition");
        minecraftServer.ap().a(this, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4);
        this.o.B.c("reloading");
        pk cfr_renamed_5 = pm.a(pm.b(this), (adm)cfr_renamed_4);
        if (cfr_renamed_5 != null) {
            cfr_renamed_5.n(this);
            if (cfr_renamed_0 == 1 && n2 == 1) {
                cj cj2 = this.o.r(cfr_renamed_4.M());
                cfr_renamed_5.a(cj2, cfr_renamed_5.y, cfr_renamed_5.z);
            }
            cfr_renamed_4.d(cfr_renamed_5);
        }
        this.I = true;
        this.o.B.b();
        cfr_renamed_2.j();
        cfr_renamed_4.j();
        this.o.B.b();
    }

    public float a(adi adi2, adm adm2, cj cj2, alz alz2) {
        return alz2.c().a(this);
    }

    public boolean a(adi adi2, adm adm2, cj cj2, alz alz2, float f2) {
        return true;
    }

    public int aE() {
        return 3;
    }

    public aui aG() {
        return this.ao;
    }

    public cq aH() {
        return this.ap;
    }

    public boolean aI() {
        return false;
    }

    public void a(c c2) {
        c2.a("Entity Type", new Callable<String>(){

            public String a() throws Exception {
                return pm.b(pk.this) + " (" + pk.this.getClass().getCanonicalName() + ")";
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        c2.a("Entity ID", this.c);
        c2.a("Entity Name", new Callable<String>(){

            public String a() throws Exception {
                return pk.this.e_();
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        c2.a("Entity's Exact location", String.format("%.2f, %.2f, %.2f", this.s, this.t, this.u));
        c2.a("Entity's Block location", c.a(ns.c(this.s), ns.c(this.t), ns.c(this.u)));
        c2.a("Entity's Momentum", String.format("%.2f, %.2f, %.2f", this.v, this.w, this.x));
        c2.a("Entity's Rider", new Callable<String>(){

            public String a() throws Exception {
                return pk.this.l.toString();
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
        c2.a("Entity's Vehicle", new Callable<String>(){

            public String a() throws Exception {
                return pk.this.m.toString();
            }

            @Override
            public /* synthetic */ Object call() throws Exception {
                return this.a();
            }
        });
    }

    public boolean aJ() {
        return this.at();
    }

    public UUID aK() {
        return this.aq;
    }

    public boolean aL() {
        return true;
    }

    @Override
    public eu f_() {
        fa fa2 = new fa(this.e_());
        fa2.b().a(this.aQ());
        fa2.b().a(this.aK().toString());
        return fa2;
    }

    public void a(String string) {
        this.ac.b(2, string);
    }

    public String aM() {
        return this.ac.e(2);
    }

    public boolean l_() {
        return this.ac.e(2).length() > 0;
    }

    public void g(boolean bl2) {
        this.ac.b(3, bl2 ? (byte)1 : 0);
    }

    public boolean aN() {
        return this.ac.a(3) == 1;
    }

    public void a(double d2, double d3, double d4) {
        this.b(d2, d3, d4, this.y, this.z);
    }

    public boolean aO() {
        return this.aN();
    }

    public void i(int n2) {
    }

    public cq aP() {
        return cq.b(ns.c((double)(this.y * 4.0f / 360.0f) + 0.5) & 3);
    }

    protected ew aQ() {
        dn dn2 = new dn();
        String cfr_renamed_0 = pm.b(this);
        dn2.a("id", this.aK().toString());
        if (cfr_renamed_0 != null) {
            dn2.a("type", cfr_renamed_0);
        }
        dn2.a("name", this.e_());
        return new ew(ew.a.d, new fa(dn2.toString()));
    }

    public boolean a(lf lf2) {
        return true;
    }

    public aug aR() {
        return this.f;
    }

    public void a(aug aug2) {
        this.f = aug2;
    }

    public float aS() {
        return this.K * 0.85f;
    }

    public boolean aT() {
        return this.g;
    }

    public void h(boolean bl2) {
        this.g = bl2;
    }

    public boolean d(int n2, zx zx2) {
        return false;
    }

    @Override
    public void a(eu eu2) {
    }

    @Override
    public boolean a(int n2, String string) {
        return true;
    }

    @Override
    public cj c() {
        return new cj(this.s, this.t + 0.5, this.u);
    }

    @Override
    public aui d() {
        return new aui(this.s, this.t, this.u);
    }

    @Override
    public adm e() {
        return this.o;
    }

    @Override
    public pk f() {
        return this;
    }

    @Override
    public boolean u_() {
        return false;
    }

    @Override
    public void a(n.a a2, int n2) {
        this.au.a(this, a2, n2);
    }

    public n aU() {
        return this.au;
    }

    public void o(pk pk2) {
        this.au.a(pk2.aU());
    }

    public dn aV() {
        return null;
    }

    public void g(dn dn2) {
    }

    public boolean a(wn wn2, aui aui2) {
        return false;
    }

    public boolean aW() {
        return false;
    }

    protected void a(pr pr2, pk pk2) {
        if (pk2 instanceof pr) {
            ack.a((pr)pk2, (pk)pr2);
        }
        ack.b(pr2, pk2);
    }
}

