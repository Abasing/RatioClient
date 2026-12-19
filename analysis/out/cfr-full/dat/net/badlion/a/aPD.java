/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.ape;

public class apd {
    private final String title;
    private final List<String> dH = new LinkedList<String>();
    private List<ape> aaB = new LinkedList<ape>();

    public apd(String string) {
        this.title = string;
    }

    public void iy(String string) {
        this.dH.add(string);
    }

    public void a(ape ape2) {
        this.aaB.add(ape2);
    }

    public int size() {
        return this.dH.size() + 1;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> aSy() {
        return this.dH;
    }

    public List<ape> aMh() {
        return this.aaB;
    }

    public void ao(List<ape> list) {
        this.aaB = list;
    }
}

