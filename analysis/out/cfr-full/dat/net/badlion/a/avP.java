/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.XG;
import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;
import net.badlion.clientcommon.util.aF;

public class avp
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        float f3;
        f f4 = avo2.mz();
        aF.glPushMatrix();
        float f5 = f4.getWidth() / 2.0f;
        float f6 = f4.getHeight() / 2.0f;
        float f7 = XG.v(f4.getWidth() * f2 * 4.0f, 0.0f, f4.getWidth());
        gI.e(f5, f6, f7, 0.0f, 0.0f, 0.0f, aCN2);
        if (f2 > 0.25f) {
            f3 = XG.v(f4.getHeight() * (f2 - 0.25f) * 4.0f, 0.0f, f4.getHeight());
            gI.e(f5, f6, f4.getWidth(), f3, f4.getWidth(), 0.0f, aCN2);
        }
        if (f2 > 0.5f) {
            f3 = f4.getWidth() - XG.v(f4.getWidth() * (f2 - 0.5f) * 4.0f, 0.0f, f4.getWidth());
            gI.e(f5, f6, f3, f4.getHeight(), f4.getWidth(), f4.getHeight(), aCN2);
        }
        if (f2 > 0.75f) {
            f3 = f4.getHeight() - XG.v(f4.getHeight() * (f2 - 0.75f) * 4.0f, 0.0f, f4.getHeight());
            gI.e(f5, f6, 0.0f, f3, 0.0f, f4.getHeight(), aCN2);
        }
        aF.glPopMatrix();
    }
}

