/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bia
 *  bms
 *  cj
 *  jy
 *  ns
 *  org.lwjgl.opengl.GL11
 *  ps
 *  py
 *  um
 */
import net.badlion.a.LH;
import net.badlion.a.Xl;
import net.badlion.a.aEH;
import net.badlion.a.afa;
import net.badlion.a.ais;
import net.badlion.a.ap;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.util.ao;
import net.badlion.clientcommon.util.bS;
import net.badlion.clientcommon.util.h;
import org.lwjgl.opengl.GL11;

public abstract class biv<T extends pk> {
    private static final jy a = new jy("textures/misc/shadow.png");
    protected final biu b;
    public float c;
    public float d = 1.0f;

    protected biv(biu biu2) {
        this.b = biu2;
    }

    public boolean a(T t2, bia bia2, double d2, double d3, double d4) {
        if (!((pk)t2).h(d2, d3, d4)) {
            return false;
        }
        if (((pk)t2).ah) {
            return true;
        }
        aug aug2 = ((pk)t2).aR();
        if (aug2.b() || aug2.a() == 0.0) {
            aug2 = ((pk)t2).getRawBoundingBoxMirror().set(((pk)t2).s - 2.0, ((pk)t2).t - 2.0, ((pk)t2).u - 2.0, ((pk)t2).s + 2.0, ((pk)t2).t + 2.0, ((pk)t2).u + 2.0);
        }
        return bia2.a(aug2);
    }

    public void a(T t2, double d2, double d3, double d4, float f2, float f3) {
        this.a(t2, d2, d3, d4);
    }

    protected void a(T t2, double d2, double d3, double d4) {
        if (this.b(t2)) {
            this.a(t2, ((pk)t2).getCachedFormattedName(), d2, d3, d4, 64);
        }
    }

    protected boolean b(T t2) {
        return ((pk)t2).aO() && ((pk)t2).l_();
    }

    protected void a(T t2, double d2, double d3, double d4, String string, float f2, double d5) {
        this.a(t2, string, d2, d3, d4, 64);
    }

    protected abstract jy a(T var1);

    protected boolean c(T t2) {
        jy jy2 = this.a(t2);
        if (jy2 == null) {
            return false;
        }
        this.a(jy2);
        return true;
    }

    public void a(jy jy2) {
        this.b.a.a(jy2);
    }

