/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class adi {
    private final boolean a;
    private final boolean b;
    private final Random c = new Random();
    private final adm d;
    private final double e;
    private final double f;
    private final double g;
    private final pk h;
    private final float i;
    private final List<cj> j = Lists.newArrayList();
    private final Map<wn, aui> k = Maps.newHashMap();

    public adi(adm adm2, pk pk2, double d2, double d3, double d4, float f2, List<cj> list) {
        this(adm2, pk2, d2, d3, d4, f2, false, true, list);
    }

    public adi(adm adm2, pk pk2, double d2, double d3, double d4, float f2, boolean bl2, boolean bl3, List<cj> list) {
        this(adm2, pk2, d2, d3, d4, f2, bl2, bl3);
        this.j.addAll(list);
    }

    public adi(adm adm2, pk pk2, double d2, double d3, double d4, float f2, boolean bl2, boolean bl3) {
        this.d = adm2;
        this.h = pk2;
        this.i = f2;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.a = bl2;
        this.b = bl3;
    }

    public void a() {
        HashSet hashSet = Sets.newHashSet();
        int cfr_renamed_0 = 16;
        for (int i2 = 0; i2 < 16; ++i2) {
            for (cfr_renamed_6 = 0; cfr_renamed_6 < 16; ++cfr_renamed_6) {
                for (cfr_renamed_7 = 0; cfr_renamed_7 < 16; ++cfr_renamed_7) {
                    if (i2 != 0 && i2 != 15 && cfr_renamed_6 != 0 && cfr_renamed_6 != 15 && cfr_renamed_7 != 0 && cfr_renamed_7 != 15) continue;
                    double d2 = (float)i2 / 15.0f * 2.0f - 1.0f;
                    cfr_renamed_1 = (float)cfr_renamed_6 / 15.0f * 2.0f - 1.0f;
                    cfr_renamed_1 = (float)cfr_renamed_7 / 15.0f * 2.0f - 1.0f;
                    cfr_renamed_1 = Math.sqrt(d2 * d2 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1);
                    d2 /= cfr_renamed_1;
                    cfr_renamed_1 /= cfr_renamed_1;
                    cfr_renamed_1 /= cfr_renamed_1;
                    cfr_renamed_1 = this.e;
                    cfr_renamed_1 = this.f;
                    cfr_renamed_1 = this.g;
                    float cfr_renamed_2 = 0.3f;
                    for (float f2 = this.i * (0.7f + this.d.s.nextFloat() * 0.6f); f2 > 0.0f; f2 -= 0.22500001f) {
                        cj cj2 = new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                        alz cfr_renamed_4 = this.d.p(cj2);
                        if (cfr_renamed_4.c().t() != arm.a) {
                            float f3 = this.h != null ? this.h.a(this, this.d, cj2, cfr_renamed_4) : cfr_renamed_4.c().a((pk)null);
                            f2 -= (f3 + 0.3f) * 0.3f;
                        }
                        if (f2 > 0.0f && (this.h == null || this.h.a(this, this.d, cj2, cfr_renamed_4, f2))) {
                            hashSet.add(cj2);
                        }
                        cfr_renamed_1 += d2 * (double)0.3f;
                        cfr_renamed_1 += cfr_renamed_1 * (double)0.3f;
                        cfr_renamed_1 += cfr_renamed_1 * (double)0.3f;
                    }
                }
            }
        }
        this.j.addAll(hashSet);
        float cfr_renamed_5 = this.i * 2.0f;
        int cfr_renamed_6 = ns.c(this.e - (double)cfr_renamed_5 - 1.0);
        int cfr_renamed_7 = ns.c(this.e + (double)cfr_renamed_5 + 1.0);
        int cfr_renamed_8 = ns.c(this.f - (double)cfr_renamed_5 - 1.0);
        int cfr_renamed_9 = ns.c(this.f + (double)cfr_renamed_5 + 1.0);
        int cfr_renamed_10 = ns.c(this.g - (double)cfr_renamed_5 - 1.0);
        int cfr_renamed_11 = ns.c(this.g + (double)cfr_renamed_5 + 1.0);
        List<pk> cfr_renamed_12 = this.d.b(this.h, new aug(cfr_renamed_6, cfr_renamed_8, cfr_renamed_10, cfr_renamed_7, cfr_renamed_9, cfr_renamed_11));
        aui cfr_renamed_3 = new aui(this.e, this.f, this.g);
        for (int i3 = 0; i3 < cfr_renamed_12.size(); ++i3) {
            pk pk2 = cfr_renamed_12.get(i3);
            if (pk2.aW() || !((cfr_renamed_1 = pk2.f(this.e, this.f, this.g) / (double)cfr_renamed_5) <= 1.0) || (cfr_renamed_1 = (double)ns.a((cfr_renamed_1 = pk2.s - this.e) * cfr_renamed_1 + (cfr_renamed_1 = pk2.t + (double)pk2.aS() - this.f) * cfr_renamed_1 + (cfr_renamed_1 = pk2.u - this.g) * cfr_renamed_1)) == 0.0) continue;
            cfr_renamed_1 /= cfr_renamed_1;
            cfr_renamed_1 /= cfr_renamed_1;
            cfr_renamed_1 /= cfr_renamed_1;
            double cfr_renamed_13 = this.d.a(cfr_renamed_3, pk2.aR());
            double cfr_renamed_14 = (1.0 - cfr_renamed_1) * cfr_renamed_13;
            pk2.a(ow.a(this), (float)((int)((cfr_renamed_14 * cfr_renamed_14 + cfr_renamed_14) / 2.0 * 8.0 * (double)cfr_renamed_5 + 1.0)));
            double cfr_renamed_15 = acr.a(pk2, cfr_renamed_14);
            pk2.v += cfr_renamed_1 * cfr_renamed_15;
            pk2.w += cfr_renamed_1 * cfr_renamed_15;
            pk2.x += cfr_renamed_1 * cfr_renamed_15;
            if (!(pk2 instanceof wn) || ((wn)pk2).bA.a) continue;
            this.k.put((wn)pk2, new aui(cfr_renamed_1 * cfr_renamed_14, cfr_renamed_1 * cfr_renamed_14, cfr_renamed_1 * cfr_renamed_14));
        }
    }

    public void a(boolean bl2) {
        this.d.a(this.e, this.f, this.g, "random.explode", 4.0f, (1.0f + (this.d.s.nextFloat() - this.d.s.nextFloat()) * 0.2f) * 0.7f);
        if (this.i < 2.0f || !this.b) {
            this.d.a(cy.b, this.e, this.f, this.g, 1.0, 0.0, 0.0, new int[0]);
        } else {
            this.d.a(cy.c, this.e, this.f, this.g, 1.0, 0.0, 0.0, new int[0]);
        }
        if (this.b) {
            for (cj cj2 : this.j) {
                afh afh2 = this.d.p(cj2).c();
                if (bl2) {
                    double d2 = (float)cj2.n() + this.d.s.nextFloat();
                    cfr_renamed_1 = (float)cj2.o() + this.d.s.nextFloat();
                    cfr_renamed_1 = (float)cj2.p() + this.d.s.nextFloat();
                    cfr_renamed_1 = d2 - this.e;
                    cfr_renamed_1 = cfr_renamed_1 - this.f;
                    cfr_renamed_1 = cfr_renamed_1 - this.g;
                    cfr_renamed_1 = ns.a(cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1 * cfr_renamed_1);
                    cfr_renamed_1 /= cfr_renamed_1;
                    cfr_renamed_1 /= cfr_renamed_1;
                    cfr_renamed_1 /= cfr_renamed_1;
                    cfr_renamed_1 = 0.5 / (cfr_renamed_1 / (double)this.i + 0.1);
                    this.d.a(cy.a, (d2 + this.e * 1.0) / 2.0, (cfr_renamed_1 + this.f * 1.0) / 2.0, (cfr_renamed_1 + this.g * 1.0) / 2.0, cfr_renamed_1 *= (cfr_renamed_1 *= (double)(this.d.s.nextFloat() * this.d.s.nextFloat() + 0.3f)), cfr_renamed_1 *= cfr_renamed_1, cfr_renamed_1 *= cfr_renamed_1, new int[0]);
                    this.d.a(cy.l, d2, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, new int[0]);
                }
                if (afh2.t() == arm.a) continue;
                if (afh2.a(this)) {
                    afh2.a(this.d, cj2, this.d.p(cj2), 1.0f / this.i, 0);
                }
                this.d.a(cj2, afi.a.Q(), 3);
                afh2.a(this.d, cj2, this);
            }
        }
        if (this.a) {
            for (cj cj2 : this.j) {
                if (this.d.p(cj2).c().t() != arm.a || !this.d.p(cj2.b()).c().o() || this.c.nextInt(3) != 0) continue;
                this.d.a(cj2, afi.ab.Q());
            }
        }
    }

    public Map<wn, aui> b() {
        return this.k;
    }

    public pr c() {
        if (this.h == null) {
            return null;
        }
        if (this.h instanceof vj) {
            return ((vj)this.h).j();
        }
        if (this.h instanceof pr) {
            return (pr)this.h;
        }
        return null;
    }

    public void d() {
        this.j.clear();
    }

    public List<cj> e() {
        return this.j;
    }
}

