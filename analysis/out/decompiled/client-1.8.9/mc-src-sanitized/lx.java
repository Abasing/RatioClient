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
      this.h = snowman;
      this.k.a(false);
      this.l.a(false);
      this.e = 8;
   }

   public void a(ek var1, lf var2) {
      GameProfile snowman = snowman.cd();
      lt snowmanx = this.h.aF();
      GameProfile snowmanxx = snowmanx.a(snowman.getId());
      String snowmanxxx = snowmanxx == null ? snowman.getName() : snowmanxx.getName();
      snowmanx.a(snowman);
      dn snowmanxxxx = this.a(snowman);
      snowman.a(this.h.a(snowman.am));
      snowman.c.a((le)snowman.o);
      String snowmanxxxxx = "local";
      if (snowman.b() != null) {
         snowmanxxxxx = snowman.b().toString();
      }

      f.info(snowman.e_() + "[" + snowmanxxxxx + "] logged in with entity id " + snowman.F() + " at (" + snowman.s + ", " + snowman.t + ", " + snowman.u + ")");
      le snowmanxxxxxx = this.h.a(snowman.am);
      ato snowmanxxxxxxx = snowmanxxxxxx.P();
      cj snowmanxxxxxxxx = snowmanxxxxxx.M();
      this.a(snowman, null, snowmanxxxxxx);
      lm snowmanxxxxxxxxx = new lm(this.h, snowman, snowman);
      snowmanxxxxxxxxx.a(new gt(snowman.F(), snowman.c.b(), snowmanxxxxxxx.t(), snowmanxxxxxx.t.q(), snowmanxxxxxx.aa(), this.p(), snowmanxxxxxxx.u(), snowmanxxxxxx.Q().b("reducedDebugInfo")));
      snowmanxxxxxxxxx.a(new gg("MC|Brand", new em(Unpooled.buffer()).a(this.c().getServerModName())));
      snowmanxxxxxxxxx.a(new fw(snowmanxxxxxxx.y(), snowmanxxxxxxx.z()));
      snowmanxxxxxxxxx.a(new ht(snowmanxxxxxxxx));
      snowmanxxxxxxxxx.a(new gx(snowman.bA));
      snowmanxxxxxxxxx.a(new hi(snowman.bi.c));
      snowman.A().d();
      snowman.A().b(snowman);
      this.a((kk)snowmanxxxxxx.Z(), snowman);
      this.h.aH();
      fb snowmanxxxxxxxxxx;
      if (!snowman.e_().equalsIgnoreCase(snowmanxxx)) {
         snowmanxxxxxxxxxx = new fb("multiplayer.player.joined.renamed", snowman.f_(), snowmanxxx);
      } else {
         snowmanxxxxxxxxxx = new fb("multiplayer.player.joined", snowman.f_());
      }

      snowmanxxxxxxxxxx.b().a(a.o);
      this.a(snowmanxxxxxxxxxx);
      this.c(snowman);
      snowmanxxxxxxxxx.a(snowman.s, snowman.t, snowman.u, snowman.y, snowman.z);
      this.b(snowman, snowmanxxxxxx);
      if (this.h.ab().length() > 0) {
         snowman.a(this.h.ab(), this.h.ac());
      }

      for (pf snowmanxxxxxxxxxxx : snowman.bl()) {
         snowmanxxxxxxxxx.a(new ib(snowman.F(), snowmanxxxxxxxxxxx));
      }

      snowman.g_();
      if (snowmanxxxx != null && snowmanxxxx.b("Riding", 10)) {
         pk snowmanxxxxxxxxxxx = pm.a(snowmanxxxx.m("Riding"), snowmanxxxxxx);
         if (snowmanxxxxxxxxxxx != null) {
            snowmanxxxxxxxxxxx.n = true;
            snowmanxxxxxx.d(snowmanxxxxxxxxxxx);
            snowman.a(snowmanxxxxxxxxxxx);
            snowmanxxxxxxxxxxx.n = false;
         }
      }
   }

   protected void a(kk var1, lf var2) {
      Set<auk> snowman = Sets.newHashSet();

      for (aul snowmanx : snowman.g()) {
         snowman.a.a(new hr(snowmanx, 0));
      }

      for (int snowmanx = 0; snowmanx < 19; snowmanx++) {
         auk snowmanxx = snowman.a(snowmanx);
         if (snowmanxx != null && !snowman.contains(snowmanxx)) {
            for (ff snowmanxxx : snowman.d(snowmanxx)) {
               snowman.a.a(snowmanxxx);
            }

            snowman.add(snowmanxx);
         }
      }
   }

   public void a(le[] var1) {
      this.p = snowman[0].O().e();
      snowman[0].af().a(new amq() {
         @Override
         public void a(ams var1, double var2) {
            lx.this.a(new hg(snowman, hg.a.a));
         }

         @Override
         public void a(ams var1, double var2, double var4, long var6) {
            lx.this.a(new hg(snowman, hg.a.b));
         }

         @Override
         public void a(ams var1, double var2, double var4) {
            lx.this.a(new hg(snowman, hg.a.c));
         }

         @Override
         public void a(ams var1, int var2) {
            lx.this.a(new hg(snowman, hg.a.e));
         }

         @Override
         public void b(ams var1, int var2) {
            lx.this.a(new hg(snowman, hg.a.f));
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
      le snowman = snowman.u();
      if (snowman != null) {
         snowman.t().c(snowman);
      }

      snowman.t().a(snowman);
      snowman.b.c((int)snowman.s >> 4, (int)snowman.u >> 4);
   }

   public int d() {
      return lc.b(this.s());
   }

   public dn a(lf var1) {
      dn snowman = this.h.d[0].P().i();
      dn snowmanx;
      if (snowman.e_().equals(this.h.S()) && snowman != null) {
         snowman.f(snowman);
         snowmanx = snowman;
         f.debug("loading single player");
      } else {
         snowmanx = this.p.b(snowman);
      }

      return snowmanx;
   }

   protected void b(lf var1) {
      this.p.a(snowman);
      mv snowman = this.o.get(snowman.aK());
      if (snowman != null) {
         snowman.b();
      }
   }

   public void c(lf var1) {
      this.i.add(snowman);
      this.j.put(snowman.aK(), snowman);
      this.a(new gz(gz.a.a, snowman));
      le snowman = this.h.a(snowman.am);
      snowman.d(snowman);
      this.a(snowman, null);

      for (int snowmanx = 0; snowmanx < this.i.size(); snowmanx++) {
         lf snowmanxx = this.i.get(snowmanx);
         snowman.a.a(new gz(gz.a.a, snowmanxx));
      }
   }

   public void d(lf var1) {
      snowman.u().t().d(snowman);
   }

   public void e(lf var1) {
      snowman.b(na.f);
      this.b(snowman);
      le snowman = snowman.u();
      if (snowman.m != null) {
         snowman.f(snowman.m);
         f.debug("removing player mount");
      }

      snowman.e(snowman);
      snowman.t().c(snowman);
      this.i.remove(snowman);
      UUID snowmanx = snowman.aK();
      lf snowmanxx = this.j.get(snowmanx);
      if (snowmanxx == snowman) {
         this.j.remove(snowmanx);
         this.o.remove(snowmanx);
      }

      this.a(new gz(gz.a.e, snowman));
   }

   public String a(SocketAddress var1, GameProfile var2) {
      if (this.k.a(snowman)) {
         md snowman = this.k.b(snowman);
         String snowmanx = "You are banned from this server!\nReason: " + snowman.d();
         if (snowman.c() != null) {
            snowmanx = snowmanx + "\nYour ban will be removed on " + g.format(snowman.c());
         }

         return snowmanx;
      } else if (!this.e(snowman)) {
         return "You are not white-listed on this server!";
      } else if (this.l.a(snowman)) {
         lv snowman = this.l.b(snowman);
         String snowmanx = "Your IP address is banned from this server!\nReason: " + snowman.d();
         if (snowman.c() != null) {
            snowmanx = snowmanx + "\nYour ban will be removed on " + g.format(snowman.c());
         }

         return snowmanx;
      } else {
         return this.i.size() >= this.e && !this.f(snowman) ? "The server is full!" : null;
      }
   }

   public lf g(GameProfile var1) {
      UUID snowman = wn.a(snowman);
      List<lf> snowmanx = Lists.newArrayList();

      for (int snowmanxx = 0; snowmanxx < this.i.size(); snowmanxx++) {
         lf snowmanxxx = this.i.get(snowmanxx);
         if (snowmanxxx.aK().equals(snowman)) {
            snowmanx.add(snowmanxxx);
         }
      }

      lf snowmanxxx = this.j.get(snowman.getId());
      if (snowmanxxx != null && !snowmanx.contains(snowmanxxx)) {
         snowmanx.add(snowmanxxx);
      }

      for (lf snowmanxxxx : snowmanx) {
         snowmanxxxx.a.c("You logged in from another location");
      }

      lg snowmanxxxx;
      if (this.h.X()) {
         snowmanxxxx = new ky(this.h.a(0));
      } else {
         snowmanxxxx = new lg(this.h.a(0));
      }

      return new lf(this.h, this.h.a(0), snowman, snowmanxxxx);
   }

   public lf a(lf var1, int var2, boolean var3) {
      snowman.u().s().b(snowman);
      snowman.u().s().b((pk)snowman);
      snowman.u().t().c(snowman);
      this.i.remove(snowman);
      this.h.a(snowman.am).f(snowman);
      cj snowman = snowman.ch();
      boolean snowmanx = snowman.ci();
      snowman.am = snowman;
      lg snowmanxx;
      if (this.h.X()) {
         snowmanxx = new ky(this.h.a(snowman.am));
      } else {
         snowmanxx = new lg(this.h.a(snowman.am));
      }

      lf snowmanxxx = new lf(this.h, this.h.a(snowman.am), snowman.cd(), snowmanxx);
      snowmanxxx.a = snowman.a;
      snowmanxxx.a(snowman, snowman);
      snowmanxxx.d(snowman.F());
      snowmanxxx.o(snowman);
      le snowmanxxxx = this.h.a(snowman.am);
      this.a(snowmanxxx, snowman, snowmanxxxx);
      if (snowman != null) {
         cj snowmanxxxxx = wn.a(this.h.a(snowman.am), snowman, snowmanx);
         if (snowmanxxxxx != null) {
            snowmanxxx.b(snowmanxxxxx.n() + 0.5F, snowmanxxxxx.o() + 0.1F, snowmanxxxxx.p() + 0.5F, 0.0F, 0.0F);
            snowmanxxx.a(snowman, snowmanx);
         } else {
            snowmanxxx.a.a(new gm(0, 0.0F));
         }
      }

      snowmanxxxx.b.c((int)snowmanxxx.s >> 4, (int)snowmanxxx.u >> 4);

      while (!snowmanxxxx.a(snowmanxxx, snowmanxxx.aR()).isEmpty() && snowmanxxx.t < 256.0) {
         snowmanxxx.b(snowmanxxx.s, snowmanxxx.t + 1.0, snowmanxxx.u);
      }

      snowmanxxx.a.a(new he(snowmanxxx.am, snowmanxxx.o.aa(), snowmanxxx.o.P().u(), snowmanxxx.c.b()));
      cj snowmanxxxxx = snowmanxxxx.M();
      snowmanxxx.a.a(snowmanxxx.s, snowmanxxx.t, snowmanxxx.u, snowmanxxx.y, snowmanxxx.z);
      snowmanxxx.a.a(new ht(snowmanxxxxx));
      snowmanxxx.a.a(new ho(snowmanxxx.bD, snowmanxxx.bC, snowmanxxx.bB));
      this.b(snowmanxxx, snowmanxxxx);
      snowmanxxxx.t().a(snowmanxxx);
      snowmanxxxx.d(snowmanxxx);
      this.i.add(snowmanxxx);
      this.j.put(snowmanxxx.aK(), snowmanxxx);
      snowmanxxx.g_();
      snowmanxxx.i(snowmanxxx.bn());
      return snowmanxxx;
   }

   public void a(lf var1, int var2) {
      int snowman = snowman.am;
      le snowmanx = this.h.a(snowman.am);
      snowman.am = snowman;
      le snowmanxx = this.h.a(snowman.am);
      snowman.a.a(new he(snowman.am, snowman.o.aa(), snowman.o.P().u(), snowman.c.b()));
      snowmanx.f(snowman);
      snowman.I = false;
      this.a(snowman, snowman, snowmanx, snowmanxx);
      this.a(snowman, snowmanx);
      snowman.a.a(snowman.s, snowman.t, snowman.u, snowman.y, snowman.z);
      snowman.c.a(snowmanxx);
      this.b(snowman, snowmanxx);
      this.f(snowman);

      for (pf snowmanxxx : snowman.bl()) {
         snowman.a.a(new ib(snowman.F(), snowmanxxx));
      }
   }

   public void a(pk var1, int var2, le var3, le var4) {
      double snowman = snowman.s;
      double snowmanx = snowman.u;
      double snowmanxx = 8.0;
      float snowmanxxx = snowman.y;
      snowman.B.a("moving");
      if (snowman.am == -1) {
         snowman = ns.a(snowman / snowmanxx, snowman.af().b() + 16.0, snowman.af().d() - 16.0);
         snowmanx = ns.a(snowmanx / snowmanxx, snowman.af().c() + 16.0, snowman.af().e() - 16.0);
         snowman.b(snowman, snowman.t, snowmanx, snowman.y, snowman.z);
         if (snowman.ai()) {
            snowman.a(snowman, false);
         }
      } else if (snowman.am == 0) {
         snowman = ns.a(snowman * snowmanxx, snowman.af().b() + 16.0, snowman.af().d() - 16.0);
         snowmanx = ns.a(snowmanx * snowmanxx, snowman.af().c() + 16.0, snowman.af().e() - 16.0);
         snowman.b(snowman, snowman.t, snowmanx, snowman.y, snowman.z);
         if (snowman.ai()) {
            snowman.a(snowman, false);
         }
      } else {
         cj snowmanxxxx;
         if (snowman == 1) {
            snowmanxxxx = snowman.M();
         } else {
            snowmanxxxx = snowman.m();
         }

         snowman = snowmanxxxx.n();
         snowman.t = snowmanxxxx.o();
         snowmanx = snowmanxxxx.p();
         snowman.b(snowman, snowman.t, snowmanx, 90.0F, 0.0F);
         if (snowman.ai()) {
            snowman.a(snowman, false);
         }
      }

      snowman.B.b();
      if (snowman != 1) {
         snowman.B.a("placing");
         snowman = ns.a((int)snowman, -29999872, 29999872);
         snowmanx = ns.a((int)snowmanx, -29999872, 29999872);
         if (snowman.ai()) {
            snowman.b(snowman, snowman.t, snowmanx, snowman.y, snowman.z);
            snowman.u().a(snowman, snowmanxxx);
            snowman.d(snowman);
            snowman.a(snowman, false);
         }

         snowman.B.b();
      }

      snowman.a(snowman);
   }

   public void e() {
      if (++this.u > 600) {
         this.a(new gz(gz.a.c, this.i));
         this.u = 0;
      }
   }

   public void a(ff var1) {
      for (int snowman = 0; snowman < this.i.size(); snowman++) {
         this.i.get(snowman).a.a(snowman);
      }
   }

   public void a(ff var1, int var2) {
      for (int snowman = 0; snowman < this.i.size(); snowman++) {
         lf snowmanx = this.i.get(snowman);
         if (snowmanx.am == snowman) {
            snowmanx.a.a(snowman);
         }
      }
   }

   public void a(wn var1, eu var2) {
      auq snowman = snowman.bO();
      if (snowman != null) {
         for (String snowmanx : snowman.d()) {
            lf snowmanxx = this.a(snowmanx);
            if (snowmanxx != null && snowmanxx != snowman) {
               snowmanxx.a(snowman);
            }
         }
      }
   }

   public void b(wn var1, eu var2) {
      auq snowman = snowman.bO();
      if (snowman == null) {
         this.a(snowman);
      } else {
         for (int snowmanx = 0; snowmanx < this.i.size(); snowmanx++) {
            lf snowmanxx = this.i.get(snowmanx);
            if (snowmanxx.bO() != snowman) {
               snowmanxx.a(snowman);
            }
         }
      }
   }

   public String b(boolean var1) {
      String snowman = "";
      List<lf> snowmanx = Lists.newArrayList(this.i);

      for (int snowmanxx = 0; snowmanxx < snowmanx.size(); snowmanxx++) {
         if (snowmanxx > 0) {
            snowman = snowman + ", ";
         }

         snowman = snowman + snowmanx.get(snowmanxx).e_();
         if (snowman) {
            snowman = snowman + " (" + snowmanx.get(snowmanxx).aK().toString() + ")";
         }
      }

      return snowman;
   }

   public String[] f() {
      String[] snowman = new String[this.i.size()];

      for (int snowmanx = 0; snowmanx < this.i.size(); snowmanx++) {
         snowman[snowmanx] = this.i.get(snowmanx).e_();
      }

      return snowman;
   }

   public GameProfile[] g() {
      GameProfile[] snowman = new GameProfile[this.i.size()];

      for (int snowmanx = 0; snowmanx < this.i.size(); snowmanx++) {
         snowman[snowmanx] = this.i.get(snowmanx).cd();
      }

      return snowman;
   }

   public mc h() {
      return this.k;
   }

   public lu i() {
      return this.l;
   }

   public void a(GameProfile var1) {
      this.m.a(new lz(snowman, this.h.p(), this.m.b(snowman)));
   }

   public void b(GameProfile var1) {
      this.m.c(snowman);
   }

   public boolean e(GameProfile var1) {
      return !this.q || this.m.d(snowman) || this.n.d(snowman);
   }

   public boolean h(GameProfile var1) {
      return this.m.d(snowman) || this.h.T() && this.h.d[0].P().v() && this.h.S().equalsIgnoreCase(snowman.getName()) || this.t;
   }

   public lf a(String var1) {
      for (lf snowman : this.i) {
         if (snowman.e_().equalsIgnoreCase(snowman)) {
            return snowman;
         }
      }

      return null;
   }

   public void a(double var1, double var3, double var5, double var7, int var9, ff var10) {
      this.a(null, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public void a(wn var1, double var2, double var4, double var6, double var8, int var10, ff var11) {
      for (int snowman = 0; snowman < this.i.size(); snowman++) {
         lf snowmanx = this.i.get(snowman);
         if (snowmanx != snowman && snowmanx.am == snowman) {
            double snowmanxx = snowman - snowmanx.s;
            double snowmanxxx = snowman - snowmanx.t;
            double snowmanxxxx = snowman - snowmanx.u;
            if (snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx < snowman * snowman) {
               snowmanx.a.a(snowman);
            }
         }
      }
   }

   public void j() {
      for (int snowman = 0; snowman < this.i.size(); snowman++) {
         this.b(this.i.get(snowman));
      }
   }

   public void d(GameProfile var1) {
      this.n.a(new mf(snowman));
   }

   public void c(GameProfile var1) {
      this.n.c(snowman);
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
      ams snowman = this.h.d[0].af();
      snowman.a.a(new hg(snowman, hg.a.d));
      snowman.a.a(new hu(snowman.K(), snowman.L(), snowman.Q().b("doDaylightCycle")));
      if (snowman.S()) {
         snowman.a.a(new gm(1, 0.0F));
         snowman.a.a(new gm(7, snowman.j(1.0F)));
         snowman.a.a(new gm(8, snowman.h(1.0F)));
      }
   }

   public void f(lf var1) {
      snowman.a(snowman.bj);
      snowman.r();
      snowman.a.a(new hi(snowman.bi.c));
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
      this.q = snowman;
   }

   public List<lf> b(String var1) {
      List<lf> snowman = Lists.newArrayList();

      for (lf snowmanx : this.i) {
         if (snowmanx.w().equals(snowman)) {
            snowman.add(snowmanx);
         }
      }

      return snowman;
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
      this.s = snowman;
   }

   private void a(lf var1, lf var2, adm var3) {
      if (snowman != null) {
         snowman.c.a(snowman.c.b());
      } else if (this.s != null) {
         snowman.c.a(this.s);
      }

      snowman.c.b(snowman.P().r());
   }

   public void c(boolean var1) {
      this.t = snowman;
   }

   public void u() {
      for (int snowman = 0; snowman < this.i.size(); snowman++) {
         this.i.get(snowman).a.c("Server closed");
      }
   }

   public void a(eu var1, boolean var2) {
      this.h.a(snowman);
      byte snowman = (byte)(snowman ? 1 : 0);
      this.a(new fy(snowman, snowman));
   }

   public void a(eu var1) {
      this.a(snowman, true);
   }

   public mv a(wn var1) {
      UUID snowman = snowman.aK();
      mv snowmanx = snowman == null ? null : this.o.get(snowman);
      if (snowmanx == null) {
         File snowmanxx = new File(this.h.a(0).O().b(), "stats");
         File snowmanxxx = new File(snowmanxx, snowman.toString() + ".json");
         if (!snowmanxxx.exists()) {
            File snowmanxxxx = new File(snowmanxx, snowman.e_() + ".json");
            if (snowmanxxxx.exists() && snowmanxxxx.isFile()) {
               snowmanxxxx.renameTo(snowmanxxx);
            }
         }

         snowmanx = new mv(this.h, snowmanxxx);
         snowmanx.a();
         this.o.put(snowman, snowmanx);
      }

      return snowmanx;
   }

   public void a(int var1) {
      this.r = snowman;
      if (this.h.d != null) {
         for (le snowman : this.h.d) {
            if (snowman != null) {
               snowman.t().a(snowman);
            }
         }
      }
   }

   public List<lf> v() {
      return this.i;
   }

   public lf a(UUID var1) {
      return this.j.get(snowman);
   }

   public boolean f(GameProfile var1) {
      return false;
   }
}
