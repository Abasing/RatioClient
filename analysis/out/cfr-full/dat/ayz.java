/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alh
 *  jy
 *  og
 *  wm
 *  xu
 */
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;

public class ayz
extends ayl {
    private static final jy u = new jy("textures/gui/container/furnace.png");
    private final wm v;
    private og w;

    public ayz(wm wm2, og og2) {
        super((xi)new xu(wm2, og2));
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
        int n4;
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(u);
        int n5 = (this.l - this.f) / 2;
        int n6 = (this.m - this.g) / 2;
        this.b(n5, n6, 0, 0, this.f, this.g);
        if (alh.a((og)this.w)) {
            n4 = this.i(13);
            this.b(n5 + 56, n6 + 36 + 12 - n4, 176, 12 - n4, 14, n4 + 1);
        }
        n4 = this.h(24);
        this.b(n5 + 79, n6 + 34, 176, 14, n4 + 1, 16);
        cz.m(n5, n6, this.f, this.g, this.l, this.m);
    }

    private int h(int n2) {
        int n3 = this.w.a_(2);
        int n4 = this.w.a_(3);
        return n4 != 0 && n3 != 0 ? n3 * n2 / n4 : 0;
    }

    private int i(int n2) {
        int n3 = this.w.a_(1);
        if (n3 == 0) {
            n3 = 200;
        }
        return this.w.a_(0) * n2 / n3;
    }
}

