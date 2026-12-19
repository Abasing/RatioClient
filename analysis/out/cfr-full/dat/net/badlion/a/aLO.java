/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.At;
import net.badlion.a.FH;
import net.badlion.a.YM;
import net.badlion.a.YN;
import net.badlion.a.YQ;
import net.badlion.a.YR;
import net.badlion.a.Yq;
import net.badlion.a.aln;
import net.badlion.a.db;
import net.badlion.a.nd;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class alo<V>
extends YN<alo<V>, V> {
    private static final Map<String, MutableBoolean> buS = new HashMap<String, MutableBoolean>();
    private final List<YM> elements;
    private final YN buT;
    private final String label;
    private final Runnable buP;
    private MutableBoolean buN;

    public alo(String string, String string2, Runnable runnable) {
        this(string, string2, runnable, null);
    }

    public alo(String string2, String string3, Runnable runnable, String string4) {
        this(string2, buS.computeIfAbsent(string3, string -> new MutableBoolean()), runnable, string4);
    }

    public alo(String string, MutableBoolean mutableBoolean, Runnable runnable) {
        this(string, mutableBoolean, runnable, null);
    }

    public alo(String string, MutableBoolean mutableBoolean, Runnable runnable, String string2) {
        super(string, string2);
        this.buT = null;
        this.label = string;
        this.buN = mutableBoolean;
        this.elements = new ArrayList<YM>();
        this.buP = runnable;
    }

    public alo(YN yN2, String string2, Runnable runnable) {
        this(yN2, buS.computeIfAbsent(string2, string -> new MutableBoolean()), runnable);
    }

    public alo(YN yN2, MutableBoolean mutableBoolean, Runnable runnable) {
        super(yN2.getName(), yN2.getDescription());
        this.buT = yN2;
        this.label = null;
        this.buN = mutableBoolean;
        this.elements = new ArrayList<YM>();
        this.buP = runnable;
    }

    @Override
    public zu<?> a(YR yR2, Yq yq2, float f2) {
        ArrayList arrayList = new ArrayList();
        float f3 = db.getInstance().fu().hl() == nd.CENTER ? (f2 -= 16.0f) - 16.0f : (f2 -= 12.0f) - 12.0f;
        for (YM yM2 : this.elements) {
            arrayList.add(yM2.a(yq2, f2));
        }
        FH fH2 = this.buT != null ? (FH)this.buT.a(yR2, yq2, f2 - (float)(this.buN == null ? 0 : 35)) : new FH(f2 - (float)(this.buN == null ? 0 : 35), this.label, new zt());
        return new aln(f3, fH2, this.buN, this.buP, arrayList);
    }

    public alo<V> b(YN<?, ?> yN2) {
        if (yN2 != null) {
            this.elements.add(yN2);
        }
        return this;
    }

    public alo<V> hC(String string) {
        this.elements.add(new YQ.c(string));
        return this;
    }

    public alo<V> b(boolean bl2, String string, At.a a2) {
        if (bl2) {
            return this.c(string, a2);
        }
        return this;
    }

    public alo<V> c(String string, At.a a2) {
        this.elements.add(new YQ.a(string, a2));
        return this;
    }

    public alo<V> b(boolean bl2, String string, String string2, At.a a2) {
        if (bl2) {
            return this.c(string, string2, a2);
        }
        return this;
    }

    public alo<V> c(String string, String string2, At.a a2) {
        this.elements.add(new YQ.a(string, string2, a2));
        return this;
    }

    public alo<V> b(boolean bl2, String string, String string2, At.a a2, boolean bl3) {
        if (bl2) {
            return this.b(string, string2, a2, bl3);
        }
        return this;
    }

    public alo<V> b(String string, String string2, At.a a2, boolean bl2) {
        this.elements.add(new YQ.a(string, string2, a2, bl2));
        return this;
    }

    public alo<V> b(boolean bl2, YN<?, ?> ... yNArray) {
        if (bl2) {
            return this.b(yNArray);
        }
        return this;
    }

    public alo<V> b(YN<?, ?> ... yNArray) {
        for (YN<?, ?> yN2 : yNArray) {
            if (yN2 == null) continue;
            this.elements.add(yN2);
        }
        return this;
    }

    public alo<V> ae(List<YN<?, ?>> list) {
        for (YN<?, ?> yN2 : list) {
            if (yN2 == null) continue;
            this.elements.add(yN2);
        }
        return this;
    }

    @Deprecated
    public alo<V> a(boolean bl2, String string, zu<?> zu2) {
        if (bl2) {
            return this.c(string, zu2);
        }
        return this;
    }

    @Deprecated
    public alo<V> c(String string, zu<?> zu2) {
        this.elements.add(new YQ.d(string, zu2));
        return this;
    }

    @Deprecated
    public alo<V> L(zu<?> zu2) {
        this.c("", zu2);
        return this;
    }
}

