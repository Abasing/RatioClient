/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adq
 *  adr
 *  alz
 *  bgb
 *  bgc
 *  bnj
 *  boq
 *  bow$a
 *  box
 *  c
 *  cj
 *  df
 *  e
 *  ns
 */
import net.badlion.a.R;
import net.badlion.a.abq;

public class bgd
implements bnj {
    private bgc a;
    private final avh b;
    private final bgf c = new bgf();
    private final bgb d = new bgb();
    private final bge e = new bge();

    public bgd(bgc bgc2, avh avh2) {
        this.a = bgc2;
        this.b = avh2;
    }

    public bgc a() {
        return this.a;
    }

    public void a(alz alz2, cj cj2, bmi bmi2, adq adq2) {
        afh afh2 = alz2.c();
        int n2 = afh2.b();
        if (n2 == 3) {
            alz2 = afh2.a(alz2, adq2, cj2);
            boq boq2 = this.a.b(alz2);
            boq boq3 = new bow.a(boq2, bmi2).b();
            this.c.a(adq2, boq3, alz2, cj2, bfx.a().c());
        }
    }

    public boolean a(alz alz2, cj cj2, adq adq2, bfd bfd2) {
        try {
            if (alz2.c() instanceof afb && abq.arA().ary()) {
                if (abq.aUS == null) {
                    abq.aUS = R.bakeModel(ave.A().T().a("pt_barrier_outline"));
                }
                return this.c.a(adq2, (boq)abq.aUS, alz2, cj2, bfd2);
            }
            int n2 = alz2.c().b();
            if (n2 == -1) {
                return false;
            }
            switch (n2) {
                case 1: {
                    return this.e.a(adq2, alz2, cj2, bfd2);
                }
                case 2: {
                    return false;
                }
                case 3: {
                    boq boq2 = this.a(alz2, adq2, cj2);
                    return this.c.a(adq2, boq2, alz2, cj2, bfd2);
                }
            }
            return false;
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Tesselating block in world");
            c c2 = b2.a("Block being tesselated");
            c.a((c)c2, (cj)cj2, (afh)alz2.c(), (int)alz2.c().c(alz2));
            throw new e(b2);
        }
    }

    public bgf b() {
        return this.c;
    }

    private boq a(alz alz2, cj cj2) {
        boq boq2 = this.a.b(alz2);
        if (cj2 != null && this.b.v && boq2 instanceof box) {
            boq2 = ((box)boq2).a(ns.a((df)cj2));
        }
        return boq2;
    }

    public boq a(alz alz2, adq adq2, cj cj2) {
        afh afh2 = alz2.c();
        if (adq2.G() != adr.g) {
            try {
                alz2 = afh2.a(alz2, adq2, cj2);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        boq boq2 = this.a.b(alz2);
        if (cj2 != null && this.b.v && boq2 instanceof box) {
            boq2 = ((box)boq2).a(ns.a((df)cj2));
        }
        return boq2;
    }

    public void a(alz alz2, float f2) {
        int n2 = alz2.c().b();
        if (n2 != -1) {
            switch (n2) {
                default: {
                    break;
                }
                case 2: {
                    this.d.a(alz2.c(), f2);
                    break;
                }
                case 3: {
                    boq boq2 = this.a(alz2, null);
                    this.c.a(boq2, alz2, f2, true);
                }
            }
        }
    }

    public boolean a(afh afh2, int n2) {
        if (afh2 == null) {
            return false;
        }
        int n3 = afh2.b();
        return n3 == 3 ? false : n3 == 2;
    }

    public void a(bni bni2) {
        this.e.a();
    }
}

