/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.event;

import net.badlion.a.aBP;
import net.badlion.clientcommon.event.a;

@aBP
public class Event {
    private final a eventType;
    private boolean cancelled;

    public Event(a a2) {
        this.eventType = a2;
    }

    public a getEventType() {
        return this.eventType;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public void setCancelled(boolean bl2) {
        this.cancelled = bl2;
    }
}

