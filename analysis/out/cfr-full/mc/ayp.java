/*
 * Decompiled with CFR 0.152.
 */
public class ayp
extends ayl {
    private static final jy u = new jy("textures/gui/container/brewing_stand.png");
    private final wm v;
    private og w;

    public ayp(wm wm2, og og2) {
        super(new xm(wm2, og2));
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
        cfr_renamed_1 = this.w.a_(0);
        if (cfr_renamed_1 > 0) {
            cfr_renamed_1 = (int)(28.0f * (1.0f - (float)cfr_renamed_1 / 400.0f));
            if (cfr_renamed_1 > 0) {
                this.b(cfr_renamed_1 + 97, cfr_renamed_1 + 16, 176, 0, 9, cfr_renamed_1);
            }
            cfr_renamed_1 = cfr_renamed_1 / 2 % 7;
            switch (cfr_renamed_1) {
                case 6: {
                    cfr_renamed_1 = 0;
                    break;
                }
                case 5: {
                    cfr_renamed_1 = 6;
                    break;
                }
                case 4: {
                    cfr_renamed_1 = 11;
                    break;
                }
                case 3: {
                    cfr_renamed_1 = 16;
                    break;
                }
                case 2: {
                    cfr_renamed_1 = 20;
                    break;
                }
                case 1: {
                    cfr_renamed_1 = 24;
                    break;
                }
                case 0: {
                    cfr_renamed_1 = 29;
                }
            }
            if (cfr_renamed_1 > 0) {
                this.b(cfr_renamed_1 + 65, cfr_renamed_1 + 14 + 29 - cfr_renamed_1, 185, 29 - cfr_renamed_1, 12, cfr_renamed_1);
            }
        }
    }
}

