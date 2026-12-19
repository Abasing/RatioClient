/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adg
 *  adp
 *  adp$a
 *  afi
 *  alz
 *  amv
 *  anm
 *  ato
 *  atp
 *  atx
 *  atz
 *  bdq$c
 *  bpd
 *  bpf
 *  bpj
 *  c
 *  cj
 *  cj$a
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  cy
 *  jy
 *  oj
 *  uo
 *  uv
 *  va
 */
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.badlion.a.abU;
import net.badlion.a.afR;
import net.badlion.a.db;

public class bdb
extends adm {
    private bcy a;
    public bcz b;
    private final Set<pk> c = Sets.newHashSet();
    private final Set<pk> d = Sets.newHashSet();
    private final HashMap<String, UUID> playerNameToUUID = Maps.newHashMap();
    private final ave I = ave.A();
    private final Set<adg> J = Sets.newHashSet();

    public bdb(bcy bcy2, adp adp2, int n2, oj oj2, nt nt2) {
        super((atp)new atx(), new ato(adp2, "MpServer"), anm.a((int)n2), nt2, true);
        this.a = bcy2;
        this.P().a(oj2);
        this.B(new cj(8, 64, 8));
        this.t.a((adm)this);
        this.v = this.k();
        this.z = new atz();
        this.B();
        this.C();
    }

    @Override
    public void c() {
        super.c();
        this.a(this.K() + 1L);
        if (this.Q().b("doDaylightCycle")) {
            this.b(this.L() + 1L);
        }
        this.B.a("reEntryProcessing");
        for (int i2 = 0; i2 < 10 && !this.d.isEmpty(); ++i2) {
            pk pk2 = this.d.iterator().next();
            this.d.remove(pk2);
            if (this.f.contains(pk2)) continue;
            if (db.getInstance().fC().ayw() && pk2 instanceof wn) {
                Iterator iterator = this.j.iterator();
                while (iterator.hasNext()) {
                    if (iterator.next() != pk2) continue;
                    iterator.remove();
                }
            }
            this.d(pk2);
        }
        this.B.c("chunkCache");
        this.b.d();
        this.B.c("blocks");
        this.h();
        this.B.b();
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7) {
    }

    @Override
    protected amv k() {
        this.b = new bcz(this);
        return this.b;
    }

    @Override
    protected void h() {
        super.h();
        this.J.retainAll(this.E);
        if (this.J.size() == this.E.size()) {
            this.J.clear();
        }
        int n2 = 0;
        for (adg adg2 : this.E) {
            if (!this.J.add(adg2)) continue;
            int n3 = adg2.a * 16;
            int n4 = adg2.b * 16;
            this.B.a("getChunk");
            amy amy2 = this.a(adg2.a, adg2.b);
            this.a(n3, n4, amy2);
            this.B.b();
            if (++n2 < 10) continue;
            return;
        }
    }

    public void b(int n2, int n3, boolean bl2) {
        if (bl2) {
            this.b.c(n2, n3);
        } else {
            this.b.b(n2, n3);
        }
        if (!bl2) {
            this.b(n2 * 16, 0, n3 * 16, n2 * 16 + 15, 256, n3 * 16 + 15);
        }
    }

    @Override
    public boolean d(pk pk2) {
        boolean bl2 = super.d(pk2);
        this.c.add(pk2);
        if (!bl2) {
            this.d.add(pk2);
        } else if (pk2 instanceof va) {
            this.I.W().a((bpj)new bpd((va)pk2));
        }
        if (pk2 instanceof bet && pk2.aK().version() == 4) {
            this.playerNameToUUID.put(pk2.e_(), pk2.aK());
        }
        return bl2;
    }

    @Override
    public void e(pk pk2) {
        afR afR2 = db.getInstance().fC();
        if (pk2 instanceof uo && afR2.ayv()) {
            return;
        }
        super.e(pk2);
        this.c.remove(pk2);
    }

    @Override
    protected void a(pk pk2) {
        super.a(pk2);
        if (this.d.contains(pk2)) {
            this.d.remove(pk2);
        }
    }

    @Override
    protected void b(pk pk2) {
        super.b(pk2);
        boolean bl2 = false;
        if (this.c.contains(pk2)) {
            if (pk2.ai()) {
                this.d.add(pk2);
                bl2 = true;
            } else {
                this.c.remove(pk2);
            }
        }
    }

    public void a(int n2, pk pk2) {
        pk pk3 = this.a(n2);
        if (pk3 != null) {
            this.e(pk3);
        }
        this.c.add(pk2);
        pk2.d(n2);
        if (!this.d(pk2)) {
            this.d.add(pk2);
        }
        if (pk2 instanceof bet && pk2.aK().version() == 4) {
            this.playerNameToUUID.put(pk2.e_(), pk2.aK());
        }
        this.l.a(n2, (Object)pk2);
    }

    @Override
    public pk a(int n2) {
        return n2 == this.I.h.F() ? this.I.h : super.a(n2);
    }

    public UUID getPlayerUUIDByName(String string) {
        return this.playerNameToUUID.get(string);
    }

    public pk e(int n2) {
        pk pk2 = (pk)this.l.d(n2);
        if (pk2 != null) {
            this.c.remove(pk2);
            this.e(pk2);
        }
        return pk2;
    }

    public boolean b(cj cj2, alz alz2) {
        int n2 = cj2.n();
        int n3 = cj2.o();
        int n4 = cj2.p();
        this.a(n2, n3, n4, n2, n3, n4);
        return super.a(cj2, alz2, 3);
    }

    @Override
    public void H() {
        this.a.a().a((eu)((Object)new fa("Quitting")));
    }

    @Override
    protected void p() {
    }

    @Override
    protected int q() {
        return this.I.t.c;
    }

    public void b(int n2, int n3, int n4) {
        int n5 = 16;
        Random random = this.s;
        zx zx2 = this.I.h.bA();
        boolean bl2 = this.I.c.l() == adp.a.c && zx2 != null && afh.a(zx2.b()) == afi.cv;
        cj.a a2 = new cj.a();
        for (int i2 = 0; i2 < 100; ++i2) {
            int n6 = n2 + random.nextInt(n5) - random.nextInt(n5);
            int n7 = n3 + random.nextInt(n5) - random.nextInt(n5);
            int n8 = n4 + random.nextInt(n5) - random.nextInt(n5);
            a2.c(n6, n7, n8);
            alz alz2 = this.p((cj)a2);
            alz2.c().c(this, (cj)a2, alz2, random);
            if (!bl2 || alz2.c() != afi.cv) continue;
            this.a(cy.J, (float)n6 + 0.5f, (double)((float)n7 + 0.5f), (double)((float)n8 + 0.5f), 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public void a() {
        int n2;
        int n3;
        if (!this.unloadedEntityList.isEmpty()) {
            this.f.removeAll(this.unloadedEntityList);
            for (pk pk2 : this.unloadedEntityList) {
                n3 = pk2.ae;
                n2 = pk2.ag;
                if (pk2.ad && this.a(n3, n2, true)) {
                    this.a(n3, n2).b(pk2);
                }
                this.b(pk2);
            }
            this.unloadedEntityList.clear();
        }
        for (int i2 = 0; i2 < this.f.size(); ++i2) {
            pk pk2;
            pk2 = (pk)this.f.get(i2);
            if (pk2.m != null) {
                if (!pk2.m.I && pk2.m.l == pk2) continue;
                pk2.m.l = null;
                pk2.m = null;
            }
            if (!pk2.I) continue;
            n3 = pk2.ae;
            n2 = pk2.ag;
            if (pk2.ad && this.a(n3, n2, true)) {
                this.a(n3, n2).b(pk2);
            }
            this.f.remove(i2--);
            this.b(pk2);
        }
    }

    @Override
    public c a(b b2) {
        c c2 = super.a(b2);
        c2.a("Forced entities", (Callable)new Callable<String>(){

            public String a() {
                return bdb.this.c.size() + " total; " + bdb.this.c.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Retry entities", (Callable)new Callable<String>(){

            public String a() {
                return bdb.this.d.size() + " total; " + bdb.this.d.toString();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Server brand", (Callable)new Callable<String>(){

            public String a() {
                return ((bdb)bdb.this).I.h.w();
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        c2.a("Server type", (Callable)new Callable<String>(){

            public String a() {
                return bdb.this.I.G() == null ? "Non-integrated multiplayer server" : "Integrated singleplayer server";
            }

            @Override
            public /* synthetic */ Object call() {
                return this.a();
            }
        });
        return c2;
    }

    public void a(cj cj2, String string, float f2, float f3, boolean bl2) {
        this.a((double)cj2.n() + 0.5, (double)cj2.o() + 0.5, (double)cj2.p() + 0.5, string, f2, f3, bl2);
    }

    @Override
    public void a(double d2, double d3, double d4, String string, float f2, float f3, boolean bl2) {
        double d5 = this.I.ac().e(d2, d3, d4);
        bpf bpf2 = new bpf(new jy(string), f2, f3, (float)d2, (float)d3, (float)d4);
        if (bl2 && d5 > 100.0) {
            double d6 = Math.sqrt(d5) / 40.0;
            this.I.W().a((bpj)bpf2, (int)(d6 * 20.0));
        } else {
            this.I.W().a((bpj)bpf2);
        }
    }

    @Override
    public void a(double d2, double d3, double d4, double d5, double d6, double d7, dn dn2) {
        this.I.j.a((beb)new bdq.c((adm)this, d2, d3, d4, d5, d6, d7, this.I.j, dn2));
    }

    public void a(auo auo2) {
        this.C = auo2;
    }

    @Override
    public void b(long l2) {
        if (l2 < 0L) {
            l2 = -l2;
            this.Q().a("doDaylightCycle", "false");
        } else {
            this.Q().a("doDaylightCycle", "true");
        }
        super.b(l2);
    }

    @Override
    public float j(float f2) {
        abU abU2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        if (abU2.isEnabled()) {
            return abU2.asp();
        }
        return super.j(f2);
    }

    @Override
    public float h(float f2) {
        abU abU2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        if (abU2.isEnabled()) {
            return abU2.ass();
        }
        return super.h(f2);
    }

    @Override
    public void i() {
        abU abU2 = db.getInstance().getWrapper().getActiveModProfile().getWeatherChanger();
        if (abU2.asq() && this.j.size() > 0) {
            wn wn2 = (wn)this.j.get(0);
            if (Math.random() < 0.002 * (double)abU2.ast()) {
                double[] dArray = abU2.asv();
                dArray[0] = dArray[0] + wn2.s;
                dArray[1] = dArray[1] + wn2.t;
                dArray[2] = dArray[2] + wn2.u;
                this.c((pk)new uv((adm)this, dArray[0], dArray[1], dArray[2]));
                if (abU2.asr()) {
                    this.a(dArray[0], dArray[1], dArray[2], "ambient.weather.thunder", 10000.0f, 0.8f + this.s.nextFloat() * 0.2f, false);
                    this.a(dArray[0], dArray[1], dArray[2], "random.explode", 2.0f, 0.5f + this.s.nextFloat() * 0.2f, false);
                }
            }
        }
        super.i();
    }
}

