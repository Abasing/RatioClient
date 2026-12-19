/*
 * Decompiled with CFR 0.152.
 */
public class bio
extends bjo<vn> {
    private static final jy a = new jy("textures/entity/creeper/creeper.png");

    public bio(biu biu2) {
        super(biu2, new bbc(), 0.5f);
        this.a(new bkr(this));
    }

    @Override
    protected void a(vn vn2, float f2) {
        cfr_renamed_1 = vn2.a(f2);
        cfr_renamed_1 = 1.0f + ns.a(cfr_renamed_1 * 100.0f) * cfr_renamed_1 * 0.01f;
        cfr_renamed_1 = ns.a(cfr_renamed_1, 0.0f, 1.0f);
        cfr_renamed_1 *= cfr_renamed_1;
        cfr_renamed_1 *= cfr_renamed_1;
        cfr_renamed_1 = (1.0f + cfr_renamed_1 * 0.4f) * cfr_renamed_1;
        cfr_renamed_1 = (1.0f + cfr_renamed_1 * 0.1f) / cfr_renamed_1;
        bfl.a(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
    }

    @Override
    protected int a(vn vn2, float f2, float f3) {
        cfr_renamed_1 = vn2.a(f3);
        if ((int)(cfr_renamed_1 * 10.0f) % 2 == 0) {
            return 0;
        }
        int n2 = (int)(cfr_renamed_1 * 0.2f * 255.0f);
        n2 = ns.a(n2, 0, 255);
        return n2 << 24 | 0xFFFFFF;
    }

    @Override
    protected jy a(vn vn2) {
        return a;
    }
}

