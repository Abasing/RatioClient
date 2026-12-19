/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aat
 *  atg
 *  avc
 *  bgr$b
 *  bmp
 *  bms
 *  boq
 *  cj
 *  jy
 *  ns
 *  org.lwjgl.opengl.GL11
 *  uo
 *  zy
 */
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;

public class bjg
extends biv<uo> {
    private static final jy a = new jy("textures/map/map_background.png");
    private final ave e = ave.A();
    private final bov f = new bov("item_frame", "normal");
    private final bov g = new bov("item_frame", "map");
    private bjh h;

    public bjg(biu biu2, bjh bjh2) {
        super(biu2);
        this.h = bjh2;
    }

    @Override
    public void a(uo uo2, double d2, double d3, double d4, float f2, float f3) {
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideItemFrames().isTrue()) {
            this.a(uo2, d2 + (double)((float)uo2.b.g() * 0.3f), d3 - 0.25, d4 + (double)((float)uo2.b.i() * 0.3f));
            return;
        }
        bfl.E();
        cj cj2 = uo2.n();
        double d5 = (double)cj2.n() - uo2.s + d2;
        double d6 = (double)cj2.o() - uo2.t + d3;
        double d7 = (double)cj2.p() - uo2.u + d4;
        bfl.b(d5 + 0.5, d6 + 0.5, d7 + 0.5);
        bfl.b(180.0f - uo2.y, 0.0f, 1.0f, 0.0f);
        this.b.a.a(bmh.g);
        bgd bgd2 = this.e.ae();
        bou bou2 = bgd2.a().b();
        boq boq2 = uo2.o() != null && uo2.o().b() == zy.bd ? bou2.a(this.g) : bou2.a(this.f);
        bfl.E();
        bfl.b(-0.5f, -0.5f, -0.5f);
        if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue() || uo2.o() == null || uo2.o().b() != zy.bd) {
            bgd2.b().a(boq2, 1.0f, 1.0f, 1.0f, 1.0f);
        }
        bfl.F();
        bfl.b(0.0f, 0.0f, 0.4375f);
        this.b(uo2);
        bfl.F();
        this.a(uo2, d2 + (double)((float)uo2.b.g() * 0.3f), d3 - 0.25, d4 + (double)((float)uo2.b.i() * 0.3f));
    }

    @Override
    protected jy a(uo uo2) {
        return null;
    }

    private void b(uo uo2) {
        zx zx2 = uo2.o();
        if (zx2 != null) {
            uz uz2 = new uz(uo2.o, 0.0, 0.0, 0.0, zx2);
            zw zw2 = uz2.l().b();
            uz2.l().b = 1;
            uz2.a = 0.0f;
            bfl.E();
            bfl.f();
            int n2 = uo2.p();
            if (zw2 == zy.bd) {
                n2 = n2 % 4 * 2;
            }
            bfl.b((float)n2 * 360.0f / 8.0f, 0.0f, 0.0f, 1.0f);
            if (zw2 == zy.bd) {
                this.b.a.a(a);
                bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
                float f2 = 0.0078125f;
                bfl.a(f2, f2, f2);
                bfl.b(-64.0f, -64.0f, 0.0f);
                atg atg2 = zy.bd.a(uz2.l(), uo2.o);
                bfl.b(0.0f, 0.0f, -1.0f);
                if (atg2 != null) {
                    this.e.o.k().a(atg2, true);
                }
            } else {
                bmi bmi2 = null;
                if (zw2 == zy.aQ) {
                    bmi2 = this.e.T().a(bmp.l);
                    this.e.P().a(bmh.g);
                    if (bmi2 instanceof bmp) {
                        bmp bmp2 = (bmp)bmi2;
                        double d2 = bmp2.j;
                        double d3 = bmp2.k;
                        bmp2.j = 0.0;
                        bmp2.k = 0.0;
                        bmp2.a(uo2.o, uo2.s, uo2.u, (double)ns.g((float)(180 + uo2.b.b() * 90)), false, true);
                        bmp2.j = d2;
                        bmp2.k = d3;
                    } else {
                        bmi2 = null;
                    }
                }
                bfl.a(0.5f, 0.5f, 0.5f);
                if (!this.h.a(uz2.l()) || zw2 instanceof aat) {
                    bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
                }
                bfl.a();
                avc.b();
                this.h.a(uz2.l(), bgr.b.g);
                avc.a();
                bfl.b();
                if (bmi2 != null && bmi2.k() > 0) {
                    bmi2.j();
                }
            }
            bfl.e();
            bfl.F();
        }
    }

    @Override
    protected void a(uo uo2, double d2, double d3, double d4) {
        if (ave.v() && uo2.o() != null && uo2.o().s() && this.b.d == uo2) {
            float f2;
            float f3 = 1.6f;
            float f4 = 0.016666668f * f3;
            double d5 = uo2.h(this.b.c);
            float f5 = f2 = uo2.av() ? 32.0f : 64.0f;
            if (d5 < (double)(f2 * f2)) {
                String string = uo2.o().q();
                if (uo2.av()) {
                    avn avn2 = this.c();
                    bfl.E();
                    bfl.b((float)d2 + 0.0f, (float)d3 + uo2.K + 0.5f, (float)d4);
                    GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    bfl.b(-this.b.e, 0.0f, 1.0f, 0.0f);
                    bfl.b(this.b.f, 1.0f, 0.0f, 0.0f);
                    bfl.a(-f4, -f4, f4);
                    bfl.f();
                    bfl.b(0.0f, 0.25f / f4, 0.0f);
                    bfl.a(false);
                    bfl.l();
                    bfl.b(770, 771);
                    bfx bfx2 = bfx.a();
                    bfd bfd2 = bfx2.c();
                    int n2 = avn2.a(string) / 2;
                    bfl.x();
                    bfd2.a(7, bms.f);
                    bfd2.b((double)(-n2 - 1), -1.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfd2.b((double)(-n2 - 1), 8.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfd2.b((double)(n2 + 1), 8.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfd2.b((double)(n2 + 1), -1.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    bfx2.b();
                    bfl.w();
                    bfl.a(true);
                    avn2.a(string, -avn2.a(string) / 2, 0, 0x20FFFFFF);
                    bfl.e();
                    bfl.k();
                    bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                    bfl.F();
                } else {
                    this.a(uo2, string, d2, d3, d4, 64);
                }
            }
        }
    }
}

