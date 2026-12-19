/*
 * Decompiled with CFR 0.152.
 */
public class bhf
extends bhd<ale> {
    private static final jy c = new jy("textures/entity/enchanting_table_book.png");
    private bay d = new bay();

    @Override
    public void a(ale ale2, double d2, double d3, double d4, float f2, int n2) {
        bfl.E();
        bfl.b((float)d2 + 0.5f, (float)d3 + 0.75f, (float)d4 + 0.5f);
        float f3 = (float)ale2.a + f2;
        bfl.b(0.0f, 0.1f + ns.a(f3 * 0.1f) * 0.01f, 0.0f);
        for (cfr_renamed_1 = ale2.l - ale2.m; cfr_renamed_1 >= (float)Math.PI; cfr_renamed_1 -= (float)Math.PI * 2) {
        }
        while (cfr_renamed_1 < (float)(-Math.PI)) {
            cfr_renamed_1 += (float)Math.PI * 2;
        }
        cfr_renamed_1 = ale2.m + cfr_renamed_1 * f2;
        bfl.b(-cfr_renamed_1 * 180.0f / (float)Math.PI, 0.0f, 1.0f, 0.0f);
        bfl.b(80.0f, 0.0f, 0.0f, 1.0f);
        this.a(c);
        cfr_renamed_1 = ale2.g + (ale2.f - ale2.g) * f2 + 0.25f;
        cfr_renamed_1 = ale2.g + (ale2.f - ale2.g) * f2 + 0.75f;
        cfr_renamed_1 = (cfr_renamed_1 - (float)ns.b((double)cfr_renamed_1)) * 1.6f - 0.3f;
        cfr_renamed_1 = (cfr_renamed_1 - (float)ns.b((double)cfr_renamed_1)) * 1.6f - 0.3f;
        if (cfr_renamed_1 < 0.0f) {
            cfr_renamed_1 = 0.0f;
        }
        if (cfr_renamed_1 < 0.0f) {
            cfr_renamed_1 = 0.0f;
        }
        if (cfr_renamed_1 > 1.0f) {
            cfr_renamed_1 = 1.0f;
        }
        if (cfr_renamed_1 > 1.0f) {
            cfr_renamed_1 = 1.0f;
        }
        cfr_renamed_1 = ale2.k + (ale2.j - ale2.k) * f2;
        bfl.o();
        this.d.a(null, f3, cfr_renamed_1, cfr_renamed_1, cfr_renamed_1, 0.0f, 0.0625f);
        bfl.F();
    }
}

