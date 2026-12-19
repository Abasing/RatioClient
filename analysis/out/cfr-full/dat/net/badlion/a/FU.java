/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fu
extends Event {
    private final UI rh;

    public fu(UI uI2) {
        super(a.PICK_ITEM);
        this.rh = uI2;
    }

    public UI kw() {
        return this.rh;
    }

    public int lr() {
        return this.rh.Wy();
    }
}

