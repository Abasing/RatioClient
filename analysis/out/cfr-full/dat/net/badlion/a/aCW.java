/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.adI;
import net.badlion.clientcommon.util.cm;

public class acw {
    private static final String PREFIX = "&6A&eT &8> &7";
    private String text;
    private String aVY;
    private String url;

    private acw(boolean bl2, String string, Object ... objectArray) {
        this.text = cm.q((bl2 ? PREFIX : "") + string, objectArray);
    }

    public static acw h(String string, Object ... objectArray) {
        return new acw(true, string, objectArray);
    }

    public static acw a(boolean bl2, String string, Object ... objectArray) {
        return new acw(bl2, string, objectArray);
    }

    public acw i(String string, Object ... objectArray) {
        this.url = cm.b(string, false, objectArray);
        return this;
    }

    public acw j(String string, Object ... objectArray) {
        this.aVY = cm.q(string, objectArray);
        return this;
    }

    public void send() {
        adI.f(this.text, this.url, this.aVY);
    }
}

