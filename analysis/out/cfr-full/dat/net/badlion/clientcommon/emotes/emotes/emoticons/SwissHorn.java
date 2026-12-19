/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import java.util.Random;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class SwissHorn
extends PropEmote {
    private transient int lastTick = 0;

    public SwissHorn() {
        this.props("prop_swiss_horn");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 > this.tick(61) && n2 < this.tick(94) && this.lastTick != n2) {
            this.lastTick = n2;
            Random random = new Random();
            Vector4f vector4f = this.position(eH2, eA2, "misc_bone_2", random.nextFloat() / 6.0f, 0.15f, random.nextFloat() / 6.0f, f2);
            eH2.a(aOk.NOTE, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)random.nextFloat(), 1.6, 0.0);
        }
    }
}

