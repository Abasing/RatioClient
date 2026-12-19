/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  axo
 *  bfe
 *  bfz
 *  bhp
 *  bhq
 *  bhs
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import net.badlion.a.cM;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class bho {
    private static final Logger a = LogManager.getLogger();
    private static final ThreadFactory b = new ThreadFactoryBuilder().setNameFormat("Chunk Batcher %d").setDaemon(true).build();
    private final List<bhp> c;
    private final BlockingQueue<bhn> d;
    private final BlockingQueue<bfg> e;
    private final bfe f;
    private final bfz g;
    protected final Queue<ListenableFutureTask<?>> h;
    private bhp i;
    private final List<bfg> listPausedBuilders;

    public bho() {
        block4: {
            int n2;
            this.c = Lists.newArrayList();
            this.d = Queues.newArrayBlockingQueue((int)100);
            this.e = Queues.newArrayBlockingQueue((int)5);
            this.f = new bfe();
            this.g = new bfz();
            this.h = Queues.newArrayDeque();
            this.listPausedBuilders = Lists.newArrayList();
            for (n2 = 0; n2 < 2; ++n2) {
                bhp bhp2 = new bhp(this);
                Thread thread = b.newThread((Runnable)bhp2);
                thread.start();
                this.c.add(bhp2);
            }
            try {
                for (n2 = 0; n2 < 5; ++n2) {
                    this.e.add(new bfg());
                }
                this.i = new bhp(this, new bfg());
            }
            catch (OutOfMemoryError outOfMemoryError) {
                if (!db.getInstance().fC().ayv()) break block4;
                db.getInstance().fC().ayp();
                ave.A().a((axu)new axo());
            }
        }
    }

    public String a() {
        return String.format("pC: %03d, pU: %1d, aB: %1d", this.d.size(), this.h.size(), this.e.size());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(long l2) {
        long l3;
        boolean bl2;
        boolean bl3 = false;
        do {
            bl2 = false;
            Queue<ListenableFutureTask<?>> queue = this.h;
            synchronized (queue) {
                if (!this.h.isEmpty()) {
                    this.h.poll().run();
                    bl2 = true;
                    bl3 = true;
                }
            }
        } while (l2 != 0L && bl2 && (l3 = l2 - System.nanoTime()) >= 0L);
        return bl3;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean a(bht bht2) {
        boolean bl2;
        bht2.c().lock();
        try {
            final bhn bhn2 = bht2.d();
            bhn2.a(new Runnable(){

                @Override
                public void run() {
                    bho.this.d.remove(bhn2);
                }
            });
            boolean bl3 = this.d.offer(bhn2);
            if (!bl3) {
                bhn2.e();
            }
            bl2 = bl3;
        }
        finally {
            bht2.c().unlock();
        }
        return bl2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean b(bht bht2) {
        boolean bl2;
        bht2.c().lock();
        try {
            bhn bhn2 = bht2.d();
            try {
                this.i.a(bhn2);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
            bl2 = true;
        }
        finally {
            bht2.c().unlock();
        }
        return bl2;
    }

    public void b() {
        this.e();
        while (this.a(0L)) {
        }
        ArrayList arrayList = Lists.newArrayList();
        while (arrayList.size() != 5) {
            try {
                arrayList.add(this.c());
            }
            catch (InterruptedException interruptedException) {}
        }
        this.e.addAll(arrayList);
    }

    public void a(bfg bfg2) {
        this.e.add(bfg2);
    }

    public bfg c() {
        return this.e.take();
    }

    public bhn d() {
        return this.d.take();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean c(bht bht2) {
        boolean bl2;
        bht2.c().lock();
        try {
            final bhn bhn2 = bht2.e();
            if (bhn2 == null) {
                boolean bl3;
                boolean bl4 = bl3 = true;
                return bl4;
            }
            bhn2.a(new Runnable(){

                @Override
                public void run() {
                    bho.this.d.remove(bhn2);
                }
            });
            bl2 = this.d.offer(bhn2);
        }
        finally {
            bht2.c().unlock();
        }
        return bl2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ListenableFuture<Object> a(final adf adf2, final bfd bfd2, final bht bht2, final bhq bhq2) {
        if (ave.A().aJ()) {
            if (bqs.f()) {
                this.a(bfd2, bht2.b(adf2.ordinal()));
            } else {
                this.a(bfd2, ((bhs)bht2).a(adf2, bhq2), bht2);
            }
            bfd2.c(0.0, 0.0, 0.0);
            return Futures.immediateFuture(null);
        }
        ListenableFutureTask listenableFutureTask = ListenableFutureTask.create((Runnable)new Runnable(){

            @Override
            public void run() {
                bho.this.a(adf2, bfd2, bht2, bhq2);
            }
        }, null);
        Queue<ListenableFutureTask<?>> queue = this.h;
        synchronized (queue) {
            this.h.add(listenableFutureTask);
            return listenableFutureTask;
        }
    }

    protected void a(bfd bfd2, int n2, bht bht2) {
        GL11.glNewList((int)n2, (int)4864);
        bfl.E();
        bht2.f();
        this.f.a(bfd2);
        bfl.F();
        GL11.glEndList();
    }

    protected void a(bfd bfd2, bmt bmt2) {
        if (bfd2 instanceof cM && !cM.eQ()) {
            int[] nArray = ((cM)bfd2).faceVertexCount;
            bmt2.faceVertexCount = Arrays.copyOf(nArray, nArray.length);
        }
        this.g.a(bmt2);
        this.g.a(bfd2);
    }

    public void e() {
        while (!this.d.isEmpty()) {
            bhn bhn2 = (bhn)this.d.poll();
            if (bhn2 == null) continue;
            bhn2.e();
        }
    }

    public boolean hasChunkUpdates() {
        return this.d.isEmpty() && this.h.isEmpty();
    }

    public void pauseChunkUpdates() {
        while (this.listPausedBuilders.size() != 5) {
            try {
                this.a(Long.MAX_VALUE);
                bfg bfg2 = this.e.poll(100L, TimeUnit.MILLISECONDS);
                if (bfg2 == null) continue;
                this.listPausedBuilders.add(bfg2);
            }
            catch (InterruptedException interruptedException) {}
        }
    }

    public void resumeChunkUpdates() {
        this.e.addAll(this.listPausedBuilders);
        this.listPausedBuilders.clear();
    }
}

