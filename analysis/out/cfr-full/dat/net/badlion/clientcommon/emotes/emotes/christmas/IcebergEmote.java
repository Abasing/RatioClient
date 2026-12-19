/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector4f
 */
package net.badlion.clientcommon.emotes.emotes.christmas;

import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class IcebergEmote
extends PropEmote {
    public IcebergEmote() {
        this.props("prop_iceberg");
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        super.progressAnimation(eH2, eA2, n2, f2);
        if (n2 <= 60 && n2 >= 40 && n2 % 2 == 0) {
            int n3 = (n2 - 40) / 2;
            Vector4f vector4f = this.position(eH2, eA2, "anchor", 0.0f, 0.0f, 0.0f, f2);
            float f3 = this.version().ordinal() >= aBS.v1_12.ordinal() ? 0.9f : 0.6f;
            float f4 = 1.0f - Math.abs((float)(n2 - 40) / 20.0f - 0.5f) * 2.0f;
            f3 *= f4 * f4 * f4 * 0.5f + 0.5f;
            for (int i2 = 0; i2 < 64; ++i2) {
                float f5 = (float)Math.cos((double)((float)i2 / 64.0f) * Math.PI * 2.0) * f3 + this.rand(0.1f);
                float f6 = (float)Math.sin((double)((float)i2 / 64.0f) * Math.PI * 2.0) * f3 + this.rand(0.1f);
                this.spawnParticle(eH2, aOk.END_ROD, vector4f.x + f5, (double)vector4f.y + ((double)((float)n3 / 9.0f) * 1.8 - 0.5) + (double)this.rand(0.1f), vector4f.z + f6, 0.025f);
            }
        }
    }
}

