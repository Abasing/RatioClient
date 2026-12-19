/*
 * Decompiled with CFR 0.152.
 */
public class adl {
    private static int[] a = new int[65536];

    public static void a(int[] nArray) {
        a = nArray;
    }

    public static int a(double d2, double d3) {
        int n2 = (int)((1.0 - (d3 *= d2)) * 255.0);
        cfr_renamed_1 = (int)((1.0 - d2) * 255.0);
        cfr_renamed_1 = n2 << 8 | cfr_renamed_1;
        if (cfr_renamed_1 > a.length) {
            return -65281;
        }
        return a[cfr_renamed_1];
    }
}

