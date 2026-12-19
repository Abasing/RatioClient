/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ComparisonChain
 *  com.google.common.collect.Ordering
 *  com.mojang.authlib.GameProfile
 */
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.List;

public class awh
extends avp {
    private static final Ordering<bdc> a = Ordering.from((Comparator)new a());
    private final ave f;
    private final avo g;
    private eu h;
    private eu i;
    private long j;
    private boolean k;

    public awh(ave ave2, avo avo2) {
        this.f = ave2;
        this.g = avo2;
    }

    public String a(bdc bdc2) {
        if (bdc2.k() != null) {
            return bdc2.k().d();
        }
        return aul.a(bdc2.i(), bdc2.a().getName());
    }

    public void a(boolean bl2) {
        if (bl2 && !this.k) {
            this.j = ave.J();
        }
        this.k = bl2;
    }

    public void a(int n22, auo auo2, auk auk2) {
        int n3;
        int n22;
        int n4;
        int n5;
        bcy bcy2 = this.f.h.a;
        List cfr_renamed_0 = a.sortedCopy(bcy2.d());
        int cfr_renamed_2 = 0;
        int cfr_renamed_4 = 0;
        for (bdc bdc2 : cfr_renamed_0) {
            int n6 = this.f.k.a(this.a(bdc2));
            cfr_renamed_2 = Math.max(cfr_renamed_2, n6);
            if (auk2 == null || auk2.e() == auu.a.b) continue;
            n6 = this.f.k.a(" " + auo2.c(bdc2.a().getName(), auk2).c());
            cfr_renamed_4 = Math.max(cfr_renamed_4, n6);
        }
        cfr_renamed_0 = cfr_renamed_0.subList(0, Math.min(cfr_renamed_0.size(), 80));
        cfr_renamed_1 = n5 = cfr_renamed_0.size();
        n6 = 1;
        while (cfr_renamed_1 > 20) {
            cfr_renamed_1 = (n5 + ++n6 - 1) / n6;
        }
        boolean bl2 = cfr_renamed_1 = this.f.E() || this.f.u().a().f();
        cfr_renamed_1 = auk2 != null ? (auk2.e() == auu.a.b ? 90 : cfr_renamed_4) : 0;
        cfr_renamed_1 = Math.min(n6 * ((cfr_renamed_1 ? 9 : 0) + cfr_renamed_2 + cfr_renamed_1 + 13), n22 - 50) / n6;
        cfr_renamed_1 = n22 / 2 - (cfr_renamed_1 * n6 + (n6 - 1) * 5) / 2;
        n7 = 10;
        n4 = cfr_renamed_1 * n6 + (n6 - 1) * 5;
        List<String> cfr_renamed_5 = null;
        List<String> cfr_renamed_6 = null;
        if (this.i != null) {
            cfr_renamed_5 = this.f.k.c(this.i.d(), n22 - 50);
            for (String string : cfr_renamed_5) {
                n4 = Math.max(n4, this.f.k.a(string));
            }
        }
        if (this.h != null) {
            cfr_renamed_6 = this.f.k.c(this.h.d(), n22 - 50);
            for (String string : cfr_renamed_6) {
                n4 = Math.max(n4, this.f.k.a(string));
            }
        }
        if (cfr_renamed_5 != null) {
            int n7;
            awh.a(n22 / 2 - n4 / 2 - 1, n7 - 1, n22 / 2 + n4 / 2 + 1, n7 + cfr_renamed_5.size() * this.f.k.a, Integer.MIN_VALUE);
            for (String string : cfr_renamed_5) {
                n3 = this.f.k.a(string);
                this.f.k.a(string, (float)(n22 / 2 - n3 / 2), (float)n7, -1);
                n7 += this.f.k.a;
            }
            ++n7;
        }
        awh.a(n22 / 2 - n4 / 2 - 1, n7 - 1, n22 / 2 + n4 / 2 + 1, n7 + cfr_renamed_1 * 9, Integer.MIN_VALUE);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n5; ++cfr_renamed_1) {
            int cfr_renamed_9;
            cfr_renamed_1 = cfr_renamed_1 / cfr_renamed_1;
            n3 = cfr_renamed_1 % cfr_renamed_1;
            cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * 5;
            cfr_renamed_1 = n7 + n3 * 9;
            awh.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1 + 8, 0x20FFFFFF);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            bfl.d();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            if (cfr_renamed_1 >= cfr_renamed_0.size()) continue;
            bdc bdc3 = (bdc)cfr_renamed_0.get(cfr_renamed_1);
            String cfr_renamed_7 = this.a(bdc3);
            GameProfile cfr_renamed_8 = bdc3.a();
            if (cfr_renamed_1) {
                wn wn2 = this.f.f.b(cfr_renamed_8.getId());
                cfr_renamed_9 = wn2 != null && wn2.a(wo.a) && (cfr_renamed_8.getName().equals("Dinnerbone") || cfr_renamed_8.getName().equals("Grumm")) ? 1 : 0;
                this.f.P().a(bdc3.g());
                int cfr_renamed_10 = 8 + (cfr_renamed_9 != 0 ? 8 : 0);
                int cfr_renamed_11 = 8 * (cfr_renamed_9 != 0 ? -1 : 1);
                avp.a(cfr_renamed_1, cfr_renamed_1, 8.0f, cfr_renamed_10, 8, cfr_renamed_11, 8, 8, 64.0f, 64.0f);
                if (wn2 != null && wn2.a(wo.g)) {
                    int n8 = 8 + (cfr_renamed_9 != 0 ? 8 : 0);
                    cfr_renamed_1 = 8 * (cfr_renamed_9 != 0 ? -1 : 1);
                    avp.a(cfr_renamed_1, cfr_renamed_1, 40.0f, n8, 8, cfr_renamed_1, 8, 8, 64.0f, 64.0f);
                }
                cfr_renamed_1 += 9;
            }
            if (bdc3.b() == adp.a.e) {
                cfr_renamed_7 = (Object)((Object)a.u) + cfr_renamed_7;
                this.f.k.a(cfr_renamed_7, (float)cfr_renamed_1, (float)cfr_renamed_1, -1862270977);
            } else {
                this.f.k.a(cfr_renamed_7, (float)cfr_renamed_1, (float)cfr_renamed_1, -1);
            }
            if (auk2 != null && bdc3.b() != adp.a.e && (cfr_renamed_9 = (cfr_renamed_1 = cfr_renamed_1 + cfr_renamed_2 + 1) + cfr_renamed_1) - cfr_renamed_1 > 5) {
                this.a(auk2, cfr_renamed_1, cfr_renamed_8.getName(), cfr_renamed_1, cfr_renamed_9, bdc3);
            }
            this.a(cfr_renamed_1, cfr_renamed_1 - (cfr_renamed_1 ? 9 : 0), cfr_renamed_1, bdc3);
        }
        if (cfr_renamed_6 != null) {
            awh.a(n22 / 2 - n4 / 2 - 1, (n7 += cfr_renamed_1 * 9 + 1) - 1, n22 / 2 + n4 / 2 + 1, n7 + cfr_renamed_6.size() * this.f.k.a, Integer.MIN_VALUE);
            for (String string : cfr_renamed_6) {
                n3 = this.f.k.a(string);
                this.f.k.a(string, (float)(n22 / 2 - n3 / 2), (float)n7, -1);
                n7 += this.f.k.a;
            }
        }
    }

    protected void a(int n2, int n3, int n4, bdc bdc2) {
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.f.P().a(d);
        int n5 = 0;
        cfr_renamed_1 = 0;
        cfr_renamed_1 = bdc2.c() < 0 ? 5 : (bdc2.c() < 150 ? 0 : (bdc2.c() < 300 ? 1 : (bdc2.c() < 600 ? 2 : (bdc2.c() < 1000 ? 3 : 4))));
        this.e += 100.0f;
        this.b(n3 + n2 - 11, n4, 0 + n5 * 10, 176 + cfr_renamed_1 * 8, 10, 8);
        this.e -= 100.0f;
    }

    private void a(auk auk2, int n2, String string, int n3, int n4, bdc bdc2) {
        int n5 = auk2.a().c(string, auk2).c();
        if (auk2.e() == auu.a.b) {
            this.f.P().a(d);
            if (this.j == bdc2.p()) {
                if (n5 < bdc2.l()) {
                    bdc2.a(ave.J());
                    bdc2.b((long)(this.g.e() + 20));
                } else if (n5 > bdc2.l()) {
                    bdc2.a(ave.J());
                    bdc2.b((long)(this.g.e() + 10));
                }
            }
            if (ave.J() - bdc2.n() > 1000L || this.j != bdc2.p()) {
                bdc2.b(n5);
                bdc2.c(n5);
                bdc2.a(ave.J());
            }
            bdc2.c(this.j);
            bdc2.b(n5);
            cfr_renamed_1 = ns.f((float)Math.max(n5, bdc2.m()) / 2.0f);
            cfr_renamed_1 = Math.max(ns.f(n5 / 2), Math.max(ns.f(bdc2.m() / 2), 10));
            boolean bl2 = cfr_renamed_1 = bdc2.o() > (long)this.g.e() && (bdc2.o() - (long)this.g.e()) / 3L % 2L == 1L;
            if (cfr_renamed_1 > 0) {
                float f2 = Math.min((float)(n4 - n3 - 4) / (float)cfr_renamed_1, 9.0f);
                if (f2 > 3.0f) {
                    int n6;
                    for (n6 = cfr_renamed_1; n6 < cfr_renamed_1; ++n6) {
                        this.a((float)n3 + (float)n6 * f2, (float)n2, cfr_renamed_1 ? 25 : 16, 0, 9, 9);
                    }
                    for (n6 = 0; n6 < cfr_renamed_1; ++n6) {
                        this.a((float)n3 + (float)n6 * f2, (float)n2, cfr_renamed_1 ? 25 : 16, 0, 9, 9);
                        if (cfr_renamed_1) {
                            if (n6 * 2 + 1 < bdc2.m()) {
                                this.a((float)n3 + (float)n6 * f2, (float)n2, 70, 0, 9, 9);
                            }
                            if (n6 * 2 + 1 == bdc2.m()) {
                                this.a((float)n3 + (float)n6 * f2, (float)n2, 79, 0, 9, 9);
                            }
                        }
                        if (n6 * 2 + 1 < n5) {
                            this.a((float)n3 + (float)n6 * f2, (float)n2, n6 >= 10 ? 160 : 52, 0, 9, 9);
                        }
                        if (n6 * 2 + 1 != n5) continue;
                        this.a((float)n3 + (float)n6 * f2, (float)n2, n6 >= 10 ? 169 : 61, 0, 9, 9);
                    }
                } else {
                    float cfr_renamed_0 = ns.a((float)n5 / 20.0f, 0.0f, 1.0f);
                    cfr_renamed_1 = (int)((1.0f - cfr_renamed_0) * 255.0f) << 16 | (int)(cfr_renamed_0 * 255.0f) << 8;
                    String cfr_renamed_2 = "" + (float)n5 / 2.0f;
                    if (n4 - this.f.k.a(cfr_renamed_2 + "hp") >= n3) {
                        cfr_renamed_2 = cfr_renamed_2 + "hp";
                    }
                    this.f.k.a(cfr_renamed_2, (float)((n4 + n3) / 2 - this.f.k.a(cfr_renamed_2) / 2), (float)n2, cfr_renamed_1);
                }
            }
        } else {
            String string2 = (Object)((Object)a.o) + "" + n5;
            this.f.k.a(string2, (float)(n4 - this.f.k.a(string2)), (float)n2, 0xFFFFFF);
        }
    }

    public void a(eu eu2) {
        this.h = eu2;
    }

    public void b(eu eu2) {
        this.i = eu2;
    }

    public void a() {
        this.i = null;
        this.h = null;
    }

    static class a
    implements Comparator<bdc> {
        private a() {
        }

        public int a(bdc bdc2, bdc bdc3) {
            aul aul2 = bdc2.i();
            cfr_renamed_1 = bdc3.i();
            return ComparisonChain.start().compareTrueFirst(bdc2.b() != adp.a.e, bdc3.b() != adp.a.e).compare((Comparable)((Object)(aul2 != null ? aul2.b() : "")), (Comparable)((Object)(cfr_renamed_1 != null ? cfr_renamed_1.b() : ""))).compare((Comparable)((Object)bdc2.a().getName()), (Comparable)((Object)bdc3.a().getName())).result();
        }

        @Override
        public /* synthetic */ int compare(Object object, Object object2) {
            return this.a((bdc)object, (bdc)object2);
        }
    }
}

