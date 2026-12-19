import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;

public class ato {
   public static final oj a = oj.c;
   private long b;
   private adr c = adr.b;
   private String d = "";
   private int e;
   private int f;
   private int g;
   private long h;
   private long i;
   private long j;
   private long k;
   private dn l;
   private int m;
   private String n;
   private int o;
   private int p;
   private boolean q;
   private int r;
   private boolean s;
   private int t;
   private adp.a u;
   private boolean v;
   private boolean w;
   private boolean x;
   private boolean y;
   private oj z;
   private boolean A;
   private double B = 0.0;
   private double C = 0.0;
   private double D = 6.0E7;
   private long E = 0L;
   private double F = 0.0;
   private double G = 5.0;
   private double H = 0.2;
   private int I = 5;
   private int J = 15;
   private adk K = new adk();

   protected ato() {
   }

   public ato(dn var1) {
      this.b = snowman.g("RandomSeed");
      if (snowman.b("generatorName", 8)) {
         String snowman = snowman.j("generatorName");
         this.c = adr.a(snowman);
         if (this.c == null) {
            this.c = adr.b;
         } else if (this.c.f()) {
            int snowmanx = 0;
            if (snowman.b("generatorVersion", 99)) {
               snowmanx = snowman.f("generatorVersion");
            }

            this.c = this.c.a(snowmanx);
         }

         if (snowman.b("generatorOptions", 8)) {
            this.d = snowman.j("generatorOptions");
         }
      }

      this.u = adp.a.a(snowman.f("GameType"));
      if (snowman.b("MapFeatures", 99)) {
         this.v = snowman.n("MapFeatures");
      } else {
         this.v = true;
      }

      this.e = snowman.f("SpawnX");
      this.f = snowman.f("SpawnY");
      this.g = snowman.f("SpawnZ");
      this.h = snowman.g("Time");
      if (snowman.b("DayTime", 99)) {
         this.i = snowman.g("DayTime");
      } else {
         this.i = this.h;
      }

      this.j = snowman.g("LastPlayed");
      this.k = snowman.g("SizeOnDisk");
      this.n = snowman.j("LevelName");
      this.o = snowman.f("version");
      this.p = snowman.f("clearWeatherTime");
      this.r = snowman.f("rainTime");
      this.q = snowman.n("raining");
      this.t = snowman.f("thunderTime");
      this.s = snowman.n("thundering");
      this.w = snowman.n("hardcore");
      if (snowman.b("initialized", 99)) {
         this.y = snowman.n("initialized");
      } else {
         this.y = true;
      }

      if (snowman.b("allowCommands", 99)) {
         this.x = snowman.n("allowCommands");
      } else {
         this.x = this.u == adp.a.c;
      }

      if (snowman.b("Player", 10)) {
         this.l = snowman.m("Player");
         this.m = this.l.f("Dimension");
      }

      if (snowman.b("GameRules", 10)) {
         this.K.a(snowman.m("GameRules"));
      }

      if (snowman.b("Difficulty", 99)) {
         this.z = oj.a(snowman.d("Difficulty"));
      }

      if (snowman.b("DifficultyLocked", 1)) {
         this.A = snowman.n("DifficultyLocked");
      }

      if (snowman.b("BorderCenterX", 99)) {
         this.B = snowman.i("BorderCenterX");
      }

      if (snowman.b("BorderCenterZ", 99)) {
         this.C = snowman.i("BorderCenterZ");
      }

      if (snowman.b("BorderSize", 99)) {
         this.D = snowman.i("BorderSize");
      }

      if (snowman.b("BorderSizeLerpTime", 99)) {
         this.E = snowman.g("BorderSizeLerpTime");
      }

      if (snowman.b("BorderSizeLerpTarget", 99)) {
         this.F = snowman.i("BorderSizeLerpTarget");
      }

      if (snowman.b("BorderSafeZone", 99)) {
         this.G = snowman.i("BorderSafeZone");
      }

      if (snowman.b("BorderDamagePerBlock", 99)) {
         this.H = snowman.i("BorderDamagePerBlock");
      }

      if (snowman.b("BorderWarningBlocks", 99)) {
         this.I = snowman.f("BorderWarningBlocks");
      }

      if (snowman.b("BorderWarningTime", 99)) {
         this.J = snowman.f("BorderWarningTime");
      }
   }

   public ato(adp var1, String var2) {
      this.a(snowman);
      this.n = snowman;
      this.z = a;
      this.y = false;
   }

