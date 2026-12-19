/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cs {
    private static int cJp = 0;
    private static final Logger LOGGER = LogManager.getLogger(cs.class);

    public static void bDk() {
        cJp = Runtime.getRuntime().availableProcessors();
        if (cJp <= 1) {
            if (db.getInstance().fK().q("ofSmoothWorld", false).booleanValue()) {
                db.jk.setPriority(10);
                cs.iE(1);
                cs.I("Server thread", 1);
            } else {
                db.jk.setPriority(5);
                cs.iE(5);
                cs.I("Server thread", 5);
            }
        } else {
            db.jk.setPriority(10);
            cs.iE(5);
            cs.I("Server thread", 5);
        }
    }

    private static void iE(int n2) {
        db.getInstance().fH().LP().setPriority(n2);
        db.getInstance().fH().LT().setPriority(n2);
        db.getInstance().fH().LR().setPriority(n2);
        db.getInstance().fH().LQ().setPriority(n2);
        db.getInstance().fH().LU().setPriority(n2);
        db.getInstance().fH().LS().setPriority(n2);
    }

    private static void I(String string, int n2) {
        try {
            ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
            if (threadGroup == null) {
                return;
            }
            int n3 = (threadGroup.activeCount() + 10) * 2;
            Thread[] threadArray = new Thread[n3];
            threadGroup.enumerate(threadArray, false);
            for (int i2 = 0; i2 < threadArray.length; ++i2) {
                Thread thread = threadArray[i2];
                if (thread == null || !thread.getName().startsWith(string)) continue;
                thread.setPriority(n2);
            }
        }
        catch (Throwable throwable) {
            LOGGER.warn(throwable.getClass().getName() + ": " + throwable.getMessage());
        }
    }
}

