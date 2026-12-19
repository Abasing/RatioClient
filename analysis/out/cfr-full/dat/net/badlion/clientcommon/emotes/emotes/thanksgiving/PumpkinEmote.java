/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.thanksgiving;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class PumpkinEmote
extends Emote {
    private transient Vg shears;
    private transient Vg pumpkin;
    private transient Vg pumpkinLit;

    public PumpkinEmote() {
        if (db.getInstance() != null) {
            this.shears = db.minecraft.UW().b(Vl.SHEARS);
            this.pumpkin = db.minecraft.UW().b(UX.PUMPKIN);
            this.pumpkinLit = db.minecraft.UW().j(db.getInstance().fr().is1_14AndUp() ? "jack_o_lantern" : "lit_pumpkin", true);
        }
    }

    @Override
    public void startAnimation(eH eH2) {
        super.startAnimation(eH2);
        eH2.a(this.shears);
        eH2.o(0.0f);
        eH2.l(false);
    }

    @Override
    public void stopAnimation(eH eH2) {
        super.stopAnimation(eH2);
        eH2.a((Vg)null);
        eH2.o(0.0f);
        eH2.l(true);
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        int n3 = 14;
        int n4 = 115;
        int n5 = 21;
        int n6 = 105;
        db.iW.aes();
        eH2.a(eA2.pF.get("misc_bone_1"));
        db.iW.r(0.475f, 0.475f, 0.475f);
        if (db.getInstance().fr().is1_15AndUp()) {
            db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
            db.iW.s(-0.5f, 0.0f, -0.5f);
        } else {
            db.iW.A(90.0f, 0.0f, 1.0f, 0.0f);
            db.iW.s(-0.5f, 0.0f, 0.5f);
        }
        eH2.b(n2 > 117 ? this.pumpkinLit : this.pumpkin);
        db.iW.aet();
        float f3 = 0.0f;
        if (n2 >= 14 && n2 < 115) {
            f3 = n2 < 21 ? ((float)(n2 - 14) + f2) / 7.0f : (n2 >= 105 ? 1.0f - ((float)(n2 - 105) + f2) / 10.0f : 1.0f);
        }
        eH2.o(f3);
        if (n2 == 29 || n2 == 36 || n2 == 44 || n2 == 51 || n2 == 64 || n2 == 82) {
            Vector4f vector4f = this.position(eH2, eA2, "misc_bone_1", 0.0f, 0.125f, 0.0f, f2);
            int n7 = 10;
            for (int i2 = 0; i2 < n7; ++i2) {
                eH2.a(this.pumpkin, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f, Emote.rand.nextDouble() * (double)0.05f);
            }
        }
    }
}

