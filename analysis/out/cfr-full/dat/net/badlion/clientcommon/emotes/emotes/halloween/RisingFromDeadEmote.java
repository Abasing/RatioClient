/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.halloween;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class RisingFromDeadEmote
extends PropEmote {
    private transient Vg dirt;

    public RisingFromDeadEmote() {
        if (db.getInstance() != null) {
            this.dirt = db.minecraft.UW().b(UX.DIRT);
        }
        this.props("prop_grave", "prop_grave_base");
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        eH2.q((String)"prop_grave_base").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/dirt.png" : "textures/blocks/dirt.png");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        int n3;
        int n4;
        Vector4f vector4f;
        if (n2 == 1 || n2 == 21 || n2 == 48 || n2 == 88 || n2 == 104) {
            vector4f = this.position(eH2, eA2, "misc_bone_1", 0.0f, 0.0f, 0.0f, f2);
            n4 = 10;
            if (n2 == 1 || n2 == 21) {
                n4 = 20;
            }
            for (n3 = 0; n3 < n4; ++n3) {
                eH2.a(this.dirt, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
        if (n2 == 83) {
            vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.0f, 0.0f, f2);
            n4 = 10;
            for (n3 = 0; n3 < n4; ++n3) {
                eH2.a(this.dirt, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
    }
}

