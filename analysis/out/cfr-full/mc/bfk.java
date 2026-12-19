/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.util.glu.Project
 */
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class bfk
implements bnj {
    private static final Logger e = LogManager.getLogger();
    private static final jy f = new jy("textures/environment/rain.png");
    private static final jy g = new jy("textures/environment/snow.png");
    public static boolean a;
    public static int b;
    private ave h;
    private final bni i;
    private Random j = new Random();
    private float k;
    public final bfn c;
    private final avq l;
    private int m;
    private pk n;
    private nv o = new nv();
    private nv p = new nv();
    private float q = 4.0f;
    private float r = 4.0f;
    private float s;
    private float t;
    private float u;
    private float v;
    private float w;
    private float x;
    private float y;
    private float z;
    private float A;
    private boolean B;
    private boolean C = true;
    private boolean D = true;
    private long E = ave.J();
    private long F;
    private final blz G;
    private final int[] H;
    private final jy I;
    private boolean J;
    private float K;
    private float L;
    private int M;
    private float[] N = new float[1024];
    private float[] O = new float[1024];
    private FloatBuffer P = avd.h(16);
    private float Q;
    private float R;
    private float S;
    private float T;
    private float U;
    private int V = 0;
    private boolean W = false;
    private double X = 1.0;
    private double Y;
    private double Z;
    private blr aa;
    private static final jy[] ab;
    public static final int d;
    private int ac = d;
    private boolean ad = false;
    private int ae = 0;

    public bfk(ave ave2, bni bni2) {
        this.h = ave2;
        this.i = bni2;
        this.c = ave2.ah();
        this.l = new avq(ave2.P());
        this.G = new blz(16, 16);
        this.I = ave2.P().a("lightMap", this.G);
        this.H = this.G.e();
        this.aa = null;
        for (int i2 = 0; i2 < 32; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 32; ++cfr_renamed_1) {
                float f2 = cfr_renamed_1 - 16;
                cfr_renamed_1 = i2 - 16;
                cfr_renamed_1 = ns.c(f2 * f2 + cfr_renamed_1 * cfr_renamed_1);
                this.N[i2 << 5 | cfr_renamed_1] = -cfr_renamed_1 / cfr_renamed_1;
                this.O[i2 << 5 | cfr_renamed_1] = f2 / cfr_renamed_1;
            }
        }
    }

    public boolean a() {
        return bqs.O && this.aa != null;
    }

    public void b() {
        if (this.aa != null) {
            this.aa.a();
        }
        this.aa = null;
        this.ac = d;
    }

    public void c() {
        this.ad = !this.ad;
    }

    public void a(pk pk2) {
        if (!bqs.O) {
            return;
        }
        if (this.aa != null) {
            this.aa.a();
        }
        this.aa = null;
        if (pk2 instanceof vn) {
            this.a(new jy("shaders/post/creeper.json"));
        } else if (pk2 instanceof wc) {
            this.a(new jy("shaders/post/spider.json"));
        } else if (pk2 instanceof vo) {
            this.a(new jy("shaders/post/invert.json"));
        }
    }

    public void d() {
        if (!bqs.O) {
            return;
        }
        if (!(this.h.ac() instanceof wn)) {
            return;
        }
        if (this.aa != null) {
            this.aa.a();
        }
        this.ac = (this.ac + 1) % (ab.length + 1);
        if (this.ac != d) {
            this.a(ab[this.ac]);
        } else {
            this.aa = null;
        }
    }

    private void a(jy jy2) {
        try {
            this.aa = new blr(this.h.P(), this.i, this.h.b(), jy2);
            this.aa.a(this.h.d, this.h.e);
            this.ad = true;
        }
        catch (IOException iOException) {
            e.warn("Failed to load shader: " + jy2, (Throwable)iOException);
            this.ac = d;
            this.ad = false;
        }
        catch (JsonSyntaxException jsonSyntaxException) {
            e.warn("Failed to load shader: " + jy2, (Throwable)jsonSyntaxException);
            this.ac = d;
            this.ad = false;
        }
    }

    @Override
    public void a(bni bni2) {
        if (this.aa != null) {
            this.aa.a();
        }
        this.aa = null;
        if (this.ac != d) {
            this.a(ab[this.ac]);
        } else {
            this.a(this.h.ac());
        }
    }

    public void e() {
        float f2;
        if (bqs.O && blu.b() == null) {
            blu.a();
        }
        this.l();
        this.m();
        this.T = this.U;
        this.r = this.q;
        if (this.h.t.aG) {
            f2 = this.h.t.a * 0.6f + 0.2f;
            cfr_renamed_1 = f2 * f2 * f2 * 8.0f;
            this.u = this.o.a(this.s, 0.05f * cfr_renamed_1);
            this.v = this.p.a(this.t, 0.05f * cfr_renamed_1);
            this.w = 0.0f;
            this.s = 0.0f;
            this.t = 0.0f;
        } else {
            this.u = 0.0f;
            this.v = 0.0f;
            this.o.a();
            this.p.a();
        }
        if (this.h.ac() == null) {
            this.h.a(this.h.h);
        }
        f2 = this.h.f.o(new cj(this.h.ac()));
        cfr_renamed_1 = (float)this.h.t.c / 32.0f;
        cfr_renamed_1 = f2 * (1.0f - cfr_renamed_1) + cfr_renamed_1;
        this.U += (cfr_renamed_1 - this.U) * 0.1f;
        ++this.m;
        this.c.a();
        this.o();
        this.A = this.z;
        if (bfc.d) {
            this.z += 0.05f;
            if (this.z > 1.0f) {
                this.z = 1.0f;
            }
            bfc.d = false;
        } else if (this.z > 0.0f) {
            this.z -= 0.0125f;
        }
    }

    public blr f() {
        return this.aa;
    }

    public void a(int n2, int n3) {
        if (!bqs.O) {
            return;
        }
        if (this.aa != null) {
            this.aa.a(n2, n3);
        }
        this.h.g.a(n2, n3);
    }

    public void a(float f2) {
        pk pk2 = this.h.ac();
        if (pk2 == null) {
            return;
        }
        if (this.h.f == null) {
            return;
        }
        this.h.A.a("pick");
        this.h.i = null;
        double cfr_renamed_0 = this.h.c.d();
        this.h.s = pk2.a(cfr_renamed_0, f2);
        double cfr_renamed_2 = cfr_renamed_0;
        aui cfr_renamed_4 = pk2.e(f2);
        boolean cfr_renamed_5 = false;
        int cfr_renamed_6 = 3;
        if (this.h.c.i()) {
            cfr_renamed_0 = 6.0;
            cfr_renamed_2 = 6.0;
        } else {
            if (cfr_renamed_2 > 3.0) {
                cfr_renamed_5 = true;
            }
            cfr_renamed_0 = cfr_renamed_2;
        }
        if (this.h.s != null) {
            cfr_renamed_2 = this.h.s.c.f(cfr_renamed_4);
        }
        aui cfr_renamed_7 = pk2.d(f2);
        aui cfr_renamed_8 = cfr_renamed_4.b(cfr_renamed_7.a * cfr_renamed_0, cfr_renamed_7.b * cfr_renamed_0, cfr_renamed_7.c * cfr_renamed_0);
        this.n = null;
        aui cfr_renamed_9 = null;
        float cfr_renamed_10 = 1.0f;
        List<pk> cfr_renamed_11 = this.h.f.a(pk2, pk2.aR().a(cfr_renamed_7.a * cfr_renamed_0, cfr_renamed_7.b * cfr_renamed_0, cfr_renamed_7.c * cfr_renamed_0).b(cfr_renamed_10, cfr_renamed_10, cfr_renamed_10), (Predicate<? super pk>)Predicates.and(po.d, (Predicate)new Predicate<pk>(){

            public boolean a(pk pk2) {
                return pk2.ad();
            }

            public /* synthetic */ boolean apply(Object object) {
                return this.a((pk)object);
            }
        }));
        double cfr_renamed_12 = cfr_renamed_2;
        for (int i2 = 0; i2 < cfr_renamed_11.size(); ++i2) {
            pk pk3 = cfr_renamed_11.get(i2);
            float cfr_renamed_3 = pk3.ao();
            aug cfr_renamed_13 = pk3.aR().b(cfr_renamed_3, cfr_renamed_3, cfr_renamed_3);
            auh cfr_renamed_14 = cfr_renamed_13.a(cfr_renamed_4, cfr_renamed_8);
            if (cfr_renamed_13.a(cfr_renamed_4)) {
                if (!(cfr_renamed_12 >= 0.0)) continue;
                this.n = pk3;
                cfr_renamed_9 = cfr_renamed_14 == null ? cfr_renamed_4 : cfr_renamed_14.c;
                cfr_renamed_12 = 0.0;
                continue;
            }
            if (cfr_renamed_14 == null || !((cfr_renamed_1 = cfr_renamed_4.f(cfr_renamed_14.c)) < cfr_renamed_12) && cfr_renamed_12 != 0.0) continue;
            if (pk3 == pk2.m) {
                if (cfr_renamed_12 != 0.0) continue;
                this.n = pk3;
                cfr_renamed_9 = cfr_renamed_14.c;
                continue;
            }
            this.n = pk3;
            cfr_renamed_9 = cfr_renamed_14.c;
            cfr_renamed_12 = cfr_renamed_1;
        }
        if (this.n != null && cfr_renamed_5 && cfr_renamed_4.f(cfr_renamed_9) > 3.0) {
            this.n = null;
            this.h.s = new auh(auh.a.a, cfr_renamed_9, null, new cj(cfr_renamed_9));
        }
        if (this.n != null && (cfr_renamed_12 < cfr_renamed_2 || this.h.s == null)) {
            this.h.s = new auh(this.n, cfr_renamed_9);
            if (this.n instanceof pr || this.n instanceof uo) {
                this.h.i = this.n;
            }
        }
        this.h.A.b();
    }

    private void l() {
        float cfr_renamed_0 = 1.0f;
        if (this.h.ac() instanceof bet) {
            bet bet2 = (bet)this.h.ac();
            cfr_renamed_0 = bet2.o();
        }
        this.y = this.x;
        this.x += (cfr_renamed_0 - this.x) * 0.5f;
        if (this.x > 1.5f) {
            this.x = 1.5f;
        }
        if (this.x < 0.1f) {
            this.x = 0.1f;
        }
    }

    private float a(float f2, boolean bl2) {
        afh afh2;
        if (this.W) {
            return 90.0f;
        }
        pk pk2 = this.h.ac();
        float cfr_renamed_0 = 70.0f;
        if (bl2) {
            cfr_renamed_0 = this.h.t.aI;
            cfr_renamed_0 *= this.y + (this.x - this.y) * f2;
        }
        if (pk2 instanceof pr && ((pr)pk2).bn() <= 0.0f) {
            float f3 = (float)((pr)pk2).ax + f2;
            cfr_renamed_0 /= (1.0f - 500.0f / (f3 + 500.0f)) * 2.0f + 1.0f;
        }
        if ((afh2 = auz.a(this.h.f, pk2, f2)).t() == arm.h) {
            cfr_renamed_0 = cfr_renamed_0 * 60.0f / 70.0f;
        }
        return cfr_renamed_0;
    }

    private void d(float f2) {
        if (this.h.ac() instanceof pr) {
            float cfr_renamed_2;
            pr pr2 = (pr)this.h.ac();
            float cfr_renamed_0 = (float)pr2.au - f2;
            if (pr2.bn() <= 0.0f) {
                cfr_renamed_2 = (float)pr2.ax + f2;
                bfl.b(40.0f - 8000.0f / (cfr_renamed_2 + 200.0f), 0.0f, 0.0f, 1.0f);
            }
            if (cfr_renamed_0 < 0.0f) {
                return;
            }
            cfr_renamed_0 /= (float)pr2.av;
            cfr_renamed_0 = ns.a(cfr_renamed_0 * cfr_renamed_0 * cfr_renamed_0 * cfr_renamed_0 * (float)Math.PI);
            cfr_renamed_2 = pr2.aw;
            bfl.b(-cfr_renamed_2, 0.0f, 1.0f, 0.0f);
            bfl.b(-cfr_renamed_0 * 14.0f, 0.0f, 0.0f, 1.0f);
            bfl.b(cfr_renamed_2, 0.0f, 1.0f, 0.0f);
        }
    }

    private void e(float f2) {
        if (!(this.h.ac() instanceof wn)) {
            return;
        }
        wn wn2 = (wn)this.h.ac();
        float cfr_renamed_0 = wn2.M - wn2.L;
        float cfr_renamed_2 = -(wn2.M + cfr_renamed_0 * f2);
        float cfr_renamed_4 = wn2.bn + (wn2.bo - wn2.bn) * f2;
        float cfr_renamed_5 = wn2.aE + (wn2.aF - wn2.aE) * f2;
        bfl.b(ns.a(cfr_renamed_2 * (float)Math.PI) * cfr_renamed_4 * 0.5f, -Math.abs(ns.b(cfr_renamed_2 * (float)Math.PI) * cfr_renamed_4), 0.0f);
        bfl.b(ns.a(cfr_renamed_2 * (float)Math.PI) * cfr_renamed_4 * 3.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(Math.abs(ns.b(cfr_renamed_2 * (float)Math.PI - 0.2f) * cfr_renamed_4) * 5.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(cfr_renamed_5, 1.0f, 0.0f, 0.0f);
    }

    private void f(float f22) {
        Object object;
        pk pk2 = this.h.ac();
        float cfr_renamed_0 = pk2.aS();
        double cfr_renamed_2 = pk2.p + (pk2.s - pk2.p) * (double)f22;
        double cfr_renamed_4 = pk2.q + (pk2.t - pk2.q) * (double)f22 + (double)cfr_renamed_0;
        double cfr_renamed_5 = pk2.r + (pk2.u - pk2.r) * (double)f22;
        if (pk2 instanceof pr && ((pr)pk2).bJ()) {
            cfr_renamed_0 = (float)((double)cfr_renamed_0 + 1.0);
            bfl.b(0.0f, 0.3f, 0.0f);
            if (!this.h.t.aH) {
                object = new cj(pk2);
                alz cfr_renamed_6 = this.h.f.p((cj)object);
                afh cfr_renamed_7 = cfr_renamed_6.c();
                if (cfr_renamed_7 == afi.C) {
                    int n2 = cfr_renamed_6.b(afg.O).b();
                    bfl.b((float)(n2 * 90), 0.0f, 1.0f, 0.0f);
                }
                bfl.b(pk2.A + (pk2.y - pk2.A) * f22 + 180.0f, 0.0f, -1.0f, 0.0f);
                bfl.b(pk2.B + (pk2.z - pk2.B) * f22, -1.0f, 0.0f, 0.0f);
            }
        } else if (this.h.t.aB > 0) {
            float f22;
            double cfr_renamed_8 = this.r + (this.q - this.r) * f22;
            if (this.h.t.aH) {
                bfl.b(0.0f, 0.0f, (float)(-cfr_renamed_8));
            } else {
                cfr_renamed_1 = pk2.y;
                cfr_renamed_1 = pk2.z;
                if (this.h.t.aB == 2) {
                    cfr_renamed_1 += 180.0f;
                }
                double d2 = (double)(-ns.a(cfr_renamed_1 / 180.0f * (float)Math.PI) * ns.b(cfr_renamed_1 / 180.0f * (float)Math.PI)) * cfr_renamed_8;
                cfr_renamed_1 = (double)(ns.b(cfr_renamed_1 / 180.0f * (float)Math.PI) * ns.b(cfr_renamed_1 / 180.0f * (float)Math.PI)) * cfr_renamed_8;
                cfr_renamed_1 = (double)(-ns.a(cfr_renamed_1 / 180.0f * (float)Math.PI)) * cfr_renamed_8;
                for (int i2 = 0; i2 < 8; ++i2) {
                    float f3 = (i2 & 1) * 2 - 1;
                    cfr_renamed_1 = (i2 >> 1 & 1) * 2 - 1;
                    cfr_renamed_1 = (i2 >> 2 & 1) * 2 - 1;
                    if ((cfr_renamed_1 = this.h.f.a(new aui(cfr_renamed_2 + (double)(f3 *= 0.1f), cfr_renamed_4 + (double)(cfr_renamed_1 *= 0.1f), cfr_renamed_5 + (double)(cfr_renamed_1 *= 0.1f)), new aui(cfr_renamed_2 - d2 + (double)f3 + (double)cfr_renamed_1, cfr_renamed_4 - cfr_renamed_1 + (double)cfr_renamed_1, cfr_renamed_5 - cfr_renamed_1 + (double)cfr_renamed_1))) == null || !((cfr_renamed_1 = cfr_renamed_1.c.f(new aui(cfr_renamed_2, cfr_renamed_4, cfr_renamed_5))) < cfr_renamed_8)) continue;
                    cfr_renamed_8 = cfr_renamed_1;
                }
                if (this.h.t.aB == 2) {
                    bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
                }
                bfl.b(pk2.z - cfr_renamed_1, 1.0f, 0.0f, 0.0f);
                bfl.b(pk2.y - cfr_renamed_1, 0.0f, 1.0f, 0.0f);
                bfl.b(0.0f, 0.0f, (float)(-cfr_renamed_8));
                bfl.b(cfr_renamed_1 - pk2.y, 0.0f, 1.0f, 0.0f);
                bfl.b(cfr_renamed_1 - pk2.z, 1.0f, 0.0f, 0.0f);
            }
        } else {
            bfl.b(0.0f, 0.0f, -0.1f);
        }
        if (!this.h.t.aH) {
            bfl.b(pk2.B + (pk2.z - pk2.B) * f22, 1.0f, 0.0f, 0.0f);
            if (pk2 instanceof tm) {
                object = (tm)pk2;
                bfl.b(((tm)object).aL + (((tm)object).aK - ((tm)object).aL) * f22 + 180.0f, 0.0f, 1.0f, 0.0f);
            } else {
                bfl.b(pk2.A + (pk2.y - pk2.A) * f22 + 180.0f, 0.0f, 1.0f, 0.0f);
            }
        }
        bfl.b(0.0f, -cfr_renamed_0, 0.0f);
        cfr_renamed_2 = pk2.p + (pk2.s - pk2.p) * (double)f22;
        cfr_renamed_4 = pk2.q + (pk2.t - pk2.q) * (double)f22 + (double)cfr_renamed_0;
        cfr_renamed_5 = pk2.r + (pk2.u - pk2.r) * (double)f22;
        this.B = this.h.g.a(cfr_renamed_2, cfr_renamed_4, cfr_renamed_5, f22);
    }

    private void a(float f2, int n2) {
        this.k = this.h.t.c * 16;
        bfl.n(5889);
        bfl.D();
        float f3 = 0.07f;
        if (this.h.t.e) {
            bfl.b((float)(-(n2 * 2 - 1)) * f3, 0.0f, 0.0f);
        }
        if (this.X != 1.0) {
            bfl.b((float)this.Y, (float)(-this.Z), 0.0f);
            bfl.a(this.X, this.X, 1.0);
        }
        Project.gluPerspective((float)this.a(f2, true), (float)((float)this.h.d / (float)this.h.e), (float)0.05f, (float)(this.k * ns.a));
        bfl.n(5888);
        bfl.D();
        if (this.h.t.e) {
            bfl.b((float)(n2 * 2 - 1) * 0.1f, 0.0f, 0.0f);
        }
        this.d(f2);
        if (this.h.t.d) {
            this.e(f2);
        }
        if ((cfr_renamed_1 = this.h.h.bI + (this.h.h.bH - this.h.h.bI) * f2) > 0.0f) {
            int n3 = 20;
            if (this.h.h.a(pe.k)) {
                n3 = 7;
            }
            float cfr_renamed_0 = 5.0f / (cfr_renamed_1 * cfr_renamed_1 + 5.0f) - cfr_renamed_1 * 0.04f;
            cfr_renamed_0 *= cfr_renamed_0;
            bfl.b(((float)this.m + f2) * (float)n3, 0.0f, 1.0f, 1.0f);
            bfl.a(1.0f / cfr_renamed_0, 1.0f, 1.0f);
            bfl.b(-((float)this.m + f2) * (float)n3, 0.0f, 1.0f, 1.0f);
        }
        this.f(f2);
        if (this.W) {
            switch (this.V) {
                case 0: {
                    bfl.b(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 1: {
                    bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 2: {
                    bfl.b(-90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 3: {
                    bfl.b(90.0f, 1.0f, 0.0f, 0.0f);
                    break;
                }
                case 4: {
                    bfl.b(-90.0f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
    }

    private void b(float f2, int n2) {
        if (this.W) {
            return;
        }
        bfl.n(5889);
        bfl.D();
        float f3 = 0.07f;
        if (this.h.t.e) {
            bfl.b((float)(-(n2 * 2 - 1)) * f3, 0.0f, 0.0f);
        }
        Project.gluPerspective((float)this.a(f2, false), (float)((float)this.h.d / (float)this.h.e), (float)0.05f, (float)(this.k * 2.0f));
        bfl.n(5888);
        bfl.D();
        if (this.h.t.e) {
            bfl.b((float)(n2 * 2 - 1) * 0.1f, 0.0f, 0.0f);
        }
        bfl.E();
        this.d(f2);
        if (this.h.t.d) {
            this.e(f2);
        }
        boolean bl2 = cfr_renamed_1 = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
        if (!(this.h.t.aB != 0 || cfr_renamed_1 || this.h.t.aA || this.h.c.a())) {
            this.i();
            this.c.a(f2);
            this.h();
        }
        bfl.F();
        if (this.h.t.aB == 0 && !cfr_renamed_1) {
            this.c.b(f2);
            this.d(f2);
        }
        if (this.h.t.d) {
            this.e(f2);
        }
    }

    public void h() {
        bfl.g(bqs.r);
        bfl.x();
        bfl.g(bqs.q);
    }

    public void i() {
        bfl.g(bqs.r);
        bfl.n(5890);
        bfl.D();
        float f2 = 0.00390625f;
        bfl.a(f2, f2, f2);
        bfl.b(8.0f, 8.0f, 8.0f);
        bfl.n(5888);
        this.h.P().a(this.I);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.w();
        bfl.g(bqs.q);
    }

    private void m() {
        this.L = (float)((double)this.L + (Math.random() - Math.random()) * Math.random() * Math.random());
        this.L = (float)((double)this.L * 0.9);
        this.K += (this.L - this.K) * 1.0f;
        this.J = true;
    }

    private void g(float f2) {
        if (!this.J) {
            return;
        }
        this.h.A.a("lightTex");
        bdb bdb2 = this.h.f;
        if (bdb2 == null) {
            return;
        }
        float cfr_renamed_0 = bdb2.b(1.0f);
        float cfr_renamed_2 = cfr_renamed_0 * 0.95f + 0.05f;
        for (int i2 = 0; i2 < 256; ++i2) {
            float f3 = bdb2.t.p()[i2 / 16] * cfr_renamed_2;
            cfr_renamed_1 = bdb2.t.p()[i2 % 16] * (this.K * 0.1f + 1.5f);
            if (bdb2.ac() > 0) {
                f3 = bdb2.t.p()[i2 / 16];
            }
            cfr_renamed_1 = f3 * (cfr_renamed_0 * 0.65f + 0.35f);
            cfr_renamed_1 = f3 * (cfr_renamed_0 * 0.65f + 0.35f);
            cfr_renamed_1 = f3;
            cfr_renamed_1 = cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 * ((cfr_renamed_1 * 0.6f + 0.4f) * 0.6f + 0.4f);
            cfr_renamed_1 = cfr_renamed_1 * (cfr_renamed_1 * cfr_renamed_1 * 0.6f + 0.4f);
            cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 * 0.96f + 0.03f;
            cfr_renamed_1 = cfr_renamed_1 * 0.96f + 0.03f;
            cfr_renamed_1 = cfr_renamed_1 * 0.96f + 0.03f;
            if (this.z > 0.0f) {
                cfr_renamed_1 = this.A + (this.z - this.A) * f2;
                cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * 0.7f * cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * 0.6f * cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * 0.6f * cfr_renamed_1;
            }
            if (bdb2.t.q() == 1) {
                cfr_renamed_1 = 0.22f + cfr_renamed_1 * 0.75f;
                cfr_renamed_1 = 0.28f + cfr_renamed_1 * 0.75f;
                cfr_renamed_1 = 0.25f + cfr_renamed_1 * 0.75f;
            }
            if (this.h.h.a(pe.r)) {
                cfr_renamed_1 = this.a(this.h.h, f2);
                cfr_renamed_1 = 1.0f / cfr_renamed_1;
                if (cfr_renamed_1 > 1.0f / cfr_renamed_1) {
                    cfr_renamed_1 = 1.0f / cfr_renamed_1;
                }
                if (cfr_renamed_1 > 1.0f / cfr_renamed_1) {
                    cfr_renamed_1 = 1.0f / cfr_renamed_1;
                }
                cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1;
            }
            if (cfr_renamed_1 > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            if (cfr_renamed_1 > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            if (cfr_renamed_1 > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            cfr_renamed_1 = this.h.t.aJ;
            cfr_renamed_1 = 1.0f - cfr_renamed_1;
            cfr_renamed_1 = 1.0f - cfr_renamed_1;
            cfr_renamed_1 = 1.0f - cfr_renamed_1;
            cfr_renamed_1 = 1.0f - cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1;
            cfr_renamed_1 = 1.0f - cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1;
            cfr_renamed_1 = 1.0f - cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1 * cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 * (1.0f - cfr_renamed_1) + cfr_renamed_1 * cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 * 0.96f + 0.03f;
            cfr_renamed_1 = cfr_renamed_1 * 0.96f + 0.03f;
            cfr_renamed_1 = cfr_renamed_1 * 0.96f + 0.03f;
            if (cfr_renamed_1 > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            if (cfr_renamed_1 > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            if (cfr_renamed_1 > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            if (cfr_renamed_1 < 0.0f) {
                cfr_renamed_1 = 0.0f;
            }
            if (cfr_renamed_1 < 0.0f) {
                cfr_renamed_1 = 0.0f;
            }
            if (cfr_renamed_1 < 0.0f) {
                cfr_renamed_1 = 0.0f;
            }
            int cfr_renamed_4 = 255;
            int cfr_renamed_5 = (int)(cfr_renamed_1 * 255.0f);
            int cfr_renamed_6 = (int)(cfr_renamed_1 * 255.0f);
            int cfr_renamed_7 = (int)(cfr_renamed_1 * 255.0f);
            this.H[i2] = cfr_renamed_4 << 24 | cfr_renamed_5 << 16 | cfr_renamed_6 << 8 | cfr_renamed_7;
        }
        this.G.d();
        this.J = false;
        this.h.A.b();
    }

    private float a(pr pr2, float f2) {
        int n2 = pr2.b(pe.r).b();
        if (n2 > 200) {
            return 1.0f;
        }
        return 0.7f + ns.a(((float)n2 - f2) * (float)Math.PI * 0.2f) * 0.3f;
    }

    public void a(float f2, long l2) {
        int cfr_renamed_0;
        boolean bl2 = Display.isActive();
        if (bl2 || !this.h.t.z || this.h.t.A && Mouse.isButtonDown((int)1)) {
            this.E = ave.J();
        } else if (ave.J() - this.E > 500L) {
            this.h.p();
        }
        this.h.A.a("mouse");
        if (bl2 && ave.a && this.h.w && !Mouse.isInsideWindow()) {
            Mouse.setGrabbed((boolean)false);
            Mouse.setCursorPosition((int)(Display.getWidth() / 2), (int)(Display.getHeight() / 2));
            Mouse.setGrabbed((boolean)true);
        }
        if (this.h.w && bl2) {
            this.h.u.c();
            float f3 = this.h.t.a * 0.6f + 0.2f;
            cfr_renamed_1 = f3 * f3 * f3 * 8.0f;
            cfr_renamed_1 = (float)this.h.u.a * cfr_renamed_1;
            cfr_renamed_1 = (float)this.h.u.b * cfr_renamed_1;
            cfr_renamed_0 = 1;
            if (this.h.t.b) {
                cfr_renamed_0 = -1;
            }
            if (this.h.t.aG) {
                this.s += cfr_renamed_1;
                this.t += cfr_renamed_1;
                cfr_renamed_1 = f2 - this.w;
                this.w = f2;
                cfr_renamed_1 = this.u * cfr_renamed_1;
                cfr_renamed_1 = this.v * cfr_renamed_1;
                this.h.h.c(cfr_renamed_1, cfr_renamed_1 * (float)cfr_renamed_0);
            } else {
                this.s = 0.0f;
                this.t = 0.0f;
                this.h.h.c(cfr_renamed_1, cfr_renamed_1 * (float)cfr_renamed_0);
            }
        }
        this.h.A.b();
        if (this.h.r) {
            return;
        }
        a = this.h.t.e;
        final avr avr2 = new avr(this.h);
        int cfr_renamed_2 = avr2.a();
        int cfr_renamed_4 = avr2.b();
        final int cfr_renamed_5 = Mouse.getX() * cfr_renamed_2 / this.h.d;
        cfr_renamed_0 = cfr_renamed_4 - Mouse.getY() * cfr_renamed_4 / this.h.e - 1;
        int cfr_renamed_6 = this.h.t.g;
        if (this.h.f != null) {
            this.h.A.a("level");
            int n2 = Math.min(ave.ai(), cfr_renamed_6);
            n2 = Math.max(n2, 60);
            long cfr_renamed_7 = System.nanoTime() - l2;
            long cfr_renamed_8 = Math.max((long)(1000000000 / n2 / 4) - cfr_renamed_7, 0L);
            this.b(f2, System.nanoTime() + cfr_renamed_8);
            if (bqs.O) {
                this.h.g.c();
                if (this.aa != null && this.ad) {
                    bfl.n(5890);
                    bfl.E();
                    bfl.D();
                    this.aa.a(f2);
                    bfl.F();
                }
                this.h.b().a(true);
            }
            this.F = System.nanoTime();
            this.h.A.c("gui");
            if (!this.h.t.aA || this.h.m != null) {
                bfl.a(516, 0.1f);
                this.h.q.a(f2);
            }
            this.h.A.b();
        } else {
            bfl.b(0, 0, this.h.d, this.h.e);
            bfl.n(5889);
            bfl.D();
            bfl.n(5888);
            bfl.D();
            this.j();
            this.F = System.nanoTime();
        }
        if (this.h.m != null) {
            bfl.m(256);
            try {
                this.h.m.a(cfr_renamed_5, cfr_renamed_0, f2);
            }
            catch (Throwable cfr_renamed_9) {
                b b2 = b.a(cfr_renamed_9, "Rendering screen");
                c cfr_renamed_10 = b2.a("Screen render details");
                cfr_renamed_10.a("Screen name", new Callable<String>(){

                    public String a() throws Exception {
                        return ((bfk)bfk.this).h.m.getClass().getCanonicalName();
                    }

                    @Override
                    public /* synthetic */ Object call() throws Exception {
                        return this.a();
                    }
                });
                cfr_renamed_10.a("Mouse location", new Callable<String>(){

                    public String a() throws Exception {
                        return String.format("Scaled: (%d, %d). Absolute: (%d, %d)", cfr_renamed_5, cfr_renamed_0, Mouse.getX(), Mouse.getY());
                    }

                    @Override
                    public /* synthetic */ Object call() throws Exception {
                        return this.a();
                    }
                });
                cfr_renamed_10.a("Screen size", new Callable<String>(){

                    public String a() throws Exception {
                        return String.format("Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d", avr2.a(), avr2.b(), ((bfk)bfk.this).h.d, ((bfk)bfk.this).h.e, avr2.e());
                    }

                    @Override
                    public /* synthetic */ Object call() throws Exception {
                        return this.a();
                    }
                });
                throw new e(b2);
            }
        }
    }

    public void b(float f2) {
        this.j();
        this.h.q.c(new avr(this.h));
    }

    private boolean n() {
        boolean cfr_renamed_2;
        if (!this.D) {
            return false;
        }
        pk pk2 = this.h.ac();
        boolean bl2 = cfr_renamed_2 = pk2 instanceof wn && !this.h.t.aA;
        if (cfr_renamed_2 && !((wn)pk2).bA.e) {
            zx zx2 = ((wn)pk2).bZ();
            if (this.h.s != null && this.h.s.a == auh.a.b) {
                cj cj2 = this.h.s.a();
                afh cfr_renamed_0 = this.h.f.p(cj2).c();
                cfr_renamed_2 = this.h.c.l() == adp.a.e ? cfr_renamed_0.z() && this.h.f.s(cj2) instanceof og : zx2 != null && (zx2.c(cfr_renamed_0) || zx2.d(cfr_renamed_0));
            }
        }
        return cfr_renamed_2;
    }

    private void h(float f2) {
        if (this.h.t.aC && !this.h.t.aA && !this.h.h.cq() && !this.h.t.w) {
            pk pk2 = this.h.ac();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            GL11.glLineWidth((float)1.0f);
            bfl.x();
            bfl.a(false);
            bfl.E();
            bfl.n(5888);
            bfl.D();
            this.f(f2);
            bfl.b(0.0f, pk2.aS(), 0.0f);
            bfr.a(new aug(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
            bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
            bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
            bfl.F();
            bfl.a(true);
            bfl.w();
            bfl.k();
        }
    }

    public void b(float f2, long l2) {
        this.g(f2);
        if (this.h.ac() == null) {
            this.h.a(this.h.h);
        }
        this.a(f2);
        bfl.j();
        bfl.d();
        bfl.a(516, 0.5f);
        this.h.A.a("center");
        if (this.h.t.e) {
            b = 0;
            bfl.a(false, true, true, false);
            this.a(0, f2, l2);
            b = 1;
            bfl.a(true, false, false, false);
            this.a(1, f2, l2);
            bfl.a(true, true, true, false);
        } else {
            this.a(2, f2, l2);
        }
        this.h.A.b();
    }

    private void a(int n2, float f2, long l2) {
        wn wn2;
        bfr bfr2 = this.h.g;
        bec cfr_renamed_0 = this.h.j;
        boolean cfr_renamed_2 = this.n();
        bfl.o();
        this.h.A.c("clear");
        bfl.b(0, 0, this.h.d, this.h.e);
        this.i(f2);
        bfl.m(16640);
        this.h.A.c("camera");
        this.a(f2, n2);
        auz.a(this.h.h, this.h.t.aB == 2);
        this.h.A.c("frustum");
        bib.a();
        this.h.A.c("culling");
        bic cfr_renamed_4 = new bic();
        pk cfr_renamed_5 = this.h.ac();
        double cfr_renamed_6 = cfr_renamed_5.P + (cfr_renamed_5.s - cfr_renamed_5.P) * (double)f2;
        double cfr_renamed_7 = cfr_renamed_5.Q + (cfr_renamed_5.t - cfr_renamed_5.Q) * (double)f2;
        double cfr_renamed_8 = cfr_renamed_5.R + (cfr_renamed_5.u - cfr_renamed_5.R) * (double)f2;
        cfr_renamed_4.a(cfr_renamed_6, cfr_renamed_7, cfr_renamed_8);
        if (this.h.t.c >= 4) {
            this.a(-1, f2);
            this.h.A.c("sky");
            bfl.n(5889);
            bfl.D();
            Project.gluPerspective((float)this.a(f2, true), (float)((float)this.h.d / (float)this.h.e), (float)0.05f, (float)(this.k * 2.0f));
            bfl.n(5888);
            bfr2.a(f2, n2);
            bfl.n(5889);
            bfl.D();
            Project.gluPerspective((float)this.a(f2, true), (float)((float)this.h.d / (float)this.h.e), (float)0.05f, (float)(this.k * ns.a));
            bfl.n(5888);
        }
        this.a(0, f2);
        bfl.j(7425);
        if (cfr_renamed_5.t + (double)cfr_renamed_5.aS() < 128.0) {
            this.a(bfr2, f2, n2);
        }
        this.h.A.c("prepareterrain");
        this.a(0, f2);
        this.h.P().a(bmh.g);
        avc.a();
        this.h.A.c("terrain_setup");
        bfr2.a(cfr_renamed_5, f2, cfr_renamed_4, this.ae++, this.h.h.v());
        if (n2 == 0 || n2 == 2) {
            this.h.A.c("updatechunks");
            this.h.g.a(l2);
        }
        this.h.A.c("terrain");
        bfl.n(5888);
        bfl.E();
        bfl.c();
        bfr2.a(adf.a, (double)f2, n2, cfr_renamed_5);
        bfl.d();
        bfr2.a(adf.b, (double)f2, n2, cfr_renamed_5);
        this.h.P().b(bmh.g).b(false, false);
        bfr2.a(adf.c, (double)f2, n2, cfr_renamed_5);
        this.h.P().b(bmh.g).a();
        bfl.j(7424);
        bfl.a(516, 0.1f);
        if (!this.W) {
            bfl.n(5888);
            bfl.F();
            bfl.E();
            avc.b();
            this.h.A.c("entities");
            bfr2.a(cfr_renamed_5, cfr_renamed_4, f2);
            avc.a();
            this.h();
            bfl.n(5888);
            bfl.F();
            bfl.E();
            if (this.h.s != null && cfr_renamed_5.a(arm.h) && cfr_renamed_2) {
                wn2 = (wn)cfr_renamed_5;
                bfl.c();
                this.h.A.c("outline");
                bfr2.a(wn2, this.h.s, 0, f2);
                bfl.d();
            }
        }
        bfl.n(5888);
        bfl.F();
        if (cfr_renamed_2 && this.h.s != null && !cfr_renamed_5.a(arm.h)) {
            wn2 = (wn)cfr_renamed_5;
            bfl.c();
            this.h.A.c("outline");
            bfr2.a(wn2, this.h.s, 0, f2);
            bfl.d();
        }
        this.h.A.c("destroyProgress");
        bfl.l();
        bfl.a(770, 1, 1, 0);
        this.h.P().b(bmh.g).b(false, false);
        bfr2.a(bfx.a(), bfx.a().c(), cfr_renamed_5, f2);
        this.h.P().b(bmh.g).a();
        bfl.k();
        if (!this.W) {
            this.i();
            this.h.A.c("litParticles");
            cfr_renamed_0.b(cfr_renamed_5, f2);
            avc.a();
            this.a(0, f2);
            this.h.A.c("particles");
            cfr_renamed_0.a(cfr_renamed_5, f2);
            this.h();
        }
        bfl.a(false);
        bfl.o();
        this.h.A.c("weather");
        this.c(f2);
        bfl.a(true);
        bfr2.a(cfr_renamed_5, f2);
        bfl.k();
        bfl.o();
        bfl.a(770, 771, 1, 0);
        bfl.a(516, 0.1f);
        this.a(0, f2);
        bfl.l();
        bfl.a(false);
        this.h.P().a(bmh.g);
        bfl.j(7425);
        this.h.A.c("translucent");
        bfr2.a(adf.d, (double)f2, n2, cfr_renamed_5);
        bfl.j(7424);
        bfl.a(true);
        bfl.o();
        bfl.k();
        bfl.n();
        if (cfr_renamed_5.t + (double)cfr_renamed_5.aS() >= 128.0) {
            this.h.A.c("aboveClouds");
            this.a(bfr2, f2, n2);
        }
        this.h.A.c("hand");
        if (this.C) {
            bfl.m(256);
            this.b(f2, n2);
            this.h(f2);
        }
    }

    private void a(bfr bfr2, float f2, int n2) {
        if (this.h.t.e() != 0) {
            this.h.A.c("clouds");
            bfl.n(5889);
            bfl.D();
            Project.gluPerspective((float)this.a(f2, true), (float)((float)this.h.d / (float)this.h.e), (float)0.05f, (float)(this.k * 4.0f));
            bfl.n(5888);
            bfl.E();
            this.a(0, f2);
            bfr2.b(f2, n2);
            bfl.n();
            bfl.F();
            bfl.n(5889);
            bfl.D();
            Project.gluPerspective((float)this.a(f2, true), (float)((float)this.h.d / (float)this.h.e), (float)0.05f, (float)(this.k * ns.a));
            bfl.n(5888);
        }
    }

    private void o() {
        float f2 = this.h.f.j(1.0f);
        if (!this.h.t.i) {
            f2 /= 2.0f;
        }
        if (f2 == 0.0f) {
            return;
        }
        this.j.setSeed((long)this.m * 312987231L);
        pk cfr_renamed_0 = this.h.ac();
        bdb cfr_renamed_2 = this.h.f;
        cj cfr_renamed_4 = new cj(cfr_renamed_0);
        int cfr_renamed_5 = 10;
        double cfr_renamed_6 = 0.0;
        double cfr_renamed_7 = 0.0;
        double cfr_renamed_8 = 0.0;
        int cfr_renamed_9 = 0;
        int cfr_renamed_10 = (int)(100.0f * f2 * f2);
        if (this.h.t.aM == 1) {
            cfr_renamed_10 >>= 1;
        } else if (this.h.t.aM == 2) {
            cfr_renamed_10 = 0;
        }
        for (int i2 = 0; i2 < cfr_renamed_10; ++i2) {
            cj cj2 = cfr_renamed_2.q(cfr_renamed_4.a(this.j.nextInt(cfr_renamed_5) - this.j.nextInt(cfr_renamed_5), 0, this.j.nextInt(cfr_renamed_5) - this.j.nextInt(cfr_renamed_5)));
            ady cfr_renamed_11 = cfr_renamed_2.b(cj2);
            cfr_renamed_1 = cj2.b();
            afh cfr_renamed_12 = cfr_renamed_2.p(cfr_renamed_1).c();
            if (cj2.o() > cfr_renamed_4.o() + cfr_renamed_5 || cj2.o() < cfr_renamed_4.o() - cfr_renamed_5 || !cfr_renamed_11.e() || !(cfr_renamed_11.a(cj2) >= 0.15f)) continue;
            double cfr_renamed_3 = this.j.nextDouble();
            double cfr_renamed_13 = this.j.nextDouble();
            if (cfr_renamed_12.t() == arm.i) {
                this.h.f.a(cy.l, (double)cj2.n() + cfr_renamed_3, (double)((float)cj2.o() + 0.1f) - cfr_renamed_12.D(), (double)cj2.p() + cfr_renamed_13, 0.0, 0.0, 0.0, new int[0]);
                continue;
            }
            if (cfr_renamed_12.t() == arm.a) continue;
            cfr_renamed_12.a((adq)cfr_renamed_2, cfr_renamed_1);
            if (this.j.nextInt(++cfr_renamed_9) == 0) {
                cfr_renamed_6 = (double)cfr_renamed_1.n() + cfr_renamed_3;
                cfr_renamed_7 = (double)((float)cfr_renamed_1.o() + 0.1f) + cfr_renamed_12.E() - 1.0;
                cfr_renamed_8 = (double)cfr_renamed_1.p() + cfr_renamed_13;
            }
            this.h.f.a(cy.N, (double)cfr_renamed_1.n() + cfr_renamed_3, (double)((float)cfr_renamed_1.o() + 0.1f) + cfr_renamed_12.E(), (double)cfr_renamed_1.p() + cfr_renamed_13, 0.0, 0.0, 0.0, new int[0]);
        }
        if (cfr_renamed_9 > 0 && this.j.nextInt(3) < this.M++) {
            this.M = 0;
            if (cfr_renamed_7 > (double)(cfr_renamed_4.o() + 1) && cfr_renamed_2.q(cfr_renamed_4).o() > ns.d((float)cfr_renamed_4.o())) {
                this.h.f.a(cfr_renamed_6, cfr_renamed_7, cfr_renamed_8, "ambient.weather.rain", 0.1f, 0.5f, false);
            } else {
                this.h.f.a(cfr_renamed_6, cfr_renamed_7, cfr_renamed_8, "ambient.weather.rain", 0.2f, 1.0f, false);
            }
        }
    }

    protected void c(float f2) {
        cfr_renamed_1 = this.h.f.j(f2);
        if (cfr_renamed_1 <= 0.0f) {
            return;
        }
        this.i();
        pk pk2 = this.h.ac();
        bdb cfr_renamed_0 = this.h.f;
        int cfr_renamed_2 = ns.c(pk2.s);
        int cfr_renamed_4 = ns.c(pk2.t);
        int cfr_renamed_5 = ns.c(pk2.u);
        bfx cfr_renamed_6 = bfx.a();
        bfd cfr_renamed_7 = cfr_renamed_6.c();
        bfl.p();
        GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.a(516, 0.1f);
        double cfr_renamed_8 = pk2.P + (pk2.s - pk2.P) * (double)f2;
        double cfr_renamed_9 = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        double cfr_renamed_10 = pk2.R + (pk2.u - pk2.R) * (double)f2;
        int cfr_renamed_11 = ns.c(cfr_renamed_9);
        int cfr_renamed_12 = 5;
        if (this.h.t.i) {
            cfr_renamed_12 = 10;
        }
        int cfr_renamed_3 = -1;
        float cfr_renamed_13 = (float)this.m + f2;
        cfr_renamed_7.c(-cfr_renamed_8, -cfr_renamed_9, -cfr_renamed_10);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        cj.a cfr_renamed_14 = new cj.a();
        for (int i2 = cfr_renamed_5 - cfr_renamed_12; i2 <= cfr_renamed_5 + cfr_renamed_12; ++i2) {
            for (n2 = cfr_renamed_2 - cfr_renamed_12; n2 <= cfr_renamed_2 + cfr_renamed_12; ++n2) {
                int n2;
                cfr_renamed_1 = (i2 - cfr_renamed_5 + 16) * 32 + (n2 - cfr_renamed_2 + 16);
                double d2 = (double)this.N[cfr_renamed_1] * 0.5;
                cfr_renamed_1 = (double)this.O[cfr_renamed_1] * 0.5;
                cfr_renamed_14.c(n2, 0, i2);
                ady cfr_renamed_15 = cfr_renamed_0.b(cfr_renamed_14);
                if (!cfr_renamed_15.e() && !cfr_renamed_15.d()) continue;
                int cfr_renamed_21 = cfr_renamed_0.q(cfr_renamed_14).o();
                int cfr_renamed_22 = cfr_renamed_4 - cfr_renamed_12;
                int cfr_renamed_23 = cfr_renamed_4 + cfr_renamed_12;
                if (cfr_renamed_22 < cfr_renamed_21) {
                    cfr_renamed_22 = cfr_renamed_21;
                }
                if (cfr_renamed_23 < cfr_renamed_21) {
                    cfr_renamed_23 = cfr_renamed_21;
                }
                if ((n3 = cfr_renamed_21) < cfr_renamed_11) {
                    int n3 = cfr_renamed_11;
                }
                if (cfr_renamed_22 == cfr_renamed_23) continue;
                this.j.setSeed(n2 * n2 * 3121 + n2 * 45238971 ^ i2 * i2 * 418711 + i2 * 13761);
                cfr_renamed_14.c(n2, cfr_renamed_22, i2);
                float cfr_renamed_24 = cfr_renamed_15.a(cfr_renamed_14);
                if (cfr_renamed_0.v().a(cfr_renamed_24, cfr_renamed_21) >= 0.15f) {
                    if (cfr_renamed_3 != 0) {
                        if (cfr_renamed_3 >= 0) {
                            cfr_renamed_6.b();
                        }
                        cfr_renamed_3 = 0;
                        this.h.P().a(f);
                        cfr_renamed_7.a(7, bms.d);
                    }
                    double d3 = ((double)(this.m + n2 * n2 * 3121 + n2 * 45238971 + i2 * i2 * 418711 + i2 * 13761 & 0x1F) + (double)f2) / 32.0 * (3.0 + this.j.nextDouble());
                    cfr_renamed_1 = (double)((float)n2 + 0.5f) - pk2.s;
                    cfr_renamed_1 = (double)((float)i2 + 0.5f) - pk2.u;
                    float cfr_renamed_25 = ns.a(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1) / (float)cfr_renamed_12;
                    float cfr_renamed_17 = ((1.0f - cfr_renamed_25 * cfr_renamed_25) * 0.5f + 0.5f) * cfr_renamed_1;
                    cfr_renamed_14.c(n2, n3, i2);
                    int cfr_renamed_26 = cfr_renamed_0.b((cj)cfr_renamed_14, 0);
                    int cfr_renamed_27 = cfr_renamed_26 >> 16 & 0xFFFF;
                    int cfr_renamed_28 = cfr_renamed_26 & 0xFFFF;
                    cfr_renamed_7.b((double)n2 - d2 + 0.5, (double)cfr_renamed_22, (double)i2 - cfr_renamed_1 + 0.5).a(0.0, (double)cfr_renamed_22 * 0.25 + d3).a(1.0f, 1.0f, 1.0f, cfr_renamed_17).a(cfr_renamed_27, cfr_renamed_28).d();
                    cfr_renamed_7.b((double)n2 + d2 + 0.5, (double)cfr_renamed_22, (double)i2 + cfr_renamed_1 + 0.5).a(1.0, (double)cfr_renamed_22 * 0.25 + d3).a(1.0f, 1.0f, 1.0f, cfr_renamed_17).a(cfr_renamed_27, cfr_renamed_28).d();
                    cfr_renamed_7.b((double)n2 + d2 + 0.5, (double)cfr_renamed_23, (double)i2 + cfr_renamed_1 + 0.5).a(1.0, (double)cfr_renamed_23 * 0.25 + d3).a(1.0f, 1.0f, 1.0f, cfr_renamed_17).a(cfr_renamed_27, cfr_renamed_28).d();
                    cfr_renamed_7.b((double)n2 - d2 + 0.5, (double)cfr_renamed_23, (double)i2 - cfr_renamed_1 + 0.5).a(0.0, (double)cfr_renamed_23 * 0.25 + d3).a(1.0f, 1.0f, 1.0f, cfr_renamed_17).a(cfr_renamed_27, cfr_renamed_28).d();
                    continue;
                }
                if (cfr_renamed_3 != 1) {
                    if (cfr_renamed_3 >= 0) {
                        cfr_renamed_6.b();
                    }
                    cfr_renamed_3 = 1;
                    this.h.P().a(g);
                    cfr_renamed_7.a(7, bms.d);
                }
                d3 = ((float)(this.m & 0x1FF) + f2) / 512.0f;
                cfr_renamed_1 = this.j.nextDouble() + (double)cfr_renamed_13 * 0.01 * (double)((float)this.j.nextGaussian());
                cfr_renamed_1 = this.j.nextDouble() + (double)(cfr_renamed_13 * (float)this.j.nextGaussian()) * 0.001;
                cfr_renamed_1 = (double)((float)n2 + 0.5f) - pk2.s;
                cfr_renamed_1 = (double)((float)i2 + 0.5f) - pk2.u;
                float f3 = ns.a(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1) / (float)cfr_renamed_12;
                cfr_renamed_1 = ((1.0f - f3 * f3) * 0.3f + 0.5f) * cfr_renamed_1;
                cfr_renamed_14.c(n2, n3, i2);
                int cfr_renamed_29 = (cfr_renamed_0.b((cj)cfr_renamed_14, 0) * 3 + 0xF000F0) / 4;
                int cfr_renamed_30 = cfr_renamed_29 >> 16 & 0xFFFF;
                int cfr_renamed_31 = cfr_renamed_29 & 0xFFFF;
                cfr_renamed_7.b((double)n2 - d2 + 0.5, (double)cfr_renamed_22, (double)i2 - cfr_renamed_1 + 0.5).a(0.0 + cfr_renamed_1, (double)cfr_renamed_22 * 0.25 + d3 + cfr_renamed_1).a(1.0f, 1.0f, 1.0f, cfr_renamed_1).a(cfr_renamed_30, cfr_renamed_31).d();
                cfr_renamed_7.b((double)n2 + d2 + 0.5, (double)cfr_renamed_22, (double)i2 + cfr_renamed_1 + 0.5).a(1.0 + cfr_renamed_1, (double)cfr_renamed_22 * 0.25 + d3 + cfr_renamed_1).a(1.0f, 1.0f, 1.0f, cfr_renamed_1).a(cfr_renamed_30, cfr_renamed_31).d();
                cfr_renamed_7.b((double)n2 + d2 + 0.5, (double)cfr_renamed_23, (double)i2 + cfr_renamed_1 + 0.5).a(1.0 + cfr_renamed_1, (double)cfr_renamed_23 * 0.25 + d3 + cfr_renamed_1).a(1.0f, 1.0f, 1.0f, cfr_renamed_1).a(cfr_renamed_30, cfr_renamed_31).d();
                cfr_renamed_7.b((double)n2 - d2 + 0.5, (double)cfr_renamed_23, (double)i2 - cfr_renamed_1 + 0.5).a(0.0 + cfr_renamed_1, (double)cfr_renamed_23 * 0.25 + d3 + cfr_renamed_1).a(1.0f, 1.0f, 1.0f, cfr_renamed_1).a(cfr_renamed_30, cfr_renamed_31).d();
            }
        }
        if (cfr_renamed_3 >= 0) {
            cfr_renamed_6.b();
        }
        cfr_renamed_7.c(0.0, 0.0, 0.0);
        bfl.o();
        bfl.k();
        bfl.a(516, 0.1f);
        this.h();
    }

    public void j() {
        avr avr2 = new avr(this.h);
        bfl.m(256);
        bfl.n(5889);
        bfl.D();
        bfl.a(0.0, avr2.c(), avr2.d(), 0.0, 1000.0, 3000.0);
        bfl.n(5888);
        bfl.D();
        bfl.b(0.0f, 0.0f, -2000.0f);
    }

    private void i(float f22) {
        float f22;
        float cfr_renamed_10;
        Object cfr_renamed_9;
        bdb bdb2 = this.h.f;
        pk cfr_renamed_0 = this.h.ac();
        float cfr_renamed_2 = 0.25f + 0.75f * (float)this.h.t.c / 32.0f;
        cfr_renamed_2 = 1.0f - (float)Math.pow(cfr_renamed_2, 0.25);
        aui cfr_renamed_4 = bdb2.a(this.h.ac(), f22);
        float cfr_renamed_5 = (float)cfr_renamed_4.a;
        float cfr_renamed_6 = (float)cfr_renamed_4.b;
        float cfr_renamed_7 = (float)cfr_renamed_4.c;
        aui cfr_renamed_8 = bdb2.f(f22);
        this.Q = (float)cfr_renamed_8.a;
        this.R = (float)cfr_renamed_8.b;
        this.S = (float)cfr_renamed_8.c;
        if (this.h.t.c >= 4) {
            double d2 = -1.0;
            cfr_renamed_9 = ns.a(bdb2.d(f22)) > 0.0f ? new aui(d2, 0.0, 0.0) : new aui(1.0, 0.0, 0.0);
            cfr_renamed_10 = (float)cfr_renamed_0.d(f22).b((aui)cfr_renamed_9);
            if (cfr_renamed_10 < 0.0f) {
                cfr_renamed_10 = 0.0f;
            }
            if (cfr_renamed_10 > 0.0f && (cfr_renamed_1 = bdb2.t.a(bdb2.c(f22), f22)) != null) {
                this.Q = this.Q * (1.0f - (cfr_renamed_10 *= cfr_renamed_1[3])) + cfr_renamed_1[0] * cfr_renamed_10;
                this.R = this.R * (1.0f - cfr_renamed_10) + cfr_renamed_1[1] * cfr_renamed_10;
                this.S = this.S * (1.0f - cfr_renamed_10) + cfr_renamed_1[2] * cfr_renamed_10;
            }
        }
        this.Q += (cfr_renamed_5 - this.Q) * cfr_renamed_2;
        this.R += (cfr_renamed_6 - this.R) * cfr_renamed_2;
        this.S += (cfr_renamed_7 - this.S) * cfr_renamed_2;
        float f3 = bdb2.j(f22);
        if (f3 > 0.0f) {
            cfr_renamed_1 = 1.0f - f3 * 0.5f;
            cfr_renamed_1 = 1.0f - f3 * 0.4f;
            this.Q *= cfr_renamed_1;
            this.R *= cfr_renamed_1;
            this.S *= cfr_renamed_1;
        }
        if ((cfr_renamed_1 = bdb2.h(f22)) > 0.0f) {
            cfr_renamed_1 = 1.0f - cfr_renamed_1 * 0.5f;
            this.Q *= cfr_renamed_1;
            this.R *= cfr_renamed_1;
            this.S *= cfr_renamed_1;
        }
        cfr_renamed_9 = auz.a(this.h.f, cfr_renamed_0, f22);
        if (this.B) {
            aui aui2 = bdb2.e(f22);
            this.Q = (float)aui2.a;
            this.R = (float)aui2.b;
            this.S = (float)aui2.c;
        } else if (((afh)cfr_renamed_9).t() == arm.h) {
            cfr_renamed_10 = (float)ack.a(cfr_renamed_0) * 0.2f;
            if (cfr_renamed_0 instanceof pr && ((pr)cfr_renamed_0).a(pe.o)) {
                cfr_renamed_10 = cfr_renamed_10 * 0.3f + 0.6f;
            }
            this.Q = 0.02f + cfr_renamed_10;
            this.R = 0.02f + cfr_renamed_10;
            this.S = 0.2f + cfr_renamed_10;
        } else if (((afh)cfr_renamed_9).t() == arm.i) {
            this.Q = 0.6f;
            this.R = 0.1f;
            this.S = 0.0f;
        }
        cfr_renamed_1 = this.T + (this.U - this.T) * f22;
        this.Q *= cfr_renamed_1;
        this.R *= cfr_renamed_1;
        this.S *= cfr_renamed_1;
        double cfr_renamed_11 = (cfr_renamed_0.Q + (cfr_renamed_0.t - cfr_renamed_0.Q) * (double)f22) * bdb2.t.j();
        if (cfr_renamed_0 instanceof pr && ((pr)cfr_renamed_0).a(pe.q)) {
            int n2 = ((pr)cfr_renamed_0).b(pe.q).b();
            cfr_renamed_11 = n2 < 20 ? (cfr_renamed_11 *= (double)(1.0f - (float)n2 / 20.0f)) : 0.0;
        }
        if (cfr_renamed_11 < 1.0) {
            if (cfr_renamed_11 < 0.0) {
                cfr_renamed_11 = 0.0;
            }
            cfr_renamed_11 *= cfr_renamed_11;
            this.Q = (float)((double)this.Q * cfr_renamed_11);
            this.R = (float)((double)this.R * cfr_renamed_11);
            this.S = (float)((double)this.S * cfr_renamed_11);
        }
        if (this.z > 0.0f) {
            cfr_renamed_1 = this.A + (this.z - this.A) * f22;
            this.Q = this.Q * (1.0f - cfr_renamed_1) + this.Q * 0.7f * cfr_renamed_1;
            this.R = this.R * (1.0f - cfr_renamed_1) + this.R * 0.6f * cfr_renamed_1;
            this.S = this.S * (1.0f - cfr_renamed_1) + this.S * 0.6f * cfr_renamed_1;
        }
        if (cfr_renamed_0 instanceof pr && ((pr)cfr_renamed_0).a(pe.r)) {
            cfr_renamed_1 = this.a((pr)cfr_renamed_0, f22);
            cfr_renamed_1 = 1.0f / this.Q;
            if (cfr_renamed_1 > 1.0f / this.R) {
                cfr_renamed_1 = 1.0f / this.R;
            }
            if (cfr_renamed_1 > 1.0f / this.S) {
                cfr_renamed_1 = 1.0f / this.S;
            }
            this.Q = this.Q * (1.0f - cfr_renamed_1) + this.Q * cfr_renamed_1 * cfr_renamed_1;
            this.R = this.R * (1.0f - cfr_renamed_1) + this.R * cfr_renamed_1 * cfr_renamed_1;
            this.S = this.S * (1.0f - cfr_renamed_1) + this.S * cfr_renamed_1 * cfr_renamed_1;
        }
        if (this.h.t.e) {
            float f4 = (this.Q * 30.0f + this.R * 59.0f + this.S * 11.0f) / 100.0f;
            cfr_renamed_1 = (this.Q * 30.0f + this.R * 70.0f) / 100.0f;
            cfr_renamed_1 = (this.Q * 30.0f + this.S * 70.0f) / 100.0f;
            this.Q = f4;
            this.R = cfr_renamed_1;
            this.S = cfr_renamed_1;
        }
        bfl.a(this.Q, this.R, this.S, 0.0f);
    }

    private void a(int n2, float f2) {
        pk pk2 = this.h.ac();
        boolean cfr_renamed_0 = false;
        if (pk2 instanceof wn) {
            cfr_renamed_0 = ((wn)pk2).bA.d;
        }
        GL11.glFog((int)2918, (FloatBuffer)this.a(this.Q, this.R, this.S, 1.0f));
        GL11.glNormal3f((float)0.0f, (float)-1.0f, (float)0.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        afh cfr_renamed_2 = auz.a(this.h.f, pk2, f2);
        if (pk2 instanceof pr && ((pr)pk2).a(pe.q)) {
            float f3 = 5.0f;
            int cfr_renamed_4 = ((pr)pk2).b(pe.q).b();
            if (cfr_renamed_4 < 20) {
                f3 = 5.0f + (this.k - 5.0f) * (1.0f - (float)cfr_renamed_4 / 20.0f);
            }
            bfl.d(9729);
            if (n2 == -1) {
                bfl.b(0.0f);
                bfl.c(f3 * 0.8f);
            } else {
                bfl.b(f3 * 0.25f);
                bfl.c(f3);
            }
            if (GLContext.getCapabilities().GL_NV_fog_distance) {
                GL11.glFogi((int)34138, (int)34139);
            }
        } else if (this.B) {
            bfl.d(2048);
            bfl.a(0.1f);
        } else if (cfr_renamed_2.t() == arm.h) {
            bfl.d(2048);
            if (pk2 instanceof pr && ((pr)pk2).a(pe.o)) {
                bfl.a(0.01f);
            } else {
                bfl.a(0.1f - (float)ack.a(pk2) * 0.03f);
            }
        } else if (cfr_renamed_2.t() == arm.i) {
            bfl.d(2048);
            bfl.a(2.0f);
        } else {
            cfr_renamed_1 = this.k;
            bfl.d(9729);
            if (n2 == -1) {
                bfl.b(0.0f);
                bfl.c(cfr_renamed_1);
            } else {
                bfl.b(cfr_renamed_1 * 0.75f);
                bfl.c(cfr_renamed_1);
            }
            if (GLContext.getCapabilities().GL_NV_fog_distance) {
                GL11.glFogi((int)34138, (int)34139);
            }
            if (this.h.f.t.b((int)pk2.s, (int)pk2.u)) {
                bfl.b(cfr_renamed_1 * 0.05f);
                bfl.c(Math.min(cfr_renamed_1, 192.0f) * 0.5f);
            }
        }
        bfl.g();
        bfl.m();
        bfl.a(1028, 4608);
    }

    private FloatBuffer a(float f2, float f3, float f4, float f5) {
        this.P.clear();
        this.P.put(f2).put(f3).put(f4).put(f5);
        this.P.flip();
        return this.P;
    }

    public avq k() {
        return this.l;
    }

    static {
        ab = new jy[]{new jy("shaders/post/notch.json"), new jy("shaders/post/fxaa.json"), new jy("shaders/post/art.json"), new jy("shaders/post/bumpy.json"), new jy("shaders/post/blobs2.json"), new jy("shaders/post/pencil.json"), new jy("shaders/post/color_convolve.json"), new jy("shaders/post/deconverge.json"), new jy("shaders/post/flip.json"), new jy("shaders/post/invert.json"), new jy("shaders/post/ntsc.json"), new jy("shaders/post/outline.json"), new jy("shaders/post/phosphor.json"), new jy("shaders/post/scan_pincushion.json"), new jy("shaders/post/sobel.json"), new jy("shaders/post/bits.json"), new jy("shaders/post/desaturate.json"), new jy("shaders/post/green.json"), new jy("shaders/post/blur.json"), new jy("shaders/post/wobble.json"), new jy("shaders/post/blobs.json"), new jy("shaders/post/antialias.json"), new jy("shaders/post/creeper.json"), new jy("shaders/post/spider.json")};
        d = ab.length;
    }
}

