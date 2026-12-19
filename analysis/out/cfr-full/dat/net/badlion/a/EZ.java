/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.eD;

public class ez {
    public ArrayList<eD> pD = new ArrayList();

    public int ke() {
        int n2 = 0;
        for (eD eD2 : this.pD) {
            n2 = Math.max(n2, eD2.ke());
        }
        return n2;
    }
}

