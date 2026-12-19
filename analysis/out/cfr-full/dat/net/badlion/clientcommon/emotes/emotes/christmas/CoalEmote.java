/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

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
public class CoalEmote
extends PropEmote {
    private transient Vg coal;

    public CoalEmote() {
        if (db.getInstance() != null) {
            this.coal = db.minecraft.UW().b(Vl.COAL);
        }
        this.props("prop_grave_base");
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        eH2.q((String)"prop_grave_base").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/coal_block.png" : "textures/blocks/coal_block.png");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        boolean bl2;
        boolean bl3 = n2 == this.tick(116) || n2 == this.tick(137) || n2 == this.tick(157) || n2 == this.tick(179);
        boolean bl4 = bl2 = n2 == this.tick(128) || n2 == this.tick(148) || n2 == this.tick(168) || n2 == this.tick(193);
        if (bl3 || bl2) {
            eB eB2 = eA2.pF.get(bl2 ? "low_left_arm.end" : "low_right_arm.end");
            Vector4f vector4f = this.direction(eH2, eB2, f2);
            float f3 = vector4f.x * 3.5f + this.rand(0.1f);
            float f4 = vector4f.y * 3.5f + this.rand(0.1f);
            float f5 = vector4f.z * 3.5f + this.rand(0.1f);
            Vector4f vector4f2 = eH2.a(eB2, 0.0f, 0.25f, 0.0f, f2);
            for (int i2 = 0; i2 < 15; ++i2) {
                eH2.a(this.coal, (double)(vector4f2.x + this.rand(0.2f)), (double)vector4f2.y, (double)(vector4f2.z + this.rand(0.2f)), (double)f3, (double)f4, (double)f5);
            }
        }
    }
}

