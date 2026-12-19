/*
 * Decompiled with CFR 0.152.
 */
public class bjm<T extends va>
extends biv<T> {
    private static final jy e = new jy("textures/entity/minecart.png");
    protected bbo a = new bbn();

    public bjm(biu biu2) {
        super(biu2);
        this.c = 0.5f;
    }

    @Override
    public void a(T t22, double d22, double d3, double d4, float f22, float f3) {
        T t22;
        double d22;
        bfl.E();
        this.c(t22);
        long l2 = (long)((pk)t22).F() * 493286711L;
        l2 = l2 * l2 * 4392167121L + l2 * 98761L;
        float cfr_renamed_0 = (((float)(l2 >> 16 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        float cfr_renamed_2 = (((float)(l2 >> 20 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        float cfr_renamed_4 = (((float)(l2 >> 24 & 7L) + 0.5f) / 8.0f - 0.5f) * 0.004f;
        bfl.b(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4);
        double cfr_renamed_5 = ((va)t22).P + (((va)t22).s - ((va)t22).P) * (double)f3;
        double cfr_renamed_6 = ((va)t22).Q + (((va)t22).t - ((va)t22).Q) * (double)f3;
        double cfr_renamed_7 = ((va)t22).R + (((va)t22).u - ((va)t22).R) * (double)f3;
        double cfr_renamed_8 = 0.3f;
        aui cfr_renamed_9 = ((va)t22).k(cfr_renamed_5, cfr_renamed_6, cfr_renamed_7);
        float cfr_renamed_10 = ((va)t22).B + (((va)t22).z - ((va)t22).B) * f3;
        if (cfr_renamed_9 != null) {
            aui aui2 = ((va)t22).a(cfr_renamed_5, cfr_renamed_6, cfr_renamed_7, cfr_renamed_8);
            cfr_renamed_1 = ((va)t22).a(cfr_renamed_5, cfr_renamed_6, cfr_renamed_7, -cfr_renamed_8);
            if (aui2 == null) {
                aui2 = cfr_renamed_9;
            }
            if (cfr_renamed_1 == null) {
                cfr_renamed_1 = cfr_renamed_9;
            }
            d22 += cfr_renamed_9.a - cfr_renamed_5;
            d3 += (aui2.b + cfr_renamed_1.b) / 2.0 - cfr_renamed_6;
            d4 += cfr_renamed_9.c - cfr_renamed_7;
            cfr_renamed_1 = cfr_renamed_1.b(-aui2.a, -aui2.b, -aui2.c);
            if (cfr_renamed_1.b() != 0.0) {
                cfr_renamed_1 = cfr_renamed_1.a();
                float f22 = (float)(Math.atan2(cfr_renamed_1.c, cfr_renamed_1.a) * 180.0 / Math.PI);
                cfr_renamed_10 = (float)(Math.atan(cfr_renamed_1.b) * 73.0);
            }
        }
        bfl.b((float)d22, (float)d3 + 0.375f, (float)d4);
        bfl.b(180.0f - f22, 0.0f, 1.0f, 0.0f);
        bfl.b(-cfr_renamed_10, 0.0f, 0.0f, 1.0f);
        float cfr_renamed_11 = (float)((va)t22).q() - f3;
        float cfr_renamed_12 = ((va)t22).p() - f3;
        if (cfr_renamed_12 < 0.0f) {
            cfr_renamed_12 = 0.0f;
        }
        if (cfr_renamed_11 > 0.0f) {
            bfl.b(ns.a(cfr_renamed_11) * cfr_renamed_11 * cfr_renamed_12 / 10.0f * (float)((va)t22).r(), 1.0f, 0.0f, 0.0f);
        }
        int cfr_renamed_3 = ((va)t22).v();
        alz cfr_renamed_13 = ((va)t22).t();
        if (cfr_renamed_13.c().b() != -1) {
            bfl.E();
            this.a(bmh.g);
            float f4 = 0.75f;
            bfl.a(f4, f4, f4);
            bfl.b(-0.5f, (float)(cfr_renamed_3 - 8) / 16.0f, 0.5f);
            this.a(t22, f3, cfr_renamed_13);
            bfl.F();
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            this.c(t22);
        }
        bfl.a(-1.0f, -1.0f, 1.0f);
        this.a.a((pk)t22, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        bfl.F();
        super.a(t22, d22, d3, d4, f22, f3);
    }

    @Override
    protected jy a(T t2) {
        return e;
    }

    protected void a(T t2, float f2, alz alz2) {
        bfl.E();
        ave.A().ae().a(alz2, ((pk)t2).c(f2));
        bfl.F();
    }
}

