/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;

public class avu
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        f f3 = avo2.mz();
        float f4 = (1.0f - f2) * f3.getWidth();
        float f5 = (1.0f - f2) * f3.getHeight();
        gI.e(f4, 0.0f, f3.getWidth(), f3.getHeight() - f5, f3.getWidth(), 0.0f, aCN2);
        gI.e(0.0f, f3.getHeight(), f3.getWidth() - f4, f3.getHeight(), 0.0f, f5, aCN2);
        if (f2 != 1.0f) {
            gI.e(f4, 0.0f, 0.0f, f5, f3.getWidth(), f3.getHeight() - f5, aCN2);
            gI.e(0.0f, f5, f3.getWidth() - f4, f3.getHeight(), f3.getWidth(), f3.getHeight() - f5, aCN2);
        }
    }
}

