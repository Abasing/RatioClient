/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.spring;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class WateringCanEmote
extends PropEmote {
    public WateringCanEmote() {
        this.props("prop_flower_dirt", "prop_watering_can", "prop_flowers");
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        eH2.q((String)"prop_flower_dirt").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/dirt.png" : "textures/blocks/dirt.png");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 > 10 && n2 < 50 && n2 % 5 == 0) {
            Vector4f vector4f = this.position(eH2, eA2, "misc_bone_2", 0.0f, 0.0f, 0.0f, f2);
            eH2.a(aOk.WATER_DROP, (double)vector4f.x, (double)vector4f.y + 0.2, (double)vector4f.z, 0.0, 0.0, 0.0);
        }
    }
}

