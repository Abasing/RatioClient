/*
 * Decompiled with CFR 0.152.
 */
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

    public void a(alz cfr_renamed_19, cj cj2, bmi bmi2, adq adq2) {
        afh afh2 = cfr_renamed_19.c();
        int cfr_renamed_0 = afh2.b();
        if (cfr_renamed_0 != 3) {
            return;
        }
        alz cfr_renamed_19 = afh2.a(cfr_renamed_19, adq2, cj2);
        boq boq2 = this.a.b(cfr_renamed_19);
        cfr_renamed_1 = new bow.a(boq2, bmi2).b();
        this.c.a(adq2, cfr_renamed_1, cfr_renamed_19, cj2, bfx.a().c());
    }

    public boolean a(alz alz2, cj cj2, adq adq22, bfd bfd2) {
        try {
            int n2 = alz2.c().b();
            if (n2 == -1) {
                return false;
            }
            switch (n2) {
                case 3: {
                    boq boq2 = this.a(alz2, adq22, cj2);
                    return this.c.a(adq22, boq2, alz2, cj2, bfd2);
                }
                case 2: {
                    return false;
                }
                case 1: {
                    adq adq22;
                    return this.e.a(adq22, alz2, cj2, bfd2);
                }
            }
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Tesselating block in world");
            c cfr_renamed_0 = b2.a("Block being tesselated");
            c.a(cfr_renamed_0, cj2, alz2.c(), alz2.c().c(alz2));
            throw new e(b2);
        }
        return false;
    }

    public bgf b() {
        return this.c;
    }

    private boq a(alz alz2, cj cj2) {
        boq boq2 = this.a.b(alz2);
        if (cj2 != null && this.b.v && boq2 instanceof box) {
            boq2 = ((box)boq2).a(ns.a(cj2));
        }
        return boq2;
    }

    public boq a(alz alz22, adq adq2, cj cj2) {
        alz alz22;
        afh afh2 = alz22.c();
        if (adq2.G() != adr.g) {
            try {
                alz22 = afh2.a(alz22, adq2, cj2);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        boq cfr_renamed_0 = this.a.b(alz22);
        if (cj2 != null && this.b.v && cfr_renamed_0 instanceof box) {
            cfr_renamed_0 = ((box)cfr_renamed_0).a(ns.a(cj2));
        }
        return cfr_renamed_0;
    }

    public void a(alz alz22, float f2) {
        int n2 = alz22.c().b();
        if (n2 == -1) {
            return;
        }
        switch (n2) {
            case 3: {
                boq boq2 = this.a(alz22, null);
                this.c.a(boq2, alz22, f2, true);
                break;
            }
            case 2: {
                alz alz22;
                this.d.a(alz22.c(), f2);
                break;
            }
        }
    }

    public boolean a(afh afh2, int n2) {
        if (afh2 == null) {
            return false;
        }
        cfr_renamed_1 = afh2.b();
        if (cfr_renamed_1 == 3) {
            return false;
        }
        return cfr_renamed_1 == 2;
    }

    @Override
    public void a(bni bni2) {
        this.e.a();
    }
}

