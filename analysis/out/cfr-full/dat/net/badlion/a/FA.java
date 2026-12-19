/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fa
extends Event {
    private int qN;

    public fa(int n2) {
        super(a.GUI_CLICK_MOUSE);
        this.qN = n2;
    }

    public int kM() {
        return this.qN;
    }
}

