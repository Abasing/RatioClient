/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.OP;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fd
extends Event {
    public fd() {
        super(a.GUI_OPEN_CONTAINER);
        OP.aEk = true;
    }
}

