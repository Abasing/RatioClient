/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;

public class avr
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        f f3 = avo2.mz();
        if (f2 == 1.0f) {
            gI.a(0.0f, 0.0f, f3.getWidth(), f3.getHeight(), aCN2);
            return;
        }
        float f4 = f3.getWidth() * f2 / 2.0f;
        float f5 = f3.getHeight() * f2 / 2.0f;
        gI.a(0.0f, 0.0f, f4, f5, aCN2);
        gI.a(f3.getWidth() - f4, 0.0f, f4, f5, aCN2);
        gI.a(0.0f, f3.getHeight() - f5, f4, f5, aCN2);
        gI.a(f3.getWidth() - f4, f3.getHeight() - f5, f4, f5, aCN2);
    }
}

