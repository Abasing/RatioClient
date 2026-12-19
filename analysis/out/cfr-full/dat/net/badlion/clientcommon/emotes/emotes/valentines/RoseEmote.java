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
public class RoseEmote
extends PropEmote {
    public RoseEmote() {
        this.props("prop_rose");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 == this.tick(91)) {
            Vector4f vector4f = this.position(eH2, eA2, "body", 0.375f, 0.25f, -0.25f, f2);
            for (int i2 = 0; i2 < 10; ++i2) {
                this.spawnParticle(eH2, aOk.EXPLODE, vector4f.x, vector4f.y, vector4f.z, 0.01f);
            }
        }
    }
}

