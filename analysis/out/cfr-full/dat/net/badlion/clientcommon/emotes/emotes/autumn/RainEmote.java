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
public class RainEmote
extends PropEmote {
    public RainEmote() {
        this.props("prop_umbrella_2");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 > 20 && n2 < 105) {
            Vector4f vector4f = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2);
            vector4f.add(0.0f, 4.0f, 0.0f, 0.0f);
            int n3 = Emote.rand.nextInt(12);
            for (int i2 = 0; i2 < n3; ++i2) {
                eH2.a(aOk.WATER_DROP, (double)vector4f.x + Math.max(Emote.rand.nextDouble(), 0.25) * (double)(Emote.rand.nextBoolean() ? -1 : 1) * 2.5, (double)vector4f.y, (double)vector4f.z + Math.max(Emote.rand.nextDouble(), 0.25) * (double)(Emote.rand.nextBoolean() ? -1 : 1) * 2.5, 0.0, 0.0, 0.0);
            }
        }
    }
}

