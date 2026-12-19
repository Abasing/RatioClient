/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alp
 *  avd
 *  bhd
 *  bms
 *  jy
 */
import java.nio.FloatBuffer;
import java.util.Random;
import net.badlion.a.R;

public class bhl
extends bhd<alp> {
    private static final jy d = new jy("textures/environment/end_sky.png");
    public static final jy e = new jy("textures/entity/end_portal.png");
    private static final Random f = new Random(31100L);
    FloatBuffer c = avd.h((int)16);

    public void a(alp alp2, double d2, double d3, double d4, float f2, int n2) {
        if (R.renderMinimalEndPortal(d2, d3, d4)) {
            return;
        }
        float f3 = (float)this.b.j;
        float f4 = (float)this.b.k;
        float f5 = (float)this.b.l;
        bfl.f();
        f.setSeed(31100L);
        float f6 = 0.75f;
        for (int i2 = 0; i2 < 16; ++i2) {
            bfl.E();
            float f7 = 16 - i2;
            float f8 = 0.0625f;
            float f9 = 1.0f / (f7 + 1.0f);
            if (i2 == 0) {
                this.a(d);
                f9 = 0.1f;
                f7 = 65.0f;
                f8 = 0.125f;
                bfl.l();
                bfl.b(770, 771);
            }
            if (i2 >= 1) {
                this.a(e);
            }
            if (i2 == 1) {
                bfl.l();
                bfl.b(1, 1);
                f8 = 0.5f;
            }
            float f10 = (float)(-(d3 + (double)f6));
            float f11 = f10 + (float)auz.a().b;
            float f12 = f10 + f7 + (float)auz.a().b;
            float f13 = f11 / f12;
            f13 = (float)(d3 + (double)f6) + f13;
            bfl.b(f3, f13, f5);
            bfl.a(bfl.o.a, 9217);
            bfl.a(bfl.o.b, 9217);
            bfl.a(bfl.o.c, 9217);
            bfl.a(bfl.o.d, 9216);
            bfl.a(bfl.o.a, 9473, this.a(1.0f, 0.0f, 0.0f, 0.0f));
            bfl.a(bfl.o.b, 9473, this.a(0.0f, 0.0f, 1.0f, 0.0f));
            bfl.a(bfl.o.c, 9473, this.a(0.0f, 0.0f, 0.0f, 1.0f));
            bfl.a(bfl.o.d, 9474, this.a(0.0f, 1.0f, 0.0f, 0.0f));
            bfl.a(bfl.o.a);
            bfl.a(bfl.o.b);
            bfl.a(bfl.o.c);
            bfl.a(bfl.o.d);
            bfl.F();
            bfl.n(5890);
            bfl.E();
            bfl.D();
            bfl.b(0.0f, (float)(ave.J() % 700000L) / 700000.0f, 0.0f);
            bfl.a(f8, f8, f8);
            bfl.b(0.5f, 0.5f, 0.0f);
            bfl.b((float)(i2 * i2 * 4321 + i2 * 9) * 2.0f, 0.0f, 0.0f, 1.0f);
            bfl.b(-0.5f, -0.5f, 0.0f);
            bfl.b(-f3, -f5, -f4);
            f11 = f10 + (float)auz.a().b;
            bfl.b((float)auz.a().a * f7 / f11, (float)auz.a().c * f7 / f11, -f4);
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            bfd2.a(7, bms.f);
            float f14 = (f.nextFloat() * 0.5f + 0.1f) * f9;
            float f15 = (f.nextFloat() * 0.5f + 0.4f) * f9;
            float f16 = (f.nextFloat() * 0.5f + 0.5f) * f9;
            if (i2 == 0) {
                f15 = f16 = 1.0f * f9;
                f14 = f16;
            }
            bfd2.b(d2, d3 + (double)f6, d4).a(f14, f15, f16, 1.0f).d();
            bfd2.b(d2, d3 + (double)f6, d4 + 1.0).a(f14, f15, f16, 1.0f).d();
            bfd2.b(d2 + 1.0, d3 + (double)f6, d4 + 1.0).a(f14, f15, f16, 1.0f).d();
            bfd2.b(d2 + 1.0, d3 + (double)f6, d4).a(f14, f15, f16, 1.0f).d();
            bfx2.b();
            bfl.F();
            bfl.n(5888);
            this.a(d);
        }
        bfl.k();
        bfl.b(bfl.o.a);
        bfl.b(bfl.o.b);
        bfl.b(bfl.o.c);
        bfl.b(bfl.o.d);
        bfl.e();
    }

    private FloatBuffer a(float f2, float f3, float f4, float f5) {
        this.c.clear();
        this.c.put(f2).put(f3).put(f4).put(f5);
        this.c.flip();
        return this.c;
    }
}

