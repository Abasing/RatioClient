/*
 * Decompiled with CFR 0.152.
 */
public class asq
extends ase {
    public asq(long l2, ase ase2) {
        super(l2);
        this.a = ase2;
    }

    @Override
    public int[] a(int n2, int n3, int n42, int n5) {
        int n42;
        cfr_renamed_1 = (n2 -= 2) >> 2;
        cfr_renamed_1 = (n3 -= 2) >> 2;
        cfr_renamed_1 = (n42 >> 2) + 2;
        cfr_renamed_1 = (n5 >> 2) + 2;
        int[] nArray = this.a.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
        int cfr_renamed_0 = cfr_renamed_1 - 1 << 2;
        int cfr_renamed_2 = cfr_renamed_1 - 1 << 2;
        cfr_renamed_1 = asc.a(cfr_renamed_0 * cfr_renamed_2);
        for (int i2 = 0; i2 < cfr_renamed_1 - 1; ++i2) {
            n6 = nArray[cfr_renamed_1 + 0 + (i2 + 0) * cfr_renamed_1];
            cfr_renamed_1 = nArray[cfr_renamed_1 + 0 + (i2 + 1) * cfr_renamed_1];
            for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1 - 1; ++cfr_renamed_1) {
                double d2 = 3.6;
                this.a((long)(cfr_renamed_1 + cfr_renamed_1 << 2), (long)(i2 + cfr_renamed_1 << 2));
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6;
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6;
                this.a((long)(cfr_renamed_1 + cfr_renamed_1 + 1 << 2), (long)(i2 + cfr_renamed_1 << 2));
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6;
                this.a((long)(cfr_renamed_1 + cfr_renamed_1 << 2), (long)(i2 + cfr_renamed_1 + 1 << 2));
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6;
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                this.a((long)(cfr_renamed_1 + cfr_renamed_1 + 1 << 2), (long)(i2 + cfr_renamed_1 + 1 << 2));
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                cfr_renamed_1 = ((double)this.a(1024) / 1024.0 - 0.5) * 3.6 + 4.0;
                int cfr_renamed_4 = nArray[cfr_renamed_1 + 1 + (i2 + 0) * cfr_renamed_1] & 0xFF;
                int cfr_renamed_5 = nArray[cfr_renamed_1 + 1 + (i2 + 1) * cfr_renamed_1] & 0xFF;
                for (int i3 = 0; i3 < 4; ++i3) {
                    cfr_renamed_1 = ((i2 << 2) + i3) * cfr_renamed_0 + (cfr_renamed_1 << 2);
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
                        double d3 = ((double)i3 - cfr_renamed_1) * ((double)i3 - cfr_renamed_1) + ((double)cfr_renamed_1 - cfr_renamed_1) * ((double)cfr_renamed_1 - cfr_renamed_1);
                        cfr_renamed_1 = ((double)i3 - cfr_renamed_1) * ((double)i3 - cfr_renamed_1) + ((double)cfr_renamed_1 - cfr_renamed_1) * ((double)cfr_renamed_1 - cfr_renamed_1);
                        cfr_renamed_1 = ((double)i3 - cfr_renamed_1) * ((double)i3 - cfr_renamed_1) + ((double)cfr_renamed_1 - cfr_renamed_1) * ((double)cfr_renamed_1 - cfr_renamed_1);
                        cfr_renamed_1 = ((double)i3 - cfr_renamed_1) * ((double)i3 - cfr_renamed_1) + ((double)cfr_renamed_1 - cfr_renamed_1) * ((double)cfr_renamed_1 - cfr_renamed_1);
                        cfr_renamed_1[cfr_renamed_1++] = d3 < cfr_renamed_1 && d3 < cfr_renamed_1 && d3 < cfr_renamed_1 ? n6 : (cfr_renamed_1 < d3 && cfr_renamed_1 < cfr_renamed_1 && cfr_renamed_1 < cfr_renamed_1 ? cfr_renamed_4 : (cfr_renamed_1 < d3 && cfr_renamed_1 < cfr_renamed_1 && cfr_renamed_1 < cfr_renamed_1 ? cfr_renamed_1 : cfr_renamed_5));
                    }
                }
                int n6 = cfr_renamed_4;
                cfr_renamed_1 = cfr_renamed_5;
            }
        }
        int[] cfr_renamed_6 = asc.a(n42 * n5);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n5; ++cfr_renamed_1) {
            System.arraycopy(cfr_renamed_1, (cfr_renamed_1 + (n3 & 3)) * cfr_renamed_0 + (n2 & 3), cfr_renamed_6, cfr_renamed_1 * n42, n42);
        }
        return cfr_renamed_6;
    }
}

