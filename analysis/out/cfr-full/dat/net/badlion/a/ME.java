/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ae;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.yM;
import net.badlion.a.zu;

public class me
extends yM {
    public me() {
        Object t2 = ((Ae)new Ae(gP.zi).bT("premium-popup-main")).d(new zu[]{new AB("premium-popup").f(this::close), new AO("premium-popup", LC.b("Upgrade now!", new Object[0]))});
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

