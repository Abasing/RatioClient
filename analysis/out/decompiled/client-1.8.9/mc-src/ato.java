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
      this.b = ☃.g("RandomSeed");
      if (☃.b("generatorName", 8)) {
         String ☃ = ☃.j("generatorName");
         this.c = adr.a(☃);
         if (this.c == null) {
            this.c = adr.b;
         } else if (this.c.f()) {
            int ☃x = 0;
            if (☃.b("generatorVersion", 99)) {
               ☃x = ☃.f("generatorVersion");
            }

            this.c = this.c.a(☃x);
         }

         if (☃.b("generatorOptions", 8)) {
            this.d = ☃.j("generatorOptions");
         }
      }

      this.u = adp.a.a(☃.f("GameType"));
      if (☃.b("MapFeatures", 99)) {
         this.v = ☃.n("MapFeatures");
      } else {
         this.v = true;
      }

      this.e = ☃.f("SpawnX");
      this.f = ☃.f("SpawnY");
      this.g = ☃.f("SpawnZ");
      this.h = ☃.g("Time");
      if (☃.b("DayTime", 99)) {
         this.i = ☃.g("DayTime");
      } else {
         this.i = this.h;
      }

      this.j = ☃.g("LastPlayed");
      this.k = ☃.g("SizeOnDisk");
      this.n = ☃.j("LevelName");
      this.o = ☃.f("version");
      this.p = ☃.f("clearWeatherTime");
      this.r = ☃.f("rainTime");
      this.q = ☃.n("raining");
      this.t = ☃.f("thunderTime");
      this.s = ☃.n("thundering");
      this.w = ☃.n("hardcore");
      if (☃.b("initialized", 99)) {
         this.y = ☃.n("initialized");
      } else {
         this.y = true;
      }

      if (☃.b("allowCommands", 99)) {
         this.x = ☃.n("allowCommands");
      } else {
         this.x = this.u == adp.a.c;
      }

      if (☃.b("Player", 10)) {
         this.l = ☃.m("Player");
         this.m = this.l.f("Dimension");
      }

      if (☃.b("GameRules", 10)) {
         this.K.a(☃.m("GameRules"));
      }

      if (☃.b("Difficulty", 99)) {
         this.z = oj.a(☃.d("Difficulty"));
      }

      if (☃.b("DifficultyLocked", 1)) {
         this.A = ☃.n("DifficultyLocked");
      }

      if (☃.b("BorderCenterX", 99)) {
         this.B = ☃.i("BorderCenterX");
      }

      if (☃.b("BorderCenterZ", 99)) {
         this.C = ☃.i("BorderCenterZ");
      }

      if (☃.b("BorderSize", 99)) {
         this.D = ☃.i("BorderSize");
      }

      if (☃.b("BorderSizeLerpTime", 99)) {
         this.E = ☃.g("BorderSizeLerpTime");
      }

      if (☃.b("BorderSizeLerpTarget", 99)) {
         this.F = ☃.i("BorderSizeLerpTarget");
      }

      if (☃.b("BorderSafeZone", 99)) {
         this.G = ☃.i("BorderSafeZone");
      }

      if (☃.b("BorderDamagePerBlock", 99)) {
         this.H = ☃.i("BorderDamagePerBlock");
      }

      if (☃.b("BorderWarningBlocks", 99)) {
         this.I = ☃.f("BorderWarningBlocks");
      }

      if (☃.b("BorderWarningTime", 99)) {
         this.J = ☃.f("BorderWarningTime");
      }
   }

   public ato(adp var1, String var2) {
      this.a(☃);
      this.n = ☃;
      this.z = a;
      this.y = false;
   }

   public void a(adp var1) {
      this.b = ☃.d();
      this.u = ☃.e();
      this.v = ☃.g();
      this.w = ☃.f();
      this.c = ☃.h();
      this.d = ☃.j();
      this.x = ☃.i();
   }

   public ato(ato var1) {
      this.b = ☃.b;
      this.c = ☃.c;
      this.d = ☃.d;
      this.u = ☃.u;
      this.v = ☃.v;
      this.e = ☃.e;
      this.f = ☃.f;
      this.g = ☃.g;
      this.h = ☃.h;
      this.i = ☃.i;
      this.j = ☃.j;
      this.k = ☃.k;
      this.l = ☃.l;
      this.m = ☃.m;
      this.n = ☃.n;
      this.o = ☃.o;
      this.r = ☃.r;
      this.q = ☃.q;
      this.t = ☃.t;
      this.s = ☃.s;
      this.w = ☃.w;
      this.x = ☃.x;
      this.y = ☃.y;
      this.K = ☃.K;
      this.z = ☃.z;
      this.A = ☃.A;
      this.B = ☃.B;
      this.C = ☃.C;
      this.D = ☃.D;
      this.E = ☃.E;
      this.F = ☃.F;
      this.G = ☃.G;
      this.H = ☃.H;
      this.J = ☃.J;
      this.I = ☃.I;
   }

   public dn a() {
      dn ☃ = new dn();
      this.a(☃, this.l);
      return ☃;
   }

   public dn a(dn var1) {
      dn ☃ = new dn();
      this.a(☃, ☃);
      return ☃;
   }

   private void a(dn var1, dn var2) {
      ☃.a("RandomSeed", this.b);
      ☃.a("generatorName", this.c.a());
      ☃.a("generatorVersion", this.c.d());
      ☃.a("generatorOptions", this.d);
      ☃.a("GameType", this.u.a());
      ☃.a("MapFeatures", this.v);
      ☃.a("SpawnX", this.e);
      ☃.a("SpawnY", this.f);
      ☃.a("SpawnZ", this.g);
      ☃.a("Time", this.h);
      ☃.a("DayTime", this.i);
      ☃.a("SizeOnDisk", this.k);
      ☃.a("LastPlayed", MinecraftServer.az());
      ☃.a("LevelName", this.n);
      ☃.a("version", this.o);
      ☃.a("clearWeatherTime", this.p);
      ☃.a("rainTime", this.r);
      ☃.a("raining", this.q);
      ☃.a("thunderTime", this.t);
      ☃.a("thundering", this.s);
      ☃.a("hardcore", this.w);
      ☃.a("allowCommands", this.x);
      ☃.a("initialized", this.y);
      ☃.a("BorderCenterX", this.B);
      ☃.a("BorderCenterZ", this.C);
      ☃.a("BorderSize", this.D);
      ☃.a("BorderSizeLerpTime", this.E);
      ☃.a("BorderSafeZone", this.G);
      ☃.a("BorderDamagePerBlock", this.H);
      ☃.a("BorderSizeLerpTarget", this.F);
      ☃.a("BorderWarningBlocks", (double)this.I);
      ☃.a("BorderWarningTime", (double)this.J);
      if (this.z != null) {
         ☃.a("Difficulty", (byte)this.z.a());
      }

      ☃.a("DifficultyLocked", this.A);
      ☃.a("GameRules", this.K.a());
      if (☃ != null) {
         ☃.a("Player", ☃);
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
      this.e = ☃;
   }

   public void b(int var1) {
      this.f = ☃;
   }

   public void c(int var1) {
      this.g = ☃;
   }

   public void b(long var1) {
      this.h = ☃;
   }

   public void c(long var1) {
      this.i = ☃;
   }

   public void a(cj var1) {
      this.e = ☃.n();
      this.f = ☃.o();
      this.g = ☃.p();
   }

   public String k() {
      return this.n;
   }

   public void a(String var1) {
      this.n = ☃;
   }

   public int l() {
      return this.o;
   }

   public void e(int var1) {
      this.o = ☃;
   }

   public long m() {
      return this.j;
   }

   public int A() {
      return this.p;
   }

   public void i(int var1) {
      this.p = ☃;
   }

   public boolean n() {
      return this.s;
   }

   public void a(boolean var1) {
      this.s = ☃;
   }

   public int o() {
      return this.t;
   }

   public void f(int var1) {
      this.t = ☃;
   }

   public boolean p() {
      return this.q;
   }

   public void b(boolean var1) {
      this.q = ☃;
   }

   public int q() {
      return this.r;
   }

   public void g(int var1) {
      this.r = ☃;
   }

   public adp.a r() {
      return this.u;
   }

   public boolean s() {
      return this.v;
   }

   public void f(boolean var1) {
      this.v = ☃;
   }

   public void a(adp.a var1) {
      this.u = ☃;
   }

   public boolean t() {
      return this.w;
   }

   public void g(boolean var1) {
      this.w = ☃;
   }

   public adr u() {
      return this.c;
   }

   public void a(adr var1) {
      this.c = ☃;
   }

   public String B() {
      return this.d;
   }

   public boolean v() {
      return this.x;
   }

   public void c(boolean var1) {
      this.x = ☃;
   }

   public boolean w() {
      return this.y;
   }

   public void d(boolean var1) {
      this.y = ☃;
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
      this.D = ☃;
   }

   public long F() {
      return this.E;
   }

   public void e(long var1) {
      this.E = ☃;
   }

   public double G() {
      return this.F;
   }

   public void b(double var1) {
      this.F = ☃;
   }

   public void c(double var1) {
      this.C = ☃;
   }

   public void d(double var1) {
      this.B = ☃;
   }

   public double H() {
      return this.G;
   }

   public void e(double var1) {
      this.G = ☃;
   }

   public double I() {
      return this.H;
   }

   public void f(double var1) {
      this.H = ☃;
   }

   public int J() {
      return this.I;
   }

   public int K() {
      return this.J;
   }

   public void j(int var1) {
      this.I = ☃;
   }

   public void k(int var1) {
      this.J = ☃;
   }

   public oj y() {
      return this.z;
   }

   public void a(oj var1) {
      this.z = ☃;
   }

   public boolean z() {
      return this.A;
   }

   public void e(boolean var1) {
      this.A = ☃;
   }

   public void a(c var1) {
      ☃.a("Level seed", new Callable<String>() {
         public String a() throws Exception {
            return String.valueOf(ato.this.b());
         }
      });
      ☃.a("Level generator", new Callable<String>() {
         public String a() throws Exception {
            return String.format("ID %02d - %s, ver %d. Features enabled: %b", ato.this.c.g(), ato.this.c.a(), ato.this.c.d(), ato.this.v);
         }
      });
      ☃.a("Level generator options", new Callable<String>() {
         public String a() throws Exception {
            return ato.this.d;
         }
      });
      ☃.a("Level spawn location", new Callable<String>() {
         public String a() throws Exception {
            return c.a(ato.this.e, ato.this.f, ato.this.g);
         }
      });
      ☃.a("Level time", new Callable<String>() {
         public String a() throws Exception {
            return String.format("%d game time, %d day time", ato.this.h, ato.this.i);
         }
      });
      ☃.a("Level dimension", new Callable<String>() {
         public String a() throws Exception {
            return String.valueOf(ato.this.m);
         }
      });
      ☃.a("Level storage version", new Callable<String>() {
         public String a() throws Exception {
            String ☃ = "Unknown?";

            try {
               switch (ato.this.o) {
                  case 19132:
                     ☃ = "McRegion";
                     break;
                  case 19133:
                     ☃ = "Anvil";
               }
            } catch (Throwable var3) {
            }

            return String.format("0x%05X - %s", ato.this.o, ☃);
         }
      });
      ☃.a("Level weather", new Callable<String>() {
         public String a() throws Exception {
            return String.format("Rain time: %d (now: %b), thunder time: %d (now: %b)", ato.this.r, ato.this.q, ato.this.t, ato.this.s);
         }
      });
      ☃.a("Level game mode", new Callable<String>() {
         public String a() throws Exception {
            return String.format("Game mode: %s (ID %d). Hardcore: %b. Cheats: %b", ato.this.u.b(), ato.this.u.a(), ato.this.w, ato.this.x);
         }
      });
   }
}
