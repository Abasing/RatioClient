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
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class PartyPopperEmote
extends PropEmote {
    private transient Vg redDye;
    private transient Vg orangeDye;
    private transient Vg yellowDye;
    private transient Vg greenDye;
    private transient Vg blueDye;

    public PartyPopperEmote() {
        if (db.getInstance() != null) {
            if (this.version().is1_14AndUp()) {
                this.redDye = db.minecraft.UW().j("red_dye", false);
                this.orangeDye = db.minecraft.UW().j("orange_dye", false);
                this.yellowDye = db.minecraft.UW().j("yellow_dye", false);
                this.greenDye = db.minecraft.UW().j("green_dye", false);
                this.blueDye = db.minecraft.UW().j("blue_dye", false);
            } else {
                this.redDye = db.minecraft.UW().a(Vl.DYE, 1, 1);
                this.orangeDye = db.minecraft.UW().a(Vl.DYE, 1, 14);
                this.yellowDye = db.minecraft.UW().a(Vl.DYE, 1, 11);
                this.greenDye = db.minecraft.UW().a(Vl.DYE, 1, 2);
                this.blueDye = db.minecraft.UW().a(Vl.DYE, 1, 4);
            }
        }
        this.props("prop_party_popper", "prop_party_popper_top");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        super.progressAnimation(eH2, eA2, n2, f2);
        if (n2 >= this.tick(19) && n2 <= this.tick(27)) {
            for (int i2 = 0; i2 < 3; ++i2) {
                eB eB2 = eA2.pF.get("misc_bone_2");
                Vector4f vector4f = this.direction(eH2, eB2, f2);
                float f3 = vector4f.x * 3.25f;
                float f4 = vector4f.y * 3.25f + this.rand(0.1f);
                float f5 = vector4f.z * 3.25f;
                Vector4f vector4f2 = eH2.a(eB2, 0.0f, 0.125f, 0.25f, f2);
                eH2.a(this.redDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                eH2.a(this.orangeDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                eH2.a(this.yellowDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                eH2.a(this.greenDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
                eH2.a(this.blueDye, (double)(vector4f2.x + this.rand(0.1f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.1f)), (double)(f3 + this.rand(0.2f)), (double)f4, (double)(f5 + this.rand(0.2f)));
            }
        }
    }
}

