/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aba
 *  adf
 *  alz
 *  arm
 *  atg
 *  avc
 *  bgr$b
 *  bms
 *  cj
 *  jy
 *  ns
 *  org.lwjgl.opengl.GL11
 *  zy
 */
import net.badlion.a.G;
import net.badlion.a.abh;
import net.badlion.a.agf;
import net.badlion.a.ahV;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.aF;
import org.lwjgl.opengl.GL11;

public class bfn {
    private static final jy a = new jy("textures/map/map_background.png");
    private static final jy b = new jy("textures/misc/underwater.png");
    private final ave c;
    private zx d;
    public float e;
    private float f;
    private final biu g;
    private final bjh h;
    private int i = -1;

    public bfn(ave ave2) {
        this.c = ave2;
        this.g = ave2.af();
        this.h = ave2.ag();
    }

    public void a(pr pr2, zx zx2, bgr.b b2) {
        if (b2 == bgr.b.c && agf.D(pr2)) {
            return;
        }
        if (zx2 != null) {
            zw zw2 = zx2.b();
            afh afh2 = afh.a(zw2);
            bfl.E();
            if (this.h.a(zx2)) {
                bfl.a(2.0f, 2.0f, 2.0f);
                if (this.a(afh2)) {
                    bfl.a(false);
                }
            }
            this.h.a(zx2, pr2, b2);
            if (this.a(afh2)) {
                bfl.a(true);
            }
            bfl.F();
        }
    }

    private boolean a(afh afh2) {
        return afh2 != null && afh2.m() == adf.d;
    }

    private void a(float f2, float f3) {
        bfl.E();
        bfl.b(f2, 1.0f, 0.0f, 0.0f);
        bfl.b(f3, 0.0f, 1.0f, 0.0f);
        avc.b();
        bfl.F();
    }

    private void a(bet bet2) {
        int n2 = this.c.f.b(new cj(bet2.s, bet2.t + (double)bet2.aS(), bet2.u), 0);
        float f2 = n2 & 0xFFFF;
        float f3 = n2 >> 16;
        bqs.a(bqs.r, f2, f3);
        aF.cGd.x = n2 & 0xFFFF;
        aF.cGd.y = n2 >> 16;
    }

    private void a(bew bew2, float f2) {
        float f3 = bew2.i + (bew2.g - bew2.i) * f2;
        float f4 = bew2.h + (bew2.f - bew2.h) * f2;
        bfl.b((bew2.z - f3) * 0.1f, 1.0f, 0.0f, 0.0f);
        bfl.b((bew2.y - f4) * 0.1f, 0.0f, 1.0f, 0.0f);
    }

    private float c(float f2) {
        float f3 = 1.0f - f2 / 45.0f + 0.1f;
        f3 = ns.a((float)f3, (float)0.0f, (float)1.0f);
        f3 = -ns.b((float)(f3 * (float)Math.PI)) * 0.5f + 0.5f;
        return f3;
    }

