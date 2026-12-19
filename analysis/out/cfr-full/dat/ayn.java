/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  akv
 *  avc
 *  bnq
 *  em
 *  ff
 *  im
 *  io.netty.buffer.Unpooled
 *  jy
 *  og
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  pe
 *  wm
 *  xl
 *  zy
 */
import io.netty.buffer.Unpooled;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ayn
extends ayl {
    private static final Logger u = LogManager.getLogger();
    private static final jy v = new jy("textures/gui/container/beacon.png");
    private og w;
    private b x;
    private boolean y;

    public ayn(wm wm2, og og2) {
        super((xi)new xl((og)wm2, og2));
        this.w = og2;
        this.f = 230;
        this.g = 219;
    }

    @Override
    public void b() {
        super.b();
        this.x = new b(-1, this.i + 164, this.r + 107);
        this.n.add(this.x);
        this.n.add(new a(-2, this.i + 190, this.r + 107));
        this.y = true;
        this.x.l = false;
    }

    @Override
    public void e() {
        super.e();
        int n2 = this.w.a_(0);
        int n3 = this.w.a_(1);
        int n4 = this.w.a_(2);
        if (this.y && n2 >= 0) {
            c c2;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            this.y = false;
            for (n9 = 0; n9 <= 2; ++n9) {
                n8 = akv.a[n9].length;
                n7 = n8 * 22 + (n8 - 1) * 2;
                for (n6 = 0; n6 < n8; ++n6) {
                    n5 = akv.a[n9][n6].H;
                    c2 = new c(n9 << 8 | n5, this.i + 76 + n6 * 24 - n7 / 2, this.r + 22 + n9 * 25, n5, n9);
                    this.n.add(c2);
                    if (n9 >= n2) {
                        c2.l = false;
                        continue;
                    }
                    if (n5 != n3) continue;
                    c2.b(true);
                }
            }
            n9 = 3;
            n8 = akv.a[n9].length + 1;
            n7 = n8 * 22 + (n8 - 1) * 2;
            for (n6 = 0; n6 < n8 - 1; ++n6) {
                n5 = akv.a[n9][n6].H;
                c2 = new c(n9 << 8 | n5, this.i + 167 + n6 * 24 - n7 / 2, this.r + 47, n5, n9);
                this.n.add(c2);
                if (n9 >= n2) {
                    c2.l = false;
                    continue;
                }
                if (n5 != n4) continue;
                c2.b(true);
            }
            if (n3 > 0) {
                c c3 = new c(n9 << 8 | n3, this.i + 167 + (n8 - 1) * 24 - n7 / 2, this.r + 47, n3, n9);
                this.n.add(c3);
                if (n9 >= n2) {
                    c3.l = false;
                } else if (n3 == n4) {
                    c3.b(true);
                }
            }
        }
        this.x.l = this.w.a(0) != null && n3 > 0;
    }

    @Override
    protected void a(avs avs2) {
        if (avs2.k == -2) {
            this.j.a((axu)null);
        } else if (avs2.k == -1) {
            String string = "MC|Beacon";
            em em2 = new em(Unpooled.buffer());
            em2.writeInt(this.w.a_(1));
            em2.writeInt(this.w.a_(2));
            this.j.u().a((ff)new im(string, em2));
            this.j.a((axu)null);
        } else if (avs2 instanceof c) {
            if (((c)avs2).c()) {
                return;
            }
            int n2 = avs2.k;
            int n3 = n2 & 0xFF;
            int n4 = n2 >> 8;
            if (n4 < 3) {
                this.w.b(1, n3);
            } else {
                this.w.b(2, n3);
            }
            this.n.clear();
            this.b();
            this.e();
        }
    }

    @Override
    protected void b(int n2, int n3) {
        avc.a();
        this.a(this.q, bnq.a((String)"tile.beacon.primary", (Object[])new Object[0]), 62, 10, 0xE0E0E0);
        this.a(this.q, bnq.a((String)"tile.beacon.secondary", (Object[])new Object[0]), 169, 10, 0xE0E0E0);
        for (avs avs2 : this.n) {
            if (!avs2.a()) continue;
            avs2.b(n2 - this.i, n3 - this.r);
            break;
        }
        avc.c();
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arj();
        this.j.P().a(v);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.g);
        this.k.a = 100.0f;
        this.k.b(new zx(zy.bO), n4 + 42, n5 + 109);
        this.k.b(new zx(zy.i), n4 + 42 + 22, n5 + 109);
        this.k.b(new zx(zy.k), n4 + 42 + 44, n5 + 109);
        this.k.b(new zx(zy.j), n4 + 42 + 66, n5 + 109);
        this.k.a = 0.0f;
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }

    class c
    extends d {
        private final int p;
        private final int q;

        public c(int n2, int n3, int n4, int n5, int n6) {
            super(n2, n3, n4, ayl.a, 0 + pe.a[n5].f() % 8 * 18, 198 + pe.a[n5].f() / 8 * 18);
            this.p = n5;
            this.q = n6;
        }

        @Override
        public void b(int n2, int n3) {
            String string = bnq.a((String)pe.a[this.p].a(), (Object[])new Object[0]);
            if (this.q >= 3 && this.p != pe.l.H) {
                string = string + " II";
            }
            ayn.this.a(string, n2, n3);
        }
    }

    class b
    extends d {
        public b(int n2, int n3, int n4) {
            super(n2, n3, n4, v, 90, 220);
        }

        @Override
        public void b(int n2, int n3) {
            ayn.this.a(bnq.a((String)"gui.done", (Object[])new Object[0]), n2, n3);
        }
    }

    class a
    extends d {
        public a(int n2, int n3, int n4) {
            super(n2, n3, n4, v, 112, 220);
        }

        @Override
        public void b(int n2, int n3) {
            ayn.this.a(bnq.a((String)"gui.cancel", (Object[])new Object[0]), n2, n3);
        }
    }

    static class d
    extends avs {
        private final jy o;
        private final int p;
        private final int q;
        private boolean r;

        protected d(int n2, int n3, int n4, jy jy2, int n5, int n6) {
            super(n2, n3, n4, 22, 22, "");
            this.o = jy2;
            this.p = n5;
            this.q = n6;
        }

        @Override
        public void a(ave ave2, int n2, int n3) {
            if (this.m) {
                ave2.P().a(v);
                bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
                this.n = n2 >= this.h && n3 >= this.i && n2 < this.h + this.f && n3 < this.i + this.g;
                int n4 = 219;
                int n5 = 0;
                if (!this.l) {
                    n5 += this.f * 2;
                } else if (this.r) {
                    n5 += this.f * 1;
                } else if (this.n) {
                    n5 += this.f * 3;
                }
                this.b(this.h, this.i, n5, n4, this.f, this.g);
                if (!v.equals((Object)this.o)) {
                    ave2.P().a(this.o);
                }
                this.b(this.h + 2, this.i + 2, this.p, this.q, 18, 18);
            }
        }

        public boolean c() {
            return this.r;
        }

        public void b(boolean bl2) {
            this.r = bl2;
        }
    }
}

