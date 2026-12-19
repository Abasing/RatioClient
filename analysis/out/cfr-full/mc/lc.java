/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lc {
    private static final Logger a = LogManager.getLogger();
    private final le b;
    private final List<lf> c = Lists.newArrayList();
    private final nq<a> d = new nq();
    private final List<a> e = Lists.newArrayList();
    private final List<a> f = Lists.newArrayList();
    private int g;
    private long h;
    private final int[][] i = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public lc(le le2) {
        this.b = le2;
        this.a(le2.r().ap().s());
    }

    public le a() {
        return this.b;
    }

    public void b() {
        anm anm2;
        int n2;
        long l2 = this.b.K();
        if (l2 - this.h > 8000L) {
            this.h = l2;
            for (n2 = 0; n2 < this.f.size(); ++n2) {
                a a2 = this.f.get(n2);
                a2.b();
                a2.a();
            }
        } else {
            for (n2 = 0; n2 < this.e.size(); ++n2) {
                a a3 = this.e.get(n2);
                a3.b();
            }
        }
        this.e.clear();
        if (this.c.isEmpty() && !(anm2 = this.b.t).e()) {
            this.b.b.b();
        }
    }

    public boolean a(int n2, int n3) {
        long l2 = (long)n2 + Integer.MAX_VALUE | (long)n3 + Integer.MAX_VALUE << 32;
        return this.d.a(l2) != null;
    }

    private a a(int n2, int n3, boolean bl2) {
        long l2 = (long)n2 + Integer.MAX_VALUE | (long)n3 + Integer.MAX_VALUE << 32;
        a cfr_renamed_0 = this.d.a(l2);
        if (cfr_renamed_0 == null && bl2) {
            cfr_renamed_0 = new a(n2, n3);
            this.d.a(l2, cfr_renamed_0);
            this.f.add(cfr_renamed_0);
        }
        return cfr_renamed_0;
    }

    public void a(cj cj2) {
        int n2 = cj2.n() >> 4;
        a cfr_renamed_0 = this.a(n2, cfr_renamed_1 = cj2.p() >> 4, false);
        if (cfr_renamed_0 != null) {
            cfr_renamed_0.a(cj2.n() & 0xF, cj2.o(), cj2.p() & 0xF);
        }
    }

    public void a(lf lf2) {
        int n2 = (int)lf2.s >> 4;
        cfr_renamed_1 = (int)lf2.u >> 4;
        lf2.d = lf2.s;
        lf2.e = lf2.u;
        for (cfr_renamed_1 = n2 - this.g; cfr_renamed_1 <= n2 + this.g; ++cfr_renamed_1) {
            for (cfr_renamed_1 = cfr_renamed_1 - this.g; cfr_renamed_1 <= cfr_renamed_1 + this.g; ++cfr_renamed_1) {
                this.a(cfr_renamed_1, cfr_renamed_1, true).a(lf2);
            }
        }
        this.c.add(lf2);
        this.b(lf2);
    }

    public void b(lf lf2) {
        int n2;
        ArrayList arrayList = Lists.newArrayList(lf2.f);
        int cfr_renamed_0 = 0;
        int cfr_renamed_2 = this.g;
        int cfr_renamed_4 = (int)lf2.s >> 4;
        int cfr_renamed_5 = (int)lf2.u >> 4;
        int cfr_renamed_6 = 0;
        int cfr_renamed_7 = 0;
        adg cfr_renamed_8 = this.a(cfr_renamed_4, cfr_renamed_5, true).c;
        lf2.f.clear();
        if (arrayList.contains(cfr_renamed_8)) {
            lf2.f.add(cfr_renamed_8);
        }
        for (n2 = 1; n2 <= cfr_renamed_2 * 2; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 2; ++cfr_renamed_1) {
                int[] nArray = this.i[cfr_renamed_0++ % 4];
                for (int i2 = 0; i2 < n2; ++i2) {
                    cfr_renamed_8 = this.a(cfr_renamed_4 + (cfr_renamed_6 += nArray[0]), cfr_renamed_5 + (cfr_renamed_7 += nArray[1]), true).c;
                    if (!arrayList.contains(cfr_renamed_8)) continue;
                    lf2.f.add(cfr_renamed_8);
                }
            }
        }
        cfr_renamed_0 %= 4;
        for (n2 = 0; n2 < cfr_renamed_2 * 2; ++n2) {
            cfr_renamed_8 = this.a(cfr_renamed_4 + (cfr_renamed_6 += this.i[cfr_renamed_0][0]), cfr_renamed_5 + (cfr_renamed_7 += this.i[cfr_renamed_0][1]), true).c;
            if (!arrayList.contains(cfr_renamed_8)) continue;
            lf2.f.add(cfr_renamed_8);
        }
    }

    public void c(lf lf22) {
        lf lf22;
        int n2 = (int)lf22.d >> 4;
        cfr_renamed_1 = (int)lf22.e >> 4;
        for (cfr_renamed_1 = n2 - this.g; cfr_renamed_1 <= n2 + this.g; ++cfr_renamed_1) {
            for (cfr_renamed_1 = cfr_renamed_1 - this.g; cfr_renamed_1 <= cfr_renamed_1 + this.g; ++cfr_renamed_1) {
                a a2 = this.a(cfr_renamed_1, cfr_renamed_1, false);
                if (a2 == null) continue;
                a2.b(lf22);
            }
        }
        this.c.remove(lf22);
    }

    private boolean a(int n2, int n3, int n4, int n5, int n6) {
        cfr_renamed_1 = n2 - n4;
        cfr_renamed_1 = n3 - n5;
        if (cfr_renamed_1 < -n6 || cfr_renamed_1 > n6) {
            return false;
        }
        return cfr_renamed_1 >= -n6 && cfr_renamed_1 <= n6;
    }

    public void d(lf lf2) {
        int n2 = (int)lf2.s >> 4;
        cfr_renamed_1 = (int)lf2.u >> 4;
        double cfr_renamed_0 = lf2.d - lf2.s;
        double cfr_renamed_2 = lf2.e - lf2.u;
        double cfr_renamed_4 = cfr_renamed_0 * cfr_renamed_0 + cfr_renamed_2 * cfr_renamed_2;
        if (cfr_renamed_4 < 64.0) {
            return;
        }
        cfr_renamed_1 = (int)lf2.d >> 4;
        cfr_renamed_1 = (int)lf2.e >> 4;
        cfr_renamed_1 = this.g;
        cfr_renamed_1 = n2 - cfr_renamed_1;
        cfr_renamed_1 = cfr_renamed_1 - cfr_renamed_1;
        if (cfr_renamed_1 == 0 && cfr_renamed_1 == 0) {
            return;
        }
        for (cfr_renamed_1 = n2 - cfr_renamed_1; cfr_renamed_1 <= n2 + cfr_renamed_1; ++cfr_renamed_1) {
            for (cfr_renamed_1 = cfr_renamed_1 - cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1 + cfr_renamed_1; ++cfr_renamed_1) {
                if (!this.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1)) {
                    this.a(cfr_renamed_1, cfr_renamed_1, true).a(lf2);
                }
                if (this.a(cfr_renamed_1 - cfr_renamed_1, cfr_renamed_1 - cfr_renamed_1, n2, cfr_renamed_1, cfr_renamed_1) || (cfr_renamed_1 = this.a(cfr_renamed_1 - cfr_renamed_1, cfr_renamed_1 - cfr_renamed_1, false)) == null) continue;
                cfr_renamed_1.b(lf2);
            }
        }
        this.b(lf2);
        lf2.d = lf2.s;
        lf2.e = lf2.u;
    }

    public boolean a(lf lf2, int n2, int n3) {
        a a2 = this.a(n2, n3, false);
        return a2 != null && a2.b.contains(lf2) && !lf2.f.contains(a2.c);
    }

    public void a(int n22) {
        int n22;
        if ((n22 = ns.a(n22, 3, 32)) == this.g) {
            return;
        }
        cfr_renamed_1 = n22 - this.g;
        ArrayList arrayList = Lists.newArrayList(this.c);
        for (lf lf2 : arrayList) {
            int n3 = (int)lf2.s >> 4;
            cfr_renamed_1 = (int)lf2.u >> 4;
            if (cfr_renamed_1 > 0) {
                for (i2 = n3 - n22; i2 <= n3 + n22; ++i2) {
                    for (cfr_renamed_1 = cfr_renamed_1 - n22; cfr_renamed_1 <= cfr_renamed_1 + n22; ++cfr_renamed_1) {
                        a a2 = this.a(i2, cfr_renamed_1, true);
                        if (a2.b.contains(lf2)) continue;
                        a2.a(lf2);
                    }
                }
                continue;
            }
            for (int i2 = n3 - this.g; i2 <= n3 + this.g; ++i2) {
                for (cfr_renamed_1 = cfr_renamed_1 - this.g; cfr_renamed_1 <= cfr_renamed_1 + this.g; ++cfr_renamed_1) {
                    if (this.a(i2, cfr_renamed_1, n3, cfr_renamed_1, n22)) continue;
                    this.a(i2, cfr_renamed_1, true).b(lf2);
                }
            }
        }
        this.g = n22;
    }

    public static int b(int n2) {
        return n2 * 16 - 16;
    }

    class a {
        private final List<lf> b = Lists.newArrayList();
        private final adg c;
        private short[] d = new short[64];
        private int e;
        private int f;
        private long g;

        public a(int n2, int n3) {
            this.c = new adg(n2, n3);
            lc.this.a().b.c(n2, n3);
        }

        public void a(lf lf2) {
            if (this.b.contains(lf2)) {
                a.debug("Failed to add player. {} already is in chunk {}, {}", new Object[]{lf2, this.c.a, this.c.b});
                return;
            }
            if (this.b.isEmpty()) {
                this.g = lc.this.b.K();
            }
            this.b.add(lf2);
            lf2.f.add(this.c);
        }

        public void b(lf lf2) {
            if (!this.b.contains(lf2)) {
                return;
            }
            amy amy2 = lc.this.b.a(this.c.a, this.c.b);
            if (amy2.i()) {
                lf2.a.a(new go(amy2, true, 0));
            }
            this.b.remove(lf2);
            lf2.f.remove(this.c);
            if (this.b.isEmpty()) {
                long l2 = (long)this.c.a + Integer.MAX_VALUE | (long)this.c.b + Integer.MAX_VALUE << 32;
                this.a(amy2);
                lc.this.d.d(l2);
                lc.this.f.remove(this);
                if (this.e > 0) {
                    lc.this.e.remove(this);
                }
                lc.this.a().b.b(this.c.a, this.c.b);
            }
        }

        public void a() {
            this.a(lc.this.b.a(this.c.a, this.c.b));
        }

        private void a(amy amy2) {
            amy2.c(amy2.w() + lc.this.b.K() - this.g);
            this.g = lc.this.b.K();
        }

        public void a(int n2, int n3, int n4) {
            if (this.e == 0) {
                lc.this.e.add(this);
            }
            this.f |= 1 << (n3 >> 4);
            if (this.e < 64) {
                short s2 = (short)(n2 << 12 | n4 << 8 | n3);
                for (int i2 = 0; i2 < this.e; ++i2) {
                    if (this.d[i2] != s2) continue;
                    return;
                }
                this.d[this.e++] = s2;
            }
        }

        public void a(ff ff2) {
            for (int i2 = 0; i2 < this.b.size(); ++i2) {
                lf lf2 = this.b.get(i2);
                if (lf2.f.contains(this.c)) continue;
                lf2.a.a(ff2);
            }
        }

        public void b() {
            if (this.e == 0) {
                return;
            }
            if (this.e == 1) {
                int n2 = (this.d[0] >> 12 & 0xF) + this.c.a * 16;
                cfr_renamed_1 = this.d[0] & 0xFF;
                cfr_renamed_1 = (this.d[0] >> 8 & 0xF) + this.c.b * 16;
                cj cfr_renamed_0 = new cj(n2, cfr_renamed_1, cfr_renamed_1);
                this.a(new fv(lc.this.b, cfr_renamed_0));
                if (lc.this.b.p(cfr_renamed_0).c().z()) {
                    this.a(lc.this.b.s(cfr_renamed_0));
                }
            } else if (this.e == 64) {
                cfr_renamed_1 = this.c.a * 16;
                cfr_renamed_1 = this.c.b * 16;
                this.a(new go(lc.this.b.a(this.c.a, this.c.b), false, this.f));
                for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
                    if ((this.f & 1 << cfr_renamed_1) == 0) continue;
                    cfr_renamed_1 = cfr_renamed_1 << 4;
                    List<akw> list = lc.this.b.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1 + 16, cfr_renamed_1 + 16, cfr_renamed_1 + 16);
                    for (int i2 = 0; i2 < list.size(); ++i2) {
                        this.a(list.get(i2));
                    }
                }
            } else {
                this.a(new fz(this.e, this.d, lc.this.b.a(this.c.a, this.c.b)));
                for (int i3 = 0; i3 < this.e; ++i3) {
                    cfr_renamed_1 = (this.d[i3] >> 12 & 0xF) + this.c.a * 16;
                    cfr_renamed_1 = this.d[i3] & 0xFF;
                    cfr_renamed_1 = (this.d[i3] >> 8 & 0xF) + this.c.b * 16;
                    cj cj2 = new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                    if (!lc.this.b.p(cj2).c().z()) continue;
                    this.a(lc.this.b.s(cj2));
                }
            }
            this.e = 0;
            this.f = 0;
        }

        private void a(akw akw2) {
            if (akw2 != null && (cfr_renamed_1 = akw2.y_()) != null) {
                this.a(cfr_renamed_1);
            }
        }
    }
}

