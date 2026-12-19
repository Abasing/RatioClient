/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Date;

public class aAi {
    private final String skinName;
    private final Date cpW;
    private final String cpX;
    private final a cpY;
    private int id;

    public aAi(String string, Date date, String string2, a a2, int n2) {
        this.skinName = string;
        this.cpW = date;
        this.cpX = string2;
        this.cpY = a2;
        this.id = n2;
    }

    public String getSkinName() {
        return this.skinName;
    }

    public Date boV() {
        return this.cpW;
    }

    public String boW() {
        return this.cpX;
    }

    public a boX() {
        return this.cpY;
    }

    public int getId() {
        return this.id;
    }

    public static enum a {
        APPROVED,
        PENDING,
        DENIED;

    }
}

