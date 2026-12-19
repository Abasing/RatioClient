/*
 * Decompiled with CFR 0.152.
 */
public class biq
extends biv<uf> {
    private static final jy a = new jy("textures/entity/endercrystal/endercrystal.png");
    private bbo e = new bcp(0.0f, true);

    public biq(biu biu2) {
        super(biu2);
        this.c = 0.5f;
    }

    @Override
    public void a(uf uf2, double d2, double d3, double d4, float f2, float f3) {
        cfr_renamed_1 = (float)uf2.a + f3;
        bfl.E();
        bfl.b((float)d2, (float)d3, (float)d4);
        this.a(a);
        cfr_renamed_1 = ns.a(cfr_renamed_1 * 0.2f) / 2.0f + 0.5f;
        cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 + cfr_renamed_1;
        this.e.a(uf2, 0.0f, cfr_renamed_1 * 3.0f, cfr_renamed_1 * 0.2f, 0.0f, 0.0f, 0.0625f);
        bfl.F();
        super.a(uf2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(uf uf2) {
        return a;
    }
}

