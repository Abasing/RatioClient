/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;

public class avt
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        f f3 = avo2.mz();
        float f4 = f2 * f3.getWidth();
        float f5 = f2 * f3.getHeight();
        gI.e(0.0f, 0.0f, 0.0f, f5, f4, 0.0f, aCN2);
        gI.e(f3.getWidth(), f3.getHeight() - f5, f3.getWidth() - f4, f3.getHeight(), f3.getWidth(), f3.getHeight(), aCN2);
    }
}

