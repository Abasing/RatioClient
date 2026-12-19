/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.autumn;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class PuddleEmote
extends PropEmote {
    public PuddleEmote() {
        this.props("prop_umbrella");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 == 18 || n2 == 24 || n2 == 30 || n2 == 36) {
            Vector4f vector4f = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2);
            vector4f.sub(0.0f, 0.5f, 0.0f, 0.0f);
            int n3 = 10;
            for (int i2 = 0; i2 < n3; ++i2) {
                eH2.a(aOk.WATER_DROP, (double)vector4f.x + (Emote.rand.nextDouble() - 0.5), (double)vector4f.y, (double)vector4f.z + (Emote.rand.nextDouble() - 0.5), Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
    }
}

