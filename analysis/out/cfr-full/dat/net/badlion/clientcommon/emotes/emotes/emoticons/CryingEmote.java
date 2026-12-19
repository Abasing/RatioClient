/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class CryingEmote
extends Emote {
    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 % 2 == 0) {
            float f3 = db.getInstance().fr().is1_15AndUp() ? 0.35f : 0.15f;
            float f4 = db.getInstance().fr().is1_15AndUp() ? 0.15f : 0.3f;
            float f5 = db.getInstance().fr().is1_15AndUp() ? 0.1f : 0.0f;
            Vector4f vector4f = this.position(eH2, eA2, "head", f5, f3, f4, f2);
            this.spawnParticle(eH2, aOk.WATER_DROP, vector4f.x, vector4f.y, vector4f.z, 0.25f);
            if (db.getInstance().fr().is1_15AndUp()) {
                vector4f = this.position(eH2, eA2, "head", -0.1f, f3, f4, f2);
                this.spawnParticle(eH2, aOk.WATER_DROP, vector4f.x, vector4f.y, vector4f.z, 0.25f);
            }
        }
    }
}

