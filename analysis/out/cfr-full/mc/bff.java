/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class bff
extends adv {
    private static final alz f = afi.a.Q();
    private final cj g;
    private int[] h;
    private alz[] i;

    public bff(adm adm2, cj cj2, cj cj3, int n2) {
        super(adm2, cj2, cj3, n2);
        this.g = cj2.b(new df(n2, n2, n2));
        cfr_renamed_1 = 8000;
        this.h = new int[8000];
        Arrays.fill(this.h, -1);
        this.i = new alz[8000];
    }

    @Override
    public akw s(cj cj2) {
        int n2 = (cj2.n() >> 4) - this.a;
        cfr_renamed_1 = (cj2.p() >> 4) - this.b;
        return this.c[n2][cfr_renamed_1].a(cj2, amy.a.b);
    }

    @Override
    public int b(cj cj2, int n2) {
        cfr_renamed_1 = this.e(cj2);
        cfr_renamed_1 = this.h[cfr_renamed_1];
        if (cfr_renamed_1 == -1) {
            this.h[cfr_renamed_1] = cfr_renamed_1 = super.b(cj2, n2);
        }
        return cfr_renamed_1;
    }

    @Override
    public alz p(cj cj2) {
        int n2 = this.e(cj2);
        alz cfr_renamed_0 = this.i[n2];
        if (cfr_renamed_0 == null) {
            this.i[n2] = cfr_renamed_0 = this.c(cj2);
        }
        return cfr_renamed_0;
    }

    private alz c(cj cj2) {
        if (cj2.o() >= 0 && cj2.o() < 256) {
            int n2 = (cj2.n() >> 4) - this.a;
            cfr_renamed_1 = (cj2.p() >> 4) - this.b;
            return this.c[n2][cfr_renamed_1].g(cj2);
        }
        return f;
    }

    private int e(cj cj2) {
        int n2 = cj2.n() - this.g.n();
        cfr_renamed_1 = cj2.o() - this.g.o();
        cfr_renamed_1 = cj2.p() - this.g.p();
        return n2 * 400 + cfr_renamed_1 * 20 + cfr_renamed_1;
    }
}

