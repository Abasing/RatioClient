/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.halloween;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class TrickOrTreatEmote
extends PropEmote {
    public TrickOrTreatEmote() {
        this.props("prop_candy_bag");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 == 14 || n2 == 144) {
            Vector4f vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n3 = 15;
            for (int i2 = 0; i2 < n3; ++i2) {
                this.spawnParticle(eH2, aOk.EXPLODE, vector4f.x, vector4f.y, vector4f.z, 0.025f);
            }
        }
    }
}

