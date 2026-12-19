/*
 * Decompiled with CFR 0.152.
 */
public class bkr
implements blb<vn> {
    private static final jy a = new jy("textures/entity/creeper/creeper_armor.png");
    private final bio b;
    private final bbc c = new bbc(2.0f);

    public bkr(bio bio2) {
        this.b = bio2;
    }

    @Override
    public void a(vn vn2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (!vn2.n()) {
            return;
        }
        boolean bl2 = vn2.ax();
        bfl.a(!bl2);
        this.b.a(a);
        bfl.n(5890);
        bfl.D();
        float cfr_renamed_0 = (float)vn2.W + f4;
        bfl.b(cfr_renamed_0 * 0.01f, cfr_renamed_0 * 0.01f, 0.0f);
        bfl.n(5888);
        bfl.l();
        float cfr_renamed_2 = 0.5f;
        bfl.c(cfr_renamed_2, cfr_renamed_2, cfr_renamed_2, 1.0f);
        bfl.f();
        bfl.b(1, 1);
        this.c.a(this.b.b());
        this.c.a(vn2, f2, f3, f5, f6, f7, f8);
        bfl.n(5890);
        bfl.D();
        bfl.n(5888);
        bfl.e();
        bfl.k();
        bfl.a(bl2);
    }

    @Override
    public boolean b() {
        return false;
    }
}

