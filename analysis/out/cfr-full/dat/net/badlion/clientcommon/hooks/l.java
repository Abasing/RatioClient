/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.util.List;
import net.badlion.a.UP;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aFq;
import net.badlion.a.aNH;
import net.badlion.a.db;

public final class l {
    public static void a(UP uP2, float f2, float f3, float f4) {
        aCX aCX2 = db.getInstance().eY();
        List<aCU> list = aCX2.a(uP2.WI(), aNH.PROJECTILE);
        if (list == null || list.isEmpty()) {
            return;
        }
        aCU aCU2 = list.get(0);
        aFq aFq2 = db.getInstance().eY().bsN();
        aFq2.o(new aFq.a(aCU2, uP2.Zr(), f2, f3, f4));
    }
}

