/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Vg;
import net.badlion.a.axf;
import net.badlion.a.axp;
import net.badlion.a.db;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class axo
extends axp {
    private final String itemName;
    private final int count;

    public axo(axf axf2, String string, String string2, int n2) {
        super(axf2, string, a.TICK_EVENT);
        this.itemName = string2;
        this.count = n2;
    }

    @Override
    protected void f(Event event) {
        for (Vg vg2 : db.minecraft.UP().YF().getContents()) {
            if (vg2.getStackSize() < this.count || !this.itemName.equals(vg2.aaF())) continue;
            this.complete();
            return;
        }
    }
}

