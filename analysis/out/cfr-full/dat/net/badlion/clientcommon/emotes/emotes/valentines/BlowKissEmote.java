/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.valentines;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class BlowKissEmote
extends PropEmote {
    public BlowKissEmote() {
        this.props("prop_heart");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        int n3;
        Vector4f vector4f;
        if (n2 > this.tick(17) && n2 < this.tick(55)) {
            vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.15f, 0.0f, f2);
            int n4 = 7;
            for (n3 = 0; n3 < n4; ++n3) {
                eH2.a(aOk.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.0, 0.0);
            }
            vector4f = this.position(eH2, eA2, "low_left_arm.end", 0.0f, 0.15f, 0.0f, f2);
            n4 = 7;
            for (n3 = 0; n3 < n4; ++n3) {
                eH2.a(aOk.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, 0.0, 0.0, 0.0);
            }
        }
        if (n2 == this.tick(152)) {
            vector4f = this.position(eH2, eA2, "misc_bone_2", 0.0f, 0.0f, -0.125f, f2);
            for (n3 = 0; n3 < 10; ++n3) {
                this.spawnParticle(eH2, aOk.SMOKE, vector4f.x, vector4f.y, vector4f.z, 0.05f);
            }
        }
    }
}