    private void a(pk pk2, double d2, double d3, double d4, float f2) {
        if (db.getInstance().fC().ayv() && (pk2.F() == -100 || pk2.equals(ave.A().ac()))) {
            return;
        }
        bfl.f();
        bmh bmh2 = ave.A().T();
        bmi bmi2 = bmh2.a("minecraft:blocks/fire_layer_0");
        bmi bmi3 = bmh2.a("minecraft:blocks/fire_layer_1");
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        float f3 = pk2.J * 1.4f;
        bfl.a(f3, f3, f3);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        float f4 = 0.5f;
        float f5 = 0.0f;
        float f6 = pk2.K / f3;
        float f7 = (float)(pk2.t - pk2.aR().b);
        bfl.b(-this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(0.0f, 0.0f, -0.3f + (float)((int)f6) * 0.02f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        float f8 = 0.0f;
        int n2 = 0;
        bfd2.a(7, bms.g);
        while (f6 > 0.0f) {
            bmi bmi4 = n2 % 2 == 0 ? bmi2 : bmi3;
            this.a(bmh.g);
            float f9 = bmi4.e();
            float f10 = bmi4.g();
            float f11 = bmi4.f();
            float f12 = bmi4.h();
            if (n2 / 2 % 2 == 0) {
                float f13 = f11;
                f11 = f9;
                f9 = f13;
            }
            bfd2.b((double)(f4 - f5), (double)(0.0f - f7), (double)f8).a(f11, f12).d();
            bfd2.b((double)(-f4 - f5), (double)(0.0f - f7), (double)f8).a(f9, f12).d();
            bfd2.b((double)(-f4 - f5), (double)(1.4f - f7), (double)f8).a(f9, f10).d();
            bfd2.b((double)(f4 - f5), (double)(1.4f - f7), (double)f8).a(f11, f10).d();
            f6 -= 0.45f;
            f7 -= 0.45f;
            f4 *= 0.9f;
            f8 += 0.03f;
            ++n2;
        }
        bfx2.b();
        bfl.F();
        bfl.e();
    }

    private void c(pk pk2, double d2, double d3, double d4, float f2, float f3) {
        if (db.getInstance().fC().ayv() && (pk2.F() == -100 || pk2.equals(ave.A().ac()))) {
            return;
        }
        bfl.l();
        bfl.b(770, 771);
        this.b.a.a(a);
        adm adm2 = this.a();
        bfl.a(false);
        float f4 = this.c;
        if (pk2 instanceof ps) {
            ps ps2 = (ps)pk2;
            f4 *= ps2.bT();
            if (ps2.j_()) {
                f4 *= 0.5f;
            }
        }
        if (ais.s(pk2.getBadlionEntity())) {
            float f5 = ais.t(pk2.getBadlionEntity());
            f4 *= f5;
        }
        double d5 = pk2.P + (pk2.s - pk2.P) * (double)f3;
        double d6 = pk2.Q + (pk2.t - pk2.Q) * (double)f3;
        double d7 = pk2.R + (pk2.u - pk2.R) * (double)f3;
        int n2 = ns.c((double)(d5 - (double)f4));
        int n3 = ns.c((double)(d5 + (double)f4));
        int n4 = ns.c((double)(d6 - (double)f4));
        int n5 = ns.c((double)d6);
        int n6 = ns.c((double)(d7 - (double)f4));
        int n7 = ns.c((double)(d7 + (double)f4));
        double d8 = d2 - d5;
        double d9 = d3 - d6;
        double d10 = d4 - d7;
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.i);
        for (cj cj2 : cj.b((cj)new cj(n2, n4, n6), (cj)new cj(n3, n5, n7))) {
            afh afh2 = adm2.getBlockState(cj2.n(), cj2.o() - 1, cj2.p()).c();
            if (afh2.b() == -1 || adm2.l(cj2) <= 3) continue;
            this.a(afh2, d2, d3, d4, cj2, f2, f4, d8, d9, d10);
        }
        bfx2.b();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.k();
        bfl.a(true);
    }

    private adm a() {
        return this.b.b;
    }

    private void a(afh afh2, double d2, double d3, double d4, cj cj2, float f2, float f3, double d5, double d6, double d7) {
        if (afh2.d()) {
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            double d8 = ((double)f2 - (d3 - ((double)cj2.o() + d6)) / 2.0) * 0.5 * (double)this.a().o(cj2);
            if (d8 >= 0.0) {
                if (d8 > 1.0) {
                    d8 = 1.0;
                }
                double d9 = (double)cj2.n() + afh2.B() + d5;
                double d10 = (double)cj2.n() + afh2.C() + d5;
                double d11 = (double)cj2.o() + afh2.D() + d6 + 0.015625;
                double d12 = (double)cj2.p() + afh2.F() + d7;
                double d13 = (double)cj2.p() + afh2.G() + d7;
                float f4 = (float)((d2 - d9) / 2.0 / (double)f3 + 0.5);
                float f5 = (float)((d2 - d10) / 2.0 / (double)f3 + 0.5);
                float f6 = (float)((d4 - d12) / 2.0 / (double)f3 + 0.5);
                float f7 = (float)((d4 - d13) / 2.0 / (double)f3 + 0.5);
                bfd2.b(d9, d11, d12).a(f4, f6).a(1.0f, 1.0f, 1.0f, (float)d8).d();
                bfd2.b(d9, d11, d13).a(f4, f7).a(1.0f, 1.0f, 1.0f, (float)d8).d();
                bfd2.b(d10, d11, d13).a(f5, f7).a(1.0f, 1.0f, 1.0f, (float)d8).d();
                bfd2.b(d10, d11, d12).a(f5, f6).a(1.0f, 1.0f, 1.0f, (float)d8).d();
            }
        }
    }

    public static void a(aug aug2, double d2, double d3, double d4) {
        bfl.x();
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfd2.c(d2, d3, d4);
        bfd2.a(7, bms.h);
        bfd2.b(aug2.a, aug2.e, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        bfd2.b(aug2.d, aug2.e, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        bfd2.b(aug2.d, aug2.b, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        bfd2.b(aug2.a, aug2.b, aug2.c).c(0.0f, 0.0f, -1.0f).d();
        bfd2.b(aug2.a, aug2.b, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        bfd2.b(aug2.d, aug2.b, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        bfd2.b(aug2.d, aug2.e, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        bfd2.b(aug2.a, aug2.e, aug2.f).c(0.0f, 0.0f, 1.0f).d();
        bfd2.b(aug2.a, aug2.b, aug2.c).c(0.0f, -1.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.b, aug2.c).c(0.0f, -1.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.b, aug2.f).c(0.0f, -1.0f, 0.0f).d();
        bfd2.b(aug2.a, aug2.b, aug2.f).c(0.0f, -1.0f, 0.0f).d();
        bfd2.b(aug2.a, aug2.e, aug2.f).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.e, aug2.f).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.e, aug2.c).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b(aug2.a, aug2.e, aug2.c).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b(aug2.a, aug2.b, aug2.f).c(-1.0f, 0.0f, 0.0f).d();
        bfd2.b(aug2.a, aug2.e, aug2.f).c(-1.0f, 0.0f, 0.0f).d();
        bfd2.b(aug2.a, aug2.e, aug2.c).c(-1.0f, 0.0f, 0.0f).d();
        bfd2.b(aug2.a, aug2.b, aug2.c).c(-1.0f, 0.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.b, aug2.c).c(1.0f, 0.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.e, aug2.c).c(1.0f, 0.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.e, aug2.f).c(1.0f, 0.0f, 0.0f).d();
        bfd2.b(aug2.d, aug2.b, aug2.f).c(1.0f, 0.0f, 0.0f).d();
        bfx2.b();
        bfd2.c(0.0, 0.0, 0.0);
        bfl.w();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(pk pk2, double d2, double d3, double d4, float f2, float f3) {
        if (this.b.g != null) {
            double d5;
            float f4;
            if (this.b.g.W && this.c > 0.0f && !pk2.ax() && this.b.a() && (f4 = (float)((1.0 - (d5 = this.b.b(pk2.s, pk2.t, pk2.u)) / 256.0) * (double)this.d)) > 0.0f) {
                this.c(pk2, d2, d3, d4, f4, f3);
            }
            boolean bl2 = false;
            if (ais.s(pk2.getBadlionEntity())) {
                float f5 = ais.t(pk2.getBadlionEntity());
                bfl.E();
                bfl.b(d2, d3, d4);
                bfl.a(f5, f5, f5);
                bfl.b(-d2, -d3, -d4);
                bl2 = true;
            }
            try {
                if (!(!pk2.aJ() || pk2 instanceof wn && ((wn)pk2).v())) {
                    if (Wrapper.getInstance().getActiveModProfile().getPackTweaks().aru() && pk2 instanceof py) {
                        return;
                    }
                    this.a(pk2, d2, d3, d4, f3);
                }
            }
            finally {
                if (bl2) {
                    bfl.F();
                }
            }
        }
    }

    public avn c() {
        return this.b.c();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void a(T t2, String string, double d2, double d3, double d4, int n2) {
        boolean bl2;
        afa afa2 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (afa2.o(((pk)t2).getBadlionEntity())) {
            return;
        }
        if (t2 instanceof wn && ((wn)t2).controller.cB() && Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue().booleanValue()) {
            return;
        }
        float f2 = 1.0f;
        if (ais.s(((pk)t2).getBadlionEntity())) {
            f2 = ais.t(((pk)t2).getBadlionEntity());
        }
        if (bl2 = t2 instanceof wn) {
            String string2 = ((pk)t2).getCachedFormattedName();
            bl2 = string2 == string || string.contains(string2);
        }
        int n3 = aEH.getExtraTagWidth(((pk)t2).getBadlionEntity(), afa2.isBadlionFont(), bl2);
        boolean bl3 = bl2 && ((pk)t2).aK().equals(afa.awU()) && afa2.awJ().isEnabled();
        double d5 = ((pk)t2).h(this.b.c);
        if (d5 <= (double)(n2 * n2)) {
            bS<eu> bS2 = ((pk)t2).renderNameCache;
            ao<eu> ao2 = ((pk)t2).rewriteCache;
            boolean bl4 = false;
            if (t2 instanceof um && db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.aUZ() && ((pk)t2).l_() && ave.A().h != null && ((pk)t2).h(ave.A().h) < 70.0) {
                bl4 = true;
            }
            if (!afa2.isBadlionFont() && db.kG.a(((pk)t2).nameTagHolder.aBu)) {
                int n4 = -1;
                bS2.t(string, bl4);
                ao2.O(bS2.bBg());
                boolean bl5 = h.cCx;
                h.cCx = true;
                int n5 = ao2.getWidth();
                h.cCx = bl5;
                db.kG.a(((pk)t2).aK(), ((pk)t2).nameTagHolder.aBu, ao2.bBh(), d2, d3 + (double)(((pk)t2).K * f2) + 0.5, d4, t2 instanceof wn, n5 + n3 * 2, n4, bl2);
            } else {
                int n6;
                avn avn2 = this.c();
                float f3 = 1.6f;
                float f4 = 0.016666668f * f3;
                bfl.E();
                bfl.b((float)d2 + 0.0f, (float)d3 + ((pk)t2).K * f2 + 0.5f, (float)d4);
                GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                bfl.b(-db.minecraft.getRenderManager().getPlayerViewY(), 0.0f, 1.0f, 0.0f);
                bfl.b(db.minecraft.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
                bfl.a(-f4, -f4, f4);
                bfl.f();
                bfl.a(false);
                bfl.i();
                bfl.l();
                bfl.a(770, 771, 1, 0);
                bfl.a(516, 0.0f);
                bfx bfx2 = bfx.a();
                bfd bfd2 = bfx2.c();
                int n7 = 0;
                if (string.equals("deadmau5")) {
                    n7 = -10;
                }
                bS2.t(string, bl4);
                ao2.O(bS2.bBg());
                Xl xl2 = ao2.bBh();
                string = ao2.bBk();
                int n8 = avn2.a(string) / 2 + n3;
                LH.f(((pk)t2).aK());
                try {
                    int n9 = m.apc = ((pk)t2).nametagTextColor == null ? -1 : ((pk)t2).nametagTextColor.brc();
                    if (t2 instanceof wn) {
                        if (m.a(((pk)t2).aK(), xl2)) {
                            bfl.F();
                            if (!db.kG.a(null)) {
                                bfl.f();
                                ap.b((wn)t2, db.minecraft.UR().ake());
                                bfl.e();
                                db.minecraft.Va().dK(true);
                            }
                            return;
                        }
                    } else if (m.e(xl2)) {
                        bfl.F();
                        return;
                    }
                }
                finally {
                    m.apc = -1;
                }
                int n10 = -n8 - 1;
                int n11 = -1 + n7;
                int n12 = n8 + 1;
                int n13 = 8 + n7;
                if (t2 instanceof wn) {
                    LH.bC(0.125f);
                    LH.a(null, n10, n12, n11, n13);
                    LH.Mo();
                    bfl.j();
                    bfl.a(true);
                    LH.a(null, n10, n12, n11, n13);
                    bfl.w();
                    bfl.i();
                }
                LH.f(null);
                if (afa2.isEnabled()) {
                    if (afa2.awQ()) {
                        gI.b((float)n10, (float)n11, (float)(n12 - n10), (float)(n13 - n11), 1.0f, afa2.Ic());
                    } else {
                        db.iY.a(n10, n11, n12, n13, afa2.Ic());
                    }
                } else {
                    bfl.x();
                    bfd2.a(7, bms.f);
                    bfd2.b((double)n10, (double)n11, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfd2.b((double)n10, (double)n13, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfd2.b((double)n12, (double)n13, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfd2.b((double)n12, (double)n11, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfx2.b();
                }
                boolean bl6 = afa2.awH();
                int n14 = -1;
                int n15 = 0x20FFFFFF;
                if (bl3) {
                    n14 = afa2.awJ().brc();
                    n15 = n14 & 0xFFFFFF | 0x20000000;
                }
                avn2.rendering3D = true;
                bfl.w();
                float f5 = (float)(-avn2.a(string)) / 2.0f + (float)n3;
                int n16 = ((pk)t2).nametagTextColor == null ? n14 : ((pk)t2).nametagTextColor.brc();
                int n17 = n6 = ((pk)t2).nametagTextColor == null ? n15 : ((pk)t2).nametagTextColor.brc() & 0xFFFFFF | 0x20000000;
                if (!bl3 || !m.a(string, f5, n7, bl6, n14, n16, false)) {
                    avn2.a(string, f5, (float)n7, n6, bl6);
                    bfl.j();
                    bfl.a(true);
                    avn2.a(string, f5, (float)n7, n16, bl6);
                }
                bfl.e();
                bfl.k();
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                bfl.F();
                avn2.rendering3D = false;
                if (bl2 && !db.kG.a(null)) {
                    bfl.f();
                    ap.b((wn)t2, db.minecraft.UR().ake());
                    bfl.e();
                    db.minecraft.Va().dK(true);
                }
                bfl.a(516, 0.1f);
            }
        }
    }

    public biu d() {
        return this.b;
    }
}

