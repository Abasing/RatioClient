/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.valentines;

import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class HeartbrokenEmote
extends PropEmote {
    public HeartbrokenEmote() {
        this.props("prop_heart_1", "prop_heart_2");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        int n3;
        Vg vg2;
        if (n2 == this.tick(75)) {
            vg2 = db.minecraft.UW().j("redstone", false);
            for (n3 = 0; n3 < 10; ++n3) {
                Vector4f vector4f = this.direction(eH2, eA2.pF.get("low_body"), 0.0f, 0.0f, -0.125f, f2).mul(1.0f + this.rand(0.1f));
                float f3 = vector4f.x + this.rand(0.1f);
                float f4 = vector4f.y + this.rand(0.1f);
                float f5 = vector4f.z + this.rand(0.1f);
                Vector4f vector4f2 = this.position(eH2, eA2, "low_body", this.rand(0.05f), 0.125f + this.rand(0.05f), -0.25f, f2);
                eH2.a(vg2, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)f3, (double)f4, (double)f5);
            }
        }
        if (n2 == this.tick(123) || n2 == this.tick(143) || n2 == this.tick(157) || n2 == this.tick(173) || n2 == this.tick(192)) {
            vg2 = this.position(eH2, eA2, "misc_bone_2", 0.0f, 0.0f, 0.0f, f2);
            for (n3 = 0; n3 < 10; ++n3) {
                this.spawnParticle(eH2, aOk.SMOKE, ((Vector4f)vg2).x, ((Vector4f)vg2).y, ((Vector4f)vg2).z, 0.1f);
            }
        }
        if (n2 == this.tick(208)) {
            vg2 = this.position(eH2, eA2, "misc_bone_2", 0.0f, 0.0f, 0.0f, f2);
            for (n3 = 0; n3 < 10; ++n3) {
                this.spawnParticle(eH2, aOk.SMOKE, ((Vector4f)vg2).x, ((Vector4f)vg2).y, ((Vector4f)vg2).z, 0.1f);
            }
            vg2 = this.position(eH2, eA2, "misc_bone_3", 0.0f, 0.0f, 0.0f, f2);
            for (n3 = 0; n3 < 10; ++n3) {
                this.spawnParticle(eH2, aOk.SMOKE, ((Vector4f)vg2).x, ((Vector4f)vg2).y, ((Vector4f)vg2).z, 0.1f);
            }
        }
    }
}

