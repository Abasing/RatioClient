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
public class PureSaltEmote
extends Emote {
    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 > 18 && n2 <= 78 && n2 % 2 == 0) {
            int n3;
            Vector4f vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n4 = n3 = n2 == 78 ? 12 : 1;
            for (int i2 = 0; i2 < n3; ++i2) {
                eH2.a(aOk.SALT, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.05f), (double)this.rand(0.05f), (double)0.1f);
            }
        }
    }
}

