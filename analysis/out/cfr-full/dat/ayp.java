/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 *  og
 *  wm
 *  xm
 */
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;

public class ayp
extends ayl {
    private static final jy u = new jy("textures/gui/container/brewing_stand.png");
    private final wm v;
    private og w;

    public ayp(wm wm2, og og2) {
        super((xi)new xm(wm2, og2));
        this.v = wm2;
        this.w = og2;
    }

    @Override
    protected void b(int n2, int n3) {
        String string = this.w.f_().c();
        this.q.a(string, this.f / 2 - this.q.a(string) / 2, 6, 0x404040);
        this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, 0x404040);
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(u);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.g);
        int n6 = this.w.a_(0);
        if (n6 > 0) {
            int n7 = (int)(28.0f * (1.0f - (float)n6 / 400.0f));
            if (n7 > 0) {
                this.b(n4 + 97, n5 + 16, 176, 0, 9, n7);
            }
            int n8 = n6 / 2 % 7;
            switch (n8) {
                case 0: {
                    n7 = 29;
                    break;
                }
                case 1: {
                    n7 = 24;
                    break;
                }
                case 2: {
                    n7 = 20;
                    break;
                }
                case 3: {
                    n7 = 16;
                    break;
                }
                case 4: {
                    n7 = 11;
                    break;
                }
                case 5: {
                    n7 = 6;
                    break;
                }
                case 6: {
                    n7 = 0;
                }
            }
            if (n7 > 0) {
                this.b(n4 + 65, n5 + 14 + 29 - n7, 185, 29 - n7, 12, n7);
            }
        }
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }
}

