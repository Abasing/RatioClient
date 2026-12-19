/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.newyear;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class ChampagneEmote
extends PropEmote {
    public ChampagneEmote() {
        this.props("prop_champagne_bottle", "prop_champagne_flying_cork");
    }

    @Override
    public void stopAnimation(eH eH2) {
        super.stopAnimation(eH2);
        eH2.q((String)"prop_champagne_cork").visible = false;
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        eB eB2;
        boolean bl2 = eH2.q((String)"prop_champagne_cork").visible = n2 < this.tick(75);
        if (n2 > this.tick(80) && n2 < this.tick(160)) {
            eB2 = eA2.pF.get("low_right_arm.item");
            Vector4f vector4f = this.direction(eH2, eB2, 0.0f, 0.0f, -1.0f, f2);
            float f3 = vector4f.x * 0.1f + this.rand(0.05f);
            float f4 = vector4f.y * 0.1f + this.rand(0.05f);
            float f5 = vector4f.z * 0.1f + this.rand(0.05f);
            Vector4f vector4f2 = eH2.a(eB2, 0.0f, 0.0f, -0.625f, f2);
            eH2.a(aOk.END_ROD, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)f3, (double)f4, (double)f5);
        }
        if (n2 == this.tick(83)) {
            eB2 = eH2.a(eA2.pF.get("misc_bone_2"), 0.0f, 0.0f, 0.0f, f2);
            for (int i2 = 0; i2 < 15; ++i2) {
                this.spawnParticle(eH2, aOk.EXPLODE, ((Vector4f)eB2).x, ((Vector4f)eB2).y, ((Vector4f)eB2).z, 0.01f);
            }
        }
    }
}

