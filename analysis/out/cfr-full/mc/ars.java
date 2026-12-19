/*
 * Decompiled with CFR 0.152.
 */
public class ars
extends ase {
    public ars(long l2, ase ase2) {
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
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 0 + (i2 + 0) * cfr_renamed_1];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 2 + (i2 + 0) * cfr_renamed_1];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 0 + (i2 + 2) * cfr_renamed_1];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 2 + (i2 + 2) * cfr_renamed_1];
                cfr_renamed_1 = nArray2[cfr_renamed_1 + 1 + (i2 + 1) * cfr_renamed_1];
                this.a((long)(cfr_renamed_1 + n2), (long)(i2 + n3));
                if (cfr_renamed_1 == 0 && (cfr_renamed_1 != 0 || cfr_renamed_1 != 0 || cfr_renamed_1 != 0 || cfr_renamed_1 != 0)) {
                    cfr_renamed_1 = 1;
                    cfr_renamed_1 = 1;
                    if (cfr_renamed_1 != 0 && this.a(cfr_renamed_1++) == 0) {
                        cfr_renamed_1 = cfr_renamed_1;
                    }
                    if (cfr_renamed_1 != 0 && this.a(cfr_renamed_1++) == 0) {
                        cfr_renamed_1 = cfr_renamed_1;
                    }
                    if (cfr_renamed_1 != 0 && this.a(cfr_renamed_1++) == 0) {
                        cfr_renamed_1 = cfr_renamed_1;
                    }
                    if (cfr_renamed_1 != 0 && this.a(cfr_renamed_1++) == 0) {
                        cfr_renamed_1 = cfr_renamed_1;
                    }
                    if (this.a(3) == 0) {
                        nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                        continue;
                    }
                    if (cfr_renamed_1 == 4) {
                        nArray[cfr_renamed_1 + i2 * n4] = 4;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = 0;
                    continue;
                }
                if (cfr_renamed_1 > 0 && (cfr_renamed_1 == 0 || cfr_renamed_1 == 0 || cfr_renamed_1 == 0 || cfr_renamed_1 == 0)) {
                    if (this.a(5) == 0) {
                        if (cfr_renamed_1 == 4) {
                            nArray[cfr_renamed_1 + i2 * n4] = 4;
                            continue;
                        }
                        nArray[cfr_renamed_1 + i2 * n4] = 0;
                        continue;
                    }
                    nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
                    continue;
                }
                nArray[cfr_renamed_1 + i2 * n4] = cfr_renamed_1;
            }
        }
        return nArray;
    }
}

