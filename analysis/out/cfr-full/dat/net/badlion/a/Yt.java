/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IL;
import net.badlion.a.Kr;
import net.badlion.a.db;
import net.badlion.a.dz;
import net.badlion.a.yM;
import net.badlion.a.yQ;

public class yt
extends yM {
    public yt(String string) {
        this.g(yQ.Aj());
        IL iL2 = (IL)new IL("http://blcinternal/tutorial.html").a(new Kr(true, 1.0f), new Kr(false, 1.0f));
        iL2.a(new dz(string));
        this.p(iL2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

