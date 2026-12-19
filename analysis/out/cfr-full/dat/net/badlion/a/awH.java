/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import net.badlion.a.XT;
import net.badlion.a.aBu;
import net.badlion.a.awc;
import net.badlion.a.awd;
import net.badlion.a.awg;
import net.badlion.a.awi;
import net.badlion.a.awj;
import net.badlion.a.awm;
import net.badlion.a.awo;
import net.badlion.a.awp;

public class awh {
    private static final int cjQ = 5;
    private final ExecutorService cjR = aBu.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("map-grid-compiler-thread").build());
    private final awp cjS = new awp();
    private final Set<awj> cjT = new HashSet<awj>();
    private final Queue<b> cjU = new ConcurrentLinkedQueue<b>();
    private final Queue<awj> cjV = new ConcurrentLinkedQueue<awj>();
    private final awg cjW;
    private final awd cjd;
    private XT cjX = XT.OVERWORLD;

    public awh(awg awg2, awd awd2) {
        this.cjW = awg2;
        this.cjd = awd2;
    }

    public void update() {
        b b2;
        awj awj2;
        while ((awj2 = this.cjV.poll()) != null) {
            this.cjW.a(awj2, awm.ckh);
            this.cjT.remove(awj2);
        }
        for (int i2 = 0; i2 <= 5 && (b2 = this.cjU.poll()) != null; ++i2) {
            this.a(b2);
            this.cjT.remove(b2.cjY);
        }
    }

    private void b(awj awj2) {
        int n2 = awj2.auM();
        int n3 = awj2.auN();
        b b2 = new b(awj2, null);
        boolean bl2 = false;
        for (int i2 = 0; i2 < 16; ++i2) {
            for (int i3 = 0; i3 < 16; ++i3) {
                int n4 = i3 + n2;
                int n5 = i2 + n3;
                awc awc2 = this.cjd.b(this.cjX, n4, n5).orElse(awc.cjx);
                b2.a(i3, i2, new a(i3, i2, awc2.bjN(), null));
                bl2 |= awc2 != awc.cjx;
            }
        }
        if (bl2) {
            this.cjU.add(b2);
        } else {
            this.cjV.add(awj2);
        }
    }

    private void a(b b2) {
        awo awo2 = this.cjS.bkb();
        for (a a2 : b2.cjZ) {
            awo2.b(a2.x, a2.z, a2.data);
            a.a(a2, null);
        }
        this.cjW.a(b2.cjY, awo2);
    }

    public void c(awj awj2) {
        if (this.cjT.add(awj2)) {
            this.cjR.execute(() -> this.b(awj2));
        }
    }

    public void d(XT xT2) {
        if (this.cjX != xT2) {
            this.clear();
            this.cjX = xT2;
        }
    }

    public void clear() {
        this.cjU.clear();
        this.cjV.clear();
        this.cjT.clear();
    }

    private static class a {
        private final int x;
        private final int z;
        private int[] data;

        private a(int n2, int n3, int[] nArray) {
            this.x = n2;
            this.z = n3;
            this.data = nArray;
        }

        /* synthetic */ a(int n2, int n3, int[] nArray, awi awi2) {
            this(n2, n3, nArray);
        }

        static /* synthetic */ int[] a(a a2, int[] nArray) {
            a2.data = nArray;
            return nArray;
        }
    }

    private static class b {
        private final awj cjY;
        private final a[] cjZ = new a[256];

        private b(awj awj2) {
            this.cjY = awj2;
        }

        private void a(int n2, int n3, a a2) {
            int n4 = n2 + n3 * 16;
            this.cjZ[n4] = a2;
        }

        /* synthetic */ b(awj awj2, awi awi2) {
            this(awj2);
        }
    }
}

