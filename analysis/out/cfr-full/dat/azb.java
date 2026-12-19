/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 *  og
 *  org.lwjgl.input.Mouse
 *  tp
 *  xx
 */
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Mouse;

public class azb
extends ayl {
    private static final jy u = new jy("textures/gui/container/horse.png");
    private og v;
    private og w;
    private tp x;
    private float y;
    private float z;

    public azb(og og2, og og3, tp tp2) {
        super((xi)new xx(og2, og3, tp2, (wn)ave.A().h));
        this.v = og2;
        this.w = og3;
        this.x = tp2;
        this.p = false;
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
        if (this.x.cw()) {
            this.b(n4 + 79, n5 + 17, 0, this.g, 90, 54);
        }
        if (this.x.cO()) {
            this.b(n4 + 7, n5 + 35, 0, this.g + 54, 18, 18);
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        azc.a(n4 + 51, n5 + 60, 17, (float)(n4 + 51) - this.y, (float)(n5 + 75 - 50) - this.z, (pr)this.x);
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2 = aaW.a(aaW.c.MISC_INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        this.y = n2;
        this.z = n3;
        super.a(n2, n3, f2);
        aaW.eG(bl2);
    }
}

