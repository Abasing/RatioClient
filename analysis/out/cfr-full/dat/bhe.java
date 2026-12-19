/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afs
 *  aky
 *  baz
 *  bbk
 *  bhd
 *  cj
 *  jy
 */
import java.util.Calendar;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.util.U;

public class bhe
extends bhd<aky> {
    private static final jy c = new jy("textures/entity/chest/trapped_double.png");
    private static final jy d = new jy("textures/entity/chest/christmas_double.png");
    private static final jy e = new jy("textures/entity/chest/normal_double.png");
    private static final jy f = new jy("textures/entity/chest/trapped.png");
    private static final jy g = new jy("textures/entity/chest/christmas.png");
    private static final jy h = new jy("textures/entity/chest/normal.png");
    private baz i = new baz();
    private baz j = new bbk();
    private boolean k;

    public bhe() {
        Calendar calendar = Calendar.getInstance();
        if (calendar.get(2) + 1 == 12 && calendar.get(5) >= 24 && calendar.get(5) <= 26) {
            this.k = true;
        }
    }

    public void a(aky aky2, double d2, double d3, double d4, float f2, int n2) {
        afh afh2;
        int n3;
        bfl.j();
        bfl.c(515);
        bfl.a(true);
        if (!aky2.t()) {
            n3 = 0;
        } else {
            afh2 = aky2.w();
            n3 = aky2.u();
            if (afh2 instanceof afs && n3 == 0) {
                ((afs)afh2).e(aky2.z(), aky2.v(), aky2.z().p(aky2.v()));
                n3 = aky2.u();
            }
            aky2.m();
        }
        if (aky2.f == null && aky2.h == null) {
            float f3;
            if (aky2.g == null && aky2.i == null) {
                afh2 = this.i;
                if (n2 >= 0) {
                    this.a(a[n2]);
                    bfl.n(5890);
                    bfl.E();
                    bfl.a(4.0f, 4.0f, 1.0f);
                    bfl.b(0.0625f, 0.0625f, 0.0625f);
                    bfl.n(5888);
                } else if (this.k) {
                    this.a(g);
                } else if (aky2.n() == 1) {
                    this.a(f);
                } else {
                    this.a(h);
                }
            } else {
                afh2 = this.j;
                if (n2 >= 0) {
                    this.a(a[n2]);
                    bfl.n(5890);
                    bfl.E();
                    bfl.a(8.0f, 4.0f, 1.0f);
                    bfl.b(0.0625f, 0.0625f, 0.0625f);
                    bfl.n(5888);
                } else if (this.k) {
                    this.a(d);
                } else if (aky2.n() == 1) {
                    this.a(c);
                } else {
                    this.a(e);
                }
            }
            bfl.E();
            bfl.B();
            if (n2 < 0) {
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            }
            bfl.b((float)d2, (float)d3 + 1.0f, (float)d4 + 1.0f);
            bfl.a(1.0f, -1.0f, -1.0f);
            bfl.b(0.5f, 0.5f, 0.5f);
            int n4 = 0;
            if (n3 == 2) {
                n4 = 180;
            }
            if (n3 == 3) {
                n4 = 0;
            }
            if (n3 == 4) {
                n4 = 90;
            }
            if (n3 == 5) {
                n4 = -90;
            }
            if (n3 == 2 && aky2.g != null) {
                bfl.b(1.0f, 0.0f, 0.0f);
            }
            if (n3 == 5 && aky2.i != null) {
                bfl.b(0.0f, 0.0f, -1.0f);
            }
            bfl.b((float)n4, 0.0f, 1.0f, 0.0f);
            bfl.b(-0.5f, -0.5f, -0.5f);
            float f4 = aky2.k + (aky2.j - aky2.k) * f2;
            if (aky2.f != null && (f3 = aky2.f.k + (aky2.f.j - aky2.f.k) * f2) > f4) {
                f4 = f3;
            }
            if (aky2.h != null && (f3 = aky2.h.k + (aky2.h.j - aky2.h.k) * f2) > f4) {
                f4 = f3;
            }
            f4 = 1.0f - f4;
            f4 = 1.0f - f4 * f4 * f4;
            ((baz)afh2).a.f = -(f4 * (float)Math.PI / 2.0f);
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (aky2.g == null && aky2.i == null && ais2.aDe() && !aky2.v().equals((Object)cj.a)) {
                U u2 = aky2.n() == 1 ? ais2.trappedChestColor.Ay() : ais2.chestColor.Ay();
                db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, (float)u2.getAlpha() / 255.0f);
            }
            afh2.a();
            bfl.C();
            bfl.F();
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            if (n2 >= 0) {
                bfl.n(5890);
                bfl.F();
                bfl.n(5888);
            }
        }
    }
}

