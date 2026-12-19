/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.transformer;

public class d {
    private final String name;
    private final String outerName;
    private final String innerName;
    private final int access;

    public d(String string, String string2, String string3, int n2) {
        this.name = string;
        this.outerName = string2;
        this.innerName = string3;
        this.access = n2;
    }

    public String getName() {
        return this.name;
    }

    public String bzL() {
        return this.outerName;
    }

    public String bzM() {
        return this.innerName;
    }

    public int getAccess() {
        return this.access;
    }
}

