import java.util.List;
import java.util.Random;

public class afh {
   private static final jy a = new jy("air");
   public static final co<jy, afh> c = new co<>(a);
   public static final ct<alz> d = new ct<>();
   private yz b;
   public static final afh.b e = new afh.b("stone", 1.0F, 1.0F);
   public static final afh.b f = new afh.b("wood", 1.0F, 1.0F);
   public static final afh.b g = new afh.b("gravel", 1.0F, 1.0F);
   public static final afh.b h = new afh.b("grass", 1.0F, 1.0F);
   public static final afh.b i = new afh.b("stone", 1.0F, 1.0F);
   public static final afh.b j = new afh.b("stone", 1.0F, 1.5F);
   public static final afh.b k = new afh.b("stone", 1.0F, 1.0F) {
      @Override
      public String a() {
         return "dig.glass";
      }

      @Override
      public String b() {
         return "step.stone";
      }
   };
   public static final afh.b l = new afh.b("cloth", 1.0F, 1.0F);
   public static final afh.b m = new afh.b("sand", 1.0F, 1.0F);
   public static final afh.b n = new afh.b("snow", 1.0F, 1.0F);
   public static final afh.b o = new afh.b("ladder", 1.0F, 1.0F) {
      @Override
      public String a() {
         return "dig.wood";
      }
   };
   public static final afh.b p = new afh.b("anvil", 0.3F, 1.0F) {
      @Override
      public String a() {
         return "dig.stone";
      }

      @Override
      public String b() {
         return "random.anvil_land";
      }
   };
   public static final afh.b q = new afh.b("slime", 1.0F, 1.0F) {
      @Override
      public String a() {
         return "mob.slime.big";
      }

      @Override
      public String b() {
         return "mob.slime.big";
      }

      @Override
      public String c() {
         return "mob.slime.small";
      }
   };
   protected boolean r;
   protected int s;
   protected boolean t;
   protected int u;
   protected boolean v;
   protected float w;
   protected float x;
   protected boolean y = true;
   protected boolean z;
   protected boolean A;
   protected double B;
   protected double C;
   protected double D;
   protected double E;
   protected double F;
   protected double G;
   public afh.b H = e;
   public float I = 1.0F;
   protected final arm J;
   protected final arn K;
   public float L = 0.6F;
   protected final ama M;
   private alz N;
   private String O;

   public static int a(afh var0) {
      return c.b(snowman);
   }

   public static int f(alz var0) {
      afh snowman = snowman.c();
      return a(snowman) + (snowman.c(snowman) << 12);
   }

   public static afh c(int var0) {
      return c.a(snowman);
   }

   public static alz d(int var0) {
      int snowman = snowman & 4095;
      int snowmanx = snowman >> 12 & 15;
      return c(snowman).a(snowmanx);
   }

   public static afh a(zw var0) {
      return snowman instanceof yo ? ((yo)snowman).d() : null;
   }

   public static afh b(String var0) {
      jy snowman = new jy(snowman);
      if (c.d(snowman)) {
         return c.a(snowman);
      } else {
         try {
            return c.a(Integer.parseInt(snowman));
         } catch (NumberFormatException var3) {
            return null;
         }
      }
   }

   public boolean o() {
      return this.r;
   }

   public int p() {
      return this.s;
   }

   public boolean q() {
      return this.t;
   }

   public int r() {
      return this.u;
   }

   public boolean s() {
      return this.v;
   }

   public arm t() {
      return this.J;
   }

   public arn g(alz var1) {
      return this.K;
   }

   public alz a(int var1) {
      return this.Q();
   }

   public int c(alz var1) {
      if (snowman != null && !snowman.a().isEmpty()) {
         throw new IllegalArgumentException("Don't know how to convert " + snowman + " back into data...");
      } else {
         return 0;
      }
   }

   public alz a(alz var1, adq var2, cj var3) {
      return snowman;
   }

   public afh(arm var1, arn var2) {
      this.J = snowman;
      this.K = snowman;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.r = this.c();
      this.s = this.c() ? 255 : 0;
      this.t = !snowman.b();
      this.M = this.e();
      this.j(this.M.b());
   }

   protected afh(arm var1) {
      this(snowman, snowman.r());
   }

   protected afh a(afh.b var1) {
      this.H = snowman;
      return this;
   }

   protected afh e(int var1) {
      this.s = snowman;
      return this;
   }

   protected afh a(float var1) {
      this.u = (int)(15.0F * snowman);
      return this;
   }

   protected afh b(float var1) {
      this.x = snowman * 3.0F;
      return this;
   }

   public boolean u() {
      return this.J.c() && this.d();
   }

   public boolean v() {
      return this.J.k() && this.d() && !this.i();
   }

   public boolean w() {
      return this.J.c() && this.d();
   }

   public boolean d() {
      return true;
   }

   public boolean b(adq var1, cj var2) {
      return !this.J.c();
   }

   public int b() {
      return 3;
   }

   public boolean a(adm var1, cj var2) {
      return false;
   }

   protected afh c(float var1) {
      this.w = snowman;
      if (this.x < snowman * 5.0F) {
         this.x = snowman * 5.0F;
      }

      return this;
   }

   protected afh x() {
      this.c(-1.0F);
      return this;
   }

