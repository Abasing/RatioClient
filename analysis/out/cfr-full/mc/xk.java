/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class xk
extends xi {
    private static final Logger f = LogManager.getLogger();
    private og g = new ye();
    private og h = new oq("Repair", true, 2){

        @Override
        public void p_() {
            super.p_();
            xk.this.a(this);
        }
    };
    private adm i;
    private cj j;
    public int a;
    private int k;
    private String l;
    private final wn m;

    public xk(wm wm2, adm adm2, wn wn2) {
        this(wm2, adm2, cj.a, wn2);
    }

    public xk(wm wm2, final adm adm2, final cj cj2, wn wn2) {
        int n2;
        this.j = cj2;
        this.i = adm2;
        this.m = wn2;
        this.a(new yg(this.h, 0, 27, 47));
        this.a(new yg(this.h, 1, 76, 47));
        this.a(new yg(this.g, 2, 134, 47){

            @Override
            public boolean a(zx zx2) {
                return false;
            }

            @Override
            public boolean a(wn wn2) {
                return (wn2.bA.d || wn2.bB >= xk.this.a) && xk.this.a > 0 && this.e();
            }

            @Override
            public void a(wn wn2, zx zx2) {
                Object object;
                if (!wn2.bA.d) {
                    wn2.a(-xk.this.a);
                }
                xk.this.h.a(0, null);
                if (xk.this.k > 0) {
                    object = xk.this.h.a(1);
                    if (object != null && ((zx)object).b > xk.this.k) {
                        ((zx)object).b -= xk.this.k;
                        xk.this.h.a(1, (zx)object);
                    } else {
                        xk.this.h.a(1, null);
                    }
                } else {
                    xk.this.h.a(1, null);
                }
                xk.this.a = 0;
                object = adm2.p(cj2);
                if (!wn2.bA.d && !adm2.D && object.c() == afi.cf && wn2.bc().nextFloat() < 0.12f) {
                    int n2 = object.b(aez.b);
                    if (++n2 > 2) {
                        adm2.g(cj2);
                        adm2.b(1020, cj2, 0);
                    } else {
                        adm2.a(cj2, object.a(aez.b, n2), 2);
                        adm2.b(1021, cj2, 0);
                    }
                } else if (!adm2.D) {
                    adm2.b(1021, cj2, 0);
                }
            }
        });
        for (n2 = 0; n2 < 3; ++n2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < 9; ++cfr_renamed_1) {
                this.a(new yg(wm2, cfr_renamed_1 + n2 * 9 + 9, 8 + cfr_renamed_1 * 18, 84 + n2 * 18));
            }
        }
        for (n2 = 0; n2 < 9; ++n2) {
            this.a(new yg(wm2, n2, 8 + n2 * 18, 142));
        }
    }

    @Override
    public void a(og og2) {
        super.a(og2);
        if (og2 == this.h) {
            this.e();
        }
    }

    public void e() {
        int n2;
        boolean bl2 = false;
        cfr_renamed_1 = true;
        cfr_renamed_1 = true;
        cfr_renamed_1 = true;
        int cfr_renamed_0 = 2;
        cfr_renamed_1 = true;
        cfr_renamed_1 = true;
        zx cfr_renamed_2 = this.h.a(0);
        this.a = 1;
        int cfr_renamed_4 = 0;
        int cfr_renamed_5 = 0;
        int cfr_renamed_6 = 0;
        if (cfr_renamed_2 == null) {
            this.g.a(0, null);
            this.a = 0;
            return;
        }
        zx cfr_renamed_7 = cfr_renamed_2.k();
        zx cfr_renamed_8 = this.h.a(1);
        Map<Integer, Integer> cfr_renamed_9 = ack.a(cfr_renamed_7);
        bl4 = false;
        cfr_renamed_5 += cfr_renamed_2.A() + (cfr_renamed_8 == null ? 0 : cfr_renamed_8.A());
        this.k = 0;
        if (cfr_renamed_8 != null) {
            boolean bl3 = bl4 = cfr_renamed_8.b() == zy.cd && zy.cd.h(cfr_renamed_8).c() > 0;
            if (cfr_renamed_7.e() && cfr_renamed_7.b().a(cfr_renamed_2, cfr_renamed_8)) {
                n2 = Math.min(cfr_renamed_7.h(), cfr_renamed_7.j() / 4);
                if (n2 <= 0) {
                    this.g.a(0, null);
                    this.a = 0;
                    return;
                }
                for (cfr_renamed_1 = 0; n2 > 0 && cfr_renamed_1 < cfr_renamed_8.b; ++cfr_renamed_1) {
                    cfr_renamed_1 = cfr_renamed_7.h() - n2;
                    cfr_renamed_7.b(cfr_renamed_1);
                    ++cfr_renamed_4;
                    n2 = Math.min(cfr_renamed_7.h(), cfr_renamed_7.j() / 4);
                }
                this.k = cfr_renamed_1;
            } else {
                boolean bl4;
                if (!(bl4 || cfr_renamed_7.b() == cfr_renamed_8.b() && cfr_renamed_7.e())) {
                    this.g.a(0, null);
                    this.a = 0;
                    return;
                }
                if (cfr_renamed_7.e() && !bl4) {
                    int n3 = cfr_renamed_2.j() - cfr_renamed_2.h();
                    cfr_renamed_1 = cfr_renamed_8.j() - cfr_renamed_8.h();
                    n4 = cfr_renamed_1 + cfr_renamed_7.j() * 12 / 100;
                    cfr_renamed_1 = n3 + n4;
                    cfr_renamed_10 = cfr_renamed_7.j() - cfr_renamed_1;
                    if (cfr_renamed_10 < 0) {
                        cfr_renamed_10 = 0;
                    }
                    if (cfr_renamed_10 < cfr_renamed_7.i()) {
                        cfr_renamed_7.b(cfr_renamed_10);
                        cfr_renamed_4 += 2;
                    }
                }
                Map<Integer, Integer> map = ack.a(cfr_renamed_8);
                for (int n4 : map.keySet()) {
                    aci aci2 = aci.c(n4);
                    if (aci2 == null) continue;
                    int cfr_renamed_10 = cfr_renamed_9.containsKey(n4) ? cfr_renamed_9.get(n4) : 0;
                    int cfr_renamed_11 = map.get(n4);
                    cfr_renamed_11 = cfr_renamed_10 == cfr_renamed_11 ? ++cfr_renamed_11 : Math.max(cfr_renamed_11, cfr_renamed_10);
                    boolean cfr_renamed_12 = aci2.a(cfr_renamed_2);
                    if (this.m.bA.d || cfr_renamed_2.b() == zy.cd) {
                        cfr_renamed_12 = true;
                    }
                    for (int n5 : cfr_renamed_9.keySet()) {
                        if (n5 == n4 || aci2.a(aci.c(n5))) continue;
                        cfr_renamed_12 = false;
                        ++cfr_renamed_4;
                    }
                    if (!cfr_renamed_12) continue;
                    if (cfr_renamed_11 > aci2.b()) {
                        cfr_renamed_11 = aci2.b();
                    }
                    cfr_renamed_9.put(n4, cfr_renamed_11);
                    int cfr_renamed_3 = 0;
                    switch (aci2.d()) {
                        case 10: {
                            cfr_renamed_3 = 1;
                            break;
                        }
                        case 5: {
                            cfr_renamed_3 = 2;
                            break;
                        }
                        case 2: {
                            cfr_renamed_3 = 4;
                            break;
                        }
                        case 1: {
                            cfr_renamed_3 = 8;
                        }
                    }
                    if (bl4) {
                        cfr_renamed_3 = Math.max(1, cfr_renamed_3 / 2);
                    }
                    cfr_renamed_4 += cfr_renamed_3 * cfr_renamed_11;
                }
            }
        }
        if (StringUtils.isBlank((CharSequence)this.l)) {
            if (cfr_renamed_2.s()) {
                cfr_renamed_6 = 1;
                cfr_renamed_4 += cfr_renamed_6;
                cfr_renamed_7.r();
            }
        } else if (!this.l.equals(cfr_renamed_2.q())) {
            cfr_renamed_6 = 1;
            cfr_renamed_4 += cfr_renamed_6;
            cfr_renamed_7.c(this.l);
        }
        this.a = cfr_renamed_5 + cfr_renamed_4;
        if (cfr_renamed_4 <= 0) {
            cfr_renamed_7 = null;
        }
        if (cfr_renamed_6 == cfr_renamed_4 && cfr_renamed_6 > 0 && this.a >= 40) {
            this.a = 39;
        }
        if (this.a >= 40 && !this.m.bA.d) {
            cfr_renamed_7 = null;
        }
        if (cfr_renamed_7 != null) {
            n2 = cfr_renamed_7.A();
            if (cfr_renamed_8 != null && n2 < cfr_renamed_8.A()) {
                n2 = cfr_renamed_8.A();
            }
            n2 = n2 * 2 + 1;
            cfr_renamed_7.c(n2);
            ack.a(cfr_renamed_9, cfr_renamed_7);
        }
        this.g.a(0, cfr_renamed_7);
        this.b();
    }

    @Override
    public void a(xn xn2) {
        super.a(xn2);
        xn2.a((xi)this, 0, this.a);
    }

    @Override
    public void b(int n2, int n3) {
        if (n2 == 0) {
            this.a = n3;
        }
    }

    @Override
    public void b(wn wn2) {
        super.b(wn2);
        if (this.i.D) {
            return;
        }
        for (int i2 = 0; i2 < this.h.o_(); ++i2) {
            zx zx2 = this.h.b(i2);
            if (zx2 == null) continue;
            wn2.a(zx2, false);
        }
    }

    @Override
    public boolean a(wn wn2) {
        if (this.i.p(this.j).c() != afi.cf) {
            return false;
        }
        return !(wn2.e((double)this.j.n() + 0.5, (double)this.j.o() + 0.5, (double)this.j.p() + 0.5) > 64.0);
    }

    @Override
    public zx b(wn wn2, int n2) {
        zx zx2 = null;
        yg cfr_renamed_0 = (yg)this.c.get(n2);
        if (cfr_renamed_0 != null && cfr_renamed_0.e()) {
            cfr_renamed_1 = cfr_renamed_0.d();
            zx2 = cfr_renamed_1.k();
            if (n2 == 2) {
                if (!this.a(cfr_renamed_1, 3, 39, true)) {
                    return null;
                }
                cfr_renamed_0.a(cfr_renamed_1, zx2);
            } else if (n2 == 0 || n2 == 1 ? !this.a(cfr_renamed_1, 3, 39, false) : n2 >= 3 && n2 < 39 && !this.a(cfr_renamed_1, 0, 2, false)) {
                return null;
            }
            if (cfr_renamed_1.b == 0) {
                cfr_renamed_0.d(null);
            } else {
                cfr_renamed_0.f();
            }
            if (cfr_renamed_1.b == zx2.b) {
                return null;
            }
            cfr_renamed_0.a(wn2, cfr_renamed_1);
        }
        return zx2;
    }

    public void a(String string) {
        this.l = string;
        if (this.a(2).e()) {
            zx zx2 = this.a(2).d();
            if (StringUtils.isBlank((CharSequence)string)) {
                zx2.r();
            } else {
                zx2.c(this.l);
            }
        }
        this.e();
    }
}

