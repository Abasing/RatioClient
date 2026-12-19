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
      this.e = snowman;
      l = this;
      this.o = null;
      this.q = null;
      this.Z = new lt(this, snowman);
      this.b = null;
      this.m = null;
      this.V = new YggdrasilAuthenticationService(snowman, UUID.randomUUID().toString());
      this.W = this.V.createMinecraftSessionService();
      this.Y = this.V.createProfileRepository();
   }

   public MinecraftServer(File var1, Proxy var2, File var3) {
      this.e = snowman;
      l = this;
      this.o = snowman;
      this.q = new ll(this);
      this.Z = new lt(this, snowman);
      this.b = this.h();
      this.m = new atk(snowman);
      this.V = new YggdrasilAuthenticationService(snowman, UUID.randomUUID().toString());
      this.W = this.V.createMinecraftSessionService();
      this.Y = this.V.createProfileRepository();
   }

   protected bd h() {
      return new bd();
   }

   protected abstract boolean i() throws IOException;

   protected void a(String var1) {
      if (this.Y().b(snowman)) {
         k.info("Converting map!");
         this.b("menu.convertingLevel");
         this.Y().a(snowman, new nu() {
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
                  MinecraftServer.k.info("Converting... " + snowman + "%");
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
      this.S = snowman;
   }

   public synchronized String j() {
      return this.S;
   }

   protected void a(String var1, String var2, long var3, adr var5, String var6) {
      this.a(snowman);
      this.b("menu.loadingLevel");
      this.d = new le[3];
      this.i = new long[this.d.length][100];
      atp snowman = this.m.a(snowman, true);
      this.a(this.U(), snowman);
      ato snowmanx = snowman.d();
      adp snowmanxx;
      if (snowmanx == null) {
         if (this.X()) {
            snowmanxx = kx.a;
         } else {
            snowmanxx = new adp(snowman, this.m(), this.l(), this.o(), snowman);
            snowmanxx.a(snowman);
            if (this.M) {
               snowmanxx.a();
            }
         }

         snowmanx = new ato(snowmanxx, snowman);
      } else {
         snowmanx.a(snowman);
         snowmanxx = new adp(snowmanx);
      }

      for (int snowmanxxx = 0; snowmanxxx < this.d.length; snowmanxxx++) {
         int snowmanxxxx = 0;
         if (snowmanxxx == 1) {
            snowmanxxxx = -1;
         }

         if (snowmanxxx == 2) {
            snowmanxxxx = 1;
         }

         if (snowmanxxx == 0) {
            if (this.X()) {
               this.d[snowmanxxx] = (le)new kx(this, snowman, snowmanx, snowmanxxxx, this.c).b();
            } else {
               this.d[snowmanxxx] = (le)new le(this, snowman, snowmanx, snowmanxxxx, this.c).b();
            }

            this.d[snowmanxxx].a(snowmanxx);
         } else {
            this.d[snowmanxxx] = (le)new kz(this, snowman, snowmanxxxx, this.d[0], this.c).b();
         }

         this.d[snowmanxxx].a(new lb(this, this.d[snowmanxxx]));
         if (!this.T()) {
            this.d[snowmanxxx].P().a(this.m());
         }
      }

      this.v.a(this.d);
      this.a(this.n());
      this.k();
   }

   protected void k() {
      int snowman = 16;
      int snowmanx = 4;
      int snowmanxx = 192;
      int snowmanxxx = 625;
      int snowmanxxxx = 0;
      this.b("menu.generatingTerrain");
      int snowmanxxxxx = 0;
      k.info("Preparing start region for level " + snowmanxxxxx);
      le snowmanxxxxxx = this.d[snowmanxxxxx];
      cj snowmanxxxxxxx = snowmanxxxxxx.M();
      long snowmanxxxxxxxx = az();

      for (int snowmanxxxxxxxxx = -192; snowmanxxxxxxxxx <= 192 && this.v(); snowmanxxxxxxxxx += 16) {
         for (int snowmanxxxxxxxxxx = -192; snowmanxxxxxxxxxx <= 192 && this.v(); snowmanxxxxxxxxxx += 16) {
            long snowmanxxxxxxxxxxx = az();
            if (snowmanxxxxxxxxxxx - snowmanxxxxxxxx > 1000L) {
               this.a_("Preparing spawn area", snowmanxxxx * 100 / 625);
               snowmanxxxxxxxx = snowmanxxxxxxxxxxx;
            }

            snowmanxxxx++;
            snowmanxxxxxx.b.c(snowmanxxxxxxx.n() + snowmanxxxxxxxxx >> 4, snowmanxxxxxxx.p() + snowmanxxxxxxxxxx >> 4);
         }
      }

      this.s();
   }

   protected void a(String var1, atp var2) {
      File snowman = new File(snowman.b(), "resources.zip");
      if (snowman.isFile()) {
         this.a_("level://" + snowman + "/" + snowman.getName(), "");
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
      this.f = snowman;
      this.g = snowman;
      k.info(snowman + ": " + snowman + "%");
   }

   protected void s() {
      this.f = null;
      this.g = 0;
   }

   protected void a(boolean var1) {
      if (!this.N) {
         for (le snowman : this.d) {
            if (snowman != null) {
               if (!snowman) {
                  k.info("Saving chunks for level '" + snowman.P().k() + "'/" + snowman.t.k());
               }

               try {
                  snowman.a(true, null);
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

            for (int snowman = 0; snowman < this.d.length; snowman++) {
               le snowmanx = this.d[snowman];
               snowmanx.o();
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
            long snowman = 0L;
            this.r.a(new fa(this.E));
            this.r.a(new js.c("1.8.9", 47));
            this.a(this.r);

            while (this.w) {
               long snowmanx = az();
               long snowmanxx = snowmanx - this.ab;
               if (snowmanxx > 2000L && this.ab - this.R >= 15000L) {
                  k.warn(
                     "Can't keep up! Did the system time change, or is the server overloaded? Running {}ms behind, skipping {} tick(s)",
                     new Object[]{snowmanxx, snowmanxx / 50L}
                  );
                  snowmanxx = 2000L;
                  this.R = this.ab;
               }

               if (snowmanxx < 0L) {
                  k.warn("Time ran backwards! Did the system time change?");
                  snowmanxx = 0L;
               }

               snowman += snowmanxx;
               this.ab = snowmanx;
               if (this.d[0].f()) {
                  this.A();
                  snowman = 0L;
               } else {
                  while (snowman > 50L) {
                     snowman -= 50L;
                     this.A();
                  }
               }

               Thread.sleep(Math.max(1L, 50L - snowman));
               this.Q = true;
            }
         } else {
            this.a(null);
         }
      } catch (Throwable var46) {
         k.error("Encountered an unexpected exception", var46);
         b snowman = null;
         if (var46 instanceof e) {
            snowman = this.b(((e)var46).a());
         } else {
            snowman = this.b(new b("Exception in server tick loop", var46));
         }

         File snowmanxxx = new File(new File(this.y(), "crash-reports"), "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-server.txt");
         if (snowman.a(snowmanxxx)) {
            k.error("This crash report has been saved to: " + snowmanxxx.getAbsolutePath());
         } else {
            k.error("We were unable to save this crash report to disk.");
         }

         this.a(snowman);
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
      File snowman = this.d("server-icon.png");
      if (snowman.isFile()) {
         ByteBuf snowmanx = Unpooled.buffer();

         try {
            BufferedImage snowmanxx = ImageIO.read(snowman);
            Validate.validState(snowmanxx.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
            Validate.validState(snowmanxx.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
            ImageIO.write(snowmanxx, "PNG", new ByteBufOutputStream(snowmanx));
            ByteBuf snowmanxxx = Base64.encode(snowmanx);
            snowman.a("data:image/png;base64," + snowmanxxx.toString(Charsets.UTF_8));
         } catch (Exception var9) {
            k.error("Couldn't load server icon", var9);
         } finally {
            snowmanx.release();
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
      long snowman = System.nanoTime();
      this.y++;
      if (this.T) {
         this.T = false;
         this.c.a = true;
         this.c.a();
      }

      this.c.a("root");
      this.B();
      if (snowman - this.X >= 5000000000L) {
         this.X = snowman;
         this.r.a(new js.a(this.J(), this.I()));
         GameProfile[] snowmanx = new GameProfile[Math.min(this.I(), 12)];
         int snowmanxx = ns.a(this.s, 0, this.I() - snowmanx.length);

         for (int snowmanxxx = 0; snowmanxxx < snowmanx.length; snowmanxxx++) {
            snowmanx[snowmanxxx] = this.v.v().get(snowmanxx + snowmanxxx).cd();
         }

         Collections.shuffle(Arrays.asList(snowmanx));
         this.r.b().a(snowmanx);
      }

      if (this.y % 900 == 0) {
         this.c.a("save");
         this.v.j();
         this.a(true);
         this.c.b();
      }

      this.c.a("tallying");
      this.h[this.y % 100] = System.nanoTime() - snowman;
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

      for (int snowman = 0; snowman < this.d.length; snowman++) {
         long snowmanx = System.nanoTime();
         if (snowman == 0 || this.C()) {
            le snowmanxx = this.d[snowman];
            this.c.a(snowmanxx.P().k());
            if (this.y % 20 == 0) {
               this.c.a("timeSync");
               this.v.a(new hu(snowmanxx.K(), snowmanxx.L(), snowmanxx.Q().b("doDaylightCycle")), snowmanxx.t.q());
               this.c.b();
            }

            this.c.a("tick");

            try {
               snowmanxx.c();
            } catch (Throwable var8) {
               b snowmanxxx = b.a(var8, "Exception ticking world");
               snowmanxx.a(snowmanxxx);
               throw new e(snowmanxxx);
            }

            try {
               snowmanxx.i();
            } catch (Throwable var7) {
               b snowmanxxx = b.a(var7, "Exception ticking world entities");
               snowmanxx.a(snowmanxxx);
               throw new e(snowmanxxx);
            }

            this.c.b();
            this.c.a("tracker");
            snowmanxx.s().a();
            this.c.b();
            this.c.b();
         }

         this.i[snowman][this.y % 100] = System.nanoTime() - snowmanx;
      }

      this.c.c("connection");
      this.aq().c();
      this.c.c("players");
      this.v.e();
      this.c.c("tickables");

      for (int snowman = 0; snowman < this.p.size(); snowman++) {
         this.p.get(snowman).c();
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
      return new File(this.y(), snowman);
   }

   public void f(String var1) {
      k.warn(snowman);
   }

   public le a(int var1) {
      if (snowman == -1) {
         return this.d[1];
      } else {
         return snowman == 1 ? this.d[2] : this.d[0];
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
      snowman.g().a("Profiler Position", new Callable<String>() {
         public String a() throws Exception {
            return MinecraftServer.this.c.a ? MinecraftServer.this.c.c() : "N/A (disabled)";
         }
      });
      if (this.v != null) {
         snowman.g().a("Player Count", new Callable<String>() {
            public String a() {
               return MinecraftServer.this.v.o() + " / " + MinecraftServer.this.v.p() + "; " + MinecraftServer.this.v.v();
            }
         });
      }

      return snowman;
   }

   public List<String> a(m var1, String var2, cj var3) {
      List<String> snowman = Lists.newArrayList();
      if (snowman.startsWith("/")) {
         snowman = snowman.substring(1);
         boolean snowmanx = !snowman.contains(" ");
         List<String> snowmanxx = this.b.a(snowman, snowman, snowman);
         if (snowmanxx != null) {
            for (String snowmanxxx : snowmanxx) {
               if (snowmanx) {
                  snowman.add("/" + snowmanxxx);
               } else {
                  snowman.add(snowmanxxx);
               }
            }
         }

         return snowman;
      } else {
         String[] snowmanx = snowman.split(" ", -1);
         String snowmanxx = snowmanx[snowmanx.length - 1];

         for (String snowmanxxxx : this.v.f()) {
            if (i.a(snowmanxx, snowmanxxxx)) {
               snowman.add(snowmanxxxx);
            }
         }

         return snowman;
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
      k.info(snowman.c());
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
      this.I = snowman;
   }

   public boolean T() {
      return this.I != null;
   }

   public String U() {
      return this.J;
   }

   public void j(String var1) {
      this.J = snowman;
   }

   public void k(String var1) {
      this.K = snowman;
   }

   public String V() {
      return this.K;
   }

   public void a(KeyPair var1) {
      this.H = snowman;
   }

   public void a(oj var1) {
      for (int snowman = 0; snowman < this.d.length; snowman++) {
         adm snowmanx = this.d[snowman];
         if (snowmanx != null) {
            if (snowmanx.P().t()) {
               snowmanx.P().a(oj.d);
               snowmanx.a(true, true);
            } else if (this.T()) {
               snowmanx.P().a(snowman);
               snowmanx.a(snowmanx.aa() != oj.a, true);
            } else {
               snowmanx.P().a(snowman);
               snowmanx.a(this.W(), this.A);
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
      this.L = snowman;
   }

   public void c(boolean var1) {
      this.M = snowman;
   }

   public atr Y() {
      return this.m;
   }

   public void aa() {
      this.N = true;
      this.Y().d();

      for (int snowman = 0; snowman < this.d.length; snowman++) {
         le snowmanx = this.d[snowman];
         if (snowmanx != null) {
            snowmanx.o();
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
      this.O = snowman;
      this.P = snowman;
   }

   @Override
   public void a(or var1) {
      snowman.a("whitelist_enabled", false);
      snowman.a("whitelist_count", 0);
      if (this.v != null) {
         snowman.a("players_current", this.I());
         snowman.a("players_max", this.J());
         snowman.a("players_seen", this.v.q().length);
      }

      snowman.a("uses_auth", this.z);
      snowman.a("gui_state", this.as() ? "enabled" : "disabled");
      snowman.a("run_time", (az() - snowman.g()) / 60L * 1000L);
      snowman.a("avg_tick_ms", (int)(ns.a(this.h) * 1.0E-6));
      int snowman = 0;
      if (this.d != null) {
         for (int snowmanx = 0; snowmanx < this.d.length; snowmanx++) {
            if (this.d[snowmanx] != null) {
               le snowmanxx = this.d[snowmanx];
               ato snowmanxxx = snowmanxx.P();
               snowman.a("world[" + snowman + "][dimension]", snowmanxx.t.q());
               snowman.a("world[" + snowman + "][mode]", snowmanxxx.r());
               snowman.a("world[" + snowman + "][difficulty]", snowmanxx.aa());
               snowman.a("world[" + snowman + "][hardcore]", snowmanxxx.t());
               snowman.a("world[" + snowman + "][generator_name]", snowmanxxx.u().a());
               snowman.a("world[" + snowman + "][generator_version]", snowmanxxx.u().d());
               snowman.a("world[" + snowman + "][height]", this.F);
               snowman.a("world[" + snowman + "][chunks_loaded]", snowmanxx.N().g());
               snowman++;
            }
         }
      }

      snowman.a("worlds", snowman);
   }

   @Override
   public void b(or var1) {
      snowman.b("singleplayer", this.T());
      snowman.b("server_brand", this.getServerModName());
      snowman.b("gui_supported", GraphicsEnvironment.isHeadless() ? "headless" : "supported");
      snowman.b("dedicated", this.ae());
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
      this.z = snowman;
   }

   public boolean ag() {
      return this.A;
   }

   public void e(boolean var1) {
      this.A = snowman;
   }

   public boolean ah() {
      return this.B;
   }

   public abstract boolean ai();

   public void f(boolean var1) {
      this.B = snowman;
   }

   public boolean aj() {
      return this.C;
   }

   public void g(boolean var1) {
      this.C = snowman;
   }

   public boolean ak() {
      return this.D;
   }

   public void h(boolean var1) {
      this.D = snowman;
   }

   public abstract boolean al();

   public String am() {
      return this.E;
   }

   public void l(String var1) {
      this.E = snowman;
   }

   public int an() {
      return this.F;
   }

   public void c(int var1) {
      this.F = snowman;
   }

   public boolean ao() {
      return this.x;
   }

   public lx ap() {
      return this.v;
   }

   public void a(lx var1) {
      this.v = snowman;
   }

   public void a(adp.a var1) {
      for (int snowman = 0; snowman < this.d.length; snowman++) {
         N().d[snowman].P().a(snowman);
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
      this.G = snowman;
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
      for (le snowman : this.d) {
         if (snowman != null) {
            pk snowmanx = snowman.a(snowman);
            if (snowmanx != null) {
               return snowmanx;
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
      Validate.notNull(snowman);
      if (!this.aJ() && !this.ao()) {
         ListenableFutureTask<V> snowman = ListenableFutureTask.create(snowman);
         synchronized (this.j) {
            this.j.add(snowman);
            return snowman;
         }
      } else {
         try {
            return Futures.immediateFuture(snowman.call());
         } catch (Exception var6) {
            return Futures.immediateFailedCheckedFuture(var6);
         }
      }
   }

   @Override
   public ListenableFuture<Object> a(Runnable var1) {
      Validate.notNull(snowman);
      return this.a(Executors.callable(snowman));
   }

   @Override
   public boolean aJ() {
      return Thread.currentThread() == this.aa;
   }

   public int aK() {
      return 256;
   }
}
