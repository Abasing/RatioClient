/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.bb;
import net.badlion.a.bc;
import net.badlion.a.bd;

public class be {
    public static final be fw = new be();
    private HashMap<afh, bb> fx = new HashMap();

    public void a(afh afh2, bb bb2) {
        if (afh2 == null || bb2 == null) {
            return;
        }
        this.fx.put(afh2, bb2);
    }

    public bb e(afh afh2) {
        return this.fx.get(afh2);
    }

    static {
        fw.a(afi.bX, new bc());
        fw.a(afi.an, new bd());
        fw.a(afi.ax, new bd());
    }
}

