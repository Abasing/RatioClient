/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;
import net.badlion.clientcommon.util.aF;

public class avE
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        f f3 = avo2.mz();
        aF.glPushMatrix();
        aF.glTranslatef(f3.getWidth() / 2.0f, f3.getHeight() / 2.0f, 0.0f);
        gI.e(0.0f, 0.0f, 0.0f, -f3.getHeight() / 2.0f, -f3.getWidth() / 2.0f, -f3.getHeight() / 2.0f, aCN2);
        if (f2 > 0.125f) {
            gI.e(0.0f, 0.0f, f3.getWidth() / 2.0f, -f3.getHeight() / 2.0f, 0.0f, -f3.getHeight() / 2.0f, aCN2);
        }
        if (f2 > 0.25f) {
            gI.e(0.0f, 0.0f, f3.getWidth() / 2.0f, 0.0f, f3.getWidth() / 2.0f, -f3.getHeight() / 2.0f, aCN2);
        }
        if (f2 > 0.375f) {
            gI.e(0.0f, 0.0f, f3.getWidth() / 2.0f, f3.getHeight() / 2.0f, f3.getWidth() / 2.0f, 0.0f, aCN2);
        }
        if (f2 > 0.5f) {
            gI.e(0.0f, 0.0f, 0.0f, f3.getHeight() / 2.0f, f3.getWidth() / 2.0f, f3.getHeight() / 2.0f, aCN2);
        }
        if (f2 > 0.675f) {
            gI.e(0.0f, 0.0f, -f3.getWidth() / 2.0f, f3.getHeight() / 2.0f, 0.0f, f3.getHeight() / 2.0f, aCN2);
        }
        if (f2 > 0.75f) {
            gI.e(0.0f, 0.0f, -f3.getWidth() / 2.0f, 0.0f, -f3.getWidth() / 2.0f, f3.getHeight() / 2.0f, aCN2);
        }
        if (f2 > 0.875f) {
            gI.e(0.0f, 0.0f, -f3.getWidth() / 2.0f, -f3.getHeight() / 2.0f, -f3.getWidth() / 2.0f, 0.0f, aCN2);
        }
        aF.glPopMatrix();
    }
}