   public void a(adp var1) {
      this.b = snowman.d();
      this.u = snowman.e();
      this.v = snowman.g();
      this.w = snowman.f();
      this.c = snowman.h();
      this.d = snowman.j();
      this.x = snowman.i();
   }

   public ato(ato var1) {
      this.b = snowman.b;
      this.c = snowman.c;
      this.d = snowman.d;
      this.u = snowman.u;
      this.v = snowman.v;
      this.e = snowman.e;
      this.f = snowman.f;
      this.g = snowman.g;
      this.h = snowman.h;
      this.i = snowman.i;
      this.j = snowman.j;
      this.k = snowman.k;
      this.l = snowman.l;
      this.m = snowman.m;
      this.n = snowman.n;
      this.o = snowman.o;
      this.r = snowman.r;
      this.q = snowman.q;
      this.t = snowman.t;
      this.s = snowman.s;
      this.w = snowman.w;
      this.x = snowman.x;
      this.y = snowman.y;
      this.K = snowman.K;
      this.z = snowman.z;
      this.A = snowman.A;
      this.B = snowman.B;
      this.C = snowman.C;
      this.D = snowman.D;
      this.E = snowman.E;
      this.F = snowman.F;
      this.G = snowman.G;
      this.H = snowman.H;
      this.J = snowman.J;
      this.I = snowman.I;
   }

   public dn a() {
      dn snowman = new dn();
      this.a(snowman, this.l);
      return snowman;
   }

   public dn a(dn var1) {
      dn snowman = new dn();
      this.a(snowman, snowman);
      return snowman;
   }

   private void a(dn var1, dn var2) {
      snowman.a("RandomSeed", this.b);
      snowman.a("generatorName", this.c.a());
      snowman.a("generatorVersion", this.c.d());
      snowman.a("generatorOptions", this.d);
      snowman.a("GameType", this.u.a());
      snowman.a("MapFeatures", this.v);
      snowman.a("SpawnX", this.e);
      snowman.a("SpawnY", this.f);
      snowman.a("SpawnZ", this.g);
      snowman.a("Time", this.h);
      snowman.a("DayTime", this.i);
      snowman.a("SizeOnDisk", this.k);
      snowman.a("LastPlayed", MinecraftServer.az());
      snowman.a("LevelName", this.n);
      snowman.a("version", this.o);
      snowman.a("clearWeatherTime", this.p);
      snowman.a("rainTime", this.r);
      snowman.a("raining", this.q);
      snowman.a("thunderTime", this.t);
      snowman.a("thundering", this.s);
      snowman.a("hardcore", this.w);
      snowman.a("allowCommands", this.x);
      snowman.a("initialized", this.y);
      snowman.a("BorderCenterX", this.B);
      snowman.a("BorderCenterZ", this.C);
      snowman.a("BorderSize", this.D);
      snowman.a("BorderSizeLerpTime", this.E);
      snowman.a("BorderSafeZone", this.G);
      snowman.a("BorderDamagePerBlock", this.H);
      snowman.a("BorderSizeLerpTarget", this.F);
      snowman.a("BorderWarningBlocks", (double)this.I);
      snowman.a("BorderWarningTime", (double)this.J);
      if (this.z != null) {
         snowman.a("Difficulty", (byte)this.z.a());
      }

      snowman.a("DifficultyLocked", this.A);
      snowman.a("GameRules", this.K.a());
      if (snowman != null) {
         snowman.a("Player", snowman);
      }
   }

   public long b() {
      return this.b;
   }

   public int c() {
      return this.e;
   }

   public int d() {
      return this.f;
   }

   public int e() {
      return this.g;
   }

   public long f() {
      return this.h;
   }

   public long g() {
      return this.i;
   }

   public long h() {
      return this.k;
   }

   public dn i() {
      return this.l;
   }

   public void a(int var1) {
      this.e = snowman;
   }

   public void b(int var1) {
      this.f = snowman;
   }

   public void c(int var1) {
      this.g = snowman;
   }

   public void b(long var1) {
      this.h = snowman;
   }

   public void c(long var1) {
      this.i = snowman;
   }

   public void a(cj var1) {
      this.e = snowman.n();
      this.f = snowman.o();
      this.g = snowman.p();
   }

   public String k() {
      return this.n;
   }

   public void a(String var1) {
      this.n = snowman;
   }

   public int l() {
      return this.o;
   }

   public void e(int var1) {
      this.o = snowman;
   }

   public long m() {
      return this.j;
   }

