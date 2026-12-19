/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bms
 *  jy
 *  ns
 *  pp
 */
import net.badlion.client.Wrapper;

public class biw
extends biv<pp> {
    private static final jy a = new jy("textures/entity/experience_orb.png");

    public biw(biu biu2) {
        super(biu2);
        this.c = 0.15f;
        this.d = 0.75f;
    }

    @Override
    public void a(pp pp2, double d2, double d3, double d4, float f2, float f3) {
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        this.c(pp2);
        int n2 = pp2.l();
        float f4 = (float)(n2 % 4 * 16 + 0) / 64.0f;
        float f5 = (float)(n2 % 4 * 16 + 16) / 64.0f;
        float f6 = (float)(n2 / 4 * 16 + 0) / 64.0f;
        float f7 = (float)(n2 / 4 * 16 + 16) / 64.0f;
        float f8 = 1.0f;
        float f9 = 0.5f;
        float f10 = 0.25f;
        int n3 = pp2.b(f3);
        int n4 = n3 % 65536;
        int n5 = n3 / 65536;
        bqs.a(bqs.r, (float)n4 / 1.0f, (float)n5 / 1.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        float f11 = 255.0f;
        float f12 = ((float)pp2.a + f3) / 2.0f;
        n5 = (int)((ns.a((float)(f12 + 0.0f)) + 1.0f) * 0.5f * 255.0f);
        int n6 = 255;
        int n7 = (int)((ns.a((float)(f12 + 4.1887903f)) + 1.0f) * 0.1f * 255.0f);
        int n8 = 128;
        int n9 = n5;
        int n10 = 255;
        int n11 = n7;
        int n12 = Wrapper.getInstance().getActiveModProfile().getPackTweaks().eh(n8 << 24 | n9 << 16 | n10 << 8 | n11);
        n8 = n12 >> 24 & 0xFF;
        n9 = n12 >> 16 & 0xFF;
        n10 = n12 >> 8 & 0xFF;
        n11 = n12 & 0xFF;
        bfl.b(180.0f - this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(-this.b.f, 1.0f, 0.0f, 0.0f);
        float f13 = 0.3f;
        bfl.a(0.3f, 0.3f, 0.3f);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.l);
        bfd2.b((double)(0.0f - f9), (double)(0.0f - f10), 0.0).a(f4, f7).b(n9, n10, n11, n8).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b((double)(f8 - f9), (double)(0.0f - f10), 0.0).a(f5, f7).b(n9, n10, n11, n8).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b((double)(f8 - f9), (double)(1.0f - f10), 0.0).a(f5, f6).b(n9, n10, n11, n8).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b((double)(0.0f - f9), (double)(1.0f - f10), 0.0).a(f4, f6).b(n9, n10, n11, n8).c(0.0f, 1.0f, 0.0f).d();
        bfx2.b();
        bfl.k();
        bfl.C();
        bfl.F();
        super.a(pp2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(pp pp2) {
        return a;
    }
}

