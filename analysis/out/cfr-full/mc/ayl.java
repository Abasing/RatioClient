/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.lwjgl.input.Keyboard
 */
import com.google.common.collect.Sets;
import java.util.Set;
import org.lwjgl.input.Keyboard;

public abstract class ayl
extends axu {
    protected static final jy a = new jy("textures/gui/container/inventory.png");
    protected int f = 176;
    protected int g = 166;
    public xi h;
    protected int i;
    protected int r;
    private yg u;
    private yg v;
    private boolean w;
    private zx x;
    private int y;
    private int z;
    private yg A;
    private long B;
    private zx C;
    private yg D;
    private long E;
    protected final Set<yg> s = Sets.newHashSet();
    protected boolean t;
    private int F;
    private int G;
    private boolean H;
    private int I;
    private long J;
    private yg K;
    private int L;
    private boolean M;
    private zx N;

    public ayl(xi xi2) {
        this.h = xi2;
        this.H = true;
    }

    @Override
    public void b() {
        super.b();
        this.j.h.bk = this.h;
        this.i = (this.l - this.f) / 2;
        this.r = (this.m - this.g) / 2;
    }

    @Override
    public void a(int n2, int n3, float f2) {
        int cfr_renamed_2;
        int cfr_renamed_0;
        Object object;
        this.c();
        int n4 = this.i;
        cfr_renamed_1 = this.r;
        this.a(f2, n2, n3);
        bfl.C();
        avc.a();
        bfl.f();
        bfl.i();
        super.a(n2, n3, f2);
        avc.c();
        bfl.E();
        bfl.b(n4, cfr_renamed_1, 0.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.B();
        this.u = null;
        cfr_renamed_1 = 240;
        cfr_renamed_1 = 240;
        bqs.a(bqs.r, (float)cfr_renamed_1 / 1.0f, (float)cfr_renamed_1 / 1.0f);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < this.h.c.size(); ++cfr_renamed_1) {
            object = this.h.c.get(cfr_renamed_1);
            this.a((yg)object);
            if (!this.a((yg)object, n2, n3) || !((yg)object).b()) continue;
            this.u = object;
            bfl.f();
            bfl.i();
            cfr_renamed_0 = ((yg)object).f;
            cfr_renamed_2 = ((yg)object).g;
            bfl.a(true, true, true, false);
            this.a(cfr_renamed_0, cfr_renamed_2, cfr_renamed_0 + 16, cfr_renamed_2 + 16, -2130706433, -2130706433);
            bfl.a(true, true, true, true);
            bfl.e();
            bfl.j();
        }
        avc.a();
        this.b(n2, n3);
        avc.c();
        wm wm2 = this.j.h.bi;
        Object object2 = object = this.x == null ? wm2.p() : this.x;
        if (object != null) {
            cfr_renamed_0 = 8;
            cfr_renamed_2 = this.x == null ? 8 : 16;
            String string = null;
            if (this.x != null && this.w) {
                object = ((zx)object).k();
                ((zx)object).b = ns.f((float)((zx)object).b / 2.0f);
            } else if (this.t && this.s.size() > 1) {
                object = ((zx)object).k();
                ((zx)object).b = this.I;
                if (((zx)object).b == 0) {
                    string = "" + (Object)((Object)a.o) + "0";
                }
            }
            this.a((zx)object, n2 - n4 - cfr_renamed_0, n3 - cfr_renamed_1 - cfr_renamed_2, string);
        }
        if (this.C != null) {
            float f3 = (float)(ave.J() - this.B) / 100.0f;
            if (f3 >= 1.0f) {
                f3 = 1.0f;
                this.C = null;
            }
            cfr_renamed_2 = this.A.f - this.y;
            int cfr_renamed_4 = this.A.g - this.z;
            int cfr_renamed_5 = this.y + (int)((float)cfr_renamed_2 * f3);
            int cfr_renamed_6 = this.z + (int)((float)cfr_renamed_4 * f3);
            this.a(this.C, cfr_renamed_5, cfr_renamed_6, null);
        }
        bfl.F();
        if (wm2.p() == null && this.u != null && this.u.e()) {
            zx cfr_renamed_7 = this.u.d();
            this.a(cfr_renamed_7, n2, n3);
        }
        bfl.e();
        bfl.j();
        avc.b();
    }

    private void a(zx zx2, int n2, int n3, String string) {
        bfl.b(0.0f, 0.0f, 32.0f);
        this.e = 200.0f;
        this.k.a = 200.0f;
        this.k.b(zx2, n2, n3);
        this.k.a(this.q, zx2, n2, n3 - (this.x == null ? 0 : 8), string);
        this.e = 0.0f;
        this.k.a = 0.0f;
    }

    protected void b(int n2, int n3) {
    }

    protected abstract void a(float var1, int var2, int var3);

    private void a(yg yg2) {
        int n2 = yg2.f;
        cfr_renamed_1 = yg2.g;
        zx cfr_renamed_0 = yg2.d();
        boolean cfr_renamed_2 = false;
        boolean cfr_renamed_4 = yg2 == this.v && this.x != null && !this.w;
        zx cfr_renamed_5 = this.j.h.bi.p();
        String cfr_renamed_6 = null;
        if (yg2 == this.v && this.x != null && this.w && cfr_renamed_0 != null) {
            cfr_renamed_0 = cfr_renamed_0.k();
            cfr_renamed_0.b /= 2;
        } else if (this.t && this.s.contains(yg2) && cfr_renamed_5 != null) {
            if (this.s.size() == 1) {
                return;
            }
            if (xi.a(yg2, cfr_renamed_5, true) && this.h.b(yg2)) {
                cfr_renamed_0 = cfr_renamed_5.k();
                cfr_renamed_2 = true;
                xi.a(this.s, this.F, cfr_renamed_0, yg2.d() == null ? 0 : yg2.d().b);
                if (cfr_renamed_0.b > cfr_renamed_0.c()) {
                    cfr_renamed_6 = (Object)((Object)a.o) + "" + cfr_renamed_0.c();
                    cfr_renamed_0.b = cfr_renamed_0.c();
                }
                if (cfr_renamed_0.b > yg2.b(cfr_renamed_0)) {
                    cfr_renamed_6 = (Object)((Object)a.o) + "" + yg2.b(cfr_renamed_0);
                    cfr_renamed_0.b = yg2.b(cfr_renamed_0);
                }
            } else {
                this.s.remove(yg2);
                this.a();
            }
        }
        this.e = 100.0f;
        this.k.a = 100.0f;
        if (cfr_renamed_0 == null && (cfr_renamed_1 = yg2.c()) != null) {
            bmi bmi2 = this.j.T().a(cfr_renamed_1);
            bfl.f();
            this.j.P().a(bmh.g);
            this.a(n2, cfr_renamed_1, bmi2, 16, 16);
            bfl.e();
            cfr_renamed_4 = true;
        }
        if (!cfr_renamed_4) {
            if (cfr_renamed_2) {
                ayl.a(n2, cfr_renamed_1, n2 + 16, cfr_renamed_1 + 16, -2130706433);
            }
            bfl.j();
            this.k.b(cfr_renamed_0, n2, cfr_renamed_1);
            this.k.a(this.q, cfr_renamed_0, n2, cfr_renamed_1, cfr_renamed_6);
        }
        this.k.a = 0.0f;
        this.e = 0.0f;
    }

    private void a() {
        zx zx2 = this.j.h.bi.p();
        if (zx2 == null || !this.t) {
            return;
        }
        this.I = zx2.b;
        for (yg yg2 : this.s) {
            zx zx3 = zx2.k();
            int cfr_renamed_0 = yg2.d() == null ? 0 : yg2.d().b;
            xi.a(this.s, this.F, zx3, cfr_renamed_0);
            if (zx3.b > zx3.c()) {
                zx3.b = zx3.c();
            }
            if (zx3.b > yg2.b(zx3)) {
                zx3.b = yg2.b(zx3);
            }
            this.I -= zx3.b - cfr_renamed_0;
        }
    }

    private yg c(int n2, int n3) {
        for (cfr_renamed_1 = 0; cfr_renamed_1 < this.h.c.size(); ++cfr_renamed_1) {
            yg yg2 = this.h.c.get(cfr_renamed_1);
            if (!this.a(yg2, n2, n3)) continue;
            return yg2;
        }
        return null;
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        super.a(n2, n3, n4);
        boolean bl2 = n4 == this.j.t.aj.i() + 100;
        yg cfr_renamed_0 = this.c(n2, n3);
        long cfr_renamed_2 = ave.J();
        this.M = this.K == cfr_renamed_0 && cfr_renamed_2 - this.J < 250L && this.L == n4;
        this.H = false;
        if (n4 == 0 || n4 == 1 || bl2) {
            int n5 = this.i;
            cfr_renamed_1 = this.r;
            boolean cfr_renamed_4 = n2 < n5 || n3 < cfr_renamed_1 || n2 >= n5 + this.f || n3 >= cfr_renamed_1 + this.g;
            cfr_renamed_1 = -1;
            if (cfr_renamed_0 != null) {
                cfr_renamed_1 = cfr_renamed_0.e;
            }
            if (cfr_renamed_4) {
                cfr_renamed_1 = -999;
            }
            if (this.j.t.A && cfr_renamed_4 && this.j.h.bi.p() == null) {
                this.j.a((axu)null);
                return;
            }
            if (cfr_renamed_1 != -1) {
                if (this.j.t.A) {
                    if (cfr_renamed_0 != null && cfr_renamed_0.e()) {
                        this.v = cfr_renamed_0;
                        this.x = null;
                        this.w = n4 == 1;
                    } else {
                        this.v = null;
                    }
                } else if (!this.t) {
                    if (this.j.h.bi.p() == null) {
                        if (n4 == this.j.t.aj.i() + 100) {
                            this.a(cfr_renamed_0, cfr_renamed_1, n4, 3);
                        } else {
                            boolean bl3 = cfr_renamed_1 != -999 && (Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54));
                            int cfr_renamed_5 = 0;
                            if (bl3) {
                                this.N = cfr_renamed_0 != null && cfr_renamed_0.e() ? cfr_renamed_0.d() : null;
                                cfr_renamed_5 = 1;
                            } else if (cfr_renamed_1 == -999) {
                                cfr_renamed_5 = 4;
                            }
                            this.a(cfr_renamed_0, cfr_renamed_1, n4, cfr_renamed_5);
                        }
                        this.H = true;
                    } else {
                        this.t = true;
                        this.G = n4;
                        this.s.clear();
                        if (n4 == 0) {
                            this.F = 0;
                        } else if (n4 == 1) {
                            this.F = 1;
                        } else if (n4 == this.j.t.aj.i() + 100) {
                            this.F = 2;
                        }
                    }
                }
            }
        }
        this.K = cfr_renamed_0;
        this.J = cfr_renamed_2;
        this.L = n4;
    }

    @Override
    protected void a(int n2, int n3, int n4, long l2) {
        yg yg2 = this.c(n2, n3);
        zx cfr_renamed_0 = this.j.h.bi.p();
        if (this.v != null && this.j.t.A) {
            if (n4 == 0 || n4 == 1) {
                if (this.x == null) {
                    if (yg2 != this.v && this.v.d() != null) {
                        this.x = this.v.d().k();
                    }
                } else if (this.x.b > 1 && yg2 != null && xi.a(yg2, this.x, false)) {
                    long l3 = ave.J();
                    if (this.D == yg2) {
                        if (l3 - this.E > 500L) {
                            this.a(this.v, this.v.e, 0, 0);
                            this.a(yg2, yg2.e, 1, 0);
                            this.a(this.v, this.v.e, 0, 0);
                            this.E = l3 + 750L;
                            --this.x.b;
                        }
                    } else {
                        this.D = yg2;
                        this.E = l3;
                    }
                }
            }
        } else if (this.t && yg2 != null && cfr_renamed_0 != null && cfr_renamed_0.b > this.s.size() && xi.a(yg2, cfr_renamed_0, true) && yg2.a(cfr_renamed_0) && this.h.b(yg2)) {
            this.s.add(yg2);
            this.a();
        }
    }

    @Override
    protected void b(int n2, int n3, int n42) {
        yg yg2 = this.c(n2, n3);
        int cfr_renamed_0 = this.i;
        int cfr_renamed_2 = this.r;
        boolean cfr_renamed_4 = n2 < cfr_renamed_0 || n3 < cfr_renamed_2 || n2 >= cfr_renamed_0 + this.f || n3 >= cfr_renamed_2 + this.g;
        int cfr_renamed_5 = -1;
        if (yg2 != null) {
            cfr_renamed_5 = yg2.e;
        }
        if (cfr_renamed_4) {
            cfr_renamed_5 = -999;
        }
        if (this.M && yg2 != null && n42 == 0 && this.h.a(null, yg2)) {
            if (ayl.r()) {
                if (yg2 != null && yg2.d != null && this.N != null) {
                    for (yg yg3 : this.h.c) {
                        if (yg3 == null || !yg3.a(this.j.h) || !yg3.e() || yg3.d != yg2.d || !xi.a(yg3, this.N, true)) continue;
                        this.a(yg3, yg3.e, n42, 1);
                    }
                }
            } else {
                this.a(yg2, cfr_renamed_5, n42, 6);
            }
            this.M = false;
            this.J = 0L;
        } else {
            if (this.t && this.G != n42) {
                this.t = false;
                this.s.clear();
                this.H = true;
                return;
            }
            if (this.H) {
                this.H = false;
                return;
            }
            if (this.v != null && this.j.t.A) {
                if (n42 == 0 || n42 == 1) {
                    if (this.x == null && yg2 != this.v) {
                        this.x = this.v.d();
                    }
                    boolean bl2 = xi.a(yg2, this.x, false);
                    if (cfr_renamed_5 != -1 && this.x != null && bl2) {
                        this.a(this.v, this.v.e, n42, 0);
                        this.a(yg2, cfr_renamed_5, 0, 0);
                        if (this.j.h.bi.p() != null) {
                            this.a(this.v, this.v.e, n42, 0);
                            this.y = n2 - cfr_renamed_0;
                            this.z = n3 - cfr_renamed_2;
                            this.A = this.v;
                            this.C = this.x;
                            this.B = ave.J();
                        } else {
                            this.C = null;
                        }
                    } else if (this.x != null) {
                        this.y = n2 - cfr_renamed_0;
                        this.z = n3 - cfr_renamed_2;
                        this.A = this.v;
                        this.C = this.x;
                        this.B = ave.J();
                    }
                    this.x = null;
                    this.v = null;
                }
            } else if (this.t && !this.s.isEmpty()) {
                this.a(null, -999, xi.d(0, this.F), 5);
                for (yg yg4 : this.s) {
                    this.a(yg4, yg4.e, xi.d(1, this.F), 5);
                }
                this.a(null, -999, xi.d(2, this.F), 5);
            } else if (this.j.h.bi.p() != null) {
                int n42;
                if (n42 == this.j.t.aj.i() + 100) {
                    this.a(yg2, cfr_renamed_5, n42, 3);
                } else {
                    boolean bl3 = cfr_renamed_1 = cfr_renamed_5 != -999 && (Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54));
                    if (cfr_renamed_1) {
                        this.N = yg2 != null && yg2.e() ? yg2.d() : null;
                    }
                    this.a(yg2, cfr_renamed_5, n42, cfr_renamed_1 ? 1 : 0);
                }
            }
        }
        if (this.j.h.bi.p() == null) {
            this.J = 0L;
        }
        this.t = false;
    }

    private boolean a(yg yg2, int n2, int n3) {
        return this.c(yg2.f, yg2.g, 16, 16, n2, n3);
    }

    protected boolean c(int n2, int n3, int n4, int n5, int n6, int n7) {
        cfr_renamed_1 = this.i;
        cfr_renamed_1 = this.r;
        return (n6 -= cfr_renamed_1) >= n2 - 1 && n6 < n2 + n4 + 1 && (n7 -= cfr_renamed_1) >= n3 - 1 && n7 < n3 + n5 + 1;
    }

    protected void a(yg yg2, int n2, int n3, int n4) {
        if (yg2 != null) {
            n2 = yg2.e;
        }
        this.j.c.a(this.h.d, n2, n3, n4, this.j.h);
    }

    @Override
    protected void a(char c2, int n2) {
        if (n2 == 1 || n2 == this.j.t.af.i()) {
            this.j.h.n();
        }
        this.b(n2);
        if (this.u != null && this.u.e()) {
            if (n2 == this.j.t.aj.i()) {
                this.a(this.u, this.u.e, 0, 3);
            } else if (n2 == this.j.t.ah.i()) {
                this.a(this.u, this.u.e, ayl.q() ? 1 : 0, 4);
            }
        }
    }

    protected boolean b(int n2) {
        if (this.j.h.bi.p() == null && this.u != null) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                if (n2 != this.j.t.aw[cfr_renamed_1].i()) continue;
                this.a(this.u, this.u.e, cfr_renamed_1, 2);
                return true;
            }
        }
        return false;
    }

    @Override
    public void m() {
        if (this.j.h == null) {
            return;
        }
        this.h.b(this.j.h);
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public void e() {
        super.e();
        if (!this.j.h.ai() || this.j.h.I) {
            this.j.h.n();
        }
    }
}

