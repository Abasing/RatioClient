/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class IceSkatingEmote
extends PropEmote {
    public IceSkatingEmote() {
        this.props("prop_skates");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        boolean bl2;
        boolean bl3 = this.tick(40) < n2 && n2 < this.tick(90);
        boolean bl4 = bl2 = this.tick(95) < n2 && n2 < this.tick(140);
        if ((bl3 || bl2) && n2 % 5 == 0) {
            String string = bl3 ? "low_leg_right" : "low_left_leg";
            Vector4f vector4f = this.position(eH2, eA2, string, 0.0f, 0.3125f, 0.0f, 0.1f);
            for (int i2 = 0; i2 < 2; ++i2) {
                this.spawnParticle(eH2, aOk.END_ROD, vector4f.x, vector4f.y, vector4f.z, 0.05f);
            }
        }
    }
}

