/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.Xl;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fv
extends Event {
    private final UP ri;
    private final Xl rj;

    public fv(UP uP2, Xl xl2) {
        super(a.PLAYER_DEATH);
        this.ri = uP2;
        this.rj = xl2;
    }

    public UP ls() {
        return this.ri;
    }

    public Xl lt() {
        return this.rj;
    }
}

