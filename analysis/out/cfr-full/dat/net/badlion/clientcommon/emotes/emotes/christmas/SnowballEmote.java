/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class SnowballEmote
extends PropEmote {
    public SnowballEmote() {
        this.props("prop_grave_base");
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        eH2.q((String)"prop_grave_base").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/snow.png" : "textures/blocks/snow.png");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        float f3;
        Vector4f vector4f;
        boolean bl2;
        super.progressAnimation(eH2, eA2, n2, f2);
        boolean bl3 = bl2 = n2 == this.tick(47) || n2 == this.tick(91) || n2 == this.tick(65) || n2 == this.tick(74) || n2 == this.tick(103) || n2 == this.tick(152);
        if (bl2) {
            vector4f = this.position(eH2, eA2, "misc_bone_2", 0.0f, 0.2f, 0.0f, f2);
            for (int i2 = 0; i2 < 30; ++i2) {
                this.spawnParticle(eH2, aOk.SNOW_PUFF, vector4f.x, vector4f.y, vector4f.z, 0.005f);
            }
        }
        if (this.tick(153) == n2) {
            vector4f = this.direction(eH2, eA2.pF.get("low_right_arm.end"), f2);
            double d2 = vector4f.x;
            double d3 = vector4f.y;
            double d4 = vector4f.z;
            vector4f = this.position(eH2, eA2, "low_right_arm.end", 0.0f, 0.0f, 0.0f, f2);
            eH2.b(vector4f.x, vector4f.y, vector4f.z, d2, d3 + (double)0.01f, d4);
        }
        if ((f3 = agv.f((float)n2 + f2, this.tick(24), this.tick(27), this.tick(144), this.tick(154))) > 0.0f) {
            db.iW.aeo();
            db.iW.adT();
            db.iW.aej();
            if (this.version().is1_15()) {
                db.iW.adY();
            }
            db.iW.aes();
            eH2.a(eA2.pF.get("misc_bone_2"));
            db.iW.s(0.0f, 0.3f, 0.0f);
            db.iW.r(0.25f, 0.25f, 0.25f);
            db.minecraft.UM().q(db.jd.dY(this.version().is1_14AndUp() ? "textures/item/snowball.png" : "textures/items/snowball.png"));
            db.iY.b(-1, -1, 0.0f, 0.0f, 16, 16, 2, 2, 16.0f, 16.0f);
            db.iW.aet();
            if (this.version().is1_15()) {
                db.iW.adX();
            }
            db.iW.aep();
            db.iW.aei();
        }
    }
}

