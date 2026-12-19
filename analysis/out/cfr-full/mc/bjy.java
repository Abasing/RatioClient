/*
 * Decompiled with CFR 0.152.
 */
public class bjy
extends bjo<wb> {
    private static final jy a = new jy("textures/entity/slime/slime.png");

    public bjy(biu biu2, bbo bbo2, float f2) {
        super(biu2, bbo2, f2);
        this.a(new bld(this));
    }

    @Override
    public void a(wb wb2, double d2, double d3, double d4, float f2, float f3) {
        this.c = 0.25f * (float)wb2.cm();
        super.a(wb2, d2, d3, d4, f2, f3);
    }

    @Override
    protected void a(wb wb2, float f2) {
        cfr_renamed_1 = wb2.cm();
        cfr_renamed_1 = (wb2.c + (wb2.b - wb2.c) * f2) / (cfr_renamed_1 * 0.5f + 1.0f);
        cfr_renamed_1 = 1.0f / (cfr_renamed_1 + 1.0f);
        bfl.a(cfr_renamed_1 * cfr_renamed_1, 1.0f / cfr_renamed_1 * cfr_renamed_1, cfr_renamed_1 * cfr_renamed_1);
    }

    @Override
    protected jy a(wb wb2) {
        return a;
    }
}

