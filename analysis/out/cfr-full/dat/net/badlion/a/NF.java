/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.IL;
import net.badlion.a.Kr;
import net.badlion.a.db;
import net.badlion.a.yM;

public class nf
extends yM {
    public nf() {
        IL iL2 = (IL)new IL("http://blcinternal/settings.html").a(new Kr(true, 1.0f), new Kr(false, 1.0f));
        this.p(iL2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

