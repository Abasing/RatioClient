/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aS;

public class aBv
implements Runnable {
    private ConcurrentLinkedQueue<aS> crE = new ConcurrentLinkedQueue();

    public void a(aS aS2) {
        this.crE.add(aS2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Thread.currentThread().setName("CTOS Worker Thread");
        try {
            while (true) {
                Object object;
                if (this.crE.size() <= 0) {
                    object = this;
                    synchronized (object) {
                        this.wait(100L);
                    }
                }
                if (this.crE.size() <= 0) continue;
                object = this.crE.poll();
                if (object != null) {
                    db.getInstance().getWrapper().sendClientToServerComparisonHash(((aS)object).getHash(), ((aS)object).getIndex());
                    continue;
                }
                System.exit(0);
            }
        }
        catch (InterruptedException interruptedException) {
            System.exit(0);
            return;
        }
    }
}

