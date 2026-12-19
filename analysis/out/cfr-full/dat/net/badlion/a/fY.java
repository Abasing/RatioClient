/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fy
extends Event {
    private final UI qw;

    public fy(UI uI2) {
        super(a.PLAYER_TELEPORT);
        this.qw = uI2;
    }

    public UI kw() {
        return this.qw;
    }
}

