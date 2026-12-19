/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.util.List;
import java.util.Optional;
import net.badlion.a.UP;
import net.badlion.a.aCU;
import net.badlion.a.aCX;
import net.badlion.a.aDh;
import net.badlion.a.aNH;
import net.badlion.a.db;

public final class a {
    private a() {
    }

    public static void a(UP uP2, aDh.a a2) {
        aCX aCX2 = db.getInstance().eY();
        List<aCU> list = aCX2.bsd();
        if (list == null) {
            return;
        }
        Optional<aCU> optional = list.stream().filter(aCU2 -> aCU2.brv().equals((Object)aNH.ARM_BAND)).findFirst();
        if (!optional.isPresent()) {
            return;
        }
        aCU aCU3 = optional.get();
        if (aCU3.brH().bua() != a2) {
            return;
        }
        aCX2.bsq().a(uP2, aCU3, a2);
        db.minecraft.UM().q(uP2.Zu());
    }
}

