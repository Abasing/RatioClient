/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UI;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fx
extends Event {
    private UI rl;
    private boolean rm;
    private boolean critical;

    public fx(UI uI2, boolean bl2, boolean bl3) {
        super(a.PLAYER_HIT_ENTITY);
        this.rl = uI2;
        this.rm = bl2;
        this.critical = bl3;
    }

    public UI lu() {
        return this.rl;
    }

    public boolean isCritical() {
        return this.critical;
    }

    public boolean lv() {
        return this.rm;
    }
}

