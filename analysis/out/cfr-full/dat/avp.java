/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bms
 *  jy
 */
import net.badlion.a.aCN;
import net.badlion.clientcommon.util.W;

public class avp {
    public static final jy b = new jy("textures/gui/options_background.png");
    public static final jy c = new jy("textures/gui/container/stats_icons.png");
    public static final jy d = new jy("textures/gui/icons.png");
    protected float e;

    public boolean isButtonOccludedByOtherGui(int n2, int n3) {
        return false;
    }

    protected void a(int n2, int n3, int n4, int n5) {
        if (n3 < n2) {
            int n6 = n2;
            n2 = n3;
            n3 = n6;
        }
        avp.a(n2, n4, n3 + 1, n4 + 1, n5);
    }

    protected void b(int n2, int n3, int n4, int n5) {
        if (n4 < n3) {
            int n6 = n3;
            n3 = n4;
            n4 = n6;
        }
        avp.a(n2, n3 + 1, n2 + 1, n4, n5);
    }

    public static void a(int n2, int n3, int n4, int n5, int n6) {
        int n7;
        if (n2 < n4) {
            n7 = n2;
            n2 = n4;
            n4 = n7;
        }
        if (n3 < n5) {
            n7 = n3;
            n3 = n5;
            n5 = n7;
        }
        float f2 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n6 & 0xFF) / 255.0f;
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfl.l();
        bfl.x();
        bfl.a(770, 771, 1, 0);
        bfl.c(f3, f4, f5, f2);
        bfd2.a(7, bms.e);
        bfd2.b((double)n2, (double)n5, 0.0).d();
        bfd2.b((double)n4, (double)n5, 0.0).d();
        bfd2.b((double)n4, (double)n3, 0.0).d();
        bfd2.b((double)n2, (double)n3, 0.0).d();
        bfx2.b();
        bfl.w();
        bfl.k();
    }

    public static void drawChromaRect(float f2, float f3, float f4, float f5, aCN aCN2) {
        int n2;
        int n3;
        int n4;
        int n5;
        if (aCN2.bqU() == aCN.a.GRADIENT) {
            n5 = aCN2.a(aCN.b.TOP_LEFT, f2, f3, f4 - f2, f5 - f3);
            n4 = aCN2.a(aCN.b.TOP_RIGHT, f2, f3, f4 - f2, f5 - f3);
            n3 = aCN2.a(aCN.b.BOTTOM_RIGHT, f2, f3, f4 - f2, f5 - f3);
            n2 = aCN2.a(aCN.b.BOTTOM_LEFT, f2, f3, f4 - f2, f5 - f3);
        } else {
            n5 = W.a(aCN2.brd(), (double)f2, (double)f3);
            n4 = W.a(aCN2.brd(), (double)f4, (double)f3);
            n3 = W.a(aCN2.brd(), (double)f4, (double)f5);
            n2 = W.a(aCN2.brd(), (double)f2, (double)f5);
        }
        float f6 = (float)(n5 >> 24 & 0xFF) / 255.0f * aCN2.getAlpha();
        float f7 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n5 & 0xFF) / 255.0f;
        float f10 = (float)(n4 >> 24 & 0xFF) / 255.0f * aCN2.getAlpha();
        float f11 = (float)(n4 >> 16 & 0xFF) / 255.0f;
        float f12 = (float)(n4 >> 8 & 0xFF) / 255.0f;
        float f13 = (float)(n4 & 0xFF) / 255.0f;
        float f14 = (float)(n3 >> 24 & 0xFF) / 255.0f * aCN2.getAlpha();
        float f15 = (float)(n3 >> 16 & 0xFF) / 255.0f;
        float f16 = (float)(n3 >> 8 & 0xFF) / 255.0f;
        float f17 = (float)(n3 & 0xFF) / 255.0f;
        float f18 = (float)(n2 >> 24 & 0xFF) / 255.0f * aCN2.getAlpha();
        float f19 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        float f20 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        float f21 = (float)(n2 & 0xFF) / 255.0f;
        bfl.x();
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.j(7425);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.f);
        bfd2.b((double)f4, (double)f3, 0.0).a(f11, f12, f13, f10).d();
        bfd2.b((double)f2, (double)f3, 0.0).a(f7, f8, f9, f6).d();
        bfd2.b((double)f2, (double)f5, 0.0).a(f19, f20, f21, f18).d();
        bfd2.b((double)f4, (double)f5, 0.0).a(f15, f16, f17, f14).d();
        bfx2.b();
        bfl.j(7424);
        bfl.k();
        bfl.w();
    }

    protected void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        float f2 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n6 & 0xFF) / 255.0f;
        float f6 = (float)(n7 >> 24 & 0xFF) / 255.0f;
        float f7 = (float)(n7 >> 16 & 0xFF) / 255.0f;
        float f8 = (float)(n7 >> 8 & 0xFF) / 255.0f;
        float f9 = (float)(n7 & 0xFF) / 255.0f;
        bfl.x();
        bfl.l();
        bfl.c();
        bfl.a(770, 771, 1, 0);
        bfl.j(7425);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.f);
        bfd2.b((double)n4, (double)n3, (double)this.e).a(f3, f4, f5, f2).d();
        bfd2.b((double)n2, (double)n3, (double)this.e).a(f3, f4, f5, f2).d();
        bfd2.b((double)n2, (double)n5, (double)this.e).a(f7, f8, f9, f6).d();
        bfd2.b((double)n4, (double)n5, (double)this.e).a(f7, f8, f9, f6).d();
        bfx2.b();
        bfl.j(7424);
        bfl.k();
        bfl.d();
        bfl.w();
    }

    public void a(avn avn2, String string, int n2, int n3, int n4) {
        avn2.a(string, (float)(n2 - avn2.a(string) / 2), (float)n3, n4);
    }

    public void c(avn avn2, String string, int n2, int n3, int n4) {
        avn2.a(string, (float)n2, (float)n3, n4);
    }

    public void b(int n2, int n3, int n4, int n5, int n6, int n7) {
        float f2 = 0.00390625f;
        float f3 = 0.00390625f;
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b((double)(n2 + 0), (double)(n3 + n7), (double)this.e).a((float)(n4 + 0) * f2, (float)(n5 + n7) * f3).d();
        bfd2.b((double)(n2 + n6), (double)(n3 + n7), (double)this.e).a((float)(n4 + n6) * f2, (float)(n5 + n7) * f3).d();
        bfd2.b((double)(n2 + n6), (double)(n3 + 0), (double)this.e).a((float)(n4 + n6) * f2, (float)(n5 + 0) * f3).d();
        bfd2.b((double)(n2 + 0), (double)(n3 + 0), (double)this.e).a((float)(n4 + 0) * f2, (float)(n5 + 0) * f3).d();
        bfx2.b();
    }

    public void a(float f2, float f3, int n2, int n3, int n4, int n5) {
        float f4 = 0.00390625f;
        float f5 = 0.00390625f;
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b((double)(f2 + 0.0f), (double)(f3 + (float)n5), (double)this.e).a((float)(n2 + 0) * f4, (float)(n3 + n5) * f5).d();
        bfd2.b((double)(f2 + (float)n4), (double)(f3 + (float)n5), (double)this.e).a((float)(n2 + n4) * f4, (float)(n3 + n5) * f5).d();
        bfd2.b((double)(f2 + (float)n4), (double)(f3 + 0.0f), (double)this.e).a((float)(n2 + n4) * f4, (float)(n3 + 0) * f5).d();
        bfd2.b((double)(f2 + 0.0f), (double)(f3 + 0.0f), (double)this.e).a((float)(n2 + 0) * f4, (float)(n3 + 0) * f5).d();
        bfx2.b();
    }

    public void a(int n2, int n3, bmi bmi2, int n4, int n5) {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b((double)(n2 + 0), (double)(n3 + n5), (double)this.e).a(bmi2.e(), bmi2.h()).d();
        bfd2.b((double)(n2 + n4), (double)(n3 + n5), (double)this.e).a(bmi2.f(), bmi2.h()).d();
        bfd2.b((double)(n2 + n4), (double)(n3 + 0), (double)this.e).a(bmi2.f(), bmi2.g()).d();
        bfd2.b((double)(n2 + 0), (double)(n3 + 0), (double)this.e).a(bmi2.e(), bmi2.g()).d();
        bfx2.b();
    }

    public static void a(int n2, int n3, float f2, float f3, int n4, int n5, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b((double)n2, (double)(n3 + n5), 0.0).a(f2 * f6, (f3 + (float)n5) * f7).d();
        bfd2.b((double)(n2 + n4), (double)(n3 + n5), 0.0).a((f2 + (float)n4) * f6, (f3 + (float)n5) * f7).d();
        bfd2.b((double)(n2 + n4), (double)n3, 0.0).a((f2 + (float)n4) * f6, f3 * f7).d();
        bfd2.b((double)n2, (double)n3, 0.0).a(f2 * f6, f3 * f7).d();
        bfx2.b();
    }

    public static void a(int n2, int n3, float f2, float f3, int n4, int n5, int n6, int n7, float f4, float f5) {
        avp.drawScaledCustomSizeModalRect(n2, n3, f2, f3, n4, n5, n6, n7, f4, f5);
    }

    public static void drawScaledCustomSizeModalRect(double d2, double d3, float f2, float f3, double d4, double d5, double d6, double d7, float f4, float f5) {
        float f6 = 1.0f / f4;
        float f7 = 1.0f / f5;
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b(d2, d3 + d7, 0.0).a(f2 * f6, (f3 + (float)d5) * f7).d();
        bfd2.b(d2 + d6, d3 + d7, 0.0).a((f2 + (float)d4) * f6, (f3 + (float)d5) * f7).d();
        bfd2.b(d2 + d6, d3, 0.0).a((f2 + (float)d4) * f6, f3 * f7).d();
        bfd2.b(d2, d3, 0.0).a(f2 * f6, f3 * f7).d();
        bfx2.b();
    }
}

