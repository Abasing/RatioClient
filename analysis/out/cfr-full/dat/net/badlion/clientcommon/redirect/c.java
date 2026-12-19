/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.redirect;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class c<T>
implements Runnable {
    T cpT;
    public volatile boolean bBB = false;
    Callable<T> task;

    public c(Callable<T> callable) {
        this.task = callable;
    }

    public c(Runnable runnable, T t2) {
        this.task = Executors.callable(runnable, t2);
        this.cpT = t2;
    }

    @Override
    public void run() {
        try {
            this.cpT = this.task.call();
            this.bBB = true;
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public boolean isDone() {
        return this.bBB;
    }

    public T get() {
        return this.cpT;
    }
}

