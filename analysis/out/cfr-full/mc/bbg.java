/*
 * Decompiled with CFR 0.152.
 */
public class bbg
extends bbo {
    private bct a;
    private bct b;
    private bct[] c;
    private bct[] d;

    public bbg() {
        this.t = 64;
        this.u = 64;
        this.c = new bct[12];
        this.a = new bct(this);
        this.a.a(0, 0).a(-6.0f, 10.0f, -8.0f, 12, 12, 16);
        this.a.a(0, 28).a(-8.0f, 10.0f, -6.0f, 2, 12, 12);
        this.a.a(0, 28).a(6.0f, 10.0f, -6.0f, 2, 12, 12, true);
        this.a.a(16, 40).a(-6.0f, 8.0f, -6.0f, 12, 2, 12);
        this.a.a(16, 40).a(-6.0f, 22.0f, -6.0f, 12, 2, 12);
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            this.c[i2] = new bct(this, 0, 0);
            this.c[i2].a(-1.0f, -4.5f, -1.0f, 2, 9, 2);
            this.a.a(this.c[i2]);
        }
        this.b = new bct(this, 8, 0);
        this.b.a(-1.0f, 15.0f, 0.0f, 2, 2, 1);
        this.a.a(this.b);
        this.d = new bct[3];
        this.d[0] = new bct(this, 40, 0);
        this.d[0].a(-2.0f, 14.0f, 7.0f, 4, 4, 8);
        this.d[1] = new bct(this, 0, 54);
        this.d[1].a(0.0f, 14.0f, 0.0f, 3, 3, 7);
        this.d[2] = new bct(this);
        this.d[2].a(41, 32).a(0.0f, 14.0f, 0.0f, 2, 2, 6);
        this.d[2].a(25, 19).a(1.0f, 10.5f, 3.0f, 1, 9, 9);
        this.a.a(this.d[0]);
        this.d[0].a(this.d[1]);
        this.d[1].a(this.d[2]);
    }

    public int a() {
        return 54;
    }

    @Override
    public void a(pk pk2, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a(f2, f3, f4, f5, f6, f7, pk2);
        this.a.a(f7);
    }

    @Override
    public void a(float f2, float f3, float f4, float f5, float f6, float f7, pk pk2) {
        vt vt2 = (vt)pk2;
        float cfr_renamed_0 = f4 - (float)vt2.W;
        this.a.g = f5 / 57.295776f;
        this.a.f = f6 / 57.295776f;
        float[] cfr_renamed_2 = new float[]{1.75f, 0.25f, 0.0f, 0.0f, 0.5f, 0.5f, 0.5f, 0.5f, 1.25f, 0.75f, 0.0f, 0.0f};
        float[] cfr_renamed_4 = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.25f, 1.75f, 1.25f, 0.75f, 0.0f, 0.0f, 0.0f, 0.0f};
        float[] cfr_renamed_5 = new float[]{0.0f, 0.0f, 0.25f, 1.75f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.75f, 1.25f};
        float[] cfr_renamed_6 = new float[]{0.0f, 0.0f, 8.0f, -8.0f, -8.0f, 8.0f, 8.0f, -8.0f, 0.0f, 0.0f, 8.0f, -8.0f};
        float[] cfr_renamed_7 = new float[]{-8.0f, -8.0f, -8.0f, -8.0f, 0.0f, 0.0f, 0.0f, 0.0f, 8.0f, 8.0f, 8.0f, 8.0f};
        float[] cfr_renamed_8 = new float[]{8.0f, -8.0f, 0.0f, 0.0f, -8.0f, -8.0f, 8.0f, 8.0f, 8.0f, -8.0f, 0.0f, 0.0f};
        float cfr_renamed_9 = (1.0f - vt2.p(cfr_renamed_0)) * 0.55f;
        for (int i2 = 0; i2 < 12; ++i2) {
            this.c[i2].f = (float)Math.PI * cfr_renamed_2[i2];
            this.c[i2].g = (float)Math.PI * cfr_renamed_4[i2];
            this.c[i2].h = (float)Math.PI * cfr_renamed_5[i2];
            this.c[i2].c = cfr_renamed_6[i2] * (1.0f + ns.b(f4 * 1.5f + (float)i2) * 0.01f - cfr_renamed_9);
            this.c[i2].d = 16.0f + cfr_renamed_7[i2] * (1.0f + ns.b(f4 * 1.5f + (float)i2) * 0.01f - cfr_renamed_9);
            this.c[i2].e = cfr_renamed_8[i2] * (1.0f + ns.b(f4 * 1.5f + (float)i2) * 0.01f - cfr_renamed_9);
        }
        this.b.e = -8.25f;
        pk pk3 = ave.A().ac();
        if (vt2.cp()) {
            pk3 = vt2.cq();
        }
        if (pk3 != null) {
            aui aui2 = pk3.e(0.0f);
            cfr_renamed_1 = pk2.e(0.0f);
            double cfr_renamed_10 = aui2.b - cfr_renamed_1.b;
            this.b.d = cfr_renamed_10 > 0.0 ? 0.0f : 1.0f;
            cfr_renamed_1 = pk2.d(0.0f);
            cfr_renamed_1 = new aui(cfr_renamed_1.a, 0.0, cfr_renamed_1.c);
            cfr_renamed_1 = new aui(cfr_renamed_1.a - aui2.a, 0.0, cfr_renamed_1.c - aui2.c).a().b(1.5707964f);
            double cfr_renamed_11 = cfr_renamed_1.b(cfr_renamed_1);
            this.b.c = ns.c((float)Math.abs(cfr_renamed_11)) * 2.0f * (float)Math.signum(cfr_renamed_11);
        }
        this.b.j = true;
        float f8 = vt2.a(cfr_renamed_0);
        this.d[0].g = ns.a(f8) * (float)Math.PI * 0.05f;
        this.d[1].g = ns.a(f8) * (float)Math.PI * 0.1f;
        this.d[1].c = -1.5f;
        this.d[1].d = 0.5f;
        this.d[1].e = 14.0f;
        this.d[2].g = ns.a(f8) * (float)Math.PI * 0.15f;
        this.d[2].c = 0.5f;
        this.d[2].d = 0.5f;
        this.d[2].e = 6.0f;
    }
}

