/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WY;

public class apm
implements Comparable<apm> {
    private String Nb;
    private String effect;
    private int bFt;

    public apm(String string, String string2) {
        this.effect = string;
        this.Nb = string2;
        String[] stringArray = string2.split(":");
        this.bFt = 0;
        for (int i2 = stringArray.length; i2 > 0; --i2) {
            this.bFt = (int)((double)this.bFt + (double)Integer.parseInt(stringArray[i2 - 1]) * Math.pow(60.0, stringArray.length - i2));
        }
    }

    public void iH(String string) {
        this.effect = string;
    }

    public String aSM() {
        return this.effect;
    }

    public String aSN() {
        return "\u00a7r" + this.Nb;
    }

    public int aSO() {
        return this.bFt;
    }

    public int a(apm apm2) {
        int n2 = apm2.aSO() - this.aSO();
        if (Math.abs(n2) <= 1) {
            return WY.getTextWithoutFormattingCodes(apm2.aSM()).compareTo(WY.getTextWithoutFormattingCodes(this.aSM()));
        }
        return n2;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((apm)object);
    }
}

