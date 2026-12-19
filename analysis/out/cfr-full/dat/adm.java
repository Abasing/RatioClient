/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adg
 *  adi
 *  adk
 *  ado
 *  adp
 *  adq
 *  adr
 *  ads
 *  adw
 *  ady
 *  aec
 *  afi
 *  ahh
 *  ahh$a
 *  ahn
 *  ajp
 *  aju
 *  aju$a
 *  alz
 *  amo
 *  ams
 *  amv
 *  anm
 *  aqe
 *  arm
 *  ate
 *  ato
 *  atp
 *  aua
 *  auh
 *  auh$a
 *  c
 *  cj
 *  cj$a
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  cy
 *  df
 *  e
 *  km
 *  net.minecraft.server.MinecraftServer
 *  nm
 *  ns
 *  oj
 *  ok
 *  po
 *  ps
 *  th
 */
import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.badlion.a.UP;
import net.badlion.a.UQ;
import net.badlion.a.Yc;
import net.badlion.a.aQG;
import net.badlion.a.aQt;
import net.badlion.a.abS;
import net.badlion.a.ana;
import net.badlion.a.cX;
import net.badlion.a.cz;
import net.badlion.a.db;
import net.badlion.a.fo;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.d;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.util.ch;
import net.minecraft.server.MinecraftServer;

