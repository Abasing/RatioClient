/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.clientcommon.util.co;

public class w
extends Thread {
    private int crV = 1;
    private co<Boolean> cDq;

    public w(co<Boolean> co2) {
        this.cDq = co2;
    }

    @Override
    public void run() {
        boolean bl2;
        while (!(bl2 = this.cDq.get().booleanValue())) {
            int n2 = this.ie(this.crV);
            try {
                Thread.sleep(n2 * 1000);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (n2 >= 210) continue;
            ++this.crV;
        }
    }

    private int ie(int n2) {
        if (n2 <= 1) {
            return n2;
        }
        int n3 = 1;
        int n4 = 1;
        for (int i2 = 2; i2 < n2; ++i2) {
            int n5 = n3;
            n3 += n4;
            n4 = n5;
        }
        return n3;
    }
}

