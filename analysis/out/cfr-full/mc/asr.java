/*
 * Decompiled with CFR 0.152.
 */
public class asr
extends ase {
    public asr(long l2, ase ase2) {
        super(l2);
        this.a = ase2;
    }

    @Override
    public int[] a(int n2, int n3, int n42, int n5) {
        int n42;
        cfr_renamed_1 = n2 >> 1;
        cfr_renamed_1 = n3 >> 1;
        cfr_renamed_1 = (n42 >> 1) + 2;
        cfr_renamed_1 = (n5 >> 1) + 2;
        int[] nArray = this.a.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        int cfr_renamed_0 = cfr_renamed_1 - 1 << 1;
        int cfr_renamed_2 = cfr_renamed_1 - 1 << 1;
        cfr_renamed_1 = asc.a(cfr_renamed_0 * cfr_renamed_2);
        for (int i2 = 0; i2 < cfr_renamed_1 - 1; ++i2) {
            cfr_renamed_1 = (i2 << 1) * cfr_renamed_0;
            cfr_renamed_1 = nArray[cfr_renamed_1 + 0 + (i2 + 0) * cfr_renamed_1];
            cfr_renamed_1 = nArray[cfr_renamed_1 + 0 + (i2 + 1) * cfr_renamed_1];
            for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1 - 1; ++cfr_renamed_1) {
                this.a((long)(cfr_renamed_1 + cfr_renamed_1 << 1), (long)(i2 + cfr_renamed_1 << 1));
                cfr_renamed_1 = nArray[cfr_renamed_1 + 1 + (i2 + 0) * cfr_renamed_1];
                cfr_renamed_1 = nArray[cfr_renamed_1 + 1 + (i2 + 1) * cfr_renamed_1];
                cfr_renamed_1[cfr_renamed_1] = cfr_renamed_1;
                cfr_renamed_1[cfr_renamed_1++ + cfr_renamed_0] = this.a(cfr_renamed_1, cfr_renamed_1);
                cfr_renamed_1[cfr_renamed_1] = this.a(cfr_renamed_1, cfr_renamed_1);
                cfr_renamed_1[cfr_renamed_1++ + cfr_renamed_0] = this.b(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
                cfr_renamed_1 = cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_1;
            }
        }
        int[] cfr_renamed_4 = asc.a(n42 * n5);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n5; ++cfr_renamed_1) {
            System.arraycopy(cfr_renamed_1, (cfr_renamed_1 + (n3 & 1)) * cfr_renamed_0 + (n2 & 1), cfr_renamed_4, cfr_renamed_1 * n42, n42);
        }
        return cfr_renamed_4;
    }

    public static ase b(long l2, ase ase2, int n2) {
        ase ase3 = ase2;
        for (int i2 = 0; i2 < n2; ++i2) {
            ase3 = new asr(l2 + (long)i2, ase3);
        }
        return ase3;
    }
}

