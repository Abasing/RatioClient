/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public interface Ww {
    public String getPlayerName();

    default public String agh() {
        return this.getPlayerName();
    }

    public int getValue();

    public void setValue(int var1);
}