public abstract class adm
implements adq {
    private int a = 63;
    protected boolean e;
    public final List<pk> f = Lists.newArrayList();
    protected final Set<pk> unloadedEntityList = Sets.newIdentityHashSet();
    public final List<akw> h = Lists.newArrayList();
    public final List<akw> i = Lists.newArrayList();
    private final List<akw> b = Lists.newArrayList();
    private final List<akw> c = Lists.newArrayList();
    public final List<wn> j = Lists.newArrayList();
    public final List<pk> k = Lists.newArrayList();
    protected final nm<pk> l = new nm();
    private long d = 0xFFFFFFL;
    private int I;
    protected int m = new Random().nextInt();
    protected final int n = 1013904223;
    protected float o;
    protected float p;
    protected float q;
    protected float r;
    private int J;
    public final Random s = new Random();
    public final anm t;
    protected List<ado> u = Lists.newArrayList();
    protected amv v;
    protected final atp w;
    protected ato x;
    protected boolean y;
    protected aua z;
    protected th A;
    public final nt B;
    private final Calendar K = Calendar.getInstance();
    protected auo C = new auo();
    public final boolean D;
    protected Set<adg> E = Sets.newHashSet();
    private int L;
    protected boolean F = true;
    protected boolean G = true;
    private boolean M;
    private final ams N;
    int[] H;
    private Yc badlionWorld;
    public final cz lightingExecutor = new cz();
    private final Map<UUID, wn> playersById = new HashMap<UUID, wn>();
    private final cj.a mutablePos = new cj.a();
    private final aui materialAccelerationVec = new aui(0.0, 0.0, 0.0);
    private final aui skyColorVec = new aui(0.0, 0.0, 0.0);
    private final ch sizeTrackingList = new ch();
    private final aug mutableBox = new aug(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);

    protected adm(atp atp2, ato ato2, anm anm2, nt nt2, boolean bl2) {
        this.L = this.s.nextInt(12000);
        this.H = new int[32768];
        this.w = atp2;
        this.B = nt2;
        this.x = ato2;
        this.t = anm2;
        this.D = bl2;
        this.N = anm2.r();
    }

    public adm b() {
        return this;
    }

    public ady b(final cj cj2) {
        if (this.e(cj2)) {
            amy amy2 = this.f(cj2);
            try {
                return amy2.a(cj2, this.t.m());
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Getting biome");
                c c2 = b2.a("Coordinates of biome request");
                c2.a("Location", (Callable)new Callable<String>(){

                    public String a() {
                        return c.a((cj)cj2);
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.a();
                    }
                });
                throw new e(b2);
            }
        }
        return this.t.m().a(cj2, ady.q);
    }

    public aec v() {
        return this.t.m();
    }

    protected abstract amv k();

    public void a(adp adp2) {
        this.x.d(true);
    }

    public void g() {
        this.B(new cj(8, 64, 8));
    }

    public afh c(cj cj2) {
        cj cj3 = new cj(cj2.n(), this.F(), cj2.p());
        while (!this.d(cj3.a())) {
            cj3 = cj3.a();
        }
        return this.p(cj3).c();
    }

    private boolean a(cj cj2) {
        return adm.isValid(cj2.n(), cj2.o(), cj2.p());
    }

    private static boolean isValid(int n2, int n3, int n4) {
        return n2 >= -30000000 && n4 >= -30000000 && n2 < 30000000 && n4 < 30000000 && n3 >= 0 && n3 < 256;
    }

    public boolean d(cj cj2) {
        return this.p(cj2).c().t() == arm.a;
    }

    public boolean isBlockLoaded(int n2, int n3, int n4) {
        return this.isBlockLoaded(n2, n3, n4, true);
    }

    public boolean e(cj cj2) {
        return this.a(cj2, true);
    }

    public boolean isBlockLoaded(int n2, int n3, int n4, boolean bl2) {
        return adm.isValid(n2, n3, n4) && this.a(n2 >> 4, n4 >> 4, bl2);
    }

    public boolean a(cj cj2, boolean bl2) {
        return this.isBlockLoaded(cj2.n(), cj2.o(), cj2.p(), bl2);
    }

    public boolean a(cj cj2, int n2) {
        return this.a(cj2, n2, true);
    }

    public boolean a(cj cj2, int n2, boolean bl2) {
        return this.a(cj2.n() - n2, cj2.o() - n2, cj2.p() - n2, cj2.n() + n2, cj2.o() + n2, cj2.p() + n2, bl2);
    }

    public boolean a(cj cj2, cj cj3) {
        return this.a(cj2, cj3, true);
    }

    public boolean a(cj cj2, cj cj3, boolean bl2) {
        return this.a(cj2.n(), cj2.o(), cj2.p(), cj3.n(), cj3.o(), cj3.p(), bl2);
    }

    public boolean a(aqe aqe2) {
        return this.b(aqe2, true);
    }

    public boolean b(aqe aqe2, boolean bl2) {
        return this.a(aqe2.a, aqe2.b, aqe2.c, aqe2.d, aqe2.e, aqe2.f, bl2);
    }

    public boolean a(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2) {
        if (n6 >= 0 && n3 < 256) {
            n4 >>= 4;
            n5 >>= 4;
            n7 >>= 4;
            for (int i2 = n2 >>= 4; i2 <= n5; ++i2) {
                for (int i3 = n4; i3 <= n7; ++i3) {
                    if (this.a(i2, i3, bl2)) continue;
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    protected boolean a(int n2, int n3, boolean bl2) {
        return this.v.a(n2, n3) && (bl2 || !this.v.d(n2, n3).f());
    }

    public amy f(cj cj2) {
        return this.a(cj2.n() >> 4, cj2.p() >> 4);
    }

    public amy a(int n2, int n3) {
        return this.v.d(n2, n3);
    }

    public boolean a(cj cj2, alz alz2, int n2) {
        if (!this.a(cj2)) {
            return false;
        }
        if (!this.D && this.x.u() == adr.g) {
            return false;
        }
        amy amy2 = this.f(cj2);
        afh afh2 = alz2.c();
        alz alz3 = amy2.a(cj2, alz2);
        if (alz3 == null) {
            return false;
        }
        afh afh3 = alz3.c();
        if (afh2.p() != afh3.p() || afh2.r() != afh3.r()) {
            this.B.a("checkLight");
            this.x(cj2);
            this.B.b();
        }
        if ((n2 & 2) != 0 && (!this.D || (n2 & 4) == 0) && amy2.i()) {
            this.h(cj2);
        }
        if (!this.D && (n2 & 1) != 0) {
            this.b(cj2, alz3.c());
            if (afh2.O()) {
                this.e(cj2, afh2);
            }
        }
        return true;
    }

    public boolean g(cj cj2) {
        return this.a(cj2, afi.a.Q(), 3);
    }

    public boolean b(cj cj2, boolean bl2) {
        alz alz2 = this.p(cj2);
        afh afh2 = alz2.c();
        if (afh2.t() == arm.a) {
            return false;
        }
        this.b(2001, cj2, afh.f(alz2));
        if (bl2) {
            afh2.b(this, cj2, alz2, 0);
        }
        return this.a(cj2, afi.a.Q(), 3);
    }

    public boolean a(cj cj2, alz alz2) {
        return this.a(cj2, alz2, 3);
    }

    public void h(cj cj2) {
        net.badlion.clientcommon.hooks.d.aoA = true;
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(cj2);
        }
    }

    public void b(cj cj2, afh afh2) {
        if (this.x.u() != adr.g) {
            this.c(cj2, afh2);
        }
    }

    public void a(int n2, int n3, int n4, int n5) {
        if (n4 > n5) {
            int n6 = n5;
            n5 = n4;
            n4 = n6;
        }
        if (!this.t.o()) {
            cj.a a2 = this.mutablePos;
            for (int i2 = n4; i2 <= n5; ++i2) {
                this.c(ads.a, (cj)a2.c(n2, i2, n3));
            }
        }
        this.b(n2, n4, n3, n2, n5, n3);
    }

    public void b(cj cj2, cj cj3) {
        this.b(cj2.n(), cj2.o(), cj2.p(), cj3.n(), cj3.o(), cj3.p());
    }

    public void b(int n2, int n3, int n4, int n5, int n6, int n7) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(n2, n3, n4, n5, n6, n7);
        }
    }

    public void c(cj cj2, afh afh2) {
        this.d(cj2.e(), afh2);
        this.d(cj2.f(), afh2);
        this.d(cj2.b(), afh2);
        this.d(cj2.a(), afh2);
        this.d(cj2.c(), afh2);
        this.d(cj2.d(), afh2);
    }

    public void a(cj cj2, afh afh2, cq cq2) {
        if (cq2 != cq.e) {
            this.d(cj2.e(), afh2);
        }
        if (cq2 != cq.f) {
            this.d(cj2.f(), afh2);
        }
        if (cq2 != cq.a) {
            this.d(cj2.b(), afh2);
        }
        if (cq2 != cq.b) {
            this.d(cj2.a(), afh2);
        }
        if (cq2 != cq.c) {
            this.d(cj2.c(), afh2);
        }
        if (cq2 != cq.d) {
            this.d(cj2.d(), afh2);
        }
    }

    public void d(cj cj2, final afh afh2) {
        if (!this.D) {
            alz alz2 = this.p(cj2);
            try {
                alz2.c().a(this, cj2, alz2, afh2);
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Exception while updating neighbours");
                c c2 = b2.a("Block being updated");
                c2.a("Source block type", (Callable)new Callable<String>(){

                    public String a() {
                        try {
                            return String.format("ID #%d (%s // %s)", afh.a(afh2), afh2.a(), afh2.getClass().getCanonicalName());
                        }
                        catch (Throwable throwable) {
                            return "ID #" + afh.a(afh2);
                        }
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.a();
                    }
                });
                c.a((c)c2, (cj)cj2, (alz)alz2);
                throw new e(b2);
            }
        }
    }

    public boolean a(cj cj2, afh afh2) {
        return false;
    }

    public boolean canSeeSky(int n2, int n3, int n4) {
        return this.a(n2 >> 4, n4 >> 4).canSeeSky(n2, n3, n4);
    }

    public boolean i(cj cj2) {
        return this.f(cj2).d(cj2);
    }

    public boolean j(cj cj2) {
        if (cj2.o() >= this.F()) {
            return this.i(cj2);
        }
        cj cj3 = new cj(cj2.n(), this.F(), cj2.p());
        if (!this.i(cj3)) {
            return false;
        }
        cj3 = cj3.b();
        while (cj3.o() > cj2.o()) {
            afh afh2 = this.p(cj3).c();
            if (afh2.p() > 0 && !afh2.t().d()) {
                return false;
            }
            cj3 = cj3.b();
        }
        return true;
    }

    public int getLight(int n2, int n3, int n4) {
        if (n3 < 0) {
            return 0;
        }
        n3 = Math.min(n3, 255);
        return this.a(n2 >> 4, n4 >> 4).getLightSubtracted(n2, n3, n4, 0);
    }

    public int k(cj cj2) {
        return this.getLight(cj2.n(), cj2.o(), cj2.p());
    }

    public int getLightFromNeighbors(int n2, int n3, int n4) {
        return this.getLight(n2, n3, n4, true);
    }

    public int l(cj cj2) {
        return this.c(cj2, true);
    }

    public int getLight(int n2, int n3, int n4, boolean bl2) {
        if (n2 >= -30000000 && n4 >= -30000000 && n2 < 30000000 && n4 < 30000000) {
            if (bl2 && this.getBlockState(n2, n3, n4).c().s()) {
                int n5 = this.getLight(n2, n3 + 1, n4, false);
                int n6 = this.getLight(n2 + 1, n3, n4, false);
                int n7 = this.getLight(n2 - 1, n3, n4, false);
                int n8 = this.getLight(n2, n3, n4 + 1, false);
                int n9 = this.getLight(n2, n3, n4 - 1, false);
                n5 = Math.max(n5, n6);
                n5 = Math.max(n5, n7);
                n5 = Math.max(n5, n8);
                n5 = Math.max(n5, n9);
                return n5;
            }
            if (n3 < 0) {
                return 0;
            }
            n3 = Math.min(n3, 255);
            amy amy2 = this.a(n2 >> 4, n4 >> 4);
            return amy2.getLightSubtracted(n2, n3, n4, this.I);
        }
        return 15;
    }

    public int c(cj cj2, boolean bl2) {
        return this.getLight(cj2.n(), cj2.o(), cj2.p(), bl2);
    }

    public cj m(cj cj2) {
        int n2 = cj2.n() >= -30000000 && cj2.p() >= -30000000 && cj2.n() < 30000000 && cj2.p() < 30000000 ? (this.a(cj2.n() >> 4, cj2.p() >> 4, true) ? this.a(cj2.n() >> 4, cj2.p() >> 4).b(cj2.n() & 0xF, cj2.p() & 0xF) : 0) : this.F() + 1;
        return new cj(cj2.n(), n2, cj2.p());
    }

    public int b(int n2, int n3) {
        if (n2 >= -30000000 && n3 >= -30000000 && n2 < 30000000 && n3 < 30000000) {
            if (!this.a(n2 >> 4, n3 >> 4, true)) {
                return 0;
            }
            amy amy2 = this.a(n2 >> 4, n3 >> 4);
            return amy2.v();
        }
        return this.F() + 1;
    }

    public int getLightFromNeighborsFor(ads ads2, int n2, int n3, int n4) {
        if (this.t.o() && ads2 == ads.a) {
            return 0;
        }
        n3 = Math.max(n3, 0);
        if (!adm.isValid(n2, n3, n4)) {
            return ads2.c;
        }
        if (!this.isBlockLoaded(n2, n3, n4)) {
            return ads2.c;
        }
        if (this.getBlockState(n2, n3, n4).c().s()) {
            int n5 = this.getLightFor(ads2, n2, n3 + 1, n4);
            int n6 = this.getLightFor(ads2, n2 + 1, n3, n4);
            int n7 = this.getLightFor(ads2, n2 - 1, n3, n4);
            int n8 = this.getLightFor(ads2, n2, n3, n4 + 1);
            int n9 = this.getLightFor(ads2, n2, n3, n4 - 1);
            n5 = Math.max(n5, n6);
            n5 = Math.max(n5, n7);
            n5 = Math.max(n5, n8);
            n5 = Math.max(n5, n9);
            return n5;
        }
        amy amy2 = this.a(n2 >> 4, n4 >> 4);
        return amy2.getLightFor(ads2, n2, n3, n4);
    }

    public int a(ads ads2, cj cj2) {
        return this.getLightFromNeighborsFor(ads2, cj2.n(), cj2.o(), cj2.p());
    }

    public int getLightFor(ads ads2, int n2, int n3, int n4) {
        if (!adm.isValid(n2, n3 = Math.max(n3, 0), n4)) {
            return ads2.c;
        }
        amy amy2 = this.a(n2 >> 4, n4 >> 4);
        return amy2.f() ? ads2.c : amy2.getLightFor(ads2, n2, n3, n4);
    }

    public int b(ads ads2, cj cj2) {
        return this.getLightFor(ads2, cj2.n(), cj2.o(), cj2.p());
    }

    public void setLightFor(ads ads2, int n2, int n3, int n4, int n5) {
        amy amy2;
        if (adm.isValid(n2, n3, n4) && !(amy2 = this.a(n2 >> 4, n4 >> 4)).f()) {
            amy2.setLightFor(ads2, n2, n3, n4, n5);
            this.n(new cj(n2, n3, n4));
        }
    }

    public void a(ads ads2, cj cj2, int n2) {
        if (this.a(cj2) && this.e(cj2)) {
            amy amy2 = this.f(cj2);
            amy2.a(ads2, cj2, n2);
            this.n(cj2);
        }
    }

    public void n(cj cj2) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).b(cj2);
        }
    }

    public int getCombinedLight(int n2, int n3, int n4, int n5) {
        int n6 = this.getLightFromNeighborsFor(ads.a, n2, n3, n4);
        int n7 = this.getLightFromNeighborsFor(ads.b, n2, n3, n4);
        if (n7 < n5) {
            n7 = n5;
        }
        return n6 << 20 | n7 << 4;
    }

    public int b(cj cj2, int n2) {
        return this.getCombinedLight(cj2.n(), cj2.o(), cj2.p(), n2);
    }

    public float getLightBrightness(int n2, int n3, int n4) {
        return this.t.p()[this.getLightFromNeighbors(n2, n3, n4)];
    }

    public float o(cj cj2) {
        return this.getLightBrightness(cj2.n(), cj2.o(), cj2.p());
    }

    public alz getBlockState(int n2, int n3, int n4) {
        if (!adm.isValid(n2, n3, n4)) {
            return afi.a.Q();
        }
        amy amy2 = this.a(n2 >> 4, n4 >> 4);
        return amy2.getBlockState(n2, n3, n4);
    }

    public alz p(cj cj2) {
        return this.getBlockState(cj2.n(), cj2.o(), cj2.p());
    }

    public boolean w() {
        return this.I < 4;
    }

    public auh a(aui aui2, aui aui3) {
        return this.a(aui2, aui3, false, false, false);
    }

    public auh a(aui aui2, aui aui3, boolean bl2) {
        return this.a(aui2, aui3, bl2, false, false);
    }

    public auh a(aui aui2, aui aui3, boolean bl2, boolean bl3, boolean bl4) {
        return this.rayTraceBlocks(aui2, aui3, bl2, bl3, bl4, 200);
    }

    public auh rayTraceBlocks(aui aui2, aui aui3, boolean bl2, boolean bl3, boolean bl4, int n2) {
        if (!(Double.isNaN(aui2.a) || Double.isNaN(aui2.b) || Double.isNaN(aui2.c))) {
            if (!(Double.isNaN(aui3.a) || Double.isNaN(aui3.b) || Double.isNaN(aui3.c))) {
                auh auh2;
                int n3 = ns.c((double)aui3.a);
                int n4 = ns.c((double)aui3.b);
                int n5 = ns.c((double)aui3.c);
                int n6 = ns.c((double)aui2.a);
                int n7 = ns.c((double)aui2.b);
                int n8 = ns.c((double)aui2.c);
                cj.a a2 = this.mutablePos.c(n6, n7, n8);
                alz alz2 = this.p((cj)a2);
                afh afh2 = alz2.c();
                if ((!bl3 || afh2.a(this, (cj)a2, alz2) != null) && afh2.a(alz2, bl2) && (auh2 = afh2.a(this, new cj((df)a2), aui2, aui3)) != null) {
                    return auh2;
                }
                auh2 = null;
                int n9 = n2;
                while (n9-- >= 0) {
                    cq cq2;
                    if (Double.isNaN(aui2.a) || Double.isNaN(aui2.b) || Double.isNaN(aui2.c)) {
                        return null;
                    }
                    if (n6 == n3 && n7 == n4 && n8 == n5) {
                        return bl4 ? auh2 : null;
                    }
                    boolean bl5 = true;
                    boolean bl6 = true;
                    boolean bl7 = true;
                    double d2 = 999.0;
                    double d3 = 999.0;
                    double d4 = 999.0;
                    if (n3 > n6) {
                        d2 = (double)n6 + 1.0;
                    } else if (n3 < n6) {
                        d2 = (double)n6 + 0.0;
                    } else {
                        bl5 = false;
                    }
                    if (n4 > n7) {
                        d3 = (double)n7 + 1.0;
                    } else if (n4 < n7) {
                        d3 = (double)n7 + 0.0;
                    } else {
                        bl6 = false;
                    }
                    if (n5 > n8) {
                        d4 = (double)n8 + 1.0;
                    } else if (n5 < n8) {
                        d4 = (double)n8 + 0.0;
                    } else {
                        bl7 = false;
                    }
                    double d5 = 999.0;
                    double d6 = 999.0;
                    double d7 = 999.0;
                    double d8 = aui3.a - aui2.a;
                    double d9 = aui3.b - aui2.b;
                    double d10 = aui3.c - aui2.c;
                    if (bl5) {
                        d5 = (d2 - aui2.a) / d8;
                    }
                    if (bl6) {
                        d6 = (d3 - aui2.b) / d9;
                    }
                    if (bl7) {
                        d7 = (d4 - aui2.c) / d10;
                    }
                    if (d5 == -0.0) {
                        d5 = -1.0E-4;
                    }
                    if (d6 == -0.0) {
                        d6 = -1.0E-4;
                    }
                    if (d7 == -0.0) {
                        d7 = -1.0E-4;
                    }
                    if (d5 < d6 && d5 < d7) {
                        cq2 = n3 > n6 ? cq.e : cq.f;
                        aui2 = new aui(d2, aui2.b + d9 * d5, aui2.c + d10 * d5);
                    } else if (d6 < d7) {
                        cq2 = n4 > n7 ? cq.a : cq.b;
                        aui2 = new aui(aui2.a + d8 * d6, d3, aui2.c + d10 * d6);
                    } else {
                        cq2 = n5 > n8 ? cq.c : cq.d;
                        aui2 = new aui(aui2.a + d8 * d7, aui2.b + d9 * d7, d4);
                    }
                    n6 = ns.c((double)aui2.a) - (cq2 == cq.f ? 1 : 0);
                    n7 = ns.c((double)aui2.b) - (cq2 == cq.b ? 1 : 0);
                    n8 = ns.c((double)aui2.c) - (cq2 == cq.d ? 1 : 0);
                    a2 = new cj(n6, n7, n8);
                    alz alz3 = this.p((cj)a2);
                    afh afh3 = alz3.c();
                    if (bl3 && afh3.a(this, (cj)a2, alz3) == null) continue;
                    if (afh3.a(alz3, bl2)) {
                        auh auh3 = afh3.a(this, (cj)a2, aui2, aui3);
                        if (auh3 == null) continue;
                        return auh3;
                    }
                    auh2 = new auh(auh.a.a, aui2, cq2, (cj)a2);
                }
                return bl4 ? auh2 : null;
            }
            return null;
        }
        return null;
    }

    public void a(pk pk2, String string, float f2, float f3) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(string, pk2.s, pk2.t, pk2.u, f2, f3);
        }
    }

    public void a(wn wn2, String string, float f2, float f3) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(wn2, string, wn2.s, wn2.t, wn2.u, f2, f3);
        }
    }

    public void a(double d2, double d3, double d4, String string, float f2, float f3) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(string, d2, d3, d4, f2, f3);
        }
    }

    public void a(double d2, double d3, double d4, String string, float f2, float f3, boolean bl2) {
    }

    public void a(cj cj2, String string) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(string, cj2);
        }
    }

    public void a(cy cy2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        this.a(cy2.c(), cy2.e(), d2, d3, d4, d5, d6, d7, nArray);
    }

    public void a(cy cy2, boolean bl2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        this.a(cy2.c(), cy2.e() | bl2, d2, d3, d4, d5, d6, d7, nArray);
    }

    private void a(int n2, boolean bl2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(n2, bl2, d2, d3, d4, d5, d6, d7, nArray);
        }
    }

    public boolean c(pk pk2) {
        this.k.add(pk2);
        return true;
    }

    public boolean d(pk pk2) {
        int n2 = ns.c((double)(pk2.s / 16.0));
        int n3 = ns.c((double)(pk2.u / 16.0));
        boolean bl2 = pk2.n;
        if (pk2 instanceof wn) {
            bl2 = true;
        }
        if (!bl2 && !this.a(n2, n3, true)) {
            return false;
        }
        if (pk2 instanceof wn) {
            wn wn2 = (wn)pk2;
            this.j.add(wn2);
            UUID uUID = wn2.aK();
            Map<UUID, wn> map = this.playersById;
            if (!map.containsKey(uUID)) {
                map.put(uUID, wn2);
            }
            this.d();
        }
        Wrapper.getInstance().getActiveModProfile().passEvent(new fo(new aQG(this), pk2.getBadlionEntity()));
        this.a(n2, n3).a(pk2);
        this.f.add(pk2);
        this.a(pk2);
        return true;
    }

    protected void a(pk pk2) {
        if (pk2 instanceof bex) {
            db.getInstance().getPlayerVisManager().addPlayer(pk2.aK());
        }
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(pk2);
        }
    }

    protected void b(pk pk2) {
        if (pk2 instanceof bex) {
            db.getInstance().getPlayerVisManager().removePlayer(pk2.aK());
        }
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).b(pk2);
        }
        if (pk2 instanceof xc && this.D) {
            Wrapper.getInstance().getActiveModProfile().getPvpInfo().a((UQ)pk2.getBadlionEntity());
        }
        net.badlion.clientcommon.hooks.m.b(pk2.getBadlionEntity());
    }

    public void e(pk pk2) {
        if (pk2.l != null) {
            pk2.l.a((pk)null);
        }
        if (pk2.m != null) {
            pk2.a((pk)null);
        }
        pk2.J();
        if (pk2 instanceof wn) {
            this.j.remove(pk2);
            UUID uUID = pk2.aK();
            Map<UUID, wn> map = this.playersById;
            if (map.get(uUID) == pk2) {
                map.remove(uUID);
            }
            this.d();
            this.b(pk2);
        }
    }

    public void f(pk pk2) {
        pk2.J();
        if (pk2 instanceof wn) {
            this.j.remove(pk2);
            UUID uUID = pk2.aK();
            Map<UUID, wn> map = this.playersById;
            if (map.get(uUID) == pk2) {
                map.remove(uUID);
            }
            this.d();
        }
        int n2 = pk2.ae;
        int n3 = pk2.ag;
        if (pk2.ad && this.a(n2, n3, true)) {
            this.a(n2, n3).b(pk2);
        }
        this.f.remove(pk2);
        this.b(pk2);
    }

    public void a(ado ado2) {
        this.u.add(ado2);
    }

    public void b(ado ado2) {
        this.u.remove(ado2);
    }

    public List<aug> a(pk pk2, aug aug2) {
        alz alz2;
        ArrayList arrayList = Lists.newArrayList();
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)(aug2.d + 1.0));
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)(aug2.e + 1.0));
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)(aug2.f + 1.0));
        ams ams2 = this.af();
        boolean bl2 = pk2.aT();
        boolean bl3 = this.a(ams2, pk2);
        alz alz3 = afi.b.Q();
        cj.a a2 = this.mutablePos;
        for (int i2 = n2; i2 < n3; ++i2) {
            for (int i3 = n6; i3 < n7; ++i3) {
                if (!this.e((cj)a2.c(i2, 64, i3))) continue;
                for (int i4 = n4 - 1; i4 < n5; ++i4) {
                    a2.c(i2, i4, i3);
                    if (bl2 && bl3) {
                        pk2.h(false);
                    } else if (!bl2 && !bl3) {
                        pk2.h(true);
                    }
                    alz2 = alz3;
                    if (ams2.a((cj)a2) || !bl3) {
                        alz2 = this.p((cj)a2);
                    }
                    alz2.c().a(this, (cj)a2, alz2, aug2, arrayList, pk2);
                }
            }
        }
        double d2 = 0.25;
        aug aug3 = this.mutableBox;
        aug3.copyFrom(aug2).expandThis(d2, d2, d2);
        alz2 = this.b(pk2, aug3);
        for (int i5 = 0; i5 < alz2.size(); ++i5) {
            if (pk2.l == alz2 || pk2.m == alz2) continue;
            aug aug4 = ((pk)alz2.get(i5)).S();
            if (aug4 != null && aug4.b(aug2)) {
                arrayList.add(aug4);
            }
            if ((aug4 = pk2.j((pk)alz2.get(i5))) == null || !aug4.b(aug2)) continue;
            arrayList.add(aug4);
        }
        return arrayList;
    }

    public boolean a(ams ams2, pk pk2) {
        double d2 = ams2.b();
        double d3 = ams2.c();
        double d4 = ams2.d();
        double d5 = ams2.e();
        if (pk2.aT()) {
            d2 += 1.0;
            d3 += 1.0;
            d4 -= 1.0;
            d5 -= 1.0;
        } else {
            d2 -= 1.0;
            d3 -= 1.0;
            d4 += 1.0;
            d5 += 1.0;
        }
        return pk2.s > d2 && pk2.s < d4 && pk2.u > d3 && pk2.u < d5;
    }

    public List<aug> a(aug aug2) {
        ArrayList arrayList = Lists.newArrayList();
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)(aug2.d + 1.0));
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)(aug2.e + 1.0));
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)(aug2.f + 1.0));
        cj.a a2 = this.mutablePos;
        for (int i2 = n2; i2 < n3; ++i2) {
            for (int i3 = n6; i3 < n7; ++i3) {
                if (!this.e((cj)a2.c(i2, 64, i3))) continue;
                for (int i4 = n4 - 1; i4 < n5; ++i4) {
                    a2.c(i2, i4, i3);
                    alz alz2 = i2 >= -30000000 && i2 < 30000000 && i3 >= -30000000 && i3 < 30000000 ? this.p((cj)a2) : afi.h.Q();
                    alz2.c().a(this, (cj)a2, alz2, aug2, arrayList, null);
                }
            }
        }
        return arrayList;
    }

    public int a(float f2) {
        float f3 = this.c(f2);
        float f4 = 1.0f - (ns.b((float)(f3 * (float)Math.PI * 2.0f)) * 2.0f + 0.5f);
        f4 = ns.a((float)f4, (float)0.0f, (float)1.0f);
        f4 = 1.0f - f4;
        f4 = (float)((double)f4 * (1.0 - (double)(this.j(f2) * 5.0f) / 16.0));
        f4 = (float)((double)f4 * (1.0 - (double)(this.h(f2) * 5.0f) / 16.0));
        f4 = 1.0f - f4;
        return (int)(f4 * 11.0f);
    }

    public float b(float f2) {
        float f3 = this.c(f2);
        float f4 = 1.0f - (ns.b((float)(f3 * (float)Math.PI * 2.0f)) * 2.0f + 0.2f);
        f4 = ns.a((float)f4, (float)0.0f, (float)1.0f);
        f4 = 1.0f - f4;
        f4 = (float)((double)f4 * (1.0 - (double)(this.j(f2) * 5.0f) / 16.0));
        f4 = (float)((double)f4 * (1.0 - (double)(this.h(f2) * 5.0f) / 16.0));
        return f4 * 0.8f + 0.2f;
    }

    public aui a(pk pk2, float f2) {
        float f3;
        float f4;
        float f5 = this.c(f2);
        float f6 = ns.b((float)(f5 * (float)Math.PI * 2.0f)) * 2.0f + 0.5f;
        f6 = ns.a((float)f6, (float)0.0f, (float)1.0f);
        int n2 = ns.c((double)pk2.s);
        int n3 = ns.c((double)pk2.t);
        int n4 = ns.c((double)pk2.u);
        cj.a a2 = this.mutablePos.c(n2, n3, n4);
        ady ady2 = this.b((cj)a2);
        float f7 = ady2.a((cj)a2);
        int n5 = ady2.a(f7);
        float f8 = (float)(n5 >> 16 & 0xFF) / 255.0f;
        float f9 = (float)(n5 >> 8 & 0xFF) / 255.0f;
        float f10 = (float)(n5 & 0xFF) / 255.0f;
        f8 *= f6;
        f9 *= f6;
        f10 *= f6;
        float f11 = this.j(f2);
        if (f11 > 0.0f) {
            f4 = (f8 * 0.3f + f9 * 0.59f + f10 * 0.11f) * 0.6f;
            f3 = 1.0f - f11 * 0.75f;
            f8 = f8 * f3 + f4 * (1.0f - f3);
            f9 = f9 * f3 + f4 * (1.0f - f3);
            f10 = f10 * f3 + f4 * (1.0f - f3);
        }
        if ((f4 = this.h(f2)) > 0.0f) {
            f3 = (f8 * 0.3f + f9 * 0.59f + f10 * 0.11f) * 0.2f;
            float f12 = 1.0f - f4 * 0.75f;
            f8 = f8 * f12 + f3 * (1.0f - f12);
            f9 = f9 * f12 + f3 * (1.0f - f12);
            f10 = f10 * f12 + f3 * (1.0f - f12);
        }
        if (this.J > 0) {
            f3 = (float)this.J - f2;
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            f8 = f8 * (1.0f - (f3 *= 0.45f)) + 0.8f * f3;
            f9 = f9 * (1.0f - f3) + 0.8f * f3;
            f10 = f10 * (1.0f - f3) + 1.0f * f3;
        }
        return this.skyColorVec.set(f8, f9, f10);
    }

    public float c(float f2) {
        return this.t.a(this.x.g(), f2);
    }

    public int x() {
        return this.t.a(this.x.g());
    }

    public float y() {
        return anm.a[this.t.a(this.x.g())];
    }

    public float d(float f2) {
        float f3 = this.c(f2);
        return f3 * (float)Math.PI * 2.0f;
    }

    public aui e(float f2) {
        float f3;
        float f4;
        float f5 = this.c(f2);
        float f6 = ns.b((float)(f5 * (float)Math.PI * 2.0f)) * 2.0f + 0.5f;
        f6 = ns.a((float)f6, (float)0.0f, (float)1.0f);
        float f7 = (float)(this.d >> 16 & 0xFFL) / 255.0f;
        float f8 = (float)(this.d >> 8 & 0xFFL) / 255.0f;
        float f9 = (float)(this.d & 0xFFL) / 255.0f;
        float f10 = this.j(f2);
        if (f10 > 0.0f) {
            f4 = (f7 * 0.3f + f8 * 0.59f + f9 * 0.11f) * 0.6f;
            f3 = 1.0f - f10 * 0.95f;
            f7 = f7 * f3 + f4 * (1.0f - f3);
            f8 = f8 * f3 + f4 * (1.0f - f3);
            f9 = f9 * f3 + f4 * (1.0f - f3);
        }
        f7 *= f6 * 0.9f + 0.1f;
        f8 *= f6 * 0.9f + 0.1f;
        f9 *= f6 * 0.85f + 0.15f;
        f4 = this.h(f2);
        if (f4 > 0.0f) {
            f3 = (f7 * 0.3f + f8 * 0.59f + f9 * 0.11f) * 0.2f;
            float f11 = 1.0f - f4 * 0.95f;
            f7 = f7 * f11 + f3 * (1.0f - f11);
            f8 = f8 * f11 + f3 * (1.0f - f11);
            f9 = f9 * f11 + f3 * (1.0f - f11);
        }
        return new aui(f7, f8, f9);
    }

    public aui f(float f2) {
        float f3 = this.c(f2);
        return this.t.b(f3, f2);
    }

    public int getPrecipitationHeight(int n2, int n3) {
        return this.a(n2 >> 4, n3 >> 4).getPrecipitationHeight(n2, n3);
    }

    public cj q(cj cj2) {
        return this.f(cj2).h(cj2);
    }

    public cj r(cj cj2) {
        cj cj3;
        arm arm2;
        amy amy2 = this.f(cj2);
        cj cj4 = new cj(cj2.n(), amy2.g() + 16, cj2.p());
        while (!(cj4.o() < 0 || (arm2 = amy2.a(cj3 = cj4.b()).t()).c() && arm2 != arm.j)) {
            cj4 = cj3;
        }
        return cj4;
    }

    public float g(float f2) {
        float f3 = this.c(f2);
        float f4 = 1.0f - (ns.b((float)(f3 * (float)Math.PI * 2.0f)) * 2.0f + 0.25f);
        f4 = ns.a((float)f4, (float)0.0f, (float)1.0f);
        return f4 * f4 * 0.5f;
    }

    public void a(cj cj2, afh afh2, int n2) {
    }

    public void a(cj cj2, afh afh2, int n2, int n3) {
    }

    public void b(cj cj2, afh afh2, int n2, int n3) {
    }

    /*
     * WARNING - void declaration
     */
    public void i() {
        int n2;
        int n3;
        int n4;
        this.B.a("entities");
        this.B.a("global");
        for (n4 = 0; n4 < this.k.size(); ++n4) {
            pk object2 = this.k.get(n4);
            try {
                ++object2.W;
                object2.t_();
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Ticking entity");
                c c2 = b2.a("Entity being ticked");
                if (object2 == null) {
                    c2.a("Entity", (Object)"~~NULL~~");
                } else {
                    object2.a(c2);
                }
                throw new e(b2);
            }
            if (!object2.I) continue;
            this.k.remove(n4--);
        }
        this.B.c("remove");
        if (!this.unloadedEntityList.isEmpty()) {
            this.f.removeAll(this.unloadedEntityList);
            for (pk i2 : this.unloadedEntityList) {
                n3 = i2.ae;
                n2 = i2.ag;
                if (i2.ad && this.a(n3, n2, true)) {
                    this.a(n3, n2).b(i2);
                    if (db.getInstance().fC().ayv()) {
                        i2.ad = false;
                    }
                }
                this.b(i2);
            }
            this.unloadedEntityList.clear();
        }
        this.B.c("regular");
        for (n4 = 0; n4 < this.f.size(); ++n4) {
            pk pk2 = this.f.get(n4);
            if (pk2.m != null) {
                if (!pk2.m.I && pk2.m.l == pk2) continue;
                pk2.m.l = null;
                pk2.m = null;
            }
            if (!pk2.I) {
                this.B.a("tick");
                try {
                    this.g(pk2);
                }
                catch (Throwable throwable) {
                    b b3 = b.a(throwable, "Ticking entity");
                    c c3 = b3.a("Entity being ticked");
                    pk2.a(c3);
                    throw new e(b3);
                }
                this.B.b();
            }
            this.B.a("remove");
            if (pk2.I) {
                n3 = pk2.ae;
                n2 = pk2.ag;
                if (pk2.ad && this.a(n3, n2, true)) {
                    this.a(n3, n2).b(pk2);
                }
                this.f.remove(n4--);
                this.b(pk2);
            }
            this.B.b();
        }
        this.B.c("blockEntities");
        this.M = true;
        Iterator<akw> iterator = this.i.iterator();
        while (iterator.hasNext()) {
            cj cj2;
            akw akw2 = iterator.next();
            if (!akw2.x() && akw2.t() && this.e(cj2 = akw2.v()) && this.N.a(cj2)) {
                try {
                    ((km)akw2).c();
                }
                catch (Throwable throwable) {
                    b b4 = b.a(throwable, "Ticking block entity");
                    c c4 = b4.a("Block entity being ticked");
                    akw2.a(c4);
                    throw new e(b4);
                }
            }
            if (!akw2.x()) continue;
            iterator.remove();
            this.h.remove(akw2);
            if (!this.e(akw2.v())) continue;
            this.f(akw2.v()).e(akw2.v());
        }
        this.M = false;
        if (!this.c.isEmpty()) {
            int n5;
            int n6 = this.c.size();
            int n7 = n6 * (n5 = this.i.size()) + n6 * (n2 = this.h.size());
            if (n7 > 500000) {
                cX.a(this.c, this.i, this.h);
            } else {
                this.i.removeAll(this.c);
                this.h.removeAll(this.c);
                this.c.clear();
            }
        }
        this.B.c("pendingBlockEntities");
        if (!this.b.isEmpty()) {
            void var2_13;
            boolean bl2 = false;
            while (var2_13 < this.b.size()) {
                akw akw3 = this.b.get((int)var2_13);
                if (!akw3.x()) {
                    if (!this.h.contains(akw3)) {
                        this.a(akw3);
                    }
                    if (this.e(akw3.v())) {
                        this.f(akw3.v()).a(akw3.v(), akw3);
                    }
                    this.h(akw3.v());
                }
                ++var2_13;
            }
            this.b.clear();
        }
        this.B.b();
        this.B.b();
    }

    public boolean a(akw akw2) {
        boolean bl2 = this.h.add(akw2);
        if (bl2 && akw2 instanceof km) {
            this.i.add(akw2);
        }
        return bl2;
    }

    public void a(Collection<akw> collection) {
        if (this.M) {
            this.b.addAll(collection);
        } else {
            for (akw akw2 : collection) {
                this.h.add(akw2);
                if (!(akw2 instanceof km)) continue;
                this.i.add(akw2);
            }
        }
    }

    public void g(pk pk2) {
        this.a(pk2, true);
    }

    public void a(pk pk2, boolean bl2) {
        int n2 = ns.c((double)pk2.s);
        int n3 = ns.c((double)pk2.u);
        int n4 = 32;
        if (!bl2 || this.a(n2 - n4, 0, n3 - n4, n2 + n4, 0, n3 + n4, true)) {
            pk2.P = pk2.s;
            pk2.Q = pk2.t;
            pk2.R = pk2.u;
            pk2.A = pk2.y;
            pk2.B = pk2.z;
            if (bl2 && pk2.ad) {
                ++pk2.W;
                if (pk2.m != null) {
                    pk2.ak();
                } else {
                    pk2.t_();
                }
            }
            this.B.a("chunkCheck");
            if (Double.isNaN(pk2.s) || Double.isInfinite(pk2.s)) {
                pk2.s = pk2.P;
            }
            if (Double.isNaN(pk2.t) || Double.isInfinite(pk2.t)) {
                pk2.t = pk2.Q;
            }
            if (Double.isNaN(pk2.u) || Double.isInfinite(pk2.u)) {
                pk2.u = pk2.R;
            }
            if (Double.isNaN(pk2.z) || Double.isInfinite(pk2.z)) {
                pk2.z = pk2.B;
            }
            if (Double.isNaN(pk2.y) || Double.isInfinite(pk2.y)) {
                pk2.y = pk2.A;
            }
            int n5 = ns.c((double)(pk2.s / 16.0));
            int n6 = ns.c((double)(pk2.t / 16.0));
            int n7 = ns.c((double)(pk2.u / 16.0));
            if (!pk2.ad || pk2.ae != n5 || pk2.af != n6 || pk2.ag != n7) {
                if (pk2.ad && this.a(pk2.ae, pk2.ag, true)) {
                    this.a(pk2.ae, pk2.ag).a(pk2, pk2.af);
                }
                if (this.a(n5, n7, true)) {
                    pk2.ad = true;
                    this.a(n5, n7).a(pk2);
                } else {
                    pk2.ad = false;
                }
            }
            this.B.b();
            if (bl2 && pk2.ad && pk2.l != null) {
                if (!pk2.l.I && pk2.l.m == pk2) {
                    this.g(pk2.l);
                } else {
                    pk2.l.m = null;
                    pk2.l = null;
                }
            }
        }
    }

    public boolean b(aug aug2) {
        return this.a(aug2, (pk)null);
    }

    public boolean a(aug aug2, pk pk2) {
        List<pk> list = this.b((pk)null, aug2);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            pk pk3 = list.get(i2);
            if (pk3.I || !pk3.k || pk3 == pk2 || pk2 != null && (pk2.m == pk3 || pk2.l == pk3)) continue;
            return false;
        }
        return true;
    }

    public boolean c(aug aug2) {
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)aug2.d);
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)aug2.e);
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)aug2.f);
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    afh afh2 = this.getBlockState(i2, i3, i4).c();
                    if (afh2.t() == arm.a) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean d(aug aug2) {
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)aug2.d);
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)aug2.e);
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)aug2.f);
        cj.a a2 = new cj.a();
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    afh afh2 = this.p((cj)a2.c(i2, i3, i4)).c();
                    if (!afh2.t().d()) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean e(aug aug2) {
        int n2;
        int n3 = ns.c((double)aug2.a);
        int n4 = ns.c((double)(aug2.d + 1.0));
        int n5 = ns.c((double)aug2.b);
        int n6 = ns.c((double)(aug2.e + 1.0));
        int n7 = ns.c((double)aug2.c);
        if (this.a(n3, n5, n7, n4, n6, n2 = ns.c((double)(aug2.f + 1.0)), true)) {
            for (int i2 = n3; i2 < n4; ++i2) {
                for (int i3 = n5; i3 < n6; ++i3) {
                    for (int i4 = n7; i4 < n2; ++i4) {
                        afh afh2 = this.getBlockState(i2, i3, i4).c();
                        if (afh2 != afi.ab && afh2 != afi.k && afh2 != afi.l) continue;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean a(aug aug2, arm arm2, pk pk2) {
        int n2;
        int n3 = ns.c((double)aug2.a);
        int n4 = ns.c((double)(aug2.d + 1.0));
        int n5 = ns.c((double)aug2.b);
        int n6 = ns.c((double)(aug2.e + 1.0));
        int n7 = ns.c((double)aug2.c);
        if (!this.a(n3, n5, n7, n4, n6, n2 = ns.c((double)(aug2.f + 1.0)), true)) {
            return false;
        }
        boolean bl2 = false;
        aui aui2 = this.materialAccelerationVec;
        aui2.a = 0.0;
        aui2.b = 0.0;
        aui2.c = 0.0;
        cj.a a2 = this.mutablePos;
        for (int i2 = n3; i2 < n4; ++i2) {
            for (int i3 = n5; i3 < n6; ++i3) {
                for (int i4 = n7; i4 < n2; ++i4) {
                    double d2;
                    a2.c(i2, i3, i4);
                    alz alz2 = this.p((cj)a2);
                    afh afh2 = alz2.c();
                    if (afh2.t() != arm2 || !((double)n6 >= (d2 = (double)((float)(i3 + 1) - ahv.b((Integer)alz2.b((amo)ahv.b)))))) continue;
                    bl2 = true;
                    aui2 = afh2.a(this, (cj)a2, pk2, aui2);
                }
            }
        }
        if (pk2.aL()) {
            double d3;
            double d4 = aui2.b();
            if (d3 > 0.0) {
                double d5 = aui2.a / d4;
                double d6 = aui2.b / d4;
                double d7 = aui2.c / d4;
                double d8 = 0.014;
                pk2.v += d5 * d8;
                pk2.w += d6 * d8;
                pk2.x += d7 * d8;
            }
        }
        return bl2;
    }

    public boolean a(aug aug2, arm arm2) {
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)(aug2.d + 1.0));
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)(aug2.e + 1.0));
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)(aug2.f + 1.0));
        for (int i2 = n2; i2 < n3; ++i2) {
            for (int i3 = n4; i3 < n5; ++i3) {
                for (int i4 = n6; i4 < n7; ++i4) {
                    if (this.getBlockState(i2, i3, i4).c().t() != arm2) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean b(aug aug2, arm arm2) {
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)(aug2.d + 1.0));
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)(aug2.e + 1.0));
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)(aug2.f + 1.0));
        for (int i2 = n2; i2 < n3; ++i2) {
            for (int i3 = n4; i3 < n5; ++i3) {
                for (int i4 = n6; i4 < n7; ++i4) {
                    alz alz2 = this.getBlockState(i2, i3, i4);
                    afh afh2 = alz2.c();
                    if (afh2.t() != arm2) continue;
                    int n8 = (Integer)alz2.b((amo)ahv.b);
                    double d2 = i3 + 1;
                    if (n8 < 8) {
                        d2 = (double)(i3 + 1) - (double)n8 / 8.0;
                    }
                    if (!(d2 >= aug2.b)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public adi a(pk pk2, double d2, double d3, double d4, float f2, boolean bl2) {
        return this.a(pk2, d2, d3, d4, f2, false, bl2);
    }

    public adi a(pk pk2, double d2, double d3, double d4, float f2, boolean bl2, boolean bl3) {
        adi adi2 = new adi(this, pk2, d2, d3, d4, f2, bl2, bl3);
        adi2.a();
        adi2.a(true);
        return adi2;
    }

    public float a(aui aui2, aug aug2) {
        double d2 = 1.0 / ((aug2.d - aug2.a) * 2.0 + 1.0);
        double d3 = 1.0 / ((aug2.e - aug2.b) * 2.0 + 1.0);
        double d4 = 1.0 / ((aug2.f - aug2.c) * 2.0 + 1.0);
        double d5 = (1.0 - Math.floor(1.0 / d2) * d2) / 2.0;
        double d6 = (1.0 - Math.floor(1.0 / d4) * d4) / 2.0;
        if (d2 >= 0.0 && d3 >= 0.0 && d4 >= 0.0) {
            int n2 = 0;
            int n3 = 0;
            float f2 = 0.0f;
            while (f2 <= 1.0f) {
                float f3 = 0.0f;
                while (f3 <= 1.0f) {
                    float f4 = 0.0f;
                    while (f4 <= 1.0f) {
                        double d7 = aug2.a + (aug2.d - aug2.a) * (double)f2;
                        double d8 = aug2.b + (aug2.e - aug2.b) * (double)f3;
                        double d9 = aug2.c + (aug2.f - aug2.c) * (double)f4;
                        if (this.a(new aui(d7 + d5, d8, d9 + d6), aui2) == null) {
                            ++n2;
                        }
                        ++n3;
                        f4 = (float)((double)f4 + d4);
                    }
                    f3 = (float)((double)f3 + d3);
                }
                f2 = (float)((double)f2 + d2);
            }
            return (float)n2 / (float)n3;
        }
        return 0.0f;
    }

    public boolean a(wn wn2, cj cj2, cq cq2) {
        if (this.p(cj2 = cj2.a(cq2)).c() == afi.ab) {
            this.a(wn2, 1004, cj2, 0);
            this.g(cj2);
            return true;
        }
        return false;
    }

    public String z() {
        return "All: " + this.f.size();
    }

    public String A() {
        return this.v.f();
    }

    public akw s(cj cj2) {
        akw akw2;
        int n2;
        if (!this.a(cj2)) {
            return null;
        }
        akw akw3 = null;
        if (this.M) {
            for (n2 = 0; n2 < this.b.size(); ++n2) {
                akw2 = this.b.get(n2);
                if (akw2.x() || !akw2.v().equals((Object)cj2)) continue;
                akw3 = akw2;
                break;
            }
        }
        if (akw3 == null) {
            akw3 = this.f(cj2).a(cj2, amy.a.a);
        }
        if (akw3 == null) {
            for (n2 = 0; n2 < this.b.size(); ++n2) {
                akw2 = this.b.get(n2);
                if (akw2.x() || !akw2.v().equals((Object)cj2)) continue;
                akw3 = akw2;
                break;
            }
        }
        return akw3;
    }

    public void a(cj cj2, akw akw2) {
        if (akw2 != null && !akw2.x()) {
            if (this.M) {
                akw2.a(cj2);
                Iterator<akw> iterator = this.b.iterator();
                while (iterator.hasNext()) {
                    akw akw3 = iterator.next();
                    if (!akw3.v().equals((Object)cj2)) continue;
                    akw3.y();
                    iterator.remove();
                }
                this.b.add(akw2);
            } else {
                this.a(akw2);
                this.f(cj2).a(cj2, akw2);
            }
        }
    }

    public void t(cj cj2) {
        akw akw2 = this.s(cj2);
        if (akw2 != null && this.M) {
            akw2.y();
            this.b.remove(akw2);
        } else {
            if (akw2 != null) {
                this.b.remove(akw2);
                this.h.remove(akw2);
                this.i.remove(akw2);
            }
            this.f(cj2).e(cj2);
        }
    }

    public void b(akw akw2) {
        this.c.add(akw2);
    }

    public boolean u(cj cj2) {
        alz alz2 = this.p(cj2);
        aug aug2 = alz2.c().a(this, cj2, alz2);
        return aug2 != null && aug2.a() >= 1.0;
    }

    public static boolean doesBlockHaveSolidTopSurface(adm adm2, int n2, int n3, int n4) {
        alz alz2 = adm2.getBlockState(n2, n3, n4);
        afh afh2 = alz2.c();
        return afh2.t().k() && afh2.d() ? true : (afh2 instanceof aju ? alz2.b((amo)aju.b) == aju.a.a : (afh2 instanceof ahh ? alz2.b((amo)ahh.a) == ahh.a.a : (afh2 instanceof ahn ? true : (afh2 instanceof ajp ? (Integer)alz2.b((amo)ajp.a) == 7 : false))));
    }

    public static boolean a(adq adq2, cj cj2) {
        alz alz2 = adq2.p(cj2);
        afh afh2 = alz2.c();
        return afh2.t().k() && afh2.d() ? true : (afh2 instanceof aju ? alz2.b((amo)aju.b) == aju.a.a : (afh2 instanceof ahh ? alz2.b((amo)ahh.a) == ahh.a.a : (afh2 instanceof ahn ? true : (afh2 instanceof ajp ? (Integer)alz2.b((amo)ajp.a) == 7 : false))));
    }

    public boolean d(cj cj2, boolean bl2) {
        if (!this.a(cj2)) {
            return bl2;
        }
        amy amy2 = this.v.a(cj2);
        if (amy2.f()) {
            return bl2;
        }
        afh afh2 = this.p(cj2).c();
        return afh2.t().k() && afh2.d();
    }

    public void B() {
        int n2 = this.a(1.0f);
        if (n2 != this.I) {
            this.I = n2;
        }
    }

    public void a(boolean bl2, boolean bl3) {
        this.F = bl2;
        this.G = bl3;
    }

    public void c() {
        this.p();
    }

    protected void C() {
        if (this.x.p()) {
            this.p = 1.0f;
            if (this.x.n()) {
                this.r = 1.0f;
            }
        }
    }

    protected void p() {
        if (!this.t.o() && !this.D) {
            int n2;
            int n3 = this.x.A();
            if (n3 > 0) {
                this.x.i(--n3);
                this.x.f(this.x.n() ? 1 : 2);
                this.x.g(this.x.p() ? 1 : 2);
            }
            if ((n2 = this.x.o()) <= 0) {
                if (this.x.n()) {
                    this.x.f(this.s.nextInt(12000) + 3600);
                } else {
                    this.x.f(this.s.nextInt(168000) + 12000);
                }
            } else {
                this.x.f(--n2);
                if (n2 <= 0) {
                    this.x.a(!this.x.n());
                }
            }
            this.q = this.r;
            this.r = this.x.n() ? (float)((double)this.r + 0.01) : (float)((double)this.r - 0.01);
            this.r = ns.a((float)this.r, (float)0.0f, (float)1.0f);
            int n4 = this.x.q();
            if (n4 <= 0) {
                if (this.x.p()) {
                    this.x.g(this.s.nextInt(12000) + 12000);
                } else {
                    this.x.g(this.s.nextInt(168000) + 12000);
                }
            } else {
                this.x.g(--n4);
                if (n4 <= 0) {
                    this.x.b(!this.x.p());
                }
            }
            this.o = this.p;
            this.p = this.x.p() ? (float)((double)this.p + 0.01) : (float)((double)this.p - 0.01);
            this.p = ns.a((float)this.p, (float)0.0f, (float)1.0f);
        }
    }

    protected void D() {
        int n2;
        int n3;
        int n4;
        wn wn2;
        this.B.a("buildList");
        if (this instanceof bdb && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
            UP uP2 = db.minecraft.UP();
            if (uP2 != null) {
                wn2 = (wn)uP2.Za();
                n4 = ns.c((double)(wn2.s / 16.0));
                if (!net.badlion.clientcommon.hooks.d.an(n4, n3 = ns.c((double)(wn2.u / 16.0)))) {
                    this.E.clear();
                    n2 = this.q();
                    if (net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE != -1) {
                        n2 = Math.min(n2, net.badlion.clientcommon.hooks.d.SERVER_VIEW_DISTANCE);
                    }
                    for (int i2 = -n2; i2 <= n2; ++i2) {
                        for (int i3 = -n2; i3 <= n2; ++i3) {
                            this.E.add(new adg(i2 + n4, i3 + n3));
                        }
                    }
                }
            }
        } else {
            this.E.clear();
            for (int i4 = 0; i4 < this.j.size(); ++i4) {
                wn2 = this.j.get(i4);
                n4 = ns.c((double)(wn2.s / 16.0));
                n3 = ns.c((double)(wn2.u / 16.0));
                n2 = this.q();
                for (int i5 = -n2; i5 <= n2; ++i5) {
                    for (int i6 = -n2; i6 <= n2; ++i6) {
                        this.E.add(new adg(i5 + n4, i6 + n3));
                    }
                }
            }
        }
        this.B.b();
        if (this.L > 0) {
            --this.L;
        }
        this.B.a("playerCheckLight");
        if (!this.j.isEmpty()) {
            int n5 = this.s.nextInt(this.j.size());
            wn2 = this.j.get(n5);
            n4 = ns.c((double)wn2.s) + this.s.nextInt(11) - 5;
            n3 = ns.c((double)wn2.t) + this.s.nextInt(11) - 5;
            n2 = ns.c((double)wn2.u) + this.s.nextInt(11) - 5;
            this.x(new cj(n4, n3, n2));
        }
        this.B.b();
    }

    protected abstract int q();

    protected void a(int n2, int n3, amy amy2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            return;
        }
        this.B.c("moodSound");
        if (this.L == 0 && !this.D) {
            wn wn2;
            this.m = this.m * 3 + 1013904223;
            int n4 = this.m >> 2;
            int n5 = n4 & 0xF;
            int n6 = n4 >> 8 & 0xF;
            int n7 = n4 >> 16 & 0xFF;
            afh afh2 = amy2.a(n5, n7, n6);
            if (afh2.t() == arm.a && this.getLight(n5 += n2, n7, n6 += n3) <= this.s.nextInt(8) && this.getLightFor(ads.a, n5, n7, n6) <= 0 && (wn2 = this.a((double)n5 + 0.5, (double)n7 + 0.5, (double)n6 + 0.5, 8.0)) != null && wn2.e((double)n5 + 0.5, (double)n7 + 0.5, (double)n6 + 0.5) > 4.0) {
                this.a((double)n5 + 0.5, (double)n7 + 0.5, (double)n6 + 0.5, "ambient.cave.cave", 0.7f, 0.8f + this.s.nextFloat() * 0.2f);
                this.L = this.s.nextInt(12000) + 6000;
            }
        }
        this.B.c("checkLight");
        amy2.m();
    }

    protected void h() {
        this.D();
    }

    public void a(afh afh2, cj cj2, Random random) {
        this.e = true;
        afh2.b(this, cj2, this.p(cj2), random);
        this.e = false;
    }

    public boolean v(cj cj2) {
        return this.e(cj2, false);
    }

    public boolean w(cj cj2) {
        return this.e(cj2, true);
    }

    public boolean e(cj cj2, boolean bl2) {
        alz alz2;
        afh afh2;
        ady ady2 = this.b(cj2);
        float f2 = ady2.a(cj2);
        if (f2 > 0.15f) {
            return false;
        }
        if (cj2.o() >= 0 && cj2.o() < 256 && this.b(ads.b, cj2) < 10 && ((afh2 = (alz2 = this.p(cj2)).c()) == afi.j || afh2 == afi.i) && (Integer)alz2.b((amo)ahv.b) == 0) {
            boolean bl3;
            if (!bl2) {
                return true;
            }
            boolean bl4 = bl3 = this.F(cj2.e()) && this.F(cj2.f()) && this.F(cj2.c()) && this.F(cj2.d());
            if (!bl3) {
                return true;
            }
        }
        return false;
    }

    private boolean F(cj cj2) {
        return this.p(cj2).c().t() == arm.h;
    }

    public boolean f(cj cj2, boolean bl2) {
        afh afh2;
        ady ady2 = this.b(cj2);
        float f2 = ady2.a(cj2);
        if (f2 > 0.15f) {
            return false;
        }
        if (!bl2) {
            return true;
        }
        return cj2.o() >= 0 && cj2.o() < 256 && this.b(ads.b, cj2) < 10 && (afh2 = this.p(cj2).c()).t() == arm.a && afi.aH.d(this, cj2);
    }

    public boolean x(cj cj2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
            return true;
        }
        boolean bl2 = false;
        if (!this.t.o()) {
            bl2 |= this.c(ads.a, cj2);
        }
        return bl2 |= this.c(ads.b, cj2);
    }

    private int getRawLight(int n2, int n3, int n4, ads ads2) {
        if (ads2 == ads.a && this.canSeeSky(n2, n3, n4)) {
            return 15;
        }
        afh afh2 = this.getBlockState(n2, n3, n4).c();
        int n5 = ads2 == ads.a ? 0 : afh2.r();
        int n6 = afh2.p();
        if (n6 >= 15 && afh2.r() > 0) {
            n6 = 1;
        }
        if (n6 < 1) {
            n6 = 1;
        }
        if (n6 >= 15) {
            return 0;
        }
        if (n5 >= 14) {
            return n5;
        }
        for (cq cq2 : cq.n) {
            int n7 = this.getLightFor(ads2, n2 + cq2.g(), n3 + cq2.h(), n4 + cq2.i()) - n6;
            if (n7 > n5) {
                n5 = n7;
            }
            if (n5 < 14) continue;
            return n5;
        }
        return n5;
    }

    private int a(cj cj2, ads ads2) {
        return this.getRawLight(cj2.n(), cj2.o(), cj2.p(), ads2);
    }

    public boolean c(ads ads2, cj cj2) {
        if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getSmoothLightning().isFalse() || !db.minecraft.isMainThread()) {
            return this.checkLightForInternal(ads2, cj2);
        }
        return this.lightingExecutor.a(ads2, cj2, this);
    }

    public boolean checkLightForInternal(ads ads2, cj cj2) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10;
        if (!this.a(cj2, 17, false)) {
            return false;
        }
        int n11 = 0;
        int n12 = 0;
        this.B.a("getBrightness");
        int n13 = this.b(ads2, cj2);
        int n14 = this.a(cj2, ads2);
        int n15 = cj2.n();
        int n16 = cj2.o();
        int n17 = cj2.p();
        if (n14 > n13) {
            this.H[n12++] = 133152;
        } else if (n14 < n13) {
            this.H[n12++] = 0x20820 | n13 << 18;
            while (n11 < n12) {
                n10 = this.H[n11++];
                n9 = (n10 & 0x3F) - 32 + n15;
                n8 = (n10 >> 6 & 0x3F) - 32 + n16;
                n7 = (n10 >> 12 & 0x3F) - 32 + n17;
                n6 = n10 >> 18 & 0xF;
                n5 = this.getLightFor(ads2, n9, n8, n7);
                if (n5 != n6) continue;
                this.setLightFor(ads2, n9, n8, n7, 0);
                if (n6 <= 0 || (n4 = ns.a((int)(n9 - n15))) + (n3 = ns.a((int)(n8 - n16))) + (n2 = ns.a((int)(n7 - n17))) >= 17) continue;
                for (cq cq2 : cq.n) {
                    int n18 = n9 + cq2.g();
                    int n19 = n8 + cq2.h();
                    int n20 = n7 + cq2.i();
                    int n21 = Math.max(1, this.getBlockState(n18, n19, n20).c().p());
                    n5 = this.getLightFor(ads2, n18, n19, n20);
                    if (n5 != n6 - n21 || n12 >= this.H.length) continue;
                    this.H[n12++] = n18 - n15 + 32 | n19 - n16 + 32 << 6 | n20 - n17 + 32 << 12 | n6 - n21 << 18;
                }
            }
            n11 = 0;
        }
        this.B.b();
        this.B.a("checkedPosition < toCheckCount");
        while (n11 < n12) {
            boolean bl2;
            n10 = this.H[n11++];
            n9 = (n10 & 0x3F) - 32 + n15;
            n8 = (n10 >> 6 & 0x3F) - 32 + n16;
            n7 = (n10 >> 12 & 0x3F) - 32 + n17;
            n6 = this.getLightFor(ads2, n9, n8, n7);
            n5 = this.getRawLight(n9, n8, n7, ads2);
            if (n5 == n6) continue;
            this.setLightFor(ads2, n9, n8, n7, n5);
            if (n5 <= n6) continue;
            n4 = Math.abs(n9 - n15);
            n3 = Math.abs(n8 - n16);
            n2 = Math.abs(n7 - n17);
            boolean bl3 = bl2 = n12 < this.H.length - 6;
            if (n4 + n3 + n2 >= 17 || !bl2) continue;
            if (this.getLightFor(ads2, n9 - 1, n8, n7) < n5) {
                this.H[n12++] = n9 - 1 - n15 + 32 + (n8 - n16 + 32 << 6) + (n7 - n17 + 32 << 12);
            }
            if (this.getLightFor(ads2, n9 + 1, n8, n7) < n5) {
                this.H[n12++] = n9 + 1 - n15 + 32 + (n8 - n16 + 32 << 6) + (n7 - n17 + 32 << 12);
            }
            if (this.getLightFor(ads2, n9, n8 - 1, n7) < n5) {
                this.H[n12++] = n9 - n15 + 32 + (n8 - 1 - n16 + 32 << 6) + (n7 - n17 + 32 << 12);
            }
            if (this.getLightFor(ads2, n9, n8 + 1, n7) < n5) {
                this.H[n12++] = n9 - n15 + 32 + (n8 + 1 - n16 + 32 << 6) + (n7 - n17 + 32 << 12);
            }
            if (this.getLightFor(ads2, n9, n8, n7 - 1) < n5) {
                this.H[n12++] = n9 - n15 + 32 + (n8 - n16 + 32 << 6) + (n7 - 1 - n17 + 32 << 12);
            }
            if (this.getLightFor(ads2, n9, n8, n7 + 1) >= n5) continue;
            this.H[n12++] = n9 - n15 + 32 + (n8 - n16 + 32 << 6) + (n7 + 1 - n17 + 32 << 12);
        }
        this.B.b();
        return true;
    }

    public boolean a(boolean bl2) {
        return false;
    }

    public List<adw> a(amy amy2, boolean bl2) {
        return null;
    }

    public List<adw> a(aqe aqe2, boolean bl2) {
        return null;
    }

    public List<pk> b(pk pk2, aug aug2) {
        return this.a(pk2, aug2, (Predicate<? super pk>)po.d);
    }

    public List<pk> a(pk pk2, aug aug2, Predicate<? super pk> predicate) {
        ArrayList arrayList = Lists.newArrayList();
        int n2 = ns.c((double)((aug2.a - 2.0) / 16.0));
        int n3 = ns.c((double)((aug2.d + 2.0) / 16.0));
        int n4 = ns.c((double)((aug2.c - 2.0) / 16.0));
        int n5 = ns.c((double)((aug2.f + 2.0) / 16.0));
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                if (!this.a(i2, i3, true)) continue;
                this.a(i2, i3).a(pk2, aug2, arrayList, predicate);
            }
        }
        return arrayList;
    }

    public <T extends pk> List<T> a(Class<? extends T> clazz, Predicate<? super T> predicate) {
        ArrayList arrayList = Lists.newArrayList();
        for (pk pk2 : this.f) {
            if (!clazz.isAssignableFrom(pk2.getClass()) || !predicate.apply((Object)pk2)) continue;
            arrayList.add(pk2);
        }
        return arrayList;
    }

    public <T extends pk> List<T> b(Class<? extends T> clazz, Predicate<? super T> predicate) {
        ArrayList arrayList = Lists.newArrayList();
        for (pk pk2 : this.j) {
            if (!clazz.isAssignableFrom(pk2.getClass()) || !predicate.apply((Object)pk2)) continue;
            arrayList.add(pk2);
        }
        return arrayList;
    }

    public <T extends pk> List<T> a(Class<? extends T> clazz, aug aug2) {
        return this.a(clazz, aug2, (T)po.d);
    }

    public <T extends pk> List<T> a(Class<? extends T> clazz, aug aug2, Predicate<? super T> predicate) {
        int n2 = ns.c((double)((aug2.a - 2.0) / 16.0));
        int n3 = ns.c((double)((aug2.d + 2.0) / 16.0));
        int n4 = ns.c((double)((aug2.c - 2.0) / 16.0));
        int n5 = ns.c((double)((aug2.f + 2.0) / 16.0));
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                if (!this.a(i2, i3, true)) continue;
                this.a(i2, i3).a(clazz, aug2, arrayList, predicate);
            }
        }
        return arrayList;
    }

    public <T extends pk> T a(Class<? extends T> clazz, aug aug2, T t2) {
        List<T> list = this.a(clazz, aug2);
        pk pk2 = null;
        double d2 = Double.MAX_VALUE;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            double d3;
            pk pk3 = (pk)list.get(i2);
            if (pk3 == t2 || !po.d.apply((Object)pk3) || !((d3 = t2.h(pk3)) <= d2)) continue;
            pk2 = pk3;
            d2 = d3;
        }
        return (T)pk2;
    }

    public pk a(int n2) {
        return (pk)this.l.a(n2);
    }

    public List<pk> E() {
        return this.f;
    }

    public void b(cj cj2, akw akw2) {
        if (this.e(cj2)) {
            this.f(cj2).e();
        }
    }

    public int a(Class<?> clazz) {
        int n2 = 0;
        for (pk pk2 : this.f) {
            if (pk2 instanceof ps && ((ps)pk2).bZ() || !clazz.isAssignableFrom(pk2.getClass())) continue;
            ++n2;
        }
        return n2;
    }

    public void b(Collection<pk> collection) {
        this.f.addAll(collection);
        for (pk pk2 : collection) {
            Wrapper.getInstance().getActiveModProfile().passEvent(new fo(new aQG(this), pk2.getBadlionEntity()));
            this.a(pk2);
        }
    }

    public void c(Collection<pk> collection) {
        this.unloadedEntityList.addAll(collection);
    }

    public boolean a(afh afh2, cj cj2, boolean bl2, cq cq2, pk pk2, zx zx2) {
        aug aug2;
        afh afh3 = this.p(cj2).c();
        aug aug3 = aug2 = bl2 ? null : afh2.a(this, cj2, afh2.Q());
        return aug2 != null && !this.a(aug2, pk2) ? false : (afh3.t() == arm.q && afh2 == afi.cf ? true : afh3.t().j() && afh2.a(this, cj2, cq2, zx2));
    }

    public int F() {
        return this.a;
    }

    public void b(int n2) {
        this.a = n2;
    }

    public int a(cj cj2, cq cq2) {
        alz alz2 = this.p(cj2);
        return alz2.c().b((adq)this, cj2, alz2, cq2);
    }

    public adr G() {
        return this.x.u();
    }

    public int y(cj cj2) {
        int n2 = 0;
        if ((n2 = Math.max(n2, this.a(cj2.b(), cq.a))) >= 15) {
            return n2;
        }
        if ((n2 = Math.max(n2, this.a(cj2.a(), cq.b))) >= 15) {
            return n2;
        }
        if ((n2 = Math.max(n2, this.a(cj2.c(), cq.c))) >= 15) {
            return n2;
        }
        if ((n2 = Math.max(n2, this.a(cj2.d(), cq.d))) >= 15) {
            return n2;
        }
        if ((n2 = Math.max(n2, this.a(cj2.e(), cq.e))) >= 15) {
            return n2;
        }
        return (n2 = Math.max(n2, this.a(cj2.f(), cq.f))) >= 15 ? n2 : n2;
    }

    public boolean b(cj cj2, cq cq2) {
        return this.c(cj2, cq2) > 0;
    }

    public int c(cj cj2, cq cq2) {
        alz alz2 = this.p(cj2);
        afh afh2 = alz2.c();
        return afh2.v() ? this.y(cj2) : afh2.a((adq)this, cj2, alz2, cq2);
    }

    public boolean z(cj cj2) {
        return this.c(cj2.b(), cq.a) > 0 ? true : (this.c(cj2.a(), cq.b) > 0 ? true : (this.c(cj2.c(), cq.c) > 0 ? true : (this.c(cj2.d(), cq.d) > 0 ? true : (this.c(cj2.e(), cq.e) > 0 ? true : this.c(cj2.f(), cq.f) > 0))));
    }

    public int A(cj cj2) {
        int n2 = 0;
        for (cq cq2 : cq.values()) {
            int n3 = this.c(cj2.a(cq2), cq2);
            if (n3 >= 15) {
                return 15;
            }
            if (n3 <= n2) continue;
            n2 = n3;
        }
        return n2;
    }

    public wn a(pk pk2, double d2) {
        return this.a(pk2.s, pk2.t, pk2.u, d2);
    }

    public wn a(double d2, double d3, double d4, double d5) {
        double d6 = -1.0;
        wn wn2 = null;
        for (int i2 = 0; i2 < this.j.size(); ++i2) {
            wn wn3 = this.j.get(i2);
            if (!po.d.apply((Object)wn3)) continue;
            double d7 = wn3.e(d2, d3, d4);
            if (!(d5 < 0.0) && !(d7 < d5 * d5) || d6 != -1.0 && !(d7 < d6)) continue;
            d6 = d7;
            wn2 = wn3;
        }
        return wn2;
    }

    public boolean b(double d2, double d3, double d4, double d5) {
        for (int i2 = 0; i2 < this.j.size(); ++i2) {
            wn wn2 = this.j.get(i2);
            if (!po.d.apply((Object)wn2)) continue;
            double d6 = wn2.e(d2, d3, d4);
            if (!(d5 < 0.0) && !(d6 < d5 * d5)) continue;
            return true;
        }
        return false;
    }

    public wn a(String string) {
        for (int i2 = 0; i2 < this.j.size(); ++i2) {
            wn wn2 = this.j.get(i2);
            if (!string.equals(wn2.e_())) continue;
            return wn2;
        }
        return null;
    }

    public wn b(UUID uUID) {
        return this.playersById.get(uUID);
    }

    public void H() {
    }

    public void I() {
        this.w.c();
    }

    public void a(long l2) {
        this.x.b(l2);
    }

    public long J() {
        return this.x.b();
    }

    public long K() {
        return this.x.f();
    }

    public long L() {
        return this.x.g();
    }

    public void b(long l2) {
        abS abS2 = Wrapper.getInstance().getActiveModProfile().getTimeChanger();
        if (abS2.isEnabled()) {
            if (abS2.asg()) {
                l2 = Wrapper.getInstance().getActiveModProfile().getTimeChanger().a(this.L(), l2);
            } else {
                return;
            }
        }
        this.x.c(l2);
    }

    public cj M() {
        cj cj2 = new cj(this.x.c(), this.x.d(), this.x.e());
        if (!this.af().a(cj2)) {
            cj2 = this.m(new cj(this.af().f(), 0.0, this.af().g()));
        }
        return cj2;
    }

    public void B(cj cj2) {
        this.x.a(cj2);
    }

    public void h(pk pk2) {
        int n2 = ns.c((double)(pk2.s / 16.0));
        int n3 = ns.c((double)(pk2.u / 16.0));
        int n4 = 2;
        for (int i2 = n2 - n4; i2 <= n2 + n4; ++i2) {
            for (int i3 = n3 - n4; i3 <= n3 + n4; ++i3) {
                this.a(i2, i3);
            }
        }
        if (!this.f.contains(pk2)) {
            Wrapper.getInstance().getActiveModProfile().passEvent(new fo(new aQG(this), pk2.getBadlionEntity()));
            this.f.add(pk2);
        }
    }

    public boolean a(wn wn2, cj cj2) {
        return true;
    }

    public void a(pk pk2, byte by2) {
    }

    public amv N() {
        return this.v;
    }

    public void c(cj cj2, afh afh2, int n2, int n3) {
        afh2.a(this, cj2, this.p(cj2), n2, n3);
    }

    public atp O() {
        return this.w;
    }

    public ato P() {
        return this.x;
    }

    public adk Q() {
        return this.x.x();
    }

    public void d() {
    }

    public float h(float f2) {
        return (this.q + (this.r - this.q) * f2) * this.j(f2);
    }

    public void i(float f2) {
        this.q = f2;
        this.r = f2;
    }

    public float j(float f2) {
        return this.o + (this.p - this.o) * f2;
    }

    public void k(float f2) {
        this.o = f2;
        this.p = f2;
    }

    public boolean R() {
        return (double)this.h(1.0f) > 0.9;
    }

    public boolean S() {
        return (double)this.j(1.0f) > 0.2;
    }

    public boolean C(cj cj2) {
        if (!this.S()) {
            return false;
        }
        if (!this.i(cj2)) {
            return false;
        }
        if (this.getPrecipitationHeight(cj2.n(), cj2.p()) > cj2.o()) {
            return false;
        }
        ady ady2 = this.b(cj2);
        return ady2.d() ? false : (this.f(cj2, false) ? false : ady2.e());
    }

    public boolean D(cj cj2) {
        ady ady2 = this.b(cj2);
        return ady2.f();
    }

    public aua T() {
        return this.z;
    }

    public void a(String string, ate ate2) {
        this.z.a(string, ate2);
    }

    public ate a(Class<? extends ate> clazz, String string) {
        return this.z.a(clazz, string);
    }

    public int b(String string) {
        return this.z.a(string);
    }

    public void a(int n2, cj cj2, int n3) {
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            this.u.get(i2).a(n2, cj2, n3);
        }
    }

    public void b(int n2, cj cj2, int n3) {
        this.a((wn)null, n2, cj2, n3);
    }

    public void a(wn wn2, int n2, cj cj2, int n3) {
        try {
            for (int i2 = 0; i2 < this.u.size(); ++i2) {
                this.u.get(i2).a(wn2, n2, cj2, n3);
            }
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Playing level event");
            c c2 = b2.a("Level event being played");
            c2.a("Block coordinates", (Object)c.a((cj)cj2));
            c2.a("Event source", (Object)wn2);
            c2.a("Event type", (Object)n2);
            c2.a("Event data", (Object)n3);
            throw new e(b2);
        }
    }

    public int U() {
        return 256;
    }

    public int V() {
        return this.t.o() ? 128 : 256;
    }

    public Random a(int n2, int n3, int n4) {
        long l2 = (long)n2 * 341873128712L + (long)n3 * 132897987541L + this.P().b() + (long)n4;
        this.s.setSeed(l2);
        return this.s;
    }

    public cj a(String string, cj cj2) {
        return this.N().a(this, string, cj2);
    }

    public boolean W() {
        return false;
    }

    public double X() {
        return this.x.u() == adr.c ? 0.0 : 0.0;
    }

    public c a(b b2) {
        c c2 = b2.a("Affected level", 1);
        c2.a("Level name", (Object)(this.x == null ? "????" : this.x.k()));
        c2.a("All players", (Callable)new Callable<String>(){

            public String a() {
                return adm.this.j.size() + " total; " + adm.this.j.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Chunk stats", (Callable)new Callable<String>(){

            public String a() {
                return adm.this.v.f();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        try {
            this.x.a(c2);
        }
        catch (Throwable throwable) {
            c2.a("Level Data Unobtainable", throwable);
        }
        return c2;
    }

    public void c(int n2, cj cj2, int n3) {
        ana.aPn().a(n2, new aQt(cj2), n3);
        for (int i2 = 0; i2 < this.u.size(); ++i2) {
            ado ado2 = this.u.get(i2);
            ado2.b(n2, cj2, n3);
        }
    }

    public Calendar Y() {
        if (this.K() % 600L == 0L) {
            this.K.setTimeInMillis(MinecraftServer.az());
        }
        return this.K;
    }

    public void a(double d2, double d3, double d4, double d5, double d6, double d7, dn dn2) {
    }

    public auo Z() {
        return this.C;
    }

    public void e(cj cj2, afh afh2) {
        for (cq cq2 : cq.c.a) {
            cj cj3 = cj2.a(cq2);
            if (!this.e(cj3)) continue;
            alz alz2 = this.p(cj3);
            if (afi.cj.e(alz2.c())) {
                alz2.c().a(this, cj3, alz2, afh2);
                continue;
            }
            if (!alz2.c().v() || !afi.cj.e((alz2 = this.p(cj3 = cj3.a(cq2))).c())) continue;
            alz2.c().a(this, cj3, alz2, afh2);
        }
    }

    public ok E(cj cj2) {
        long l2 = 0L;
        float f2 = 0.0f;
        if (this.e(cj2)) {
            f2 = this.y();
            l2 = this.f(cj2).w();
        }
        return new ok(this.aa(), this.L(), l2, f2);
    }

    public oj aa() {
        return this.P().y();
    }

    public int ab() {
        return this.I;
    }

    public void c(int n2) {
        this.I = n2;
    }

    public int ac() {
        return this.J;
    }

    public void d(int n2) {
        this.J = n2;
    }

    public boolean ad() {
        return this.y;
    }

    public th ae() {
        return this.A;
    }

    public ams af() {
        return this.N;
    }

    public boolean c(int n2, int n3) {
        cj cj2 = this.M();
        int n4 = n2 * 16 + 8 - cj2.n();
        int n5 = n3 * 16 + 8 - cj2.p();
        int n6 = 128;
        return n4 >= -n6 && n4 <= n6 && n5 >= -n6 && n5 <= n6;
    }

    public Yc getBadlionWorld() {
        if (this.badlionWorld == null) {
            this.badlionWorld = new aQG(this);
        }
        return this.badlionWorld;
    }

    public boolean hasCollidingBoundingBoxes(pk pk2, aug aug2) {
        alz alz2;
        ch ch2 = this.sizeTrackingList;
        ch2.reset();
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)(aug2.d + 1.0));
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)(aug2.e + 1.0));
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)(aug2.f + 1.0));
        ams ams2 = this.af();
        boolean bl2 = pk2.aT();
        boolean bl3 = this.a(ams2, pk2);
        alz alz3 = afi.b.Q();
        cj.a a2 = this.mutablePos;
        for (int i2 = n2; i2 < n3; ++i2) {
            for (int i3 = n6; i3 < n7; ++i3) {
                if (!this.e((cj)a2.c(i2, 64, i3))) continue;
                for (int i4 = n4 - 1; i4 < n5; ++i4) {
                    a2.c(i2, i4, i3);
                    if (bl2 && bl3) {
                        pk2.h(false);
                    } else if (!bl2 && !bl3) {
                        pk2.h(true);
                    }
                    alz2 = alz3;
                    if (ams2.a((cj)a2) || !bl3) {
                        alz2 = this.p((cj)a2);
                    }
                    alz2.c().a(this, (cj)a2, alz2, aug2, ch2, pk2);
                    if (ch2.bDc() == 0) continue;
                    return true;
                }
            }
        }
        double d2 = 0.25;
        aug aug3 = this.mutableBox;
        aug3.copyFrom(aug2).expandThis(d2, d2, d2);
        alz2 = this.b(pk2, aug3);
        for (int i5 = 0; i5 < alz2.size(); ++i5) {
            if (pk2.l == alz2 || pk2.m == alz2) continue;
            aug aug4 = ((pk)alz2.get(i5)).S();
            if (aug4 != null && aug4.b(aug2)) {
                return true;
            }
            aug4 = pk2.j((pk)alz2.get(i5));
            if (aug4 == null || !aug4.b(aug2)) continue;
            return true;
        }
        return false;
    }

    public boolean hasCollisionBoxes(aug aug2) {
        ch ch2 = this.sizeTrackingList;
        ch2.reset();
        int n2 = ns.c((double)aug2.a);
        int n3 = ns.c((double)(aug2.d + 1.0));
        int n4 = ns.c((double)aug2.b);
        int n5 = ns.c((double)(aug2.e + 1.0));
        int n6 = ns.c((double)aug2.c);
        int n7 = ns.c((double)(aug2.f + 1.0));
        cj.a a2 = this.mutablePos;
        for (int i2 = n2; i2 < n3; ++i2) {
            for (int i3 = n6; i3 < n7; ++i3) {
                if (!this.e((cj)a2.c(i2, 64, i3))) continue;
                for (int i4 = n4 - 1; i4 < n5; ++i4) {
                    a2.c(i2, i4, i3);
                    alz alz2 = i2 >= -30000000 && i2 < 30000000 && i3 >= -30000000 && i3 < 30000000 ? this.p((cj)a2) : afi.h.Q();
                    alz2.c().a(this, (cj)a2, alz2, aug2, ch2, null);
                    if (ch2.bDc() == 0) continue;
                    return true;
                }
            }
        }
        return false;
    }
}

