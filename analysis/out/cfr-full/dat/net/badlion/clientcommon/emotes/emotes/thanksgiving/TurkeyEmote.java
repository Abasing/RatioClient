/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.thanksgiving;

import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class TurkeyEmote
extends PropEmote {
    private transient Vg chicken;

    public TurkeyEmote() {
        if (db.getInstance() != null) {
            this.chicken = db.minecraft.UW().b(Vl.COOKED_CHICKEN);
        }
        this.props("prop_turkey");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 == 82) {
            Vector4f vector4f = this.position(eH2, eA2, "misc_bone_1", 0.0f, 0.125f, 0.0f, f2);
            for (int i2 = 0; i2 < 20; ++i2) {
                eH2.a(this.chicken, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)this.rand(0.25f), rand.nextDouble() * 0.2 + 0.1, (double)this.rand(0.25f));
            }
        }
    }
}

