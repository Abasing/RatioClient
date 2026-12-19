/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adg
 *  adr
 *  ads
 *  ady
 *  aec
 *  afi
 *  agq
 *  alz
 *  amv
 *  amw
 *  amz
 *  ans
 *  anu
 *  arm
 *  c
 *  cj
 *  cj$a
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Queues
 *  e
 *  ns
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.O;
import net.badlion.a.aQG;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.eZ;
import net.badlion.client.Wrapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amy {
    private static final Logger c = LogManager.getLogger();
    private final amz[] d;
    private final byte[] e;
    private final int[] f;
    private final boolean[] g;
    private boolean h;
    private final adm i;
    private final int[] j;
    public final int a;
    public final int b;
    private boolean k;
    private final Map<cj, akw> l;
    private final ne<pk>[] m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    public boolean r;
    private long s;
    private int t;
    private long u;
    private int v = 4096;
    private ConcurrentLinkedQueue<cj> w;
    private final cj.a relightPos = new cj.a();

    public amy(adm adm2, int n2, int n3) {
        this.d = new amz[16];
        this.e = new byte[256];
        this.f = new int[256];
        this.g = new boolean[256];
        this.l = Maps.newHashMap();
        this.w = Queues.newConcurrentLinkedQueue();
        this.m = new ne[16];
        this.i = adm2;
        this.a = n2;
        this.b = n3;
        this.j = new int[256];
        for (int i2 = 0; i2 < this.m.length; ++i2) {
            this.m[i2] = new ne<pk>(pk.class);
        }
        Arrays.fill(this.f, -999);
        Arrays.fill(this.e, (byte)-1);
    }

    public amy(adm adm2, ans ans2, int n2, int n3) {
        this(adm2, n2, n3);
        int n4 = 256;
        boolean bl2 = !adm2.t.o();
        for (int i2 = 0; i2 < 16; ++i2) {
            for (int i3 = 0; i3 < 16; ++i3) {
                for (int i4 = 0; i4 < n4; ++i4) {
                    int n5 = i2 * n4 * 16 | i3 * n4 | i4;
                    alz alz2 = ans2.a(n5);
                    if (alz2.c().t() == arm.a) continue;
                    int n6 = i4 >> 4;
                    if (this.d[n6] == null) {
                        this.d[n6] = new amz(n6 << 4, bl2);
                    }
                    this.d[n6].a(i2, i4 & 0xF, i3, alz2);
                }
            }
        }
    }

    public boolean a(int n2, int n3) {
        return n2 == this.a && n3 == this.b;
    }

    public int f(cj cj2) {
        return this.b(cj2.n() & 0xF, cj2.p() & 0xF);
    }

    public int b(int n2, int n3) {
        return this.j[n3 << 4 | n2];
    }

    public int g() {
        for (int i2 = this.d.length - 1; i2 >= 0; --i2) {
            if (this.d[i2] == null) continue;
            return this.d[i2].d();
        }
        return 0;
    }

    public amz[] h() {
        return this.d;
    }

    protected void a() {
        int n2 = this.g();
        this.t = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < 16; ++i2) {
            block1: for (int i3 = 0; i3 < 16; ++i3) {
                this.f[i2 + (i3 << 4)] = -999;
                for (int i4 = n2 + 16; i4 > 0; --i4) {
                    afh afh2 = this.f(i2, i4 - 1, i3);
                    if (afh2.p() == 0) continue;
                    this.j[i3 << 4 | i2] = i4;
                    if (i4 >= this.t) continue block1;
                    this.t = i4;
                    continue block1;
                }
            }
        }
        this.q = true;
        O.a(this);
    }

    public void b() {
        int n2 = this.g();
        this.t = Integer.MAX_VALUE;
        cj.a a2 = aQG.av(0, 0, 0);
        for (int i2 = 0; i2 < 16; ++i2) {
            for (int i3 = 0; i3 < 16; ++i3) {
                int n3;
                this.f[i2 + (i3 << 4)] = -999;
                for (n3 = n2 + 16; n3 > 0; --n3) {
                    if (this.e(i2, n3 - 1, i3) == 0) continue;
                    this.j[i3 << 4 | i2] = n3;
                    if (n3 >= this.t) break;
                    this.t = n3;
                    break;
                }
                if (this.i.t.o()) continue;
                n3 = 15;
                int n4 = n2 + 16 - 1;
                do {
                    amz amz2;
                    int n5;
                    if ((n5 = this.e(i2, n4, i3)) == 0 && n3 != 15) {
                        n5 = 1;
                    }
                    if ((n3 -= n5) <= 0 || (amz2 = this.d[n4 >> 4]) == null) continue;
                    amz2.a(i2, n4 & 0xF, i3, n3);
                    this.i.n((cj)a2.c((this.a << 4) + i2, n4, (this.b << 4) + i3));
                } while (--n4 > 0 && n3 > 0);
            }
        }
        this.q = true;
    }

    private void d(int n2, int n3) {
        this.g[n2 + n3 * 16] = true;
        this.k = true;
    }

    private void h(boolean bl2) {
        if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getSmoothLightning().isFalse()) {
            this.recheckGapsInternal(bl2);
            return;
        }
        this.i.lightingExecutor.a(bl2, this);
    }

    public void recheckGapsInternal(boolean bl2) {
        this.i.B.a("recheckGaps");
        if (this.i.a(new cj(this.a * 16 + 8, 0, this.b * 16 + 8), 16)) {
            for (int i2 = 0; i2 < 16; ++i2) {
                for (int i3 = 0; i3 < 16; ++i3) {
                    if (!this.g[i2 + i3 * 16]) continue;
                    this.g[i2 + i3 * 16] = false;
                    int n2 = this.b(i2, i3);
                    int n3 = this.a * 16 + i2;
                    int n4 = this.b * 16 + i3;
                    int n5 = Integer.MAX_VALUE;
                    for (cq cq2 : cq.c.a) {
                        n5 = Math.min(n5, this.i.b(n3 + cq2.g(), n4 + cq2.i()));
                    }
                    this.c(n3, n4, n5);
                    for (cq cq2 : cq.c.a) {
                        this.c(n3 + cq2.g(), n4 + cq2.i(), n2);
                    }
                    if (!bl2) continue;
                    this.i.B.b();
                    return;
                }
            }
            this.k = false;
        }
        this.i.B.b();
    }

    private void c(int n2, int n3, int n4) {
        int n5 = this.i.m(new cj(n2, 0, n3)).o();
        if (n5 > n4) {
            this.a(n2, n3, n4, n5 + 1);
        } else if (n5 < n4) {
            this.a(n2, n3, n5, n4 + 1);
        }
    }

    private void a(int n2, int n3, int n4, int n5) {
        if (n5 > n4 && this.i.a(new cj(n2, 0, n3), 16)) {
            for (int i2 = n4; i2 < n5; ++i2) {
                this.i.c(ads.a, new cj(n2, i2, n3));
            }
            this.q = true;
        }
    }

    private void d(int n2, int n3, int n4) {
        int n5;
        int n6 = n5 = this.j[n4 << 4 | n2] & 0xFF;
        if (n3 > n5) {
            n6 = n3;
        }
        while (n6 > 0 && this.e(n2, n6 - 1, n4) == 0) {
            --n6;
        }
        if (n6 != n5) {
            int n7;
            this.i.a(n2 + this.a * 16, n4 + this.b * 16, n6, n5);
            this.j[n4 << 4 | n2] = n6;
            int n8 = this.a * 16 + n2;
            int n9 = this.b * 16 + n4;
            if (!this.i.t.o()) {
                amz amz2;
                if (n6 < n5) {
                    for (n7 = n6; n7 < n5; ++n7) {
                        amz2 = this.d[n7 >> 4];
                        if (amz2 == null) continue;
                        amz2.a(n2, n7 & 0xF, n4, 15);
                        this.i.n(new cj((this.a << 4) + n2, n7, (this.b << 4) + n4));
                    }
                } else {
                    for (n7 = n5; n7 < n6; ++n7) {
                        amz2 = this.d[n7 >> 4];
                        if (amz2 == null) continue;
                        amz2.a(n2, n7 & 0xF, n4, 0);
                        this.i.n(new cj((this.a << 4) + n2, n7, (this.b << 4) + n4));
                    }
                }
                n7 = 15;
                while (n6 > 0 && n7 > 0) {
                    amz amz3;
                    int n10;
                    if ((n10 = this.e(n2, --n6, n4)) == 0) {
                        n10 = 1;
                    }
                    if ((n7 -= n10) < 0) {
                        n7 = 0;
                    }
                    if ((amz3 = this.d[n6 >> 4]) == null) continue;
                    amz3.a(n2, n6 & 0xF, n4, n7);
                }
            }
            n7 = this.j[n4 << 4 | n2];
            int n11 = n5;
            int n12 = n7;
            if (n7 < n5) {
                n11 = n7;
                n12 = n5;
            }
            if (n7 < this.t) {
                this.t = n7;
            }
            if (!this.i.t.o()) {
                for (cq cq2 : cq.c.a) {
                    this.a(n8 + cq2.g(), n9 + cq2.i(), n11, n12);
                }
                this.a(n8, n9, n11, n12);
            }
            this.q = true;
        }
        if (this.q) {
            Wrapper.getInstance().getActiveModProfile().getNewMiniMap().bE(this.a, this.b);
        }
    }

    public int b(cj cj2) {
        return this.a(cj2).p();
    }

    private int e(int n2, int n3, int n4) {
        return this.f(n2, n3, n4).p();
    }

    public afh f(int n2, int n3, int n4) {
        amz amz2;
        afh afh2 = afi.a;
        if (n3 >= 0 && n3 >> 4 < this.d.length && (amz2 = this.d[n3 >> 4]) != null) {
            try {
                afh2 = amz2.b(n2, n3 & 0xF, n4);
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Getting block");
                throw new e(b2);
            }
        }
        return afh2;
    }

    public afh a(final int n2, final int n3, final int n4) {
        try {
            return this.f(n2 & 0xF, n3, n4 & 0xF);
        }
        catch (e e2) {
            c c2 = e2.a().a("Block being got");
            c2.a("Location", (Callable)new Callable<String>(){

                public String a() {
                    return c.a((cj)new cj(amy.this.a * 16 + n2, n3, amy.this.b * 16 + n4));
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.a();
                }
            });
            throw e2;
        }
    }

    public afh a(final cj cj2) {
        try {
            return this.f(cj2.n() & 0xF, cj2.o(), cj2.p() & 0xF);
        }
        catch (e e2) {
            c c2 = e2.a().a("Block being got");
            c2.a("Location", (Callable)new Callable<String>(){

                public String a() {
                    return c.a((cj)cj2);
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.a();
                }
            });
            throw e2;
        }
    }

    public alz getBlockState(final int n2, final int n3, final int n4) {
        if (this.i.G() == adr.g) {
            alz alz2 = null;
            if (n3 == 60) {
                alz2 = afi.cv.Q();
            }
            if (n3 == 70) {
                alz2 = anu.b((int)n2, (int)n4);
            }
            return alz2 == null ? afi.a.Q() : alz2;
        }
        try {
            amz amz2;
            if (n3 >= 0 && n3 >> 4 < this.d.length && (amz2 = this.d[n3 >> 4]) != null) {
                int n5 = n2 & 0xF;
                int n6 = n3 & 0xF;
                int n7 = n4 & 0xF;
                return amz2.a(n5, n6, n7);
            }
            return afi.a.Q();
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Getting block state");
            c c2 = b2.a("Block being got");
            c2.a("Location", (Callable)new Callable<String>(){

                public String a() {
                    return c.a((cj)new cj(n2, n3, n4));
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.a();
                }
            });
            throw new e(b2);
        }
    }

    public alz g(cj cj2) {
        return this.getBlockState(cj2.n(), cj2.o(), cj2.p());
    }

    private int g(int n2, int n3, int n4) {
        if (n3 >> 4 >= this.d.length) {
            return 0;
        }
        amz amz2 = this.d[n3 >> 4];
        return amz2 != null ? amz2.c(n2, n3 & 0xF, n4) : 0;
    }

    public int c(cj cj2) {
        return this.g(cj2.n() & 0xF, cj2.o(), cj2.p() & 0xF);
    }

    public alz a(cj cj2, alz alz2) {
        akw akw2;
        int n2;
        int n3;
        int n4 = cj2.n() & 0xF;
        int n5 = cj2.o();
        if (n5 >= this.f[n3 = (n2 = cj2.p() & 0xF) << 4 | n4] - 1) {
            this.f[n3] = -999;
        }
        int n6 = this.j[n3];
        alz alz3 = this.g(cj2);
        if (alz3 == alz2) {
            return null;
        }
        afh afh2 = alz2.c();
        afh afh3 = alz3.c();
        amz amz2 = this.d[n5 >> 4];
        boolean bl2 = false;
        if (amz2 == null) {
            if (afh2 == afi.a) {
                return null;
            }
            amz2 = this.setStorageAt(n5 >> 4);
            bl2 = n5 >= n6;
        }
        amz2.a(n4, n5 & 0xF, n2, alz2);
        if (afh3 != afh2) {
            if (!this.i.D) {
                afh3.b(this.i, cj2, alz3);
            } else if (afh3 instanceof agq) {
                this.i.t(cj2);
            }
        }
        if (amz2.b(n4, n5 & 0xF, n2) != afh2) {
            return null;
        }
        if (bl2) {
            this.b();
        } else {
            int n7 = afh2.p();
            int n8 = afh3.p();
            if (n7 > 0) {
                if (n5 >= n6) {
                    this.d(n4, n5 + 1, n2);
                }
            } else if (n5 == n6 - 1) {
                this.d(n4, n5, n2);
            }
            if (n7 != n8 && (n7 < n8 || this.a(ads.a, cj2) > 0 || this.a(ads.b, cj2) > 0)) {
                this.d(n4, n2);
            }
        }
        if (afh3 instanceof agq && (akw2 = this.a(cj2, amy$a.c)) != null) {
            akw2.E();
        }
        if (!this.i.D && afh3 != afh2) {
            afh2.c(this.i, cj2, alz2);
        }
        if (afh2 instanceof agq) {
            akw akw3 = this.a(cj2, amy$a.c);
            if (akw3 == null) {
                akw3 = ((agq)afh2).a(this.i, afh2.c(alz2));
                this.i.a(cj2, akw3);
            }
            if (akw3 != null) {
                akw3.E();
            }
        }
        this.q = true;
        return alz3;
    }

    public int getLightFor(ads ads2, int n2, int n3, int n4) {
        int n5 = n2 & 0xF;
        int n6 = n4 & 0xF;
        amz amz2 = this.d[n3 >> 4];
        return amz2 == null ? (this.canSeeSky(n2, n3, n4) ? ads2.c : 0) : (ads2 == ads.a ? (this.i.t.o() ? 0 : amz2.d(n5, n3 & 0xF, n6)) : (ads2 == ads.b ? amz2.e(n5, n3 & 0xF, n6) : ads2.c));
    }

    public int a(ads ads2, cj cj2) {
        return this.getLightFor(ads2, cj2.n(), cj2.o(), cj2.p());
    }

    public void setLightFor(ads ads2, int n2, int n3, int n4, int n5) {
        int n6 = n2 & 0xF;
        int n7 = n4 & 0xF;
        amz amz2 = this.d[n3 >> 4];
        if (amz2 == null) {
            amz2 = this.setStorageAt(n3 >> 4);
            this.b();
        }
        this.q = true;
        if (ads2 == ads.a) {
            if (!this.i.t.o()) {
                amz2.a(n6, n3 & 0xF, n7, n5);
            }
        } else if (ads2 == ads.b) {
            amz2.b(n6, n3 & 0xF, n7, n5);
        }
    }

    public void a(ads ads2, cj cj2, int n2) {
        this.setLightFor(ads2, cj2.n(), cj2.o(), cj2.p(), n2);
    }

    public int getLightSubtracted(int n2, int n3, int n4, int n5) {
        int n6 = n2 & 0xF;
        int n7 = n4 & 0xF;
        amz amz2 = this.d[n3 >> 4];
        if (amz2 == null) {
            return !this.i.t.o() && n5 < ads.a.c ? ads.a.c - n5 : 0;
        }
        int n8 = this.i.t.o() ? 0 : amz2.d(n6, n3 & 0xF, n7);
        int n9 = amz2.e(n6, n3 & 0xF, n7);
        if (n9 > (n8 -= n5)) {
            n8 = n9;
        }
        return n8;
    }

    public int a(cj cj2, int n2) {
        return this.getLightSubtracted(cj2.n(), cj2.o(), cj2.p(), n2);
    }

    public void a(pk pk2) {
        int n2;
        this.r = true;
        int n3 = ns.c((double)(pk2.s / 16.0));
        int n4 = ns.c((double)(pk2.u / 16.0));
        if (n3 != this.a || n4 != this.b) {
            c.warn("Wrong location! (" + n3 + ", " + n4 + ") should be (" + this.a + ", " + this.b + "), " + pk2, new Object[]{pk2});
            pk2.J();
        }
        if ((n2 = ns.c((double)(pk2.t / 16.0))) < 0) {
            n2 = 0;
        }
        if (n2 >= this.m.length) {
            n2 = this.m.length - 1;
        }
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new eV(pk2.getBadlionEntity(), this.a, this.b));
        pk2.ad = true;
        pk2.ae = this.a;
        pk2.af = n2;
        pk2.ag = this.b;
        this.m[n2].add(pk2);
    }

    public void b(pk pk2) {
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new eZ(pk2.getBadlionEntity()));
        this.a(pk2, pk2.af);
    }

    public void a(pk pk2, int n2) {
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= this.m.length) {
            n2 = this.m.length - 1;
        }
        this.m[n2].remove(pk2);
    }

    public boolean canSeeSky(int n2, int n3, int n4) {
        int n5 = n4 & 0xF;
        int n6 = n2 & 0xF;
        return n3 >= this.j[n5 << 4 | n6];
    }

    public boolean d(cj cj2) {
        int n2;
        int n3 = cj2.n() & 0xF;
        int n4 = cj2.o();
        return n4 >= this.j[(n2 = cj2.p() & 0xF) << 4 | n3];
    }

    private akw i(cj cj2) {
        afh afh2 = this.a(cj2);
        return !afh2.z() ? null : ((agq)afh2).a(this.i, this.c(cj2));
    }

    public akw a(cj cj2, a a2) {
        akw akw2 = this.l.get(cj2);
        if (akw2 == null) {
            if (a2 == amy$a.a) {
                akw2 = this.i(cj2);
                this.i.a(cj2, akw2);
            } else if (a2 == amy$a.b) {
                this.w.add(cj2);
            }
        } else if (akw2.x()) {
            this.l.remove(cj2);
            return null;
        }
        return akw2;
    }

    public void a(akw akw2) {
        this.a(akw2.v(), akw2);
        if (this.h) {
            this.i.a(akw2);
        }
    }

    public void a(cj cj2, akw akw2) {
        akw2.a(this.i);
        akw2.a(cj2);
        if (this.a(cj2) instanceof agq) {
            if (this.l.containsKey(cj2)) {
                this.l.get(cj2).y();
            }
            akw2.D();
            this.l.put(cj2, akw2);
        }
    }

    public void e(cj cj2) {
        akw akw2;
        if (this.h && (akw2 = this.l.remove(cj2)) != null) {
            akw2.y();
        }
    }

    public void c() {
        this.h = true;
        this.i.a(this.l.values());
        for (int i2 = 0; i2 < this.m.length; ++i2) {
            for (pk pk2 : this.m[i2]) {
                pk2.ah();
            }
            this.i.b(this.m[i2]);
        }
    }

    public void d() {
        this.h = false;
        for (akw object : this.l.values()) {
            this.i.b(object);
        }
        for (int i2 = 0; i2 < this.m.length; ++i2) {
            if (db.getInstance().fC().ayw()) {
                for (pk pk2 : this.m[i2]) {
                    if (!(pk2 instanceof bex)) continue;
                    double d2 = (double)pk2.bW / 32.0;
                    double d3 = (double)pk2.bX / 32.0;
                    double d4 = (double)pk2.bY / 32.0;
                    int n2 = ns.c((double)(d2 / 16.0));
                    int n3 = ns.c((double)(d4 / 16.0));
                    if (n2 == this.a && n3 == this.b) continue;
                    this.a(pk2, pk2.af);
                    pk2.P = pk2.s = d2;
                    pk2.Q = pk2.t = d3;
                    pk2.R = pk2.u = d4;
                    if (this.i.e(new cj(n2 * 16, 1, n3 * 16))) {
                        this.i.a(n2, n3).a(pk2);
                        pk2.ad = true;
                        continue;
                    }
                    pk2.ad = false;
                }
            }
            this.i.c(this.m[i2]);
        }
    }

    public void e() {
        this.q = true;
    }

    public void a(pk pk2, aug aug2, List<pk> list, Predicate<? super pk> predicate) {
        int n2 = ns.c((double)((aug2.b - 2.0) / 16.0));
        int n3 = ns.c((double)((aug2.e + 2.0) / 16.0));
        n2 = ns.a((int)n2, (int)0, (int)(this.m.length - 1));
        n3 = ns.a((int)n3, (int)0, (int)(this.m.length - 1));
        for (int i2 = n2; i2 <= n3; ++i2) {
            if (this.m[i2].isEmpty()) continue;
            for (pk pk3 : this.m[i2]) {
                pk[] pkArray;
                if (!pk3.aR().b(aug2) || pk3 == pk2) continue;
                if (predicate == null || predicate.apply((Object)pk3)) {
                    list.add(pk3);
                }
                if ((pkArray = pk3.aB()) == null) continue;
                for (int i3 = 0; i3 < pkArray.length; ++i3) {
                    pk3 = pkArray[i3];
                    if (pk3 == pk2 || !pk3.aR().b(aug2) || predicate != null && !predicate.apply((Object)pk3)) continue;
                    list.add(pk3);
                }
            }
        }
    }

    public <T extends pk> void a(Class<? extends T> clazz, aug aug2, List<T> list, Predicate<? super T> predicate) {
        int n2 = ns.c((double)((aug2.b - 2.0) / 16.0));
        int n3 = ns.c((double)((aug2.e + 2.0) / 16.0));
        n2 = ns.a((int)n2, (int)0, (int)(this.m.length - 1));
        n3 = ns.a((int)n3, (int)0, (int)(this.m.length - 1));
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (pk pk2 : this.m[i2].c(clazz)) {
                if (!pk2.aR().b(aug2) || predicate != null && !predicate.apply((Object)pk2)) continue;
                list.add(pk2);
            }
        }
    }

    public boolean a(boolean bl2) {
        if (bl2 ? this.r && this.i.K() != this.s || this.q : this.r && this.i.K() >= this.s + 600L) {
            return true;
        }
        return this.q;
    }

    public Random a(long l2) {
        return new Random(this.i.J() + (long)(this.a * this.a * 4987142) + (long)(this.a * 5947611) + (long)(this.b * this.b) * 4392871L + (long)(this.b * 389711) ^ l2);
    }

    public boolean f() {
        return false;
    }

    public void a(amv amv2, amv amv3, int n2, int n3) {
        amy amy2;
        boolean bl2 = amv2.a(n2, n3 - 1);
        boolean bl3 = amv2.a(n2 + 1, n3);
        boolean bl4 = amv2.a(n2, n3 + 1);
        boolean bl5 = amv2.a(n2 - 1, n3);
        boolean bl6 = amv2.a(n2 - 1, n3 - 1);
        boolean bl7 = amv2.a(n2 + 1, n3 + 1);
        boolean bl8 = amv2.a(n2 - 1, n3 + 1);
        boolean bl9 = amv2.a(n2 + 1, n3 - 1);
        if (bl3 && bl4 && bl7) {
            if (!this.n) {
                amv2.a(amv3, n2, n3);
            } else {
                amv2.a(amv3, this, n2, n3);
            }
        }
        if (bl5 && bl4 && bl8) {
            amy2 = amv2.d(n2 - 1, n3);
            if (!amy2.n) {
                amv2.a(amv3, n2 - 1, n3);
            } else {
                amv2.a(amv3, amy2, n2 - 1, n3);
            }
        }
        if (bl2 && bl3 && bl9) {
            amy2 = amv2.d(n2, n3 - 1);
            if (!amy2.n) {
                amv2.a(amv3, n2, n3 - 1);
            } else {
                amv2.a(amv3, amy2, n2, n3 - 1);
            }
        }
        if (bl6 && bl2 && bl5) {
            amy2 = amv2.d(n2 - 1, n3 - 1);
            if (!amy2.n) {
                amv2.a(amv3, n2 - 1, n3 - 1);
            } else {
                amv2.a(amv3, amy2, n2 - 1, n3 - 1);
            }
        }
    }

    public int getPrecipitationHeight(int n2, int n3) {
        int n4;
        int n5 = n2 & 0xF;
        int n6 = n3 & 0xF;
        int n7 = n5 | n6 << 4;
        int n8 = n4 = this.f[n7];
        if (n4 == -999) {
            n4 = this.g() + 15;
            n8 = -1;
            while (n4 > 0 && n8 == -1) {
                afh afh2 = this.a(n2, n4, n3);
                arm arm2 = afh2.t();
                if (!arm2.c() && !arm2.d()) {
                    --n4;
                    continue;
                }
                n8 = n4 + 1;
            }
            this.f[n7] = n8;
        }
        return n8;
    }

    public cj h(cj cj2) {
        int n2 = cj2.n();
        int n3 = cj2.p();
        return new cj(n2, this.getPrecipitationHeight(n2, n3), n3);
    }

    public void b(boolean bl2) {
        if (this.k && !this.i.t.o() && !bl2) {
            this.h(this.i.D);
        }
        this.p = true;
        if (!this.o && this.n) {
            this.n();
        }
        while (!this.w.isEmpty()) {
            cj cj2 = this.w.poll();
            if (this.a(cj2, amy$a.c) != null || !this.a(cj2).z()) continue;
            akw akw2 = this.i(cj2);
            this.i.a(cj2, akw2);
            this.i.b(cj2, cj2);
        }
    }

    public boolean i() {
        return this.p && this.n && this.o;
    }

    public adg j() {
        return new adg(this.a, this.b);
    }

    public boolean c(int n2, int n3) {
        if (n2 < 0) {
            n2 = 0;
        }
        if (n3 >= 256) {
            n3 = 255;
        }
        for (int i2 = n2; i2 <= n3; i2 += 16) {
            amz amz2 = this.d[i2 >> 4];
            if (amz2 == null || amz2.a()) continue;
            return false;
        }
        return true;
    }

    public void a(amz[] amzArray) {
        if (this.d.length != amzArray.length) {
            c.warn("Could not set level chunk sections, array length is " + amzArray.length + " instead of " + this.d.length);
        } else {
            for (int i2 = 0; i2 < this.d.length; ++i2) {
                this.d[i2] = amzArray[i2];
            }
        }
    }

    public void a(byte[] byArray, int n2, boolean bl2) {
        int n3;
        int n4 = 0;
        boolean bl3 = !this.i.t.o();
        for (n3 = 0; n3 < this.d.length; ++n3) {
            if ((n2 & 1 << n3) != 0) {
                if (this.d[n3] == null) {
                    this.d[n3] = new amz(n3 << 4, bl3);
                }
                char[] object2 = this.d[n3].g();
                for (int i2 = 0; i2 < object2.length; ++i2) {
                    object2[i2] = (char)((byArray[n4 + 1] & 0xFF) << 8 | byArray[n4] & 0xFF);
                    n4 += 2;
                }
                continue;
            }
            if (!bl2 || this.d[n3] == null) continue;
            this.d[n3] = null;
        }
        for (n3 = 0; n3 < this.d.length; ++n3) {
            if ((n2 & 1 << n3) == 0 || this.d[n3] == null) continue;
            amw amw2 = this.d[n3].h();
            System.arraycopy(byArray, n4, amw2.a(), 0, amw2.a().length);
            n4 += amw2.a().length;
        }
        if (bl3) {
            for (n3 = 0; n3 < this.d.length; ++n3) {
                if ((n2 & 1 << n3) == 0 || this.d[n3] == null) continue;
                amw amw3 = this.d[n3].i();
                System.arraycopy(byArray, n4, amw3.a(), 0, amw3.a().length);
                n4 += amw3.a().length;
            }
        }
        if (bl2) {
            System.arraycopy(byArray, n4, this.e, 0, this.e.length);
            n3 = n4 + this.e.length;
        }
        for (n3 = 0; n3 < this.d.length; ++n3) {
            if (this.d[n3] == null || (n2 & 1 << n3) == 0) continue;
            this.d[n3].e();
        }
        this.o = true;
        this.n = true;
        this.a();
        for (akw akw2 : this.l.values()) {
            akw2.E();
        }
    }

    public ady a(cj cj2, aec aec2) {
        ady ady2;
        int n2 = cj2.n() & 0xF;
        int n3 = cj2.p() & 0xF;
        int n4 = this.e[n3 << 4 | n2] & 0xFF;
        if (n4 == 255) {
            ady2 = this.i.J() == 0L ? ady.q : aec2.a(cj2, ady.q);
            n4 = ady2.az;
            this.e[n3 << 4 | n2] = (byte)(n4 & 0xFF);
        }
        return (ady2 = ady.e((int)n4)) == null ? ady.q : ady2;
    }

    public byte[] k() {
        return this.e;
    }

    public void a(byte[] byArray) {
        if (this.e.length != byArray.length) {
            c.warn("Could not set level chunk biomes, array length is " + byArray.length + " instead of " + this.e.length);
        } else {
            for (int i2 = 0; i2 < this.e.length; ++i2) {
                this.e[i2] = byArray[i2];
            }
        }
    }

    public void l() {
        this.v = 0;
    }

    public void m() {
        int n2 = this.a << 4;
        int n3 = this.b << 4;
        cj.a a2 = this.relightPos;
        for (int i2 = 0; i2 < 8; ++i2) {
            if (this.v >= 4096) {
                return;
            }
            int n4 = this.v % 16;
            int n5 = this.v / 16 % 16;
            int n6 = this.v / 256;
            ++this.v;
            for (int i3 = 0; i3 < 16; ++i3) {
                boolean bl2;
                int n7 = n2 + n5;
                int n8 = (n4 << 4) + i3;
                int n9 = n3 + n6;
                boolean bl3 = bl2 = i3 == 0 || i3 == 15 || n5 == 0 || n5 == 15 || n6 == 0 || n6 == 15;
                if ((this.d[n4] != null || !bl2) && (this.d[n4] == null || this.d[n4].b(n5, i3, n6).t() != arm.a)) continue;
                for (cq cq2 : cq.n) {
                    a2.c(n7 + cq2.g(), n8 + cq2.h(), n9 + cq2.i());
                    if (this.i.p((cj)a2).c().r() <= 0) continue;
                    this.i.x((cj)a2);
                }
                this.i.x((cj)a2.c(n7, n8, n9));
            }
        }
    }

    public void n() {
        this.n = true;
        this.o = true;
        cj cj2 = new cj(this.a << 4, 0, this.b << 4);
        if (!this.i.t.o()) {
            if (this.i.a(cj2.a(-1, 0, -1), cj2.a(16, this.i.F(), 16))) {
                block0: for (int i2 = 0; i2 < 16; ++i2) {
                    for (int i3 = 0; i3 < 16; ++i3) {
                        if (this.e(i2, i3)) continue;
                        this.o = false;
                        break block0;
                    }
                }
                if (this.o) {
                    for (cq cq2 : cq.c.a) {
                        int n2 = cq2.c() == cq.b.a ? 16 : 1;
                        this.i.f(cj2.a(cq2, n2)).a(cq2.d());
                    }
                    this.y();
                }
            } else {
                this.o = false;
            }
        }
    }

    private void y() {
        for (int i2 = 0; i2 < this.g.length; ++i2) {
            this.g[i2] = true;
        }
        this.h(false);
    }

    private void a(cq cq2) {
        block4: {
            block7: {
                block6: {
                    block5: {
                        if (!this.n) break block4;
                        if (cq2 != cq.f) break block5;
                        for (int i2 = 0; i2 < 16; ++i2) {
                            this.e(15, i2);
                        }
                        break block4;
                    }
                    if (cq2 != cq.e) break block6;
                    for (int i3 = 0; i3 < 16; ++i3) {
                        this.e(0, i3);
                    }
                    break block4;
                }
                if (cq2 != cq.d) break block7;
                for (int i4 = 0; i4 < 16; ++i4) {
                    this.e(i4, 15);
                }
                break block4;
            }
            if (cq2 != cq.c) break block4;
            for (int i5 = 0; i5 < 16; ++i5) {
                this.e(i5, 0);
            }
        }
    }

    private boolean e(int n2, int n3) {
        int n4;
        int n5 = this.g();
        boolean bl2 = false;
        boolean bl3 = false;
        cj.a a2 = new cj.a((this.a << 4) + n2, 0, (this.b << 4) + n3);
        for (n4 = n5 + 16 - 1; n4 > this.i.F() || n4 > 0 && !bl3; --n4) {
            a2.c(a2.n(), n4, a2.p());
            int n6 = this.b((cj)a2);
            if (n6 == 255 && a2.o() < this.i.F()) {
                bl3 = true;
            }
            if (!bl2 && n6 > 0) {
                bl2 = true;
                continue;
            }
            if (!bl2 || n6 != 0 || this.i.x((cj)a2)) continue;
            return false;
        }
        for (n4 = a2.o(); n4 > 0; --n4) {
            a2.c(a2.n(), n4, a2.p());
            if (this.a((cj)a2).r() <= 0) continue;
            this.i.x((cj)a2);
        }
        return true;
    }

    public boolean o() {
        return this.h;
    }

    public void c(boolean bl2) {
        this.h = bl2;
    }

    public adm p() {
        return this.i;
    }

    public int[] q() {
        return this.j;
    }

    public void a(int[] nArray) {
        if (this.j.length != nArray.length) {
            c.warn("Could not set level chunk heightmap, array length is " + nArray.length + " instead of " + this.j.length);
        } else {
            for (int i2 = 0; i2 < this.j.length; ++i2) {
                this.j[i2] = nArray[i2];
            }
        }
    }

    public Map<cj, akw> r() {
        return this.l;
    }

    public ne<pk>[] s() {
        return this.m;
    }

    public boolean t() {
        return this.n;
    }

    public void d(boolean bl2) {
        this.n = bl2;
    }

    public boolean u() {
        return this.o;
    }

    public void e(boolean bl2) {
        this.o = bl2;
    }

    public void f(boolean bl2) {
        this.q = bl2;
    }

    public void g(boolean bl2) {
        this.r = bl2;
    }

    public void b(long l2) {
        this.s = l2;
    }

    public int v() {
        return this.t;
    }

    public long w() {
        return this.u;
    }

    public void c(long l2) {
        this.u = l2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private amz setStorageAt(int n2) {
        amz[] amzArray = this.d;
        amz amz2 = amzArray[n2];
        if (amz2 == null) {
            amy amy2 = this;
            synchronized (amy2) {
                amz2 = amzArray[n2];
                if (amz2 == null) {
                    amzArray[n2] = amz2 = new amz(n2 << 4, !this.i.t.o());
                }
            }
        }
        return amz2;
    }

    public static enum a {
        a,
        b,
        c;

    }
}

