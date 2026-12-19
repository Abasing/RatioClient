/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.response;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aCU;

@aBN
public class b {
    private List<aCU> cosmetics = new ArrayList<aCU>();
    private List<Integer> latestProductIds = new ArrayList<Integer>();

    public b() {
        this.cosmetics = new ArrayList<aCU>();
    }

    public List<aCU> buK() {
        return this.cosmetics;
    }

    public List<Integer> bwQ() {
        return this.latestProductIds;
    }
}

