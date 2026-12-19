/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class bjf
extends biv<uz> {
    private final bjh a;
    private Random e = new Random();

    public bjf(biu biu2, bjh bjh2) {
        super(biu2);
        this.a = bjh2;
        this.c = 0.15f;
        this.d = 0.75f;
    }

    private int a(uz uz2, double d2, double d3, double d4, float f2, boq boq2) {
        float f3;
        zx zx2 = uz2.l();
        zw cfr_renamed_0 = zx2.b();
        if (cfr_renamed_0 == null) {
            return 0;
        }
        boolean cfr_renamed_2 = boq2.c();
        int cfr_renamed_4 = this.a(zx2);
        float cfr_renamed_5 = 0.25f;
        float cfr_renamed_6 = ns.a(((float)uz2.o() + f2) / 10.0f + uz2.a) * 0.1f + 0.1f;
        float cfr_renamed_7 = boq2.f().b((bgr.b)bgr.b.f).d.y;
        bfl.b((float)d2, (float)d3 + cfr_renamed_6 + 0.25f * cfr_renamed_7, (float)d4);
        if (cfr_renamed_2 || this.b.g != null) {
            f3 = (((float)uz2.o() + f2) / 20.0f + uz2.a) * 57.295776f;
            bfl.b(f3, 0.0f, 1.0f, 0.0f);
        }
        if (!cfr_renamed_2) {
            f3 = -0.0f * (float)(cfr_renamed_4 - 1) * 0.5f;
            cfr_renamed_1 = -0.0f * (float)(cfr_renamed_4 - 1) * 0.5f;
            cfr_renamed_1 = -0.046875f * (float)(cfr_renamed_4 - 1) * 0.5f;
            bfl.b(f3, cfr_renamed_1, cfr_renamed_1);
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        return cfr_renamed_4;
    }

    private int a(zx zx2) {
        int n2 = 1;
        if (zx2.b > 48) {
            n2 = 5;
        } else if (zx2.b > 32) {
            n2 = 4;
        } else if (zx2.b > 16) {
            n2 = 3;
        } else if (zx2.b > 1) {
            n2 = 2;
        }
        return n2;
    }

    @Override
    public void a(uz uz2, double d2, double d3, double d4, float f2, float f3) {
        zx zx2 = uz2.l();
        this.e.setSeed(187L);
        boolean cfr_renamed_0 = false;
        if (this.c(uz2)) {
            this.b.a.b(this.a(uz2)).b(false, false);
            cfr_renamed_0 = true;
        }
        bfl.B();
        bfl.a(516, 0.1f);
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.E();
        boq cfr_renamed_2 = this.a.a().a(zx2);
        int cfr_renamed_4 = this.a(uz2, d2, d3, d4, f3, cfr_renamed_2);
        for (int i2 = 0; i2 < cfr_renamed_4; ++i2) {
            float cfr_renamed_5;
            if (cfr_renamed_2.c()) {
                bfl.E();
                if (i2 > 0) {
                    cfr_renamed_5 = (this.e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    cfr_renamed_6 = (this.e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    cfr_renamed_7 = (this.e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    bfl.b(cfr_renamed_5, cfr_renamed_6, cfr_renamed_7);
                }
                bfl.a(0.5f, 0.5f, 0.5f);
                cfr_renamed_2.f().a(bgr.b.f);
                this.a.a(zx2, cfr_renamed_2);
                bfl.F();
                continue;
            }
            bfl.E();
            cfr_renamed_2.f().a(bgr.b.f);
            this.a.a(zx2, cfr_renamed_2);
            bfl.F();
            cfr_renamed_5 = cfr_renamed_2.f().o.d.x;
            float cfr_renamed_6 = cfr_renamed_2.f().o.d.y;
            float cfr_renamed_7 = cfr_renamed_2.f().o.d.z;
            bfl.b(0.0f * cfr_renamed_5, 0.0f * cfr_renamed_6, 0.046875f * cfr_renamed_7);
        }
        bfl.F();
        bfl.C();
        bfl.k();
        this.c(uz2);
        if (cfr_renamed_0) {
            this.b.a.b(this.a(uz2)).a();
        }
        super.a(uz2, d2, d3, d4, f2, f3);
    }

    @Override
    protected jy a(uz uz2) {
        return bmh.g;
    }
}

