/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.Yv;
import net.badlion.a.b;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class aA
extends bF {
    private static aA cFk;
    private final MutableInt cFl = new MutableInt(-1);
    private final cq cFm = new cq(this.cFl, "Frame Analytics:");
    private final MutableInt cFn = new MutableInt(-1);
    private final MutableInt cFo = new MutableInt(-1);
    private final MutableInt cFp = new MutableInt(-1);
    private int cFq = 0;
    private final MutableInt cFr = new MutableInt(-1);
    private final MutableInt cFs = new MutableInt(-1);
    private final MutableInt cFt = new MutableInt(-1);
    private final MutableInt cFu = new MutableInt(-1);
    private List<a> cAq = new LinkedList<a>();
    private long cFv = 0L;
    private long cFw = 0L;
    private long cFx = 0L;
    private long cFy = 0L;
    private long cFz = 0L;

    private aA() {
        super("Frame Analytics", "", false, new Yv[0]);
        this.h(new b(l.TOP_RIGHT, 0.9953125f, 0.46944445f, 130.0f, 30.0f, 1920, 1080));
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.aDY();
            String string = String.format("%.2f %%", Float.valueOf((float)this.cFq * 100.0f / (float)this.cAq.size()));
            cq cq2 = new cq(this.cFp, "Stalling: " + this.cFq + " / " + string);
            ArrayList arrayList = new ArrayList();
            long l2 = this.cFv / (long)Math.max(1, this.cAq.size());
            cq cq3 = new cq(this.cFn, l2 + " Commands Per Frame");
            long l3 = this.cFw / (long)Math.max(1, this.cAq.size());
            cq cq4 = new cq(this.cFo, "Swap " + l3 / 1000L + " KB Per Frame");
            long l4 = this.cFx / (long)Math.max(1, this.cAq.size());
            cq cq5 = new cq(this.cFr, "Buffers Swapped: " + l4);
            long l5 = this.cFy / (long)Math.max(1, this.cAq.size());
            cq cq6 = new cq(this.cFt, "Args size: " + l5 / 1000L + " KB Per Frame");
            long l6 = this.cFz / (long)Math.max(1, this.cAq.size());
            cq cq7 = new cq(this.cFu, "Objects Pushed: " + l6 + " Objects Per Frame");
            this.l(this.cFm, cq3, cq4, cq5, cq6, cq7, cq2, arrayList);
            this.aDZ();
        }
    }

    public void a(boolean bl2, int n2, int n3, int n4, long l2, long l3, int n5) {
        a a2;
        long l4 = System.currentTimeMillis();
        if (bl2) {
            ++this.cFq;
        }
        this.cFv += (long)n2;
        this.cFw += (long)n3;
        this.cFx += (long)n4;
        this.cFy += l3;
        this.cFz += (long)n5;
        a a3 = new a(bl2, n2, n3, n4, l4, l3, n5);
        this.cAq.add(a3);
        Iterator<a> iterator = this.cAq.iterator();
        while (iterator.hasNext() && (a2 = iterator.next()).aj(l4)) {
            this.cFv -= (long)a2.cFB;
            this.cFw -= (long)a2.cFC;
            this.cFx -= (long)a2.cFD;
            this.cFy -= a2.cFE;
            this.cFz -= (long)a2.cFF;
            if (a2.cFA) {
                --this.cFq;
            }
            iterator.remove();
        }
    }

    public static aA bBw() {
        if (cFk == null) {
            cFk = new aA();
        }
        return cFk;
    }

    private static class a {
        boolean cFA;
        int cFB;
        int cFC;
        long WT;
        int cFD;
        long cFE;
        int cFF;

        public a(boolean bl2, int n2, int n3, int n4, long l2, long l3, int n5) {
            this.cFA = bl2;
            this.cFB = n2;
            this.cFC = n3;
            this.cFD = n4;
            this.WT = l2;
            this.cFE = l3;
            this.cFF = n5;
        }

        public boolean aj(long l2) {
            return l2 - this.WT > 1000L;
        }
    }
}

