/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ack
 *  pe
 */
package net.badlion.client.mods.render;

import net.badlion.a.aBP;
import net.badlion.clientcommon.mods.render.a;

@aBP
public class ClearWater
extends a {
    @Override
    public void setupWaterFog(Object object) {
        pk pk2 = (pk)object;
        double d2 = 1.0;
        if (this.isEnabled()) {
            d2 = this.opacity.doubleValue() / 100.0;
        }
        bfl.d(2048);
        if (pk2 instanceof pr && ((pr)pk2).a(pe.o)) {
            bfl.a((float)((double)0.01f * d2));
        } else {
            bfl.a((float)((double)(0.1f - (float)ack.a((pk)pk2) * 0.03f) * d2));
        }
    }
}

