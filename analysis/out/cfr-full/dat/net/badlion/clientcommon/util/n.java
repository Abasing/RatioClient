/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import com.sun.management.ThreadMXBean;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.List;

public final class n
implements Runnable {
    private static final long cCV = 2000L;
    private long cCW;
    private long cCX = -1L;
    private Thread cCY;
    private final long cCZ;
    private final MemoryMXBean cDa;
    private final ThreadMXBean cDb;
    private final List<GarbageCollectorMXBean> cDc;

    private n(long l2) {
        this.cCZ = l2;
        this.cDa = ManagementFactory.getMemoryMXBean();
        this.cDb = (ThreadMXBean)ManagementFactory.getThreadMXBean();
        this.cDc = ManagementFactory.getGarbageCollectorMXBeans();
    }

    @Override
    public void run() {
        long l2 = 0L;
        long l3 = -1L;
        long l4 = -1L;
        long l5 = -1L;
        try {
            while (true) {
                long l6 = System.currentTimeMillis();
                double d2 = 1000.0 / (double)(l6 - l2);
                long l7 = this.bAm();
                long l8 = this.bAn();
                long l9 = l7 - l3;
                long l10 = this.bAo();
                long l11 = l10 - l5;
                if (l2 != 0L) {
                    if (l8 == l4 && l9 >= 0L) {
                        this.cCW = Math.round((double)l9 * d2);
                    } else if ((l10 | l5 | l11) >= 0L) {
                        this.cCW = Math.round((double)l11 * d2);
                    }
                }
                Thread.sleep(this.cCZ);
                l2 = l6;
                l3 = l7;
                l4 = l8;
                l5 = l10;
            }
        }
        catch (InterruptedException interruptedException) {
            return;
        }
    }

    public long bAj() {
        return this.cCW;
    }

    public Thread bAk() {
        long l2 = this.cCX;
        if (l2 == -1L) {
            return null;
        }
        Thread thread = this.cCY;
        if (thread == null) {
            if (l2 == -2L) {
                return null;
            }
            for (Thread thread2 : Thread.getAllStackTraces().keySet()) {
                if (l2 != thread2.getId()) continue;
                thread = thread2;
                break;
            }
            if (thread == null) {
                this.cCX = -2L;
            }
            this.cCY = thread;
        }
        return thread;
    }

    public static n aE(long l2) {
        return new n(l2);
    }

    public static n bAl() {
        return n.aE(2000L);
    }

    private long bAm() {
        return this.cDa.getHeapMemoryUsage().getUsed();
    }

    private long bAn() {
        long l2 = 0L;
        List<GarbageCollectorMXBean> list = this.cDc;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            l2 += list.get(i2).getCollectionCount();
        }
        return l2;
    }

    private long bAo() {
        ThreadMXBean threadMXBean = this.cDb;
        long[] lArray = threadMXBean.getAllThreadIds();
        long[] lArray2 = threadMXBean.getThreadAllocatedBytes(lArray);
        long l2 = 0L;
        long l3 = Long.MIN_VALUE;
        long l4 = 0L;
        int n2 = lArray2.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            long l5 = lArray2[i2];
            l2 += l5;
            if (l5 <= l3) continue;
            l3 = l5;
            l4 = lArray[i2];
        }
        if (this.cCX != l4) {
            this.cCX = l4;
            this.cCY = null;
        }
        return l2;
    }
}

