/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  bhq
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 */
package net.badlion.a;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import java.util.Queue;
import net.badlion.a.bM;
import net.badlion.a.bT;

public class bL
extends bho {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public ListenableFuture<Object> a(adf adf2, bfd bfd2, bht bht2, bhq bhq2) {
        if (ave.A().aJ()) {
            if (bqs.f()) {
                this.a(bfd2, bht2.b(adf2.ordinal()));
            } else {
                this.a(bfd2, ((bT)bht2).a(adf2, bhq2), bht2);
            }
            bfd2.c(0.0, 0.0, 0.0);
            return Futures.immediateFuture(null);
        }
        ListenableFutureTask listenableFutureTask = ListenableFutureTask.create((Runnable)new bM(this, adf2, bfd2, bht2, bhq2), null);
        Queue queue = this.h;
        synchronized (queue) {
            this.h.add(listenableFutureTask);
            return listenableFutureTask;
        }
    }
}

