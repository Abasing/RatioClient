/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.tr;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;

public abstract class tq
extends yM {
    public tq() {
        this.aM(true);
    }

    protected final void setup() {
        zt zt2 = (zt)((zt)new zt().bT("replay-common-menu-container")).d(new zu[]{((Ab)new Ab().bT("replay-common-menu-main-container")).d(new zu[]{new Aa(LC.b("Create Preset", new Object[0]), new zu[0]).d(new tr(this)), ((zt)new zt().bT("replay-common-menu-content-container")).l(this.wE())})});
        this.p(zt2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    protected abstract Collection<zu<?>> wE();
}

