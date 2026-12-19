/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.transformer;

public class e {
    private String name;
    private String signature;

    public e(String string, String string2) {
        this.name = string;
        this.signature = string2;
    }

    public String getName() {
        return this.name;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void lS(String string) {
        this.signature = string;
    }

    public int hashCode() {
        int n2 = 7;
        n2 = 31 * n2 + this.name.hashCode();
        n2 = 31 * n2 + this.signature.hashCode();
        return n2;
    }

    public boolean equals(Object object) {
        return object instanceof e && ((e)object).name.equals(this.name) && ((e)object).signature.equals(this.signature);
    }
}

