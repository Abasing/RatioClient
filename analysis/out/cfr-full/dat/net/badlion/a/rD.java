/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;

public abstract class rD
extends qH {
    private final String ED;

    public rD() {
        this(db.eX() ? "lite" : "");
    }

    public rD(String string) {
        this.ED = string;
    }

    protected final void bp(String string) {
        Ab ab2 = (Ab)((Ab)new Ab().c("profile-modal-container", this.ED + "-profile-modal-container")).d(new zu[]{((Ab)new Ab().c("profile-modal-main-container", this.ED + "-profile-modal-main-container")).d(new zu[]{((Aa)new Aa(string, new zu[0]).bT(this.ED + "-profile-modal-header")).BU(), ((zt)new zt().c("profile-modal-content-container", this.ED + "-profile-modal-content-container")).l(this.vR())})});
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    public abstract Collection<zu<?>> vR();
}

