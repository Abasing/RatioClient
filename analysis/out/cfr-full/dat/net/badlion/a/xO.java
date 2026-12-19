/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.LC;
import net.badlion.a.aAn;
import net.badlion.a.xp;
import net.badlion.a.xq;

enum xo {
    NAME_ASC(LC.cW("A-Z"), new xp()),
    NAME_DESC(LC.cW("Z-A"), new xq());

    private final String name;
    private final Comparator<aAn> skinComparator;

    private xo(String string2, Comparator<aAn> comparator) {
        this.name = string2;
        this.skinComparator = comparator;
    }

    public String toString() {
        return LC.translate(this.name, new Object[0]);
    }

    public Comparator<aAn> skinComparator() {
        return this.skinComparator;
    }
}

