package net.minecraft.server;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.Proxy;
import java.security.KeyPair;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class MinecraftServer implements Runnable, m, od, os {
   private static final Logger k = LogManager.getLogger();
   public static final File a = new File("usercache.json");
   private static MinecraftServer l;
   private final atr m;
   private final or n = new or("server", this, az());
   private final File o;
   private final List<km> p = Lists.newArrayList();
   protected final l b;
   public final nt c = new nt();
   private final ll q;
   private final js r = new js();
   private final Random s = new Random();
   private int u = -1;
   public le[] d;
   private lx v;
   private boolean w = true;
   private boolean x;
   private int y;
   protected final Proxy e;
   public String f;
   public int g;
   private boolean z;
   private boolean A;
   private boolean B;
   private boolean C;
   private boolean D;
   private String E;
   private int F;
   private int G = 0;
   public final long[] h = new long[100];
   public long[][] i;
   private KeyPair H;
   private String I;
   private String J;
   private String K;
   private boolean L;
   private boolean M;
   private boolean N;
   private String O = "";
   private String P = "";
   private boolean Q;
   private long R;
   private String S;
   private boolean T;
   private boolean U;
   private final YggdrasilAuthenticationService V;
   private final MinecraftSessionService W;
   private long X = 0L;
   private final GameProfileRepository Y;
   private final lt Z;
   protected final Queue<FutureTask<?>> j = Queues.newArrayDeque();
   private Thread aa;
   private long ab = az();

   public MinecraftServer(Proxy var1, File var2) {
      this.e = ☃;
      l = this;
      this.o = null;
      this.q = null;
      this.Z = new lt(this, ☃);
      this.b = null;
      this.m = null;
      this.V = new YggdrasilAuthenticationService(☃, UUID.randomUUID().toString());
      this.W = this.V.createMinecraftSessionService();
      this.Y = this.V.createProfileRepository();
   }

   public MinecraftServer(File var1, Proxy var2, File var3) {
      this.e = ☃;
      l = this;
      this.o = ☃;
      this.q = new ll(this);
      this.Z = new lt(this, ☃);
      this.b = this.h();
      this.m = new atk(☃);
      this.V = new YggdrasilAuthenticationService(☃, UUID.randomUUID().toString());
      this.W = this.V.createMinecraftSessionService();
      this.Y = this.V.createProfileRepository();
   }

   protected bd h() {
      return new bd();
   }

   protected abstract boolean i() throws IOException;

   protected void a(String var1) {
      if (this.Y().b(☃)) {
         k.info("Converting map!");
         this.b("menu.convertingLevel");
         this.Y().a(☃, new nu() {
            private long b = MinecraftServer.az();

            @Override
            public void a(String var1) {
            }

            @Override
            public void b(String var1) {
            }

            @Override
            public void a(int var1) {
               if (MinecraftServer.az() - this.b >= 1000L) {
                  this.b = MinecraftServer.az();
                  MinecraftServer.k.info("Converting... " + ☃ + "%");
               }
            }

            @Override
            public void a() {
            }

            @Override
            public void c(String var1) {
            }
         });
      }
   }

   protected synchronized void b(String var1) {
      this.S = ☃;
   }

   public synchronized String j() {
      return this.S;
   }

   protected void a(String var1, String var2, long var3, adr var5, String var6) {
      this.a(☃);
      this.b("menu.loadingLevel");
      this.d = new le[3];
      this.i = new long[this.d.length][100];
      atp ☃ = this.m.a(☃, true);
      this.a(this.U(), ☃);
      ato ☃x = ☃.d();
      adp ☃xx;
      if (☃x == null) {
         if (this.X()) {
            ☃xx = kx.a;
         } else {
            ☃xx = new adp(☃, this.m(), this.l(), this.o(), ☃);
            ☃xx.a(☃);
            if (this.M) {
               ☃xx.a();
            }
         }

         ☃x = new ato(☃xx, ☃);
      } else {
         ☃x.a(☃);
         ☃xx = new adp(☃x);
      }

      for (int ☃xxx = 0; ☃xxx < this.d.length; ☃xxx++) {
         int ☃xxxx = 0;
         if (☃xxx == 1) {
            ☃xxxx = -1;
         }

         if (☃xxx == 2) {
            ☃xxxx = 1;
         }

         if (☃xxx == 0) {
            if (this.X()) {
               this.d[☃xxx] = (le)new kx(this, ☃, ☃x, ☃xxxx, this.c).b();
            } else {
               this.d[☃xxx] = (le)new le(this, ☃, ☃x, ☃xxxx, this.c).b();
            }

            this.d[☃xxx].a(☃xx);
         } else {
            this.d[☃xxx] = (le)new kz(this, ☃, ☃xxxx, this.d[0], this.c).b();
         }

         this.d[☃xxx].a(new lb(this, this.d[☃xxx]));
         if (!this.T()) {
            this.d[☃xxx].P().a(this.m());
         }
      }

      this.v.a(this.d);
      this.a(this.n());
      this.k();
   }

   protected void k() {
      int ☃ = 16;
      int ☃x = 4;
      int ☃xx = 192;
      int ☃xxx = 625;
      int ☃xxxx = 0;
      this.b("menu.generatingTerrain");
      int ☃xxxxx = 0;
      k.info("Preparing start region for level " + ☃xxxxx);
      le ☃xxxxxx = this.d[☃xxxxx];
      cj ☃xxxxxxx = ☃xxxxxx.M();
      long ☃xxxxxxxx = az();

      for (int ☃xxxxxxxxx = -192; ☃xxxxxxxxx <= 192 && this.v(); ☃xxxxxxxxx += 16) {
         for (int ☃xxxxxxxxxx = -192; ☃xxxxxxxxxx <= 192 && this.v(); ☃xxxxxxxxxx += 16) {
            long ☃xxxxxxxxxxx = az();
            if (☃xxxxxxxxxxx - ☃xxxxxxxx > 1000L) {
               this.a_("Preparing spawn area", ☃xxxx * 100 / 625);
               ☃xxxxxxxx = ☃xxxxxxxxxxx;
            }

            ☃xxxx++;
            ☃xxxxxx.b.c(☃xxxxxxx.n() + ☃xxxxxxxxx >> 4, ☃xxxxxxx.p() + ☃xxxxxxxxxx >> 4);
         }
      }

      this.s();
   }

   protected void a(String var1, atp var2) {
      File ☃ = new File(☃.b(), "resources.zip");
      if (☃.isFile()) {
         this.a_("level://" + ☃ + "/" + ☃.getName(), "");
      }
   }

   public abstract boolean l();

   public abstract adp.a m();

   public abstract oj n();

   public abstract boolean o();

   public abstract int p();

   public abstract boolean q();

   public abstract boolean r();

   protected void a_(String var1, int var2) {
      this.f = ☃;
      this.g = ☃;
      k.info(☃ + ": " + ☃ + "%");
   }

   protected void s() {
      this.f = null;
      this.g = 0;
   }

   protected void a(boolean var1) {
      if (!this.N) {
         for (le ☃ : this.d) {
            if (☃ != null) {
               if (!☃) {
                  k.info("Saving chunks for level '" + ☃.P().k() + "'/" + ☃.t.k());
               }

               try {
                  ☃.a(true, null);
               } catch (adn var7) {
                  k.warn(var7.getMessage());
               }
            }
         }
      }
   }

   public void t() {
      if (!this.N) {
         k.info("Stopping server");
         if (this.aq() != null) {
            this.aq().b();
         }

         if (this.v != null) {
            k.info("Saving players");
            this.v.j();
            this.v.u();
         }

         if (this.d != null) {
            k.info("Saving worlds");
            this.a(false);

            for (int ☃ = 0; ☃ < this.d.length; ☃++) {
               le ☃x = this.d[☃];
               ☃x.o();
            }
         }

         if (this.n.d()) {
            this.n.e();
         }
      }
   }

   public boolean v() {
      return this.w;
   }

   public void w() {
      this.w = false;
   }

   protected void x() {
      l = this;
   }

   @Override
   public void run() {
      try {
         if (this.i()) {
            this.ab = az();
            long ☃ = 0L;
            this.r.a(new fa(this.E));
            this.r.a(new js.c("1.8.9", 47));
            this.a(this.r);

            while (this.w) {
               long ☃x = az();
               long ☃xx = ☃x - this.ab;
               if (☃xx > 2000L && this.ab - this.R >= 15000L) {
                  k.warn(
                     "Can't keep up! Did the system time change, or is the server overloaded? Running {}ms behind, skipping {} tick(s)",
                     new Object[]{☃xx, ☃xx / 50L}
                  );
                  ☃xx = 2000L;
                  this.R = this.ab;
               }

               if (☃xx < 0L) {
                  k.warn("Time ran backwards! Did the system time change?");
                  ☃xx = 0L;
               }

               ☃ += ☃xx;
               this.ab = ☃x;
               if (this.d[0].f()) {
                  this.A();
                  ☃ = 0L;
               } else {
                  while (☃ > 50L) {
                     ☃ -= 50L;
                     this.A();
                  }
               }

               Thread.sleep(Math.max(1L, 50L - ☃));
               this.Q = true;
            }
         } else {
            this.a(null);
         }
      } catch (Throwable var46) {
         k.error("Encountered an unexpected exception", var46);
         b ☃ = null;
         if (var46 instanceof e) {
            ☃ = this.b(((e)var46).a());
         } else {
            ☃ = this.b(new b("Exception in server tick loop", var46));
         }

         File ☃xxx = new File(new File(this.y(), "crash-reports"), "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-server.txt");
         if (☃.a(☃xxx)) {
            k.error("This crash report has been saved to: " + ☃xxx.getAbsolutePath());
         } else {
            k.error("We were unable to save this crash report to disk.");
         }

         this.a(☃);
      } finally {
         try {
            this.x = true;
            this.t();
         } catch (Throwable var44) {
            k.error("Exception stopping the server", var44);
         } finally {
            this.z();
         }
      }
   }

   private void a(js var1) {
      File ☃ = this.d("server-icon.png");
      if (☃.isFile()) {
         ByteBuf ☃x = Unpooled.buffer();

         try {
            BufferedImage ☃xx = ImageIO.read(☃);
            Validate.validState(☃xx.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
            Validate.validState(☃xx.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
            ImageIO.write(☃xx, "PNG", new ByteBufOutputStream(☃x));
            ByteBuf ☃xxx = Base64.encode(☃x);
            ☃.a("data:image/png;base64," + ☃xxx.toString(Charsets.UTF_8));
         } catch (Exception var9) {
            k.error("Couldn't load server icon", var9);
         } finally {
            ☃x.release();
         }
      }
   }

   public File y() {
      return new File(".");
   }

   protected void a(b var1) {
   }

   protected void z() {
   }

   public void A() {
      long ☃ = System.nanoTime();
      this.y++;
      if (this.T) {
         this.T = false;
         this.c.a = true;
         this.c.a();
      }

      this.c.a("root");
      this.B();
      if (☃ - this.X >= 5000000000L) {
         this.X = ☃;
         this.r.a(new js.a(this.J(), this.I()));
         GameProfile[] ☃x = new GameProfile[Math.min(this.I(), 12)];
         int ☃xx = ns.a(this.s, 0, this.I() - ☃x.length);

         for (int ☃xxx = 0; ☃xxx < ☃x.length; ☃xxx++) {
            ☃x[☃xxx] = this.v.v().get(☃xx + ☃xxx).cd();
         }

         Collections.shuffle(Arrays.asList(☃x));
         this.r.b().a(☃x);
      }

      if (this.y % 900 == 0) {
         this.c.a("save");
         this.v.j();
         this.a(true);
         this.c.b();
      }

      this.c.a("tallying");
      this.h[this.y % 100] = System.nanoTime() - ☃;
      this.c.b();
      this.c.a("snooper");
      if (!this.n.d() && this.y > 100) {
         this.n.a();
      }

      if (this.y % 6000 == 0) {
         this.n.b();
      }

      this.c.b();
      this.c.b();
   }

   public void B() {
      this.c.a("jobs");
      synchronized (this.j) {
         while (!this.j.isEmpty()) {
            g.a(this.j.poll(), k);
         }
      }

      this.c.c("levels");

      for (int ☃ = 0; ☃ < this.d.length; ☃++) {
         long ☃x = System.nanoTime();
         if (☃ == 0 || this.C()) {
            le ☃xx = this.d[☃];
            this.c.a(☃xx.P().k());
            if (this.y % 20 == 0) {
               this.c.a("timeSync");
               this.v.a(new hu(☃xx.K(), ☃xx.L(), ☃xx.Q().b("doDaylightCycle")), ☃xx.t.q());
               this.c.b();
            }

            this.c.a("tick");

            try {
               ☃xx.c();
            } catch (Throwable var8) {
               b ☃xxx = b.a(var8, "Exception ticking world");
               ☃xx.a(☃xxx);
               throw new e(☃xxx);
            }

            try {
               ☃xx.i();
            } catch (Throwable var7) {
               b ☃xxx = b.a(var7, "Exception ticking world entities");
               ☃xx.a(☃xxx);
               throw new e(☃xxx);
            }

            this.c.b();
            this.c.a("tracker");
            ☃xx.s().a();
            this.c.b();
            this.c.b();
         }

         this.i[☃][this.y % 100] = System.nanoTime() - ☃x;
      }

      this.c.c("connection");
      this.aq().c();
      this.c.c("players");
      this.v.e();
      this.c.c("tickables");

      for (int ☃ = 0; ☃ < this.p.size(); ☃++) {
         this.p.get(☃).c();
      }

      this.c.b();
   }

   public boolean C() {
      return true;
   }

   public void D() {
      this.aa = new Thread(this, "Server thread");
      this.aa.start();
   }

   public File d(String var1) {
      return new File(this.y(), ☃);
   }

   public void f(String var1) {
      k.warn(☃);
   }

   public le a(int var1) {
      if (☃ == -1) {
         return this.d[1];
      } else {
         return ☃ == 1 ? this.d[2] : this.d[0];
      }
   }

   public String H() {
      return "1.8.9";
   }

   public int I() {
      return this.v.o();
   }

   public int J() {
      return this.v.p();
   }

   public String[] K() {
      return this.v.f();
   }

   public GameProfile[] L() {
      return this.v.g();
   }

   public String getServerModName() {
      return "vanilla";
   }

   public b b(b var1) {
      ☃.g().a("Profiler Position", new Callable<String>() {
         public String a() throws Exception {
            return MinecraftServer.this.c.a ? MinecraftServer.this.c.c() : "N/A (disabled)";
         }
      });
      if (this.v != null) {
         ☃.g().a("Player Count", new Callable<String>() {
            public String a() {
               return MinecraftServer.this.v.o() + " / " + MinecraftServer.this.v.p() + "; " + MinecraftServer.this.v.v();
            }
         });
      }

      return ☃;
   }

   public List<String> a(m var1, String var2, cj var3) {
      List<String> ☃ = Lists.newArrayList();
      if (☃.startsWith("/")) {
         ☃ = ☃.substring(1);
         boolean ☃x = !☃.contains(" ");
         List<String> ☃xx = this.b.a(☃, ☃, ☃);
         if (☃xx != null) {
            for (String ☃xxx : ☃xx) {
               if (☃x) {
                  ☃.add("/" + ☃xxx);
               } else {
                  ☃.add(☃xxx);
               }
            }
         }

         return ☃;
      } else {
         String[] ☃x = ☃.split(" ", -1);
         String ☃xx = ☃x[☃x.length - 1];

         for (String ☃xxxx : this.v.f()) {
            if (i.a(☃xx, ☃xxxx)) {
               ☃.add(☃xxxx);
            }
         }

         return ☃;
      }
   }

   public static MinecraftServer N() {
      return l;
   }

   public boolean O() {
      return this.o != null;
   }

   @Override
   public String e_() {
      return "Server";
   }

   @Override
   public void a(eu var1) {
      k.info(☃.c());
   }

   @Override
   public boolean a(int var1, String var2) {
      return true;
   }

   public l P() {
      return this.b;
   }

   public KeyPair Q() {
      return this.H;
   }

   public String S() {
      return this.I;
   }

   public void i(String var1) {
      this.I = ☃;
   }

   public boolean T() {
      return this.I != null;
   }

   public String U() {
      return this.J;
   }

   public void j(String var1) {
      this.J = ☃;
   }

   public void k(String var1) {
      this.K = ☃;
   }

   public String V() {
      return this.K;
   }

   public void a(KeyPair var1) {
      this.H = ☃;
   }

   public void a(oj var1) {
      for (int ☃ = 0; ☃ < this.d.length; ☃++) {
         adm ☃x = this.d[☃];
         if (☃x != null) {
            if (☃x.P().t()) {
               ☃x.P().a(oj.d);
               ☃x.a(true, true);
            } else if (this.T()) {
               ☃x.P().a(☃);
               ☃x.a(☃x.aa() != oj.a, true);
            } else {
               ☃x.P().a(☃);
               ☃x.a(this.W(), this.A);
            }
         }
      }
   }

   protected boolean W() {
      return true;
   }

   public boolean X() {
      return this.L;
   }

   public void b(boolean var1) {
      this.L = ☃;
   }

   public void c(boolean var1) {
      this.M = ☃;
   }

   public atr Y() {
      return this.m;
   }

   public void aa() {
      this.N = true;
      this.Y().d();

      for (int ☃ = 0; ☃ < this.d.length; ☃++) {
         le ☃x = this.d[☃];
         if (☃x != null) {
            ☃x.o();
         }
      }

      this.Y().e(this.d[0].O().g());
      this.w();
   }

   public String ab() {
      return this.O;
   }

   public String ac() {
      return this.P;
   }

   public void a_(String var1, String var2) {
      this.O = ☃;
      this.P = ☃;
   }

   @Override
   public void a(or var1) {
      ☃.a("whitelist_enabled", false);
      ☃.a("whitelist_count", 0);
      if (this.v != null) {
         ☃.a("players_current", this.I());
         ☃.a("players_max", this.J());
         ☃.a("players_seen", this.v.q().length);
      }

      ☃.a("uses_auth", this.z);
      ☃.a("gui_state", this.as() ? "enabled" : "disabled");
      ☃.a("run_time", (az() - ☃.g()) / 60L * 1000L);
      ☃.a("avg_tick_ms", (int)(ns.a(this.h) * 1.0E-6));
      int ☃ = 0;
      if (this.d != null) {
         for (int ☃x = 0; ☃x < this.d.length; ☃x++) {
            if (this.d[☃x] != null) {
               le ☃xx = this.d[☃x];
               ato ☃xxx = ☃xx.P();
               ☃.a("world[" + ☃ + "][dimension]", ☃xx.t.q());
               ☃.a("world[" + ☃ + "][mode]", ☃xxx.r());
               ☃.a("world[" + ☃ + "][difficulty]", ☃xx.aa());
               ☃.a("world[" + ☃ + "][hardcore]", ☃xxx.t());
               ☃.a("world[" + ☃ + "][generator_name]", ☃xxx.u().a());
               ☃.a("world[" + ☃ + "][generator_version]", ☃xxx.u().d());
               ☃.a("world[" + ☃ + "][height]", this.F);
               ☃.a("world[" + ☃ + "][chunks_loaded]", ☃xx.N().g());
               ☃++;
            }
         }
      }

      ☃.a("worlds", ☃);
   }

   @Override
   public void b(or var1) {
      ☃.b("singleplayer", this.T());
      ☃.b("server_brand", this.getServerModName());
      ☃.b("gui_supported", GraphicsEnvironment.isHeadless() ? "headless" : "supported");
      ☃.b("dedicated", this.ae());
   }

   @Override
   public boolean ad() {
      return true;
   }

   public abstract boolean ae();

   public boolean af() {
      return this.z;
   }

   public void d(boolean var1) {
      this.z = ☃;
   }

   public boolean ag() {
      return this.A;
   }

   public void e(boolean var1) {
      this.A = ☃;
   }

   public boolean ah() {
      return this.B;
   }

   public abstract boolean ai();

   public void f(boolean var1) {
      this.B = ☃;
   }

   public boolean aj() {
      return this.C;
   }

   public void g(boolean var1) {
      this.C = ☃;
   }

   public boolean ak() {
      return this.D;
   }

   public void h(boolean var1) {
      this.D = ☃;
   }

   public abstract boolean al();

   public String am() {
      return this.E;
   }

   public void l(String var1) {
      this.E = ☃;
   }

   public int an() {
      return this.F;
   }

   public void c(int var1) {
      this.F = ☃;
   }

   public boolean ao() {
      return this.x;
   }

   public lx ap() {
      return this.v;
   }

   public void a(lx var1) {
      this.v = ☃;
   }

   public void a(adp.a var1) {
      for (int ☃ = 0; ☃ < this.d.length; ☃++) {
         N().d[☃].P().a(☃);
      }
   }

   public ll aq() {
      return this.q;
   }

   public boolean ar() {
      return this.Q;
   }

   public boolean as() {
      return false;
   }

   public abstract String a(adp.a var1, boolean var2);

   public int at() {
      return this.y;
   }

   public void au() {
      this.T = true;
   }

   public or av() {
      return this.n;
   }

   @Override
   public cj c() {
      return cj.a;
   }

   @Override
   public aui d() {
      return new aui(0.0, 0.0, 0.0);
   }

   @Override
   public adm e() {
      return this.d[0];
   }

   @Override
   public pk f() {
      return null;
   }

   public int aw() {
      return 16;
   }

   public boolean a(adm var1, cj var2, wn var3) {
      return false;
   }

   public boolean ax() {
      return this.U;
   }

   public Proxy ay() {
      return this.e;
   }

   public static long az() {
      return System.currentTimeMillis();
   }

   public int aA() {
      return this.G;
   }

   public void d(int var1) {
      this.G = ☃;
   }

   @Override
   public eu f_() {
      return new fa(this.e_());
   }

   public boolean aB() {
      return true;
   }

   public MinecraftSessionService aD() {
      return this.W;
   }

   public GameProfileRepository aE() {
      return this.Y;
   }

   public lt aF() {
      return this.Z;
   }

   public js aG() {
      return this.r;
   }

   public void aH() {
      this.X = 0L;
   }

   public pk a(UUID var1) {
      for (le ☃ : this.d) {
         if (☃ != null) {
            pk ☃x = ☃.a(☃);
            if (☃x != null) {
               return ☃x;
            }
         }
      }

      return null;
   }

   @Override
   public boolean u_() {
      return N().d[0].Q().b("sendCommandFeedback");
   }

   @Override
   public void a(n.a var1, int var2) {
   }

   public int aI() {
      return 29999984;
   }

   public <V> ListenableFuture<V> a(Callable<V> var1) {
      Validate.notNull(☃);
      if (!this.aJ() && !this.ao()) {
         ListenableFutureTask<V> ☃ = ListenableFutureTask.create(☃);
         synchronized (this.j) {
            this.j.add(☃);
            return ☃;
         }
      } else {
         try {
            return Futures.immediateFuture(☃.call());
         } catch (Exception var6) {
            return Futures.immediateFailedCheckedFuture(var6);
         }
      }
   }

   @Override
   public ListenableFuture<Object> a(Runnable var1) {
      Validate.notNull(☃);
      return this.a(Executors.callable(☃));
   }

   @Override
   public boolean aJ() {
      return Thread.currentThread() == this.aa;
   }

   public int aK() {
      return 256;
   }
}
