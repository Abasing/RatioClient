/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  bbx
 *  bhd
 *  jy
 *  org.lwjgl.opengl.GL11
 */
import java.util.List;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import org.lwjgl.opengl.GL11;

public class bhj
extends bhd<aln> {
    private static final jy c = new jy("textures/entity/sign.png");
    private final bbx d = new bbx();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(aln aln2, double d2, double d3, double d4, float f2, int n2) {
        afh afh2 = aln2.w();
        aF.glPushMatrix();
        aF.identity(false);
        float f3 = 0.6666667f;
        if (afh2 == afi.an) {
            aF.glTranslatef((float)d2 + 0.5f, (float)d3 + 0.75f * f3, (float)d4 + 0.5f);
            float f4 = (float)(aln2.u() * 360) / 16.0f;
            aF.glRotatef(-f4, 0.0f, 1.0f, 0.0f);
            this.d.b.j = true;
        } else {
            int n3 = aln2.u();
            float f5 = 0.0f;
            if (n3 == 2) {
                f5 = 180.0f;
            }
            if (n3 == 4) {
                f5 = 90.0f;
            }
            if (n3 == 5) {
                f5 = -90.0f;
            }
            aF.glTranslatef((float)d2 + 0.5f, (float)d3 + 0.75f * f3, (float)d4 + 0.5f);
            aF.glRotatef(-f5, 0.0f, 1.0f, 0.0f);
            aF.glTranslatef(0.0f, -0.3125f, -0.4375f);
            this.d.b.j = false;
        }
        if (n2 >= 0) {
            this.a(a[n2]);
            bfl.n(5890);
            bfl.E();
            bfl.a(4.0f, 2.0f, 1.0f);
            bfl.b(0.0625f, 0.0625f, 0.0625f);
            bfl.n(5888);
        } else {
            this.a(c);
        }
        bfl.B();
        bfl.E();
        bfl.a(f3, -f3, -f3);
        this.d.a();
        bfl.F();
        aln aln3 = null;
        if (ave.A().m != null && ave.A().m instanceof aze) {
            aze aze2 = (aze)ave.A().m;
            aln3 = aze2.a;
        }
        if (this.isSignWritten(aln2) || aln2.f != -1) {
            boolean bl2 = h.cCx;
            h.cCx = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations();
            try {
                avn avn2 = this.c();
                float f6 = 0.015625f * f3;
                aF.glTranslatef(0.0f, 0.5f * f3, 0.07f * f3);
                aF.glScalef(f6, -f6, f6);
                GL11.glNormal3f((float)0.0f, (float)0.0f, (float)(-1.0f * f6));
                bfl.a(false);
                bfl.a(770, 771, 1, 0);
                int n4 = 0;
                if (n2 < 0) {
                    for (int i2 = 0; i2 < aln2.a.length; ++i2) {
                        String string;
                        if (aln2.a[i2] == null) continue;
                        eu eu2 = aln2.a[i2];
                        boolean bl3 = eu2.c().isEmpty();
                        List<eu> list = avu.a(eu2, 90, avn2, false, true);
                        String string2 = string = list != null && list.size() > 0 ? list.get(0).d() : "";
                        if (i2 == aln2.f) {
                            string = "> " + string + " <";
                            avn2.a(string, -avn2.a(string) / 2, i2 * 10 - aln2.a.length * 5, n4);
                            continue;
                        }
                        if (bl3) continue;
                        if (aln2.equals(aln3) || !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
                            avn2.a(string, -avn2.a(string) / 2, i2 * 10 - aln2.a.length * 5, n4);
                            continue;
                        }
                        db.jn.a(bk.b.SIGN, aln2.renderIdList.get(i2), string, -avn2.a(string) / 2, i2 * 10 - aln2.a.length * 5, n4, false);
                    }
                }
            }
            finally {
                h.cCx = bl2;
            }
        }
        bfl.a(true);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        aF.glPopMatrix();
        if (n2 >= 0) {
            bfl.n(5890);
            bfl.F();
            bfl.n(5888);
        }
    }

    public boolean isSignWritten(aln aln2) {
        for (int i2 = 0; i2 < aln2.a.length; ++i2) {
            if (aln2.a[i2] == null || aln2.a[i2].c().isEmpty()) continue;
            return true;
        }
        return false;
    }
}

