/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class fc
extends Event {
    private int qO;
    private char character;

    public fc(char c2, int n2) {
        super(a.GUI_KEY_PRESS);
        this.qO = n2;
        this.character = c2;
    }

    public char kN() {
        return this.character;
    }

    public int kO() {
        return this.qO;
    }
}

