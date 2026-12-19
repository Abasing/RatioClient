/*
 * Decompiled with CFR 0.152.
 */
public class arr
extends ase {
    private final a c;

    public arr(long l2, ase ase2, a a2) {
        super(l2);
        this.a = ase2;
        this.c = a2;
    }

    @Override
    public int[] a(int n2, int n3, int n4, int n5) {
        switch (this.c) {
            default: {
                return this.c(n2, n3, n4, n5);
            }
            case b: {
                return this.d(n2, n3, n4, n5);
            }
            case c: 
        }
        return this.e(n2, n3, n4, n5);
    }

    private int[] c(int n2, int n3, int n4, int n5) {
        int[] nArray;
        cfr_renamed_1 = n2 - 1;
        cfr_renamed_1 = n3 - 1;
        cfr_renamed_1 = 1 + n4 + 1;
        cfr_renamed_1 = 1 + n5 + 1;
        int[] nArray2 = this.a.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                int n6;
                this.a((long)(cfr_renamed_1 + n2), (long)(i2 + n3));
                n6 = nArray2[cfr_renamed_1 + 1 + (i2 + 1) * cfr_renamed_1];
                if (n6 == 1) {
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 - 1) * cfr_renamed_1];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + 1 + (i2 + 1) * cfr_renamed_1];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 - 1 + (i2 + 1) * cfr_renamed_1];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 + 1) * cfr_renamed_1];
                    boolean bl2 = cfr_renamed_1 == 3 || cfr_renamed_1 == 3 || cfr_renamed_1 == 3 || cfr_renamed_1 == 3;
                    boolean bl3 = cfr_renamed_1 = cfr_renamed_1 == 4 || cfr_renamed_1 == 4 || cfr_renamed_1 == 4 || cfr_renamed_1 == 4;
                    if (bl2 || cfr_renamed_1) {
                        n6 = 2;
                    }
                }
                nArray[cfr_renamed_1 + i2 * n4] = n6;
            }
        }
        return nArray;
    }

    private int[] d(int n2, int n3, int n4, int n5) {
        int[] nArray;
        cfr_renamed_1 = n2 - 1;
        cfr_renamed_1 = n3 - 1;
        cfr_renamed_1 = 1 + n4 + 1;
        cfr_renamed_1 = 1 + n5 + 1;
        int[] nArray2 = this.a.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                int n6;
                n6 = nArray2[cfr_renamed_1 + 1 + (i2 + 1) * cfr_renamed_1];
                if (n6 == 4) {
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 - 1) * cfr_renamed_1];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + 1 + (i2 + 1) * cfr_renamed_1];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 - 1 + (i2 + 1) * cfr_renamed_1];
                    cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 + 1) * cfr_renamed_1];
                    boolean bl2 = cfr_renamed_1 == 2 || cfr_renamed_1 == 2 || cfr_renamed_1 == 2 || cfr_renamed_1 == 2;
                    boolean bl3 = cfr_renamed_1 = cfr_renamed_1 == 1 || cfr_renamed_1 == 1 || cfr_renamed_1 == 1 || cfr_renamed_1 == 1;
                    if (cfr_renamed_1 || bl2) {
                        n6 = 3;
                    }
                }
                nArray[cfr_renamed_1 + i2 * n4] = n6;
            }
        }
        return nArray;
    }

    private int[] e(int n2, int n3, int n4, int n5) {
        int[] nArray;
        int[] nArray2 = this.a.a(n2, n3, n4, n5);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                this.a((long)(cfr_renamed_1 + n2), (long)(i2 + n3));
                cfr_renamed_1 = nArray2[cfr_renamed_1 + i2 * n4];
                if (cfr_renamed_1 != 0 && this.a(13) == 0) {
                    cfr_renamed_1 |= 1 + this.a(15) << 8 & 0xF00;
                }
                nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
            }
        }
        return nArray;
    }

    public static enum a {
        a,
        b,
        c;

    }
}

