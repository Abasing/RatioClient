/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import java.util.Random;
import net.badlion.a.Wf;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;

@aBP
public class LightningEmote
extends Emote {
    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 > 70 && n2 < 90) {
            LightningEmote.renderLightning(-0.3f, 0.0, -0.5);
        }
    }

    public static void renderLightning(double d2, double d3, double d4) {
        int n2;
        Wf wf2 = db.ja;
        db.iW.aen();
        db.iW.adW();
        db.iW.adZ();
        db.iW.aW(770, 1);
        long l2 = Emote.rand.nextLong();
        double[] dArray = new double[8];
        double[] dArray2 = new double[8];
        double d5 = 0.0;
        double d6 = 0.0;
        Random random = new Random(l2);
        for (n2 = 7; n2 >= 0; --n2) {
            dArray[n2] = d5;
            dArray2[n2] = d6;
            d5 += (double)(random.nextInt(7) - 3);
            d6 += (double)(random.nextInt(7) - 3);
        }
        for (n2 = 0; n2 < 2; ++n2) {
            Random random2 = new Random(l2);
            for (int i2 = 0; i2 < 3; ++i2) {
                int n3 = 7;
                int n4 = 0;
                if (i2 > 0) {
                    n3 = 7 - i2;
                }
                if (i2 > 0) {
                    n4 = n3 - 2;
                }
                double d7 = dArray[n3] - d5;
                double d8 = dArray2[n3] - d6;
                for (int i3 = n3; i3 >= n4; --i3) {
                    double d9 = d7;
                    double d10 = d8;
                    if (i2 == 0) {
                        d7 += (double)(random2.nextInt(7) - 3);
                        d8 += (double)(random2.nextInt(7) - 3);
                    } else {
                        d7 += (double)(random2.nextInt(17) - 8);
                        d8 += (double)(random2.nextInt(17) - 8);
                    }
                    wf2.a(5, Wf.a.POSITION_COLOR);
                    double d11 = 0.1 + (double)n2 * 0.2;
                    if (i2 == 0) {
                        d11 *= (double)i3 * 0.1 + 1.0;
                    }
                    double d12 = 0.1 + (double)n2 * 0.2;
                    if (i2 == 0) {
                        d12 *= (double)(i3 - 1) * 0.1 + 1.0;
                    }
                    for (int i4 = 0; i4 < 5; ++i4) {
                        double d13 = d2 + 0.5 - d11;
                        double d14 = d4 + 0.5 - d11;
                        if (i4 == 1 || i4 == 2) {
                            d13 += d11 * 2.0;
                        }
                        if (i4 == 2 || i4 == 3) {
                            d14 += d11 * 2.0;
                        }
                        double d15 = d2 + 0.5 - d12;
                        double d16 = d4 + 0.5 - d12;
                        if (i4 == 1 || i4 == 2) {
                            d15 += d12 * 2.0;
                        }
                        if (i4 == 2 || i4 == 3) {
                            d16 += d12 * 2.0;
                        }
                        wf2.A(d15 + d7, d3 + (double)(i3 * 6), d16 + d8).B(0.45f, 0.45f, 0.5f, 0.3f).endVertex();
                        wf2.A(d13 + d9, d3 + (double)((i3 + 1) * 6), d14 + d10).B(0.45f, 0.45f, 0.5f, 0.3f).endVertex();
                    }
                    wf2.RH();
                }
            }
        }
        db.iW.aea();
        db.iW.adV();
        db.iW.aem();
    }
}

