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
public class ChimneyEmote
extends PropEmote {
    public ChimneyEmote() {
        this.props("prop_chimney");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        int n3 = rand.nextInt(6) + 4;
        if (n2 % n3 == 0 && n2 > 10 && n2 < 143) {
            Vector4f vector4f = this.position(eH2, eA2, "misc_bone_1", 0.0f, 0.4f, 0.0f, f2);
            for (int i2 = 0; i2 < 25; ++i2) {
                float f3 = vector4f.x + this.rand(0.3f);
                float f4 = vector4f.z + this.rand(0.3f);
                eH2.a(aOk.SMOKE, (double)f3, (double)vector4f.y, (double)f4, (double)this.rand(0.05f), (double)(0.025f + this.rand(0.01f)), (double)this.rand(0.05f));
            }
        }
    }
}

