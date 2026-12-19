/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
import com.google.common.base.Predicate;

public class ais
extends afe {
    public static final amm<afe.b> b = amm.a("shape", afe.b.class, new Predicate<afe.b>(){

        public boolean a(afe.b b2) {
            return b2 != afe.b.j && b2 != afe.b.i && b2 != afe.b.g && b2 != afe.b.h;
        }

        public /* synthetic */ boolean apply(Object object) {
            return this.a((afe.b)object);
        }
    });
    public static final amk N = amk.a("powered");

    protected ais() {
        super(true);
        this.j(this.M.b().a(b, afe.b.a).a(N, false));
    }

    protected boolean a(adm adm2, cj cj2, alz alz2, boolean bl2, int n2) {
        if (n2 >= 8) {
            return false;
        }
        cfr_renamed_1 = cj2.n();
        cfr_renamed_1 = cj2.o();
        cfr_renamed_1 = cj2.p();
        boolean bl3 = true;
        afe.b cfr_renamed_0 = alz2.b(b);
        switch (cfr_renamed_0) {
            case a: {
                if (bl2) {
                    ++cfr_renamed_1;
                    break;
                }
                --cfr_renamed_1;
                break;
            }
            case b: {
                if (bl2) {
                    --cfr_renamed_1;
                    break;
                }
                ++cfr_renamed_1;
                break;
            }
            case c: {
                if (bl2) {
                    --cfr_renamed_1;
                } else {
                    ++cfr_renamed_1;
                    ++cfr_renamed_1;
                    bl3 = false;
                }
                cfr_renamed_0 = afe.b.b;
                break;
            }
            case d: {
                if (bl2) {
                    --cfr_renamed_1;
                    ++cfr_renamed_1;
                    bl3 = false;
                } else {
                    ++cfr_renamed_1;
                }
                cfr_renamed_0 = afe.b.b;
                break;
            }
            case e: {
                if (bl2) {
                    ++cfr_renamed_1;
                } else {
                    --cfr_renamed_1;
                    ++cfr_renamed_1;
                    bl3 = false;
                }
                cfr_renamed_0 = afe.b.a;
                break;
            }
            case f: {
                if (bl2) {
                    ++cfr_renamed_1;
                    ++cfr_renamed_1;
                    bl3 = false;
                } else {
                    --cfr_renamed_1;
                }
                cfr_renamed_0 = afe.b.a;
            }
        }
        if (this.a(adm2, new cj(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1), bl2, n2, cfr_renamed_0)) {
            return true;
        }
        return bl3 && this.a(adm2, new cj(cfr_renamed_1, cfr_renamed_1 - 1, cfr_renamed_1), bl2, n2, cfr_renamed_0);
    }

    protected boolean a(adm adm2, cj cj2, boolean bl2, int n2, afe.b b2) {
        alz alz2 = adm2.p(cj2);
        if (alz2.c() != this) {
            return false;
        }
        afe.b cfr_renamed_0 = alz2.b(b);
        if (b2 == afe.b.b && (cfr_renamed_0 == afe.b.a || cfr_renamed_0 == afe.b.e || cfr_renamed_0 == afe.b.f)) {
            return false;
        }
        if (b2 == afe.b.a && (cfr_renamed_0 == afe.b.b || cfr_renamed_0 == afe.b.c || cfr_renamed_0 == afe.b.d)) {
            return false;
        }
        if (alz2.b(N).booleanValue()) {
            if (adm2.z(cj2)) {
                return true;
            }
            return this.a(adm2, cj2, alz2, bl2, n2 + 1);
        }
        return false;
    }

    @Override
    protected void b(adm adm2, cj cj2, alz alz2, afh afh2) {
        boolean bl2 = alz2.b(N);
        boolean bl3 = cfr_renamed_1 = adm2.z(cj2) || this.a(adm2, cj2, alz2, true, 0) || this.a(adm2, cj2, alz2, false, 0);
        if (cfr_renamed_1 != bl2) {
            adm2.a(cj2, alz2.a(N, cfr_renamed_1), 3);
            adm2.c(cj2.b(), this);
            if (alz2.b(b).c()) {
                adm2.c(cj2.a(), this);
            }
        }
    }

    @Override
    public amo<afe.b> n() {
        return b;
    }

    @Override
    public alz a(int n2) {
        return this.Q().a(b, afe.b.a(n2 & 7)).a(N, (n2 & 8) > 0);
    }

    @Override
    public int c(alz alz2) {
        int n2 = 0;
        n2 |= alz2.b(b).a();
        if (alz2.b(N).booleanValue()) {
            n2 |= 8;
        }
        return n2;
    }

    @Override
    protected ama e() {
        return new ama(this, b, N);
    }
}

