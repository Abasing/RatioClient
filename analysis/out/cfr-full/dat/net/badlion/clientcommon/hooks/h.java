/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.WF;
import net.badlion.a.db;
import net.badlion.a.yQ;
import net.badlion.a.zh;

public class h {
    public static boolean KT() {
        yQ yQ2 = db.getInstance().fI();
        zh zh2 = yQ2.zY();
        if (zh2 != null) {
            boolean bl2;
            int n2 = 0;
            int n3 = 0;
            int n4 = db.minecraft.UH();
            int n5 = db.minecraft.UI();
            float f2 = 2.0f;
            boolean bl3 = bl2 = db.minecraft.Vv().getId() == -1 || WF.aic() || WF.aie();
            if (zh2.AD() && !bl2) {
                zh2.b(db.minecraft.Vv().getId(), n2, n3, n4, n5);
                zh2.an(f2);
                zh2.c(db.minecraft.Vv().getId(), n2, n3, n4, n5);
            } else {
                zh2.a(f2, n2, n3, n4, n5);
            }
            return true;
        }
        return false;
    }
}

