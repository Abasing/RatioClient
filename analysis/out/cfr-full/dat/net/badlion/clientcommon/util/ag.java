/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import net.badlion.clientcommon.util.aB;
import net.badlion.clientcommon.util.aC;
import net.badlion.clientcommon.util.ac;
import net.badlion.clientcommon.util.ah;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ag<V>
extends FutureTask<V> {
    private static final Logger LOGGER = LogManager.getLogger(ag.class);
    private final List<aB<V>> cEF = new ArrayList<aB<V>>();
    private volatile V value;
    private volatile Throwable cEG;

    public ag(@NotNull Callable<V> callable) {
        super(callable);
    }

    public ag(@NotNull Runnable runnable, @Nullable V v2) {
        super(runnable, v2);
    }

    public ag() {
        super(aC.bBx());
    }

    @Override
    public final void set(V v2) {
        this.value = v2;
        super.set(v2);
    }

    @Override
    public final void setException(Throwable throwable) {
        this.cEG = throwable;
        super.setException(throwable);
    }

    @Override
    protected void done() {
        super.done();
        this.bBd();
    }

    public final V getNow(V v2) {
        return this.cEG != null ? v2 : this.value;
    }

    public final ag<Void> U(Runnable runnable) {
        ag<Void> ag2 = new ag<Void>();
        this.a(new c(ag2, runnable));
        return ag2;
    }

    public final ag<Void> f(ac<V> ac2) {
        ag<Void> ag2 = new ag<Void>();
        this.a(new a(ag2, ac2, null));
        return ag2;
    }

    public final <U> ag<U> b(Function<? super V, ? extends U> function) {
        ag<V> ag2 = new ag<V>();
        this.a(new b<V, U>(ag2, function));
        return ag2;
    }

    public final ag<V> c(Function<Throwable, ? extends V> function) {
        ag<V> ag2 = new ag<V>();
        this.a(new d<V>(ag2, function));
        return ag2;
    }

    public final synchronized ag<V> a(aB<V> aB2) {
        if (this.isDone()) {
            this.b(aB2);
        } else {
            this.cEF.add(aB2);
        }
        return this;
    }

    private synchronized void bBd() {
        List<aB<V>> list = this.cEF;
        if (!list.isEmpty()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.b(list.get(i2));
            }
            list.clear();
        }
    }

    private void b(aB<V> aB2) {
        try {
            aB2.a(this.value, this.cEG);
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to fire listener {}", aB2, (Object)throwable);
        }
    }

    public static <V> ag<V> N(V v2) {
        ag<V> ag2 = new ag<V>();
        ag2.set(v2);
        return ag2;
    }

    public static <V> ag<V> a(Throwable throwable) {
        ag<V> ag2 = new ag<V>();
        ag2.setException(throwable);
        return ag2;
    }

    private static final class b<V, U>
    implements aB<V> {
        private final ag<U> cEH;
        private final Function<? super V, ? extends U> cEI;

        b(ag<U> ag2, Function<? super V, ? extends U> function) {
            this.cEH = ag2;
            this.cEI = function;
        }

        @Override
        public void a(V v2, Throwable throwable) {
            ag<U> ag2 = this.cEH;
            if (throwable == null) {
                try {
                    ag2.set(this.cEI.apply(v2));
                    return;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                }
            }
            ag2.setException(throwable);
        }
    }

    private static final class a<V>
    implements aB<V> {
        private final ag<Void> cEH;
        private final ac<V> cBI;

        private a(ag<Void> ag2, ac<V> ac2) {
            this.cEH = ag2;
            this.cBI = ac2;
        }

        @Override
        public void a(V v2, Throwable throwable) {
            ag<Void> ag2 = this.cEH;
            if (throwable == null) {
                try {
                    this.cBI.accept(v2);
                    ag2.set(null);
                    return;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                }
            }
            ag2.setException(throwable);
        }

        /* synthetic */ a(ag ag2, ac ac2, ah ah2) {
            this(ag2, ac2);
        }
    }

    private static final class c<V>
    implements aB<V> {
        private final ag<Void> cEH;
        private final Runnable cEJ;

        c(ag<Void> ag2, Runnable runnable) {
            this.cEH = ag2;
            this.cEJ = runnable;
        }

        @Override
        public void a(V v2, Throwable throwable) {
            ag<Void> ag2 = this.cEH;
            if (throwable == null) {
                try {
                    this.cEJ.run();
                    ag2.set(null);
                    return;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                }
            }
            ag2.setException(throwable);
        }
    }

    private static final class d<V>
    implements aB<V> {
        private final ag<V> cEH;
        private final Function<Throwable, ? extends V> cEK;

        d(ag<V> ag2, Function<Throwable, ? extends V> function) {
            this.cEH = ag2;
            this.cEK = function;
        }

        @Override
        public void a(V object, Throwable throwable) {
            ag<V> ag2 = this.cEH;
            if (throwable != null) {
                object = this.cEK.apply((Object)throwable);
            }
            ag2.set(object);
        }
    }
}

