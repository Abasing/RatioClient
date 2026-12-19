/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 *  og
 *  wm
 *  xr
 */
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;

public class ayv
extends ayl {
    private static final jy v = new jy("textures/gui/container/dispenser.png");
    private final wm w;
    public og u;

    public ayv(wm wm2, og og2) {
        super((xi)new xr((og)wm2, og2));
        this.w = wm2;
        this.u = og2;
    }

    @Override
    protected void b(int n2, int n3) {
        String string = this.u.f_().c();
        this.q.a(string, this.f / 2 - this.q.a(string) / 2, 6, 0x404040);
        this.q.a(this.w.f_().c(), 8, this.g - 96 + 2, 0x404040);
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(v);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.g);
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }
}

