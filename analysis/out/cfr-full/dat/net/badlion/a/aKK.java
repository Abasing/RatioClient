/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.Vg;
import net.badlion.a.amR;

public class akk {
    private final boolean bqZ;
    private final boolean bra;
    private final int brb;
    private final Map<String, amR> brc;

    akk(boolean bl2, boolean bl3, int n2, Map<String, amR> map) {
        this.bqZ = bl2;
        this.bra = bl3;
        this.brb = n2;
        this.brc = map;
    }

    public boolean aIm() {
        return this.bqZ;
    }

    public boolean isSatisfied() {
        return this.bra;
    }

    public boolean N(Vg vg2) {
        amR amR2 = this.brc.get(vg2.getDisplayName());
        if (amR2 != null) {
            return vg2.getStackSize() <= amR2.aOy();
        }
        return vg2.getStackSize() <= this.brb;
    }
}

