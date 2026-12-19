/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.apd;

public class ape {
    private final apd bET;
    private final List<String> dH = new LinkedList<String>();

    public ape(apd apd2) {
        this.bET = apd2;
    }

    public void iy(String string) {
        this.dH.add(string);
    }

    public int size() {
        return this.dH.size();
    }

    public apd aSz() {
        return this.bET;
    }

    public List<String> aSy() {
        return this.dH;
    }
}

