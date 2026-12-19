/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bhp
implements Runnable {
    private static final Logger a = LogManager.getLogger();
    private final bho b;
    private final bfg c;

    public bhp(bho bho2) {
        this(bho2, null);
    }

    public bhp(bho bho2, bfg bfg2) {
        this.b = bho2;
        this.c = bfg2;
    }

    @Override
    public void run() {
        try {
            while (true) {
                this.a(this.b.d());
            }
        }
        catch (InterruptedException interruptedException) {
            a.debug("Stopping due to interrupt");
            return;
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Batching chunks");
            ave.A().a(ave.A().b(b2));
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void a(final bhn bhn22) throws InterruptedException {
        bhn22.f().lock();
        try {
            if (bhn22.a() != bhn.a.a) {
                if (!bhn22.h()) {
                    a.warn("Chunk render task was " + (Object)((Object)bhn22.a()) + " when I expected it to be pending; ignoring task");
                }
                return;
            }
            bhn22.a(bhn.a.b);
        }
        finally {
            bhn22.f().unlock();
        }
        pk pk2 = ave.A().ac();
        if (pk2 == null) {
            bhn22.e();
            return;
        }
        bhn22.a(this.b());
        float cfr_renamed_0 = (float)pk2.s;
        float cfr_renamed_2 = (float)pk2.t + pk2.aS();
        float cfr_renamed_4 = (float)pk2.u;
        bhn.b cfr_renamed_5 = bhn22.g();
        if (cfr_renamed_5 == bhn.b.a) {
            bhn22.b().b(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, bhn22);
        } else if (cfr_renamed_5 == bhn.b.b) {
            bhn22.b().a(cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, bhn22);
        }
        bhn22.f().lock();
        try {
            if (bhn22.a() != bhn.a.b) {
                if (!bhn22.h()) {
                    a.warn("Chunk render task was " + (Object)((Object)bhn22.a()) + " when I expected it to be compiling; aborting task");
                }
                this.b(bhn22);
                return;
            }
            bhn22.a(bhn.a.c);
        }
        finally {
            bhn22.f().unlock();
        }
        final bhq cfr_renamed_6 = bhn22.c();
        ArrayList cfr_renamed_7 = Lists.newArrayList();
        if (cfr_renamed_5 == bhn.b.a) {
            for (ListenableFuture listenableFuture : adf.values()) {
                if (!cfr_renamed_6.d((adf)listenableFuture)) continue;
                cfr_renamed_7.add(this.b.a((adf)listenableFuture, bhn22.d().a((adf)listenableFuture), bhn22.b(), cfr_renamed_6));
            }
        } else if (cfr_renamed_5 == bhn.b.b) {
            bhn bhn22;
            cfr_renamed_7.add(this.b.a(adf.d, bhn22.d().a(adf.d), bhn22.b(), cfr_renamed_6));
        }
        final ListenableFuture listenableFuture = Futures.allAsList((Iterable)cfr_renamed_7);
        bhn22.a(new Runnable(){

            @Override
            public void run() {
                listenableFuture.cancel(false);
            }
        });
        Futures.addCallback((ListenableFuture)listenableFuture, (FutureCallback)new FutureCallback<List<Object>>(){

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             */
            public void a(List<Object> list) {
                bhp.this.b(bhn22);
                bhn22.f().lock();
                try {
                    if (bhn22.a() != bhn.a.c) {
                        if (!bhn22.h()) {
                            a.warn("Chunk render task was " + (Object)((Object)bhn22.a()) + " when I expected it to be uploading; aborting task");
                        }
                        return;
                    }
                    bhn22.a(bhn.a.d);
                }
                finally {
                    bhn22.f().unlock();
                }
                bhn22.b().a(cfr_renamed_6);
            }

            public void onFailure(Throwable throwable) {
                bhp.this.b(bhn22);
                if (!(throwable instanceof CancellationException) && !(throwable instanceof InterruptedException)) {
                    ave.A().a(b.a(throwable, "Rendering chunk"));
                }
            }

            public /* synthetic */ void onSuccess(Object object) {
                this.a((List)object);
            }
        });
    }

    private bfg b() throws InterruptedException {
        return this.c != null ? this.c : this.b.c();
    }

    private void b(bhn bhn2) {
        if (this.c == null) {
            this.b.a(bhn2.d());
        }
    }
}

