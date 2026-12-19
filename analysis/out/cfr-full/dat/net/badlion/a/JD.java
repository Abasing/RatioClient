/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IL;
import net.badlion.a.Kp;
import net.badlion.a.Ks;
import net.badlion.a.db;
import net.badlion.a.yM;

public class jd
extends yM {
    public jd(int n2) {
        String string2 = "https://store.badlion.net/checkout/quick?productId=" + n2;
        IL iL2 = ((IL)((IL)new IL(string2).a(new Kp(1250.0f), new Kp(800.0f))).a(Ks.a.CENTER, Ks.a.CENTER)).g(() -> db.getInstance().fI().o(jd.class)).a((String string) -> {
            if (string.contains("/checkout/quick")) {
                return;
            }
            db.getInstance().fI().o(jd.class);
        });
        this.p(iL2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

