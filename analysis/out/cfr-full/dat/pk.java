/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ack
 *  acr
 *  adi
 *  afi
 *  agt
 *  agu
 *  akl
 *  alz
 *  amd$b
 *  arm
 *  auh
 *  c
 *  cj
 *  cj$a
 *  cy
 *  di
 *  dp
 *  dr
 *  du
 *  e
 *  eb
 *  ew
 *  ew$a
 *  lf
 *  m
 *  n
 *  n$a
 *  net.minecraft.server.MinecraftServer
 *  ns
 *  ow
 *  pm
 *  uv
 */
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.badlion.a.MA;
import net.badlion.a.MC;
import net.badlion.a.NA;
import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aOp;
import net.badlion.a.aOq;
import net.badlion.a.aOr;
import net.badlion.a.aOs;
import net.badlion.a.aOt;
import net.badlion.a.aOu;
import net.badlion.a.aOx;
import net.badlion.a.aQu;
import net.badlion.a.cK;
import net.badlion.a.db;
import net.badlion.a.n;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.ao;
import net.badlion.clientcommon.util.aq;
import net.badlion.clientcommon.util.bK;
import net.badlion.clientcommon.util.bS;
import net.minecraft.server.MinecraftServer;

public abstract class pk
implements m {
    private static final aug a = new aug(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    private static int b;
    private int c;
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
    public aug f;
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
    protected Random V;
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
    protected UUID aq;
    private final n au;
    private UI badlionEntity;
    public final NA nameTagHolder = new NA();
    private Boolean visible = null;
    public eu cachedName;
    public String cachedFormattedName;
    public aCN nametagTextColor = null;
    public biv<?> render;
    private final cj.a mutablePos = new cj.a();
    private final aug boundingBoxMirror = a.copy();
    public final bS<eu> renderNameCache = new bS();
    public final ao<eu> rewriteCache = cK.eP();
    private final aui lookVec = new aui(0.0, 0.0, 0.0);
    private final aui positionVec = new aui(0.0, 0.0, 0.0);
    protected String uuidAsString;
    protected ew hoverEvent;
    public MC renderInstance;
    public boolean inFrustum;
    public bK cullingQuery;
    private MA<Float> lightCacheBrightness;
    private MA<Integer> lightCacheBrightnessRender;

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
        this.c = b++;
        this.f = a.copy();
        this.V = new Random();
        this.aq = ns.a((Random)this.V);
        this.au = new n();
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
        return object instanceof pk ? ((pk)object).c == this.c : false;
    }

    public int hashCode() {
        return this.c;
    }

    protected void I() {
        if (this.o != null) {
            while (this.t > 0.0 && this.t < 256.0) {
                this.b(this.s, this.t, this.u);
                if (!this.o.hasCollidingBoundingBoxes(this, this.aR())) break;
                this.t += 1.0;
            }
            this.x = 0.0;
            this.w = 0.0;
            this.v = 0.0;
            this.z = 0.0f;
        }
    }

    public void J() {
        this.I = true;
    }

    protected void a(float f2, float f3) {
        if (f2 != this.J || f3 != this.K) {
            float f4 = this.J;
            this.J = f2;
            this.K = f3;
            aug aug2 = this.aR();
            aug2.set(aug2.a, aug2.b, aug2.c, aug2.a + (double)this.J, aug2.b + (double)this.K, aug2.c + (double)this.J);
            if (this.J > f4 && !this.aa && !this.o.D) {
                this.d(f4 - this.J, 0.0, f4 - this.J);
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
        float f3 = this.K;
        this.aR().set(d2 - (double)f2, d3, d4 - (double)f2, d2 + (double)f2, d3 + (double)f3, d4 + (double)f2);
    }

    public void c(float f2, float f3) {
        float f4 = this.z;
        float f5 = this.y;
        this.y = (float)((double)this.y + (double)f2 * 0.15);
        this.z = (float)((double)this.z - (double)f3 * 0.15);
        this.z = ns.a((float)this.z, (float)-90.0f, (float)90.0f);
        this.B += this.z - f4;
        this.A += this.y - f5;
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
            int n2 = this.L();
            if (this.ak) {
                if (minecraftServer.C()) {
                    if (this.m == null && this.al++ >= n2) {
                        this.al = n2;
                        this.aj = this.aq();
                        int n3 = this.o.t.q() == -1 ? 0 : -1;
                        this.c(n3);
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
        if (!this.ab) {
            this.a(ow.d, 4.0f);
            this.e(15);
        }
    }

    public void e(int n2) {
        int n3 = n2 * 20;
        if (this.i < (n3 = acr.a((pk)this, (int)n3))) {
            this.i = n3;
        }
    }

    public void N() {
        this.i = 0;
    }

    protected void O() {
        this.J();
    }

    public boolean c(double d2, double d3, double d4) {
        aug aug2 = this.getBoundingBoxMirror().offsetThis(d2, d3, d4);
        return this.b(aug2);
    }

    private boolean b(aug aug2) {
        return !this.o.hasCollidingBoundingBoxes(this, aug2) && !this.o.d(aug2);
    }

    public void d(double d2, double d3, double d4) {
        if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getOptimizedEntityMovement().isTrue() && this.o.D && net.badlion.a.n.v(this)) {
            db.jO.a(d2, d3, d4, new n(this));
            return;
        }
        if (this.T) {
            this.aR().offsetThis(d2, d3, d4);
            this.m();
        } else {
            afh afh2;
            c c2;
            Object object;
            aug aug2;
            int n2;
            boolean bl2;
            this.o.B.a("move");
            double d5 = this.s;
            double d6 = this.t;
            double d7 = this.u;
            if (this.H) {
                this.H = false;
                d2 *= 0.25;
                d3 *= (double)0.05f;
                d4 *= 0.25;
                this.v = 0.0;
                this.w = 0.0;
                this.x = 0.0;
            }
            double d8 = d2;
            double d9 = d3;
            double d10 = d4;
            boolean bl3 = bl2 = this.C && this.av() && this instanceof wn;
            if (bl2) {
                double d11 = 0.05;
                while (d2 != 0.0 && !this.o.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(d2, -1.0, 0.0))) {
                    d2 = d2 < d11 && d2 >= -d11 ? 0.0 : (d2 > 0.0 ? (d2 -= d11) : (d2 += d11));
                    d8 = d2;
                }
                while (d4 != 0.0 && !this.o.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(0.0, -1.0, d4))) {
                    d4 = d4 < d11 && d4 >= -d11 ? 0.0 : (d4 > 0.0 ? (d4 -= d11) : (d4 += d11));
                    d10 = d4;
                }
                while (d2 != 0.0 && d4 != 0.0 && !this.o.hasCollidingBoundingBoxes(this, this.getBoundingBoxMirror().offsetThis(d2, -1.0, d4))) {
                    d2 = d2 < d11 && d2 >= -d11 ? 0.0 : (d2 > 0.0 ? (d2 -= d11) : (d2 += d11));
                    d8 = d2;
                    d4 = d4 < d11 && d4 >= -d11 ? 0.0 : (d4 > 0.0 ? (d4 -= d11) : (d4 += d11));
                    d10 = d4;
                }
            }
            List<aug> list = this.o.a(this, this.getBoundingBoxMirror().addCoordThis(d2, d3, d4));
            aug aug3 = this.aR();
            int n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                aug aug4 = list.get(n2);
                d3 = aug4.b(this.aR(), d3);
            }
            this.a(this.aR().c(0.0, d3, 0.0));
            n2 = this.C || d9 != d3 && d9 < 0.0 ? 1 : 0;
            int n4 = list.size();
            for (n3 = 0; n3 < n4; ++n3) {
                aug2 = list.get(n3);
                d2 = aug2.a(this.aR(), d2);
            }
            this.aR().offsetThis(d2, 0.0, 0.0);
            n4 = list.size();
            for (n3 = 0; n3 < n4; ++n3) {
                aug2 = list.get(n3);
                d4 = aug2.c(this.aR(), d4);
            }
            this.aR().offsetThis(0.0, 0.0, d4);
            if (this.S > 0.0f && n2 != 0 && (d8 != d2 || d10 != d4)) {
                double d12 = d2;
                double d13 = d3;
                double d14 = d4;
                object = this.aR();
                this.a(aug3);
                d3 = this.S;
                c2 = this.o.a(this, this.getBoundingBoxMirror().addCoordThis(d8, d3, d10));
                aug aug5 = this.aR();
                aug aug6 = aug5.a(d8, 0.0, d10);
                double d15 = d3;
                int n5 = c2.size();
                for (int i2 = 0; i2 < n5; ++i2) {
                    aug aug7 = c2.get(i2);
                    d15 = aug7.b(aug6, d15);
                }
                aug5 = aug5.c(0.0, d15, 0.0);
                double d16 = d8;
                int n6 = c2.size();
                for (int i3 = 0; i3 < n6; ++i3) {
                    aug aug8 = c2.get(i3);
                    d16 = aug8.a(aug5, d16);
                }
                aug5 = aug5.offsetThis(d16, 0.0, 0.0);
                double d17 = d10;
                int n7 = c2.size();
                for (int i4 = 0; i4 < n7; ++i4) {
                    aug aug9 = c2.get(i4);
                    d17 = aug9.c(aug5, d17);
                }
                aug5 = aug5.offsetThis(0.0, 0.0, d17);
                aug aug10 = this.aR();
                double d18 = d3;
                int n8 = c2.size();
                for (int i5 = 0; i5 < n8; ++i5) {
                    aug aug11 = c2.get(i5);
                    d18 = aug11.b(aug10, d18);
                }
                aug10 = aug10.c(0.0, d18, 0.0);
                double d19 = d8;
                int n9 = c2.size();
                for (int i6 = 0; i6 < n9; ++i6) {
                    aug aug12 = (aug)c2.get(i6);
                    d19 = aug12.a(aug10, d19);
                }
                aug10 = aug10.offsetThis(d19, 0.0, 0.0);
                double d20 = d10;
                int n10 = c2.size();
                for (int i7 = 0; i7 < n10; ++i7) {
                    aug aug13 = (aug)c2.get(i7);
                    d20 = aug13.c(aug10, d20);
                }
                aug10 = aug10.offsetThis(0.0, 0.0, d20);
                double d21 = d16 * d16 + d17 * d17;
                double d22 = d19 * d19 + d20 * d20;
                if (d21 > d22) {
                    d2 = d16;
                    d4 = d17;
                    d3 = -d15;
                    this.a(aug5);
                } else {
                    d2 = d19;
                    d4 = d20;
                    d3 = -d18;
                    this.a(aug10);
                }
                int n11 = c2.size();
                for (int i8 = 0; i8 < n11; ++i8) {
                    aug aug14 = (aug)c2.get(i8);
                    d3 = aug14.b(this.aR(), d3);
                }
                this.aR().offsetThis(0.0, d3, 0.0);
                if (d12 * d12 + d14 * d14 >= d2 * d2 + d4 * d4) {
                    d2 = d12;
                    d3 = d13;
                    d4 = d14;
                    this.a((aug)object);
                }
            }
            this.o.B.b();
            this.o.B.a("rest");
            this.m();
            this.D = d8 != d2 || d10 != d4;
            this.E = d9 != d3;
            this.C = this.E && d9 < 0.0;
            this.F = this.D || this.E;
            int n12 = ns.c((double)this.s);
            n4 = ns.c((double)(this.t - (double)0.2f));
            int n13 = ns.c((double)this.u);
            afh afh3 = this.o.getBlockState(n12, n4, n13).c();
            if (afh3.t() == arm.a && ((afh2 = this.o.getBlockState(n12, n4 - 1, n13).c()) instanceof agt || afh2 instanceof akl || afh2 instanceof agu)) {
                afh3 = afh2;
                --n4;
            }
            cj.a a2 = this.mutablePos;
            a2.c(n12, n4, n13);
            this.a(d3, this.C, afh3, (cj)a2);
            if (d8 != d2) {
                this.v = 0.0;
            }
            if (d10 != d4) {
                this.x = 0.0;
            }
            if (d9 != d3) {
                afh3.a(this.o, this);
            }
            if (this.s_() && !bl2 && this.m == null) {
                double d23 = this.s - d5;
                double d24 = this.t - d6;
                double d25 = this.u - d7;
                if (afh3 != afi.au) {
                    d24 = 0.0;
                }
                if (afh3 != null && this.C) {
                    afh3.a(this.o, (cj)a2, this);
                }
                this.M = (float)((double)this.M + (double)ns.a((double)(d23 * d23 + d25 * d25)) * 0.6);
                this.N = (float)((double)this.N + (double)ns.a((double)(d23 * d23 + d24 * d24 + d25 * d25)) * 0.6);
                if (this.executeServersideAction() && this.N > (float)this.h && afh3.t() != arm.a) {
                    this.h = (int)this.N + 1;
                    if (this.V()) {
                        float f2 = ns.a((double)(this.v * this.v * (double)0.2f + this.w * this.w + this.x * this.x * (double)0.2f)) * 0.35f;
                        if (f2 > 1.0f) {
                            f2 = 1.0f;
                        }
                        this.a(this.P(), f2, 1.0f + (this.V.nextFloat() - this.V.nextFloat()) * 0.4f);
                    }
                    this.a((cj)a2, afh3);
                }
            }
            try {
                this.Q();
            }
            catch (Throwable throwable) {
                object = b.a(throwable, "Checking entity block collision");
                c2 = ((b)object).a("Entity being checked for collision");
                this.a(c2);
                throw new e((b)object);
            }
            boolean bl4 = this.U();
            if (this.o.e(this.getBoundingBoxMirror().contractThis(0.001, 0.001, 0.001))) {
                this.f(1);
                if (!bl4) {
                    ++this.i;
                    if (this.i == 0) {
                        this.e(8);
                    }
                }
            } else if (this.i <= 0) {
                this.i = -this.X;
            }
            if (bl4 && this.i > 0) {
                if (this.executeServersideAction()) {
                    this.a("random.fizz", 0.7f, 1.6f + (this.V.nextFloat() - this.V.nextFloat()) * 0.4f);
                }
                this.i = -this.X;
            }
            this.o.B.b();
        }
    }

    private void m() {
        this.s = (this.aR().a + this.aR().d) / 2.0;
        this.t = this.aR().b;
        this.u = (this.aR().c + this.aR().f) / 2.0;
    }

    public void badlionResetPositionToBB() {
        this.m();
    }

    protected String P() {
        return "game.neutral.swim";
    }

    protected void Q() {
        aug aug2 = this.aR();
        int n2 = ns.c((double)(aug2.a + 0.001));
        int n3 = ns.c((double)(aug2.b + 0.001));
        int n4 = ns.c((double)(aug2.c + 0.001));
        int n5 = ns.c((double)(aug2.d - 0.001));
        int n6 = ns.c((double)(aug2.e - 0.001));
        int n7 = ns.c((double)(aug2.f - 0.001));
        if (this.o.D || this.o.a(n2, n3, n4, n5, n6, n7, true)) {
            cj.a a2 = this.mutablePos;
            for (int i2 = n2; i2 <= n5; ++i2) {
                for (int i3 = n3; i3 <= n6; ++i3) {
                    for (int i4 = n4; i4 <= n7; ++i4) {
                        alz alz2 = this.o.getBlockState(i2, i3, i4);
                        a2.c(i2, i3, i4);
                        try {
                            alz2.c().a(this.o, (cj)a2, alz2, this);
                            continue;
                        }
                        catch (Throwable throwable) {
                            b b2 = b.a(throwable, "Colliding entity with block");
                            c c2 = b2.a("Block being collided with");
                            c.a((c)c2, (cj)a2, (alz)alz2);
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
        this.ac.b(4, (byte)(bl2 ? 1 : 0));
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
        if (this.Y) {
            return true;
        }
        int n2 = ns.c((double)this.s);
        int n3 = ns.c((double)this.u);
        cj.a a2 = this.mutablePos;
        double d2 = this.t;
        return this.o.C((cj)a2.c(n2, ns.c((double)d2), n3)) || this.o.C((cj)a2.c(n2, ns.c((double)(d2 + (double)this.K)), n3));
    }

    public boolean V() {
        return this.Y;
    }

    public boolean W() {
        if (this.o.a(this.getBoundingBoxMirror().expandThis(0.0, -0.4f, 0.0).contractThis(0.001, 0.001, 0.001), arm.h, this)) {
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
        float f2;
        float f3;
        float f4 = ns.a((double)(this.v * this.v * (double)0.2f + this.w * this.w + this.x * this.x * (double)0.2f)) * 0.2f;
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        this.a(this.aa(), f4, 1.0f + (this.V.nextFloat() - this.V.nextFloat()) * 0.4f);
        float f5 = ns.c((double)this.aR().b);
        int n2 = 0;
        while ((float)n2 < 1.0f + this.J * 20.0f) {
            f3 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            f2 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            this.o.a(cy.e, this.s + (double)f3, (double)(f5 + 1.0f), this.u + (double)f2, this.v, this.w - (double)(this.V.nextFloat() * 0.2f), this.x, new int[0]);
            ++n2;
        }
        n2 = 0;
        while ((float)n2 < 1.0f + this.J * 20.0f) {
            f3 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            f2 = (this.V.nextFloat() * 2.0f - 1.0f) * this.J;
            this.o.a(cy.f, this.s + (double)f3, (double)(f5 + 1.0f), this.u + (double)f2, this.v, this.w, this.x, new int[0]);
            ++n2;
        }
    }

    public void Y() {
        if (this.aw() && !this.V()) {
            this.Z();
        }
    }

    protected void Z() {
        int n2;
        int n3;
        int n4 = ns.c((double)this.s);
        alz alz2 = this.o.getBlockState(n4, n3 = ns.c((double)(this.t - (double)0.2f)), n2 = ns.c((double)this.u));
        afh afh2 = alz2.c();
        if (afh2.b() != -1) {
            this.o.a(cy.L, this.s + ((double)this.V.nextFloat() - 0.5) * (double)this.J, this.aR().b + 0.1, this.u + ((double)this.V.nextFloat() - 0.5) * (double)this.J, -this.v * 4.0, 1.5, -this.x * 4.0, afh.f(alz2));
        }
    }

    protected String aa() {
        return "game.neutral.swim.splash";
    }

    public boolean a(arm arm2) {
        double d2 = this.t + (double)this.aS();
        int n2 = ns.c((double)d2);
        alz alz2 = this.o.getBlockState(ns.c((double)this.s), n2, ns.c((double)this.u));
        afh afh2 = alz2.c();
        if (afh2.t() == arm2) {
            float f2 = ahv.b(alz2.c().c(alz2)) - 0.11111111f;
            float f3 = (float)(n2 + 1) - f2;
            boolean bl2 = d2 < (double)f3;
            return !bl2 && this instanceof wn ? false : bl2;
        }
        return false;
    }

    public boolean ab() {
        return this.o.a(this.getBoundingBoxMirror().expandThis(-0.1f, -0.4f, -0.1f), arm.i);
    }

    public void a(float f2, float f3, float f4) {
        float f5 = f2 * f2 + f3 * f3;
        if (f5 >= 1.0E-4f) {
            if ((f5 = ns.c((float)f5)) < 1.0f) {
                f5 = 1.0f;
            }
            f5 = f4 / f5;
            float f6 = ns.a((float)(this.y * (float)Math.PI / 180.0f));
            float f7 = ns.b((float)(this.y * (float)Math.PI / 180.0f));
            this.v += (double)((f2 *= f5) * f7 - (f3 *= f5) * f6);
            this.x += (double)(f3 * f7 + f2 * f6);
        }
    }

    public int b(float f2) {
        int n2;
        if (this instanceof beb && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableParticleLighting().booleanValue()) {
            return 0xF000F0;
        }
        if (Wrapper.getInstance().getActiveModProfile().getFullbright().useFullbright()) {
            return 0xF000F0;
        }
        int n3 = ns.c((double)this.s);
        int n4 = ns.c((double)(this.t + (double)this.aS()));
        int n5 = ns.c((double)this.u);
        if (this.lightCacheBrightnessRender != null) {
            if (this.lightCacheBrightnessRender.G(n3, n4, n5)) {
                n2 = this.o.isBlockLoaded(n3, n4, n5) ? this.o.getCombinedLight(n3, n4, n5, 0) : 0;
                this.lightCacheBrightnessRender.b(n3, n4, n5, n2);
            } else {
                return this.lightCacheBrightnessRender.Or();
            }
        }
        int n6 = n2 = this.o.isBlockLoaded(n3, n4, n5) ? this.o.getCombinedLight(n3, n4, n5, 0) : 0;
        if (this.lightCacheBrightnessRender == null) {
            this.lightCacheBrightnessRender = new MA<Integer>(n3, n4, n5, n2);
        }
        return n2;
    }

    public float c(float f2) {
        float f3;
        int n2 = ns.c((double)this.s);
        int n3 = ns.c((double)(this.t + (double)this.aS()));
        int n4 = ns.c((double)this.u);
        if (this.lightCacheBrightness != null) {
            if (this.lightCacheBrightness.G(n2, n3, n4)) {
                f3 = this.o.isBlockLoaded(n2, n3, n4) ? this.o.getLightBrightness(n2, n3, n4) : 0.0f;
                this.lightCacheBrightness.b(n2, n3, n4, Float.valueOf(f3));
            } else {
                return this.lightCacheBrightness.Or().floatValue();
            }
        }
        float f4 = f3 = this.o.isBlockLoaded(n2, n3, n4) ? this.o.getLightBrightness(n2, n3, n4) : 0.0f;
        if (this.lightCacheBrightness == null) {
            this.lightCacheBrightness = new MA<Float>(n2, n3, n4, Float.valueOf(f3));
        }
        return f3;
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
        float f3 = (float)(this.t - pk2.t);
        float f4 = (float)(this.u - pk2.u);
        return ns.c((float)(f2 * f2 + f3 * f3 + f4 * f4));
    }

    public double e(double d2, double d3, double d4) {
        double d5 = this.s - d2;
        double d6 = this.t - d3;
        double d7 = this.u - d4;
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    public double b(cj cj2) {
        return cj2.c(this.s, this.t, this.u);
    }

    public double c(cj cj2) {
        return cj2.d(this.s, this.t, this.u);
    }

    public double f(double d2, double d3, double d4) {
        double d5 = this.s - d2;
        double d6 = this.t - d3;
        double d7 = this.u - d4;
        return ns.a((double)(d5 * d5 + d6 * d6 + d7 * d7));
    }

    public double h(pk pk2) {
        double d2 = this.s - pk2.s;
        double d3 = this.t - pk2.t;
        double d4 = this.u - pk2.u;
        return d2 * d2 + d3 * d3 + d4 * d4;
    }

    public void d(wn wn2) {
    }

    public void i(pk pk2) {
        double d2;
        double d3;
        double d4;
        if (pk2.l != this && pk2.m != this && !pk2.T && !this.T && (d4 = ns.a((double)(d3 = pk2.s - this.s), (double)(d2 = pk2.u - this.u))) >= (double)0.01f) {
            d4 = ns.a((double)d4);
            d3 /= d4;
            d2 /= d4;
            double d5 = 1.0 / d4;
            if (d5 > 1.0) {
                d5 = 1.0;
            }
            d3 *= d5;
            d2 *= d5;
            d3 *= (double)0.05f;
            d2 *= (double)0.05f;
            d3 *= (double)(1.0f - this.U);
            d2 *= (double)(1.0f - this.U);
            if (this.l == null) {
                this.g(-d3, 0.0, -d2);
            }
            if (pk2.l == null) {
                pk2.g(d3, 0.0, d2);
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
        float f3 = this.B + (this.z - this.B) * f2;
        float f4 = this.A + (this.y - this.A) * f2;
        return this.f(f3, f4);
    }

    protected final aui f(float f2, float f3) {
        float f4 = ns.b((float)(-f3 * ((float)Math.PI / 180) - (float)Math.PI));
        float f5 = ns.a((float)(-f3 * ((float)Math.PI / 180) - (float)Math.PI));
        float f6 = -ns.b((float)(-f2 * ((float)Math.PI / 180)));
        float f7 = ns.a((float)(-f2 * ((float)Math.PI / 180)));
        aui aui2 = this.lookVec;
        aui2.a = f5 * f6;
        aui2.b = f7;
        aui2.c = f4 * f6;
        return aui2;
    }

    public aui e(float f2) {
        if (f2 == 1.0f) {
            return this.positionVec.set(this.s, this.t + (double)this.aS(), this.u);
        }
        double d2 = this.p + (this.s - this.p) * (double)f2;
        double d3 = this.q + (this.t - this.q) * (double)f2 + (double)this.aS();
        double d4 = this.r + (this.u - this.r) * (double)f2;
        return this.positionVec.set(d2, d3, d4);
    }

    public auh a(double d2, float f2) {
        aui aui2 = this.e(f2);
        aui aui3 = this.d(f2);
        aui aui4 = aui2.b(aui3.a * d2, aui3.b * d2, aui3.c * d2);
        return this.o.a(aui2, aui4, false, false, true);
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
        double d5 = this.s - d2;
        double d6 = this.t - d3;
        double d7 = this.u - d4;
        double d8 = d5 * d5 + d6 * d6 + d7 * d7;
        return this.a(d8);
    }

    public boolean a(double d2) {
        double d3 = this.aR().a();
        if (Double.isNaN(d3)) {
            d3 = 1.0;
        }
        return d2 < (d3 = d3 * 64.0 * this.j * net.badlion.clientcommon.util.aq.aj(this.getBadlionEntity())) * d3;
    }

    public boolean c(dn dn2) {
        String string = this.ag();
        if (!this.I && string != null) {
            dn2.a("id", string);
            this.e(dn2);
            return true;
        }
        return false;
    }

    public boolean d(dn dn2) {
        String string = this.ag();
        if (!this.I && string != null && this.l == null) {
            dn2.a("id", string);
            this.e(dn2);
            return true;
        }
        return false;
    }

    public void e(dn dn2) {
        try {
            dn dn3;
            dn2.a("Pos", (eb)this.a(new double[]{this.s, this.t, this.u}));
            dn2.a("Motion", (eb)this.a(new double[]{this.v, this.w, this.x}));
            dn2.a("Rotation", (eb)this.a(new float[]{this.y, this.z}));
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
            if (this.m != null && this.m.c(dn3 = new dn())) {
                dn2.a("Riding", dn3);
            }
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Saving entity NBT");
            c c2 = b2.a("Entity being saved");
            this.a(c2);
            throw new e(b2);
        }
    }

    public void f(dn dn2) {
        try {
            du du2 = dn2.c("Pos", 6);
            du du3 = dn2.c("Motion", 6);
            du du4 = dn2.c("Rotation", 5);
            this.v = du3.d(0);
            this.w = du3.d(1);
            this.x = du3.d(2);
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
            this.A = this.y = du4.e(0);
            this.B = this.z = du4.e(1);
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
            this.uuidAsString = null;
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
            c c2 = b2.a("Entity being loaded");
            this.a(c2);
            throw new e(b2);
        }
    }

    protected boolean af() {
        return true;
    }

    protected final String ag() {
        return pm.b((pk)this);
    }

    protected abstract void a(dn var1);

    protected abstract void b(dn var1);

    public void ah() {
    }

    protected du a(double ... dArray) {
        du du2 = new du();
        for (double d2 : dArray) {
            du2.a((eb)new dp(d2));
        }
        return du2;
    }

    protected du a(float ... fArray) {
        du du2 = new du();
        for (float f2 : fArray) {
            du2.a((eb)new dr(f2));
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
        if (zx2.b != 0 && zx2.b() != null) {
            uz uz2 = new uz(this.o, this.s, this.t + (double)f2, this.u, zx2);
            uz2.p();
            this.o.d(uz2);
            return uz2;
        }
        return null;
    }

    public boolean ai() {
        return !this.I;
    }

    public boolean aj() {
        if (this.T) {
            return false;
        }
        int n2 = Integer.MIN_VALUE;
        int n3 = Integer.MIN_VALUE;
        int n4 = Integer.MIN_VALUE;
        double d2 = this.aS();
        for (int i2 = 0; i2 < 8; ++i2) {
            int n5 = ns.c((double)(this.t + (double)(((float)((i2 >> 0) % 2) - 0.5f) * 0.1f) + d2));
            int n6 = ns.c((double)(this.s + (double)(((float)((i2 >> 1) % 2) - 0.5f) * this.J * 0.8f)));
            int n7 = ns.c((double)(this.u + (double)(((float)((i2 >> 2) % 2) - 0.5f) * this.J * 0.8f)));
            if (n2 == n6 && n3 == n5 && n4 == n7 || !this.o.getBlockState(n2 = n6, n3 = n5, n4 = n7).c().w()) continue;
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
        } else {
            this.v = 0.0;
            this.w = 0.0;
            this.x = 0.0;
            this.t_();
            if (this.m != null) {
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
                double d3 = this.ar * 0.5;
                float f2 = 10.0f;
                if (d2 > (double)f2) {
                    d2 = f2;
                }
                if (d2 < (double)(-f2)) {
                    d2 = -f2;
                }
                if (d3 > (double)f2) {
                    d3 = f2;
                }
                if (d3 < (double)(-f2)) {
                    d3 = -f2;
                }
                this.as -= d2;
                this.ar -= d3;
            }
        }
    }

    public void al() {
        if (this.l != null) {
            this.l.b(this.s, this.t + this.an() + this.l.am(), this.u);
        }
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
        } else {
            if (this.m != null) {
                this.m.l = null;
            }
            if (pk2 != null) {
                pk pk3 = pk2.m;
                while (pk3 != null) {
                    if (pk3 == this) {
                        return;
                    }
                    pk3 = pk3.m;
                }
            }
            this.m = pk2;
            pk2.l = this;
        }
    }

    public void a(double d2, double d3, double d4, float f2, float f3, int n2, boolean bl2) {
        this.b(d2, d3, d4);
        this.b(f2, f3);
        List<aug> list = this.o.a(this, this.getBoundingBoxMirror().contractThis(0.03125, 0.0, 0.03125));
        if (!list.isEmpty()) {
            double d5 = 0.0;
            for (aug aug2 : list) {
                if (!(aug2.e > d5)) continue;
                d5 = aug2.e;
            }
            this.b(d2, d3 += d5 - this.aR().b, d4);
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
        } else {
            if (!this.o.D && !cj2.equals((Object)this.an)) {
                this.an = cj2;
                amd.b b2 = afi.aY.f(this.o, cj2);
                double d2 = b2.b().k() == cq.a.a ? (double)b2.a().p() : (double)b2.a().n();
                double d3 = b2.b().k() == cq.a.a ? this.u : this.s;
                d3 = Math.abs(ns.c((double)(d3 - (double)(b2.b().e().c() == cq.b.b ? 1 : 0)), (double)d2, (double)(d2 - (double)b2.d())));
                double d4 = ns.c((double)(this.t - 1.0), (double)b2.a().o(), (double)(b2.a().o() - b2.e()));
                this.ao = new aui(d3, d4, 0.0);
                this.ap = b2.b();
            }
            this.ak = true;
        }
    }

    public int aq() {
        return 300;
    }

    public void i(double d2, double d3, double d4) {
        this.v = d2;
        this.w = d3;
        this.x = d4;
    }

    public void a(byte by2) {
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
        if (this.ac.a() || this.visible == null) {
            this.visible = this.g(5);
        }
        return this.visible;
    }

    public boolean f(wn wn2) {
        return wn2.v() ? false : this.ax();
    }

    public void e(boolean bl2) {
        this.visible = bl2;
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
        byte by2 = this.ac.a(0);
        if (bl2) {
            this.ac.b(0, (byte)(by2 | 1 << n2));
        } else {
            this.ac.b(0, (byte)(by2 & ~(1 << n2)));
        }
    }

    public int az() {
        return this.ac.b(1);
    }

    public void h(int n2) {
        Short s2 = (Short)this.ac.j(1).b();
        short s3 = (short)n2;
        if (s2 != s3) {
            this.ac.b(1, s3);
        }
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
        int n2 = ns.c((double)d2);
        int n3 = ns.c((double)d3);
        int n4 = ns.c((double)d4);
        double d5 = d2 - (double)n2;
        double d6 = d3 - (double)n3;
        double d7 = d4 - (double)n4;
        cj.a a2 = this.mutablePos.c(n2, n3, n4);
        if (!this.o.u((cj)a2) && !this.o.hasCollisionBoxes(this.aR())) {
            return false;
        }
        int n5 = 3;
        double d8 = 9999.0;
        if (!this.o.u((cj)a2.c(n2 - 1, n3, n4)) && d5 < d8) {
            d8 = d5;
            n5 = 0;
        }
        if (!this.o.u((cj)a2.c(n2 + 1, n3, n4)) && 1.0 - d5 < d8) {
            d8 = 1.0 - d5;
            n5 = 1;
        }
        if (!this.o.u((cj)a2.c(n2, n3 + 1, n4)) && 1.0 - d6 < d8) {
            d8 = 1.0 - d6;
            n5 = 3;
        }
        if (!this.o.u((cj)a2.c(n2, n3, n4 - 1)) && d7 < d8) {
            d8 = d7;
            n5 = 4;
        }
        if (!this.o.u((cj)a2.c(n2, n3, n4 + 1)) && 1.0 - d7 < d8) {
            d8 = 1.0 - d7;
            n5 = 5;
        }
        float f2 = this.V.nextFloat() * 0.2f + 0.1f;
        if (n5 == 0) {
            this.v = -f2;
        }
        if (n5 == 1) {
            this.v = f2;
        }
        if (n5 == 3) {
            this.w = f2;
        }
        if (n5 == 4) {
            this.x = -f2;
        }
        if (n5 == 5) {
            this.x = f2;
        }
        return true;
    }

    public void aA() {
        this.H = true;
        this.O = 0.0f;
    }

    public String e_() {
        if (this.l_()) {
            return this.aM();
        }
        String string = pm.b((pk)this);
        if (string == null) {
            string = "generic";
        }
        return di.a((String)("entity." + string + ".name"));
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
        if (!this.o.D && !this.I) {
            this.o.B.a("changeDimension");
            MinecraftServer minecraftServer = MinecraftServer.N();
            int n3 = this.am;
            le le2 = minecraftServer.a(n3);
            le le3 = minecraftServer.a(n2);
            this.am = n2;
            if (n3 == 1 && n2 == 1) {
                le3 = minecraftServer.a(0);
                this.am = 0;
            }
            this.o.e(this);
            this.I = false;
            this.o.B.a("reposition");
            minecraftServer.ap().a(this, n3, le2, le3);
            this.o.B.c("reloading");
            pk pk2 = pm.a((String)pm.b((pk)this), (adm)le3);
            if (pk2 != null) {
                pk2.n(this);
                if (n3 == 1 && n2 == 1) {
                    cj cj2 = this.o.r(le3.M());
                    pk2.a(cj2, pk2.y, pk2.z);
                }
                le3.d(pk2);
            }
            this.I = true;
            this.o.B.b();
            le2.j();
            le3.j();
            this.o.B.b();
        }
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
        c2.a("Entity Type", (Callable)new Callable<String>(){

            public String a() {
                return pm.b((pk)pk.this) + " (" + pk.this.getClass().getCanonicalName() + ")";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Entity ID", (Object)this.c);
        c2.a("Entity Name", (Callable)new Callable<String>(){

            public String a() {
                return pk.this.e_();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Entity's Exact location", (Object)String.format("%.2f, %.2f, %.2f", this.s, this.t, this.u));
        c2.a("Entity's Block location", (Object)c.a((double)ns.c((double)this.s), (double)ns.c((double)this.t), (double)ns.c((double)this.u)));
        c2.a("Entity's Momentum", (Object)String.format("%.2f, %.2f, %.2f", this.v, this.w, this.x));
        c2.a("Entity's Rider", (Callable)new Callable<String>(){

            public String a() {
                return pk.this.l.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Entity's Vehicle", (Callable)new Callable<String>(){

            public String a() {
                return pk.this.m.toString();
            }

            @Override
            public /* synthetic */ Object call() {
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

    public eu f_() {
        if (this.shouldResetNameCache()) {
            this.refreshDisplayNameCache();
            this.cachedFormattedName = null;
        }
        return this.cachedName;
    }

    public String getCachedFormattedName() {
        String string = this.cachedFormattedName;
        if (string == null) {
            this.cachedFormattedName = this.f_().d();
            return this.cachedFormattedName;
        }
        return string;
    }

    protected boolean shouldResetNameCache() {
        return this.cachedName == null;
    }

    public void refreshDisplayNameCache() {
        this.cachedName = ((aQu)WY.getComponentWithFormattingCodesFromParagraph(this.e_())).bJH();
        this.hoverEvent = null;
        this.cachedName.b().a(this.aQ());
        this.cachedName.b().a(this.getUuidAsString());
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
        this.ac.b(3, (byte)(bl2 ? 1 : 0));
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
        if (n2 == 2) {
            this.cachedName = null;
            this.cachedFormattedName = null;
        }
    }

    public cq aP() {
        return cq.b(ns.c((double)((double)(this.y * 4.0f / 360.0f) + 0.5)) & 3);
    }

    protected ew aQ() {
        ew ew2 = this.hoverEvent;
        if (ew2 != null) {
            return ew2;
        }
        dn dn2 = new dn();
        String string = pm.b((pk)this);
        dn2.a("id", this.getUuidAsString());
        if (string != null) {
            dn2.a("type", string);
        }
        dn2.a("name", this.e_());
        this.hoverEvent = new ew(ew.a.d, (eu)((Object)new fa(dn2.toString())));
        return this.hoverEvent;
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

    public void a(eu eu2) {
    }

    public boolean a(int n2, String string) {
        return true;
    }

    public cj c() {
        return new cj(this.s, this.t + 0.5, this.u);
    }

    public aui d() {
        return new aui(this.s, this.t, this.u);
    }

    public adm e() {
        return this.o;
    }

    public pk f() {
        return this;
    }

    public boolean u_() {
        return false;
    }

    public void a(n.a a2, int n2) {
        this.au.a((m)this, a2, n2);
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
            ack.a((pr)((pr)pk2), (pk)pr2);
        }
        ack.b((pr)pr2, (pk)pk2);
    }

    public UI getBadlionEntity() {
        UI uI2 = this.badlionEntity;
        if (uI2 == null) {
            this.setBadlionEntity();
            return this.badlionEntity;
        }
        return uI2;
    }

    private void setBadlionEntity() {
        aOq aOq2 = this instanceof wn ? new aOu((wn)this) : (this instanceof pr ? new aOt((pr)this) : (this instanceof beb ? new aOr((beb)this) : (this instanceof wq ? new aOp((wq)this) : (this instanceof ur ? new aOs((ur)this) : (this instanceof xc ? new aOx((xc)((Object)this)) : new aOq(this))))));
        this.badlionEntity = aOq2;
    }

    public aug getBoundingBoxMirror() {
        return this.boundingBoxMirror.copyFrom(this.f);
    }

    public aug getRawBoundingBoxMirror() {
        return this.boundingBoxMirror;
    }

    public boolean executeServersideAction() {
        return !this.o.D;
    }

    public String getUuidAsString() {
        String string = this.uuidAsString;
        if (string == null) {
            this.uuidAsString = this.aq.toString();
            return this.uuidAsString;
        }
        return string;
    }
}

