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
import net.badlion.clientcommon.util.aF;

public class avD
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        int n2;
        f f3 = avo2.mz();
        aF.glPushMatrix();
        float f4 = 5 * Math.round(f3.getWidth() / f3.getHeight());
        float f5 = 5.0f;
        aF.glScalef(f3.getWidth() / f4, f3.getHeight() / f5, 1.0f);
        int n3 = (int)f4;
        int n4 = (int)f5;
        int n5 = n3 * n4;
        int n6 = n2 = XG.ceil((float)n5 * f2);
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        while (n2 > 0) {
            int n10 = n6 - n2;
            switch (n9 % 4) {
                case 0: {
                    float f6 = (float)n3 / (float)n5;
                    float f7 = (float)n10 / (float)n5;
                    float f8 = XG.v((f2 - f7) / f6, 0.0f, 1.0f);
                    gI.a((float)n8, (float)n7, (float)n3 * f8, 1.0f, aCN2);
                    ++n7;
                    --n4;
                    n2 -= n3;
                    break;
                }
                case 1: {
                    float f6 = (float)n4 / (float)n5;
                    float f7 = (float)n10 / (float)n5;
                    float f8 = XG.v((f2 - f7) / f6, 0.0f, 1.0f);
                    gI.a((float)(n8 + n3 - 1), (float)n7, 1.0f, (float)n4 * f8, aCN2);
                    --n3;
                    n2 -= n4;
                    break;
                }
                case 2: {
                    float f6 = (float)n3 / (float)n5;
                    float f7 = (float)n10 / (float)n5;
                    float f8 = XG.v((f2 - f7) / f6, 0.0f, 1.0f);
                    gI.a((float)n8, (float)(n7 + n4 - 1), (float)n3 * f8, 1.0f, aCN2);
                    --n4;
                    n2 -= n3;
                    break;
                }
                case 3: {
                    float f6 = (float)n4 / (float)n5;
                    float f7 = (float)n10 / (float)n5;
                    float f8 = XG.v((f2 - f7) / f6, 0.0f, 1.0f);
                    gI.a((float)n8, (float)n7, 1.0f, (float)n4 * f8, aCN2);
                    ++n8;
                    --n3;
                    n2 -= n4;
                    break;
                }
            }
            ++n9;
        }
        aF.glPopMatrix();
    }
}

