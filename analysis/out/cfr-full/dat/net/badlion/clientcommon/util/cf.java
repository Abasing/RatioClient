/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.concurrent.TimeUnit;

public class cf {
    private long cJg = -1L;
    private long cJh;

    public cf(long l2, TimeUnit timeUnit) {
        this.b(l2, timeUnit);
    }

    public void b(long l2, TimeUnit timeUnit) {
        this.cJh = timeUnit.toMillis(l2);
    }

    public boolean aGZ() {
        if (this.bDa()) {
            this.bDb();
            return true;
        }
        return false;
    }

    public boolean bDa() {
        long l2 = System.currentTimeMillis();
        return l2 - this.cJg >= this.cJh;
    }

    public void bDb() {
        this.cJg = System.currentTimeMillis();
    }

    public void reset() {
        this.cJg = -1L;
    }
}

