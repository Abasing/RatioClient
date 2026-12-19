/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;

public class avq
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        f f3 = avo2.mz();
        float f4 = f3.getWidth() * f2;
        float f5 = f3.getHeight() * f2;
        gI.a(0.0f, 0.0f, f4 / 2.0f, f3.getHeight(), aCN2);
        gI.a(f3.getWidth() - f4 / 2.0f, 0.0f, f4 / 2.0f, f3.getHeight(), aCN2);
        gI.a(f4 / 2.0f, 0.0f, f3.getWidth() - f4, f5 / 2.0f, aCN2);
        gI.a(f4 / 2.0f, f3.getHeight() - f5 / 2.0f, f3.getWidth() - f4, f5 / 2.0f, aCN2);
    }
}

