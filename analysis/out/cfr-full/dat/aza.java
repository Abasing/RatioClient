/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 *  og
 *  wm
 *  xw
 */
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;

public class aza
extends ayl {
    private static final jy u = new jy("textures/gui/container/hopper.png");
    private og v;
    private og w;

    public aza(wm wm2, og og2) {
        super((xi)new xw(wm2, og2, (wn)ave.A().h));
        this.v = wm2;
        this.w = og2;
        this.p = false;
        this.g = 133;
    }

    @Override
    protected void b(int n2, int n3) {
        this.q.a(this.w.f_().c(), 8, 6, 0x404040);
        this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, 0x404040);
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(u);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.g);
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }
}

