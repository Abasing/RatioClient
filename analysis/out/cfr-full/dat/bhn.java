/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bhq
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.agf;
import net.badlion.a.db;
import net.badlion.client.Wrapper;

public class bhn {
    private final bht a;
    private final ReentrantLock b = new ReentrantLock();
    private final List<Runnable> c = Lists.newArrayList();
    private final b d;
    private bfg e;
    private bhq f;
    private a g = bhn$a.a;
    private boolean h;

    public bhn(bht bht2, b b2) {
        this.a = bht2;
        this.d = b2;
    }

    public a a() {
        return this.g;
    }

    public bht b() {
        return this.a;
    }

    public bhq c() {
        return this.f;
    }

    public void a(bhq bhq2) {
        this.f = bhq2;
    }

    public bfg d() {
        return this.e;
    }

    public void a(bfg bfg2) {
        this.e = bfg2;
    }

    public void a(a a2) {
        this.b.lock();
        try {
            this.g = a2;
        }
        finally {
            this.b.unlock();
        }
    }

    public void e() {
        this.b.lock();
        try {
            if (this.d == bhn$b.a && this.g != bhn$a.d) {
                if (agf.aAa()) {
                    this.a.o = false;
                } else {
                    this.a.a(!db.getInstance().ft() || !Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().hasChunkBuildOptimizations18());
                }
            }
            this.h = true;
            this.g = bhn$a.d;
            for (Runnable runnable : this.c) {
                runnable.run();
            }
        }
        finally {
            this.b.unlock();
        }
    }

    public void a(Runnable runnable) {
        this.b.lock();
        try {
            this.c.add(runnable);
            if (this.h) {
                runnable.run();
            }
        }
        finally {
            this.b.unlock();
        }
    }

    public ReentrantLock f() {
        return this.b;
    }

    public b g() {
        return this.d;
    }

    public boolean h() {
        return this.h;
    }

    public static enum b {
        a,
        b;

    }

    public static enum a {
        a,
        b,
        c,
        d;

    }
}

