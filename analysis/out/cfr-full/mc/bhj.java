/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bhj
extends bhd<aln> {
    private static final jy c = new jy("textures/entity/sign.png");
    private final bbx d = new bbx();

    @Override
    public void a(aln aln22, double d2, double d3, double d4, float f2, int n22) {
        int n22;
        float cfr_renamed_4;
        afh afh2 = aln22.w();
        bfl.E();
        float cfr_renamed_0 = 0.6666667f;
        if (afh2 == afi.an) {
            bfl.b((float)d2 + 0.5f, (float)d3 + 0.75f * cfr_renamed_0, (float)d4 + 0.5f);
            float f3 = (float)(aln22.u() * 360) / 16.0f;
            bfl.b(-f3, 0.0f, 1.0f, 0.0f);
            this.d.b.j = true;
        } else {
            aln aln22;
            int cfr_renamed_2 = aln22.u();
            cfr_renamed_4 = 0.0f;
            if (cfr_renamed_2 == 2) {
                cfr_renamed_4 = 180.0f;
            }
            if (cfr_renamed_2 == 4) {
                cfr_renamed_4 = 90.0f;
            }
            if (cfr_renamed_2 == 5) {
                cfr_renamed_4 = -90.0f;
            }
            bfl.b((float)d2 + 0.5f, (float)d3 + 0.75f * cfr_renamed_0, (float)d4 + 0.5f);
            bfl.b(-cfr_renamed_4, 0.0f, 1.0f, 0.0f);
            bfl.b(0.0f, -0.3125f, -0.4375f);
            this.d.b.j = false;
        }
        if (n22 >= 0) {
            this.a(a[n22]);
            bfl.n(5890);
            bfl.E();
            bfl.a(4.0f, 2.0f, 1.0f);
            bfl.b(0.0625f, 0.0625f, 0.0625f);
            bfl.n(5888);
        } else {
            this.a(c);
        }
        bfl.B();
        bfl.E();
        bfl.a(cfr_renamed_0, -cfr_renamed_0, -cfr_renamed_0);
        this.d.a();
        bfl.F();
        avn avn2 = this.c();
        cfr_renamed_4 = 0.015625f * cfr_renamed_0;
        bfl.b(0.0f, 0.5f * cfr_renamed_0, 0.07f * cfr_renamed_0);
        bfl.a(cfr_renamed_4, -cfr_renamed_4, cfr_renamed_4);
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)(-1.0f * cfr_renamed_4));
        bfl.a(false);
        int cfr_renamed_5 = 0;
        if (n22 < 0) {
            for (int i2 = 0; i2 < aln22.a.length; ++i2) {
                if (aln22.a[i2] == null) continue;
                eu eu2 = aln22.a[i2];
                List<eu> cfr_renamed_6 = avu.a(eu2, 90, avn2, false, true);
                String string = string2 = cfr_renamed_6 != null && cfr_renamed_6.size() > 0 ? cfr_renamed_6.get(0).d() : "";
                if (i2 == aln22.f) {
                    String string2 = "> " + string2 + " <";
                    avn2.a(string2, -avn2.a(string2) / 2, i2 * 10 - aln22.a.length * 5, cfr_renamed_5);
                    continue;
                }
                avn2.a(string2, -avn2.a(string2) / 2, i2 * 10 - aln22.a.length * 5, cfr_renamed_5);
            }
        }
        bfl.a(true);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.F();
        if (n22 >= 0) {
            bfl.n(5890);
            bfl.F();
            bfl.n(5888);
        }
    }
}

