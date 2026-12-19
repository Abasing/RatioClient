/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.WJ;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class SnowingEmote
extends PropEmote {
    private transient WJ particles;

    public SnowingEmote() {
        if (db.getInstance() != null) {
            this.particles = db.jd.dY("blc/textures/slideout/emotes/mc-particles.png");
        }
        this.props("prop_cloud");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        int n3;
        float f3;
        super.progressAnimation(eH2, eA2, n2, f2);
        int n4 = 15 + rand.nextInt(10);
        if (n2 > 25 && n2 <= 170 && n2 % n4 == 0) {
            Vector4f vector4f = this.position(eH2, eA2, "misc_bone_2", 0.0f, 0.25f, 0.0f, f2);
            f3 = 0.25f + rand.nextFloat() * 0.625f;
            for (n3 = 0; n3 < 15; ++n3) {
                if (!(rand.nextFloat() > 0.75f)) continue;
                float f4 = (float)Math.cos((double)((float)n3 / 15.0f) * Math.PI * 2.0) * f3;
                float f5 = (float)Math.sin((double)((float)n3 / 15.0f) * Math.PI * 2.0) * f3;
                eH2.a(aOk.END_ROD, (double)(vector4f.x + f4 + this.rand(0.2f)), (double)(vector4f.y + this.rand(0.05f)), (double)(vector4f.z + f5 + this.rand(0.2f)), 0.0, (double)(-(0.075f + this.rand(0.025f))), 0.0);
            }
        }
        float f6 = 0.1f;
        f3 = agv.f((float)n2 + f2, 76.0f, 113.0f, 115.0f, 162.0f);
        db.minecraft.UM().q(this.particles);
        db.iW.adT();
        db.iW.aem();
        db.iW.adW();
        db.iW.aes();
        eH2.a(eA2.pF.get("misc_bone_1"));
        db.iW.r(f6, f6, f6);
        n3 = 1 + (int)(Math.floor(f3 * 7.0f) * 8.0);
        db.iY.b(-1, -1, n3, 89.0f, 7, 7, 2, 2, 128.0f, 128.0f);
        db.iW.aet();
        db.iW.adV();
    }
}

