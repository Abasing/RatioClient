/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.lang.management.ManagementFactory;
import java.lang.management.MonitorInfo;
import java.lang.management.ThreadInfo;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class z
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(z.class);
    private static z cDu;
    private static final long cDv;
    private static final long cDw;
    private final long cDx;
    private long cDy = 0L;
    private volatile long lastTick;
    private volatile boolean cDz;

    private z(long l2) {
        super("Badlion Watchdog Thread");
        this.cDx = l2;
    }

    public static void doStart() {
        if (cDu == null) {
            cDu = new z(Thread.currentThread().getId());
            if (db.getInstance().getWrapper().getBlcVersion().contains("TEST") || db.getInstance().getWrapper().getBlcVersion().contains("CUSTOM")) {
                cDu.start();
            }
        }
    }

    public static void tick() {
        if (cDu != null) {
            z.cDu.lastTick = System.currentTimeMillis();
        }
    }

    public static void doStop() {
        if (cDu != null) {
            z.cDu.cDz = true;
        }
    }

    @Override
    public void run() {
        while (!this.cDz) {
            long l2 = System.currentTimeMillis();
            if (this.lastTick != 0L && l2 > this.lastTick + cDv && l2 - this.cDy > cDw) {
                int n2;
                int n3;
                Object[] objectArray;
                this.cDy = System.currentTimeMillis();
                LOGGER.error("A lag spike on the main thread has been detected!");
                LOGGER.error("Details of the hang are below");
                LOGGER.error("Current Thread State:");
                ThreadInfo threadInfo = ManagementFactory.getThreadMXBean().getThreadInfo(this.cDx, Integer.MAX_VALUE);
                ThreadInfo threadInfo2 = null;
                Thread thread = null;
                if (db.getInstance().fr().is1_17AndUp() && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getMultiCoreOptimization().getValue().booleanValue()) {
                    objectArray = Thread.currentThread().getThreadGroup();
                    n3 = objectArray.activeCount();
                    Thread[] threadArray = new Thread[n3];
                    int n4 = objectArray.enumerate(threadArray);
                    for (n2 = 0; n2 < n4; ++n2) {
                        Thread thread2 = threadArray[n2];
                        if (!thread2.getName().equals("RenderThread Logic")) continue;
                        thread = thread2;
                        break;
                    }
                    if (thread != null) {
                        threadInfo2 = ManagementFactory.getThreadMXBean().getThreadInfo(thread.getId());
                    }
                }
                LOGGER.error("------------------------------");
                LOGGER.error("Current Thread: {}", (Object)threadInfo.getThreadName());
                LOGGER.error("\tPID: {} | Suspended: {} | Native: {} | State: {}, Locked: {}", (Object)threadInfo.getThreadId(), (Object)threadInfo.isSuspended(), (Object)threadInfo.isInNative(), (Object)threadInfo.getThreadState(), (Object)threadInfo.getLockName());
                if (threadInfo.getLockedMonitors().length != 0) {
                    LOGGER.error("\tThread is waiting on monitor(s):");
                    for (MonitorInfo monitorInfo : threadInfo.getLockedMonitors()) {
                        LOGGER.error("\t\tLocked on: {}", (Object)monitorInfo.getLockedStackFrame());
                    }
                }
                LOGGER.error("\tStack:");
                objectArray = threadInfo.getStackTrace();
                n3 = 0;
                boolean bl2 = false;
                if (threadInfo2 != null) {
                    StackTraceElement[] stackTraceElementArray;
                    for (StackTraceElement stackTraceElement : stackTraceElementArray = threadInfo2.getStackTrace()) {
                        String string = stackTraceElement.toString();
                        if (string.contains("RenderThread.addTask")) {
                            n3 = 1;
                            continue;
                        }
                        if (!string.contains("<clinit>")) continue;
                        bl2 = true;
                    }
                }
                Object[] objectArray2 = objectArray;
                n2 = objectArray2.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    Object object = objectArray2[i2];
                    LOGGER.error("\t\t{}", object);
                }
                LOGGER.error("------------------------------");
                if (n3 != 0 && bl2) {
                    LOGGER.error("OpenGL in static context resulting a class loading lock.");
                }
                LOGGER.error("------------------------------");
            }
            try {
                Thread.sleep(1L);
            }
            catch (InterruptedException interruptedException) {
                this.interrupt();
            }
        }
    }

    static {
        cDv = Long.getLong("BADLION_WATCHDOG_TIMEOUT_PERIOD", 500L);
        cDw = Long.getLong("BADLION_WATCHDOG_PRINT_TIME_PERIOD", 3000L);
    }
}

