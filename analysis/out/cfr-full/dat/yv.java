/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  alz
 *  amo
 *  arm
 *  auh
 *  auh$a
 *  cj
 *  cy
 *  na
 *  yz
 *  zy
 */
import net.badlion.a.db;

public class yv
extends zw {
    private afh a;

    public yv(afh afh2) {
        this.h = 1;
        this.a = afh2;
        this.a(yz.f);
    }

    @Override
    public zx a(zx zx2, adm adm2, wn wn2) {
        boolean bl2 = this.a == afi.a;
        auh auh2 = this.a(adm2, wn2, bl2);
        if (auh2 == null) {
            return zx2;
        }
        if (auh2.a == auh.a.b) {
            cj cj2 = auh2.a();
            if (!adm2.a(wn2, cj2)) {
                return zx2;
            }
            if (bl2) {
                if (!wn2.a(cj2.a(auh2.b), auh2.b, zx2)) {
                    return zx2;
                }
                alz alz2 = adm2.p(cj2);
                arm arm2 = alz2.c().t();
                if (arm2 == arm.h && (Integer)alz2.b((amo)ahv.b) == 0) {
                    adm2.g(cj2);
                    wn2.b(na.ad[zw.b(this)]);
                    return this.a(zx2, wn2, zy.ax);
                }
                if (arm2 == arm.i && (Integer)alz2.b((amo)ahv.b) == 0) {
                    adm2.g(cj2);
                    wn2.b(na.ad[zw.b(this)]);
                    return this.a(zx2, wn2, zy.ay);
                }
            } else {
                if (this.a == afi.a) {
                    return new zx(zy.aw);
                }
                cj cj3 = cj2.a(auh2.b);
                if (!wn2.a(cj3, auh2.b, zx2)) {
                    return zx2;
                }
                if (this.a(adm2, cj3) && !wn2.bA.d) {
                    wn2.b(na.ad[zw.b(this)]);
                    return new zx(zy.aw);
                }
            }
        }
        return zx2;
    }

    private zx a(zx zx2, wn wn2, zw zw2) {
        if (wn2.bA.d) {
            return zx2;
        }
        if (--zx2.b <= 0) {
            return new zx(zw2);
        }
        if (!wn2.bi.a(new zx(zw2))) {
            wn2.a(new zx(zw2, 1, 0), false);
        }
        return zx2;
    }

    public boolean a(adm adm2, cj cj2) {
        boolean bl2;
        if (this.a == afi.a) {
            return false;
        }
        arm arm2 = adm2.p(cj2).c().t();
        boolean bl3 = bl2 = !arm2.a();
        if (!adm2.d(cj2) && !bl2) {
            return false;
        }
        if (adm2.t.n() && this.a == afi.i) {
            int n2 = cj2.n();
            int n3 = cj2.o();
            int n4 = cj2.p();
            adm2.a((float)n2 + 0.5f, (double)((float)n3 + 0.5f), (double)((float)n4 + 0.5f), "random.fizz", 0.5f, 2.6f + (adm2.s.nextFloat() - adm2.s.nextFloat()) * 0.8f);
            for (int i2 = 0; i2 < 8; ++i2) {
                adm2.a(cy.m, (double)n2 + Math.random(), (double)n3 + Math.random(), (double)n4 + Math.random(), 0.0, 0.0, 0.0, new int[0]);
            }
        } else {
            if (!adm2.D && bl2 && !arm2.d()) {
                adm2.b(cj2, true);
            }
            if (db.getInstance().getWrapper().getActiveModProfile().getAnimations().bcY().isFalse() || !adm2.D) {
                adm2.a(cj2, this.a.Q(), 3);
            }
        }
        return true;
    }
}

