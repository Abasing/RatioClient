/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.authlib.GameProfile
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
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
import java.util.Collection;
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

    public void a(ek ek2, lf lf22) {
        lf lf22;
        GameProfile gameProfile = lf22.cd();
        lt cfr_renamed_0 = this.h.aF();
        cfr_renamed_1 = cfr_renamed_0.a(gameProfile.getId());
        String cfr_renamed_2 = cfr_renamed_1 == null ? gameProfile.getName() : cfr_renamed_1.getName();
        cfr_renamed_0.a(gameProfile);
        dn cfr_renamed_4 = this.a(lf22);
        lf22.a(this.h.a(lf22.am));
        lf22.c.a((le)lf22.o);
        String cfr_renamed_5 = "local";
        if (ek2.b() != null) {
            cfr_renamed_5 = ek2.b().toString();
        }
        f.info(lf22.e_() + "[" + cfr_renamed_5 + "] logged in with entity id " + lf22.F() + " at (" + lf22.s + ", " + lf22.t + ", " + lf22.u + ")");
        le cfr_renamed_6 = this.h.a(lf22.am);
        ato cfr_renamed_7 = cfr_renamed_6.P();
        cj cfr_renamed_8 = cfr_renamed_6.M();
        this.a(lf22, null, cfr_renamed_6);
        lm cfr_renamed_9 = new lm(this.h, ek2, lf22);
        cfr_renamed_9.a(new gt(lf22.F(), lf22.c.b(), cfr_renamed_7.t(), cfr_renamed_6.t.q(), cfr_renamed_6.aa(), this.p(), cfr_renamed_7.u(), cfr_renamed_6.Q().b("reducedDebugInfo")));
        cfr_renamed_9.a(new gg("MC|Brand", new em(Unpooled.buffer()).a(this.c().getServerModName())));
        cfr_renamed_9.a(new fw(cfr_renamed_7.y(), cfr_renamed_7.z()));
        cfr_renamed_9.a(new ht(cfr_renamed_8));
        cfr_renamed_9.a(new gx(lf22.bA));
        cfr_renamed_9.a(new hi(lf22.bi.c));
        lf22.A().d();
        lf22.A().b(lf22);
        this.a((kk)cfr_renamed_6.Z(), lf22);
        this.h.aH();
        fb cfr_renamed_10 = !lf22.e_().equalsIgnoreCase(cfr_renamed_2) ? new fb("multiplayer.player.joined.renamed", lf22.f_(), cfr_renamed_2) : new fb("multiplayer.player.joined", lf22.f_());
        cfr_renamed_10.b().a(a.o);
        this.a(cfr_renamed_10);
        this.c(lf22);
        cfr_renamed_9.a(lf22.s, lf22.t, lf22.u, lf22.y, lf22.z);
        this.b(lf22, cfr_renamed_6);
        if (this.h.ab().length() > 0) {
            lf22.a(this.h.ab(), this.h.ac());
        }
        Object cfr_renamed_11 = lf22.bl().iterator();
        while (cfr_renamed_11.hasNext()) {
            pf pf2 = cfr_renamed_11.next();
            cfr_renamed_9.a(new ib(lf22.F(), pf2));
        }
        lf22.g_();
        if (cfr_renamed_4 != null && cfr_renamed_4.b("Riding", 10) && (cfr_renamed_11 = pm.a(cfr_renamed_4.m("Riding"), (adm)cfr_renamed_6)) != null) {
            ((pk)cfr_renamed_11).n = true;
            cfr_renamed_6.d((pk)cfr_renamed_11);
            lf22.a((pk)cfr_renamed_11);
            ((pk)cfr_renamed_11).n = false;
        }
    }

    protected void a(kk kk2, lf lf2) {
        HashSet hashSet = Sets.newHashSet();
        for (aul aul2 : kk2.g()) {
            lf2.a.a(new hr(aul2, 0));
        }
        for (int i2 = 0; i2 < 19; ++i2) {
            auk auk2 = kk2.a(i2);
            if (auk2 == null || hashSet.contains(auk2)) continue;
            List<ff> cfr_renamed_0 = kk2.d(auk2);
            for (ff ff2 : cfr_renamed_0) {
                lf2.a.a(ff2);
            }
            hashSet.add(auk2);
        }
    }

    public void a(le[] leArray) {
        this.p = leArray[0].O().e();
        leArray[0].af().a(new amq(){

            @Override
            public void a(ams ams2, double d2) {
                lx.this.a(new hg(ams2, hg.a.a));
            }

            @Override
            public void a(ams ams2, double d2, double d3, long l2) {
                lx.this.a(new hg(ams2, hg.a.b));
            }

            @Override
            public void a(ams ams2, double d2, double d3) {
                lx.this.a(new hg(ams2, hg.a.c));
            }

            @Override
            public void a(ams ams2, int n2) {
                lx.this.a(new hg(ams2, hg.a.e));
            }

            @Override
            public void b(ams ams2, int n2) {
                lx.this.a(new hg(ams2, hg.a.f));
            }

            @Override
            public void b(ams ams2, double d2) {
            }

            @Override
            public void c(ams ams2, double d2) {
            }
        });
    }

    public void a(lf lf2, le le2) {
        cfr_renamed_1 = lf2.u();
        if (le2 != null) {
            le2.t().c(lf2);
        }
        cfr_renamed_1.t().a(lf2);
        cfr_renamed_1.b.c((int)lf2.s >> 4, (int)lf2.u >> 4);
    }

    public int d() {
        return lc.b(this.s());
    }

    public dn a(lf lf2) {
        dn dn2 = this.h.d[0].P().i();
        if (lf2.e_().equals(this.h.S()) && dn2 != null) {
            lf2.f(dn2);
            cfr_renamed_1 = dn2;
            f.debug("loading single player");
        } else {
            cfr_renamed_1 = this.p.b(lf2);
        }
        return cfr_renamed_1;
    }

    protected void b(lf lf2) {
        this.p.a(lf2);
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
        le2.d(lf2);
        this.a(lf2, null);
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            lf lf3 = this.i.get(i2);
            lf2.a.a(new gz(gz.a.a, lf3));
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
        le2.e(lf2);
        le2.t().c(lf2);
        this.i.remove(lf2);
        UUID cfr_renamed_0 = lf2.aK();
        lf cfr_renamed_2 = this.j.get(cfr_renamed_0);
        if (cfr_renamed_2 == lf2) {
            this.j.remove(cfr_renamed_0);
            this.o.remove(cfr_renamed_0);
        }
        this.a(new gz(gz.a.e, lf2));
    }

    public String a(SocketAddress socketAddress, GameProfile gameProfile) {
        if (this.k.a(gameProfile)) {
            md md2 = (md)this.k.b(gameProfile);
            String cfr_renamed_0 = "You are banned from this server!\nReason: " + md2.d();
            if (md2.c() != null) {
                cfr_renamed_0 = cfr_renamed_0 + "\nYour ban will be removed on " + g.format(md2.c());
            }
            return cfr_renamed_0;
        }
        if (!this.e(gameProfile)) {
            return "You are not white-listed on this server!";
        }
        if (this.l.a(socketAddress)) {
            lv cfr_renamed_2 = this.l.b(socketAddress);
            String cfr_renamed_4 = "Your IP address is banned from this server!\nReason: " + cfr_renamed_2.d();
            if (cfr_renamed_2.c() != null) {
                cfr_renamed_4 = cfr_renamed_4 + "\nYour ban will be removed on " + g.format(cfr_renamed_2.c());
            }
            return cfr_renamed_4;
        }
        if (this.i.size() >= this.e && !this.f(gameProfile)) {
            return "The server is full!";
        }
        return null;
    }

    public lf g(GameProfile gameProfile2) {
        GameProfile gameProfile2;
        Object object;
        UUID uUID = wn.a(gameProfile2);
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            object = this.i.get(i2);
            if (!((pk)object).aK().equals(uUID)) continue;
            cfr_renamed_0.add(object);
        }
        lf cfr_renamed_2 = this.j.get(gameProfile2.getId());
        if (cfr_renamed_2 != null && !cfr_renamed_0.contains(cfr_renamed_2)) {
            cfr_renamed_0.add(cfr_renamed_2);
        }
        for (lf lf2 : cfr_renamed_0) {
            lf2.a.c("You logged in from another location");
        }
        object = this.h.X() ? new ky(this.h.a(0)) : new lg(this.h.a(0));
        return new lf(this.h, this.h.a(0), gameProfile2, (lg)object);
    }

    public lf a(lf lf2, int n2, boolean bl2) {
        lf2.u().s().b(lf2);
        lf2.u().s().b((pk)lf2);
        lf2.u().t().c(lf2);
        this.i.remove(lf2);
        this.h.a(lf2.am).f(lf2);
        cj cj2 = lf2.ch();
        boolean cfr_renamed_0 = lf2.ci();
        lf2.am = n2;
        lg cfr_renamed_2 = this.h.X() ? new ky(this.h.a(lf2.am)) : new lg(this.h.a(lf2.am));
        lf cfr_renamed_4 = new lf(this.h, this.h.a(lf2.am), lf2.cd(), cfr_renamed_2);
        cfr_renamed_4.a = lf2.a;
        cfr_renamed_4.a((wn)lf2, bl2);
        cfr_renamed_4.d(lf2.F());
        cfr_renamed_4.o(lf2);
        le cfr_renamed_5 = this.h.a(lf2.am);
        this.a(cfr_renamed_4, lf2, cfr_renamed_5);
        if (cj2 != null) {
            cfr_renamed_1 = wn.a(this.h.a(lf2.am), cj2, cfr_renamed_0);
            if (cfr_renamed_1 != null) {
                cfr_renamed_4.b((float)cfr_renamed_1.n() + 0.5f, (float)cfr_renamed_1.o() + 0.1f, (float)cfr_renamed_1.p() + 0.5f, 0.0f, 0.0f);
                cfr_renamed_4.a(cj2, cfr_renamed_0);
            } else {
                cfr_renamed_4.a.a(new gm(0, 0.0f));
            }
        }
        cfr_renamed_5.b.c((int)cfr_renamed_4.s >> 4, (int)cfr_renamed_4.u >> 4);
        while (!cfr_renamed_5.a((pk)cfr_renamed_4, cfr_renamed_4.aR()).isEmpty() && cfr_renamed_4.t < 256.0) {
            cfr_renamed_4.b(cfr_renamed_4.s, cfr_renamed_4.t + 1.0, cfr_renamed_4.u);
        }
        cfr_renamed_4.a.a(new he(cfr_renamed_4.am, cfr_renamed_4.o.aa(), cfr_renamed_4.o.P().u(), cfr_renamed_4.c.b()));
        cfr_renamed_1 = cfr_renamed_5.M();
        cfr_renamed_4.a.a(cfr_renamed_4.s, cfr_renamed_4.t, cfr_renamed_4.u, cfr_renamed_4.y, cfr_renamed_4.z);
        cfr_renamed_4.a.a(new ht(cfr_renamed_1));
        cfr_renamed_4.a.a(new ho(cfr_renamed_4.bD, cfr_renamed_4.bC, cfr_renamed_4.bB));
        this.b(cfr_renamed_4, cfr_renamed_5);
        cfr_renamed_5.t().a(cfr_renamed_4);
        cfr_renamed_5.d(cfr_renamed_4);
        this.i.add(cfr_renamed_4);
        this.j.put(cfr_renamed_4.aK(), cfr_renamed_4);
        cfr_renamed_4.g_();
        cfr_renamed_4.i(cfr_renamed_4.bn());
        return cfr_renamed_4;
    }

    public void a(lf lf2, int n2) {
        cfr_renamed_1 = lf2.am;
        le le2 = this.h.a(lf2.am);
        lf2.am = n2;
        cfr_renamed_1 = this.h.a(lf2.am);
        lf2.a.a(new he(lf2.am, lf2.o.aa(), lf2.o.P().u(), lf2.c.b()));
        le2.f(lf2);
        lf2.I = false;
        this.a(lf2, cfr_renamed_1, le2, cfr_renamed_1);
        this.a(lf2, le2);
        lf2.a.a(lf2.s, lf2.t, lf2.u, lf2.y, lf2.z);
        lf2.c.a(cfr_renamed_1);
        this.b(lf2, cfr_renamed_1);
        this.f(lf2);
        for (pf pf2 : lf2.bl()) {
            lf2.a.a(new ib(lf2.F(), pf2));
        }
    }

    public void a(pk pk2, int n2, le le2, le le3) {
        double cfr_renamed_4;
        double cfr_renamed_2 = pk2.s;
        cfr_renamed_4 = pk2.u;
        cfr_renamed_1 = 8.0;
        float cfr_renamed_0 = pk2.y;
        le2.B.a("moving");
        if (pk2.am == -1) {
            cfr_renamed_2 = ns.a(cfr_renamed_2 / cfr_renamed_1, le3.af().b() + 16.0, le3.af().d() - 16.0);
            cfr_renamed_4 = ns.a(cfr_renamed_4 / cfr_renamed_1, le3.af().c() + 16.0, le3.af().e() - 16.0);
            pk2.b(cfr_renamed_2, pk2.t, cfr_renamed_4, pk2.y, pk2.z);
            if (pk2.ai()) {
                le2.a(pk2, false);
            }
        } else if (pk2.am == 0) {
            cfr_renamed_2 = ns.a(cfr_renamed_2 * cfr_renamed_1, le3.af().b() + 16.0, le3.af().d() - 16.0);
            cfr_renamed_4 = ns.a(cfr_renamed_4 * cfr_renamed_1, le3.af().c() + 16.0, le3.af().e() - 16.0);
            pk2.b(cfr_renamed_2, pk2.t, cfr_renamed_4, pk2.y, pk2.z);
            if (pk2.ai()) {
                le2.a(pk2, false);
            }
        } else {
            cj cj2 = n2 == 1 ? le3.M() : le3.m();
            cfr_renamed_2 = cj2.n();
            pk2.t = cj2.o();
            cfr_renamed_4 = cj2.p();
            pk2.b(cfr_renamed_2, pk2.t, cfr_renamed_4, 90.0f, 0.0f);
            if (pk2.ai()) {
                le2.a(pk2, false);
            }
        }
        le2.B.b();
        if (n2 != 1) {
            le2.B.a("placing");
            cfr_renamed_2 = ns.a((int)cfr_renamed_2, -29999872, 29999872);
            cfr_renamed_4 = ns.a((int)cfr_renamed_4, -29999872, 29999872);
            if (pk2.ai()) {
                pk2.b(cfr_renamed_2, pk2.t, cfr_renamed_4, pk2.y, pk2.z);
                le3.u().a(pk2, cfr_renamed_0);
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
        for (cfr_renamed_1 = 0; cfr_renamed_1 < this.i.size(); ++cfr_renamed_1) {
            lf lf2 = this.i.get(cfr_renamed_1);
            if (lf2.am != n2) continue;
            lf2.a.a(ff2);
        }
    }

    public void a(wn wn2, eu eu2) {
        auq auq2 = wn2.bO();
        if (auq2 == null) {
            return;
        }
        Collection<String> cfr_renamed_0 = auq2.d();
        for (String string : cfr_renamed_0) {
            lf lf2 = this.a(string);
            if (lf2 == null || lf2 == wn2) continue;
            lf2.a(eu2);
        }
    }

    public void b(wn wn2, eu eu2) {
        auq auq2 = wn2.bO();
        if (auq2 == null) {
            this.a(eu2);
            return;
        }
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            lf lf2 = this.i.get(i2);
            if (lf2.bO() == auq2) continue;
            lf2.a(eu2);
        }
    }

    public String b(boolean bl2) {
        String string = "";
        ArrayList cfr_renamed_0 = Lists.newArrayList(this.i);
        for (int i2 = 0; i2 < cfr_renamed_0.size(); ++i2) {
            if (i2 > 0) {
                string = string + ", ";
            }
            string = string + ((lf)cfr_renamed_0.get(i2)).e_();
            if (!bl2) continue;
            string = string + " (" + ((lf)cfr_renamed_0.get(i2)).aK().toString() + ")";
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
        this.m.a(new lz(gameProfile, this.h.p(), this.m.b(gameProfile)));
    }

    public void b(GameProfile gameProfile) {
        this.m.c(gameProfile);
    }

    public boolean e(GameProfile gameProfile) {
        return !this.q || this.m.d(gameProfile) || this.n.d(gameProfile);
    }

    public boolean h(GameProfile gameProfile) {
        return this.m.d(gameProfile) || this.h.T() && this.h.d[0].P().v() && this.h.S().equalsIgnoreCase(gameProfile.getName()) || this.t;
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
            lf lf2 = this.i.get(i2);
            if (lf2 == wn2 || lf2.am != n2 || !((cfr_renamed_1 = d2 - lf2.s) * cfr_renamed_1 + (cfr_renamed_1 = d3 - lf2.t) * cfr_renamed_1 + (cfr_renamed_1 = d4 - lf2.u) * cfr_renamed_1 < d5 * d5)) continue;
            lf2.a.a(ff2);
        }
    }

    public void j() {
        for (int i2 = 0; i2 < this.i.size(); ++i2) {
            this.b(this.i.get(i2));
        }
    }

    public void d(GameProfile gameProfile) {
        this.n.a(new mf(gameProfile));
    }

    public void c(GameProfile gameProfile) {
        this.n.c(gameProfile);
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
        lf2.a.a(new hg(ams2, hg.a.d));
        lf2.a.a(new hu(le2.K(), le2.L(), le2.Q().b("doDaylightCycle")));
        if (le2.S()) {
            lf2.a.a(new gm(1, 0.0f));
            lf2.a.a(new gm(7, le2.j(1.0f)));
            lf2.a.a(new gm(8, le2.h(1.0f)));
        }
    }

    public void f(lf lf2) {
        lf2.a(lf2.bj);
        lf2.r();
        lf2.a.a(new hi(lf2.bi.c));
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
        this.h.a(eu2);
        byte by = bl2 ? (byte)1 : 0;
        this.a(new fy(eu2, by));
    }

    public void a(eu eu2) {
        this.a(eu2, true);
    }

    public mv a(wn wn2) {
        mv cfr_renamed_0;
        UUID uUID = wn2.aK();
        mv mv2 = cfr_renamed_0 = uUID == null ? null : this.o.get(uUID);
        if (cfr_renamed_0 == null) {
            File file = new File(this.h.a(0).O().b(), "stats");
            cfr_renamed_1 = new File(file, uUID.toString() + ".json");
            if (!cfr_renamed_1.exists() && (cfr_renamed_1 = new File(file, wn2.e_() + ".json")).exists() && cfr_renamed_1.isFile()) {
                cfr_renamed_1.renameTo(cfr_renamed_1);
            }
            cfr_renamed_0 = new mv(this.h, cfr_renamed_1);
            cfr_renamed_0.a();
            this.o.put(uUID, cfr_renamed_0);
        }
        return cfr_renamed_0;
    }

    public void a(int n2) {
        this.r = n2;
        if (this.h.d == null) {
            return;
        }
        for (le le2 : this.h.d) {
            if (le2 == null) continue;
            le2.t().a(n2);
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

