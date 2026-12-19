/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;

public class abh
implements abs {
    @Override
    public boolean a(xp xp2, adm adm2) {
        zx zx2 = null;
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (int i2 = 0; i2 < xp2.o_(); ++i2) {
            zx zx3 = xp2.a(i2);
            if (zx3 == null) continue;
            if (zx3.b() instanceof yj) {
                yj yj2 = (yj)zx3.b();
                if (yj2.x_() == yj.a.a && zx2 == null) {
                    zx2 = zx3;
                    continue;
                }
                return false;
            }
            if (zx3.b() == zy.aW) {
                cfr_renamed_0.add(zx3);
                continue;
            }
            return false;
        }
        return zx2 != null && !cfr_renamed_0.isEmpty();
    }

    @Override
    public zx a(xp xp2) {
        float cfr_renamed_7;
        float cfr_renamed_6;
        int n2;
        zx zx2 = null;
        int[] cfr_renamed_0 = new int[3];
        int cfr_renamed_2 = 0;
        int cfr_renamed_4 = 0;
        yj cfr_renamed_5 = null;
        for (n2 = 0; n2 < xp2.o_(); ++n2) {
            zx zx3 = xp2.a(n2);
            if (zx3 == null) continue;
            if (zx3.b() instanceof yj) {
                cfr_renamed_5 = (yj)zx3.b();
                if (cfr_renamed_5.x_() == yj.a.a && zx2 == null) {
                    zx2 = zx3.k();
                    zx2.b = 1;
                    if (!cfr_renamed_5.d_(zx3)) continue;
                    int n3 = cfr_renamed_5.b(zx2);
                    cfr_renamed_6 = (float)(n3 >> 16 & 0xFF) / 255.0f;
                    cfr_renamed_7 = (float)(n3 >> 8 & 0xFF) / 255.0f;
                    float cfr_renamed_8 = (float)(n3 & 0xFF) / 255.0f;
                    cfr_renamed_2 = (int)((float)cfr_renamed_2 + Math.max(cfr_renamed_6, Math.max(cfr_renamed_7, cfr_renamed_8)) * 255.0f);
                    cfr_renamed_0[0] = (int)((float)cfr_renamed_0[0] + cfr_renamed_6 * 255.0f);
                    cfr_renamed_0[1] = (int)((float)cfr_renamed_0[1] + cfr_renamed_7 * 255.0f);
                    cfr_renamed_0[2] = (int)((float)cfr_renamed_0[2] + cfr_renamed_8 * 255.0f);
                    ++cfr_renamed_4;
                    continue;
                }
                return null;
            }
            if (zx3.b() == zy.aW) {
                float[] fArray = tv.a(zd.a(zx3.i()));
                int cfr_renamed_9 = (int)(fArray[0] * 255.0f);
                int cfr_renamed_10 = (int)(fArray[1] * 255.0f);
                int cfr_renamed_11 = (int)(fArray[2] * 255.0f);
                cfr_renamed_2 += Math.max(cfr_renamed_9, Math.max(cfr_renamed_10, cfr_renamed_11));
                cfr_renamed_0[0] = cfr_renamed_0[0] + cfr_renamed_9;
                cfr_renamed_0[1] = cfr_renamed_0[1] + cfr_renamed_10;
                cfr_renamed_0[2] = cfr_renamed_0[2] + cfr_renamed_11;
                ++cfr_renamed_4;
                continue;
            }
            return null;
        }
        if (cfr_renamed_5 == null) {
            return null;
        }
        n2 = cfr_renamed_0[0] / cfr_renamed_4;
        cfr_renamed_1 = cfr_renamed_0[1] / cfr_renamed_4;
        n3 = cfr_renamed_0[2] / cfr_renamed_4;
        cfr_renamed_6 = (float)cfr_renamed_2 / (float)cfr_renamed_4;
        cfr_renamed_7 = Math.max(n2, Math.max(cfr_renamed_1, n3));
        n2 = (int)((float)n2 * cfr_renamed_6 / cfr_renamed_7);
        cfr_renamed_1 = (int)((float)cfr_renamed_1 * cfr_renamed_6 / cfr_renamed_7);
        n3 = (int)((float)n3 * cfr_renamed_6 / cfr_renamed_7);
        cfr_renamed_1 = n2;
        cfr_renamed_1 = (cfr_renamed_1 << 8) + cfr_renamed_1;
        cfr_renamed_1 = (cfr_renamed_1 << 8) + n3;
        cfr_renamed_5.b(zx2, cfr_renamed_1);
        return zx2;
    }

    @Override
    public int a() {
        return 10;
    }

    @Override
    public zx b() {
        return null;
    }

    @Override
    public zx[] b(xp xp2) {
        zx[] zxArray = new zx[xp2.o_()];
        for (int i2 = 0; i2 < zxArray.length; ++i2) {
            zx zx2 = xp2.a(i2);
            if (zx2 == null || !zx2.b().r()) continue;
            zxArray[i2] = new zx(zx2.b().q());
        }
        return zxArray;
    }
}

