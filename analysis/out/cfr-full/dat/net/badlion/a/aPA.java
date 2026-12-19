/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.badlion.a.UP;
import net.badlion.a.apb;

public abstract class apa {
    private final Set<String> bEQ;
    private final Cache<UP, apb> bER;

    protected apa(String ... stringArray) {
        this.bEQ = ImmutableSet.copyOf((Object[])stringArray);
        this.bER = Caffeine.newBuilder().expireAfterAccess(30L, TimeUnit.SECONDS).build();
    }

    protected boolean isEnabled() {
        return true;
    }

    protected boolean o(UP uP2) {
        return true;
    }

    public final void a(UP uP2, double d2, double d3, double d4) {
        if (this.o(uP2)) {
            apb apb2 = (apb)this.bER.getIfPresent((Object)uP2);
            if (apb2 == null) {
                apb2 = new apb();
            }
            this.bER.put((Object)uP2, (Object)apb2);
            apb2.S(d2, d3, d4);
        }
    }

    public final boolean a(String string, double d2, double d3, double d4) {
        if (!this.isEnabled() || !this.bEQ.contains(string)) {
            return true;
        }
        for (apb apb2 : this.bER.asMap().values()) {
            if (!apb2.i(d2, d3, d4, 0.5)) continue;
            return false;
        }
        for (apb apb2 : this.bER.asMap().values()) {
            if (!apb2.i(d2, d3, d4, 0.5)) continue;
            return false;
        }
        return true;
    }
}

