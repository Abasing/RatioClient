/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  cj
 *  jy
 *  wm
 *  xq
 */
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;

public class ays
extends ayl {
    private static final jy u = new jy("textures/gui/container/crafting_table.png");

    public ays(wm wm2, adm adm2) {
        this(wm2, adm2, cj.a);
    }

    public ays(wm wm2, adm adm2, cj cj2) {
        super((xi)new xq(wm2, adm2, cj2));
    }

    @Override
    protected void b(int n2, int n3) {
        this.q.a(bnq.a((String)"container.crafting", (Object[])new Object[0]), 28, 6, 0x404040);
        this.q.a(bnq.a((String)"container.inventory", (Object[])new Object[0]), 8, this.g - 96 + 2, 0x404040);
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

