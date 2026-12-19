/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WY;
import net.badlion.a.asA;

public enum alL {
    SPAWN(WY.GREEN, true),
    NORMAL(WY.GRAY, false),
    PUZZLE(WY.DARK_PURPLE, false),
    MINIBOSS(WY.YELLOW, true),
    FAIRY(WY.LIGHT_PURPLE, true),
    BLOOD(WY.RED, true),
    TRAP(WY.GOLD, false),
    UNKNOWN(WY.GRAY, false),
    WITHER(WY.GRAY, false);

    private final boolean is0Secrets;
    private final WY chatColor;

    private alL(WY wY2, boolean bl2) {
        this.chatColor = wY2;
        this.is0Secrets = bl2;
    }

    public boolean is0Secrets() {
        return this.is0Secrets;
    }

    public WY getChatColor() {
        return this.chatColor;
    }

    public String toString() {
        return asA.kg(this.name());
    }
}

