/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fl
extends Event {
    private final int slot;

    public fl(int n2) {
        super(a.ITEM_DROP);
        this.slot = n2;
    }

    public int kW() {
        return this.slot;
    }
}

