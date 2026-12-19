/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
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
        bfl.E();
        cj cj2 = uo2.n();
        double cfr_renamed_0 = (double)cj2.n() - uo2.s + d2;
        double cfr_renamed_2 = (double)cj2.o() - uo2.t + d3;
        double cfr_renamed_4 = (double)cj2.p() - uo2.u + d4;
        bfl.b(cfr_renamed_0 + 0.5, cfr_renamed_2 + 0.5, cfr_renamed_4 + 0.5);
        bfl.b(180.0f - uo2.y, 0.0f, 1.0f, 0.0f);
        this.b.a.a(bmh.g);
        bgd cfr_renamed_5 = this.e.ae();
        bou cfr_renamed_6 = cfr_renamed_5.a().b();
        boq cfr_renamed_7 = uo2.o() != null && uo2.o().b() == zy.bd ? cfr_renamed_6.a(this.g) : cfr_renamed_6.a(this.f);
        bfl.E();
        bfl.b(-0.5f, -0.5f, -0.5f);
        cfr_renamed_5.b().a(cfr_renamed_7, 1.0f, 1.0f, 1.0f, 1.0f);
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
        if (zx2 == null) {
            return;
        }
        uz cfr_renamed_0 = new uz(uo2.o, 0.0, 0.0, 0.0, zx2);
        zw cfr_renamed_2 = cfr_renamed_0.l().b();
        cfr_renamed_0.l().b = 1;
        cfr_renamed_0.a = 0.0f;
        bfl.E();
        bfl.f();
        int cfr_renamed_4 = uo2.p();
        if (cfr_renamed_2 == zy.bd) {
            cfr_renamed_4 = cfr_renamed_4 % 4 * 2;
        }
        bfl.b((float)cfr_renamed_4 * 360.0f / 8.0f, 0.0f, 0.0f, 1.0f);
        if (cfr_renamed_2 == zy.bd) {
            this.b.a.a(a);
            bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
            float f2 = 0.0078125f;
            bfl.a(f2, f2, f2);
            bfl.b(-64.0f, -64.0f, 0.0f);
            atg cfr_renamed_5 = zy.bd.a(cfr_renamed_0.l(), uo2.o);
            bfl.b(0.0f, 0.0f, -1.0f);
            if (cfr_renamed_5 != null) {
                this.e.o.k().a(cfr_renamed_5, true);
            }
        } else {
            bmi cfr_renamed_6 = null;
            if (cfr_renamed_2 == zy.aQ) {
                cfr_renamed_6 = this.e.T().a(bmp.l);
                this.e.P().a(bmh.g);
                if (cfr_renamed_6 instanceof bmp) {
                    bmp bmp2 = (bmp)cfr_renamed_6;
                    double cfr_renamed_7 = bmp2.j;
                    double cfr_renamed_8 = bmp2.k;
                    bmp2.j = 0.0;
                    bmp2.k = 0.0;
                    bmp2.a(uo2.o, uo2.s, uo2.u, ns.g(180 + uo2.b.b() * 90), false, true);
                    bmp2.j = cfr_renamed_7;
                    bmp2.k = cfr_renamed_8;
                } else {
                    cfr_renamed_6 = null;
                }
            }
            bfl.a(0.5f, 0.5f, 0.5f);
            if (!this.h.a(cfr_renamed_0.l()) || cfr_renamed_2 instanceof aat) {
                bfl.b(180.0f, 0.0f, 1.0f, 0.0f);
            }
            bfl.a();
            avc.b();
            this.h.a(cfr_renamed_0.l(), bgr.b.g);
            avc.a();
            bfl.b();
            if (cfr_renamed_6 != null && cfr_renamed_6.k() > 0) {
                cfr_renamed_6.j();
            }
        }
        bfl.e();
        bfl.F();
    }

    @Override
    protected void a(uo uo2, double d2, double d3, double d4) {
        if (ave.v() && uo2.o() != null && uo2.o().s() && this.b.d == uo2) {
            float f2 = 1.6f;
            cfr_renamed_1 = 0.016666668f * f2;
            double cfr_renamed_0 = uo2.h(this.b.c);
            float f3 = cfr_renamed_1 = uo2.av() ? 32.0f : 64.0f;
            if (cfr_renamed_0 < (double)(cfr_renamed_1 * cfr_renamed_1)) {
                String string = uo2.o().q();
                if (uo2.av()) {
                    avn avn2 = this.c();
                    bfl.E();
                    bfl.b((float)d2 + 0.0f, (float)d3 + uo2.K + 0.5f, (float)d4);
                    GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    bfl.b(-this.b.e, 0.0f, 1.0f, 0.0f);
                    bfl.b(this.b.f, 1.0f, 0.0f, 0.0f);
                    bfl.a(-cfr_renamed_1, -cfr_renamed_1, cfr_renamed_1);
                    bfl.f();
                    bfl.b(0.0f, 0.25f / cfr_renamed_1, 0.0f);
                    bfl.a(false);
                    bfl.l();
                    bfl.b(770, 771);
                    bfx cfr_renamed_2 = bfx.a();
                    bfd cfr_renamed_4 = cfr_renamed_2.c();
                    int cfr_renamed_5 = avn2.a(string) / 2;
                    bfl.x();
                    cfr_renamed_4.a(7, bms.f);
                    cfr_renamed_4.b((double)(-cfr_renamed_5 - 1), -1.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    cfr_renamed_4.b((double)(-cfr_renamed_5 - 1), 8.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    cfr_renamed_4.b((double)(cfr_renamed_5 + 1), 8.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    cfr_renamed_4.b((double)(cfr_renamed_5 + 1), -1.0, 0.0).a(0.0f, 0.0f, 0.0f, 0.25f).d();
                    cfr_renamed_2.b();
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

