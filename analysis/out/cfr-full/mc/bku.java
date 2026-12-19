/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

public class bku
implements blb<ug> {
    @Override
    public void a(ug ug2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        if (ug2.by <= 0) {
            return;
        }
        bfx bfx2 = bfx.a();
        bfd cfr_renamed_0 = bfx2.c();
        avc.a();
        float cfr_renamed_2 = ((float)ug2.by + f4) / 200.0f;
        float cfr_renamed_4 = 0.0f;
        if (cfr_renamed_2 > 0.8f) {
            cfr_renamed_4 = (cfr_renamed_2 - 0.8f) / 0.2f;
        }
        Random cfr_renamed_5 = new Random(432L);
        bfl.x();
        bfl.j(7425);
        bfl.l();
        bfl.b(770, 1);
        bfl.c();
        bfl.o();
        bfl.a(false);
        bfl.E();
        bfl.b(0.0f, -1.0f, -2.0f);
        int cfr_renamed_6 = 0;
        while ((float)cfr_renamed_6 < (cfr_renamed_2 + cfr_renamed_2 * cfr_renamed_2) / 2.0f * 60.0f) {
            bfl.b(cfr_renamed_5.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            bfl.b(cfr_renamed_5.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            bfl.b(cfr_renamed_5.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
            bfl.b(cfr_renamed_5.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            bfl.b(cfr_renamed_5.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            bfl.b(cfr_renamed_5.nextFloat() * 360.0f + cfr_renamed_2 * 90.0f, 0.0f, 0.0f, 1.0f);
            float f9 = cfr_renamed_5.nextFloat() * 20.0f + 5.0f + cfr_renamed_4 * 10.0f;
            cfr_renamed_1 = cfr_renamed_5.nextFloat() * 2.0f + 1.0f + cfr_renamed_4 * 2.0f;
            cfr_renamed_0.a(6, bms.f);
            cfr_renamed_0.b(0.0, 0.0, 0.0).b(255, 255, 255, (int)(255.0f * (1.0f - cfr_renamed_4))).d();
            cfr_renamed_0.b(-0.866 * (double)cfr_renamed_1, (double)f9, (double)(-0.5f * cfr_renamed_1)).b(255, 0, 255, 0).d();
            cfr_renamed_0.b(0.866 * (double)cfr_renamed_1, (double)f9, (double)(-0.5f * cfr_renamed_1)).b(255, 0, 255, 0).d();
            cfr_renamed_0.b(0.0, (double)f9, (double)(1.0f * cfr_renamed_1)).b(255, 0, 255, 0).d();
            cfr_renamed_0.b(-0.866 * (double)cfr_renamed_1, (double)f9, (double)(-0.5f * cfr_renamed_1)).b(255, 0, 255, 0).d();
            bfx2.b();
            ++cfr_renamed_6;
        }
        bfl.F();
        bfl.a(true);
        bfl.p();
        bfl.k();
        bfl.j(7424);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.w();
        bfl.d();
        avc.b();
    }

    @Override
    public boolean b() {
        return false;
    }
}

