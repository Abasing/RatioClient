/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.BitSet;
import net.badlion.a.axU;

public class axW {
    private final BitSet cnt;
    private int index = 0;

    public axW(axU axU2) {
        int n2 = axU2.readInt();
        byte[] byArray = axU2.hv(n2);
        this.cnt = BitSet.valueOf(byArray);
    }

    public boolean read() {
        return this.cnt.get(this.index++);
    }
}

