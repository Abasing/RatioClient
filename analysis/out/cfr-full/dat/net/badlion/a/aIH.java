/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.afZ;

public class aih {
    private final long timestamp;
    private final afZ bgK;

    public aih(long l2, afZ afZ2) {
        this.timestamp = l2;
        this.bgK = afZ2;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public afZ aCj() {
        return this.bgK;
    }

    public String toString() {
        return "ReplayPacket(timestamp=" + this.timestamp + ", packet=" + this.bgK + ')';
    }
}

