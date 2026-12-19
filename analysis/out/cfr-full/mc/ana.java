/*
 * Decompiled with CFR 0.152.
 */
public class ana {
    public final byte[] a;
    private final int b;
    private final int c;

    public ana(byte[] byArray, int n2) {
        this.a = byArray;
        this.b = n2;
        this.c = n2 + 4;
    }

    public int a(int n2, int n3, int n4) {
        cfr_renamed_1 = n2 << this.c | n4 << this.b | n3;
        cfr_renamed_1 = cfr_renamed_1 >> 1;
        cfr_renamed_1 = cfr_renamed_1 & 1;
        if (cfr_renamed_1 == 0) {
            return this.a[cfr_renamed_1] & 0xF;
        }
        return this.a[cfr_renamed_1] >> 4 & 0xF;
    }
}

