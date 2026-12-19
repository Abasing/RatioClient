/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class aoz
extends aot {
    private afh a;

    public aoz(afh afh2) {
        super(true);
        this.a = afh2;
    }

    public aoz() {
        super(false);
    }

    @Override
    public boolean b(adm adm22, Random random, cj cj2) {
        int n2;
        adm adm22;
        if (this.a == null) {
            this.a = random.nextBoolean() ? afi.bg : afi.bh;
        }
        int n3 = random.nextInt(3) + 4;
        boolean cfr_renamed_0 = true;
        if (cj2.o() < 1 || cj2.o() + n3 + 1 >= 256) {
            return false;
        }
        for (cfr_renamed_1 = cj2.o(); cfr_renamed_1 <= cj2.o() + 1 + n3; ++cfr_renamed_1) {
            cfr_renamed_4 = 3;
            if (cfr_renamed_1 <= cj2.o() + 3) {
                cfr_renamed_4 = 0;
            }
            cj.a a2 = new cj.a();
            for (int i2 = cj2.n() - cfr_renamed_4; i2 <= cj2.n() + cfr_renamed_4 && cfr_renamed_0; ++i2) {
                for (cfr_renamed_1 = cj2.p() - cfr_renamed_4; cfr_renamed_1 <= cj2.p() + cfr_renamed_4 && cfr_renamed_0; ++cfr_renamed_1) {
                    if (cfr_renamed_1 >= 0 && cfr_renamed_1 < 256) {
                        afh afh2 = adm22.p(a2.c(i2, cfr_renamed_1, cfr_renamed_1)).c();
                        if (afh2.t() == arm.a || afh2.t() == arm.j) continue;
                        cfr_renamed_0 = false;
                        continue;
                    }
                    cfr_renamed_0 = false;
                }
            }
        }
        if (!cfr_renamed_0) {
            return false;
        }
        afh cfr_renamed_2 = adm22.p(cj2.b()).c();
        if (cfr_renamed_2 != afi.d && cfr_renamed_2 != afi.c && cfr_renamed_2 != afi.bw) {
            return false;
        }
        int cfr_renamed_4 = cj2.o() + n3;
        if (this.a == afi.bh) {
            cfr_renamed_4 = cj2.o() + n3 - 3;
        }
        for (n2 = cfr_renamed_4; n2 <= cj2.o() + n3; ++n2) {
            i2 = 1;
            if (n2 < cj2.o() + n3) {
                ++i2;
            }
            if (this.a == afi.bg) {
                i2 = 3;
            }
            cfr_renamed_1 = cj2.n() - i2;
            cfr_renamed_1 = cj2.n() + i2;
            cfr_renamed_1 = cj2.p() - i2;
            cfr_renamed_1 = cj2.p() + i2;
            for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                for (cfr_renamed_1 = cfr_renamed_1; cfr_renamed_1 <= cfr_renamed_1; ++cfr_renamed_1) {
                    cfr_renamed_1 = 5;
                    if (cfr_renamed_1 == cfr_renamed_1) {
                        --cfr_renamed_1;
                    } else if (cfr_renamed_1 == cfr_renamed_1) {
                        ++cfr_renamed_1;
                    }
                    if (cfr_renamed_1 == cfr_renamed_1) {
                        cfr_renamed_1 -= 3;
                    } else if (cfr_renamed_1 == cfr_renamed_1) {
                        cfr_renamed_1 += 3;
                    }
                    aho.a a3 = aho.a.a(cfr_renamed_1);
                    if (this.a == afi.bg || n2 < cj2.o() + n3) {
                        if ((cfr_renamed_1 == cfr_renamed_1 || cfr_renamed_1 == cfr_renamed_1) && (cfr_renamed_1 == cfr_renamed_1 || cfr_renamed_1 == cfr_renamed_1)) continue;
                        if (cfr_renamed_1 == cj2.n() - (i2 - 1) && cfr_renamed_1 == cfr_renamed_1) {
                            a3 = aho.a.a;
                        }
                        if (cfr_renamed_1 == cfr_renamed_1 && cfr_renamed_1 == cj2.p() - (i2 - 1)) {
                            a3 = aho.a.a;
                        }
                        if (cfr_renamed_1 == cj2.n() + (i2 - 1) && cfr_renamed_1 == cfr_renamed_1) {
                            a3 = aho.a.c;
                        }
                        if (cfr_renamed_1 == cfr_renamed_1 && cfr_renamed_1 == cj2.p() - (i2 - 1)) {
                            a3 = aho.a.c;
                        }
                        if (cfr_renamed_1 == cj2.n() - (i2 - 1) && cfr_renamed_1 == cfr_renamed_1) {
                            a3 = aho.a.g;
                        }
                        if (cfr_renamed_1 == cfr_renamed_1 && cfr_renamed_1 == cj2.p() + (i2 - 1)) {
                            a3 = aho.a.g;
                        }
                        if (cfr_renamed_1 == cj2.n() + (i2 - 1) && cfr_renamed_1 == cfr_renamed_1) {
                            a3 = aho.a.i;
                        }
                        if (cfr_renamed_1 == cfr_renamed_1 && cfr_renamed_1 == cj2.p() + (i2 - 1)) {
                            a3 = aho.a.i;
                        }
                    }
                    if (a3 == aho.a.e && n2 < cj2.o() + n3) {
                        a3 = aho.a.k;
                    }
                    if (cj2.o() < cj2.o() + n3 - 1 && a3 == aho.a.k || adm22.p(cfr_renamed_1 = new cj(cfr_renamed_1, n2, cfr_renamed_1)).c().o()) continue;
                    this.a(adm22, cfr_renamed_1, this.a.Q().a(aho.a, a3));
                }
            }
        }
        for (n2 = 0; n2 < n3; ++n2) {
            afh afh3 = adm22.p(cj2.b(n2)).c();
            if (afh3.o()) continue;
            this.a(adm22, cj2.b(n2), this.a.Q().a(aho.a, aho.a.j));
        }
        return true;
    }
}

