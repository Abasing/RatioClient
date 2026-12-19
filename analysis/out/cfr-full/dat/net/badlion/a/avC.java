/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;

public class avC
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        f f3 = avo2.mz();
        float f4 = f3.getWidth() * f2;
        float f5 = f3.getHeight() * f2;
        float f6 = (f3.getWidth() - f4) / 2.0f;
        float f7 = (f3.getHeight() - f5) / 2.0f;
        float f8 = Math.min(f4, f5);
        float f9 = (double)f2 > 0.5 ? f8 / 2.0f * (1.0f - f2) / 0.5f : f8 / 2.0f;
        gI.b(f6, f7, f4, f5, f9, aCN2);
    }
}

