/*
 * Decompiled with CFR 0.152.
 */
public class arq
extends ase {
    public arq(long l2, ase ase2) {
        super(l2);
        this.a = ase2;
    }

    @Override
    public int[] a(int n2, int n3, int n4, int n5) {
        int[] nArray;
        cfr_renamed_1 = n2 - 1;
        cfr_renamed_1 = n3 - 1;
        cfr_renamed_1 = n4 + 2;
        cfr_renamed_1 = n5 + 2;
        int[] nArray2 = this.a.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 - 1) * (n4 + 2)];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + 1 + (i2 + 1) * (n4 + 2)];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 - 1 + (i2 + 1) * (n4 + 2)];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1 + 1) * (n4 + 2)];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1) * cfr_renamed_1];
                cfr_renamed_1 = 0;
                if (cfr_renamed_1 == 0) {
                    ++cfr_renamed_1;
                }
                if (cfr_renamed_1 == 0) {
                    ++cfr_renamed_1;
                }
                if (cfr_renamed_1 == 0) {
                    ++cfr_renamed_1;
                }
                if (cfr_renamed_1 == 0) {
                    ++cfr_renamed_1;
                }
                nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1 == 0 && cfr_renamed_1 > 3 ? ady.N.az : cfr_renamed_1;
            }
        }
        return nArray;
    }
}