   public float g(adm var1, cj var2) {
      return this.w;
   }

   protected afh a(boolean var1) {
      this.z = snowman;
      return this;
   }

   public boolean y() {
      return this.z;
   }

   public boolean z() {
      return this.A;
   }

   protected final void a(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.B = snowman;
      this.C = snowman;
      this.D = snowman;
      this.E = snowman;
      this.F = snowman;
      this.G = snowman;
   }

   public int c(adq var1, cj var2) {
      afh snowman = snowman.p(snowman).c();
      int snowmanx = snowman.b(snowman, snowman.r());
      if (snowmanx == 0 && snowman instanceof ahh) {
         snowman = snowman.b();
         snowman = snowman.p(snowman).c();
         return snowman.b(snowman, snowman.r());
      } else {
         return snowmanx;
      }
   }

   public boolean a(adq var1, cj var2, cq var3) {
      if (snowman == cq.a && this.C > 0.0) {
         return true;
      } else if (snowman == cq.b && this.F < 1.0) {
         return true;
      } else if (snowman == cq.c && this.D > 0.0) {
         return true;
      } else if (snowman == cq.d && this.G < 1.0) {
         return true;
      } else if (snowman == cq.e && this.B > 0.0) {
         return true;
      } else {
         return snowman == cq.f && this.E < 1.0 ? true : !snowman.p(snowman).c().c();
      }
   }

   public boolean b(adq var1, cj var2, cq var3) {
      return snowman.p(snowman).c().t().a();
   }

