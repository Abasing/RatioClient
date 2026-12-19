/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.OP;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fb
extends Event {
    public fb() {
        super(a.GUI_CLOSE_CONTAINER);
        OP.aEk = false;
    }
}