   public int A() {
      return this.p;
   }

   public void i(int var1) {
      this.p = snowman;
   }

   public boolean n() {
      return this.s;
   }

   public void a(boolean var1) {
      this.s = snowman;
   }

   public int o() {
      return this.t;
   }

   public void f(int var1) {
      this.t = snowman;
   }

   public boolean p() {
      return this.q;
   }

   public void b(boolean var1) {
      this.q = snowman;
   }

   public int q() {
      return this.r;
   }

   public void g(int var1) {
      this.r = snowman;
   }

   public adp.a r() {
      return this.u;
   }

   public boolean s() {
      return this.v;
   }

   public void f(boolean var1) {
      this.v = snowman;
   }

   public void a(adp.a var1) {
      this.u = snowman;
   }

   public boolean t() {
      return this.w;
   }

   public void g(boolean var1) {
      this.w = snowman;
   }

   public adr u() {
      return this.c;
   }

   public void a(adr var1) {
      this.c = snowman;
   }

   public String B() {
      return this.d;
   }

   public boolean v() {
      return this.x;
   }

   public void c(boolean var1) {
      this.x = snowman;
   }

   public boolean w() {
      return this.y;
   }

   public void d(boolean var1) {
      this.y = snowman;
   }

   public adk x() {
      return this.K;
   }

   public double C() {
      return this.B;
   }

   public double D() {
      return this.C;
   }

   public double E() {
      return this.D;
   }

   public void a(double var1) {
      this.D = snowman;
   }

   public long F() {
      return this.E;
   }

   public void e(long var1) {
      this.E = snowman;
   }

   public double G() {
      return this.F;
   }

   public void b(double var1) {
      this.F = snowman;
   }

   public void c(double var1) {
      this.C = snowman;
   }

   public void d(double var1) {
      this.B = snowman;
   }

   public double H() {
      return this.G;
   }

   public void e(double var1) {
      this.G = snowman;
   }

   public double I() {
      return this.H;
   }

   public void f(double var1) {
      this.H = snowman;
   }

   public int J() {
      return this.I;
   }

   public int K() {
      return this.J;
   }

   public void j(int var1) {
      this.I = snowman;
   }

   public void k(int var1) {
      this.J = snowman;
   }

   public oj y() {
      return this.z;
   }

   public void a(oj var1) {
      this.z = snowman;
   }

   public boolean z() {
      return this.A;
   }

   public void e(boolean var1) {
      this.A = snowman;
   }

   public void a(c var1) {
      snowman.a("Level seed", new Callable<String>() {
         public String a() throws Exception {
            return String.valueOf(ato.this.b());
         }
      });
      snowman.a("Level generator", new Callable<String>() {
         public String a() throws Exception {
            return String.format("ID %02d - %s, ver %d. Features enabled: %b", ato.this.c.g(), ato.this.c.a(), ato.this.c.d(), ato.this.v);
         }
      });
      snowman.a("Level generator options", new Callable<String>() {
         public String a() throws Exception {
            return ato.this.d;
         }
      });
      snowman.a("Level spawn location", new Callable<String>() {
         public String a() throws Exception {
            return c.a(ato.this.e, ato.this.f, ato.this.g);
         }
      });
      snowman.a("Level time", new Callable<String>() {
         public String a() throws Exception {
            return String.format("%d game time, %d day time", ato.this.h, ato.this.i);
         }
      });
      snowman.a("Level dimension", new Callable<String>() {
         public String a() throws Exception {
            return String.valueOf(ato.this.m);
         }
      });
      snowman.a("Level storage version", new Callable<String>() {
         public String a() throws Exception {
            String snowman = "Unknown?";

            try {
               switch (ato.this.o) {
                  case 19132:
                     snowman = "McRegion";
                     break;
                  case 19133:
                     snowman = "Anvil";
               }
            } catch (Throwable var3) {
            }

            return String.format("0x%05X - %s", ato.this.o, snowman);
         }
      });
      snowman.a("Level weather", new Callable<String>() {
         public String a() throws Exception {
            return String.format("Rain time: %d (now: %b), thunder time: %d (now: %b)", ato.this.r, ato.this.q, ato.this.t, ato.this.s);
         }
      });
      snowman.a("Level game mode", new Callable<String>() {
         public String a() throws Exception {
            return String.format("Game mode: %s (ID %d). Hardcore: %b. Cheats: %b", ato.this.u.b(), ato.this.u.a(), ato.this.w, ato.this.x);
         }
      });
   }
}
