/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.avo;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.e;

public class avw
implements e {
    @Override
    public void a(avo avo2, float f2, aCN aCN2) {
        f f3 = avo2.mz();
        float f4 = f3.getWidth() * f2;
        float f5 = f3.getHeight() * f2;
        float f6 = (f3.getWidth() - f4) / 2.0f;
        float f7 = (f3.getHeight() - f5) / 2.0f;
        WJ wJ2 = db.getInstance().fo().Q(db.minecraft.lT().getPlayerUUID());
        db.iW.adZ();
        gI.a(f6, f7, f4, f5, 10.0f, 10.0f, 10.0f, 10.0f, WY.WHITE.getModColor(), true, true, wJ2, null, 0.125f, 0.125f, 0.25f, 0.25f);
        gI.a(f6, f7, f4, f5, 10.0f, 10.0f, 10.0f, 10.0f, WY.WHITE.getModColor(), true, true, wJ2, null, 0.625f, 0.125f, 0.75f, 0.25f);
    }
}

