/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
import com.google.common.collect.Lists;
import java.nio.FloatBuffer;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class bjl<T extends pr>
extends biv<T> {
    private static final Logger a = LogManager.getLogger();
    private static final blz e = new blz(16, 16);
    protected bbo f;
    protected FloatBuffer g = avd.h(4);
    protected List<blb<T>> h = Lists.newArrayList();
    protected boolean i = false;

    public bjl(biu biu2, bbo bbo2, float f2) {
        super(biu2);
        this.f = bbo2;
        this.c = f2;
    }

    protected <V extends pr, U extends blb<V>> boolean a(U u2) {
        return this.h.add(u2);
    }

    @Override
    protected <V extends pr, U extends blb<V>> boolean b(U u2) {
        return this.h.remove(u2);
    }

    public bbo b() {
        return this.f;
    }

    protected float a(float f2, float f3, float f4) {
        for (cfr_renamed_1 = f3 - f2; cfr_renamed_1 < -180.0f; cfr_renamed_1 += 360.0f) {
        }
        while (cfr_renamed_1 >= 180.0f) {
            cfr_renamed_1 -= 360.0f;
        }
        return f2 + f4 * cfr_renamed_1;
    }

    public void C_() {
    }

    @Override
    public void a(T t22, double d2, double d3, double d4, float f2, float f3) {
        bfl.E();
        bfl.p();
        this.f.p = this.d(t22, f3);
        this.f.q = ((pk)t22).au();
        this.f.r = ((pr)t22).j_();
        try {
            float cfr_renamed_4;
            float cfr_renamed_2;
            float cfr_renamed_0;
            cfr_renamed_0 = this.a(((pr)t22).aJ, ((pr)t22).aI, f3);
            cfr_renamed_1 = this.a(((pr)t22).aL, ((pr)t22).aK, f3);
            cfr_renamed_2 = cfr_renamed_1 - cfr_renamed_0;
            if (((pk)t22).au() && ((pr)t22).m instanceof pr) {
                pr pr2 = (pr)((pr)t22).m;
                cfr_renamed_0 = this.a(pr2.aJ, pr2.aI, f3);
                cfr_renamed_2 = cfr_renamed_1 - cfr_renamed_0;
                cfr_renamed_4 = ns.g(cfr_renamed_2);
                if (cfr_renamed_4 < -85.0f) {
                    cfr_renamed_4 = -85.0f;
                }
                if (cfr_renamed_4 >= 85.0f) {
                    cfr_renamed_4 = 85.0f;
                }
                cfr_renamed_0 = cfr_renamed_1 - cfr_renamed_4;
                if (cfr_renamed_4 * cfr_renamed_4 > 2500.0f) {
                    cfr_renamed_0 += cfr_renamed_4 * 0.2f;
                }
            }
            float f4 = ((pr)t22).B + (((pr)t22).z - ((pr)t22).B) * f3;
            this.a(t22, d2, d3, d4);
            cfr_renamed_4 = this.b(t22, f3);
            this.a(t22, cfr_renamed_4, cfr_renamed_0, f3);
            bfl.B();
            bfl.a(-1.0f, -1.0f, 1.0f);
            this.a(t22, f3);
            cfr_renamed_1 = 0.0625f;
            bfl.b(0.0f, -1.5078125f, 0.0f);
            cfr_renamed_1 = ((pr)t22).aA + (((pr)t22).aB - ((pr)t22).aA) * f3;
            cfr_renamed_1 = ((pr)t22).aC - ((pr)t22).aB * (1.0f - f3);
            if (((pr)t22).j_()) {
                cfr_renamed_1 *= 3.0f;
            }
            if (cfr_renamed_1 > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            bfl.d();
            this.f.a((pr)t22, cfr_renamed_1, cfr_renamed_1, f3);
            this.f.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, f4, 0.0625f, (pk)t22);
            if (this.i) {
                boolean bl2 = this.c(t22);
                this.a(t22, cfr_renamed_1, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, f4, 0.0625f);
                if (bl2) {
                    this.e();
                }
            } else {
                T t22;
                boolean cfr_renamed_5 = this.c(t22, f3);
                this.a(t22, cfr_renamed_1, cfr_renamed_1, cfr_renamed_4, cfr_renamed_2, f4, 0.0625f);
                if (cfr_renamed_5) {
                    this.f();
                }
                bfl.a(true);
                if (!(t22 instanceof wn) || !((wn)t22).v()) {
                    this.a(t22, cfr_renamed_1, cfr_renamed_1, f3, cfr_renamed_4, cfr_renamed_2, f4, 0.0625f);
                }
            }
            bfl.C();
        }
        catch (Exception exception) {
            a.error("Couldn't render entity", (Throwable)exception);
        }
        bfl.g(bqs.r);
        bfl.w();
        bfl.g(bqs.q);
        bfl.o();
        bfl.F();
        if (!this.i) {
            super.a(t22, d2, d3, d4, f2, f3);
        }
    }

    @Override
    protected boolean c(T t2) {
        int n2 = 0xFFFFFF;
        if (t2 instanceof wn && (cfr_renamed_1 = (aul)((pr)t2).bO()) != null && (cfr_renamed_1 = avn.b(cfr_renamed_1.e())).length() >= 2) {
            n2 = this.c().b(cfr_renamed_1.charAt(1));
        }
        float cfr_renamed_0 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float cfr_renamed_2 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float cfr_renamed_4 = (float)(n2 & 0xFF) / 255.0f;
        bfl.f();
        bfl.g(bqs.q);
        bfl.c(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, 1.0f);
        bfl.x();
        bfl.g(bqs.r);
        bfl.x();
        bfl.g(bqs.q);
        return true;
    }

    protected void e() {
        bfl.e();
        bfl.g(bqs.q);
        bfl.w();
        bfl.g(bqs.r);
        bfl.w();
        bfl.g(bqs.q);
    }

    protected void a(T t2, float f2, float f3, float f4, float f5, float f6, float f7) {
        boolean bl2 = !((pk)t2).ax();
        boolean bl3 = cfr_renamed_1 = !bl2 && !((pk)t2).f(ave.A().h);
        if (bl2 || cfr_renamed_1) {
            if (!this.c(t2)) {
                return;
            }
            if (cfr_renamed_1) {
                bfl.E();
                bfl.c(1.0f, 1.0f, 1.0f, 0.15f);
                bfl.a(false);
                bfl.l();
                bfl.b(770, 771);
                bfl.a(516, 0.003921569f);
            }
            this.f.a((pk)t2, f2, f3, f4, f5, f6, f7);
            if (cfr_renamed_1) {
                bfl.k();
                bfl.a(516, 0.1f);
                bfl.F();
                bfl.a(true);
            }
        }
    }

    protected boolean c(T t2, float f2) {
        return this.a(t2, f2, true);
    }

    protected boolean a(T t2, float f2, boolean bl2) {
        float f3 = ((pk)t2).c(f2);
        int cfr_renamed_0 = this.a(t2, f3, f2);
        boolean cfr_renamed_2 = (cfr_renamed_0 >> 24 & 0xFF) > 0;
        boolean bl3 = cfr_renamed_1 = ((pr)t2).au > 0 || ((pr)t2).ax > 0;
        if (cfr_renamed_2 || cfr_renamed_1) {
            if (!cfr_renamed_2 && !bl2) {
                return false;
            }
            bfl.g(bqs.q);
            bfl.w();
            GL11.glTexEnvi((int)8960, (int)8704, (int)bqs.t);
            GL11.glTexEnvi((int)8960, (int)bqs.y, (int)8448);
            GL11.glTexEnvi((int)8960, (int)bqs.z, (int)bqs.q);
            GL11.glTexEnvi((int)8960, (int)bqs.A, (int)bqs.v);
            GL11.glTexEnvi((int)8960, (int)bqs.C, (int)768);
            GL11.glTexEnvi((int)8960, (int)bqs.D, (int)768);
            GL11.glTexEnvi((int)8960, (int)bqs.F, (int)7681);
            GL11.glTexEnvi((int)8960, (int)bqs.G, (int)bqs.q);
            GL11.glTexEnvi((int)8960, (int)bqs.J, (int)770);
            bfl.g(bqs.r);
            bfl.w();
            GL11.glTexEnvi((int)8960, (int)8704, (int)bqs.t);
            GL11.glTexEnvi((int)8960, (int)bqs.y, (int)bqs.u);
            GL11.glTexEnvi((int)8960, (int)bqs.z, (int)bqs.w);
            GL11.glTexEnvi((int)8960, (int)bqs.A, (int)bqs.x);
            GL11.glTexEnvi((int)8960, (int)bqs.B, (int)bqs.w);
            GL11.glTexEnvi((int)8960, (int)bqs.C, (int)768);
            GL11.glTexEnvi((int)8960, (int)bqs.D, (int)768);
            GL11.glTexEnvi((int)8960, (int)bqs.E, (int)770);
            GL11.glTexEnvi((int)8960, (int)bqs.F, (int)7681);
            GL11.glTexEnvi((int)8960, (int)bqs.G, (int)bqs.x);
            GL11.glTexEnvi((int)8960, (int)bqs.J, (int)770);
            this.g.position(0);
            if (cfr_renamed_1) {
                this.g.put(1.0f);
                this.g.put(0.0f);
                this.g.put(0.0f);
                this.g.put(0.3f);
            } else {
                cfr_renamed_1 = (float)(cfr_renamed_0 >> 24 & 0xFF) / 255.0f;
                cfr_renamed_1 = (float)(cfr_renamed_0 >> 16 & 0xFF) / 255.0f;
                cfr_renamed_1 = (float)(cfr_renamed_0 >> 8 & 0xFF) / 255.0f;
                cfr_renamed_1 = (float)(cfr_renamed_0 & 0xFF) / 255.0f;
                this.g.put(cfr_renamed_1);
                this.g.put(cfr_renamed_1);
                this.g.put(cfr_renamed_1);
                this.g.put(1.0f - cfr_renamed_1);
            }
            this.g.flip();
            GL11.glTexEnv((int)8960, (int)8705, (FloatBuffer)this.g);
            bfl.g(bqs.s);
            bfl.w();
            bfl.i(e.b());
            GL11.glTexEnvi((int)8960, (int)8704, (int)bqs.t);
            GL11.glTexEnvi((int)8960, (int)bqs.y, (int)8448);
            GL11.glTexEnvi((int)8960, (int)bqs.z, (int)bqs.x);
            GL11.glTexEnvi((int)8960, (int)bqs.A, (int)bqs.r);
            GL11.glTexEnvi((int)8960, (int)bqs.C, (int)768);
            GL11.glTexEnvi((int)8960, (int)bqs.D, (int)768);
            GL11.glTexEnvi((int)8960, (int)bqs.F, (int)7681);
            GL11.glTexEnvi((int)8960, (int)bqs.G, (int)bqs.x);
            GL11.glTexEnvi((int)8960, (int)bqs.J, (int)770);
            bfl.g(bqs.q);
            return true;
        }
        return false;
    }

    protected void f() {
        bfl.g(bqs.q);
        bfl.w();
        GL11.glTexEnvi((int)8960, (int)8704, (int)bqs.t);
        GL11.glTexEnvi((int)8960, (int)bqs.y, (int)8448);
        GL11.glTexEnvi((int)8960, (int)bqs.z, (int)bqs.q);
        GL11.glTexEnvi((int)8960, (int)bqs.A, (int)bqs.v);
        GL11.glTexEnvi((int)8960, (int)bqs.C, (int)768);
        GL11.glTexEnvi((int)8960, (int)bqs.D, (int)768);
        GL11.glTexEnvi((int)8960, (int)bqs.F, (int)8448);
        GL11.glTexEnvi((int)8960, (int)bqs.G, (int)bqs.q);
        GL11.glTexEnvi((int)8960, (int)bqs.H, (int)bqs.v);
        GL11.glTexEnvi((int)8960, (int)bqs.J, (int)770);
        GL11.glTexEnvi((int)8960, (int)bqs.K, (int)770);
        bfl.g(bqs.r);
        GL11.glTexEnvi((int)8960, (int)8704, (int)bqs.t);
        GL11.glTexEnvi((int)8960, (int)bqs.y, (int)8448);
        GL11.glTexEnvi((int)8960, (int)bqs.C, (int)768);
        GL11.glTexEnvi((int)8960, (int)bqs.D, (int)768);
        GL11.glTexEnvi((int)8960, (int)bqs.z, (int)5890);
        GL11.glTexEnvi((int)8960, (int)bqs.A, (int)bqs.x);
        GL11.glTexEnvi((int)8960, (int)bqs.F, (int)8448);
        GL11.glTexEnvi((int)8960, (int)bqs.J, (int)770);
        GL11.glTexEnvi((int)8960, (int)bqs.G, (int)5890);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.g(bqs.s);
        bfl.x();
        bfl.i(0);
        GL11.glTexEnvi((int)8960, (int)8704, (int)bqs.t);
        GL11.glTexEnvi((int)8960, (int)bqs.y, (int)8448);
        GL11.glTexEnvi((int)8960, (int)bqs.C, (int)768);
        GL11.glTexEnvi((int)8960, (int)bqs.D, (int)768);
        GL11.glTexEnvi((int)8960, (int)bqs.z, (int)5890);
        GL11.glTexEnvi((int)8960, (int)bqs.A, (int)bqs.x);
        GL11.glTexEnvi((int)8960, (int)bqs.F, (int)8448);
        GL11.glTexEnvi((int)8960, (int)bqs.J, (int)770);
        GL11.glTexEnvi((int)8960, (int)bqs.G, (int)5890);
        bfl.g(bqs.q);
    }

    @Override
    protected void a(T t2, double d2, double d3, double d4) {
        bfl.b((float)d2, (float)d3, (float)d4);
    }

    protected void a(T t2, float f2, float f3, float f4) {
        bfl.b(180.0f - f3, 0.0f, 1.0f, 0.0f);
        if (((pr)t2).ax > 0) {
            cfr_renamed_1 = ((float)((pr)t2).ax + f4 - 1.0f) / 20.0f * 1.6f;
            if ((cfr_renamed_1 = ns.c(cfr_renamed_1)) > 1.0f) {
                cfr_renamed_1 = 1.0f;
            }
            bfl.b(cfr_renamed_1 * this.b(t2), 0.0f, 0.0f, 1.0f);
        } else {
            String string = a.a(((pk)t2).e_());
            if (string != null && (string.equals("Dinnerbone") || string.equals("Grumm")) && (!(t2 instanceof wn) || ((wn)t2).a(wo.a))) {
                bfl.b(0.0f, ((pr)t2).K + 0.1f, 0.0f);
                bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
            }
        }
    }

    protected float d(T t2, float f2) {
        return ((pr)t2).l(f2);
    }

    protected float b(T t2, float f2) {
        return (float)((pr)t2).W + f2;
    }

    protected void a(T t2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        for (blb<T> blb2 : this.h) {
            boolean bl2 = this.a(t2, f4, blb2.b());
            blb2.a(t2, f2, f3, f4, f5, f6, f7, f8);
            if (!bl2) continue;
            this.f();
        }
    }

    protected float b(T t2) {
        return 90.0f;
    }

    protected int a(T t2, float f2, float f3) {
        return 0;
    }

    protected void a(T t2, float f2) {
    }

    public void b(T t2, double d2, double d3, double d4) {
        if (!this.a(t2)) {
            return;
        }
        cfr_renamed_1 = ((pk)t2).h(this.b.c);
        float f2 = cfr_renamed_1 = ((pk)t2).av() ? 32.0f : 64.0f;
        if (cfr_renamed_1 >= (double)(cfr_renamed_1 * cfr_renamed_1)) {
            return;
        }
        String string = ((pk)t2).f_().d();
        float cfr_renamed_0 = 0.02666667f;
        bfl.a(516, 0.1f);
        if (((pk)t2).av()) {
            avn avn2 = this.c();
            bfl.E();
            bfl.b((float)d2, (float)d3 + ((pr)t2).K + 0.5f - (((pr)t2).j_() ? ((pr)t2).K / 2.0f : 0.0f), (float)d4);
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            bfl.b(-this.b.e, 0.0f, 1.0f, 0.0f);
            bfl.b(this.b.f, 1.0f, 0.0f, 0.0f);
            bfl.a(-0.02666667f, -0.02666667f, 0.02666667f);
            bfl.b(0.0f, 9.374999f, 0.0f);
            bfl.f();
            bfl.a(false);
            bfl.l();
            bfl.x();
            bfl.a(770, 771, 1, 0);
            int cfr_renamed_2 = avn2.a(string) / 2;
            bfx cfr_renamed_4 = bfx.a();
            bfd cfr_renamed_5 = cfr_renamed_4.c();
            cfr_renamed_5.a(7, bms.f);
            cfr_renamed_5.b((double)(-cfr_renamed_2 - 1), -1.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
            cfr_renamed_5.b((double)(-cfr_renamed_2 - 1), 8.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
            cfr_renamed_5.b((double)(cfr_renamed_2 + 1), 8.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
            cfr_renamed_5.b((double)(cfr_renamed_2 + 1), -1.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
            cfr_renamed_4.b();
            bfl.w();
            bfl.a(true);
            avn2.a(string, -avn2.a(string) / 2, 0, 0x20FFFFFF);
            bfl.e();
            bfl.k();
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            bfl.F();
        } else {
            this.a(t2, d2, d3 - (((pr)t2).j_() ? (double)(((pr)t2).K / 2.0f) : 0.0), d4, string, 0.02666667f, cfr_renamed_1);
        }
    }

    protected boolean a(T t22) {
        T t22;
        bew bew2 = ave.A().h;
        if (t22 instanceof wn && t22 != bew2) {
            auq auq2 = ((pr)t22).bO();
            cfr_renamed_1 = bew2.bO();
            if (auq2 != null) {
                auq.a a2 = auq2.i();
                switch (a2) {
                    case a: {
                        return true;
                    }
                    case b: {
                        return false;
                    }
                    case c: {
                        return cfr_renamed_1 == null || auq2.a(cfr_renamed_1);
                    }
                    case d: {
                        return cfr_renamed_1 == null || !auq2.a(cfr_renamed_1);
                    }
                }
                return true;
            }
        }
        return ave.v() && t22 != this.b.c && !((pk)t22).f(bew2) && ((pr)t22).l == null;
    }

    public void a(boolean bl2) {
        this.i = bl2;
    }

    @Override
    protected /* synthetic */ boolean b(pk pk2) {
        return this.a((pr)pk2);
    }

    @Override
    public /* synthetic */ void a(pk pk2, double d2, double d3, double d4) {
        this.b((pr)pk2, d2, d3, d4);
    }

    static {
        int[] nArray = e.e();
        for (int i2 = 0; i2 < 256; ++i2) {
            nArray[i2] = -1;
        }
        e.d();
    }
}

