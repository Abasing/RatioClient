/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bms
 *  jy
 *  ns
 *  org.lwjgl.opengl.GL11
 */
import net.badlion.a.aCN;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.l;
import net.badlion.clientcommon.mods.render.f;
import org.lwjgl.opengl.GL11;

public class biz
extends biv<ur> {
    private static final jy a = new jy("textures/particle/particles.png");

    public biz(biu biu2) {
        super(biu2);
    }

    @Override
    public void a(ur ur2, double d2, double d3, double d4, float f2, float f3) {
        boolean bl2 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcZ().isTrue();
        int n2 = bl2 ? -1 : 1;
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        bfl.B();
        bfl.a(0.5f, 0.5f, 0.5f);
        this.c(ur2);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        boolean bl3 = true;
        int n3 = 2;
        float f4 = 0.0625f;
        float f5 = 0.125f;
        float f6 = 0.125f;
        float f7 = 0.1875f;
        float f8 = 1.0f;
        float f9 = 0.5f;
        float f10 = 0.5f;
        bfl.b(180.0f - this.b.e, 0.0f, 1.0f, 0.0f);
        bfl.b(-this.b.f, 1.0f, 0.0f, 0.0f);
        bfd2.a(7, bms.j);
        bfd2.b(-0.5, -0.5, 0.0).a(0.0625, 0.1875).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b(0.5, -0.5, 0.0).a(0.125, 0.1875).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b(0.5, 0.5, 0.0).a(0.125, 0.125).c(0.0f, 1.0f, 0.0f).d();
        bfd2.b(-0.5, 0.5, 0.0).a(0.0625, 0.125).c(0.0f, 1.0f, 0.0f).d();
        bfx2.b();
        bfl.C();
        bfl.F();
        if (ur2.b != null) {
            float f11 = ur2.b.l(f3);
            float f12 = ns.a((float)(ns.c((float)f11) * (float)Math.PI));
            f f13 = Wrapper.getInstance().getActiveModProfile().getAnimations();
            aui aui2 = f13.isEnabled() && f13.bcL().isTrue() ? new aui((double)n2 * -0.225, 0.01, 0.35) : new aui((double)n2 * -0.36, 0.03, 0.35);
            aui2 = aui2.a(-(ur2.b.B + (ur2.b.z - ur2.b.B) * f3) * (float)Math.PI / 180.0f);
            aui2 = aui2.b(-(ur2.b.A + (ur2.b.y - ur2.b.A) * f3) * (float)Math.PI / 180.0f);
            aui2 = aui2.b(f12 * 0.5f);
            aui2 = aui2.a(-f12 * 0.7f);
            double d5 = ur2.b.p + (ur2.b.s - ur2.b.p) * (double)f3 + aui2.a;
            double d6 = ur2.b.q + (ur2.b.t - ur2.b.q) * (double)f3 + aui2.b;
            double d7 = ur2.b.r + (ur2.b.u - ur2.b.r) * (double)f3 + aui2.c;
            double d8 = ur2.b.aS();
            if (this.b.g != null && this.b.g.aB > 0 || ur2.b != ave.A().h) {
                float f14 = (ur2.b.aJ + (ur2.b.aI - ur2.b.aJ) * f3) * (float)Math.PI / 180.0f;
                double d9 = ns.a((float)f14);
                double d10 = ns.b((float)f14);
                double d11 = (double)n2 * 0.35;
                double d12 = 0.8;
                d5 = ur2.b.p + (ur2.b.s - ur2.b.p) * (double)f3 - d10 * 0.35 - d9 * 0.8;
                d6 = ur2.b.q + d8 + (ur2.b.t - ur2.b.q) * (double)f3 - 0.45;
                d7 = ur2.b.r + (ur2.b.u - ur2.b.r) * (double)f3 - d9 * 0.35 + d10 * 0.8;
                d8 = ur2.b.av() ? -0.1875 : 0.0;
            }
            double d13 = ur2.p + (ur2.s - ur2.p) * (double)f3;
            double d14 = ur2.q + (ur2.t - ur2.q) * (double)f3 + 0.25;
            double d15 = ur2.r + (ur2.u - ur2.r) * (double)f3;
            double d16 = (float)(d5 - d13);
            double d17 = (double)((float)(d6 - d14)) + d8;
            double d18 = (float)(d7 - d15);
            bfl.x();
            bfl.f();
            bfd2.a(3, bms.f);
            int n4 = 16;
            GL11.glLineWidth((float)Wrapper.getInstance().getActiveModProfile().getPackTweaks().arn());
            aCN aCN2 = Wrapper.getInstance().getActiveModProfile().getPackTweaks().arm();
            aCN2.awq();
            for (int i2 = 0; i2 <= 16; ++i2) {
                float f15 = (float)i2 / 16.0f;
                bfd2.b(d2 + d16 * (double)f15, d3 + d17 * (double)(f15 * f15 + f15) * 0.5 + 0.25, d4 + d18 * (double)f15).a(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).d();
            }
            bfx2.b();
            GL11.glLineWidth((float)1.0f);
            bfl.e();
            bfl.w();
            super.a(ur2, d2, d3, d4, f2, f3);
            aui aui3 = ur2.e(f3);
            l.a(ur2.b.getBadlionEntity(), (float)aui3.a, (float)aui3.b, (float)aui3.c);
        }
    }

    @Override
    protected jy a(ur ur2) {
        return a;
    }
}

