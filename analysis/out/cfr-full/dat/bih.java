/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bms
 *  jy
 *  ns
 *  org.lwjgl.opengl.GL11
 */
import net.badlion.a.db;
import net.badlion.clientcommon.hooks.l;
import org.lwjgl.opengl.GL11;

public class bih
extends biv<wq> {
    private static final jy a = new jy("textures/entity/arrow.png");

    public bih(biu biu2) {
        super(biu2);
    }

    @Override
    public void a(wq wq2, double d2, double d3, double d4, float f2, float f3) {
        boolean bl2;
        if (wq2.i && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideGroundArrows().isTrue()) {
            return;
        }
        boolean bl3 = bl2 = wq2.customCosmetic != null && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isTrue();
        if (!bl2) {
            this.c(wq2);
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        bfl.b(wq2.A + (wq2.y - wq2.A) * f3 - 90.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(wq2.B + (wq2.z - wq2.B) * f3, 0.0f, 0.0f, 1.0f);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        int n2 = 0;
        float f4 = 0.0f;
        float f5 = 0.5f;
        float f6 = (float)(0 + n2 * 10) / 32.0f;
        float f7 = (float)(5 + n2 * 10) / 32.0f;
        float f8 = 0.0f;
        float f9 = 0.15625f;
        float f10 = (float)(5 + n2 * 10) / 32.0f;
        float f11 = (float)(10 + n2 * 10) / 32.0f;
        float f12 = 0.05625f;
        bfl.B();
        float f13 = (float)wq2.b - f3;
        if (f13 > 0.0f) {
            float f14 = -ns.a((float)(f13 * 3.0f)) * f13;
            bfl.b(f14, 0.0f, 0.0f, 1.0f);
        }
        bfl.b(45.0f, 1.0f, 0.0f, 0.0f);
        bfl.a(f12, f12, f12);
        bfl.b(-4.0f, 0.0f, 0.0f);
        if (bl2) {
            db.getInstance().eY().bsA().aq(wq2.customCosmetic);
        } else {
            GL11.glNormal3f((float)f12, (float)0.0f, (float)0.0f);
            bfd2.a(7, bms.g);
            bfd2.b(-7.0, -2.0, -2.0).a(f8, f10).d();
            bfd2.b(-7.0, -2.0, 2.0).a(f9, f10).d();
            bfd2.b(-7.0, 2.0, 2.0).a(f9, f11).d();
            bfd2.b(-7.0, 2.0, -2.0).a(f8, f11).d();
            bfx2.b();
            GL11.glNormal3f((float)(-f12), (float)0.0f, (float)0.0f);
            bfd2.a(7, bms.g);
            bfd2.b(-7.0, 2.0, -2.0).a(f8, f10).d();
            bfd2.b(-7.0, 2.0, 2.0).a(f9, f10).d();
            bfd2.b(-7.0, -2.0, 2.0).a(f9, f11).d();
            bfd2.b(-7.0, -2.0, -2.0).a(f8, f11).d();
            bfx2.b();
            for (int i2 = 0; i2 < 4; ++i2) {
                bfl.b(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glNormal3f((float)0.0f, (float)0.0f, (float)f12);
                bfd2.a(7, bms.g);
                bfd2.b(-8.0, -2.0, 0.0).a(f4, f6).d();
                bfd2.b(8.0, -2.0, 0.0).a(f5, f6).d();
                bfd2.b(8.0, 2.0, 0.0).a(f5, f7).d();
                bfd2.b(-8.0, 2.0, 0.0).a(f4, f7).d();
                bfx2.b();
            }
        }
        if (wq2.c instanceof wn) {
            aui aui2 = wq2.e(f3);
            l.a(((wn)wq2.c).getBadlionEntity(), (float)aui2.a, (float)aui2.b, (float)aui2.c);
        }
        bfl.C();
        bfl.F();
        super.a(wq2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(wq wq2) {
        return a;
    }
}

