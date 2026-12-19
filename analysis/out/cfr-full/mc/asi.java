/*
 * Decompiled with CFR 0.152.
 */
public class asi
extends ase {
    public asi(long l2, ase ase2) {
        super(l2);
        this.a = ase2;
    }

    @Override
    public int[] a(int n2, int n3, int n4, int n5) {
        int[] nArray;
        int[] nArray2 = this.a.a(n2, n3, n4, n5);
        nArray = asc.a(n4 * n5);
        for (int i2 = 0; i2 < n5; ++i2) {
            for (cfr_renamed_1 = 0; cfr_renamed_1 < n4; ++cfr_renamed_1) {
                this.a((long)(cfr_renamed_1 + n2), (long)(i2 + n3));
                nArray[cfr_renamed_1 + i2 * n4] = nArray2[cfr_renamed_1 + i2 * n4] > 0 ? this.a(299999) + 2 : 0;
            }
        }
        return nArray;
    }
}

