/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class tc {
    private static aui a = new aui(0.0, 0.0, 0.0);

    public static aui a(py py2, int n2, int n3) {
        return tc.c(py2, n2, n3, null);
    }

    public static aui a(py py2, int n2, int n3, aui aui2) {
        a = aui2.a(py2.s, py2.t, py2.u);
        return tc.c(py2, n2, n3, a);
    }

    public static aui b(py py2, int n2, int n3, aui aui2) {
        a = new aui(py2.s, py2.t, py2.u).d(aui2);
        return tc.c(py2, n2, n3, a);
    }

    private static aui c(py py2, int n2, int n3, aui aui2) {
        Random random = py2.bc();
        boolean cfr_renamed_0 = false;
        int cfr_renamed_2 = 0;
        int cfr_renamed_4 = 0;
        int cfr_renamed_5 = 0;
        float cfr_renamed_6 = -99999.0f;
        boolean cfr_renamed_7 = py2.ck() ? (cfr_renamed_1 = py2.ch().c(ns.c(py2.s), ns.c(py2.t), ns.c(py2.u)) + 4.0) < (cfr_renamed_1 = (double)(py2.ci() + (float)n2)) * cfr_renamed_1 : false;
        for (int i2 = 0; i2 < 10; ++i2) {
            int cfr_renamed_9;
            int cfr_renamed_8;
            cfr_renamed_8 = random.nextInt(2 * n2 + 1) - n2;
            cfr_renamed_1 = random.nextInt(2 * n3 + 1) - n3;
            cfr_renamed_9 = random.nextInt(2 * n2 + 1) - n2;
            if (aui2 != null && (double)cfr_renamed_8 * aui2.a + (double)cfr_renamed_9 * aui2.c < 0.0) continue;
            if (py2.ck() && n2 > 1) {
                cj cj2 = py2.ch();
                cfr_renamed_8 = py2.s > (double)cj2.n() ? (cfr_renamed_8 -= random.nextInt(n2 / 2)) : (cfr_renamed_8 += random.nextInt(n2 / 2));
                cfr_renamed_9 = py2.u > (double)cj2.p() ? (cfr_renamed_9 -= random.nextInt(n2 / 2)) : (cfr_renamed_9 += random.nextInt(n2 / 2));
            }
            cj2 = new cj(cfr_renamed_8 += ns.c(py2.s), cfr_renamed_1 += ns.c(py2.t), cfr_renamed_9 += ns.c(py2.u));
            if (cfr_renamed_7 && !py2.e(cj2) || !((cfr_renamed_1 = py2.a(cj2)) > cfr_renamed_6)) continue;
            cfr_renamed_6 = cfr_renamed_1;
            cfr_renamed_2 = cfr_renamed_8;
            cfr_renamed_4 = cfr_renamed_1;
            cfr_renamed_5 = cfr_renamed_9;
            cfr_renamed_0 = true;
        }
        if (cfr_renamed_0) {
            return new aui(cfr_renamed_2, cfr_renamed_4, cfr_renamed_5);
        }
        return null;
    }
}

