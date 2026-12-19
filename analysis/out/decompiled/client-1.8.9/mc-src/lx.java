import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.net.SocketAddress;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import java.util.Set;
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

   public lx(MinecraftServer var1) {
      this.h = ☃;
      this.k.a(false);
      this.l.a(false);
      this.e = 8;
   }

   public void a(ek var1, lf var2) {
      GameProfile ☃ = ☃.cd();
      lt ☃x = this.h.aF();
      GameProfile ☃xx = ☃x.a(☃.getId());
      String ☃xxx = ☃xx == null ? ☃.getName() : ☃xx.getName();
      ☃x.a(☃);
      dn ☃xxxx = this.a(☃);
      ☃.a(this.h.a(☃.am));
      ☃.c.a((le)☃.o);
      String ☃xxxxx = "local";
      if (☃.b() != null) {
         ☃xxxxx = ☃.b().toString();
      }

      f.info(☃.e_() + "[" + ☃xxxxx + "] logged in with entity id " + ☃.F() + " at (" + ☃.s + ", " + ☃.t + ", " + ☃.u + ")");
      le ☃xxxxxx = this.h.a(☃.am);
      ato ☃xxxxxxx = ☃xxxxxx.P();
      cj ☃xxxxxxxx = ☃xxxxxx.M();
      this.a(☃, null, ☃xxxxxx);
      lm ☃xxxxxxxxx = new lm(this.h, ☃, ☃);
      ☃xxxxxxxxx.a(new gt(☃.F(), ☃.c.b(), ☃xxxxxxx.t(), ☃xxxxxx.t.q(), ☃xxxxxx.aa(), this.p(), ☃xxxxxxx.u(), ☃xxxxxx.Q().b("reducedDebugInfo")));
      ☃xxxxxxxxx.a(new gg("MC|Brand", new em(Unpooled.buffer()).a(this.c().getServerModName())));
      ☃xxxxxxxxx.a(new fw(☃xxxxxxx.y(), ☃xxxxxxx.z()));
      ☃xxxxxxxxx.a(new ht(☃xxxxxxxx));
      ☃xxxxxxxxx.a(new gx(☃.bA));
      ☃xxxxxxxxx.a(new hi(☃.bi.c));
      ☃.A().d();
      ☃.A().b(☃);
      this.a((kk)☃xxxxxx.Z(), ☃);
      this.h.aH();
      fb ☃xxxxxxxxxx;
      if (!☃.e_().equalsIgnoreCase(☃xxx)) {
         ☃xxxxxxxxxx = new fb("multiplayer.player.joined.renamed", ☃.f_(), ☃xxx);
      } else {
         ☃xxxxxxxxxx = new fb("multiplayer.player.joined", ☃.f_());
      }

      ☃xxxxxxxxxx.b().a(a.o);
      this.a(☃xxxxxxxxxx);
      this.c(☃);
      ☃xxxxxxxxx.a(☃.s, ☃.t, ☃.u, ☃.y, ☃.z);
      this.b(☃, ☃xxxxxx);
      if (this.h.ab().length() > 0) {
         ☃.a(this.h.ab(), this.h.ac());
      }

      for (pf ☃xxxxxxxxxxx : ☃.bl()) {
         ☃xxxxxxxxx.a(new ib(☃.F(), ☃xxxxxxxxxxx));
      }

      ☃.g_();
      if (☃xxxx != null && ☃xxxx.b("Riding", 10)) {
         pk ☃xxxxxxxxxxx = pm.a(☃xxxx.m("Riding"), ☃xxxxxx);
         if (☃xxxxxxxxxxx != null) {
            ☃xxxxxxxxxxx.n = true;
            ☃xxxxxx.d(☃xxxxxxxxxxx);
            ☃.a(☃xxxxxxxxxxx);
            ☃xxxxxxxxxxx.n = false;
         }
      }
   }

   protected void a(kk var1, lf var2) {
      Set<auk> ☃ = Sets.newHashSet();

      for (aul ☃x : ☃.g()) {
         ☃.a.a(new hr(☃x, 0));
      }

      for (int ☃x = 0; ☃x < 19; ☃x++) {
         auk ☃xx = ☃.a(☃x);
         if (☃xx != null && !☃.contains(☃xx)) {
            for (ff ☃xxx : ☃.d(☃xx)) {
               ☃.a.a(☃xxx);
            }

            ☃.add(☃xx);
         }
      }
   }

   public void a(le[] var1) {
      this.p = ☃[0].O().e();
      ☃[0].af().a(new amq() {
         @Override
         public void a(ams var1, double var2) {
            lx.this.a(new hg(☃, hg.a.a));
         }

         @Override
         public void a(ams var1, double var2, double var4, long var6) {
            lx.this.a(new hg(☃, hg.a.b));
         }

         @Override
         public void a(ams var1, double var2, double var4) {
            lx.this.a(new hg(☃, hg.a.c));
         }

         @Override
         public void a(ams var1, int var2) {
            lx.this.a(new hg(☃, hg.a.e));
         }

         @Override
         public void b(ams var1, int var2) {
            lx.this.a(new hg(☃, hg.a.f));
         }

         @Override
         public void b(ams var1, double var2) {
         }

         @Override
         public void c(ams var1, double var2) {
         }
      });
   }

   public void a(lf var1, le var2) {
      le ☃ = ☃.u();
      if (☃ != null) {
         ☃.t().c(☃);
      }

      ☃.t().a(☃);
      ☃.b.c((int)☃.s >> 4, (int)☃.u >> 4);
   }

   public int d() {
      return lc.b(this.s());
   }

   public dn a(lf var1) {
      dn ☃ = this.h.d[0].P().i();
      dn ☃x;
      if (☃.e_().equals(this.h.S()) && ☃ != null) {
         ☃.f(☃);
         ☃x = ☃;
         f.debug("loading single player");
      } else {
         ☃x = this.p.b(☃);
      }

      return ☃x;
   }

   protected void b(lf var1) {
      this.p.a(☃);
      mv ☃ = this.o.get(☃.aK());
      if (☃ != null) {
         ☃.b();
      }
   }

   public void c(lf var1) {
      this.i.add(☃);
      this.j.put(☃.aK(), ☃);
      this.a(new gz(gz.a.a, ☃));
      le ☃ = this.h.a(☃.am);
      ☃.d(☃);
      this.a(☃, null);

      for (int ☃x = 0; ☃x < this.i.size(); ☃x++) {
         lf ☃xx = this.i.get(☃x);
         ☃.a.a(new gz(gz.a.a, ☃xx));
      }
   }

   public void d(lf var1) {
      ☃.u().t().d(☃);
   }

   public void e(lf var1) {
      ☃.b(na.f);
      this.b(☃);
      le ☃ = ☃.u();
      if (☃.m != null) {
         ☃.f(☃.m);
         f.debug("removing player mount");
      }

      ☃.e(☃);
      ☃.t().c(☃);
      this.i.remove(☃);
      UUID ☃x = ☃.aK();
      lf ☃xx = this.j.get(☃x);
      if (☃xx == ☃) {
         this.j.remove(☃x);
         this.o.remove(☃x);
      }

      this.a(new gz(gz.a.e, ☃));
   }

   public String a(SocketAddress var1, GameProfile var2) {
      if (this.k.a(☃)) {
         md ☃ = this.k.b(☃);
         String ☃x = "You are banned from this server!\nReason: " + ☃.d();
         if (☃.c() != null) {
            ☃x = ☃x + "\nYour ban will be removed on " + g.format(☃.c());
         }

         return ☃x;
      } else if (!this.e(☃)) {
         return "You are not white-listed on this server!";
      } else if (this.l.a(☃)) {
         lv ☃ = this.l.b(☃);
         String ☃x = "Your IP address is banned from this server!\nReason: " + ☃.d();
         if (☃.c() != null) {
            ☃x = ☃x + "\nYour ban will be removed on " + g.format(☃.c());
         }

         return ☃x;
      } else {
         return this.i.size() >= this.e && !this.f(☃) ? "The server is full!" : null;
      }
   }

   public lf g(GameProfile var1) {
      UUID ☃ = wn.a(☃);
      List<lf> ☃x = Lists.newArrayList();

      for (int ☃xx = 0; ☃xx < this.i.size(); ☃xx++) {
         lf ☃xxx = this.i.get(☃xx);
         if (☃xxx.aK().equals(☃)) {
            ☃x.add(☃xxx);
         }
      }

      lf ☃xxx = this.j.get(☃.getId());
      if (☃xxx != null && !☃x.contains(☃xxx)) {
         ☃x.add(☃xxx);
      }

      for (lf ☃xxxx : ☃x) {
         ☃xxxx.a.c("You logged in from another location");
      }

      lg ☃xxxx;
      if (this.h.X()) {
         ☃xxxx = new ky(this.h.a(0));
      } else {
         ☃xxxx = new lg(this.h.a(0));
      }

      return new lf(this.h, this.h.a(0), ☃, ☃xxxx);
   }

   public lf a(lf var1, int var2, boolean var3) {
      ☃.u().s().b(☃);
      ☃.u().s().b((pk)☃);
      ☃.u().t().c(☃);
      this.i.remove(☃);
      this.h.a(☃.am).f(☃);
      cj ☃ = ☃.ch();
      boolean ☃x = ☃.ci();
      ☃.am = ☃;
      lg ☃xx;
      if (this.h.X()) {
         ☃xx = new ky(this.h.a(☃.am));
      } else {
         ☃xx = new lg(this.h.a(☃.am));
      }

      lf ☃xxx = new lf(this.h, this.h.a(☃.am), ☃.cd(), ☃xx);
      ☃xxx.a = ☃.a;
      ☃xxx.a(☃, ☃);
      ☃xxx.d(☃.F());
      ☃xxx.o(☃);
      le ☃xxxx = this.h.a(☃.am);
      this.a(☃xxx, ☃, ☃xxxx);
      if (☃ != null) {
         cj ☃xxxxx = wn.a(this.h.a(☃.am), ☃, ☃x);
         if (☃xxxxx != null) {
            ☃xxx.b(☃xxxxx.n() + 0.5F, ☃xxxxx.o() + 0.1F, ☃xxxxx.p() + 0.5F, 0.0F, 0.0F);
            ☃xxx.a(☃, ☃x);
         } else {
            ☃xxx.a.a(new gm(0, 0.0F));
         }
      }

      ☃xxxx.b.c((int)☃xxx.s >> 4, (int)☃xxx.u >> 4);

      while (!☃xxxx.a(☃xxx, ☃xxx.aR()).isEmpty() && ☃xxx.t < 256.0) {
         ☃xxx.b(☃xxx.s, ☃xxx.t + 1.0, ☃xxx.u);
      }

      ☃xxx.a.a(new he(☃xxx.am, ☃xxx.o.aa(), ☃xxx.o.P().u(), ☃xxx.c.b()));
      cj ☃xxxxx = ☃xxxx.M();
      ☃xxx.a.a(☃xxx.s, ☃xxx.t, ☃xxx.u, ☃xxx.y, ☃xxx.z);
      ☃xxx.a.a(new ht(☃xxxxx));
      ☃xxx.a.a(new ho(☃xxx.bD, ☃xxx.bC, ☃xxx.bB));
      this.b(☃xxx, ☃xxxx);
      ☃xxxx.t().a(☃xxx);
      ☃xxxx.d(☃xxx);
      this.i.add(☃xxx);
      this.j.put(☃xxx.aK(), ☃xxx);
      ☃xxx.g_();
      ☃xxx.i(☃xxx.bn());
      return ☃xxx;
   }

   public void a(lf var1, int var2) {
      int ☃ = ☃.am;
      le ☃x = this.h.a(☃.am);
      ☃.am = ☃;
      le ☃xx = this.h.a(☃.am);
      ☃.a.a(new he(☃.am, ☃.o.aa(), ☃.o.P().u(), ☃.c.b()));
      ☃x.f(☃);
      ☃.I = false;
      this.a(☃, ☃, ☃x, ☃xx);
      this.a(☃, ☃x);
      ☃.a.a(☃.s, ☃.t, ☃.u, ☃.y, ☃.z);
      ☃.c.a(☃xx);
      this.b(☃, ☃xx);
      this.f(☃);

      for (pf ☃xxx : ☃.bl()) {
         ☃.a.a(new ib(☃.F(), ☃xxx));
      }
   }

   public void a(pk var1, int var2, le var3, le var4) {
      double ☃ = ☃.s;
      double ☃x = ☃.u;
      double ☃xx = 8.0;
      float ☃xxx = ☃.y;
      ☃.B.a("moving");
      if (☃.am == -1) {
         ☃ = ns.a(☃ / ☃xx, ☃.af().b() + 16.0, ☃.af().d() - 16.0);
         ☃x = ns.a(☃x / ☃xx, ☃.af().c() + 16.0, ☃.af().e() - 16.0);
         ☃.b(☃, ☃.t, ☃x, ☃.y, ☃.z);
         if (☃.ai()) {
            ☃.a(☃, false);
         }
      } else if (☃.am == 0) {
         ☃ = ns.a(☃ * ☃xx, ☃.af().b() + 16.0, ☃.af().d() - 16.0);
         ☃x = ns.a(☃x * ☃xx, ☃.af().c() + 16.0, ☃.af().e() - 16.0);
         ☃.b(☃, ☃.t, ☃x, ☃.y, ☃.z);
         if (☃.ai()) {
            ☃.a(☃, false);
         }
      } else {
         cj ☃xxxx;
         if (☃ == 1) {
            ☃xxxx = ☃.M();
         } else {
            ☃xxxx = ☃.m();
         }

         ☃ = ☃xxxx.n();
         ☃.t = ☃xxxx.o();
         ☃x = ☃xxxx.p();
         ☃.b(☃, ☃.t, ☃x, 90.0F, 0.0F);
         if (☃.ai()) {
            ☃.a(☃, false);
         }
      }

      ☃.B.b();
      if (☃ != 1) {
         ☃.B.a("placing");
         ☃ = ns.a((int)☃, -29999872, 29999872);
         ☃x = ns.a((int)☃x, -29999872, 29999872);
         if (☃.ai()) {
            ☃.b(☃, ☃.t, ☃x, ☃.y, ☃.z);
            ☃.u().a(☃, ☃xxx);
            ☃.d(☃);
            ☃.a(☃, false);
         }

         ☃.B.b();
      }

      ☃.a(☃);
   }

   public void e() {
      if (++this.u > 600) {
         this.a(new gz(gz.a.c, this.i));
         this.u = 0;
      }
   }

   public void a(ff var1) {
      for (int ☃ = 0; ☃ < this.i.size(); ☃++) {
         this.i.get(☃).a.a(☃);
      }
   }

   public void a(ff var1, int var2) {
      for (int ☃ = 0; ☃ < this.i.size(); ☃++) {
         lf ☃x = this.i.get(☃);
         if (☃x.am == ☃) {
            ☃x.a.a(☃);
         }
      }
   }

   public void a(wn var1, eu var2) {
      auq ☃ = ☃.bO();
      if (☃ != null) {
         for (String ☃x : ☃.d()) {
            lf ☃xx = this.a(☃x);
            if (☃xx != null && ☃xx != ☃) {
               ☃xx.a(☃);
            }
         }
      }
   }

   public void b(wn var1, eu var2) {
      auq ☃ = ☃.bO();
      if (☃ == null) {
         this.a(☃);
      } else {
         for (int ☃x = 0; ☃x < this.i.size(); ☃x++) {
            lf ☃xx = this.i.get(☃x);
            if (☃xx.bO() != ☃) {
               ☃xx.a(☃);
            }
         }
      }
   }

   public String b(boolean var1) {
      String ☃ = "";
      List<lf> ☃x = Lists.newArrayList(this.i);

      for (int ☃xx = 0; ☃xx < ☃x.size(); ☃xx++) {
         if (☃xx > 0) {
            ☃ = ☃ + ", ";
         }

         ☃ = ☃ + ☃x.get(☃xx).e_();
         if (☃) {
            ☃ = ☃ + " (" + ☃x.get(☃xx).aK().toString() + ")";
         }
      }

      return ☃;
   }

   public String[] f() {
      String[] ☃ = new String[this.i.size()];

      for (int ☃x = 0; ☃x < this.i.size(); ☃x++) {
         ☃[☃x] = this.i.get(☃x).e_();
      }

      return ☃;
   }

   public GameProfile[] g() {
      GameProfile[] ☃ = new GameProfile[this.i.size()];

      for (int ☃x = 0; ☃x < this.i.size(); ☃x++) {
         ☃[☃x] = this.i.get(☃x).cd();
      }

      return ☃;
   }

   public mc h() {
      return this.k;
   }

   public lu i() {
      return this.l;
   }

   public void a(GameProfile var1) {
      this.m.a(new lz(☃, this.h.p(), this.m.b(☃)));
   }

   public void b(GameProfile var1) {
      this.m.c(☃);
   }

   public boolean e(GameProfile var1) {
      return !this.q || this.m.d(☃) || this.n.d(☃);
   }

   public boolean h(GameProfile var1) {
      return this.m.d(☃) || this.h.T() && this.h.d[0].P().v() && this.h.S().equalsIgnoreCase(☃.getName()) || this.t;
   }

   public lf a(String var1) {
      for (lf ☃ : this.i) {
         if (☃.e_().equalsIgnoreCase(☃)) {
            return ☃;
         }
      }

      return null;
   }

   public void a(double var1, double var3, double var5, double var7, int var9, ff var10) {
      this.a(null, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void a(wn var1, double var2, double var4, double var6, double var8, int var10, ff var11) {
      for (int ☃ = 0; ☃ < this.i.size(); ☃++) {
         lf ☃x = this.i.get(☃);
         if (☃x != ☃ && ☃x.am == ☃) {
            double ☃xx = ☃ - ☃x.s;
            double ☃xxx = ☃ - ☃x.t;
            double ☃xxxx = ☃ - ☃x.u;
            if (☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx < ☃ * ☃) {
               ☃x.a.a(☃);
            }
         }
      }
   }

   public void j() {
      for (int ☃ = 0; ☃ < this.i.size(); ☃++) {
         this.b(this.i.get(☃));
      }
   }

   public void d(GameProfile var1) {
      this.n.a(new mf(☃));
   }

   public void c(GameProfile var1) {
      this.n.c(☃);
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

   public void b(lf var1, le var2) {
      ams ☃ = this.h.d[0].af();
      ☃.a.a(new hg(☃, hg.a.d));
      ☃.a.a(new hu(☃.K(), ☃.L(), ☃.Q().b("doDaylightCycle")));
      if (☃.S()) {
         ☃.a.a(new gm(1, 0.0F));
         ☃.a.a(new gm(7, ☃.j(1.0F)));
         ☃.a.a(new gm(8, ☃.h(1.0F)));
      }
   }

   public void f(lf var1) {
      ☃.a(☃.bj);
      ☃.r();
      ☃.a.a(new hi(☃.bi.c));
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

   public void a(boolean var1) {
      this.q = ☃;
   }

   public List<lf> b(String var1) {
      List<lf> ☃ = Lists.newArrayList();

      for (lf ☃x : this.i) {
         if (☃x.w().equals(☃)) {
            ☃.add(☃x);
         }
      }

      return ☃;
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

   public void a(adp.a var1) {
      this.s = ☃;
   }

   private void a(lf var1, lf var2, adm var3) {
      if (☃ != null) {
         ☃.c.a(☃.c.b());
      } else if (this.s != null) {
         ☃.c.a(this.s);
      }

      ☃.c.b(☃.P().r());
   }

   public void c(boolean var1) {
      this.t = ☃;
   }

   public void u() {
      for (int ☃ = 0; ☃ < this.i.size(); ☃++) {
         this.i.get(☃).a.c("Server closed");
      }
   }

   public void a(eu var1, boolean var2) {
      this.h.a(☃);
      byte ☃ = (byte)(☃ ? 1 : 0);
      this.a(new fy(☃, ☃));
   }

   public void a(eu var1) {
      this.a(☃, true);
   }

   public mv a(wn var1) {
      UUID ☃ = ☃.aK();
      mv ☃x = ☃ == null ? null : this.o.get(☃);
      if (☃x == null) {
         File ☃xx = new File(this.h.a(0).O().b(), "stats");
         File ☃xxx = new File(☃xx, ☃.toString() + ".json");
         if (!☃xxx.exists()) {
            File ☃xxxx = new File(☃xx, ☃.e_() + ".json");
            if (☃xxxx.exists() && ☃xxxx.isFile()) {
               ☃xxxx.renameTo(☃xxx);
            }
         }

         ☃x = new mv(this.h, ☃xxx);
         ☃x.a();
         this.o.put(☃, ☃x);
      }

      return ☃x;
   }

   public void a(int var1) {
      this.r = ☃;
      if (this.h.d != null) {
         for (le ☃ : this.h.d) {
            if (☃ != null) {
               ☃.t().a(☃);
            }
         }
      }
   }

   public List<lf> v() {
      return this.i;
   }

   public lf a(UUID var1) {
      return this.j.get(☃);
   }

   public boolean f(GameProfile var1) {
      return false;
   }
}
