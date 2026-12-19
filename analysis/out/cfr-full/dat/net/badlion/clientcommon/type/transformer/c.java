/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.transformer;

public class c {
    private String name;
    private String type;

    public c(String string, String string2) {
        this.name = string;
        this.type = string2;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setType(String string) {
        this.type = string;
    }

    public int hashCode() {
        int n2 = 7;
        n2 = 31 * n2 + this.name.hashCode();
        n2 = 31 * n2 + this.type.hashCode();
        return n2;
    }

    public boolean equals(Object object) {
        return object instanceof c && ((c)object).name.equals(this.name) && ((c)object).type.equals(this.type);
    }
}

