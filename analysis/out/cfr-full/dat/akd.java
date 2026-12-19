/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  adq
 *  afi
 *  alz
 *  amk
 *  amo
 *  arm
 *  cj
 *  yz
 */
import java.util.List;
import java.util.Random;
import net.badlion.a.aaR;

public class akd
extends afh {
    public static final amk b = amk.a((String)"north");
    public static final amk N = amk.a((String)"east");
    public static final amk O = amk.a((String)"south");
    public static final amk P = amk.a((String)"west");
    private final boolean a;

    protected akd(arm arm2, boolean bl2) {
        super(arm2);
        this.j(this.M.b().a((amo)b, (Comparable)Boolean.valueOf(false)).a((amo)N, (Comparable)Boolean.valueOf(false)).a((amo)O, (Comparable)Boolean.valueOf(false)).a((amo)P, (Comparable)Boolean.valueOf(false)));
        this.a = bl2;
        this.a(yz.c);
    }

    @Override
    public alz a(alz alz2, adq adq2, cj cj2) {
        return alz2.a((amo)b, (Comparable)Boolean.valueOf(this.c(adq2.p(cj2.c()).c()))).a((amo)O, (Comparable)Boolean.valueOf(this.c(adq2.p(cj2.d()).c()))).a((amo)P, (Comparable)Boolean.valueOf(this.c(adq2.p(cj2.e()).c()))).a((amo)N, (Comparable)Boolean.valueOf(this.c(adq2.p(cj2.f()).c())));
    }

    @Override
    public zw a(alz alz2, Random random, int n2) {
        return !this.a ? null : super.a(alz2, random, n2);
    }

    @Override
    public boolean c() {
        return false;
    }

    @Override
    public boolean d() {
        return false;
    }

    @Override
    public boolean a(adq adq2, cj cj2, cq cq2) {
        return adq2.p(cj2).c() == this ? false : super.a(adq2, cj2, cq2);
    }

    @Override
    public void a(adm adm2, cj cj2, alz alz2, aug aug2, List<aug> list, pk pk2) {
        boolean bl2 = this.c(adm2.p(cj2.c()).c());
        boolean bl3 = this.c(adm2.p(cj2.d()).c());
        boolean bl4 = this.c(adm2.p(cj2.e()).c());
        boolean bl5 = this.c(adm2.p(cj2.f()).c());
        if ((!bl4 || !bl5) && (bl4 || bl5 || bl2 || bl3)) {
            if (bl4) {
                this.a(0.0f, 0.0f, 0.4375f, 0.5f, 1.0f, 0.5625f);
                super.a(adm2, cj2, alz2, aug2, list, pk2);
            } else if (bl5) {
                this.a(0.5f, 0.0f, 0.4375f, 1.0f, 1.0f, 0.5625f);
                super.a(adm2, cj2, alz2, aug2, list, pk2);
            }
        } else {
            this.a(0.0f, 0.0f, 0.4375f, 1.0f, 1.0f, 0.5625f);
            super.a(adm2, cj2, alz2, aug2, list, pk2);
        }
        if ((!bl2 || !bl3) && (bl4 || bl5 || bl2 || bl3)) {
            if (bl2) {
                this.a(0.4375f, 0.0f, 0.0f, 0.5625f, 1.0f, 0.5f);
                super.a(adm2, cj2, alz2, aug2, list, pk2);
            } else if (bl3) {
                this.a(0.4375f, 0.0f, 0.5f, 0.5625f, 1.0f, 1.0f);
                super.a(adm2, cj2, alz2, aug2, list, pk2);
            }
        } else {
            this.a(0.4375f, 0.0f, 0.0f, 0.5625f, 1.0f, 1.0f);
            super.a(adm2, cj2, alz2, aug2, list, pk2);
        }
    }

    @Override
    public void j() {
        this.a(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }

    @Override
    public void a(adq adq2, cj cj2) {
        float f2 = 0.4375f;
        float f3 = 0.5625f;
        float f4 = 0.4375f;
        float f5 = 0.5625f;
        boolean bl2 = this.c(adq2.p(cj2.c()).c());
        boolean bl3 = this.c(adq2.p(cj2.d()).c());
        boolean bl4 = this.c(adq2.p(cj2.e()).c());
        boolean bl5 = this.c(adq2.p(cj2.f()).c());
        if ((!bl4 || !bl5) && (bl4 || bl5 || bl2 || bl3)) {
            if (bl4) {
                f2 = 0.0f;
            } else if (bl5) {
                f3 = 1.0f;
            }
        } else {
            f2 = 0.0f;
            f3 = 1.0f;
        }
        if ((!bl2 || !bl3) && (bl4 || bl5 || bl2 || bl3)) {
            if (bl2) {
                f4 = 0.0f;
            } else if (bl3) {
                f5 = 1.0f;
            }
        } else {
            f4 = 0.0f;
            f5 = 1.0f;
        }
        this.a(f2, 0.0f, f4, f3, 1.0f, f5);
    }

    public final boolean c(afh afh2) {
        return afh2.o() || afh2 == this || afh2 == afi.w || afh2 == afi.cG || afh2 == afi.cH || afh2 instanceof akd;
    }

    @Override
    protected boolean I() {
        return true;
    }

    @Override
    public adf m() {
        return aaR.apS() ? adf.d : adf.c;
    }

    @Override
    public int c(alz alz2) {
        return 0;
    }

    @Override
    protected ama e() {
        return new ama(this, new amo[]{b, N, P, O});
    }
}

