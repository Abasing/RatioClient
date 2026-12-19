/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fp
extends Event {
    private final int qO;
    private boolean qU;
    private final boolean qV;
    private final boolean qW;
    private final boolean qX;

    public fp(int n2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        super(a.KEY_PRESS);
        this.qO = n2;
        this.qU = bl2;
        this.qV = bl3;
        this.qW = bl4;
        this.qX = bl5;
    }

    public int kO() {
        return this.qO;
    }

    public void setPressed(boolean bl2) {
        this.qU = bl2;
    }

    public boolean isPressed() {
        return this.qU;
    }

    public boolean lc() {
        return this.qV;
    }

    public boolean ld() {
        return this.qW;
    }

    public boolean le() {
        return this.qX;
    }
}

