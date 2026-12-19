/*
 * Decompiled with CFR 0.152.
 */
public class awk {
    private static final jy a = new jy("textures/gui/stream_indicator.png");
    private final ave b;
    private float c = 1.0f;
    private int d = 1;

    public awk(ave ave2) {
        this.b = ave2;
    }

    public void a(int n2, int n3) {
        if (this.b.Y().k()) {
            bfl.l();
            cfr_renamed_1 = this.b.Y().x();
            if (cfr_renamed_1 > 0) {
                String string = "" + cfr_renamed_1;
                int cfr_renamed_0 = this.b.k.a(string);
                int cfr_renamed_2 = 20;
                int cfr_renamed_4 = n2 - cfr_renamed_0 - 1;
                int cfr_renamed_5 = n3 + 20 - 1;
                int cfr_renamed_6 = n2;
                int cfr_renamed_7 = n3 + 20 + this.b.k.a - 1;
                bfl.x();
                bfx cfr_renamed_8 = bfx.a();
                bfd cfr_renamed_9 = cfr_renamed_8.c();
                bfl.c(0.0f, 0.0f, 0.0f, (0.65f + 0.35000002f * this.c) / 2.0f);
                cfr_renamed_9.a(7, bms.e);
                cfr_renamed_9.b((double)cfr_renamed_4, (double)cfr_renamed_7, 0.0).d();
                cfr_renamed_9.b((double)cfr_renamed_6, (double)cfr_renamed_7, 0.0).d();
                cfr_renamed_9.b((double)cfr_renamed_6, (double)cfr_renamed_5, 0.0).d();
                cfr_renamed_9.b((double)cfr_renamed_4, (double)cfr_renamed_5, 0.0).d();
                cfr_renamed_8.b();
                bfl.w();
                this.b.k.a(string, n2 - cfr_renamed_0, n3 + 20, 0xFFFFFF);
            }
            this.a(n2, n3, this.b(), 0);
            this.a(n2, n3, this.c(), 17);
        }
    }

    private void a(int n2, int n3, int n4, int n5) {
        bfl.c(1.0f, 1.0f, 1.0f, 0.65f + 0.35000002f * this.c);
        this.b.P().a(a);
        float f2 = 150.0f;
        cfr_renamed_1 = 0.0f;
        cfr_renamed_1 = (float)n4 * 0.015625f;
        cfr_renamed_1 = 1.0f;
        cfr_renamed_1 = (float)(n4 + 16) * 0.015625f;
        bfx cfr_renamed_0 = bfx.a();
        bfd cfr_renamed_2 = cfr_renamed_0.c();
        cfr_renamed_2.a(7, bms.g);
        cfr_renamed_2.b((double)(n2 - 16 - n5), (double)(n3 + 16), (double)f2).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_2.b((double)(n2 - n5), (double)(n3 + 16), (double)f2).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_2.b((double)(n2 - n5), (double)(n3 + 0), (double)f2).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_2.b((double)(n2 - 16 - n5), (double)(n3 + 0), (double)f2).a(cfr_renamed_1, cfr_renamed_1).d();
        cfr_renamed_0.b();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private int b() {
        return this.b.Y().l() ? 16 : 0;
    }

    private int c() {
        return this.b.Y().D() ? 48 : 32;
    }

    public void a() {
        if (this.b.Y().k()) {
            this.c += 0.025f * (float)this.d;
            if (this.c < 0.0f) {
                this.d *= -1;
                this.c = 0.0f;
            } else if (this.c > 1.0f) {
                this.d *= -1;
                this.c = 1.0f;
            }
        } else {
            this.c = 1.0f;
            this.d = 1;
        }
    }
}

