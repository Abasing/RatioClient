/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class StarPowerEmote
extends Emote {
    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        Vector4f vector4f;
        if (n2 == 30) {
            vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n3 = 15;
            for (int i2 = 0; i2 < n3; ++i2) {
                this.spawnParticle(eH2, aOk.END_ROD, vector4f.x, vector4f.y, vector4f.z, 0.025f);
            }
        }
        if (n2 >= 33 && n2 < 43) {
            vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            float f3 = 1.0f;
            float f4 = 0.0f;
            float f5 = 0.0f;
            float f6 = (float)(n2 - 33) / 10.0f;
            if (!((double)f6 < 0.2)) {
                if ((double)f6 < 0.35) {
                    f4 = 0.5f;
                } else if ((double)f6 < 0.45) {
                    f4 = 1.0f;
                } else if ((double)f6 < 0.65) {
                    f3 = 0.25f;
                    f4 = 1.0f;
                } else if ((double)f6 < 0.85) {
                    f3 = 0.0f;
                    f4 = 0.75f;
                    f5 = 1.0f;
                } else {
                    f3 = 0.0f;
                    f4 = 0.0f;
                    f5 = 1.0f;
                }
            }
            int n4 = 7;
            for (int i3 = 0; i3 < n4; ++i3) {
                eH2.a(aOk.SPELL_MOB, (double)vector4f.x + rand.nextDouble() * 0.05 - 0.025, (double)vector4f.y + rand.nextDouble() * 0.05 - 0.025, (double)vector4f.z + rand.nextDouble() * 0.05 - 0.025, (double)f3, (double)f4, (double)f5);
            }
        }
    }
}