   public aug b(adm var1, cj var2) {
      return new aug(snowman.n() + this.B, snowman.o() + this.C, snowman.p() + this.D, snowman.n() + this.E, snowman.o() + this.F, snowman.p() + this.G);
   }

   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      aug snowman = this.a(snowman, snowman, snowman);
      if (snowman != null && snowman.b(snowman)) {
         snowman.add(snowman);
      }
   }

   public aug a(adm var1, cj var2, alz var3) {
      return new aug(snowman.n() + this.B, snowman.o() + this.C, snowman.p() + this.D, snowman.n() + this.E, snowman.o() + this.F, snowman.p() + this.G);
   }

   public boolean c() {
      return true;
   }

   public boolean a(alz var1, boolean var2) {
      return this.A();
   }

   public boolean A() {
      return true;
   }

   public void a(adm var1, cj var2, alz var3, Random var4) {
      this.b(snowman, snowman, snowman, snowman);
   }

   public void b(adm var1, cj var2, alz var3, Random var4) {
   }

   public void c(adm var1, cj var2, alz var3, Random var4) {
   }

   public void d(adm var1, cj var2, alz var3) {
   }

   public void a(adm var1, cj var2, alz var3, afh var4) {
   }

   public int a(adm var1) {
      return 10;
   }

   public void c(adm var1, cj var2, alz var3) {
   }

   public void b(adm var1, cj var2, alz var3) {
   }

   public int a(Random var1) {
      return 1;
   }

   public zw a(alz var1, Random var2, int var3) {
      return zw.a(this);
   }

   public float a(wn var1, adm var2, cj var3) {
      float snowman = this.g(snowman, snowman);
      if (snowman < 0.0F) {
         return 0.0F;
      } else {
         return !snowman.b(this) ? snowman.a(this) / snowman / 100.0F : snowman.a(this) / snowman / 30.0F;
      }
   }

   public final void b(adm var1, cj var2, alz var3, int var4) {
      this.a(snowman, snowman, snowman, 1.0F, snowman);
   }

   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!snowman.D) {
         int snowman = this.a(snowman, snowman.s);

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            if (!(snowman.s.nextFloat() > snowman)) {
               zw snowmanxx = this.a(snowman, snowman.s, snowman);
               if (snowmanxx != null) {
                  a(snowman, snowman, new zx(snowmanxx, 1, this.a(snowman)));
               }
            }
         }
      }
   }

   public static void a(adm var0, cj var1, zx var2) {
      if (!snowman.D && snowman.Q().b("doTileDrops")) {
         float snowman = 0.5F;
         double snowmanx = snowman.s.nextFloat() * snowman + (1.0F - snowman) * 0.5;
         double snowmanxx = snowman.s.nextFloat() * snowman + (1.0F - snowman) * 0.5;
         double snowmanxxx = snowman.s.nextFloat() * snowman + (1.0F - snowman) * 0.5;
         uz snowmanxxxx = new uz(snowman, snowman.n() + snowmanx, snowman.o() + snowmanxx, snowman.p() + snowmanxxx, snowman);
         snowmanxxxx.p();
         snowman.d(snowmanxxxx);
      }
   }

   protected void b(adm var1, cj var2, int var3) {
      if (!snowman.D) {
         while (snowman > 0) {
            int snowman = pp.a(snowman);
            snowman -= snowman;
            snowman.d(new pp(snowman, snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, snowman));
         }
      }
   }

   public int a(alz var1) {
      return 0;
   }

   public float a(pk var1) {
      return this.x / 5.0F;
   }

   public auh a(adm var1, cj var2, aui var3, aui var4) {
      this.a((adq)snowman, snowman);
      snowman = snowman.b(-snowman.n(), -snowman.o(), -snowman.p());
      snowman = snowman.b(-snowman.n(), -snowman.o(), -snowman.p());
      aui snowman = snowman.a(snowman, this.B);
      aui snowmanx = snowman.a(snowman, this.E);
      aui snowmanxx = snowman.b(snowman, this.C);
      aui snowmanxxx = snowman.b(snowman, this.F);
      aui snowmanxxxx = snowman.c(snowman, this.D);
      aui snowmanxxxxx = snowman.c(snowman, this.G);
      if (!this.a(snowman)) {
         snowman = null;
      }

      if (!this.a(snowmanx)) {
         snowmanx = null;
      }

      if (!this.b(snowmanxx)) {
         snowmanxx = null;
      }

      if (!this.b(snowmanxxx)) {
         snowmanxxx = null;
      }

      if (!this.c(snowmanxxxx)) {
         snowmanxxxx = null;
      }

      if (!this.c(snowmanxxxxx)) {
         snowmanxxxxx = null;
      }

      aui snowmanxxxxxx = null;
      if (snowman != null && (snowmanxxxxxx == null || snowman.g(snowman) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowman;
      }

      if (snowmanx != null && (snowmanxxxxxx == null || snowman.g(snowmanx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanx;
      }

      if (snowmanxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxx;
      }

      if (snowmanxxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxxx;
      }

      if (snowmanxxxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxxxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxxxx;
      }

      if (snowmanxxxxx != null && (snowmanxxxxxx == null || snowman.g(snowmanxxxxx) < snowman.g(snowmanxxxxxx))) {
         snowmanxxxxxx = snowmanxxxxx;
      }

      if (snowmanxxxxxx == null) {
         return null;
      } else {
         cq snowmanxxxxxxx = null;
         if (snowmanxxxxxx == snowman) {
            snowmanxxxxxxx = cq.e;
         }

         if (snowmanxxxxxx == snowmanx) {
            snowmanxxxxxxx = cq.f;
         }

         if (snowmanxxxxxx == snowmanxx) {
            snowmanxxxxxxx = cq.a;
         }

         if (snowmanxxxxxx == snowmanxxx) {
            snowmanxxxxxxx = cq.b;
         }

         if (snowmanxxxxxx == snowmanxxxx) {
            snowmanxxxxxxx = cq.c;
         }

         if (snowmanxxxxxx == snowmanxxxxx) {
            snowmanxxxxxxx = cq.d;
         }

         return new auh(snowmanxxxxxx.b(snowman.n(), snowman.o(), snowman.p()), snowmanxxxxxxx, snowman);
      }
   }

   private boolean a(aui var1) {
      return snowman == null ? false : snowman.b >= this.C && snowman.b <= this.F && snowman.c >= this.D && snowman.c <= this.G;
   }

   private boolean b(aui var1) {
      return snowman == null ? false : snowman.a >= this.B && snowman.a <= this.E && snowman.c >= this.D && snowman.c <= this.G;
   }

   private boolean c(aui var1) {
      return snowman == null ? false : snowman.a >= this.B && snowman.a <= this.E && snowman.b >= this.C && snowman.b <= this.F;
   }

   public void a(adm var1, cj var2, adi var3) {
   }

   public adf m() {
      return adf.a;
   }

   public boolean a(adm var1, cj var2, cq var3, zx var4) {
      return this.b(snowman, snowman, snowman);
   }

   public boolean b(adm var1, cj var2, cq var3) {
      return this.d(snowman, snowman);
   }

   public boolean d(adm var1, cj var2) {
      return snowman.p(snowman).c().J.j();
   }

   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      return false;
   }

   public void a(adm var1, cj var2, pk var3) {
   }

   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.a(snowman);
   }

   public void a(adm var1, cj var2, wn var3) {
   }

   public aui a(adm var1, cj var2, pk var3, aui var4) {
      return snowman;
   }

   public void a(adq var1, cj var2) {
   }

   public final double B() {
      return this.B;
   }

   public final double C() {
      return this.E;
   }

   public final double D() {
      return this.C;
   }

   public final double E() {
      return this.F;
   }

   public final double F() {
      return this.D;
   }

   public final double G() {
      return this.G;
   }

   public int H() {
      return 16777215;
   }

   public int h(alz var1) {
      return 16777215;
   }

   public int a(adq var1, cj var2, int var3) {
      return 16777215;
   }

   public final int d(adq var1, cj var2) {
      return this.a(snowman, snowman, 0);
   }

   public int a(adq var1, cj var2, alz var3, cq var4) {
      return 0;
   }

   public boolean i() {
      return false;
   }

   public void a(adm var1, cj var2, alz var3, pk var4) {
   }

   public int b(adq var1, cj var2, alz var3, cq var4) {
      return 0;
   }

   public void j() {
   }

   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      snowman.b(na.ab[a(this)]);
      snowman.a(0.025F);
      if (this.I() && ack.e(snowman)) {
         zx snowman = this.i(snowman);
         if (snowman != null) {
            a(snowman, snowman, snowman);
         }
      } else {
         int snowman = ack.f(snowman);
         this.b(snowman, snowman, snowman, snowman);
      }
   }

   protected boolean I() {
      return this.d() && !this.A;
   }

   protected zx i(alz var1) {
      int snowman = 0;
      zw snowmanx = zw.a(this);
      if (snowmanx != null && snowmanx.k()) {
         snowman = this.c(snowman);
      }

      return new zx(snowmanx, 1, snowman);
   }

   public int a(int var1, Random var2) {
      return this.a(snowman);
   }

   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
   }

   public boolean g() {
      return !this.J.a() && !this.J.d();
   }

   public afh c(String var1) {
      this.O = snowman;
      return this;
   }

   public String f() {
      return di.a(this.a() + ".name");
   }

   public String a() {
      return "tile." + this.O;
   }

   public boolean a(adm var1, cj var2, alz var3, int var4, int var5) {
      return false;
   }

   public boolean J() {
      return this.y;
   }

   protected afh K() {
      this.y = false;
      return this;
   }

   public int k() {
      return this.J.m();
   }

   public float h() {
      return this.u() ? 0.2F : 1.0F;
   }

   public void a(adm var1, cj var2, pk var3, float var4) {
      snowman.e(snowman, 1.0F);
   }

   public void a(adm var1, pk var2) {
      snowman.w = 0.0;
   }

   public zw c(adm var1, cj var2) {
      return zw.a(this);
   }

   public int j(adm var1, cj var2) {
      return this.a(snowman.p(snowman));
   }

   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, 0));
   }

   public yz L() {
      return this.b;
   }

   public afh a(yz var1) {
      this.b = snowman;
      return this;
   }

   public void a(adm var1, cj var2, alz var3, wn var4) {
   }

   public void k(adm var1, cj var2) {
   }

   public boolean M() {
      return false;
   }

   public boolean N() {
      return true;
   }

   public boolean a(adi var1) {
      return true;
   }

   public boolean b(afh var1) {
      return this == snowman;
   }

   public static boolean a(afh var0, afh var1) {
      if (snowman == null || snowman == null) {
         return false;
      } else {
         return snowman == snowman ? true : snowman.b(snowman);
      }
   }

   public boolean O() {
      return false;
   }

   public int l(adm var1, cj var2) {
      return 0;
   }

   public alz b(alz var1) {
      return snowman;
   }

   protected ama e() {
      return new ama(this);
   }

   public ama P() {
      return this.M;
   }

   protected final void j(alz var1) {
      this.N = snowman;
   }

   public final alz Q() {
      return this.N;
   }

   public afh.a R() {
      return afh.a.a;
   }

   @Override
   public String toString() {
      return "Block{" + c.c(this) + "}";
   }

   public static void S() {
      a(0, a, new aey().c("air"));
      a(1, "stone", new ajy().c(1.5F).b(10.0F).a(i).c("stone"));
      a(2, "grass", new ahe().c(0.6F).a(h).c("grass"));
      a(3, "dirt", new agf().c(0.5F).a(g).c("dirt"));
      afh snowman = new afh(arm.e).c(2.0F).b(10.0F).a(i).c("stonebrick").a(yz.b);
      a(4, "cobblestone", snowman);
      afh snowmanx = new aio().c(2.0F).b(5.0F).a(f).c("wood");
      a(5, "planks", snowmanx);
      a(6, "sapling", new ajj().c(0.0F).a(h).c("sapling"));
      a(7, "bedrock", new afh(arm.e).x().b(6000000.0F).a(i).c("bedrock").K().a(yz.b));
      a(8, "flowing_water", new agl(arm.h).c(100.0F).e(3).c("water").K());
      a(9, "water", new ajw(arm.h).c(100.0F).e(3).c("water").K());
      a(10, "flowing_lava", new agl(arm.i).c(100.0F).a(1.0F).c("lava").K());
      a(11, "lava", new ajw(arm.i).c(100.0F).a(1.0F).c("lava").K());
      a(12, "sand", new ajh().c(0.5F).a(m).c("sand"));
      a(13, "gravel", new ahf().c(0.6F).a(g).c("gravel"));
      a(14, "gold_ore", new aim().c(3.0F).b(5.0F).a(i).c("oreGold"));
      a(15, "iron_ore", new aim().c(3.0F).b(5.0F).a(i).c("oreIron"));
      a(16, "coal_ore", new aim().c(3.0F).b(5.0F).a(i).c("oreCoal"));
      a(17, "log", new ail().c("log"));
      a(18, "leaves", new aik().c("leaves"));
      a(19, "sponge", new ajr().c(0.6F).a(h).c("sponge"));
      a(20, "glass", new ahc(arm.s, false).c(0.3F).a(k).c("glass"));
      a(21, "lapis_ore", new aim().c(3.0F).b(5.0F).a(i).c("oreLapis"));
      a(22, "lapis_block", new afh(arm.f, arn.H).c(3.0F).b(5.0F).a(i).c("blockLapis").a(yz.b));
      a(23, "dispenser", new agg().c(3.5F).a(i).c("dispenser"));
      afh snowmanxx = new aji().a(i).c(0.8F).c("sandStone");
      a(24, "sandstone", snowmanxx);
      a(25, "noteblock", new aii().c(0.8F).c("musicBlock"));
      a(26, "bed", new afg().a(f).c(0.2F).c("bed").K());
      a(27, "golden_rail", new ais().c(0.7F).a(j).c("goldenRail"));
      a(28, "detector_rail", new agc().c(0.7F).a(j).c("detectorRail"));
      a(29, "sticky_piston", new als(true).c("pistonStickyBase"));
      a(30, "web", new ako().e(1).c(4.0F).c("web"));
      a(31, "tallgrass", new akc().c(0.0F).a(h).c("tallgrass"));
      a(32, "deadbush", new agb().c(0.0F).a(h).c("deadbush"));
      a(33, "piston", new als(false).c("pistonBase"));
      a(34, "piston_head", new alt().c("pistonBase"));
      a(35, "wool", new afv(arm.n).c(0.8F).a(l).c("cloth"));
      a(36, "piston_extension", new alv());
      a(37, "yellow_flower", new akt().c(0.0F).a(h).c("flower1"));
      a(38, "red_flower", new aiy().c(0.0F).a(h).c("flower2"));
      afh snowmanxxx = new aia().c(0.0F).a(h).a(0.125F).c("mushroom");
      a(39, "brown_mushroom", snowmanxxx);
      afh snowmanxxxx = new aia().c(0.0F).a(h).c("mushroom");
      a(40, "red_mushroom", snowmanxxxx);
      a(41, "gold_block", new afh(arm.f, arn.F).c(3.0F).b(10.0F).a(j).c("blockGold").a(yz.b));
      a(42, "iron_block", new afh(arm.f, arn.h).c(5.0F).b(10.0F).a(j).c("blockIron").a(yz.b));
      a(43, "double_stone_slab", new agz().c(2.0F).b(10.0F).a(i).c("stoneSlab"));
      a(44, "stone_slab", new ahi().c(2.0F).b(10.0F).a(i).c("stoneSlab"));
      afh snowmanxxxxx = new afh(arm.e, arn.D).c(2.0F).b(10.0F).a(i).c("brick").a(yz.b);
      a(45, "brick_block", snowmanxxxxx);
      a(46, "tnt", new ake().c(0.0F).a(h).c("tnt"));
      a(47, "bookshelf", new afk().c(1.5F).a(f).c("bookshelf"));
      a(48, "mossy_cobblestone", new afh(arm.e).c(2.0F).b(10.0F).a(i).c("stoneMoss").a(yz.b));
      a(49, "obsidian", new aij().c(50.0F).b(2000.0F).a(i).c("obsidian"));
      a(50, "torch", new akf().c(0.0F).a(0.9375F).a(f).c("torch"));
      a(51, "fire", new agv().c(0.0F).a(1.0F).a(l).c("fire").K());
      a(52, "mob_spawner", new ahy().c(5.0F).a(j).c("mobSpawner").K());
      a(53, "oak_stairs", new aju(snowmanx.Q().a(aio.a, aio.a.a)).c("stairsWood"));
      a(54, "chest", new afs(0).c(2.5F).a(f).c("chest"));
      a(55, "redstone_wire", new ajb().c(0.0F).a(e).c("redstoneDust").K());
      a(56, "diamond_ore", new aim().c(3.0F).b(5.0F).a(i).c("oreDiamond"));
      a(57, "diamond_block", new afh(arm.f, arn.G).c(5.0F).b(10.0F).a(j).c("blockDiamond").a(yz.b));
      a(58, "crafting_table", new afy().c(2.5F).a(f).c("workbench"));
      a(59, "wheat", new afz().c("crops"));
      afh snowmanxxxxxx = new ags().c(0.6F).a(g).c("farmland");
      a(60, "farmland", snowmanxxxxxx);
      a(61, "furnace", new ahb(false).c(3.5F).a(i).c("furnace").a(yz.c));
      a(62, "lit_furnace", new ahb(true).c(3.5F).a(i).a(0.875F).c("furnace"));
      a(63, "standing_sign", new ajv().c(1.0F).a(f).c("sign").K());
      a(64, "wooden_door", new agh(arm.d).c(3.0F).a(f).c("doorOak").K());
      a(65, "ladder", new ahr().c(0.4F).a(o).c("ladder"));
      a(66, "rail", new aix().c(0.7F).a(j).c("rail"));
      a(67, "stone_stairs", new aju(snowman.Q()).c("stairsStone"));
      a(68, "wall_sign", new akm().c(1.0F).a(f).c("sign").K());
      a(69, "lever", new ahu().c(0.5F).a(f).c("lever"));
      a(70, "stone_pressure_plate", new ait(arm.e, ait.a.b).c(0.5F).a(i).c("pressurePlateStone"));
      a(71, "iron_door", new agh(arm.f).c(5.0F).a(j).c("doorIron").K());
      a(72, "wooden_pressure_plate", new ait(arm.d, ait.a.a).c(0.5F).a(f).c("pressurePlateWood"));
      a(73, "redstone_ore", new aja(false).c(3.0F).b(5.0F).a(i).c("oreRedstone").a(yz.b));
      a(74, "lit_redstone_ore", new aja(true).a(0.625F).c(3.0F).b(5.0F).a(i).c("oreRedstone"));
      a(75, "unlit_redstone_torch", new ajd(false).c(0.0F).a(f).c("notGate"));
      a(76, "redstone_torch", new ajd(true).c(0.0F).a(0.5F).a(f).c("notGate").a(yz.d));
      a(77, "stone_button", new aka().c(0.5F).a(i).c("button"));
      a(78, "snow_layer", new ajp().c(0.1F).a(n).c("snow").e(0));
      a(79, "ice", new ahp().c(0.5F).e(3).a(k).c("ice"));
      a(80, "snow", new ajo().c(0.2F).a(n).c("snow"));
      a(81, "cactus", new afo().c(0.4F).a(l).c("cactus"));
      a(82, "clay", new aft().c(0.6F).a(g).c("clay"));
      a(83, "reeds", new aje().c(0.0F).a(h).c("reeds").K());
      a(84, "jukebox", new ahq().c(2.0F).b(10.0F).a(i).c("jukebox"));
      a(85, "fence", new agt(arm.d, aio.a.a.c()).c(2.0F).b(5.0F).a(f).c("fence"));
      afh snowmanxxxxxxx = new aiv().c(1.0F).a(f).c("pumpkin");
      a(86, "pumpkin", snowmanxxxxxxx);
      a(87, "netherrack", new aie().c(0.4F).a(i).c("hellrock"));
      a(88, "soul_sand", new ajq().c(0.5F).a(m).c("hellsand"));
      a(89, "glowstone", new ahd(arm.s).c(0.3F).a(k).a(1.0F).c("lightgem"));
      a(90, "portal", new aip().c(-1.0F).a(k).a(0.75F).c("portal"));
      a(91, "lit_pumpkin", new aiv().c(1.0F).a(f).a(1.0F).c("litpumpkin"));
      a(92, "cake", new afp().c(0.5F).a(l).c("cake").K());
      a(93, "unpowered_repeater", new ajf(false).c(0.0F).a(f).c("diode").K());
      a(94, "powered_repeater", new ajf(true).c(0.0F).a(f).c("diode").K());
      a(95, "stained_glass", new ajs(arm.s).c(0.3F).a(k).c("stainedGlass"));
      a(96, "trapdoor", new akh(arm.d).c(3.0F).a(f).c("trapdoor").K());
      a(97, "monster_egg", new ahz().c(0.75F).c("monsterStoneEgg"));
      afh snowmanxxxxxxxx = new ajz().c(1.5F).b(10.0F).a(i).c("stonebricksmooth");
      a(98, "stonebrick", snowmanxxxxxxxx);
      a(99, "brown_mushroom_block", new aho(arm.d, arn.l, snowmanxxx).c(0.2F).a(f).c("mushroom"));
      a(100, "red_mushroom_block", new aho(arm.d, arn.D, snowmanxxxx).c(0.2F).a(f).c("mushroom"));
      a(101, "iron_bars", new akd(arm.f, true).c(5.0F).b(10.0F).a(j).c("fenceIron"));
      a(102, "glass_pane", new akd(arm.s, false).c(0.3F).a(k).c("thinGlass"));
      afh snowmanxxxxxxxxx = new ahx().c(1.0F).a(f).c("melon");
      a(103, "melon_block", snowmanxxxxxxxxx);
      a(104, "pumpkin_stem", new ajx(snowmanxxxxxxx).c(0.0F).a(f).c("pumpkinStem"));
      a(105, "melon_stem", new ajx(snowmanxxxxxxxxx).c(0.0F).a(f).c("pumpkinStem"));
      a(106, "vine", new akk().c(0.2F).a(h).c("vine"));
      a(107, "fence_gate", new agu(aio.a.a).c(2.0F).b(5.0F).a(f).c("fenceGate"));
      a(108, "brick_stairs", new aju(snowmanxxxxx.Q()).c("stairsBrick"));
      a(109, "stone_brick_stairs", new aju(snowmanxxxxxxxx.Q().a(ajz.a, ajz.a.a)).c("stairsStoneBrickSmooth"));
      a(110, "mycelium", new aib().c(0.6F).a(h).c("mycel"));
      a(111, "waterlily", new akn().c(0.0F).a(h).c("waterlily"));
      afh snowmanxxxxxxxxxx = new aic().c(2.0F).b(10.0F).a(i).c("netherBrick").a(yz.b);
      a(112, "nether_brick", snowmanxxxxxxxxxx);
      a(113, "nether_brick_fence", new agt(arm.e, arn.K).c(2.0F).b(10.0F).a(i).c("netherFence"));
      a(114, "nether_brick_stairs", new aju(snowmanxxxxxxxxxx.Q()).c("stairsNetherBrick"));
      a(115, "nether_wart", new aid().c("netherStalk"));
      a(116, "enchanting_table", new agm().c(5.0F).b(2000.0F).c("enchantmentTable"));
      a(117, "brewing_stand", new afl().c(0.5F).a(0.125F).c("brewingStand"));
      a(118, "cauldron", new afr().c(2.0F).c("cauldron"));
      a(119, "end_portal", new agn(arm.E).c(-1.0F).b(6000000.0F));
      a(120, "end_portal_frame", new ago().a(k).a(0.125F).c(-1.0F).c("endPortalFrame").b(6000000.0F).a(yz.c));
      a(121, "end_stone", new afh(arm.e, arn.d).c(3.0F).b(15.0F).a(i).c("whiteStone").a(yz.b));
      a(122, "dragon_egg", new agj().c(3.0F).b(15.0F).a(i).a(0.125F).c("dragonEgg"));
      a(123, "redstone_lamp", new ajc(false).c(0.3F).a(k).c("redstoneLight").a(yz.d));
      a(124, "lit_redstone_lamp", new ajc(true).c(0.3F).a(k).c("redstoneLight"));
      a(125, "double_wooden_slab", new aha().c(2.0F).b(5.0F).a(f).c("woodSlab"));
      a(126, "wooden_slab", new ahk().c(2.0F).b(5.0F).a(f).c("woodSlab"));
      a(127, "cocoa", new afu().c(0.2F).b(5.0F).a(f).c("cocoa"));
      a(128, "sandstone_stairs", new aju(snowmanxx.Q().a(aji.a, aji.a.c)).c("stairsSandStone"));
      a(129, "emerald_ore", new aim().c(3.0F).b(5.0F).a(i).c("oreEmerald"));
      a(130, "ender_chest", new agp().c(22.5F).b(1000.0F).a(i).c("enderChest").a(0.5F));
      a(131, "tripwire_hook", new akj().c("tripWireSource"));
      a(132, "tripwire", new aki().c("tripWire"));
      a(133, "emerald_block", new afh(arm.f, arn.I).c(5.0F).b(10.0F).a(j).c("blockEmerald").a(yz.b));
      a(134, "spruce_stairs", new aju(snowmanx.Q().a(aio.a, aio.a.b)).c("stairsWoodSpruce"));
      a(135, "birch_stairs", new aju(snowmanx.Q().a(aio.a, aio.a.c)).c("stairsWoodBirch"));
      a(136, "jungle_stairs", new aju(snowmanx.Q().a(aio.a, aio.a.d)).c("stairsWoodJungle"));
      a(137, "command_block", new afw().x().b(6000000.0F).c("commandBlock"));
      a(138, "beacon", new aff().c("beacon").a(1.0F));
      a(139, "cobblestone_wall", new akl(snowman).c("cobbleWall"));
      a(140, "flower_pot", new agx().c(0.0F).a(e).c("flowerPot"));
      a(141, "carrots", new afq().c("carrots"));
      a(142, "potatoes", new aiq().c("potatoes"));
      a(143, "wooden_button", new akq().c(0.5F).a(f).c("button"));
      a(144, "skull", new ajm().c(1.0F).a(i).c("skull"));
      a(145, "anvil", new aez().c(5.0F).a(p).b(2000.0F).c("anvil"));
      a(146, "trapped_chest", new afs(1).c(2.5F).a(f).c("chestTrap"));
      a(147, "light_weighted_pressure_plate", new akp(arm.f, 15, arn.F).c(0.5F).a(f).c("weightedPlate_light"));
      a(148, "heavy_weighted_pressure_plate", new akp(arm.f, 150).c(0.5F).a(f).c("weightedPlate_heavy"));
      a(149, "unpowered_comparator", new afx(false).c(0.0F).a(f).c("comparator").K());
      a(150, "powered_comparator", new afx(true).c(0.0F).a(0.625F).a(f).c("comparator").K());
      a(151, "daylight_detector", new aga(false));
      a(152, "redstone_block", new air(arm.f, arn.f).c(5.0F).b(10.0F).a(j).c("blockRedstone").a(yz.d));
      a(153, "quartz_ore", new aim(arn.K).c(3.0F).b(5.0F).a(i).c("netherquartz"));
      a(154, "hopper", new ahn().c(3.0F).b(8.0F).a(j).c("hopper"));
      afh snowmanxxxxxxxxxxx = new aiw().a(i).c(0.8F).c("quartzBlock");
      a(155, "quartz_block", snowmanxxxxxxxxxxx);
      a(156, "quartz_stairs", new aju(snowmanxxxxxxxxxxx.Q().a(aiw.a, aiw.a.a)).c("stairsQuartz"));
      a(157, "activator_rail", new ais().c(0.7F).a(j).c("activatorRail"));
      a(158, "dropper", new agk().c(3.5F).a(i).c("dropper"));
      a(159, "stained_hardened_clay", new afv(arm.e).c(1.25F).b(7.0F).a(i).c("clayHardenedStained"));
      a(160, "stained_glass_pane", new ajt().c(0.3F).a(k).c("thinStainedGlass"));
      a(161, "leaves2", new aif().c("leaves"));
      a(162, "log2", new aig().c("log"));
      a(163, "acacia_stairs", new aju(snowmanx.Q().a(aio.a, aio.a.e)).c("stairsWoodAcacia"));
      a(164, "dark_oak_stairs", new aju(snowmanx.Q().a(aio.a, aio.a.f)).c("stairsWoodDarkOak"));
      a(165, "slime", new ajn().c("slime").a(q));
      a(166, "barrier", new afb().c("barrier"));
      a(167, "iron_trapdoor", new akh(arm.f).c(5.0F).a(j).c("ironTrapdoor").K());
      a(168, "prismarine", new aiu().c(1.5F).b(10.0F).a(i).c("prismarine"));
      a(169, "sea_lantern", new ajk(arm.s).c(0.3F).a(k).a(1.0F).c("seaLantern"));
      a(170, "hay_block", new ahm().c(0.5F).a(h).c("hayBlock").a(yz.b));
      a(171, "carpet", new aks().c(0.1F).a(l).c("woolCarpet").e(0));
      a(172, "hardened_clay", new ahl().c(1.25F).b(7.0F).a(i).c("clayHardened"));
      a(173, "coal_block", new afh(arm.e, arn.E).c(5.0F).b(10.0F).a(i).c("blockCoal").a(yz.b));
      a(174, "packed_ice", new ain().c(0.5F).a(k).c("icePacked"));
      a(175, "double_plant", new agi());
      a(176, "standing_banner", new afa.a().c(1.0F).a(f).c("banner").K());
      a(177, "wall_banner", new afa.b().c(1.0F).a(f).c("banner").K());
      a(178, "daylight_detector_inverted", new aga(true));
      afh snowmanxxxxxxxxxxxx = new aiz().a(i).c(0.8F).c("redSandStone");
      a(179, "red_sandstone", snowmanxxxxxxxxxxxx);
      a(180, "red_sandstone_stairs", new aju(snowmanxxxxxxxxxxxx.Q().a(aiz.a, aiz.a.c)).c("stairsRedSandStone"));
      a(181, "double_stone_slab2", new agy().c(2.0F).b(10.0F).a(i).c("stoneSlab2"));
      a(182, "stone_slab2", new ahg().c(2.0F).b(10.0F).a(i).c("stoneSlab2"));
      a(183, "spruce_fence_gate", new agu(aio.a.b).c(2.0F).b(5.0F).a(f).c("spruceFenceGate"));
      a(184, "birch_fence_gate", new agu(aio.a.c).c(2.0F).b(5.0F).a(f).c("birchFenceGate"));
      a(185, "jungle_fence_gate", new agu(aio.a.d).c(2.0F).b(5.0F).a(f).c("jungleFenceGate"));
      a(186, "dark_oak_fence_gate", new agu(aio.a.f).c(2.0F).b(5.0F).a(f).c("darkOakFenceGate"));
      a(187, "acacia_fence_gate", new agu(aio.a.e).c(2.0F).b(5.0F).a(f).c("acaciaFenceGate"));
      a(188, "spruce_fence", new agt(arm.d, aio.a.b.c()).c(2.0F).b(5.0F).a(f).c("spruceFence"));
      a(189, "birch_fence", new agt(arm.d, aio.a.c.c()).c(2.0F).b(5.0F).a(f).c("birchFence"));
      a(190, "jungle_fence", new agt(arm.d, aio.a.d.c()).c(2.0F).b(5.0F).a(f).c("jungleFence"));
      a(191, "dark_oak_fence", new agt(arm.d, aio.a.f.c()).c(2.0F).b(5.0F).a(f).c("darkOakFence"));
      a(192, "acacia_fence", new agt(arm.d, aio.a.e.c()).c(2.0F).b(5.0F).a(f).c("acaciaFence"));
      a(193, "spruce_door", new agh(arm.d).c(3.0F).a(f).c("doorSpruce").K());
      a(194, "birch_door", new agh(arm.d).c(3.0F).a(f).c("doorBirch").K());
      a(195, "jungle_door", new agh(arm.d).c(3.0F).a(f).c("doorJungle").K());
      a(196, "acacia_door", new agh(arm.d).c(3.0F).a(f).c("doorAcacia").K());
      a(197, "dark_oak_door", new agh(arm.d).c(3.0F).a(f).c("doorDarkOak").K());
      c.a();

      for (afh snowmanxxxxxxxxxxxxx : c) {
         if (snowmanxxxxxxxxxxxxx.J == arm.a) {
            snowmanxxxxxxxxxxxxx.v = false;
         } else {
            boolean snowmanxxxxxxxxxxxxxx = false;
            boolean snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx instanceof aju;
            boolean snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx instanceof ahh;
            boolean snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx == snowmanxxxxxx;
            boolean snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.t;
            boolean snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.s == 0;
            if (snowmanxxxxxxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxxxx || snowmanxxxxxxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxx = true;
            }

            snowmanxxxxxxxxxxxxx.v = snowmanxxxxxxxxxxxxxx;
         }
      }

      for (afh snowmanxxxxxxxxxxxxxx : c) {
         for (alz snowmanxxxxxxxxxxxxxxx : snowmanxxxxxxxxxxxxxx.P().a()) {
            int snowmanxxxxxxxxxxxxxxxx = c.b(snowmanxxxxxxxxxxxxxx) << 4 | snowmanxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxx);
            d.a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
         }
      }
   }

   private static void a(int var0, jy var1, afh var2) {
      c.a(snowman, snowman, snowman);
   }

   private static void a(int var0, String var1, afh var2) {
      a(snowman, new jy(snowman), snowman);
   }

   public static enum a {
      a,
      b,
      c;
   }

   public static class b {
      public final String a;
      public final float b;
      public final float c;

      public b(String var1, float var2, float var3) {
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
      }

      public float d() {
         return this.b;
      }

      public float e() {
         return this.c;
      }

      public String a() {
         return "dig." + this.a;
      }

      public String c() {
         return "step." + this.a;
      }

      public String b() {
         return this.a();
      }
   }
}
