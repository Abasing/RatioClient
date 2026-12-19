/*
 * Decompiled with CFR 0.152.
 */
public class ayz
extends ayl {
    private static final jy u = new jy("textures/gui/container/furnace.png");
    private final wm v;
    private og w;

    public ayz(wm wm2, og og2) {
        super(new xu(wm2, og2));
        this.v = wm2;
        this.w = og2;
    }

    @Override
    protected void b(int n2, int n3) {
        String string = this.w.f_().c();
        this.q.a(string, this.f / 2 - this.q.a(string) / 2, 6, 0x404040);
        this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, 0x404040);
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(u);
        cfr_renamed_1 = (this.l - this.f) / 2;
        cfr_renamed_1 = (this.m - this.g) / 2;
        this.b(cfr_renamed_1, cfr_renamed_1, 0, 0, this.f, this.g);
        if (alh.a(this.w)) {
            cfr_renamed_1 = this.i(13);
            this.b(cfr_renamed_1 + 56, cfr_renamed_1 + 36 + 12 - cfr_renamed_1, 176, 12 - cfr_renamed_1, 14, cfr_renamed_1 + 1);
        }
        cfr_renamed_1 = this.h(24);
        this.b(cfr_renamed_1 + 79, cfr_renamed_1 + 34, 176, 14, cfr_renamed_1 + 1, 16);
    }

    private int h(int n2) {
        cfr_renamed_1 = this.w.a_(2);
        cfr_renamed_1 = this.w.a_(3);
        if (cfr_renamed_1 == 0 || cfr_renamed_1 == 0) {
            return 0;
        }
        return cfr_renamed_1 * n2 / cfr_renamed_1;
    }

    private int i(int n2) {
        cfr_renamed_1 = this.w.a_(1);
        if (cfr_renamed_1 == 0) {
            cfr_renamed_1 = 200;
        }
        return this.w.a_(0) * n2 / cfr_renamed_1;
    }
}

