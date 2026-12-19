/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Queue;
import net.badlion.a.awo;

public class awp {
    private final Queue<awo> ckk = new ArrayDeque<awo>();

    public awo bkb() {
        if (!this.ckk.isEmpty()) {
            return this.ckk.poll();
        }
        return new awo(this);
    }

    public void cleanUp() {
        for (awo awo2 : this.ckk) {
            awo2.cleanUp();
        }
        this.ckk.clear();
    }

    void a(awo awo2) {
        this.ckk.add(awo2);
    }
}

