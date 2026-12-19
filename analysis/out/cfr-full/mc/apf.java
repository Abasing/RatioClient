/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class apf
extends apg {
    private static final alz e = afi.r.Q().a(ail.b, aio.a.b);
    private static final alz f = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);
    private static final alz g = afi.d.Q().a(agf.a, agf.a.c);
    private boolean h;

    public apf(boolean bl2, boolean bl3) {
        super(bl2, 13, 15, e, f);
        this.h = bl3;
    }

    @Override
    public boolean b(adm adm2, Random random, cj cj2) {
        int n2 = this.a(random);
        if (!this.a(adm2, random, cj2, n2)) {
            return false;
        }
        this.a(adm2, cj2.n(), cj2.p(), cj2.o() + n2, 0, random);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n2; ++cfr_renamed_1) {
            afh afh2 = adm2.p(cj2.b(cfr_renamed_1)).c();
            if (afh2.t() == arm.a || afh2.t() == arm.j) {
                this.a(adm2, cj2.b(cfr_renamed_1), this.b);
            }
            if (cfr_renamed_1 >= n2 - 1) continue;
            afh2 = adm2.p(cj2.a(1, cfr_renamed_1, 0)).c();
            if (afh2.t() == arm.a || afh2.t() == arm.j) {
                this.a(adm2, cj2.a(1, cfr_renamed_1, 0), this.b);
            }
            if ((afh2 = adm2.p(cj2.a(1, cfr_renamed_1, 1)).c()).t() == arm.a || afh2.t() == arm.j) {
                this.a(adm2, cj2.a(1, cfr_renamed_1, 1), this.b);
            }
            if ((afh2 = adm2.p(cj2.a(0, cfr_renamed_1, 1)).c()).t() != arm.a && afh2.t() != arm.j) continue;
            this.a(adm2, cj2.a(0, cfr_renamed_1, 1), this.b);
        }
        return true;
    }

    private void a(adm adm2, int n2, int n3, int n4, int n5, Random random) {
        int n6 = random.nextInt(5) + (this.h ? this.a : 3);
        cfr_renamed_1 = 0;
        for (cfr_renamed_1 = n4 - n6; cfr_renamed_1 <= n4; ++cfr_renamed_1) {
            cfr_renamed_1 = n4 - cfr_renamed_1;
            cfr_renamed_1 = n5 + ns.d((float)cfr_renamed_1 / (float)n6 * 3.5f);
            this.a(adm2, new cj(n2, cfr_renamed_1, n3), cfr_renamed_1 + (cfr_renamed_1 > 0 && cfr_renamed_1 == cfr_renamed_1 && (cfr_renamed_1 & 1) == 0 ? 1 : 0));
            cfr_renamed_1 = cfr_renamed_1;
        }
    }

    @Override
    public void a(adm adm2, Random random, cj cj2) {
        this.b(adm2, cj2.e().c());
        this.b(adm2, cj2.g(2).c());
        this.b(adm2, cj2.e().e(2));
        this.b(adm2, cj2.g(2).e(2));
        for (int i2 = 0; i2 < 5; ++i2) {
            cfr_renamed_1 = random.nextInt(64);
            cfr_renamed_1 = cfr_renamed_1 % 8;
            cfr_renamed_1 = cfr_renamed_1 / 8;
            if (cfr_renamed_1 != 0 && cfr_renamed_1 != 7 && cfr_renamed_1 != 0 && cfr_renamed_1 != 7) continue;
            this.b(adm2, cj2.a(-3 + cfr_renamed_1, 0, -3 + cfr_renamed_1));
        }
    }

    private void b(adm adm2, cj cj2) {
        for (int i2 = -2; i2 <= 2; ++i2) {
            for (cfr_renamed_1 = -2; cfr_renamed_1 <= 2; ++cfr_renamed_1) {
                if (Math.abs(i2) == 2 && Math.abs(cfr_renamed_1) == 2) continue;
                this.c(adm2, cj2.a(i2, 0, cfr_renamed_1));
            }
        }
    }

    private void c(adm adm2, cj cj2) {
        for (int i2 = 2; i2 >= -3; --i2) {
            cj cj3 = cj2.b(i2);
            afh cfr_renamed_0 = adm2.p(cj3).c();
            if (cfr_renamed_0 == afi.c || cfr_renamed_0 == afi.d) {
                this.a(adm2, cj3, g);
                break;
            }
            if (cfr_renamed_0.t() != arm.a && i2 < 0) break;
        }
    }
}

