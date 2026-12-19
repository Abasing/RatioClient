/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBN;

@aBN
public class aGm {
    private int status;
    private int newSetting;
    private boolean showServerSetting;

    public aGm(int n2, int n3) {
        this.status = n2;
        this.newSetting = n3;
        this.showServerSetting = false;
    }

    public aGm(int n2, int n3, boolean bl2) {
        this.status = n2;
        this.newSetting = n3;
        this.showServerSetting = bl2;
    }

    public int getStatus() {
        return this.status;
    }

    public int bxE() {
        return this.newSetting;
    }

    public boolean bxF() {
        return this.showServerSetting;
    }
}

