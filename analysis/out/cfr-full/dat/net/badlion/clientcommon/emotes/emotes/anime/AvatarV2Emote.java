/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.anime;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class AvatarV2Emote
extends Emote {
    private static final int PARTICLES = 50;
    private transient Vg stone;
    private transient float radius = 0.0f;

    public AvatarV2Emote() {
        if (db.getInstance() != null) {
            this.stone = this.version().is1_14AndUp() ? db.minecraft.UW().j("stone", true) : db.minecraft.UW().a(UX.STONE, 1, 0);
        }
    }

    @Override
    public void startAnimation(eH eH2) {
        this.radius = 0.0f;
        super.startAnimation(eH2);
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        Vector4f vector4f;
        double d2;
        int n3;
        if (n2 < 115) {
            Vector4f vector4f2 = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f);
            vector4f2.add(Emote.rand.nextFloat() / 4.0f, Emote.rand.nextBoolean() ? 0.0f : Emote.rand.nextFloat(), Emote.rand.nextFloat() / 4.0f, 0.0f);
            eH2.a(aOk.SMOKE, (double)vector4f2.x, (double)vector4f2.y, (double)vector4f2.z, 0.0, 0.025, 0.0);
        }
        if (n2 == 15) {
            double d3 = 0.12566370614359174;
            for (n3 = 0; n3 < 50; ++n3) {
                d2 = d3 * (double)n3;
                vector4f = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(0.5f * (float)Math.cos(d2), 0.5f, 0.5f * (float)Math.sin(d2), 0.0f);
                eH2.a(aOk.CLOUD, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)(0.5f * (float)Math.cos(d2)), 0.0, (double)(0.5f * (float)Math.sin(d2)));
            }
        }
        if (n2 == 45) {
            double d4 = 0.12566370614359174;
            for (n3 = 0; n3 < 50; ++n3) {
                d2 = d4 * (double)n3;
                vector4f = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(0.5f * (float)Math.cos(d2), 0.5f, 0.5f * (float)Math.sin(d2), 0.0f);
                eH2.a(aOk.FLAME, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)(0.5f * (float)Math.cos(d2)), 0.0, (double)(0.5f * (float)Math.sin(d2)));
            }
        }
        if (n2 >= 70 && n2 <= 85 && n2 % 2 == 0) {
            if (n2 == 70) {
                this.radius = 0.0f;
            }
            double d5 = 0.25132741228718347;
            for (n3 = 0; n3 < 25; ++n3) {
                d2 = d5 * (double)n3;
                vector4f = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(this.radius * (float)Math.cos(d2), 0.5f, this.radius * (float)Math.sin(d2), 0.0f);
                eH2.a(aOk.WATER_DROP, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)((float)Math.cos(d2)), 0.0, (double)((float)Math.sin(d2)));
            }
            this.radius = (float)((double)this.radius + 0.5);
        }
        if (n2 > 95 && n2 <= 108 && n2 % 2 == 0) {
            if (n2 == 96) {
                this.radius = 0.0f;
            }
            double d6 = 0.25132741228718347;
            for (n3 = 0; n3 < 25; ++n3) {
                d2 = d6 * (double)n3;
                vector4f = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2).sub(0.1f, 0.5f, 0.1f, 0.0f).add(this.radius * (float)Math.cos(d2), 0.5f, this.radius * (float)Math.sin(d2), 0.0f);
                eH2.a(this.stone, (double)vector4f.x, (double)vector4f.y, (double)vector4f.z, (double)((float)Math.cos(d2)), 0.0, (double)(this.radius * (float)Math.sin(d2)));
            }
            this.radius = (float)((double)this.radius + 0.4);
        }
    }
}

