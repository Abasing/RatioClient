/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avc
 *  ayg
 *  bms
 *  bnq
 *  bpf
 *  bpj
 *  com.google.common.collect.Lists
 *  ff
 *  ig
 *  ig$a
 *  jy
 *  mu
 *  mw
 *  na
 *  nb
 *  org.lwjgl.input.Mouse
 *  pm
 *  pm$a
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.lwjgl.input.Mouse;

public class ayf
extends axu
implements ayg {
    protected axu a;
    protected String f = "Select world";
    private b g;
    private c h;
    private a i;
    private d r;
    private nb s;
    private awi t;
    private boolean u = true;
    private avw searchField;

    public ayf(axu axu2, nb nb2) {
        this.a = axu2;
        this.s = nb2;
    }

    @Override
    public void b() {
        this.f = bnq.a((String)"gui.stats", (Object[])new Object[0]);
        this.u = true;
        this.j.u().a((ff)new ig(ig.a.b));
        this.searchField = new avw(5, this.q, this.l / 2 - 40, 19, 80, 12);
    }

    @Override
    public void k() {
        super.k();
        if (this.t != null) {
            this.t.p();
        }
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        this.searchField.a(n2, n3, n4);
        super.a(n2, n3, n4);
    }

    @Override
    protected void a(char c2, int n2) {
        if (this.searchField.a(c2, n2)) {
            this.t.searchList(this.searchField.b());
        }
        super.a(c2, n2);
    }

    public void f() {
        this.g = new b(this.j);
        this.g.d(1, 1);
        this.h = new c(this.j);
        this.h.d(1, 1);
        this.i = new a(this.j);
        this.i.d(1, 1);
        this.r = new d(this.j);
        this.r.d(1, 1);
    }

    public void g() {
        this.n.add(new avs(0, this.l / 2 + 4, this.m - 28, 150, 20, bnq.a((String)"gui.done", (Object[])new Object[0])));
        this.n.add(new avs(1, this.l / 2 - 160, this.m - 52, 80, 20, bnq.a((String)"stat.generalButton", (Object[])new Object[0])));
        avs avs2 = new avs(2, this.l / 2 - 80, this.m - 52, 80, 20, bnq.a((String)"stat.blocksButton", (Object[])new Object[0]));
        this.n.add(avs2);
        avs avs3 = new avs(3, this.l / 2, this.m - 52, 80, 20, bnq.a((String)"stat.itemsButton", (Object[])new Object[0]));
        this.n.add(avs3);
        avs avs4 = new avs(4, this.l / 2 + 80, this.m - 52, 80, 20, bnq.a((String)"stat.mobsButton", (Object[])new Object[0]));
        this.n.add(avs4);
        if (this.i.b() == 0) {
            avs2.l = false;
        }
        if (this.h.b() == 0) {
            avs3.l = false;
        }
        if (this.r.b() == 0) {
            avs4.l = false;
        }
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.l) {
            if (avs2.k == 0) {
                this.j.a(this.a);
            } else if (avs2.k == 1) {
                this.t = this.g;
            } else if (avs2.k == 3) {
                this.t = this.h;
            } else if (avs2.k == 2) {
                this.t = this.i;
            } else if (avs2.k == 4) {
                this.t = this.r;
            } else {
                this.t.a(avs2);
            }
            if (avs2.k >= 1 && avs2.k <= 4) {
                this.t.searchList(this.searchField.b());
            }
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        if (this.u) {
            this.c();
            this.a(this.q, bnq.a((String)"multiplayer.downloadingStats", (Object[])new Object[0]), this.l / 2, this.m / 2, 0xFFFFFF);
            this.a(this.q, c_[(int)(ave.J() / 150L % (long)c_.length)], this.l / 2, this.m / 2 + this.q.a * 2, 0xFFFFFF);
        } else {
            this.t.a(n2, n3, f2);
            this.a(this.q, this.f, this.l / 2, 9, 0xFFFFFF);
            this.searchField.g();
            super.a(n2, n3, f2);
        }
    }

    public void a() {
        if (this.u) {
            this.f();
            this.g();
            this.t = this.g;
            this.u = false;
        }
    }

    @Override
    public boolean d() {
        return !this.u;
    }

    private void a(int n2, int n3, zw zw2) {
        this.b(n2 + 1, n3 + 1);
        bfl.B();
        avc.c();
        this.k.a(new zx(zw2, 1, 0), n2 + 2, n3 + 2);
        avc.a();
        bfl.C();
    }

    private void b(int n2, int n3) {
        this.c(n2, n3, 0, 0);
    }

    private void c(int n2, int n3, int n4, int n5) {
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(c);
        float f2 = 0.0078125f;
        float f3 = 0.0078125f;
        int n6 = 18;
        int n7 = 18;
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b((double)(n2 + 0), (double)(n3 + 18), (double)this.e).a((float)(n4 + 0) * 0.0078125f, (float)(n5 + 18) * 0.0078125f).d();
        bfd2.b((double)(n2 + 18), (double)(n3 + 18), (double)this.e).a((float)(n4 + 18) * 0.0078125f, (float)(n5 + 18) * 0.0078125f).d();
        bfd2.b((double)(n2 + 18), (double)(n3 + 0), (double)this.e).a((float)(n4 + 18) * 0.0078125f, (float)(n5 + 0) * 0.0078125f).d();
        bfd2.b((double)(n2 + 0), (double)(n3 + 0), (double)this.e).a((float)(n4 + 0) * 0.0078125f, (float)(n5 + 0) * 0.0078125f).d();
        bfx2.b();
    }

    class d
    extends awi {
        private final List<pm.a> v;

        public d(ave ave2) {
            super(ave2, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, ayf.this.q.a * 4);
            this.v = Lists.newArrayList();
            this.b(false);
            this.searchList("");
        }

        @Override
        protected int b() {
            return this.v.size();
        }

        @Override
        protected void a(int n2, boolean bl2, int n3, int n4) {
        }

        @Override
        protected boolean a(int n2) {
            return false;
        }

        @Override
        protected int k() {
            return this.b() * ayf.this.q.a * 4;
        }

        @Override
        protected void a() {
            ayf.this.c();
        }

        @Override
        protected void a(int n2, int n3, int n4, int n5, int n6, int n7) {
            pm.a a2 = this.v.get(n2);
            String string = bnq.a((String)("entity." + pm.b((int)a2.a) + ".name"), (Object[])new Object[0]);
            int n8 = ayf.this.s.a(a2.d);
            int n9 = ayf.this.s.a(a2.e);
            String string2 = bnq.a((String)"stat.entityKills", (Object[])new Object[]{n8, string});
            String string3 = bnq.a((String)"stat.entityKilledBy", (Object[])new Object[]{string, n9});
            if (n8 == 0) {
                string2 = bnq.a((String)"stat.entityKills.none", (Object[])new Object[]{string});
            }
            if (n9 == 0) {
                string3 = bnq.a((String)"stat.entityKilledBy.none", (Object[])new Object[]{string});
            }
            ayf.this.c(ayf.this.q, string, n3 + 2 - 10, n4 + 1, 0xFFFFFF);
            ayf.this.c(ayf.this.q, string2, n3 + 2, n4 + 1 + ayf.this.q.a, n8 == 0 ? 0x606060 : 0x909090);
            ayf.this.c(ayf.this.q, string3, n3 + 2, n4 + 1 + ayf.this.q.a * 2, n9 == 0 ? 0x606060 : 0x909090);
        }

        @Override
        public void searchList(String string) {
            this.v.clear();
            for (pm.a a2 : pm.a.values()) {
                String string2 = bnq.a((String)("entity." + pm.b((int)a2.a) + ".name"), (Object[])new Object[0]);
                if (!string2.toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT)) || ayf.this.s.a(a2.d) <= 0 && ayf.this.s.a(a2.e) <= 0) continue;
                this.v.add(a2);
            }
        }
    }

    class c
    extends e {
        public c(ave ave2) {
            super(ave2);
            this.w = Lists.newArrayList();
            this.searchList("");
            this.x = new Comparator<mu>(){

                public int a(mu mu2, mu mu3) {
                    int n2 = zw.b(mu2.a());
                    int n3 = zw.b(mu3.a());
                    mw mw2 = null;
                    mw mw3 = null;
                    if (c.this.y == 0) {
                        mw2 = na.ae[n2];
                        mw3 = na.ae[n3];
                    } else if (c.this.y == 1) {
                        mw2 = na.ac[n2];
                        mw3 = na.ac[n3];
                    } else if (c.this.y == 2) {
                        mw2 = na.ad[n2];
                        mw3 = na.ad[n3];
                    }
                    if (mw2 != null || mw3 != null) {
                        int n4;
                        if (mw2 == null) {
                            return 1;
                        }
                        if (mw3 == null) {
                            return -1;
                        }
                        int n5 = ayf.this.s.a(mw2);
                        if (n5 != (n4 = ayf.this.s.a(mw3))) {
                            return (n5 - n4) * c.this.z;
                        }
                    }
                    return n2 - n3;
                }

                @Override
                public /* synthetic */ int compare(Object object, Object object2) {
                    return this.a((mu)object, (mu)object2);
                }
            };
        }

        @Override
        public void searchList(String string) {
            this.w.clear();
            for (mu mu2 : na.d) {
                String string2 = ("" + bnq.a((String)(new zx(mu2.a()).a() + ".name"), (Object[])new Object[0])).trim();
                if (!string2.toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
                boolean bl2 = false;
                int n2 = zw.b(mu2.a());
                if (ayf.this.s.a((mw)mu2) > 0) {
                    bl2 = true;
                } else if (na.ae[n2] != null && ayf.this.s.a(na.ae[n2]) > 0) {
                    bl2 = true;
                } else if (na.ac[n2] != null && ayf.this.s.a(na.ac[n2]) > 0) {
                    bl2 = true;
                }
                if (!bl2) continue;
                this.w.add(mu2);
            }
        }

        @Override
        protected void a(int n2, int n3, bfx bfx2) {
            super.a(n2, n3, bfx2);
            if (this.v == 0) {
                ayf.this.c(n2 + 115 - 18 + 1, n3 + 1 + 1, 72, 18);
            } else {
                ayf.this.c(n2 + 115 - 18, n3 + 1, 72, 18);
            }
            if (this.v == 1) {
                ayf.this.c(n2 + 165 - 18 + 1, n3 + 1 + 1, 18, 18);
            } else {
                ayf.this.c(n2 + 165 - 18, n3 + 1, 18, 18);
            }
            if (this.v == 2) {
                ayf.this.c(n2 + 215 - 18 + 1, n3 + 1 + 1, 36, 18);
            } else {
                ayf.this.c(n2 + 215 - 18, n3 + 1, 36, 18);
            }
        }

        @Override
        protected void a(int n2, int n3, int n4, int n5, int n6, int n7) {
            mu mu2 = this.c(n2);
            zw zw2 = mu2.a();
            ayf.this.a(n3 + 40, n4, zw2);
            int n8 = zw.b(zw2);
            this.a(na.ae[n8], n3 + 115, n4, n2 % 2 == 0);
            this.a(na.ac[n8], n3 + 165, n4, n2 % 2 == 0);
            this.a((mw)mu2, n3 + 215, n4, n2 % 2 == 0);
        }

        @Override
        protected String b(int n2) {
            return n2 == 1 ? "stat.crafted" : (n2 == 2 ? "stat.used" : "stat.depleted");
        }
    }

    class b
    extends awi {
        private final List<mw> stats;

        public b(ave ave2) {
            super(ave2, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 10);
            this.stats = new ArrayList<mw>();
            this.b(false);
            this.searchList("");
        }

        @Override
        public void searchList(String string) {
            this.stats.clear();
            for (mw mw2 : na.c) {
                if (!mw2.e().c().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
                this.stats.add(mw2);
            }
        }

        @Override
        protected int b() {
            return this.stats.size();
        }

        @Override
        protected void a(int n2, boolean bl2, int n3, int n4) {
        }

        @Override
        protected boolean a(int n2) {
            return false;
        }

        @Override
        protected int k() {
            return this.b() * 10;
        }

        @Override
        protected void a() {
            ayf.this.c();
        }

        @Override
        protected void a(int n2, int n3, int n4, int n5, int n6, int n7) {
            mw mw2 = this.stats.get(n2);
            ayf.this.c(ayf.this.q, mw2.e().c(), n3 + 2, n4 + 1, n2 % 2 == 0 ? 0xFFFFFF : 0x909090);
            String string = mw2.a(ayf.this.s.a(mw2));
            ayf.this.c(ayf.this.q, string, n3 + 2 + 213 - ayf.this.q.a(string), n4 + 1, n2 % 2 == 0 ? 0xFFFFFF : 0x909090);
        }
    }

    class a
    extends e {
        public a(ave ave2) {
            super(ave2);
            this.w = Lists.newArrayList();
            this.x = new Comparator<mu>(){

                public int a(mu mu2, mu mu3) {
                    int n2 = zw.b(mu2.a());
                    int n3 = zw.b(mu3.a());
                    mw mw2 = null;
                    mw mw3 = null;
                    if (a.this.y == 2) {
                        mw2 = na.ab[n2];
                        mw3 = na.ab[n3];
                    } else if (a.this.y == 0) {
                        mw2 = na.ac[n2];
                        mw3 = na.ac[n3];
                    } else if (a.this.y == 1) {
                        mw2 = na.ad[n2];
                        mw3 = na.ad[n3];
                    }
                    if (mw2 != null || mw3 != null) {
                        int n4;
                        if (mw2 == null) {
                            return 1;
                        }
                        if (mw3 == null) {
                            return -1;
                        }
                        int n5 = ayf.this.s.a(mw2);
                        if (n5 != (n4 = ayf.this.s.a(mw3))) {
                            return (n5 - n4) * a.this.z;
                        }
                    }
                    return n2 - n3;
                }

                @Override
                public /* synthetic */ int compare(Object object, Object object2) {
                    return this.a((mu)object, (mu)object2);
                }
            };
            this.searchList("");
        }

        @Override
        public void searchList(String string) {
            this.w.clear();
            for (mu mu2 : na.e) {
                String string2 = ("" + bnq.a((String)(new zx(mu2.a()).a() + ".name"), (Object[])new Object[0])).trim();
                if (!string2.toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
                boolean bl2 = false;
                int n2 = zw.b(mu2.a());
                if (ayf.this.s.a((mw)mu2) > 0) {
                    bl2 = true;
                } else if (na.ad[n2] != null && ayf.this.s.a(na.ad[n2]) > 0) {
                    bl2 = true;
                } else if (na.ac[n2] != null && ayf.this.s.a(na.ac[n2]) > 0) {
                    bl2 = true;
                }
                if (!bl2) continue;
                this.w.add(mu2);
            }
        }

        @Override
        protected void a(int n2, int n3, bfx bfx2) {
            super.a(n2, n3, bfx2);
            if (this.v == 0) {
                ayf.this.c(n2 + 115 - 18 + 1, n3 + 1 + 1, 18, 18);
            } else {
                ayf.this.c(n2 + 115 - 18, n3 + 1, 18, 18);
            }
            if (this.v == 1) {
                ayf.this.c(n2 + 165 - 18 + 1, n3 + 1 + 1, 36, 18);
            } else {
                ayf.this.c(n2 + 165 - 18, n3 + 1, 36, 18);
            }
            if (this.v == 2) {
                ayf.this.c(n2 + 215 - 18 + 1, n3 + 1 + 1, 54, 18);
            } else {
                ayf.this.c(n2 + 215 - 18, n3 + 1, 54, 18);
            }
        }

        @Override
        protected void a(int n2, int n3, int n4, int n5, int n6, int n7) {
            mu mu2 = this.c(n2);
            zw zw2 = mu2.a();
            ayf.this.a(n3 + 40, n4, zw2);
            int n8 = zw.b(zw2);
            this.a(na.ac[n8], n3 + 115, n4, n2 % 2 == 0);
            this.a(na.ad[n8], n3 + 165, n4, n2 % 2 == 0);
            this.a((mw)mu2, n3 + 215, n4, n2 % 2 == 0);
        }

        @Override
        protected String b(int n2) {
            return n2 == 0 ? "stat.crafted" : (n2 == 1 ? "stat.used" : "stat.mined");
        }
    }

    abstract class e
    extends awi {
        protected int v;
        protected List<mu> w;
        protected Comparator<mu> x;
        protected int y;
        protected int z;

        protected e(ave ave2) {
            super(ave2, ayf.this.l, ayf.this.m, 32, ayf.this.m - 64, 20);
            this.v = -1;
            this.y = -1;
            this.b(false);
            this.a(true, 20);
        }

        @Override
        protected void a(int n2, boolean bl2, int n3, int n4) {
        }

        @Override
        protected boolean a(int n2) {
            return false;
        }

        @Override
        protected void a() {
            ayf.this.c();
        }

        @Override
        protected void a(int n2, int n3, bfx bfx2) {
            if (!Mouse.isButtonDown((int)0)) {
                this.v = -1;
            }
            if (this.v == 0) {
                ayf.this.c(n2 + 115 - 18, n3 + 1, 0, 0);
            } else {
                ayf.this.c(n2 + 115 - 18, n3 + 1, 0, 18);
            }
            if (this.v == 1) {
                ayf.this.c(n2 + 165 - 18, n3 + 1, 0, 0);
            } else {
                ayf.this.c(n2 + 165 - 18, n3 + 1, 0, 18);
            }
            if (this.v == 2) {
                ayf.this.c(n2 + 215 - 18, n3 + 1, 0, 0);
            } else {
                ayf.this.c(n2 + 215 - 18, n3 + 1, 0, 18);
            }
            if (this.y != -1) {
                int n4 = 79;
                int n5 = 18;
                if (this.y == 1) {
                    n4 = 129;
                } else if (this.y == 2) {
                    n4 = 179;
                }
                if (this.z == 1) {
                    n5 = 36;
                }
                ayf.this.c(n2 + n4, n3 + 1, n5, 0);
            }
        }

        @Override
        protected void a(int n2, int n3) {
            this.v = -1;
            if (n2 >= 79 && n2 < 115) {
                this.v = 0;
            } else if (n2 >= 129 && n2 < 165) {
                this.v = 1;
            } else if (n2 >= 179 && n2 < 215) {
                this.v = 2;
            }
            if (this.v >= 0) {
                this.d(this.v);
                this.a.W().a((bpj)bpf.a((jy)new jy("gui.button.press"), (float)1.0f));
            }
        }

        @Override
        protected final int b() {
            return this.w.size();
        }

        protected final mu c(int n2) {
            return this.w.get(n2);
        }

        protected abstract String b(int var1);

        protected void a(mw mw2, int n2, int n3, boolean bl2) {
            if (mw2 != null) {
                String string = mw2.a(ayf.this.s.a(mw2));
                ayf.this.c(ayf.this.q, string, n2 - ayf.this.q.a(string), n3 + 5, bl2 ? 0xFFFFFF : 0x909090);
            } else {
                String string = "-";
                ayf.this.c(ayf.this.q, string, n2 - ayf.this.q.a(string), n3 + 5, bl2 ? 0xFFFFFF : 0x909090);
            }
        }

        @Override
        protected void b(int n2, int n3) {
            if (n3 >= this.d && n3 <= this.e) {
                int n4 = this.c(n2, n3);
                int n5 = this.b / 2 - 92 - 16;
                if (n4 >= 0) {
                    if (n2 < n5 + 40 || n2 > n5 + 40 + 20) {
                        return;
                    }
                    mu mu2 = this.c(n4);
                    this.a(mu2, n2, n3);
                } else {
                    String string = "";
                    if (n2 >= n5 + 115 - 18 && n2 <= n5 + 115) {
                        string = this.b(0);
                    } else if (n2 >= n5 + 165 - 18 && n2 <= n5 + 165) {
                        string = this.b(1);
                    } else {
                        if (n2 < n5 + 215 - 18 || n2 > n5 + 215) {
                            return;
                        }
                        string = this.b(2);
                    }
                    string = ("" + bnq.a((String)string, (Object[])new Object[0])).trim();
                    if (string.length() > 0) {
                        int n6 = n2 + 12;
                        int n7 = n3 - 12;
                        int n8 = ayf.this.q.a(string);
                        ayf.this.a(n6 - 3, n7 - 3, n6 + n8 + 3, n7 + 8 + 3, -1073741824, -1073741824);
                        ayf.this.q.a(string, (float)n6, (float)n7, -1);
                    }
                }
            }
        }

        protected void a(mu mu2, int n2, int n3) {
            if (mu2 != null) {
                zw zw2 = mu2.a();
                zx zx2 = new zx(zw2);
                String string = zx2.a();
                String string2 = ("" + bnq.a((String)(string + ".name"), (Object[])new Object[0])).trim();
                if (string2.length() > 0) {
                    int n4 = n2 + 12;
                    int n5 = n3 - 12;
                    int n6 = ayf.this.q.a(string2);
                    ayf.this.a(n4 - 3, n5 - 3, n4 + n6 + 3, n5 + 8 + 3, -1073741824, -1073741824);
                    ayf.this.q.a(string2, (float)n4, (float)n5, -1);
                }
            }
        }

        protected void d(int n2) {
            if (n2 != this.y) {
                this.y = n2;
                this.z = -1;
            } else if (this.z == -1) {
                this.z = 1;
            } else {
                this.y = -1;
                this.z = 0;
            }
            Collections.sort(this.w, this.x);
        }
    }
}

