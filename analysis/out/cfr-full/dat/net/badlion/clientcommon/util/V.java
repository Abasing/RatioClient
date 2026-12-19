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

public class v {
    private static final Logger LOGGER = LogManager.getLogger(v.class);
    private static final Object cDm = new Object();

    public static a mj(String string) {
        return new a(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void a(a a2) {
        if (!db.minecraft.isMainThread()) {
            Object object = cDm;
            synchronized (object) {
                if (a2.cDn) {
                    return;
                }
                a2.cDn = true;
            }
            LOGGER.fatal("Asynchronous {}!", (Object)a2.message, (Object)new RuntimeException("Stack trace"));
        }
    }

    public static final class b {
        public static final a cDo = v.mj("setWorldAndLoadRenders call");
        public static final a cDp = v.mj("mainThreadHeartbeat");
    }

    public static final class a {
        volatile boolean cDn;
        final String message;

        a(String string) {
            this.message = string;
        }
    }
}

