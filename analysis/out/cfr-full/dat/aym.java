/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnq
 *  em
 *  ff
 *  im
 *  io.netty.buffer.Unpooled
 *  jy
 *  og
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  wm
 *  xk
 *  xn
 */
import io.netty.buffer.Unpooled;
import java.util.List;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class aym
extends ayl
implements xn {
    private static final jy u = new jy("textures/gui/container/anvil.png");
    private xk v;
    private avw w;
    private wm x;

    public aym(wm wm2, adm adm2) {
        super((xi)new xk(wm2, adm2, (wn)ave.A().h));
        this.x = wm2;
        this.v = (xk)this.h;
    }

    @Override
    public void b() {
        super.b();
        Keyboard.enableRepeatEvents((boolean)true);
        int n2 = (this.l - this.f) / 2;
        int n3 = (this.m - this.g) / 2;
        this.w = new avw(0, this.q, n2 + 62, n3 + 24, 103, 12);
        this.w.g(-1);
        this.w.h(-1);
        this.w.a(false);
        this.w.f(30);
        this.h.b(this);
        this.h.a(this);
    }

    @Override
    public void m() {
        super.m();
        Keyboard.enableRepeatEvents((boolean)false);
        this.h.b(this);
    }

    @Override
    protected void b(int n2, int n3) {
        bfl.f();
        bfl.k();
        this.q.a(bnq.a((String)"container.repair", (Object[])new Object[0]), 60, 6, 0x404040);
        if (this.v.a > 0) {
            int n4 = 8453920;
            boolean bl2 = true;
            String string = bnq.a((String)"container.repair.cost", (Object[])new Object[]{this.v.a});
            if (this.v.a >= 40 && !this.j.h.bA.d) {
                string = bnq.a((String)"container.repair.expensive", (Object[])new Object[0]);
                n4 = 0xFF6060;
            } else if (!this.v.a(2).e()) {
                bl2 = false;
            } else if (!this.v.a(2).a(this.x.d)) {
                n4 = 0xFF6060;
            }
            if (bl2) {
                int n5 = 0xFF000000 | (n4 & 0xFCFCFC) >> 2 | n4 & 0xFF000000;
                int n6 = this.f - 8 - this.q.a(string);
                int n7 = 67;
                if (this.q.a()) {
                    aym.a(n6 - 3, n7 - 2, this.f - 7, n7 + 10, -16777216);
                    aym.a(n6 - 2, n7 - 1, this.f - 8, n7 + 9, -12895429);
                } else {
                    this.q.a(string, n6, n7 + 1, n5);
                    this.q.a(string, n6 + 1, n7, n5);
                    this.q.a(string, n6 + 1, n7 + 1, n5);
                }
                this.q.a(string, n6, n7, n4);
            }
        }
        bfl.e();
    }

    @Override
    protected void a(char c2, int n2) {
        if (this.w.a(c2, n2)) {
            this.a();
        } else {
            super.a(c2, n2);
        }
    }

    private void a() {
        String string = this.w.b();
        yg yg2 = this.v.a(0);
        if (yg2 != null && yg2.e() && !yg2.d().s() && string.equals(yg2.d().q())) {
            string = "";
        }
        this.v.a(string);
        this.j.h.a.a((ff)new im("MC|ItemName", new em(Unpooled.buffer()).a(string)));
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        super.a(n2, n3, n4);
        this.w.a(n2, n3, n4);
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2 = aaW.a(aaW.c.MISC_INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        super.a(n2, n3, f2);
        bfl.f();
        bfl.k();
        this.w.g();
        aaW.eG(bl2);
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(u);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.g);
        this.b(n4 + 59, n5 + 20, 0, this.g + (this.v.a(0).e() ? 0 : 16), 110, 16);
        if ((this.v.a(0).e() || this.v.a(1).e()) && !this.v.a(2).e()) {
            this.b(n4 + 99, n5 + 45, this.f, 0, 28, 21);
        }
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }

    public void a(xi xi2, List<zx> list) {
        this.a(xi2, 0, xi2.a(0).d());
    }

    public void a(xi xi2, int n2, zx zx2) {
        if (n2 == 0) {
            this.w.a(zx2 == null ? "" : zx2.q());
            this.w.c(zx2 != null);
            if (zx2 != null) {
                this.a();
            }
        }
    }

    public void a(xi xi2, int n2, int n3) {
    }

    public void a(xi xi2, og og2) {
    }
}

