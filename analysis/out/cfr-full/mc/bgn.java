/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class bgn
extends bgg {
    private final bmi d;

    public bgn(bgg bgg2, bmi bmi2) {
        super(Arrays.copyOf(bgg2.a(), bgg2.a().length), bgg2.b, bgo.a(bgg2.a()));
        this.d = bmi2;
        this.e();
    }

    private void e() {
        for (int i2 = 0; i2 < 4; ++i2) {
            this.a(i2);
        }
    }

    private void a(int n2) {
        cfr_renamed_1 = 7 * n2;
        float f2 = Float.intBitsToFloat(this.a[cfr_renamed_1]);
        cfr_renamed_1 = Float.intBitsToFloat(this.a[cfr_renamed_1 + 1]);
        cfr_renamed_1 = Float.intBitsToFloat(this.a[cfr_renamed_1 + 2]);
        cfr_renamed_1 = 0.0f;
        cfr_renamed_1 = 0.0f;
        switch (this.c) {
            case a: {
                cfr_renamed_1 = f2 * 16.0f;
                cfr_renamed_1 = (1.0f - cfr_renamed_1) * 16.0f;
                break;
            }
            case b: {
                cfr_renamed_1 = f2 * 16.0f;
                cfr_renamed_1 = cfr_renamed_1 * 16.0f;
                break;
            }
            case c: {
                cfr_renamed_1 = (1.0f - f2) * 16.0f;
                cfr_renamed_1 = (1.0f - cfr_renamed_1) * 16.0f;
                break;
            }
            case d: {
                cfr_renamed_1 = f2 * 16.0f;
                cfr_renamed_1 = (1.0f - cfr_renamed_1) * 16.0f;
                break;
            }
            case e: {
                cfr_renamed_1 = cfr_renamed_1 * 16.0f;
                cfr_renamed_1 = (1.0f - cfr_renamed_1) * 16.0f;
                break;
            }
            case f: {
                cfr_renamed_1 = (1.0f - cfr_renamed_1) * 16.0f;
                cfr_renamed_1 = (1.0f - cfr_renamed_1) * 16.0f;
            }
        }
        this.a[cfr_renamed_1 + 4] = Float.floatToRawIntBits(this.d.a(cfr_renamed_1));
        this.a[cfr_renamed_1 + 4 + 1] = Float.floatToRawIntBits(this.d.b(cfr_renamed_1));
    }
}

