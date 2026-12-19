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
public class SneezeEmote
extends Emote {
    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        super.progressAnimation(eH2, eA2, n2, f2);
        if (n2 == this.tick(121) - 1) {
            Vector4f vector4f = eH2.a(eA2.pF.get("head"), 0.0f, 0.125f, 0.25f, f2);
            for (int i2 = 0; i2 < 10; ++i2) {
                eH2.a(aOk.CLOUD, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.05f), (double)-0.025f, (double)this.rand(0.05f));
            }
        }
    }
}

