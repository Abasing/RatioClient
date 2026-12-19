/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;

@aBN
public class aGn {
    private String friendUuid;
    private int stateChange;
    private String serverIP;

    public aGn(String string, int n2, String string2) {
        this.friendUuid = string;
        this.stateChange = n2;
        this.serverIP = string2;
    }

    public aGn(String string, int n2) {
        this(string, n2, null);
    }

    public String bxG() {
        return this.friendUuid;
    }

    public int getStateChange() {
        return this.stateChange;
    }

    public String bfW() {
        return this.serverIP;
    }
}

