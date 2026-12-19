/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.regex.Pattern;

public class afm {
    private final Pattern bbc;
    private final String originalName;
    private final Pattern bbd;
    private final String bbe;

    public afm(Pattern pattern, String string, Pattern pattern2, String string2) {
        this.bbc = pattern;
        this.originalName = string;
        this.bbd = pattern2;
        this.bbe = string2;
    }

    public Pattern axk() {
        return this.bbc;
    }

    public String axl() {
        return this.originalName;
    }

    public Pattern axm() {
        return this.bbd;
    }

    public String axn() {
        return this.bbe;
    }
}

