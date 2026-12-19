/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.ais;
import net.badlion.a.apk;
import net.badlion.a.db;

public class apg {
    private final apk bEU;
    private final String text;

    public apg(String string, apk apk2) {
        this.bEU = apk2;
        this.text = string;
    }

    public apk aSA() {
        return this.bEU;
    }

    public String getText() {
        return this.text;
    }

    public int getWidth() {
        int n2 = (int)ais.bhB.iC(this.text);
        if (this.bEU == apk.PLAYER && !db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arN()) {
            n2 += 10;
        }
        if (this.bEU == apk.TEXT) {
            n2 += 4;
        }
        return n2;
    }
}

