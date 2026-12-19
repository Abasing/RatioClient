/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fh
extends Event {
    private final String gameType;

    public fh(String string) {
        super(a.HYPIXEL_GAME_START);
        this.gameType = string;
    }

    public String kP() {
        return this.gameType;
    }
}

