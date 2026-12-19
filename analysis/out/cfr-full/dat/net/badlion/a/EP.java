/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;

public class eP
extends Event {
    private String qH;

    public eP(String string) {
        super(a.CHAT_SENT);
        this.qH = string;
    }

    public String kH() {
        return this.qH;
    }

    public void am(String string) {
        this.qH = string;
    }

    public boolean ku() {
        return this.isCancelled() || this.qH == null || this.qH.trim().isEmpty();
    }
}

