/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WJ;
import net.badlion.a.afs;
import net.badlion.a.db;

public class afr {
    private WJ bbu;
    private String bbv;
    private WJ bbw;
    private WJ bbx;
    private boolean bby;

    afr() {
    }

    public WJ axq() {
        if (this.bbu == null && !this.bby) {
            this.bby = true;
            db.minecraft.Vx().a(db.minecraft.lT(), new afs(this), true);
        }
        return this.bbu;
    }

    public String axr() {
        return this.bbv;
    }

    public WJ axs() {
        return this.bbw;
    }

    public WJ axt() {
        return this.bbx;
    }

    static /* synthetic */ WJ a(afr afr2, WJ wJ2) {
        afr2.bbu = wJ2;
        return afr2.bbu;
    }

    static /* synthetic */ String a(afr afr2, String string) {
        afr2.bbv = string;
        return afr2.bbv;
    }

    static /* synthetic */ String a(afr afr2) {
        return afr2.bbv;
    }

    static /* synthetic */ WJ b(afr afr2, WJ wJ2) {
        afr2.bbw = wJ2;
        return afr2.bbw;
    }

    static /* synthetic */ WJ c(afr afr2, WJ wJ2) {
        afr2.bbx = wJ2;
        return afr2.bbx;
    }
}

