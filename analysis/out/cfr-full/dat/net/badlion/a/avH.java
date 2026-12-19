/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.XG;
import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;

public class avH
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        float f3;
        f f4 = avo2.mz();
        float f5 = f4.getWidth();
        boolean bl2 = (double)f5 / 1.5 > (double)(f3 = f4.getHeight());
        float f6 = bl2 ? f5 : f3;
        float f7 = 0.0f;
        float f8 = 0.0f;
        int n2 = (int)(8.0f + (bl2 ? f5 / f3 : f3 / f5));
        float f9 = f6 / (float)n2;
        float f10 = 1.0f / (float)n2;
        for (int i2 = 0; i2 < n2; ++i2) {
            float f11;
            float f12;
            float f13;
            if (bl2) {
                f13 = f10 * (float)(i2 + 1);
                f12 = XG.v(f2 / f13, 0.0f, 1.0f);
                f11 = f3 * f12 / 2.0f;
                gI.a(f7, f8, Math.min(f9, f6), f11, aCN2);
                gI.a(f7, f4.getHeight() - f11, Math.min(f9, f6), f11, aCN2);
                f7 += f9;
                f6 -= f9;
                continue;
            }
            f13 = f10 * (float)(i2 + 1);
            f12 = XG.v(f2 / f13, 0.0f, 1.0f);
            f11 = f5 * f12 / 2.0f;
            gI.a(f7, f8, f11, Math.min(f9, f6), aCN2);
            gI.a(f4.getWidth() - f11, f8, f11, Math.min(f9, f6), aCN2);
            f8 += f9;
            f6 -= f9;
        }
    }
}

