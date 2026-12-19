/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fm
extends Event {
    private final int slot;

    public fm(int n2) {
        super(a.OFFHAND_SWAP);
        this.slot = n2;
    }

    public int kW() {
        return this.slot;
    }
}

