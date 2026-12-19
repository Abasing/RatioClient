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
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class PopcornEmote
extends PropEmote {
    public PopcornEmote() {
        this.props("prop_popcorn");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 == 8 || n2 == 32 || n2 == 56 || n2 == 86) {
            Vector4f vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n3 = 15;
            for (int i2 = 0; i2 < n3; ++i2) {
                eH2.a(aOk.POPCORN, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.1, 0.0);
            }
        }
    }
}

