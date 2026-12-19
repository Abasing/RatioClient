/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 *  org.joml.Vector4fc
 */
package net.badlion.clientcommon.emotes.emotes.emoticons;

import java.util.Random;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector4f;
import org.joml.Vector4fc;

@aBP
public class AvatarEmote
extends Emote {
    private transient Vg stone;
    private transient Vector4f leftSide;
    private transient Vector4f rightSide;
    private transient Vector4f backSide;
    private transient Vector4f frontSide;
    private transient boolean init = false;

    public AvatarEmote() {
        if (db.getInstance() != null) {
            this.stone = this.version().is1_14AndUp() ? db.minecraft.UW().j("stone", true) : db.minecraft.UW().a(UX.STONE, 1, 0);
        }
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        Vector4f vector4f;
        eB eB2;
        if (!this.init) {
            eB2 = eA2.pF.get("low_body");
            vector4f = this.direction(eH2, eB2, 1.0f, 0.0f, 0.0f, f2);
            this.leftSide = new Vector4f((Vector4fc)vector4f);
            vector4f = this.direction(eH2, eB2, -1.0f, 0.0f, 0.0f, f2);
            this.rightSide = new Vector4f((Vector4fc)vector4f);
            vector4f = this.direction(eH2, eB2, 0.0f, 0.0f, 1.0f, f2);
            this.backSide = new Vector4f((Vector4fc)vector4f);
            vector4f = this.direction(eH2, eB2, 0.0f, 0.0f, -1.0f, f2);
            this.frontSide = new Vector4f((Vector4fc)vector4f);
            this.init = true;
        }
        if (n2 > this.tick(150)) {
            int n3;
            int n4;
            float f3;
            float f4;
            float f5;
            Vector4f vector4f2;
            eB2 = eA2.pF.get("low_body");
            vector4f = eH2.a(eB2, 0.0f, 0.0f, 0.0f, f2);
            Random random = new Random();
            if (n2 > this.tick(220)) {
                vector4f2 = new Vector4f((Vector4fc)vector4f);
                vector4f2.add((Vector4fc)new Vector4f((Vector4fc)this.leftSide));
                f5 = this.leftSide.x;
                f4 = this.leftSide.y;
                f3 = this.leftSide.z;
                eH2.a(aOk.FLAME, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)(f5 + random.nextFloat() / 4.0f), (double)f4, (double)(f3 + random.nextFloat() / 4.0f));
            }
            if (n2 > this.tick(205)) {
                vector4f2 = new Vector4f((Vector4fc)vector4f);
                vector4f2.add((Vector4fc)new Vector4f((Vector4fc)this.rightSide));
                f5 = this.rightSide.x * 2.0f;
                f4 = this.rightSide.y * 2.0f;
                f3 = this.rightSide.z * 2.0f;
                n4 = Math.min(15, n2 - this.tick(205));
                for (n3 = 0; n3 < n4; ++n3) {
                    vector4f2.add((Vector4fc)new Vector4f((Vector4fc)this.rightSide));
                    eH2.a(this.stone, (double)(vector4f2.x + (1.0f - random.nextFloat() * 2.0f)), (double)(vector4f2.y + random.nextFloat()), (double)(vector4f2.z + (1.0f - random.nextFloat() * 2.0f)), (double)(f5 + random.nextFloat()), (double)(f4 + random.nextFloat()), (double)(f3 + random.nextFloat()));
                }
            }
            if (n2 > this.tick(150)) {
                vector4f2 = bi.a((Vector4fc)vector4f);
                vector4f2.add((Vector4fc)this.frontSide);
                f5 = this.frontSide.x * 2.0f;
                f4 = this.frontSide.y * 2.0f;
                f3 = this.frontSide.z * 2.0f;
                n4 = Math.min(30, n2 - this.tick(150));
                for (n3 = 0; n3 < n4; ++n3) {
                    if (n3 % 2 == 0) {
                        vector4f2.add((Vector4fc)this.frontSide);
                    }
                    eH2.a(aOk.WATER_DROP, (double)(vector4f2.x + (1.0f - random.nextFloat() * 2.0f)), (double)(vector4f2.y + random.nextFloat()), (double)(vector4f2.z + (1.0f - random.nextFloat() * 2.0f)), (double)(f5 + random.nextFloat()), (double)(f4 + random.nextFloat()), (double)(f3 + random.nextFloat()));
                }
            }
            if (n2 > this.tick(264)) {
                vector4f2 = bi.a((Vector4fc)vector4f);
                f5 = this.backSide.x;
                f4 = this.backSide.y;
                f3 = this.backSide.z;
                vector4f2.add((Vector4fc)this.backSide);
                eH2.a(aOk.CLOUD, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, (double)(f5 + random.nextFloat() / 4.0f), (double)f4, (double)(f3 + random.nextFloat() / 4.0f));
            }
        }
    }
}