    private void a(bln bln2) {
        bfl.E();
        bfl.b(54.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(64.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(-62.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(0.25f, -0.85f, 0.75f);
        bln2.b(this.c.h);
        bfl.F();
    }

    private void b(bln bln2) {
        bfl.E();
        bfl.b(92.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(45.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(41.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(-0.3f, -1.1f, 0.45f);
        bln2.c(this.c.h);
        bfl.F();
    }

    private void b(bet bet2) {
        this.c.P().a(bet2.i());
        biv biv2 = this.g.a(this.c.h);
        bln bln2 = (bln)biv2;
        if (!bet2.ax()) {
            bfl.p();
            this.a(bln2);
            this.b(bln2);
            bfl.o();
        }
    }

    private void a(bet bet2, float f2, float f3, float f4) {
        float f5 = -0.4f * ns.a((float)(ns.c((float)f4) * (float)Math.PI));
        float f6 = 0.2f * ns.a((float)(ns.c((float)f4) * (float)Math.PI * 2.0f));
        float f7 = -0.2f * ns.a((float)(f4 * (float)Math.PI));
        bfl.b(f5, f6, f7);
        float f8 = this.c(f2);
        bfl.b(0.0f, 0.04f, -0.72f);
        bfl.b(0.0f, f3 * -1.2f, 0.0f);
        bfl.b(0.0f, f8 * -0.5f, 0.0f);
        bfl.b(90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(f8 * -85.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(0.0f, 1.0f, 0.0f, 0.0f);
        this.b(bet2);
        float f9 = ns.a((float)(f4 * f4 * (float)Math.PI));
        float f10 = ns.a((float)(ns.c((float)f4) * (float)Math.PI));
        bfl.b(f9 * -20.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(f10 * -20.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(f10 * -80.0f, 1.0f, 0.0f, 0.0f);
        bfl.a(0.38f, 0.38f, 0.38f);
        bfl.b(90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(0.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(-1.0f, -1.0f, 0.0f);
        bfl.a(0.015625f, 0.015625f, 0.015625f);
        this.c.P().a(a);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)-1.0f);
        bfd2.a(7, bms.g);
        bfd2.b(-7.0, 135.0, 0.0).a(0.0, 1.0).d();
        bfd2.b(135.0, 135.0, 0.0).a(1.0, 1.0).d();
        bfd2.b(135.0, -7.0, 0.0).a(1.0, 0.0).d();
        bfd2.b(-7.0, -7.0, 0.0).a(0.0, 0.0).d();
        bfx2.b();
        atg atg2 = zy.bd.a(this.d, this.c.f);
        if (atg2 != null) {
            this.c.o.k().a(atg2, false);
        }
    }

    private void a(bet bet2, float f2, float f3) {
        float f4 = -0.3f * ns.a((float)(ns.c((float)f3) * (float)Math.PI));
        float f5 = 0.4f * ns.a((float)(ns.c((float)f3) * (float)Math.PI * 2.0f));
        float f6 = -0.4f * ns.a((float)(f3 * (float)Math.PI));
        bfl.b(f4, f5, f6);
        bfl.b(0.64000005f, -0.6f, -0.71999997f);
        bfl.b(0.0f, f2 * -0.6f, 0.0f);
        bfl.b(45.0f, 0.0f, 1.0f, 0.0f);
        float f7 = ns.a((float)(f3 * f3 * (float)Math.PI));
        float f8 = ns.a((float)(ns.c((float)f3) * (float)Math.PI));
        bfl.b(f8 * 70.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(f7 * -20.0f, 0.0f, 0.0f, 1.0f);
        this.c.P().a(bet2.i());
        bfl.b(-1.0f, 3.6f, 3.5f);
        bfl.b(120.0f, 0.0f, 0.0f, 1.0f);
        bfl.b(200.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(-135.0f, 0.0f, 1.0f, 0.0f);
        bfl.a(1.0f, 1.0f, 1.0f);
        bfl.b(5.6f, 0.0f, 0.0f);
        biv biv2 = this.g.a(bet2);
        bfl.p();
        bln bln2 = (bln)biv2;
        bln2.b(bet2);
        bfl.o();
    }

    private void d(float f2) {
        G.doItemSwingTransformations(f2);
    }

    private void a(bet bet2, float f2) {
        G.doEatTransformations();
        float f3 = (float)bet2.bR() - f2 + 1.0f;
        float f4 = f3 / (float)this.d.l();
        float f5 = ns.e((float)(ns.b((float)(f3 / 4.0f * (float)Math.PI)) * 0.1f));
        if (f4 >= 0.8f) {
            f5 = 0.0f;
        }
        bfl.b(0.0f, f5, 0.0f);
        float f6 = 1.0f - (float)Math.pow(f4, 27.0);
        bfl.b(f6 * 0.6f, f6 * -0.5f, f6 * 0.0f);
        bfl.b(f6 * 90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(f6 * 10.0f, 1.0f, 0.0f, 0.0f);
        bfl.b(f6 * 30.0f, 0.0f, 0.0f, 1.0f);
    }

    private void b(float f2, float f3) {
        abh abh2 = db.getInstance().getActiveModProfile().getItemSize();
        if (abh2.isEnabled()) {
            abh2.cI(this.e);
        }
        G.doFirstPersonTransformations(this.d, f2, f3);
    }

    private void a(float f2, bet bet2) {
        float f3 = (float)this.d.l() - ((float)bet2.bR() - f2 + 1.0f);
        if (!G.doBowTransformation(f3)) {
            bfl.b(-18.0f, 0.0f, 0.0f, 1.0f);
            bfl.b(-12.0f, 0.0f, 1.0f, 0.0f);
            bfl.b(-8.0f, 1.0f, 0.0f, 0.0f);
            bfl.b(-0.9f, 0.2f, 0.0f);
            float f4 = f3 / 20.0f;
            f4 = (f4 * f4 + f4 * 2.0f) / 3.0f;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            if (f4 > 0.1f) {
                float f5 = ns.a((float)((f3 - 0.1f) * 1.3f));
                float f6 = f4 - 0.1f;
                float f7 = f5 * f6;
                bfl.b(f7 * 0.0f, f7 * 0.01f, f7 * 0.0f);
            }
            bfl.b(f4 * 0.0f, f4 * 0.0f, f4 * 0.1f);
            bfl.a(1.0f, 1.0f, 1.0f + f4 * 0.2f);
        }
    }

    private void d() {
        G.doBlockTransformations();
    }

    public void a(float f2) {
        boolean bl2 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcZ().isTrue();
        int n2 = bl2 && (this.d == null || this.d.b() != zy.bd) ? -1 : 1;
        float f3 = 1.0f - (this.f + (this.e - this.f) * f2);
        bet bet2 = this.c.h;
        float f4 = bet2.l(f2);
        float f5 = bet2.B + (bet2.z - bet2.B) * f2;
        float f6 = bet2.A + (bet2.y - bet2.A) * f2;
        this.a(f5, f6);
        this.a(bet2);
        this.a((bew)bet2, f2);
        ahV ahV2 = db.getInstance().fC().wr();
        if (ahV2 != null && ahV2.aBO() != null && ahV2.aBO().aBH().dP()) {
            bet2 = (bet)this.c.ac();
        }
        bfl.B();
        bfl.E();
        bfl.a(n2, 1.0f, 1.0f);
        if (this.d != null) {
            if (this.d.b() == zy.bd) {
                this.a(bet2, f5, f3, f4);
            } else if (bet2.bR() > 0) {
                aba aba2 = this.d.m();
                switch (aba2) {
                    case a: {
                        this.b(f3, 0.0f);
                        break;
                    }
                    case b: 
                    case c: {
                        this.a(bet2, f2);
                        this.b(f3, f4);
                        break;
                    }
                    case d: {
                        this.b(f3, f4);
                        this.d();
                        break;
                    }
                    case e: {
                        this.b(f3, f4);
                        this.a(f2, bet2);
                    }
                }
            } else {
                this.d(f4);
                this.b(f3, f4);
            }
            if (bl2) {
                bfl.p();
                this.a((pr)bet2, this.d, bgr.b.c);
                bfl.o();
            } else {
                this.a((pr)bet2, this.d, bgr.b.c);
            }
        } else if (!bet2.ax()) {
            this.a(bet2, f3, f4);
        }
        bfl.F();
        bfl.C();
        avc.a();
    }

    public void b(float f2) {
        bfl.c();
        if (this.c.h.aj()) {
            alz alz2 = this.c.f.p(new cj((pk)this.c.h));
            bew bew2 = this.c.h;
            for (int i2 = 0; i2 < 8; ++i2) {
                double d2 = bew2.s + (double)(((float)((i2 >> 0) % 2) - 0.5f) * bew2.J * 0.8f);
                double d3 = bew2.t + (double)(((float)((i2 >> 1) % 2) - 0.5f) * 0.1f);
                double d4 = bew2.u + (double)(((float)((i2 >> 2) % 2) - 0.5f) * bew2.J * 0.8f);
                cj cj2 = new cj(d2, d3 + (double)bew2.aS(), d4);
                alz alz3 = this.c.f.p(cj2);
                if (!alz3.c().w()) continue;
                alz2 = alz3;
            }
            if (alz2.c().b() != -1) {
                this.a(f2, this.c.ae().a().a(alz2));
            }
        }
        if (!this.c.h.v()) {
            if (this.c.h.a(arm.h)) {
                db.iW.adX();
                this.e(f2);
                db.iW.adY();
            }
            if (this.c.h.at()) {
                this.f(f2);
            }
        }
        bfl.d();
    }

    private void a(float f2, bmi bmi2) {
        this.c.P().a(bmh.g);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        float f3 = 0.1f;
        bfl.c(0.1f, 0.1f, 0.1f, 0.5f);
        bfl.E();
        float f4 = -1.0f;
        float f5 = 1.0f;
        float f6 = -1.0f;
        float f7 = 1.0f;
        float f8 = -0.5f;
        float f9 = bmi2.e();
        float f10 = bmi2.f();
        float f11 = bmi2.g();
        float f12 = bmi2.h();
        bfd2.a(7, bms.g);
        bfd2.b(-1.0, -1.0, -0.5).a(f10, f12).d();
        bfd2.b(1.0, -1.0, -0.5).a(f9, f12).d();
        bfd2.b(1.0, 1.0, -0.5).a(f9, f11).d();
        bfd2.b(-1.0, 1.0, -0.5).a(f10, f11).d();
        bfx2.b();
        bfl.F();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void e(float f2) {
        this.c.P().a(b);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        float f3 = this.c.h.c(f2);
        bfl.c(f3, f3, f3, 0.5f);
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.E();
        float f4 = 4.0f;
        float f5 = -1.0f;
        float f6 = 1.0f;
        float f7 = -1.0f;
        float f8 = 1.0f;
        float f9 = -0.5f;
        float f10 = -this.c.h.y / 64.0f;
        float f11 = this.c.h.z / 64.0f;
        bfd2.a(7, bms.g);
        bfd2.b(-1.0, -1.0, -0.5).a(4.0f + f10, 4.0f + f11).d();
        bfd2.b(1.0, -1.0, -0.5).a(0.0f + f10, 4.0f + f11).d();
        bfd2.b(1.0, 1.0, -0.5).a(0.0f + f10, 0.0f + f11).d();
        bfd2.b(-1.0, 1.0, -0.5).a(4.0f + f10, 0.0f + f11).d();
        bfx2.b();
        bfl.F();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.k();
    }

    private void f(float f2) {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfl.c(1.0f, 1.0f, 1.0f, db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arf());
        bfl.c(519);
        bfl.a(false);
        bfl.l();
        bfl.a(770, 771, 1, 0);
        float f3 = 1.0f;
        for (int i2 = 0; i2 < 2; ++i2) {
            bfl.E();
            bmi bmi2 = this.c.T().a("minecraft:blocks/fire_layer_1");
            this.c.P().a(bmh.g);
            float f4 = bmi2.e();
            float f5 = bmi2.f();
            float f6 = bmi2.g();
            float f7 = bmi2.h();
            float f8 = (0.0f - f3) / 2.0f;
            float f9 = f8 + f3;
            float f10 = 0.0f - f3 / 2.0f;
            float f11 = f10 + f3;
            float f12 = -0.5f;
            bfl.b((float)(-(i2 * 2 - 1)) * 0.24f, db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().are(), 0.0f);
            bfl.b((float)(i2 * 2 - 1) * 10.0f, 0.0f, 1.0f, 0.0f);
            bfd2.a(7, bms.g);
            bfd2.b((double)f8, (double)f10, (double)f12).a(f5, f7).d();
            bfd2.b((double)f9, (double)f10, (double)f12).a(f4, f7).d();
            bfd2.b((double)f9, (double)f11, (double)f12).a(f4, f6).d();
            bfd2.b((double)f8, (double)f11, (double)f12).a(f5, f6).d();
            bfx2.b();
            bfl.F();
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.k();
        bfl.a(true);
        bfl.c(515);
    }

    public void a() {
        this.f = this.e;
        bew bew2 = this.c.h;
        zx zx2 = bew2.bi.h();
        boolean bl2 = false;
        if (this.d != null && zx2 != null) {
            if (!this.d.c(zx2)) {
                bl2 = true;
            }
        } else {
            bl2 = this.d != null || zx2 != null;
        }
        float f2 = 0.4f;
        float f3 = bl2 ? 0.0f : 1.0f;
        float f4 = ns.a((float)(f3 - this.e), (float)(-f2), (float)f2);
        this.e += f4;
        if (this.e < 0.1f) {
            this.d = zx2;
            this.i = bew2.bi.c;
        }
    }

    public void b() {
        this.e = 0.0f;
    }

    public void c() {
        this.e = 0.0f;
    }
}

