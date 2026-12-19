/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class DisgustedEmote
extends Emote {
    private transient Vg greenDye;

    public DisgustedEmote() {
        if (db.getInstance() != null) {
            this.greenDye = this.version().is1_14AndUp() ? db.minecraft.UW().j("green_dye", false) : db.minecraft.UW().a(Vl.DYE, 1, 2);
        }
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        super.progressAnimation(eH2, eA2, n2, f2);
        if (n2 >= this.tick(117) && n2 < this.tick(140)) {
            for (int i2 = 0; i2 < 10; ++i2) {
                Vector4f vector4f = eH2.a(eA2.pF.get("head"), 0.0f, 0.125f, 0.25f, f2);
                eH2.a(this.greenDye, (double)(vector4f.x + this.rand(0.1f)), (double)vector4f.y, (double)(vector4f.z + this.rand(0.1f)), (double)this.rand(0.05f), -0.125, (double)this.rand(0.05f));
            }
        }
    }
}

