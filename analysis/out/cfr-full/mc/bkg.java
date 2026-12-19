/*
 * Decompiled with CFR 0.152.
 */
public class bkg
extends bjo<ty> {
    private static final jy a = new jy("textures/entity/iron_golem.png");

    public bkg(biu biu2) {
        super(biu2, new bch(), 0.5f);
        this.a(new blh(this));
    }

    @Override
    protected jy a(ty ty2) {
        return a;
    }

    @Override
    protected void a(ty ty2, float f2, float f3, float f4) {
        super.a(ty2, f2, f3, f4);
        if ((double)ty2.aB < 0.01) {
            return;
        }
        cfr_renamed_1 = 13.0f;
        cfr_renamed_1 = ty2.aC - ty2.aB * (1.0f - f4) + 6.0f;
        cfr_renamed_1 = (Math.abs(cfr_renamed_1 % cfr_renamed_1 - cfr_renamed_1 * 0.5f) - cfr_renamed_1 * 0.25f) / (cfr_renamed_1 * 0.25f);
        bfl.b(6.5f * cfr_renamed_1, 0.0f, 0.0f, 1.0f);
    }
}

