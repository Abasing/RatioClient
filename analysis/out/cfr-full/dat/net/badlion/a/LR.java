/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.Ls;

public class Lr {
    private static final Map<String, a> arB = new HashMap<String, a>();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void cP(String string) {
        a a2;
        Map<String, a> map = arB;
        synchronized (map) {
            a2 = arB.get(string);
            if (a2 == null) {
                a2 = new a(new ReentrantLock(true), null);
                arB.put(string, a2);
            }
            a2.arD.add(Thread.currentThread());
        }
        a2.arC.lock();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void cQ(String string) {
        a a2;
        Map<String, a> map = arB;
        synchronized (map) {
            a2 = arB.get(string);
            if (a2 == null) {
                return;
            }
            a2.arD.remove(Thread.currentThread());
            if (a2.arD.isEmpty()) {
                arB.remove(string);
            }
        }
        a2.arC.unlock();
    }

    public static AutoCloseable cR(String string) {
        Lr.cP(string);
        return () -> Lr.cQ(string);
    }

    private static class a {
        private final ReentrantLock arC;
        private final List<Thread> arD;

        private a(ReentrantLock reentrantLock) {
            this.arC = reentrantLock;
            this.arD = new ArrayList<Thread>(1);
        }

        /* synthetic */ a(ReentrantLock reentrantLock, Ls ls2) {
            this(reentrantLock);
        }
    }
}

