/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class oi {
    private static final Random a = new Random();

    public static void a(adm adm2, cj cj2, og og2) {
        oi.a(adm2, (double)cj2.n(), (double)cj2.o(), (double)cj2.p(), og2);
    }

    public static void a(adm adm2, pk pk2, og og2) {
        oi.a(adm2, pk2.s, pk2.t, pk2.u, og2);
    }

    private static void a(adm adm2, double d2, double d3, double d4, og og2) {
        for (int i2 = 0; i2 < og2.o_(); ++i2) {
            zx zx2 = og2.a(i2);
            if (zx2 == null) continue;
            oi.a(adm2, d2, d3, d4, zx2);
        }
    }

    private static void a(adm adm2, double d2, double d3, double d4, zx zx2) {
        float f2 = a.nextFloat() * 0.8f + 0.1f;
        cfr_renamed_1 = a.nextFloat() * 0.8f + 0.1f;
        cfr_renamed_1 = a.nextFloat() * 0.8f + 0.1f;
        while (zx2.b > 0) {
            int n2 = a.nextInt(21) + 10;
            if (n2 > zx2.b) {
                n2 = zx2.b;
            }
            zx2.b -= n2;
            uz cfr_renamed_0 = new uz(adm2, d2 + (double)f2, d3 + (double)cfr_renamed_1, d4 + (double)cfr_renamed_1, new zx(zx2.b(), n2, zx2.i()));
            if (zx2.n()) {
                cfr_renamed_0.l().d((dn)zx2.o().b());
            }
            float cfr_renamed_2 = 0.05f;
            cfr_renamed_0.v = a.nextGaussian() * (double)cfr_renamed_2;
            cfr_renamed_0.w = a.nextGaussian() * (double)cfr_renamed_2 + (double)0.2f;
            cfr_renamed_0.x = a.nextGaussian() * (double)cfr_renamed_2;
            adm2.d(cfr_renamed_0);
        }
    }
}

