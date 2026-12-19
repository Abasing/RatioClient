/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Random;
import net.badlion.a.aOk;
import net.badlion.a.db;

public class amo {
    private static final double bxq = 1.0;
    private static final double bxr = 0.02;
    private static final Random aqc = new Random();

    public static void a(int[] nArray, int[] nArray2, double[] dArray, aOk aOk2) {
        double d2 = Math.sqrt(Math.pow(nArray[0] - nArray2[0], 2.0) + Math.pow(nArray[1] - nArray2[1], 2.0) + Math.pow(nArray[2] - nArray2[2], 2.0));
        int n2 = (int)Math.ceil(d2 * 1.0);
        double d3 = (double)(nArray2[0] - nArray[0]) / d2 * 0.02;
        double d4 = (double)(nArray2[1] - nArray[1]) / d2 * 0.02;
        double d5 = (double)(nArray2[2] - nArray[2]) / d2 * 0.02;
        for (int i2 = 0; i2 < n2; ++i2) {
            double d6 = (double)i2 + aqc.nextDouble();
            double d7 = d6 / (double)n2;
            double d8 = (double)nArray[0] * (1.0 - d7) + (double)nArray2[0] * d7 + dArray[0];
            double d9 = (double)nArray[1] * (1.0 - d7) + (double)nArray2[1] * d7 + dArray[1];
            double d10 = (double)nArray[2] * (1.0 - d7) + (double)nArray2[2] * d7 + dArray[2];
            amo.a(d8, d9, d10, d3, d4, d5, aOk2);
        }
    }

    private static void a(double d2, double d3, double d4, double d5, double d6, double d7, aOk aOk2) {
        db.minecraft.kA().a(aOk2, d2, d3, d4, d5, d6, d7, true);
    }
}

