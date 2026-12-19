/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum gw {
    CENTER(0),
    CENTER_TOP(2),
    CENTER_BOTTOM(1),
    CENTER_LEFT(4),
    CENTER_RIGHT(3),
    TOP_LEFT(6),
    BOTTOM_RIGHT(5),
    TOP_RIGHT(8),
    BOTTOM_LEFT(7);

    private gw oppositeCorner;
    private int opposite;

    private gw(int n3) {
        this.opposite = n3;
    }

    public gw getOpposite() {
        if (this.oppositeCorner == null) {
            this.oppositeCorner = gw.values()[this.opposite];
        }
        return this.oppositeCorner;
    }
}

