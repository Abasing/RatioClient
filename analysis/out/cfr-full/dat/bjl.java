/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  auq
 *  auq$a
 *  avd
 *  blb
 *  bms
 *  com.google.common.collect.Lists
 *  ns
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  wo
 */
import com.google.common.collect.Lists;
import java.nio.FloatBuffer;
import java.util.List;
import net.badlion.a.LH;
import net.badlion.a.MC;
import net.badlion.a.R;
import net.badlion.a.aQu;
import net.badlion.a.afa;
import net.badlion.a.afn;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.bC;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class bjl<T extends pr>
extends biv<T> {
    private static final Logger a = LogManager.getLogger();
    private static final blz e = new blz(16, 16);
    protected bbo f;
    protected FloatBuffer g = avd.h((int)4);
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
        float f5;
        for (f5 = f3 - f2; f5 < -180.0f; f5 += 360.0f) {
        }
        while (f5 >= 180.0f) {
            f5 -= 360.0f;
        }
        return f2 + f4 * f5;
    }

    public void C_() {
    }

    @Override
    public void a(T t2, double d2, double d3, double d4, float f2, float f3) {
        boolean bl2 = !((pk)t2).ax();
        boolean bl3 = !bl2 && !((pk)t2).f(ave.A().h);
        boolean bl4 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isFalse() || bl2 || bl3;
        bl4 = true;
        if (bl4) {
            float f4;
            MC mC2 = ((pr)t2).renderInstance;
            if (mC2 != null) {
                mC2.de(bl3);
            }
            bfl.E();
            if (ais.s(((pr)t2).getBadlionEntity())) {
                f4 = ais.t(((pr)t2).getBadlionEntity());
                bfl.b(d2, d3, d4);
                bfl.a(f4, f4, f4);
                bfl.b(-d2, -d3, -d4);
            }
            bfl.p();
            this.f.p = this.d(t2, f3);
            this.f.q = ((pk)t2).au();
            this.f.r = ((pr)t2).j_();
            try {
                float f5;
                f4 = this.a(((pr)t2).aJ, ((pr)t2).aI, f3);
                float f6 = this.a(((pr)t2).aL, ((pr)t2).aK, f3);
                float f7 = f6 - f4;
                if (((pk)t2).au() && ((pr)t2).m instanceof pr) {
                    pr pr2 = (pr)((pr)t2).m;
                    f4 = this.a(pr2.aJ, pr2.aI, f3);
                    f7 = f6 - f4;
                    f5 = ns.g((float)f7);
                    if (f5 < -85.0f) {
                        f5 = -85.0f;
                    }
                    if (f5 >= 85.0f) {
                        f5 = 85.0f;
                    }
                    f4 = f6 - f5;
                    if (f5 * f5 > 2500.0f) {
                        f4 += f5 * 0.2f;
                    }
                }
                float f8 = ((pr)t2).B + (((pr)t2).z - ((pr)t2).B) * f3;
                this.a(t2, d2, d3, d4);
                f5 = this.b(t2, f3);
                this.a(t2, f5, f4, f3);
                bfl.B();
                bfl.a(-1.0f, -1.0f, 1.0f);
                this.a(t2, f3);
                float f9 = 0.0625f;
                bfl.b(0.0f, -1.5078125f, 0.0f);
                float f10 = ((pr)t2).aA + (((pr)t2).aB - ((pr)t2).aA) * f3;
                float f11 = ((pr)t2).aC - ((pr)t2).aB * (1.0f - f3);
                if (((pr)t2).j_()) {
                    f11 *= 3.0f;
                }
                if (f10 > 1.0f) {
                    f10 = 1.0f;
                }
                bfl.d();
                this.f.a((pr)t2, f11, f10, f3);
                this.f.a(f11, f10, f5, f7, f8, 0.0625f, (pk)t2);
                if (this.i) {
                    boolean bl5 = this.c(t2);
                    this.a(t2, f11, f10, f5, f7, f8, 0.0625f);
                    if (bl5) {
                        this.e();
                    }
                } else {
                    boolean bl6 = this.c(t2, f3);
                    this.a(t2, f11, f10, f5, f7, f8, 0.0625f);
                    if (bl6) {
                        this.f();
                    }
                    bfl.a(true);
                    if (!(t2 instanceof wn) || !((wn)t2).v()) {
                        this.a(t2, f11, f10, f3, f5, f7, f8, 0.0625f);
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
        }
        if (!this.i) {
            super.a(t2, d2, d3, d4, f2, f3);
        }
    }

    @Override
    protected boolean c(T t2) {
        int n2 = 0xFFFFFF;
        if (t2 instanceof wn) {
            String string;
            aul aul2 = (aul)((pr)t2).bO();
            if (aul2 != null && (string = avn.b(aul2.e())).length() >= 2) {
                n2 = this.c().b(string.charAt(1));
            }
            n2 = ais.bhn.a(((wn)t2).getBadlionEntity(), n2);
        }
        float f2 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n2 & 0xFF) / 255.0f;
        bfl.f();
        bfl.g(bqs.q);
        bfl.c(f2, f3, f4, 1.0f);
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
        boolean bl2;
        boolean bl3 = !((pk)t2).ax();
        boolean bl4 = bl2 = !bl3 && !((pk)t2).f(ave.A().h);
        if (bl3 || bl2) {
            if (!this.c(t2)) {
                return;
            }
            if (bl2) {
                bfl.E();
                bfl.c(1.0f, 1.0f, 1.0f, 0.15f);
                bfl.a(false);
                bfl.l();
                bfl.b(770, 771);
                bfl.a(516, 0.003921569f);
            }
            this.f.a((pk)t2, f2, f3, f4, f5, f6, f7);
            if (bl2) {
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
        boolean bl3;
        float f3 = ((pk)t2).c(f2);
        int n2 = this.a(t2, f3, f2);
        boolean bl4 = (n2 >> 24 & 0xFF) > 0;
        boolean bl5 = bl3 = ((pr)t2).au > 0 || ((pr)t2).ax > 0;
        if (!(bl4 || bl3 || R.shouldRecolorEntity(t2))) {
            return false;
        }
        if (!(bl4 || bl2 || R.shouldRecolorEntity(t2))) {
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
        if (bl3) {
            U u2 = db.getInstance().getWrapper().getActiveModProfile().getHitColor().beS();
            float f4 = u2.getRed();
            float f5 = u2.getGreen();
            float f6 = u2.getBlue();
            float f7 = u2.getAlpha();
            if (R.shouldRecolorEntity(t2) && (((pr)t2).getBadlionEntity().WQ() || ((pr)t2).getBadlionEntity().WR() || ((pr)t2).getBadlionEntity().WT())) {
                U u3 = ais.bhF.aGT().get(((pk)t2).F()).Ay();
                f4 = (float)((double)f4 * 0.1 + (double)u3.getRed() * 0.9);
                f5 = (float)((double)f5 * 0.1 + (double)u3.getGreen() * 0.9);
                f6 = (float)((double)f6 * 0.1 + (double)u3.getBlue() * 0.9);
                f7 = (float)((double)f7 * 0.1 + (double)u3.getAlpha() * 0.9);
            }
            this.g.put(f4 / 255.0f);
            this.g.put(f5 / 255.0f);
            this.g.put(f6 / 255.0f);
            this.g.put(f7 / 255.0f);
        } else if (R.shouldRecolorEntity(t2)) {
            bC bC2 = db.getInstance().getActiveModProfile().getReachDisplay();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (((pr)t2).getBadlionEntity().WQ() || ((pr)t2).getBadlionEntity().WR() || ((pr)t2).getBadlionEntity().WT()) {
                R.setBufferColor(this.g, ais.bhF.aGT().get(((pk)t2).F()).Ay());
            } else if (((pr)t2).getBadlionEntity().WU() && ais2.aDe()) {
                R.setBufferColor(this.g, ais2.batColor.Ay());
            } else if (bC2.c(((pr)t2).getBadlionEntity())) {
                R.setBufferColor(this.g, bC2.Ie().Ay());
            }
        } else {
            float f8 = (float)(n2 >> 24 & 0xFF) / 255.0f;
            float f9 = (float)(n2 >> 16 & 0xFF) / 255.0f;
            float f10 = (float)(n2 >> 8 & 0xFF) / 255.0f;
            float f11 = (float)(n2 & 0xFF) / 255.0f;
            this.g.put(f9);
            this.g.put(f10);
            this.g.put(f11);
            this.g.put(1.0f - f8);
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
            float f5 = ((float)((pr)t2).ax + f4 - 1.0f) / 20.0f * 1.6f;
            if ((f5 = ns.c((float)f5)) > 1.0f) {
                f5 = 1.0f;
            }
            bfl.b(f5 * this.b(t2), 0.0f, 0.0f, 1.0f);
        } else {
            String string = a.a((String)((pk)t2).e_());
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

    public void a(T t2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        List<blb<T>> list = this.h;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            blb<T> blb2 = list.get(i2);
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(T t2, double d2, double d3, double d4) {
        afa afa2 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (afa2.o(((pr)t2).getBadlionEntity())) {
            return;
        }
        if (t2 instanceof wn && ((wn)t2).controller.cB() && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue().booleanValue()) {
            return;
        }
        float f2 = 1.0f;
        boolean bl2 = ais.s(((pr)t2).getBadlionEntity());
        if (bl2) {
            f2 = ais.t(((pr)t2).getBadlionEntity());
        }
        if (this.a(t2)) {
            float f3;
            double d5 = ((pk)t2).h(this.b.c);
            float f4 = f3 = ((pk)t2).av() ? 32.0f : 64.0f;
            if (d5 < (double)(f3 * f3)) {
                eu eu2 = ((pk)t2).f_();
                String string = afn.nickManager.apply(((pk)t2).getCachedFormattedName());
                float f5 = 0.02666667f;
                bfl.a(516, 0.0f);
                if (((pk)t2).av()) {
                    boolean bl3;
                    int n2;
                    avn avn2 = this.c();
                    bfl.E();
                    bfl.b((float)d2, (float)d3 + ((pr)t2).K * f2 + 0.5f - (((pr)t2).j_() ? ((pr)t2).K * f2 / 2.0f : 0.0f), (float)d4);
                    GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    bfl.b(-db.minecraft.getRenderManager().getPlayerViewY(), 0.0f, 1.0f, 0.0f);
                    bfl.b(db.minecraft.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
                    bfl.a(-0.02666667f, -0.02666667f, 0.02666667f);
                    bfl.b(0.0f, 9.374999f, 0.0f);
                    bfl.f();
                    bfl.a(false);
                    bfl.l();
                    bfl.x();
                    bfl.a(770, 771, 1, 0);
                    if (m.a(new aQu(eu2), null, false)) {
                        bfl.F();
                        return;
                    }
                    int n3 = avn2.a(string) / 2;
                    boolean bl4 = db.kG.a(((pr)t2).nameTagHolder.aBu);
                    if (bl4) {
                        n2 = net.badlion.clientcommon.util.h.cCx;
                        try {
                            net.badlion.clientcommon.util.h.cCx = true;
                            n3 = avn2.a(string) / 2;
                        }
                        finally {
                            net.badlion.clientcommon.util.h.cCx = n2;
                        }
                    }
                    n2 = -n3 - 1;
                    int n4 = -1;
                    int n5 = n3 + 1;
                    int n6 = 8;
                    if (t2 instanceof wn) {
                        LH.bC(0.125f);
                        LH.a(null, n2, n5, n4, n6);
                        LH.Mo();
                    }
                    if (afa2.isEnabled()) {
                        if (afa2.awQ()) {
                            gI.b((float)n2, (float)n4, (float)(n5 - n2), (float)(n6 - n4), 1.0f, afa2.Ic());
                        } else {
                            db.iY.a(n2, n4, n5, n6, afa2.Ic());
                        }
                    } else {
                        bfx bfx2 = bfx.a();
                        bfd bfd2 = bfx2.c();
                        bfd2.a(7, bms.f);
                        bfd2.b((double)n2, (double)n4, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                        bfd2.b((double)n2, (double)n6, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                        bfd2.b((double)n5, (double)n6, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                        bfd2.b((double)n5, (double)n4, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                        bfx2.b();
                    }
                    boolean bl5 = afa2.awH();
                    avn2.rendering3D = true;
                    bfl.w();
                    boolean bl6 = bl3 = ((pk)t2).aK().equals(afa.awU()) && afa2.awJ().isEnabled();
                    if (!bl3 || !m.a(string, -n3, 0, bl5, afa2.awJ().brc(), 0x20FFFFFF, true)) {
                        int n7 = 0x20FFFFFF;
                        if (bl3) {
                            n7 = afa2.awJ().brc() & 0xFFFFFF | 0x20000000;
                        }
                        if (bl4) {
                            boolean bl7 = net.badlion.clientcommon.util.h.cCx;
                            try {
                                net.badlion.clientcommon.util.h.cCx = true;
                                avn2.a(string, (float)(-n3), 0.0f, n7, bl5);
                            }
                            finally {
                                net.badlion.clientcommon.util.h.cCx = bl7;
                            }
                        } else {
                            avn2.a(string, (float)(-n3), 0.0f, n7, bl5);
                        }
                    }
                    avn2.rendering3D = false;
                    bfl.e();
                    bfl.k();
                    bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                    bfl.F();
                } else {
                    this.a(t2, d2, d3 - (((pr)t2).j_() ? (double)(((pr)t2).K * f2 / 2.0f) : 0.0), d4, string, 0.02666667f, d5);
                }
                bfl.a(516, 0.1f);
            }
        }
    }

    protected boolean a(T t2) {
        bew bew2 = ave.A().h;
        if (t2 instanceof wn && t2 != bew2) {
            auq auq2 = ((pr)t2).bO();
            auq auq3 = bew2.bO();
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
                        return auq3 == null || auq2.a(auq3);
                    }
                    case d: {
                        return auq3 == null || !auq2.a(auq3);
                    }
                }
                return true;
            }
        }
        return !db.getInstance().getWrapper().getActiveModProfile().getNameTags().o(((pr)t2).getBadlionEntity()) && t2 != this.b.c && !((pk)t2).f(bew2) && ((pr)t2).l == null;
    }

    public void a(boolean bl2) {
        this.i = bl2;
    }

    public List<blb<T>> getLayerRenderers() {
        return this.h;
    }

    public void superSuperRender(T t2, double d2, double d3, double d4, float f2, float f3) {
        if (!this.i) {
            super.a(t2, d2, d3, d4, f2, f3);
        }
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

