/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  aci
 *  ack
 *  avc
 *  aye
 *  ayt
 *  bnq
 *  com.google.common.collect.Lists
 *  jy
 *  ns
 *  og
 *  oq
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  wm
 *  xn
 *  yz
 *  zy
 */
import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.a.nz;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ayu
extends ayw {
    private static final jy u = new jy("textures/gui/container/creative_inventory/tabs.png");
    private static oq v = new oq("tmp", true, 45);
    private static int w = yz.b.a();
    private float x;
    private boolean y;
    private boolean z;
    private avw A;
    private List<yg> B;
    private yg C;
    private boolean D;
    private ayt E;

    public ayu(wn wn2) {
        super(new a(wn2));
        wn2.bk = this.h;
        this.p = true;
        this.g = 136;
        this.f = 195;
    }

    @Override
    public void e() {
        if (!this.j.c.h()) {
            this.j.a(new azc(this.j.h));
        }
        this.a();
    }

    @Override
    protected void a(yg yg2, int n2, int n3, int n4) {
        this.D = true;
        boolean bl2 = n4 == 1;
        int n5 = n4 = n2 == -999 && n4 == 0 ? 4 : n4;
        if (yg2 == null && w != yz.m.a() && n4 != 5) {
            wm wm2 = this.j.h.bi;
            if (wm2.p() != null) {
                if (n3 == 0) {
                    this.j.h.a(wm2.p(), true);
                    this.j.c.a(wm2.p());
                    wm2.b((zx)null);
                }
                if (n3 == 1) {
                    zx zx2 = wm2.p().a(1);
                    this.j.h.a(zx2, true);
                    this.j.c.a(zx2);
                    if (wm2.p().b == 0) {
                        wm2.b((zx)null);
                    }
                }
            }
        } else if (yg2 == this.C && bl2) {
            for (int i2 = 0; i2 < this.j.h.bj.a().size(); ++i2) {
                this.j.c.a((zx)null, i2);
            }
        } else if (w == yz.m.a()) {
            if (yg2 == this.C) {
                this.j.h.bi.b((zx)null);
            } else if (n4 == 4 && yg2 != null && yg2.e()) {
                zx zx3 = yg2.a(n3 == 0 ? 1 : yg2.d().c());
                this.j.h.a(zx3, true);
                this.j.c.a(zx3);
            } else if (n4 == 4 && this.j.h.bi.p() != null) {
                this.j.h.a(this.j.h.bi.p(), true);
                this.j.c.a(this.j.h.bi.p());
                this.j.h.bi.b((zx)null);
            } else {
                this.j.h.bj.a(yg2 == null ? n2 : ((b)((b)yg2)).b.e, n3, n4, (wn)this.j.h);
                this.j.h.bj.b();
            }
        } else if (n4 != 5 && yg2.d == v) {
            wm wm3 = this.j.h.bi;
            zx zx4 = wm3.p();
            zx zx5 = yg2.d();
            if (n4 == 2) {
                if (zx5 != null && n3 >= 0 && n3 < 9) {
                    zx zx6 = zx5.k();
                    zx6.b = zx6.c();
                    this.j.h.bi.a(n3, zx6);
                    this.j.h.bj.b();
                }
                return;
            }
            if (n4 == 3) {
                if (wm3.p() == null && yg2.e()) {
                    zx zx7 = yg2.d().k();
                    zx7.b = zx7.c();
                    wm3.b(zx7);
                }
                return;
            }
            if (n4 == 4) {
                if (zx5 != null) {
                    zx zx8 = zx5.k();
                    zx8.b = n3 == 0 ? 1 : zx8.c();
                    this.j.h.a(zx8, true);
                    this.j.c.a(zx8);
                }
                return;
            }
            if (zx4 != null && zx5 != null && zx4.a(zx5)) {
                if (n3 == 0) {
                    if (bl2) {
                        zx4.b = zx4.c();
                    } else if (zx4.b < zx4.c()) {
                        ++zx4.b;
                    }
                } else if (zx4.b <= 1) {
                    wm3.b((zx)null);
                } else {
                    --zx4.b;
                }
            } else if (zx5 != null && zx4 == null) {
                wm3.b(zx.b(zx5));
                zx4 = wm3.p();
                if (bl2) {
                    zx4.b = zx4.c();
                }
            } else {
                wm3.b((zx)null);
            }
        } else {
            this.h.a(yg2 == null ? n2 : yg2.e, n3, n4, (wn)this.j.h);
            if (xi.c(n3) == 2) {
                for (int i3 = 0; i3 < 9; ++i3) {
                    this.j.c.a(this.h.a(45 + i3).d(), 36 + i3);
                }
            } else if (yg2 != null) {
                zx zx9 = this.h.a(yg2.e).d();
                this.j.c.a(zx9, yg2.e - this.h.c.size() + 9 + 36);
            }
        }
    }

    @Override
    protected void a() {
        int n2 = this.i;
        super.a();
        if (this.A != null && this.i != n2) {
            this.A.a = this.i + 82;
        }
    }

    @Override
    public void b() {
        if (this.j.c.h()) {
            super.b();
            this.n.clear();
            Keyboard.enableRepeatEvents((boolean)true);
            this.A = new avw(0, this.q, this.i + 82, this.r + 6, 89, this.q.a);
            this.A.f(15);
            this.A.a(false);
            this.A.e(false);
            this.A.g(0xFFFFFF);
            int n2 = w;
            w = -1;
            this.b(yz.a[n2]);
            this.E = new ayt(this.j);
            this.j.h.bj.a((xn)this.E);
        } else {
            this.j.a(new azc(this.j.h));
        }
    }

    @Override
    public void m() {
        super.m();
        if (this.j.h != null && this.j.h.bi != null) {
            this.j.h.bj.b((xn)this.E);
        }
        Keyboard.enableRepeatEvents((boolean)false);
    }

    @Override
    protected void a(char c2, int n2) {
        nz nz2 = db.getInstance().fI().r(nz.class);
        if (nz2 != null && nz2.rr()) {
            return;
        }
        if (w != yz.g.a()) {
            if (avh.a(this.j.t.ak)) {
                this.b(yz.g);
            } else {
                super.a(c2, n2);
            }
        } else {
            if (this.D) {
                this.D = false;
                this.A.a("");
            }
            if (!this.b(n2)) {
                if (this.A.a(c2, n2)) {
                    this.h();
                } else {
                    super.a(c2, n2);
                }
            }
        }
    }

    private void h() {
        a a2 = (a)this.h;
        a2.a.clear();
        for (zw zw2 : zw.e) {
            if (zw2 == null || zw2.c() == null) continue;
            zw2.a(zw2, (yz)null, a2.a);
        }
        for (aci aci2 : aci.b) {
            if (aci2 == null || aci2.C == null) continue;
            zy.cd.a(aci2, a2.a);
        }
        Iterator<zx> iterator = a2.a.iterator();
        String string = this.A.b().toLowerCase();
        while (iterator.hasNext()) {
            zx zx2 = (zx)iterator.next();
            boolean bl2 = false;
            for (String string2 : zx2.a((wn)this.j.h, this.j.t.y)) {
                if (!a.a((String)string2).toLowerCase().contains(string)) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            iterator.remove();
        }
        this.x = 0.0f;
        a2.a(0.0f);
    }

    @Override
    protected void b(int n2, int n3) {
        yz yz2 = yz.a[w];
        if (yz2.h()) {
            bfl.k();
            this.q.a(bnq.a((String)yz2.c(), (Object[])new Object[0]), 8, 6, 0x404040);
        }
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        if (n4 == 0) {
            int n5 = n2 - this.i;
            int n6 = n3 - this.r;
            for (yz yz2 : yz.a) {
                if (!this.a(yz2, n5, n6)) continue;
                return;
            }
        }
        super.a(n2, n3, n4);
    }

    @Override
    protected void b(int n2, int n3, int n4) {
        if (n4 == 0) {
            int n5 = n2 - this.i;
            int n6 = n3 - this.r;
            for (yz yz2 : yz.a) {
                if (!this.a(yz2, n5, n6)) continue;
                this.b(yz2);
                return;
            }
        }
        super.b(n2, n3, n4);
    }

    private boolean i() {
        return w != yz.m.a() && yz.a[w].j() && ((a)this.h).e();
    }

    private void b(yz yz2) {
        int n2 = w;
        w = yz2.a();
        a a2 = (a)this.h;
        this.s.clear();
        a2.a.clear();
        yz2.a(a2.a);
        if (yz2 == yz.m) {
            xi xi2 = this.j.h.bj;
            if (this.B == null) {
                this.B = a2.c;
            }
            a2.c = Lists.newArrayList();
            for (int i2 = 0; i2 < xi2.c.size(); ++i2) {
                int n3;
                int n4;
                int n5;
                b b2 = new b(xi2.c.get(i2), i2);
                a2.c.add(b2);
                if (i2 >= 5 && i2 < 9) {
                    n5 = i2 - 5;
                    n4 = n5 / 2;
                    n3 = n5 % 2;
                    b2.f = 9 + n4 * 54;
                    b2.g = 6 + n3 * 27;
                    continue;
                }
                if (i2 >= 0 && i2 < 5) {
                    b2.g = -2000;
                    b2.f = -2000;
                    continue;
                }
                if (i2 >= xi2.c.size()) continue;
                n5 = i2 - 9;
                n4 = n5 % 9;
                n3 = n5 / 9;
                b2.f = 9 + n4 * 18;
                b2.g = i2 >= 36 ? 112 : 54 + n3 * 18;
            }
            this.C = new yg((og)v, 0, 173, 112);
            a2.c.add(this.C);
        } else if (n2 == yz.m.a()) {
            a2.c = this.B;
            this.B = null;
        }
        if (this.A != null) {
            if (yz2 == yz.g) {
                this.A.e(true);
                this.A.d(false);
                this.A.b(true);
                this.A.a("");
                this.h();
            } else {
                this.A.e(false);
                this.A.d(true);
                this.A.b(false);
            }
        }
        this.x = 0.0f;
        a2.a(0.0f);
    }

    @Override
    public void k() {
        boolean bl2;
        super.k();
        int n2 = Mouse.getEventDWheel();
        nz nz2 = db.getInstance().fI().r(nz.class);
        boolean bl3 = bl2 = nz2 != null && nz2.rs();
        if (n2 != 0 && this.i() && !bl2) {
            int n3 = ((a)this.h).a.size() / 9 - 5;
            if (n2 > 0) {
                n2 = 1;
            }
            if (n2 < 0) {
                n2 = -1;
            }
            this.x = (float)((double)this.x - (double)n2 / (double)n3);
            this.x = ns.a((float)this.x, (float)0.0f, (float)1.0f);
            ((a)this.h).a(this.x);
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        boolean bl2 = aaW.a(aaW.c.INVENTORY);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        boolean bl3 = Mouse.isButtonDown((int)0);
        int n4 = this.i;
        int n5 = this.r;
        int n6 = n4 + 175;
        int n7 = n5 + 18;
        int n8 = n6 + 14;
        int n9 = n7 + 112;
        if (!this.z && bl3 && n2 >= n6 && n3 >= n7 && n2 < n8 && n3 < n9) {
            this.y = this.i();
        }
        if (!bl3) {
            this.y = false;
        }
        this.z = bl3;
        if (this.y) {
            this.x = ((float)(n3 - n7) - 7.5f) / ((float)(n9 - n7) - 15.0f);
            this.x = ns.a((float)this.x, (float)0.0f, (float)1.0f);
            ((a)this.h).a(this.x);
        }
        super.a(n2, n3, f2);
        for (yz yz2 : yz.a) {
            if (this.b(yz2, n2, n3)) break;
        }
        if (this.C != null && w == yz.m.a() && this.c(this.C.f, this.C.g, 16, 16, n2, n3)) {
            this.a(bnq.a((String)"inventory.binSlot", (Object[])new Object[0]), n2, n3);
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.f();
        aaW.eG(bl2);
    }

    @Override
    protected void a(zx zx2, int n2, int n3) {
        if (w == yz.g.a()) {
            Map map;
            List<String> list = zx2.a((wn)this.j.h, this.j.t.y);
            yz yz2 = zx2.b().c();
            if (yz2 == null && zx2.b() == zy.cd && (map = ack.a((zx)zx2)).size() == 1) {
                aci aci2 = aci.c((int)((Integer)map.keySet().iterator().next()));
                for (yz yz3 : yz.a) {
                    if (!yz3.a(aci2.C)) continue;
                    yz2 = yz3;
                    break;
                }
            }
            if (yz2 != null) {
                list.add(1, "" + a.r + a.j + bnq.a((String)yz2.c(), (Object[])new Object[0]));
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                if (i2 == 0) {
                    list.set(i2, zx2.u().e + list.get(i2));
                    continue;
                }
                list.set(i2, a.h + list.get(i2));
            }
            this.a(list, n2, n3);
        } else {
            super.a(zx2, n2, n3);
        }
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        bfl.j();
        bfl.m(256);
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        yz yz2 = yz.a[w];
        this.j.P().a(new jy("textures/gui/container/creative_inventory/tab_" + yz2.g()));
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.b(this.i, this.r, 0, 0, this.f, this.g);
        this.A.g();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        int n4 = this.i + 175;
        int n5 = this.r + 18;
        int n6 = n5 + 112;
        this.j.P().a(u);
        if (yz2.j()) {
            this.b(n4, n5 + (int)((float)(n6 - n5 - 17) * this.x), 232 + (this.i() ? 0 : 12), 0, 12, 15);
        }
        avc.c();
        for (yz yz3 : yz.a) {
            this.j.P().a(u);
            if (yz3.a() == w) continue;
            db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
            this.a(yz3);
        }
        this.j.P().a(u);
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.a(yz2);
        if (yz2 == yz.m) {
            azc.a(this.i + 43, this.r + 45, 20, this.i + 43 - n2, this.r + 45 - 30 - n3, this.j.h);
        }
        cz.m(this.i, this.r - 25, this.f, this.g + 50, this.l, this.m);
    }

    protected boolean a(yz yz2, int n2, int n3) {
        int n4 = yz2.l();
        int n5 = 28 * n4;
        int n6 = 0;
        if (n4 == 5) {
            n5 = this.f - 28 + 2;
        } else if (n4 > 0) {
            n5 += n4;
        }
        n6 = yz2.m() ? (n6 -= 32) : (n6 += this.g);
        return n2 >= n5 && n2 <= n5 + 28 && n3 >= n6 && n3 <= n6 + 32;
    }

    protected boolean b(yz yz2, int n2, int n3) {
        int n4 = yz2.l();
        int n5 = 28 * n4;
        int n6 = 0;
        if (n4 == 5) {
            n5 = this.f - 28 + 2;
        } else if (n4 > 0) {
            n5 += n4;
        }
        n6 = yz2.m() ? (n6 -= 32) : (n6 += this.g);
        if (this.c(n5 + 3, n6 + 3, 23, 27, n2, n3)) {
            this.a(bnq.a((String)yz2.c(), (Object[])new Object[0]), n2, n3);
            return true;
        }
        return false;
    }

    protected void a(yz yz2) {
        boolean bl2 = yz2.a() == w;
        boolean bl3 = yz2.m();
        int n2 = yz2.l();
        int n3 = n2 * 28;
        int n4 = 0;
        int n5 = this.i + 28 * n2;
        int n6 = this.r;
        int n7 = 32;
        if (bl2) {
            n4 += 32;
        }
        if (n2 == 5) {
            n5 = this.i + this.f - 28;
        } else if (n2 > 0) {
            n5 += n2;
        }
        if (bl3) {
            n6 -= 28;
        } else {
            n4 += 64;
            n6 += this.g - 4;
        }
        bfl.f();
        bfl.j();
        bfl.d();
        bfl.c(513);
        this.b(n5, n6, n3, n4, 28, n7);
        bfl.c(515);
        bfl.c();
        bfl.i();
        this.e = 100.0f;
        this.k.a = 100.0f;
        n6 = n6 + 8 + (bl3 ? 1 : -1);
        bfl.e();
        bfl.B();
        zx zx2 = yz2.d();
        this.k.b(zx2, n5 += 6, n6);
        this.k.a(this.q, zx2, n5, n6);
        bfl.f();
        this.k.a = 0.0f;
        this.e = 0.0f;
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

    public int f() {
        return w;
    }

    class b
    extends yg {
        private final yg b;

        public b(yg yg2, int n2) {
            super(yg2.d, n2, 0, 0);
            this.b = yg2;
        }

        @Override
        public void a(wn wn2, zx zx2) {
            this.b.a(wn2, zx2);
        }

        @Override
        public boolean a(zx zx2) {
            return this.b.a(zx2);
        }

        @Override
        public zx d() {
            return this.b.d();
        }

        @Override
        public boolean e() {
            return this.b.e();
        }

        @Override
        public void d(zx zx2) {
            this.b.d(zx2);
        }

        @Override
        public void f() {
            this.b.f();
        }

        @Override
        public int a() {
            return this.b.a();
        }

        @Override
        public int b(zx zx2) {
            return this.b.b(zx2);
        }

        @Override
        public String c() {
            return this.b.c();
        }

        @Override
        public zx a(int n2) {
            return this.b.a(n2);
        }

        @Override
        public boolean a(og og2, int n2) {
            return this.b.a(og2, n2);
        }
    }

    public static class a
    extends xi {
        public List<zx> a = Lists.newArrayList();
        private float previousScroll;

        public a(wn wn2) {
            int n2;
            wm wm2 = wn2.bi;
            for (n2 = 0; n2 < 5; ++n2) {
                for (int i2 = 0; i2 < 9; ++i2) {
                    this.a(new yg((og)v, n2 * 9 + i2, 9 + i2 * 18, 18 + n2 * 18));
                }
            }
            for (n2 = 0; n2 < 9; ++n2) {
                this.a(new yg((og)wm2, n2, 9 + n2 * 18, 112));
            }
            this.a(0.0f);
        }

        @Override
        public boolean a(wn wn2) {
            return true;
        }

        public void a(float f2) {
            int n2 = (this.a.size() + 9 - 1) / 9 - 5;
            int n3 = (int)((double)(f2 * (float)n2) + 0.5);
            if (n3 < 0) {
                n3 = 0;
            }
            for (int i2 = 0; i2 < 5; ++i2) {
                for (int i3 = 0; i3 < 9; ++i3) {
                    int n4 = i3 + (i2 + n3) * 9;
                    if (n4 >= 0 && n4 < this.a.size()) {
                        v.a(i3 + i2 * 9, this.a.get(n4));
                        continue;
                    }
                    v.a(i3 + i2 * 9, (zx)null);
                }
            }
            if (f2 != this.previousScroll) {
                this.previousScroll = f2;
                db.jK.bz(0);
            }
        }

        public boolean e() {
            return this.a.size() > 45;
        }

        @Override
        protected void a(int n2, int n3, boolean bl2, wn wn2) {
        }

        @Override
        public zx b(wn wn2, int n2) {
            yg yg2;
            if (n2 >= this.c.size() - 9 && n2 < this.c.size() && (yg2 = (yg)this.c.get(n2)) != null && yg2.e()) {
                yg2.d(null);
            }
            return null;
        }

        @Override
        public boolean a(zx zx2, yg yg2) {
            return yg2.g > 90;
        }

        @Override
        public boolean b(yg yg2) {
            return yg2.d instanceof wm || yg2.g > 90 && yg2.f <= 162;
        }
    }
}

