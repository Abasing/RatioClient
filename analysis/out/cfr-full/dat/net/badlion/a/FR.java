/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.db;
import net.badlion.a.yQ;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fr
extends Event {
    private int hn = yQ.aD(db.minecraft.kY());
    private int ho = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());

    public fr() {
        super(a.MOUSE_EVENT);
    }

    public int kY() {
        return this.hn;
    }

    public int kZ() {
        return this.ho;
    }
}

