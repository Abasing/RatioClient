/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avc
 *  aye
 *  bnq
 *  org.lwjgl.input.Mouse
 */
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.a.o;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Mouse;

public class azc
extends ayw {
    private float u;
    private float v;

    public azc(wn wn2) {
        super(wn2.bj);
        this.p = true;
    }

    @Override
    public void e() {
        if (this.j.c.h()) {
            this.j.a(new ayu(this.j.h));
        }
        this.a();
    }

    @Override
    public void b() {
        this.n.clear();
        if (this.j.c.h()) {
            this.j.a(new ayu(this.j.h));
        } else {
            super.b();
        }
    }

    @Override
    protected void b(int n2, int n3) {
        this.q.a(bnq.a((String)"container.crafting", (Object[])new Object[0]), 86, 16, 0x404040);
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2 = aaW.a(aaW.c.INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        super.a(n2, n3, f2);
        this.u = n2;
        this.v = n3;
        aaW.eG(bl2);
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(a);
        int n4 = this.i;
        int n5 = this.r;
        this.b(n4, n5, 0, 0, this.f, this.g);
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().ark();
        azc.a(n4 + 51, n5 + 75, 30, (float)(n4 + 51) - this.u, (float)(n5 + 75 - 50) - this.v, this.j.h);
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }

    public static void a(int n2, int n3, int n4, float f2, float f3, pr pr2) {
        net.badlion.a.o.cl = pr2;
        bfl.g();
        bfl.E();
        bfl.b(n2, n3, 50.0f);
        bfl.a(-n4, (float)n4, n4);
        bfl.b(180.0f, 0.0f, 0.0f, 1.0f);
        float f4 = pr2.aI;
        float f5 = pr2.y;
        float f6 = pr2.z;
        float f7 = pr2.aL;
        float f8 = pr2.aK;
        bfl.b(135.0f, 0.0f, 1.0f, 0.0f);
        avc.b();
        bfl.b(-135.0f, 0.0f, 1.0f, 0.0f);
        bfl.b(-((float)Math.atan(f3 / 40.0f)) * 20.0f, 1.0f, 0.0f, 0.0f);
        pr2.aI = (float)Math.atan(f2 / 40.0f) * 20.0f;
        pr2.y = (float)Math.atan(f2 / 40.0f) * 40.0f;
        pr2.z = -((float)Math.atan(f3 / 40.0f)) * 20.0f;
        pr2.aK = pr2.y;
        pr2.aL = pr2.y;
        bfl.b(0.0f, 0.0f, 0.0f);
        biu biu2 = ave.A().af();
        biu2.a(180.0f);
        biu2.a(false);
        biu2.a(pr2, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        biu2.a(true);
        pr2.aI = f4;
        pr2.y = f5;
        pr2.z = f6;
        pr2.aL = f7;
        pr2.aK = f8;
        bfl.F();
        avc.a();
        bfl.C();
        bfl.g(bqs.r);
        bfl.x();
        bfl.g(bqs.q);
        net.badlion.a.o.cl = null;
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.k == 0) {
            this.j.a((axu)new aye((axu)this, this.j.h.x()));
        }
        if (avs2.k == 1) {
            this.j.a(new ayf(this, this.j.h.x()));
        }
    }
}

