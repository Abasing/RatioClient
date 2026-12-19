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
public class SmokeBombEmote
extends PropEmote {
    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 >= this.tick(23) && n2 < this.tick(33)) {
            Vector4f vector4f = this.position(eH2, eA2, "low_left_arm.item", 0.0f, 0.15f, 0.0f, f2);
            Random random = new Random();
            for (int i2 = 0; i2 < 25; ++i2) {
                this.spawnParticle(eH2, aOk.SMOKE, vector4f.x + (1.0f - random.nextFloat() * 2.0f), vector4f.y + random.nextFloat() * 2.0f, vector4f.z + (1.0f - random.nextFloat() * 2.0f), 0.05f);
            }
        }
    }
}

