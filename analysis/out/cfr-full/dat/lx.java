/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  adp$a
 *  amq
 *  ams
 *  ato
 *  aty
 *  auk
 *  auq
 *  cj
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.authlib.GameProfile
 *  em
 *  ff
 *  fw
 *  fy
 *  gg
 *  gm
 *  gt
 *  gx
 *  he
 *  hg
 *  hg$a
 *  hi
 *  ho
 *  ht
 *  hu
 *  ib
 *  io.netty.buffer.Unpooled
 *  kk
 *  ky
 *  lc
 *  lf
 *  lg
 *  lm
 *  lu
 *  lv
 *  ly
 *  lz
 *  ma
 *  mc
 *  md
 *  me
 *  mf
 *  mv
 *  na
 *  net.minecraft.server.MinecraftServer
 *  ns
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  pf
 *  pm
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.net.SocketAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class lx {
    public static final File a = new File("banned-players.json");
    public static final File b = new File("banned-ips.json");
    public static final File c = new File("ops.json");
    public static final File d = new File("whitelist.json");
    private static final Logger f = LogManager.getLogger();
    private static final SimpleDateFormat g = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
    private final MinecraftServer h;
    private final List<lf> i = Lists.newArrayList();
    private final Map<UUID, lf> j = Maps.newHashMap();
    private final mc k = new mc(a);
    private final lu l = new lu(b);
    private final ly m = new ly(c);
    private final me n = new me(d);
    private final Map<UUID, mv> o = Maps.newHashMap();
    private aty p;
    private boolean q;
    protected int e;
    private int r;
    private adp.a s;
    private boolean t;
    private int u;

    public lx(MinecraftServer minecraftServer) {
        this.h = minecraftServer;
        this.k.a(false);
        this.l.a(false);
        this.e = 8;
    }

    public void a(ek ek2, lf lf2) {
        GameProfile gameProfile = lf2.cd();
        lt lt2 = this.h.aF();
        GameProfile gameProfile2 = lt2.a(gameProfile.getId());
        String string = gameProfile2 == null ? gameProfile.getName() : gameProfile2.getName();
        lt2.a(gameProfile);
        dn dn2 = this.a(lf2);
        lf2.a((adm)this.h.a(lf2.am));
        lf2.c.a((le)lf2.o);
        String string2 = "local";
        if (ek2.b() != null) {
            string2 = ek2.b().toString();
        }
        f.info(lf2.e_() + "[" + string2 + "] logged in with entity id " + lf2.F() + " at (" + lf2.s + ", " + lf2.t + ", " + lf2.u + ")");
        le le2 = this.h.a(lf2.am);
        ato ato2 = le2.P();
        cj cj2 = le2.M();
        this.a(lf2, null, le2);
        lm lm2 = new lm(this.h, ek2, lf2);
        lm2.a((ff)new gt(lf2.F(), lf2.c.b(), ato2.t(), le2.t.q(), le2.aa(), this.p(), ato2.u(), le2.Q().b("reducedDebugInfo")));
        lm2.a((ff)new gg("MC|Brand", new em(Unpooled.buffer()).a(this.c().getServerModName())));
        lm2.a((ff)new fw(ato2.y(), ato2.z()));
        lm2.a((ff)new ht(cj2));
        lm2.a((ff)new gx(lf2.bA));
        lm2.a((ff)new hi(lf2.bi.c));
        lf2.A().d();
        lf2.A().b(lf2);
        this.a((kk)le2.Z(), lf2);
        this.h.aH();
        fb fb2 = !lf2.e_().equalsIgnoreCase(string) ? new fb("multiplayer.player.joined.renamed", lf2.f_(), string) : new fb("multiplayer.player.joined", lf2.f_());
        fb2.b().a(a.o);
        this.a((eu)((Object)fb2));
        this.c(lf2);
        lm2.a(lf2.s, lf2.t, lf2.u, lf2.y, lf2.z);
        this.b(lf2, le2);
        if (this.h.ab().length() > 0) {
            lf2.a(this.h.ab(), this.h.ac());
        }
        Object object = lf2.bl().iterator();
        while (object.hasNext()) {
            pf pf2 = (pf)object.next();
            lm2.a((ff)new ib(lf2.F(), pf2));
        }
        lf2.g_();
        if (dn2 != null && dn2.b("Riding", 10) && (object = pm.a((dn)dn2.m("Riding"), (adm)le2)) != null) {
            ((pk)object).n = true;
            le2.d((pk)object);
            lf2.a((pk)object);
            ((pk)object).n = false;
        }
    }

    protected void a(kk kk2, lf lf2) {
        HashSet hashSet = Sets.newHashSet();
        for (aul aul2 : kk2.g()) {
            lf2.a.a((ff)new hr(aul2, 0));
        }
        for (int i2 = 0; i2 < 19; ++i2) {
            aul aul2;
            aul2 = kk2.a(i2);
            if (aul2 == null || hashSet.contains((Object)aul2)) continue;
            for (ff ff2 : kk2.d((auk)aul2)) {
                lf2.a.a(ff2);
            }
            hashSet.add(aul2);
        }
    }

    public void a(le[] leArray) {
        this.p = leArray[0].O().e();
        leArray[0].af().a(new amq(){

            public void a(ams ams2, double d2) {
                lx.this.a((ff)new hg(ams2, hg.a.a));
            }

            public void a(ams ams2, double d2, double d3, long l2) {
                lx.this.a((ff)new hg(ams2, hg.a.b));
            }

            public void a(ams ams2, double d2, double d3) {
                lx.this.a((ff)new hg(ams2, hg.a.c));
            }

            public void a(ams ams2, int n2) {
                lx.this.a((ff)new hg(ams2, hg.a.e));
            }

            public void b(ams ams2, int n2) {
                lx.this.a((ff)new hg(ams2, hg.a.f));
            }

            public void b(ams ams2, double d2) {
            }

            public void c(ams ams2, double d2) {
            }
        });
    }

    public void a(lf lf2, le le2) {
        le le3 = lf2.u();
        if (le2 != null) {
            le2.t().c(lf2);
        }
        le3.t().a(lf2);
        le3.b.c((int)lf2.s >> 4, (int)lf2.u >> 4);
    }

    public int d() {
        return lc.b((int)this.s());
    }

    public dn a(lf lf2) {
        dn dn2;
        dn dn3 = this.h.d[0].P().i();
        if (lf2.e_().equals(this.h.S()) && dn3 != null) {
            lf2.f(dn3);
            dn2 = dn3;
            f.debug("loading single player");
        } else {
            dn2 = this.p.b((wn)lf2);
        }
        return dn2;
    }

    protected void b(lf lf2) {
        this.p.a((wn)lf2);
        mv mv2 = this.o.get(lf2.aK());
        if (mv2 != null) {
            mv2.b();
        }
    }

    public void c(lf lf2) {
        this.i.add(lf2);
        this.j.put(lf2.aK(), lf2);
        this.a(new gz(gz.a.a, lf2));
        le le2 = this.h.a(lf2.am);
        le2.d((pk)lf2);
        this.a(lf2, (le)null);
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            lf lf3 = this.i.get(i2);
            lf2.a.a((ff)new gz(gz.a.a, lf3));
        }
    }

    public void d(lf lf2) {
        lf2.u().t().d(lf2);
    }

    public void e(lf lf2) {
        lf2.b(na.f);
        this.b(lf2);
        le le2 = lf2.u();
        if (lf2.m != null) {
            le2.f(lf2.m);
            f.debug("removing player mount");
        }
        le2.e((pk)lf2);
        le2.t().c(lf2);
        this.i.remove(lf2);
        UUID uUID = lf2.aK();
        lf lf3 = this.j.get(uUID);
        if (lf3 == lf2) {
            this.j.remove(uUID);
            this.o.remove(uUID);
        }
        this.a(new gz(gz.a.e, lf2));
    }

    public String a(SocketAddress socketAddress, GameProfile gameProfile) {
        if (this.k.a(gameProfile)) {
            md md2 = (md)this.k.b((Object)gameProfile);
            String string = "You are banned from this server!\nReason: " + md2.d();
            if (md2.c() != null) {
                string = string + "\nYour ban will be removed on " + g.format(md2.c());
            }
            return string;
        }
        if (!this.e(gameProfile)) {
            return "You are not white-listed on this server!";
        }
        if (this.l.a(socketAddress)) {
            lv lv2 = this.l.b(socketAddress);
            String string = "Your IP address is banned from this server!\nReason: " + lv2.d();
            if (lv2.c() != null) {
                string = string + "\nYour ban will be removed on " + g.format(lv2.c());
            }
            return string;
        }
        return this.i.size() >= this.e && !this.f(gameProfile) ? "The server is full!" : null;
    }

    public lf g(GameProfile gameProfile) {
        Object object;
        UUID uUID = wn.a(gameProfile);
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            object = this.i.get(i2);
            if (!object.aK().equals(uUID)) continue;
            arrayList.add(object);
        }
        lf lf2 = this.j.get(gameProfile.getId());
        if (lf2 != null && !arrayList.contains(lf2)) {
            arrayList.add(lf2);
        }
        for (lf lf3 : arrayList) {
            lf3.a.c("You logged in from another location");
        }
        object = this.h.X() ? new ky((adm)this.h.a(0)) : new lg((adm)this.h.a(0));
        return new lf(this.h, this.h.a(0), gameProfile, (lg)object);
    }

    public lf a(lf lf2, int n2, boolean bl2) {
        cj cj2;
        lf2.u().s().b(lf2);
        lf2.u().s().b((pk)lf2);
        lf2.u().t().c(lf2);
        this.i.remove(lf2);
        this.h.a(lf2.am).f((pk)lf2);
        cj cj3 = lf2.ch();
        boolean bl3 = lf2.ci();
        lf2.am = n2;
        Object object = this.h.X() ? new ky((adm)this.h.a(lf2.am)) : new lg((adm)this.h.a(lf2.am));
        lf lf3 = new lf(this.h, this.h.a(lf2.am), lf2.cd(), (lg)object);
        lf3.a = lf2.a;
        lf3.a((wn)lf2, bl2);
        lf3.d(lf2.F());
        lf3.o((pk)lf2);
        le le2 = this.h.a(lf2.am);
        this.a(lf3, lf2, le2);
        if (cj3 != null) {
            cj2 = wn.a(this.h.a(lf2.am), cj3, bl3);
            if (cj2 != null) {
                lf3.b((double)((float)cj2.n() + 0.5f), (double)((float)cj2.o() + 0.1f), (double)((float)cj2.p() + 0.5f), 0.0f, 0.0f);
                lf3.a(cj3, bl3);
            } else {
                lf3.a.a((ff)new gm(0, 0.0f));
            }
        }
        le2.b.c((int)lf3.s >> 4, (int)lf3.u >> 4);
        while (!le2.a((pk)lf3, lf3.aR()).isEmpty() && lf3.t < 256.0) {
            lf3.b(lf3.s, lf3.t + 1.0, lf3.u);
        }
        lf3.a.a((ff)new he(lf3.am, lf3.o.aa(), lf3.o.P().u(), lf3.c.b()));
        cj2 = le2.M();
        lf3.a.a(lf3.s, lf3.t, lf3.u, lf3.y, lf3.z);
        lf3.a.a((ff)new ht(cj2));
        lf3.a.a((ff)new ho(lf3.bD, lf3.bC, lf3.bB));
        this.b(lf3, le2);
        le2.t().a(lf3);
        le2.d((pk)lf3);
        this.i.add(lf3);
        this.j.put(lf3.aK(), lf3);
        lf3.g_();
        lf3.i(lf3.bn());
        return lf3;
    }

    public void a(lf lf2, int n2) {
        int n3 = lf2.am;
        le le2 = this.h.a(lf2.am);
        lf2.am = n2;
        le le3 = this.h.a(lf2.am);
        lf2.a.a((ff)new he(lf2.am, lf2.o.aa(), lf2.o.P().u(), lf2.c.b()));
        le2.f((pk)lf2);
        lf2.I = false;
        this.a((pk)lf2, n3, le2, le3);
        this.a(lf2, le2);
        lf2.a.a(lf2.s, lf2.t, lf2.u, lf2.y, lf2.z);
        lf2.c.a(le3);
        this.b(lf2, le3);
        this.f(lf2);
        for (pf pf2 : lf2.bl()) {
            lf2.a.a((ff)new ib(lf2.F(), pf2));
        }
    }

    public void a(pk pk2, int n2, le le2, le le3) {
        double d2 = pk2.s;
        double d3 = pk2.u;
        double d4 = 8.0;
        float f2 = pk2.y;
        le2.B.a("moving");
        if (pk2.am == -1) {
            d2 = ns.a((double)(d2 / d4), (double)(le3.af().b() + 16.0), (double)(le3.af().d() - 16.0));
            d3 = ns.a((double)(d3 / d4), (double)(le3.af().c() + 16.0), (double)(le3.af().e() - 16.0));
            pk2.b(d2, pk2.t, d3, pk2.y, pk2.z);
            if (pk2.ai()) {
                le2.a(pk2, false);
            }
        } else if (pk2.am == 0) {
            d2 = ns.a((double)(d2 * d4), (double)(le3.af().b() + 16.0), (double)(le3.af().d() - 16.0));
            d3 = ns.a((double)(d3 * d4), (double)(le3.af().c() + 16.0), (double)(le3.af().e() - 16.0));
            pk2.b(d2, pk2.t, d3, pk2.y, pk2.z);
            if (pk2.ai()) {
                le2.a(pk2, false);
            }
        } else {
            cj cj2 = n2 == 1 ? le3.M() : le3.m();
            d2 = cj2.n();
            pk2.t = cj2.o();
            d3 = cj2.p();
            pk2.b(d2, pk2.t, d3, 90.0f, 0.0f);
            if (pk2.ai()) {
                le2.a(pk2, false);
            }
        }
        le2.B.b();
        if (n2 != 1) {
            le2.B.a("placing");
            d2 = ns.a((int)((int)d2), (int)-29999872, (int)29999872);
            d3 = ns.a((int)((int)d3), (int)-29999872, (int)29999872);
            if (pk2.ai()) {
                pk2.b(d2, pk2.t, d3, pk2.y, pk2.z);
                le3.u().a(pk2, f2);
                le3.d(pk2);
                le3.a(pk2, false);
            }
            le2.B.b();
        }
        pk2.a(le3);
    }

    public void e() {
        if (++this.u > 600) {
            this.a(new gz(gz.a.c, this.i));
            this.u = 0;
        }
    }

    public void a(ff ff2) {
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            this.i.get((int)i2).a.a(ff2);
        }
    }

    public void a(ff ff2, int n2) {
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            lf lf2 = this.i.get(i2);
            if (lf2.am != n2) continue;
            lf2.a.a(ff2);
        }
    }

    public void a(wn wn2, eu eu2) {
        auq auq2 = wn2.bO();
        if (auq2 != null) {
            for (String string : auq2.d()) {
                lf lf2 = this.a(string);
                if (lf2 == null || lf2 == wn2) continue;
                lf2.a(eu2);
            }
        }
    }

    public void b(wn wn2, eu eu2) {
        auq auq2 = wn2.bO();
        if (auq2 == null) {
            this.a(eu2);
        } else {
            for (int i2 = 0; i2 < this.i.size(); ++i2) {
                lf lf2 = this.i.get(i2);
                if (lf2.bO() == auq2) continue;
                lf2.a(eu2);
            }
        }
    }

    public String b(boolean bl2) {
        String string = "";
        ArrayList arrayList = Lists.newArrayList(this.i);
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            if (i2 > 0) {
                string = string + ", ";
            }
            string = string + ((lf)arrayList.get(i2)).e_();
            if (!bl2) continue;
            string = string + " (" + ((lf)arrayList.get(i2)).aK().toString() + ")";
        }
        return string;
    }

    public String[] f() {
        String[] stringArray = new String[this.i.size()];
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            stringArray[i2] = this.i.get(i2).e_();
        }
        return stringArray;
    }

    public GameProfile[] g() {
        GameProfile[] gameProfileArray = new GameProfile[this.i.size()];
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            gameProfileArray[i2] = this.i.get(i2).cd();
        }
        return gameProfileArray;
    }

    public mc h() {
        return this.k;
    }

    public lu i() {
        return this.l;
    }

    public void a(GameProfile gameProfile) {
        this.m.a((ma)new lz(gameProfile, this.h.p(), this.m.b(gameProfile)));
    }

    public void b(GameProfile gameProfile) {
        this.m.c((Object)gameProfile);
    }

    public boolean e(GameProfile gameProfile) {
        return !this.q || this.m.d((Object)gameProfile) || this.n.d((Object)gameProfile);
    }

    public boolean h(GameProfile gameProfile) {
        return this.m.d((Object)gameProfile) || this.h.T() && this.h.d[0].P().v() && this.h.S().equalsIgnoreCase(gameProfile.getName()) || this.t;
    }

    public lf a(String string) {
        for (lf lf2 : this.i) {
            if (!lf2.e_().equalsIgnoreCase(string)) continue;
            return lf2;
        }
        return null;
    }

    public void a(double d2, double d3, double d4, double d5, int n2, ff ff2) {
        this.a(null, d2, d3, d4, d5, n2, ff2);
    }

    public void a(wn wn2, double d2, double d3, double d4, double d5, int n2, ff ff2) {
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            double d6;
            double d7;
            double d8;
            lf lf2 = this.i.get(i2);
            if (lf2 == wn2 || lf2.am != n2 || !((d8 = d2 - lf2.s) * d8 + (d7 = d3 - lf2.t) * d7 + (d6 = d4 - lf2.u) * d6 < d5 * d5)) continue;
            lf2.a.a(ff2);
        }
    }

    public void j() {
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            this.b(this.i.get(i2));
        }
    }

    public void d(GameProfile gameProfile) {
        this.n.a((ma)new mf(gameProfile));
    }

    public void c(GameProfile gameProfile) {
        this.n.c((Object)gameProfile);
    }

    public me k() {
        return this.n;
    }

    public String[] l() {
        return this.n.a();
    }

    public ly m() {
        return this.m;
    }

    public String[] n() {
        return this.m.a();
    }

    public void a() {
    }

    public void b(lf lf2, le le2) {
        ams ams2 = this.h.d[0].af();
        lf2.a.a((ff)new hg(ams2, hg.a.d));
        lf2.a.a((ff)new hu(le2.K(), le2.L(), le2.Q().b("doDaylightCycle")));
        if (le2.S()) {
            lf2.a.a((ff)new gm(1, 0.0f));
            lf2.a.a((ff)new gm(7, le2.j(1.0f)));
            lf2.a.a((ff)new gm(8, le2.h(1.0f)));
        }
    }

    public void f(lf lf2) {
        lf2.a(lf2.bj);
        lf2.r();
        lf2.a.a((ff)new hi(lf2.bi.c));
    }

    public int o() {
        return this.i.size();
    }

    public int p() {
        return this.e;
    }

    public String[] q() {
        return this.h.d[0].O().e().f();
    }

    public void a(boolean bl2) {
        this.q = bl2;
    }

    public List<lf> b(String string) {
        ArrayList arrayList = Lists.newArrayList();
        for (lf lf2 : this.i) {
            if (!lf2.w().equals(string)) continue;
            arrayList.add(lf2);
        }
        return arrayList;
    }

    public int s() {
        return this.r;
    }

    public MinecraftServer c() {
        return this.h;
    }

    public dn t() {
        return null;
    }

    public void a(adp.a a2) {
        this.s = a2;
    }

    private void a(lf lf2, lf lf3, adm adm2) {
        if (lf3 != null) {
            lf2.c.a(lf3.c.b());
        } else if (this.s != null) {
            lf2.c.a(this.s);
        }
        lf2.c.b(adm2.P().r());
    }

    public void c(boolean bl2) {
        this.t = bl2;
    }

    public void u() {
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            this.i.get((int)i2).a.c("Server closed");
        }
    }

    public void a(eu eu2, boolean bl2) {
        byte by2 = (byte)(bl2 ? 1 : 0);
        this.a((ff)new fy(eu2, by2));
    }

    public void a(eu eu2) {
        this.a(eu2, true);
    }

    public mv a(wn wn2) {
        mv mv2;
        UUID uUID = wn2.aK();
        mv mv3 = mv2 = uUID == null ? null : this.o.get(uUID);
        if (mv2 == null) {
            File file;
            File file2 = new File(this.h.a(0).O().b(), "stats");
            File file3 = new File(file2, uUID.toString() + ".json");
            if (!file3.exists() && (file = new File(file2, wn2.e_() + ".json")).exists() && file.isFile()) {
                file.renameTo(file3);
            }
            mv2 = new mv(this.h, file3);
            mv2.a();
            this.o.put(uUID, mv2);
        }
        return mv2;
    }

    public void a(int n2) {
        this.r = n2;
        if (this.h.d != null) {
            for (le le2 : this.h.d) {
                if (le2 == null) continue;
                le2.t().a(n2);
            }
        }
    }

    public List<lf> v() {
        return this.i;
    }

    public lf a(UUID uUID) {
        return this.j.get(uUID);
    }

    public boolean f(GameProfile gameProfile) {
        return false;
    }
}

