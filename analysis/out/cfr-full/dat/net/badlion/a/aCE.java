/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.ach;
import net.badlion.a.aci;
import net.badlion.a.acj;
import net.badlion.a.ack;
import net.badlion.a.acl;
import net.badlion.a.acm;

public enum ace {
    SETTINGS("settings", acl.class),
    LOCALE("locale", aci.class),
    LOGIN("login", acj.class),
    KEEP_ALIVE("keepalive", ach.class),
    TIP("tip", acm.class),
    LOGOUT("logout", ack.class);

    private final String endpoint;
    private final Class<?> replyClass;

    private ace(String string2, Class<?> clazz) {
        this.endpoint = string2;
        this.replyClass = clazz;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public Class<?> getReplyClass() {
        return this.replyClass;
    }
}

