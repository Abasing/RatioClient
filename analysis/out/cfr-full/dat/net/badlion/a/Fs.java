/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fs
extends Event {
    private final double ra;
    private final double rb;

    public fs(double d2, double d3) {
        super(a.MOUSE_MOVE_POLL);
        this.ra = d2;
        this.rb = d3;
    }

    public double li() {
        return this.ra;
    }

    public double lj() {
        return this.rb;
    }
}

