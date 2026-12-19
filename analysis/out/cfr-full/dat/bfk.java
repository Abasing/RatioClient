/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ack
 *  adf
 *  adp$a
 *  adq
 *  ady
 *  afg
 *  afi
 *  alz
 *  amo
 *  ann
 *  ano
 *  anp
 *  arm
 *  auh
 *  auh$a
 *  avc
 *  avd
 *  bia
 *  bic
 *  blu
 *  bms
 *  bnj
 *  c
 *  cj
 *  cj$a
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.gson.JsonSyntaxException
 *  cy
 *  e
 *  jy
 *  ns
 *  nv
 *  og
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.util.glu.Project
 *  pe
 *  po
 *  tm
 *  uo
 *  vn
 *  wc
 */
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import net.badlion.a.Mb;
import net.badlion.a.Ny;
import net.badlion.a.R;
import net.badlion.a.VQ;
import net.badlion.a.Wr;
import net.badlion.a.aCN;
import net.badlion.a.aPS;
import net.badlion.a.aQl;
import net.badlion.a.aaV;
import net.badlion.a.aar;
import net.badlion.a.abS;
import net.badlion.a.abU;
import net.badlion.a.afR;
import net.badlion.a.ahU;
import net.badlion.a.ais;
import net.badlion.a.amV;
import net.badlion.a.bF;
import net.badlion.a.db;
import net.badlion.a.fB;
import net.badlion.a.fD;
import net.badlion.a.fY;
import net.badlion.a.fZ;
import net.badlion.a.fg;
import net.badlion.a.ga;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.aK;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3f;
import org.joml.Vector3fc;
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
    public nv o = new nv();
    public nv p = new nv();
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
    public final blz G;
    private final int[] H;
    private final jy I;
    public boolean J;
    private float K;
    private float L;
    private int M;
    private float[] N = new float[1024];
    private float[] O = new float[1024];
    private FloatBuffer P = avd.h((int)16);
    public float Q;
    public float R;
    public float S;
    private float T;
    private float U;
    private int V = 0;
    private boolean W = false;
    private double X = 1.0;
    private double Y;
    private double Z;
    public blr aa;
    private static final jy[] ab;
    public static final int d;
    public int ac = d;
    private boolean ad = false;
    private int ae = 0;
    private static final ann WORLD_PROVIDER_HELL;
    private static final ano WORLD_PROVIDER_OVERWORLD;
    private static final anp WORLD_PROVIDER_END;
    public boolean fogNormal = false;
    private boolean lightmapSet;
    public bia capturedFrustum;
    public boolean lightmap;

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
            for (int i3 = 0; i3 < 32; ++i3) {
                float f2 = i3 - 16;
                float f3 = i2 - 16;
                float f4 = ns.c((float)(f2 * f2 + f3 * f3));
                this.N[i2 << 5 | i3] = -f3 / f4;
                this.O[i2 << 5 | i3] = f2 / f4;
            }
        }
        Arrays.fill(this.G.e(), 0, 256, -1);
        this.G.d();
        aF.cGc = this.G.a;
        aF.cFZ = new Vector3f(0.2f, 1.0f, -0.7f);
        aF.cGa = new Vector3f(-0.2f, 1.0f, 0.7f);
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
        if (bqs.O) {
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
    }

    public void d() {
        if (bqs.O && this.h.ac() instanceof wn) {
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
    }

    public void a(jy jy2) {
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
        float f3;
        if (bqs.O && blu.b() == null) {
            blu.a();
        }
        this.l();
        this.m();
        this.T = this.U;
        this.r = this.q;
        if (this.h.t.aG) {
            f3 = this.h.t.a * 0.6f + 0.2f;
            f2 = f3 * f3 * f3 * 8.0f;
            this.u = this.o.a(this.s, 0.05f * f2);
            this.v = this.p.a(this.t, 0.05f * f2);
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
        f3 = this.h.f.o(new cj(this.h.ac()));
        f2 = (float)this.h.t.c / 32.0f;
        float f4 = f3 * (1.0f - f2) + f2;
        this.U += (f4 - this.U) * 0.1f;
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
        if (bqs.O) {
            if (this.aa != null) {
                this.aa.a(n2, n3);
            }
            this.h.g.a(n2, n3);
        }
    }

    public void a(float f2) {
        pk pk2 = this.h.ac();
        if (pk2 != null && this.h.f != null) {
            this.h.A.a("pick");
            this.h.i = null;
            double d2 = this.h.c.d();
            this.h.s = pk2.a(d2, f2);
            double d3 = d2;
            aui aui2 = pk2.e(f2);
            boolean bl2 = false;
            int n2 = 3;
            if (this.h.c.i()) {
                d2 = 6.0;
                d3 = 6.0;
            } else if (d2 > 3.0) {
                bl2 = true;
            }
            if (this.h.s != null) {
                d3 = this.h.s.c.f(aui2);
            }
            aui aui3 = pk2.d(f2);
            aui aui4 = aui2.b(aui3.a * d2, aui3.b * d2, aui3.c * d2);
            this.n = null;
            aui aui5 = null;
            float f3 = 1.0f;
            List<pk> list = this.h.f.a(pk2, pk2.aR().a(aui3.a * d2, aui3.b * d2, aui3.c * d2).b(f3, f3, f3), (Predicate<? super pk>)Predicates.and((Predicate)po.d, (Predicate)new Predicate<pk>(){

                public boolean a(pk pk2) {
                    return pk2.ad();
                }

                public /* synthetic */ boolean apply(Object object) {
                    return this.a((pk)object);
                }
            }));
            double d4 = d3;
            net.badlion.a.R.removeEntities(list);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                double d5;
                pk pk3 = list.get(i2);
                float f4 = pk3.ao();
                aug aug2 = pk3.aR().b(f4, f4, f4);
                auh auh2 = aug2.a(aui2, aui4);
                if (aug2.a(aui2)) {
                    if (!(d4 >= 0.0)) continue;
                    this.n = pk3;
                    aui5 = auh2 == null ? aui2 : auh2.c;
                    d4 = 0.0;
                    continue;
                }
                if (auh2 == null || !((d5 = aui2.f(auh2.c)) < d4) && d4 != 0.0) continue;
                if (pk3 == pk2.m) {
                    if (d4 != 0.0) continue;
                    this.n = pk3;
                    aui5 = auh2.c;
                    continue;
                }
                this.n = pk3;
                aui5 = auh2.c;
                d4 = d5;
            }
            if (this.n != null && bl2 && aui2.f(aui5) > 3.0) {
                this.n = null;
                this.h.s = new auh(auh.a.a, aui5, (cq)null, new cj(aui5));
            }
            if (this.n != null && (d4 < d3 || this.h.s == null)) {
                this.h.s = new auh(this.n, aui5);
                if (this.n instanceof pr || this.n instanceof uo) {
                    this.h.i = this.n;
                }
            }
            this.h.A.b();
        }
    }

    private void l() {
        float f2 = 1.0f;
        if (this.h.ac() instanceof bet) {
            bet bet2 = (bet)this.h.ac();
            f2 = bet2.o();
        }
        this.y = this.x;
        this.x += (f2 - this.x) * 0.5f;
        float f3 = aaV.apY();
        if (this.x > f3) {
            this.x = f3;
        }
        if (this.x < 0.1f) {
            this.x = 0.1f;
        }
        aaV.tickFov();
    }

    private float a(float f2, boolean bl2) {
        afh afh2;
        float f3;
        float f4;
        if (this.W) {
            return 90.0f;
        }
        afR afR2 = db.getInstance().fC();
        if (afR2.ayv() && afR2.wr() != null && afR2.wr().aBO() != null && (f4 = ahU.aBE()) != 0.0f && db.getInstance().getWrapper().getActiveModProfile().getReplay().azn().running) {
            return f4;
        }
        pk pk2 = this.h.ac();
        float f5 = 70.0f;
        if (bl2) {
            f5 = aaV.getDefaultFOV(this.h.t.aI);
            f5 *= this.y + (this.x - this.y) * f2;
            f5 = aaV.getFov(f5, f2);
        }
        if ((f3 = net.badlion.a.R.getZoomModFactor()) != -1.0f) {
            f5 /= f3;
        }
        if (pk2 instanceof pr && ((pr)pk2).bn() <= 0.0f) {
            float f6 = (float)((pr)pk2).ax + f2;
            f5 /= (1.0f - 500.0f / (f6 + 500.0f)) * 2.0f + 1.0f;
        }
        if ((afh2 = auz.a(this.h.f, pk2, f2)).t() == arm.h) {
            f5 = f5 * 60.0f / 70.0f;
        }
        return f5;
    }

    private void d(float f2) {
        if (this.h.ac() instanceof pr) {
            float f3;
            float f4 = Wrapper.getInstance().getActiveModProfile().getAnimations().bdb();
            if (f4 == 0.0f) {
                return;
            }
            pr pr2 = (pr)this.h.ac();
            float f5 = (float)pr2.au - f2;
            if (pr2.bn() <= 0.0f) {
                f3 = (float)pr2.ax + f2;
                aF.glRotatef(40.0f - 8000.0f / (f3 + 200.0f), 0.0f, 0.0f, 1.0f);
            }
            if (f5 < 0.0f) {
                return;
            }
            f5 /= (float)pr2.av;
            f5 = ns.a((float)(f5 * f5 * f5 * f5 * (float)Math.PI));
            f3 = pr2.aw;
            aF.glRotatef(-f3, 0.0f, 1.0f, 0.0f);
            aF.glRotatef(-(f5 *= f4) * 14.0f, 0.0f, 0.0f, 1.0f);
            aF.glRotatef(f3, 0.0f, 1.0f, 0.0f);
        }
    }

    private void e(float f2) {
        if (this.h.ac() instanceof wn) {
            wn wn2 = (wn)this.h.ac();
            float f3 = wn2.M - wn2.L;
            float f4 = -(wn2.M + f3 * f2);
            float f5 = wn2.bn + (wn2.bo - wn2.bn) * f2;
            float f6 = wn2.aE + (wn2.aF - wn2.aE) * f2;
            aF.glTranslatef(ns.a((float)(f4 * (float)Math.PI)) * f5 * 0.5f, -Math.abs(ns.b((float)(f4 * (float)Math.PI)) * f5), 0.0f);
            aF.glRotatef((float)Math.toRadians(ns.a((float)(f4 * (float)Math.PI)) * f5 * 3.0f), 0.0f, 0.0f, 1.0f);
            aF.glRotatef((float)Math.toRadians(Math.abs(ns.b((float)(f4 * (float)Math.PI - 0.2f)) * f5) * 5.0f), 1.0f, 0.0f, 0.0f);
            aF.glRotatef((float)Math.toRadians(f6), 1.0f, 0.0f, 0.0f);
        }
    }

    private void f(float f2) {
        this.orientCamera(f2, false);
    }

    private void orientCamera(float f2, boolean bl2) {
        cj cj2;
        pk pk2 = this.h.ac();
        float f3 = pk2.aS();
        f f4 = Wrapper.getInstance().getActiveModProfile().getAnimations();
        wn wn2 = null;
        if (pk2 instanceof wn) {
            wn2 = (wn)pk2;
        }
        if (!bl2 && wn2 != null && !wn2.bJ() && ave.A().h == pk2 && f4.isEnabled() && f4.bcM().isTrue()) {
            f4.dl(pk2.aS());
            f3 = f4.Zq();
        }
        double d2 = pk2.p + (pk2.s - pk2.p) * (double)f2;
        double d3 = pk2.q + (pk2.t - pk2.q) * (double)f2 + (double)f3;
        double d4 = pk2.r + (pk2.u - pk2.r) * (double)f2;
        if (pk2 instanceof pr && ((pr)pk2).bJ()) {
            f3 = (float)((double)f3 + 1.0);
            aF.glTranslatef(0.0f, 0.3f, 0.0f);
            if (!this.h.t.aH) {
                cj2 = new cj(pk2);
                alz alz2 = this.h.f.p(cj2);
                afh afh2 = alz2.c();
                if (afh2 == afi.C) {
                    int n2 = ((cq)((Object)alz2.b((amo)afg.O))).b();
                    aF.glRotatef(n2 * 90, 0.0f, 1.0f, 0.0f);
                }
                aF.glRotatef(pk2.A + (pk2.y - pk2.A) * f2 + 180.0f, 0.0f, -1.0f, 0.0f);
                aF.glRotatef(pk2.B + (pk2.z - pk2.B) * f2, -1.0f, 0.0f, 0.0f);
            }
        } else if (this.h.t.aB > 0) {
            double d5 = this.r + (this.q - this.r) * f2;
            if (this.h.t.aH) {
                aF.glTranslatef(0.0f, 0.0f, (float)(-d5));
            } else {
                float f5 = Perspective.getYaw();
                float f6 = Perspective.getPitch();
                if (this.h.t.aB == 2) {
                    f6 += 180.0f;
                }
                double d6 = (double)(-ns.a((float)(f5 / 180.0f * (float)Math.PI)) * ns.b((float)(f6 / 180.0f * (float)Math.PI))) * d5;
                double d7 = (double)(ns.b((float)(f5 / 180.0f * (float)Math.PI)) * ns.b((float)(f6 / 180.0f * (float)Math.PI))) * d5;
                double d8 = (double)(-ns.a((float)(f6 / 180.0f * (float)Math.PI))) * d5;
                for (int i2 = 0; i2 < 8; ++i2) {
                    double d9;
                    auh auh2;
                    float f7 = (i2 & 1) * 2 - 1;
                    float f8 = (i2 >> 1 & 1) * 2 - 1;
                    float f9 = (i2 >> 2 & 1) * 2 - 1;
                    if ((auh2 = this.h.f.a(new aui(d2 + (double)(f7 *= 0.1f), d3 + (double)(f8 *= 0.1f), d4 + (double)(f9 *= 0.1f)), new aui(d2 - d6 + (double)f7 + (double)f9, d3 - d8 + (double)f8, d4 - d7 + (double)f9), false, true, false)) == null || !((d9 = auh2.c.f(new aui(d2, d3, d4))) < d5)) continue;
                    d5 = d9;
                }
                if (this.h.t.aB == 2) {
                    aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                }
                aF.glRotatef(Perspective.getPitch() - f6, 1.0f, 0.0f, 0.0f);
                aF.glRotatef(Perspective.getYaw() - f5, 0.0f, 1.0f, 0.0f);
                aF.glTranslatef(0.0f, 0.0f, (float)(-d5 * (double)aar.getSmoothProgress(f2)));
                aF.glRotatef(f5 - Perspective.getYaw(), 0.0f, 1.0f, 0.0f);
                aF.glRotatef(f6 - Perspective.getPitch(), 1.0f, 0.0f, 0.0f);
            }
        } else {
            aF.glTranslatef(0.0f, 0.0f, -0.1f);
        }
        if (!this.h.t.aH) {
            Perspective.rotatePitch(pk2.B + (pk2.z - pk2.B) * f2, 1.0f, 0.0f, 0.0f);
            if (pk2 instanceof tm) {
                cj2 = (tm)pk2;
                aF.glRotatef(cj2.aL + (cj2.aK - cj2.aL) * f2 + 180.0f, 0.0f, 1.0f, 0.0f);
            } else {
                Perspective.rotateYaw(pk2.A + (pk2.y - pk2.A) * f2 + 180.0f, 0.0f, 1.0f, 0.0f);
            }
        }
        aF.glTranslatef(amV.aOD());
        aF.glTranslatef(0.0f, -f3, 0.0f);
        d2 = pk2.p + (pk2.s - pk2.p) * (double)f2;
        d3 = pk2.q + (pk2.t - pk2.q) * (double)f2 + (double)f3;
        d4 = pk2.r + (pk2.u - pk2.r) * (double)f2;
        this.B = this.h.g.a(d2, d3, d4, f2);
    }

    private void a(float f2, int n2) {
        float f3;
        this.k = this.h.t.c * 16;
        aF.matrixMode(5889);
        aF.identity();
        float f4 = 0.07f;
        if (this.h.t.e) {
            aF.glTranslatef((float)(-(n2 * 2 - 1)) * f4, 0.0f, 0.0f);
        }
        if (this.X != 1.0) {
            aF.glTranslatef((float)this.Y, (float)(-this.Z), 0.0f);
            aF.glScaled(this.X, this.X, 1.0);
        }
        aF.glPerspective(this.a(f2, true), (float)this.h.d / (float)this.h.e, 0.05f, this.k * ns.a);
        aF.matrixToBuffer(5889);
        aF.matrixMode(5888);
        aF.identity();
        if (this.h.t.e) {
            aF.glTranslatef((float)(n2 * 2 - 1) * 0.1f, 0.0f, 0.0f);
        }
        this.d(f2);
        if (this.h.t.d && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getModelBobbingOnly().isFalse()) {
            this.e(f2);
        }
        if ((f3 = this.h.h.bI + (this.h.h.bH - this.h.h.bI) * f2) > 0.0f) {
            int n3 = 20;
            if (this.h.h.a(pe.k)) {
                n3 = 7;
            }
            float f5 = 5.0f / (f3 * f3 + 5.0f) - f3 * 0.04f;
            f5 *= f5;
            aF.glRotatef(((float)this.m + f2) * (float)n3, 0.0f, 1.0f, 1.0f);
            aF.glScalef(1.0f / f5, 1.0f, 1.0f);
            aF.glRotatef(-((float)this.m + f2) * (float)n3, 0.0f, 1.0f, 1.0f);
        }
        this.f(f2);
        if (this.W) {
            switch (this.V) {
                case 0: {
                    aF.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 1: {
                    aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 2: {
                    aF.glRotatef(-90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 3: {
                    aF.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                    break;
                }
                case 4: {
                    aF.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
        aF.matrixToBuffer(5888);
        aF.setLightMatrix();
    }

    private void b(float f2, int n2) {
        if (!this.W) {
            boolean bl2;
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
            boolean bl3 = bl2 = this.h.ac() instanceof pr && ((pr)this.h.ac()).bJ();
            if (!(this.h.t.aB != 0 || bl2 || this.h.t.aA || this.h.c.a())) {
                this.i();
                this.c.a(f2);
                this.h();
            }
            bfl.F();
            if (this.h.t.aB == 0 && !bl2) {
                this.c.b(f2);
                this.d(f2);
            }
            if (this.h.t.d) {
                this.e(f2);
            }
        }
    }

    public void h() {
        bfl.g(bqs.r);
        bfl.x();
        bfl.g(bqs.q);
        this.lightmap = false;
    }

    public void i() {
        bfl.g(bqs.r);
        if (!this.lightmapSet) {
            this.lightmapSet = true;
            bfl.n(5890);
            bfl.D();
            bfl.a(0.00390625f, 0.00390625f, 0.00390625f);
            bfl.b(8.0f, 8.0f, 8.0f);
            bfl.n(5888);
        }
        if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            this.h.P().a(((aQl)db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
        } else {
            this.h.P().a(this.I);
        }
        GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.w();
        bfl.g(bqs.q);
        this.lightmap = true;
    }

    private void m() {
        if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            return;
        }
        this.L = (float)((double)this.L + (Math.random() - Math.random()) * Math.random() * Math.random());
        this.L = (float)((double)this.L * 0.9);
        this.K += (this.L - this.K) * 1.0f;
        this.J = true;
    }

    private void g(float f2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            return;
        }
        if (this.J) {
            this.h.A.a("lightTex");
            bdb bdb2 = this.h.f;
            if (bdb2 != null) {
                float f3 = bdb2.b(1.0f);
                float f4 = f3 * 0.95f + 0.05f;
                for (int i2 = 0; i2 < 256; ++i2) {
                    float f5;
                    float f6;
                    float f7 = bdb2.t.p()[i2 / 16] * f4;
                    float f8 = bdb2.t.p()[i2 % 16] * (this.K * 0.1f + 1.5f);
                    if (bdb2.ac() > 0) {
                        f7 = bdb2.t.p()[i2 / 16];
                    }
                    float f9 = f7 * (f3 * 0.65f + 0.35f);
                    float f10 = f7 * (f3 * 0.65f + 0.35f);
                    float f11 = f8 * ((f8 * 0.6f + 0.4f) * 0.6f + 0.4f);
                    float f12 = f8 * (f8 * f8 * 0.6f + 0.4f);
                    float f13 = f9 + f8;
                    float f14 = f10 + f11;
                    float f15 = f7 + f12;
                    f13 = f13 * 0.96f + 0.03f;
                    f14 = f14 * 0.96f + 0.03f;
                    f15 = f15 * 0.96f + 0.03f;
                    if (this.z > 0.0f) {
                        f6 = this.A + (this.z - this.A) * f2;
                        f13 = f13 * (1.0f - f6) + f13 * 0.7f * f6;
                        f14 = f14 * (1.0f - f6) + f14 * 0.6f * f6;
                        f15 = f15 * (1.0f - f6) + f15 * 0.6f * f6;
                    }
                    if (bdb2.t.q() == 1) {
                        f13 = 0.22f + f8 * 0.75f;
                        f14 = 0.28f + f11 * 0.75f;
                        f15 = 0.25f + f12 * 0.75f;
                    }
                    if (this.h.h.a(pe.r)) {
                        f6 = this.a(this.h.h, f2);
                        f5 = 1.0f / f13;
                        if (f5 > 1.0f / f14) {
                            f5 = 1.0f / f14;
                        }
                        if (f5 > 1.0f / f15) {
                            f5 = 1.0f / f15;
                        }
                        f13 = f13 * (1.0f - f6) + f13 * f5 * f6;
                        f14 = f14 * (1.0f - f6) + f14 * f5 * f6;
                        f15 = f15 * (1.0f - f6) + f15 * f5 * f6;
                    }
                    if (f13 > 1.0f) {
                        f13 = 1.0f;
                    }
                    if (f14 > 1.0f) {
                        f14 = 1.0f;
                    }
                    if (f15 > 1.0f) {
                        f15 = 1.0f;
                    }
                    f6 = this.h.t.aJ;
                    f5 = 1.0f - f13;
                    float f16 = 1.0f - f14;
                    float f17 = 1.0f - f15;
                    f5 = 1.0f - f5 * f5 * f5 * f5;
                    f16 = 1.0f - f16 * f16 * f16 * f16;
                    f17 = 1.0f - f17 * f17 * f17 * f17;
                    f13 = f13 * (1.0f - f6) + f5 * f6;
                    f14 = f14 * (1.0f - f6) + f16 * f6;
                    f15 = f15 * (1.0f - f6) + f17 * f6;
                    f13 = f13 * 0.96f + 0.03f;
                    f14 = f14 * 0.96f + 0.03f;
                    f15 = f15 * 0.96f + 0.03f;
                    if (f13 > 1.0f) {
                        f13 = 1.0f;
                    }
                    if (f14 > 1.0f) {
                        f14 = 1.0f;
                    }
                    if (f15 > 1.0f) {
                        f15 = 1.0f;
                    }
                    if (f13 < 0.0f) {
                        f13 = 0.0f;
                    }
                    if (f14 < 0.0f) {
                        f14 = 0.0f;
                    }
                    if (f15 < 0.0f) {
                        f15 = 0.0f;
                    }
                    int n2 = 255;
                    int n3 = (int)(f13 * 255.0f);
                    int n4 = (int)(f14 * 255.0f);
                    int n5 = (int)(f15 * 255.0f);
                    this.H[i2] = n2 << 24 | n3 << 16 | n4 << 8 | n5;
                }
                this.G.d();
                this.J = false;
                this.h.A.b();
            }
        }
    }

    private float a(pr pr2, float f2) {
        if (ais.bhn.shouldOverrideNightVisionBrightness()) {
            return 1.0f;
        }
        int n2 = pr2.b(pe.r).b();
        return n2 > 200 ? 1.0f : 0.7f + ns.a((float)(((float)n2 - f2) * (float)Math.PI * 0.2f)) * 0.3f;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(float f2, long l2) {
        int n2;
        boolean bl2 = Display.isActive();
        if (!(bl2 || !this.h.t.z || this.h.t.A && Mouse.isButtonDown((int)1))) {
            if (ave.J() - this.E > 500L) {
                this.h.p();
            }
        } else {
            this.E = ave.J();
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
            float f4 = f3 * f3 * f3 * 8.0f;
            float f5 = (float)this.h.u.a * f4;
            float f6 = (float)this.h.u.b * f4;
            n2 = 1;
            if (this.h.t.b) {
                n2 = -1;
            }
            if (this.h.t.aG) {
                this.s += f5;
                this.t += f6;
                float f7 = f2 - this.w;
                this.w = f2;
                f5 = this.u * f7;
                f6 = this.v * f7;
                Perspective.setAngles(f5, f6 * (float)n2);
            } else {
                this.s = 0.0f;
                this.t = 0.0f;
                Perspective.setAngles(f5, f6 * (float)n2);
            }
        }
        this.h.A.b();
        if (!this.h.r) {
            int n3;
            a = this.h.t.e;
            final avr avr2 = new avr(this.h);
            int n4 = avr2.a();
            int n5 = avr2.b();
            final int n6 = Mouse.getX() * n4 / this.h.d;
            n2 = n5 - Mouse.getY() * n5 / this.h.e - 1;
            int n7 = this.h.t.g;
            if (this.h.f != null) {
                this.h.A.a("level");
                n3 = Math.min(ave.ai(), n7);
                n3 = Math.max(n3, 60);
                long l3 = System.nanoTime() - l2;
                long l4 = Math.max((long)(1000000000 / n3 / 4) - l3, 0L);
                net.badlion.a.R.resizeFramebuffer1(this.h);
                Wrapper.getInstance().getActiveModProfile().passEvent(ga.rP);
                this.b(f2, System.nanoTime() + l4);
                Wrapper.getInstance().getActiveModProfile().passEvent(new fZ());
                net.badlion.a.R.resizeFramebuffer2(this.h);
                if (bqs.O) {
                    this.h.g.c();
                    if (this.aa != null && this.ad) {
                        bfl.n(5890);
                        bfl.E();
                        bfl.D();
                        this.aa.a(f2);
                        bfl.j();
                        bfl.F();
                    }
                    net.badlion.a.R.resizeFramebuffer3(this.h);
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
                    n3 = db.minecraft.UO().ace() ? 1 : 0;
                    try {
                        db.minecraft.UO().dF(db.getInstance().getActiveModProfile().getChat().arK() && this.h.m instanceof awv);
                        if (ais.bia.aVU()) {
                            if (!ais.bia.aVV().aVQ()) {
                                int n8 = n6;
                                int n9 = n2;
                                if (ais.bia.aVV().aVR()) {
                                    n9 = -1;
                                    n8 = -1;
                                }
                                this.h.m.a(n8, n9, f2);
                            }
                            ais.bia.aVV().a((Wr)new aPS(this.h.m), n6, n2, f2);
                        } else {
                            this.h.m.a(n6, n2, f2);
                        }
                    }
                    finally {
                        db.minecraft.UO().dF(n3 != 0);
                    }
                }
                catch (Throwable throwable) {
                    b b2 = b.a(throwable, "Rendering screen");
                    c c2 = b2.a("Screen render details");
                    c2.a("Screen name", (Callable)new Callable<String>(){

                        public String a() {
                            return ((bfk)bfk.this).h.m.getClass().getCanonicalName();
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.a();
                        }
                    });
                    c2.a("Mouse location", (Callable)new Callable<String>(){

                        public String a() {
                            return String.format("Scaled: (%d, %d). Absolute: (%d, %d)", n6, n2, Mouse.getX(), Mouse.getY());
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.a();
                        }
                    });
                    c2.a("Screen size", (Callable)new Callable<String>(){

                        public String a() {
                            return String.format("Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d", avr2.a(), avr2.b(), ((bfk)bfk.this).h.d, ((bfk)bfk.this).h.e, avr2.e());
                        }

                        @Override
                        public /* synthetic */ Object call() {
                            return this.a();
                        }
                    });
                    throw new e(b2);
                }
            }
        }
        db.getInstance().getActiveModProfile().passEvent(new fD());
    }

    public void b(float f2) {
        this.j();
        this.h.q.c(new avr(this.h));
    }

    private boolean n() {
        boolean bl2;
        if (net.badlion.clientcommon.hooks.m.La()) {
            return false;
        }
        if (!this.D) {
            return false;
        }
        pk pk2 = this.h.ac();
        boolean bl3 = bl2 = pk2 instanceof wn && !this.h.t.aA;
        if (bl2 && !((wn)pk2).bA.e) {
            zx zx2 = ((wn)pk2).bZ();
            if (this.h.s != null && this.h.s.a == auh.a.b) {
                cj cj2 = this.h.s.a();
                afh afh2 = this.h.f.p(cj2).c();
                bl2 = this.h.c.l() == adp.a.e ? afh2.z() && this.h.f.s(cj2) instanceof og : zx2 != null && (zx2.c(afh2) || zx2.d(afh2));
            }
        }
        return bl2;
    }

    private void h(float f2) {
        if (this.h.t.aC && !this.h.t.aA && !this.h.h.cq() && !this.h.t.w) {
            pk pk2 = this.h.ac();
            aF.matrixMode(5889);
            aF.glPushMatrix();
            aF.identity();
            Project.gluPerspective((float)90.0f, (float)((float)this.h.d / (float)this.h.e), (float)0.05f, (float)(this.k * 2.0f));
            aF.matrixMode(5888);
            aF.glPushMatrix();
            aF.identity();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            GL11.glLineWidth((float)1.0f);
            bfl.x();
            bfl.a(false);
            this.orientCamera(f2, true);
            bfl.b(0.0f, pk2.aS(), 0.0f);
            bfr.a(new aug(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
            bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
            bfr.a(new aug(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
            bfl.a(true);
            bfl.w();
            bfl.k();
            aF.glPopMatrix();
            aF.matrixMode(5889);
            aF.glPopMatrix();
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
        bec bec2 = this.h.j;
        boolean bl2 = this.n();
        bfl.o();
        this.h.A.c("clear");
        aF.viewport(0, 0, this.h.d, this.h.e);
        db.getInstance().fY().start();
        this.i(f2);
        bfl.m(16640);
        this.h.A.c("camera");
        this.a(f2, n2);
        auz.a(this.h.h, this.h.t.aB == 2);
        this.h.A.c("frustum");
        bib.a();
        this.h.A.c("culling");
        bic bic2 = new bic();
        pk pk2 = this.h.ac();
        double d2 = pk2.P + (pk2.s - pk2.P) * (double)f2;
        double d3 = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        double d4 = pk2.R + (pk2.u - pk2.R) * (double)f2;
        bic2.a(d2, d3, d4);
        this.capturedFrustum = bic2;
        if (this.h.t.c >= 4) {
            aF.glTranslatef((Vector3fc)amV.aOD().negate(amV.bzl));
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
            aF.glTranslatef(amV.aOD());
        }
        this.a(0, f2);
        bfl.j(7425);
        if (pk2.t + (double)pk2.aS() < 128.0) {
            this.a(bfr2, f2, n2);
        }
        this.h.A.c("prepareterrain");
        this.a(0, f2);
        this.h.P().a(bmh.g);
        avc.a();
        this.h.A.c("terrain_setup");
        bfr2.a(pk2, f2, (bia)bic2, this.ae++, this.h.h.v());
        if (n2 == 0 || n2 == 2) {
            this.h.A.c("updatechunks");
            this.h.g.a(l2);
        }
        this.h.A.c("terrain");
        bfl.n(5888);
        bfl.E();
        bfl.c();
        Mb.Nb().setup();
        bfr2.a(adf.a, (double)f2, n2, pk2);
        bfl.d();
        bfr2.a(adf.b, (double)f2, n2, pk2);
        this.h.P().b(bmh.g).b(false, false);
        bfr2.a(adf.c, (double)f2, n2, pk2);
        this.h.P().b(bmh.g).a();
        bfl.j(7424);
        bfl.a(516, 0.1f);
        this.h.A.c("destroyProgress");
        bfl.l();
        bfl.a(770, 1, 1, 0);
        this.h.P().b(bmh.g).b(false, false);
        aF.matrixMode(5889);
        aF.glPushMatrix();
        aF.glScalef(1.0f, 1.0f, 0.999f);
        aF.matrixMode(5888);
        bfr2.a(bfx.a(), bfx.a().c(), pk2, f2);
        aF.matrixMode(5889);
        aF.glPopMatrix();
        aF.matrixMode(5888);
        this.h.P().b(bmh.g).a();
        bfl.k();
        if (!this.W) {
            bfl.n(5888);
            bfl.F();
            bfl.E();
            avc.b();
            this.h.A.c("entities");
            Wrapper.getInstance().getActiveModProfile().passEvent(fB.ro);
            bfr2.a(pk2, (bia)bic2, f2);
            avc.a();
            this.h();
            bfl.n(5888);
            bfl.F();
            bfl.E();
            if (this.h.s != null && pk2.a(arm.h) && bl2) {
                wn2 = (wn)pk2;
                bfl.c();
                this.h.A.c("outline");
                bfr2.a(wn2, this.h.s, 0, f2);
                bfl.d();
            }
        }
        if (db.kG == null) {
            db.kG = new Ny();
        }
        db.kG.render();
        Wrapper.getInstance().getActiveModProfile().passEvent(fB.rp);
        bfl.n(5888);
        bfl.F();
        if (bl2 && this.h.s != null && !pk2.a(arm.h)) {
            wn2 = (wn)pk2;
            bfl.c();
            this.h.A.c("outline");
            bfr2.a(wn2, this.h.s, 0, f2);
            bfl.d();
        }
        Wrapper.getInstance().getActiveModProfile().passEvent(new fg());
        if (!this.W) {
            this.i();
            this.h.A.c("litParticles");
            bec2.b(pk2, f2);
            avc.a();
            this.a(0, f2);
            this.h.A.c("particles");
            db.ju.LK();
            bec2.a(pk2, f2);
            db.ju.LN();
            this.h();
        }
        bfl.a(false);
        bfl.o();
        this.h.A.c("weather");
        this.c(f2);
        bfl.a(true);
        bfr2.a(pk2, f2);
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
        bfr2.a(adf.d, (double)f2, n2, pk2);
        bfl.j(7424);
        bfl.a(true);
        bfl.o();
        bfl.k();
        bfl.n();
        if (pk2.t + (double)pk2.aS() >= 128.0) {
            this.h.A.c("aboveClouds");
            this.a(bfr2, f2, n2);
        }
        db.iW.adY();
        Wrapper.getInstance().getActiveModProfile().passEvent(new fY());
        bF.INSTANCE.onRenderWorldLast(f2);
        db.getInstance().fY().render();
        this.h.A.c("hand");
        if (this.C && net.badlion.clientcommon.hooks.m.EntityRendererShouldRenderHand()) {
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
        if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
            return;
        }
        abU abU2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        float f2 = this.h.f.j(1.0f);
        if (!this.h.t.i) {
            f2 /= 2.0f;
        }
        if (f2 != 0.0f) {
            this.j.setSeed((long)this.m * 312987231L);
            pk pk2 = this.h.ac();
            bdb bdb2 = this.h.f;
            cj cj2 = new cj(pk2);
            int n2 = 10;
            double d2 = 0.0;
            double d3 = 0.0;
            double d4 = 0.0;
            int n3 = 0;
            int n4 = (int)(100.0f * f2 * f2);
            if (this.h.t.aM == 1) {
                n4 >>= 1;
            } else if (this.h.t.aM == 2) {
                n4 = 0;
            }
            for (int i2 = 0; i2 < n4; ++i2) {
                cj cj3 = bdb2.q(cj2.a(this.j.nextInt(n2) - this.j.nextInt(n2), 0, this.j.nextInt(n2) - this.j.nextInt(n2)));
                ady ady2 = bdb2.b(cj3);
                cj cj4 = cj3.b();
                afh afh2 = bdb2.p(cj4).c();
                if (!abU2.asn() && (abU2.aso() || cj3.o() > cj2.o() + n2 || cj3.o() < cj2.o() - n2 || !ady2.e() || !(ady2.a(cj3) >= 0.15f))) continue;
                double d5 = this.j.nextDouble();
                double d6 = this.j.nextDouble();
                if (afh2.t() == arm.i) {
                    this.h.f.a(cy.l, (double)cj3.n() + d5, (double)((float)cj3.o() + 0.1f) - afh2.D(), (double)cj3.p() + d6, 0.0, 0.0, 0.0, new int[0]);
                    continue;
                }
                if (afh2.t() == arm.a) continue;
                afh2.a((adq)bdb2, cj4);
                if (this.j.nextInt(++n3) == 0) {
                    d2 = (double)cj4.n() + d5;
                    d3 = (double)((float)cj4.o() + 0.1f) + afh2.E() - 1.0;
                    d4 = (double)cj4.p() + d6;
                }
                this.h.f.a(cy.N, (double)cj4.n() + d5, (double)((float)cj4.o() + 0.1f) + afh2.E(), (double)cj4.p() + d6, 0.0, 0.0, 0.0, new int[0]);
            }
            if (n3 > 0 && this.j.nextInt(3) < this.M++) {
                this.M = 0;
                if (d3 > (double)(cj2.o() + 1) && bdb2.getPrecipitationHeight(cj2.n(), cj2.p()) > ns.d((float)cj2.o())) {
                    this.h.f.a(d2, d3, d4, "ambient.weather.rain", 0.1f, 0.5f, false);
                } else {
                    this.h.f.a(d2, d3, d4, "ambient.weather.rain", 0.2f, 1.0f, false);
                }
            }
        }
    }

    protected void c(float f2) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().isWeather().booleanValue()) {
            return;
        }
        abU abU2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        float f3 = this.h.f.j(f2);
        if (f3 > 0.0f) {
            this.i();
            pk pk2 = this.h.ac();
            bdb bdb2 = this.h.f;
            int n2 = ns.c((double)pk2.s);
            int n3 = ns.c((double)pk2.t);
            int n4 = ns.c((double)pk2.u);
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            bfl.p();
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.a(516, 0.1f);
            double d2 = pk2.P + (pk2.s - pk2.P) * (double)f2;
            double d3 = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
            double d4 = pk2.R + (pk2.u - pk2.R) * (double)f2;
            int n5 = ns.c((double)d3);
            int n6 = 5;
            if (this.h.t.i) {
                n6 = 10;
            }
            int n7 = -1;
            float f4 = (float)this.m + f2;
            bfd2.c(-d2, -d3, -d4);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            cj.a a2 = new cj.a();
            for (int i2 = n4 - n6; i2 <= n4 + n6; ++i2) {
                for (int i3 = n2 - n6; i3 <= n2 + n6; ++i3) {
                    double d5;
                    double d6;
                    double d7;
                    int n8 = (i2 - n4 + 16) * 32 + i3 - n2 + 16;
                    double d8 = (double)this.N[n8] * 0.5;
                    double d9 = (double)this.O[n8] * 0.5;
                    a2.c(i3, 0, i2);
                    ady ady2 = bdb2.b((cj)a2);
                    if (!ady2.e() && !ady2.d() && !abU2.asl()) continue;
                    int n9 = bdb2.getPrecipitationHeight(i3, i2);
                    int n10 = n3 - n6;
                    int n11 = n3 + n6;
                    if (n10 < n9) {
                        n10 = n9;
                    }
                    if (n11 < n9) {
                        n11 = n9;
                    }
                    int n12 = n9;
                    if (n9 < n5) {
                        n12 = n5;
                    }
                    if (n10 == n11 && !abU2.asl()) continue;
                    aCN aCN2 = abU2.ask();
                    float f5 = aCN2.bqZ();
                    float f6 = aCN2.bra();
                    float f7 = aCN2.brb();
                    if (aCN2.brj()) {
                        f5 = (float)(net.badlion.clientcommon.util.W.getChromaColor(aCN2.brd(), i3, i2) >> 16 & 0xFF) / 255.0f;
                        f6 = (float)(net.badlion.clientcommon.util.W.getChromaColor(aCN2.brd(), i2, i3) >> 8 & 0xFF) / 255.0f;
                        f7 = (float)(net.badlion.clientcommon.util.W.getChromaColor(aCN2.brd(), i3, i2) & 0xFF) / 255.0f;
                    }
                    this.j.setSeed(i3 * i3 * 3121 + i3 * 45238971 ^ i2 * i2 * 418711 + i2 * 13761);
                    a2.c(i3, n10, i2);
                    float f8 = ady2.a((cj)a2);
                    if (!abU2.aso() && bdb2.v().a(f8, n9) >= 0.15f || abU2.asn()) {
                        if (n7 != 0) {
                            if (n7 >= 0) {
                                bfx2.b();
                            }
                            n7 = 0;
                            this.h.P().a(f);
                            bfd2.a(7, bms.d);
                        }
                        d7 = ((double)(this.m + i3 * i3 * 3121 + i3 * 45238971 + i2 * i2 * 418711 + i2 * 13761 & 0x1F) + (double)f2) / 32.0 * (3.0 + this.j.nextDouble());
                        d6 = (double)((float)i3 + 0.5f) - pk2.s;
                        d5 = (double)((float)i2 + 0.5f) - pk2.u;
                        float f9 = ns.a((double)(d6 * d6 + d5 * d5)) / (float)n6;
                        float f10 = ((1.0f - f9 * f9) * 0.5f + 0.5f) * f3;
                        a2.c(i3, n12, i2);
                        int n13 = bdb2.b((cj)a2, 0);
                        int n14 = n13 >> 16 & 0xFFFF;
                        int n15 = n13 & 0xFFFF;
                        bfd2.b((double)i3 - d8 + 0.5, (double)n10, (double)i2 - d9 + 0.5).a(0.0, (double)n10 * 0.25 + d7).a(f5, f6, f7, f10 *= aCN2.getAlpha()).a(n14, n15).d();
                        bfd2.b((double)i3 + d8 + 0.5, (double)n10, (double)i2 + d9 + 0.5).a(1.0, (double)n10 * 0.25 + d7).a(f5, f6, f7, f10).a(n14, n15).d();
                        bfd2.b((double)i3 + d8 + 0.5, (double)n11, (double)i2 + d9 + 0.5).a(1.0, (double)n11 * 0.25 + d7).a(f5, f6, f7, f10).a(n14, n15).d();
                        bfd2.b((double)i3 - d8 + 0.5, (double)n11, (double)i2 - d9 + 0.5).a(0.0, (double)n11 * 0.25 + d7).a(f5, f6, f7, f10).a(n14, n15).d();
                        continue;
                    }
                    if (n7 != 1) {
                        if (n7 >= 0) {
                            bfx2.b();
                        }
                        n7 = 1;
                        this.h.P().a(g);
                        bfd2.a(7, bms.d);
                    }
                    d7 = ((float)(this.m & 0x1FF) + f2) / 512.0f;
                    d6 = this.j.nextDouble() + (double)f4 * 0.01 * (double)((float)this.j.nextGaussian());
                    d5 = this.j.nextDouble() + (double)(f4 * (float)this.j.nextGaussian()) * 0.001;
                    double d10 = (double)((float)i3 + 0.5f) - pk2.s;
                    double d11 = (double)((float)i2 + 0.5f) - pk2.u;
                    float f11 = ns.a((double)(d10 * d10 + d11 * d11)) / (float)n6;
                    float f12 = ((1.0f - f11 * f11) * 0.3f + 0.5f) * f3;
                    a2.c(i3, n12, i2);
                    int n16 = (bdb2.b((cj)a2, 0) * 3 + 0xF000F0) / 4;
                    int n17 = n16 >> 16 & 0xFFFF;
                    int n18 = n16 & 0xFFFF;
                    bfd2.b((double)i3 - d8 + 0.5, (double)n10, (double)i2 - d9 + 0.5).a(0.0 + d6, (double)n10 * 0.25 + d7 + d5).a(f5, f6, f7, f12 *= aCN2.getAlpha()).a(n17, n18).d();
                    bfd2.b((double)i3 + d8 + 0.5, (double)n10, (double)i2 + d9 + 0.5).a(1.0 + d6, (double)n10 * 0.25 + d7 + d5).a(f5, f6, f7, f12).a(n17, n18).d();
                    bfd2.b((double)i3 + d8 + 0.5, (double)n11, (double)i2 + d9 + 0.5).a(1.0 + d6, (double)n11 * 0.25 + d7 + d5).a(f5, f6, f7, f12).a(n17, n18).d();
                    bfd2.b((double)i3 - d8 + 0.5, (double)n11, (double)i2 - d9 + 0.5).a(0.0 + d6, (double)n11 * 0.25 + d7 + d5).a(f5, f6, f7, f12).a(n17, n18).d();
                }
            }
            if (n7 >= 0) {
                bfx2.b();
            }
            bfd2.c(0.0, 0.0, 0.0);
            bfl.o();
            bfl.k();
            bfl.a(516, 0.1f);
            this.h();
        }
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

    private void i(float f2) {
        float f3;
        float f4;
        float f5;
        Object object;
        bdb bdb2 = this.h.f;
        pk pk2 = this.h.ac();
        float f6 = 0.25f + 0.75f * (float)this.h.t.c / 32.0f;
        f6 = 1.0f - (float)Math.pow(f6, 0.25);
        aui aui2 = this.getSkyColor(bdb2, pk2, f2);
        float f7 = (float)aui2.a;
        float f8 = (float)aui2.b;
        float f9 = (float)aui2.c;
        aui aui3 = this.getFogColor(f2);
        this.Q = (float)aui3.a;
        this.R = (float)aui3.b;
        this.S = (float)aui3.c;
        if (aK.bew().bev()) {
            bfl.a(this.Q, this.R, this.S, 0.0f);
            return;
        }
        abS abS2 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        if (!(abS2.isEnabled() && abS2.ash() != abS.a.REGULAR || this.h.t.c < 4)) {
            float[] fArray;
            double d2 = -1.0;
            object = ns.a((float)bdb2.d(f2)) > 0.0f ? new aui(d2, 0.0, 0.0) : new aui(1.0, 0.0, 0.0);
            f5 = (float)pk2.d(f2).b((aui)object);
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            if (f5 > 0.0f && (fArray = bdb2.t.a(bdb2.c(f2), f2)) != null) {
                this.Q = this.Q * (1.0f - (f5 *= fArray[3])) + fArray[0] * f5;
                this.R = this.R * (1.0f - f5) + fArray[1] * f5;
                this.S = this.S * (1.0f - f5) + fArray[2] * f5;
            }
        }
        this.Q += (f7 - this.Q) * f6;
        this.R += (f8 - this.R) * f6;
        this.S += (f9 - this.S) * f6;
        float f10 = ((adm)bdb2).j(f2);
        if (f10 > 0.0f) {
            f4 = 1.0f - f10 * 0.5f;
            float f11 = 1.0f - f10 * 0.4f;
            this.Q *= f4;
            this.R *= f4;
            this.S *= f11;
        }
        if ((f4 = ((adm)bdb2).h(f2)) > 0.0f) {
            float f12 = 1.0f - f4 * 0.5f;
            this.Q *= f12;
            this.R *= f12;
            this.S *= f12;
        }
        object = auz.a(this.h.f, pk2, f2);
        if (this.B) {
            aui aui4 = bdb2.e(f2);
            this.Q = (float)aui4.a;
            this.R = (float)aui4.b;
            this.S = (float)aui4.c;
        } else if (((afh)object).t() == arm.h) {
            f5 = (float)ack.a((pk)pk2) * 0.2f;
            if (pk2 instanceof pr && ((pr)pk2).a(pe.o)) {
                f5 = f5 * 0.3f + 0.6f;
            }
            this.Q = 0.02f + f5;
            this.R = 0.02f + f5;
            this.S = 0.2f + f5;
        } else if (((afh)object).t() == arm.i) {
            this.Q = 0.6f;
            this.R = 0.1f;
            this.S = 0.0f;
        }
        float f13 = this.T + (this.U - this.T) * f2;
        this.Q *= f13;
        this.R *= f13;
        this.S *= f13;
        double d3 = (pk2.Q + (pk2.t - pk2.Q) * (double)f2) * bdb2.t.j();
        if (pk2 instanceof pr && ((pr)pk2).a(pe.q)) {
            int n2 = ((pr)pk2).b(pe.q).b();
            d3 = n2 < 20 ? (d3 *= (double)(1.0f - (float)n2 / 20.0f)) : 0.0;
        }
        if (d3 < 1.0) {
            if (d3 < 0.0) {
                d3 = 0.0;
            }
            d3 *= d3;
            this.Q = (float)((double)this.Q * d3);
            this.R = (float)((double)this.R * d3);
            this.S = (float)((double)this.S * d3);
        }
        if (this.z > 0.0f) {
            float f14 = this.A + (this.z - this.A) * f2;
            this.Q = this.Q * (1.0f - f14) + this.Q * 0.7f * f14;
            this.R = this.R * (1.0f - f14) + this.R * 0.6f * f14;
            this.S = this.S * (1.0f - f14) + this.S * 0.6f * f14;
        }
        if (pk2 instanceof pr && ((pr)pk2).a(pe.r)) {
            float f15 = this.a((pr)pk2, f2);
            f3 = 1.0f / this.Q;
            if (f3 > 1.0f / this.R) {
                f3 = 1.0f / this.R;
            }
            if (f3 > 1.0f / this.S) {
                f3 = 1.0f / this.S;
            }
            this.Q = this.Q * (1.0f - f15) + this.Q * f3 * f15;
            this.R = this.R * (1.0f - f15) + this.R * f3 * f15;
            this.S = this.S * (1.0f - f15) + this.S * f3 * f15;
        }
        if (this.h.t.e) {
            float f16 = (this.Q * 30.0f + this.R * 59.0f + this.S * 11.0f) / 100.0f;
            f3 = (this.Q * 30.0f + this.R * 70.0f) / 100.0f;
            float f17 = (this.Q * 30.0f + this.S * 70.0f) / 100.0f;
            this.Q = f16;
            this.R = f3;
            this.S = f17;
        }
        bfl.a(this.Q, this.R, this.S, 0.0f);
    }

    private void a(int n2, float f2) {
        this.fogNormal = false;
        pk pk2 = this.h.ac();
        boolean bl2 = false;
        if (pk2 instanceof wn) {
            bl2 = ((wn)pk2).bA.d;
        }
        VQ.y(this.Q, this.R, this.S, 1.0f);
        GL11.glFog((int)2918, (FloatBuffer)this.a(this.Q, this.R, this.S, 1.0f));
        GL11.glNormal3f((float)0.0f, (float)-1.0f, (float)0.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        afh afh2 = auz.a(this.h.f, pk2, f2);
        if (pk2 instanceof pr && ((pr)pk2).a(pe.q)) {
            float f3 = 5.0f;
            int n3 = ((pr)pk2).b(pe.q).b();
            if (n3 < 20) {
                f3 = 5.0f + (this.k - 5.0f) * (1.0f - (float)n3 / 20.0f);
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
        } else if (afh2.t() == arm.h) {
            Wrapper.getInstance().getActiveModProfile().getClearWater().setupWaterFog(pk2);
        } else if (afh2.t() == arm.i) {
            bfl.d(2048);
            bfl.a(2.0f);
        } else {
            this.fogNormal = true;
            float f4 = this.k;
            f4 = aK.bew().dr(f4);
            bfl.d(9729);
            if (n2 == -1) {
                bfl.b(0.0f);
                bfl.c(f4);
            } else {
                bfl.b(aK.bew().dq(f4 * 0.75f));
                bfl.c(f4);
            }
            if (GLContext.getCapabilities().GL_NV_fog_distance) {
                GL11.glFogi((int)34138, (int)34139);
            }
            if (this.h.f.t.b((int)pk2.s, (int)pk2.u)) {
                bfl.b(aK.bew().ds(f4));
                bfl.c(aK.bew().dt(Math.min(f4, 192.0f)));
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

    private aui getFogColor(float f2) {
        aCN aCN2 = aK.bew().beu();
        if (aCN2 != null) {
            return new aui(aCN2.bqZ(), aCN2.bra(), aCN2.brb());
        }
        abS abS2 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        bdb bdb2 = this.h.f;
        if (!abS2.isEnabled() || bdb2.t.q() != 0) {
            return bdb2.f(f2);
        }
        if (abS2.ash() == abS.a.NETHER) {
            return WORLD_PROVIDER_HELL.b(bdb2.c(f2), f2);
        }
        if (abS2.ash() == abS.a.REGULAR) {
            return WORLD_PROVIDER_OVERWORLD.b(bdb2.c(f2), f2);
        }
        if (abS2.ash() == abS.a.END) {
            return WORLD_PROVIDER_END.b(bdb2.c(f2), f2);
        }
        return bdb2.f(f2);
    }

    private aui getSkyColor(adm adm2, pk pk2, float f2) {
        abS abS2 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        if (!abS2.isEnabled() || adm2.t.q() != 0) {
            return adm2.a(pk2, f2);
        }
        if (abS2.ash() == abS.a.NETHER) {
            return new aui(0.0, 0.0, 0.0);
        }
        return adm2.a(pk2, f2);
    }

    static {
        ab = new jy[]{new jy("shaders/post/notch.json"), new jy("shaders/post/fxaa.json"), new jy("shaders/post/art.json"), new jy("shaders/post/bumpy.json"), new jy("shaders/post/blobs2.json"), new jy("shaders/post/pencil.json"), new jy("shaders/post/color_convolve.json"), new jy("shaders/post/deconverge.json"), new jy("shaders/post/flip.json"), new jy("shaders/post/invert.json"), new jy("shaders/post/ntsc.json"), new jy("shaders/post/outline.json"), new jy("shaders/post/phosphor.json"), new jy("shaders/post/scan_pincushion.json"), new jy("shaders/post/sobel.json"), new jy("shaders/post/bits.json"), new jy("shaders/post/desaturate.json"), new jy("shaders/post/green.json"), new jy("shaders/post/blur.json"), new jy("shaders/post/wobble.json"), new jy("shaders/post/blobs.json"), new jy("shaders/post/antialias.json"), new jy("shaders/post/creeper.json"), new jy("shaders/post/spider.json")};
        d = ab.length;
        WORLD_PROVIDER_HELL = new ann();
        WORLD_PROVIDER_OVERWORLD = new ano();
        WORLD_PROVIDER_END = new anp();
    }
}

