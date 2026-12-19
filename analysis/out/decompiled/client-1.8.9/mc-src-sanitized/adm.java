import com.google.common.base.Predicate;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;

public abstract class adm implements adq {
   private int a = 63;
   protected boolean e;
   public final List<pk> f = Lists.newArrayList();
   protected final List<pk> g = Lists.newArrayList();
   public final List<akw> h = Lists.newArrayList();
   public final List<akw> i = Lists.newArrayList();
   private final List<akw> b = Lists.newArrayList();
   private final List<akw> c = Lists.newArrayList();
   public final List<wn> j = Lists.newArrayList();
   public final List<pk> k = Lists.newArrayList();
   protected final nm<pk> l = new nm<>();
   private long d = 16777215L;
   private int I;
   protected int m = new Random().nextInt();
   protected final int n = 1013904223;
   protected float o;
   protected float p;
   protected float q;
   protected float r;
   private int J;
   public final Random s = new Random();
   public final anm t;
   protected List<ado> u = Lists.newArrayList();
   protected amv v;
   protected final atp w;
   protected ato x;
   protected boolean y;
   protected aua z;
   protected th A;
   public final nt B;
   private final Calendar K = Calendar.getInstance();
   protected auo C = new auo();
   public final boolean D;
   protected Set<adg> E = Sets.newHashSet();
   private int L = this.s.nextInt(12000);
   protected boolean F = true;
   protected boolean G = true;
   private boolean M;
   private final ams N;
   int[] H = new int[32768];

   protected adm(atp var1, ato var2, anm var3, nt var4, boolean var5) {
      this.w = snowman;
      this.B = snowman;
      this.x = snowman;
      this.t = snowman;
      this.D = snowman;
      this.N = snowman.r();
   }

   public adm b() {
      return this;
   }

   @Override
   public ady b(final cj var1) {
      if (this.e(snowman)) {
         amy snowman = this.f(snowman);

         try {
            return snowman.a(snowman, this.t.m());
         } catch (Throwable var6) {
            b snowmanx = b.a(var6, "Getting biome");
            c snowmanxx = snowmanx.a("Coordinates of biome request");
            snowmanxx.a("Location", new Callable<String>() {
               public String a() throws Exception {
                  return c.a(snowman);
               }
            });
            throw new e(snowmanx);
         }
      } else {
         return this.t.m().a(snowman, ady.q);
      }
   }

   public aec v() {
      return this.t.m();
   }

   protected abstract amv k();

   public void a(adp var1) {
      this.x.d(true);
   }

   public void g() {
      this.B(new cj(8, 64, 8));
   }

   public afh c(cj var1) {
      cj snowman = new cj(snowman.n(), this.F(), snowman.p());

      while (!this.d(snowman.a())) {
         snowman = snowman.a();
      }

      return this.p(snowman).c();
   }

   private boolean a(cj var1) {
      return snowman.n() >= -30000000 && snowman.p() >= -30000000 && snowman.n() < 30000000 && snowman.p() < 30000000 && snowman.o() >= 0 && snowman.o() < 256;
   }

   @Override
   public boolean d(cj var1) {
      return this.p(snowman).c().t() == arm.a;
   }

   public boolean e(cj var1) {
      return this.a(snowman, true);
   }

   public boolean a(cj var1, boolean var2) {
      return !this.a(snowman) ? false : this.a(snowman.n() >> 4, snowman.p() >> 4, snowman);
   }

   public boolean a(cj var1, int var2) {
      return this.a(snowman, snowman, true);
   }

   public boolean a(cj var1, int var2, boolean var3) {
      return this.a(snowman.n() - snowman, snowman.o() - snowman, snowman.p() - snowman, snowman.n() + snowman, snowman.o() + snowman, snowman.p() + snowman, snowman);
   }

   public boolean a(cj var1, cj var2) {
      return this.a(snowman, snowman, true);
   }

   public boolean a(cj var1, cj var2, boolean var3) {
      return this.a(snowman.n(), snowman.o(), snowman.p(), snowman.n(), snowman.o(), snowman.p(), snowman);
   }

   public boolean a(aqe var1) {
      return this.b(snowman, true);
   }

   public boolean b(aqe var1, boolean var2) {
      return this.a(snowman.a, snowman.b, snowman.c, snowman.d, snowman.e, snowman.f, snowman);
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (snowman >= 0 && snowman < 256) {
         snowman >>= 4;
         snowman >>= 4;
         snowman >>= 4;
         snowman >>= 4;

         for (int snowman = snowman; snowman <= snowman; snowman++) {
            for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
               if (!this.a(snowman, snowmanx, snowman)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean a(int var1, int var2, boolean var3) {
      return this.v.a(snowman, snowman) && (snowman || !this.v.d(snowman, snowman).f());
   }

   public amy f(cj var1) {
      return this.a(snowman.n() >> 4, snowman.p() >> 4);
   }

   public amy a(int var1, int var2) {
      return this.v.d(snowman, snowman);
   }

   public boolean a(cj var1, alz var2, int var3) {
      if (!this.a(snowman)) {
         return false;
      } else if (!this.D && this.x.u() == adr.g) {
         return false;
      } else {
         amy snowman = this.f(snowman);
         afh snowmanx = snowman.c();
         alz snowmanxx = snowman.a(snowman, snowman);
         if (snowmanxx == null) {
            return false;
         } else {
            afh snowmanxxx = snowmanxx.c();
            if (snowmanx.p() != snowmanxxx.p() || snowmanx.r() != snowmanxxx.r()) {
               this.B.a("checkLight");
               this.x(snowman);
               this.B.b();
            }

            if ((snowman & 2) != 0 && (!this.D || (snowman & 4) == 0) && snowman.i()) {
               this.h(snowman);
            }

            if (!this.D && (snowman & 1) != 0) {
               this.b(snowman, snowmanxx.c());
               if (snowmanx.O()) {
                  this.e(snowman, snowmanx);
               }
            }

            return true;
         }
      }
   }

   public boolean g(cj var1) {
      return this.a(snowman, afi.a.Q(), 3);
   }

   public boolean b(cj var1, boolean var2) {
      alz snowman = this.p(snowman);
      afh snowmanx = snowman.c();
      if (snowmanx.t() == arm.a) {
         return false;
      } else {
         this.b(2001, snowman, afh.f(snowman));
         if (snowman) {
            snowmanx.b(this, snowman, snowman, 0);
         }

         return this.a(snowman, afi.a.Q(), 3);
      }
   }

   public boolean a(cj var1, alz var2) {
      return this.a(snowman, snowman, 3);
   }

   public void h(cj var1) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman);
      }
   }

   public void b(cj var1, afh var2) {
      if (this.x.u() != adr.g) {
         this.c(snowman, snowman);
      }
   }

   public void a(int var1, int var2, int var3, int var4) {
      if (snowman > snowman) {
         int snowman = snowman;
         snowman = snowman;
         snowman = snowman;
      }

      if (!this.t.o()) {
         for (int snowman = snowman; snowman <= snowman; snowman++) {
            this.c(ads.a, new cj(snowman, snowman, snowman));
         }
      }

      this.b(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public void b(cj var1, cj var2) {
      this.b(snowman.n(), snowman.o(), snowman.p(), snowman.n(), snowman.o(), snowman.p());
   }

   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   public void c(cj var1, afh var2) {
      this.d(snowman.e(), snowman);
      this.d(snowman.f(), snowman);
      this.d(snowman.b(), snowman);
      this.d(snowman.a(), snowman);
      this.d(snowman.c(), snowman);
      this.d(snowman.d(), snowman);
   }

   public void a(cj var1, afh var2, cq var3) {
      if (snowman != cq.e) {
         this.d(snowman.e(), snowman);
      }

      if (snowman != cq.f) {
         this.d(snowman.f(), snowman);
      }

      if (snowman != cq.a) {
         this.d(snowman.b(), snowman);
      }

      if (snowman != cq.b) {
         this.d(snowman.a(), snowman);
      }

      if (snowman != cq.c) {
         this.d(snowman.c(), snowman);
      }

      if (snowman != cq.d) {
         this.d(snowman.d(), snowman);
      }
   }

   public void d(cj var1, final afh var2) {
      if (!this.D) {
         alz snowman = this.p(snowman);

         try {
            snowman.c().a(this, snowman, snowman, snowman);
         } catch (Throwable var7) {
            b snowmanx = b.a(var7, "Exception while updating neighbours");
            c snowmanxx = snowmanx.a("Block being updated");
            snowmanxx.a("Source block type", new Callable<String>() {
               public String a() throws Exception {
                  try {
                     return String.format("ID #%d (%s // %s)", afh.a(snowman), snowman.a(), snowman.getClass().getCanonicalName());
                  } catch (Throwable var2x) {
                     return "ID #" + afh.a(snowman);
                  }
               }
            });
            c.a(snowmanxx, snowman, snowman);
            throw new e(snowmanx);
         }
      }
   }

   public boolean a(cj var1, afh var2) {
      return false;
   }

   public boolean i(cj var1) {
      return this.f(snowman).d(snowman);
   }

   public boolean j(cj var1) {
      if (snowman.o() >= this.F()) {
         return this.i(snowman);
      } else {
         cj snowman = new cj(snowman.n(), this.F(), snowman.p());
         if (!this.i(snowman)) {
            return false;
         } else {
            for (cj var4 = snowman.b(); var4.o() > snowman.o(); var4 = var4.b()) {
               afh snowmanx = this.p(var4).c();
               if (snowmanx.p() > 0 && !snowmanx.t().d()) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public int k(cj var1) {
      if (snowman.o() < 0) {
         return 0;
      } else {
         if (snowman.o() >= 256) {
            snowman = new cj(snowman.n(), 255, snowman.p());
         }

         return this.f(snowman).a(snowman, 0);
      }
   }

   public int l(cj var1) {
      return this.c(snowman, true);
   }

   public int c(cj var1, boolean var2) {
      if (snowman.n() < -30000000 || snowman.p() < -30000000 || snowman.n() >= 30000000 || snowman.p() >= 30000000) {
         return 15;
      } else if (snowman && this.p(snowman).c().s()) {
         int snowman = this.c(snowman.a(), false);
         int snowmanx = this.c(snowman.f(), false);
         int snowmanxx = this.c(snowman.e(), false);
         int snowmanxxx = this.c(snowman.d(), false);
         int snowmanxxxx = this.c(snowman.c(), false);
         if (snowmanx > snowman) {
            snowman = snowmanx;
         }

         if (snowmanxx > snowman) {
            snowman = snowmanxx;
         }

         if (snowmanxxx > snowman) {
            snowman = snowmanxxx;
         }

         if (snowmanxxxx > snowman) {
            snowman = snowmanxxxx;
         }

         return snowman;
      } else if (snowman.o() < 0) {
         return 0;
      } else {
         if (snowman.o() >= 256) {
            snowman = new cj(snowman.n(), 255, snowman.p());
         }

         amy snowmanxxxxx = this.f(snowman);
         return snowmanxxxxx.a(snowman, this.I);
      }
   }

   public cj m(cj var1) {
      int snowman;
      if (snowman.n() >= -30000000 && snowman.p() >= -30000000 && snowman.n() < 30000000 && snowman.p() < 30000000) {
         if (this.a(snowman.n() >> 4, snowman.p() >> 4, true)) {
            snowman = this.a(snowman.n() >> 4, snowman.p() >> 4).b(snowman.n() & 15, snowman.p() & 15);
         } else {
            snowman = 0;
         }
      } else {
         snowman = this.F() + 1;
      }

      return new cj(snowman.n(), snowman, snowman.p());
   }

   public int b(int var1, int var2) {
      if (snowman >= -30000000 && snowman >= -30000000 && snowman < 30000000 && snowman < 30000000) {
         if (!this.a(snowman >> 4, snowman >> 4, true)) {
            return 0;
         } else {
            amy snowman = this.a(snowman >> 4, snowman >> 4);
            return snowman.v();
         }
      } else {
         return this.F() + 1;
      }
   }

   public int a(ads var1, cj var2) {
      if (this.t.o() && snowman == ads.a) {
         return 0;
      } else {
         if (snowman.o() < 0) {
            snowman = new cj(snowman.n(), 0, snowman.p());
         }

         if (!this.a(snowman)) {
            return snowman.c;
         } else if (!this.e(snowman)) {
            return snowman.c;
         } else if (this.p(snowman).c().s()) {
            int snowman = this.b(snowman, snowman.a());
            int snowmanx = this.b(snowman, snowman.f());
            int snowmanxx = this.b(snowman, snowman.e());
            int snowmanxxx = this.b(snowman, snowman.d());
            int snowmanxxxx = this.b(snowman, snowman.c());
            if (snowmanx > snowman) {
               snowman = snowmanx;
            }

            if (snowmanxx > snowman) {
               snowman = snowmanxx;
            }

            if (snowmanxxx > snowman) {
               snowman = snowmanxxx;
            }

            if (snowmanxxxx > snowman) {
               snowman = snowmanxxxx;
            }

            return snowman;
         } else {
            amy snowmanxxxxx = this.f(snowman);
            return snowmanxxxxx.a(snowman, snowman);
         }
      }
   }

   public int b(ads var1, cj var2) {
      if (snowman.o() < 0) {
         snowman = new cj(snowman.n(), 0, snowman.p());
      }

      if (!this.a(snowman)) {
         return snowman.c;
      } else if (!this.e(snowman)) {
         return snowman.c;
      } else {
         amy snowman = this.f(snowman);
         return snowman.a(snowman, snowman);
      }
   }

   public void a(ads var1, cj var2, int var3) {
      if (this.a(snowman)) {
         if (this.e(snowman)) {
            amy snowman = this.f(snowman);
            snowman.a(snowman, snowman, snowman);
            this.n(snowman);
         }
      }
   }

   public void n(cj var1) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).b(snowman);
      }
   }

   @Override
   public int b(cj var1, int var2) {
      int snowman = this.a(ads.a, snowman);
      int snowmanx = this.a(ads.b, snowman);
      if (snowmanx < snowman) {
         snowmanx = snowman;
      }

      return snowman << 20 | snowmanx << 4;
   }

   public float o(cj var1) {
      return this.t.p()[this.l(snowman)];
   }

   @Override
   public alz p(cj var1) {
      if (!this.a(snowman)) {
         return afi.a.Q();
      } else {
         amy snowman = this.f(snowman);
         return snowman.g(snowman);
      }
   }

   public boolean w() {
      return this.I < 4;
   }

   public auh a(aui var1, aui var2) {
      return this.a(snowman, snowman, false, false, false);
   }

   public auh a(aui var1, aui var2, boolean var3) {
      return this.a(snowman, snowman, snowman, false, false);
   }

   public auh a(aui var1, aui var2, boolean var3, boolean var4, boolean var5) {
      if (Double.isNaN(snowman.a) || Double.isNaN(snowman.b) || Double.isNaN(snowman.c)) {
         return null;
      } else if (!Double.isNaN(snowman.a) && !Double.isNaN(snowman.b) && !Double.isNaN(snowman.c)) {
         int snowman = ns.c(snowman.a);
         int snowmanx = ns.c(snowman.b);
         int snowmanxx = ns.c(snowman.c);
         int snowmanxxx = ns.c(snowman.a);
         int snowmanxxxx = ns.c(snowman.b);
         int snowmanxxxxx = ns.c(snowman.c);
         cj snowmanxxxxxx = new cj(snowmanxxx, snowmanxxxx, snowmanxxxxx);
         alz snowmanxxxxxxx = this.p(snowmanxxxxxx);
         afh snowmanxxxxxxxx = snowmanxxxxxxx.c();
         if ((!snowman || snowmanxxxxxxxx.a(this, snowmanxxxxxx, snowmanxxxxxxx) != null) && snowmanxxxxxxxx.a(snowmanxxxxxxx, snowman)) {
            auh snowmanxxxxxxxxx = snowmanxxxxxxxx.a(this, snowmanxxxxxx, snowman, snowman);
            if (snowmanxxxxxxxxx != null) {
               return snowmanxxxxxxxxx;
            }
         }

         auh snowmanxxxxxxxxx = null;
         int snowmanxxxxxxxxxx = 200;

         while (snowmanxxxxxxxxxx-- >= 0) {
            if (Double.isNaN(snowman.a) || Double.isNaN(snowman.b) || Double.isNaN(snowman.c)) {
               return null;
            }

            if (snowmanxxx == snowman && snowmanxxxx == snowmanx && snowmanxxxxx == snowmanxx) {
               return snowman ? snowmanxxxxxxxxx : null;
            }

            boolean snowmanxxxxxxxxxxx = true;
            boolean snowmanxxxxxxxxxxxx = true;
            boolean snowmanxxxxxxxxxxxxx = true;
            double snowmanxxxxxxxxxxxxxx = 999.0;
            double snowmanxxxxxxxxxxxxxxx = 999.0;
            double snowmanxxxxxxxxxxxxxxxx = 999.0;
            if (snowman > snowmanxxx) {
               snowmanxxxxxxxxxxxxxx = snowmanxxx + 1.0;
            } else if (snowman < snowmanxxx) {
               snowmanxxxxxxxxxxxxxx = snowmanxxx + 0.0;
            } else {
               snowmanxxxxxxxxxxx = false;
            }

            if (snowmanx > snowmanxxxx) {
               snowmanxxxxxxxxxxxxxxx = snowmanxxxx + 1.0;
            } else if (snowmanx < snowmanxxxx) {
               snowmanxxxxxxxxxxxxxxx = snowmanxxxx + 0.0;
            } else {
               snowmanxxxxxxxxxxxx = false;
            }

            if (snowmanxx > snowmanxxxxx) {
               snowmanxxxxxxxxxxxxxxxx = snowmanxxxxx + 1.0;
            } else if (snowmanxx < snowmanxxxxx) {
               snowmanxxxxxxxxxxxxxxxx = snowmanxxxxx + 0.0;
            } else {
               snowmanxxxxxxxxxxxxx = false;
            }

            double snowmanxxxxxxxxxxxxxxxxx = 999.0;
            double snowmanxxxxxxxxxxxxxxxxxx = 999.0;
            double snowmanxxxxxxxxxxxxxxxxxxx = 999.0;
            double snowmanxxxxxxxxxxxxxxxxxxxx = snowman.a - snowman.a;
            double snowmanxxxxxxxxxxxxxxxxxxxxx = snowman.b - snowman.b;
            double snowmanxxxxxxxxxxxxxxxxxxxxxx = snowman.c - snowman.c;
            if (snowmanxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxx - snowman.a) / snowmanxxxxxxxxxxxxxxxxxxxx;
            }

            if (snowmanxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxx - snowman.b) / snowmanxxxxxxxxxxxxxxxxxxxxx;
            }

            if (snowmanxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxx - snowman.c) / snowmanxxxxxxxxxxxxxxxxxxxxxx;
            }

            if (snowmanxxxxxxxxxxxxxxxxx == -0.0) {
               snowmanxxxxxxxxxxxxxxxxx = -1.0E-4;
            }

            if (snowmanxxxxxxxxxxxxxxxxxx == -0.0) {
               snowmanxxxxxxxxxxxxxxxxxx = -1.0E-4;
            }

            if (snowmanxxxxxxxxxxxxxxxxxxx == -0.0) {
               snowmanxxxxxxxxxxxxxxxxxxx = -1.0E-4;
            }

            cq snowmanxxxxxxxxxxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowman > snowmanxxx ? cq.e : cq.f;
               snowman = new aui(snowmanxxxxxxxxxxxxxx, snowman.b + snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx, snowman.c + snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx);
            } else if (snowmanxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanx > snowmanxxxx ? cq.a : cq.b;
               snowman = new aui(snowman.a + snowmanxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowman.c + snowmanxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx);
            } else {
               snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxx > snowmanxxxxx ? cq.c : cq.d;
               snowman = new aui(snowman.a + snowmanxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx, snowman.b + snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
            }

            snowmanxxx = ns.c(snowman.a) - (snowmanxxxxxxxxxxxxxxxxxxxxxxx == cq.f ? 1 : 0);
            snowmanxxxx = ns.c(snowman.b) - (snowmanxxxxxxxxxxxxxxxxxxxxxxx == cq.b ? 1 : 0);
            snowmanxxxxx = ns.c(snowman.c) - (snowmanxxxxxxxxxxxxxxxxxxxxxxx == cq.d ? 1 : 0);
            snowmanxxxxxx = new cj(snowmanxxx, snowmanxxxx, snowmanxxxxx);
            alz snowmanxxxxxxxxxxxxxxxxxxxxxxxx = this.p(snowmanxxxxxx);
            afh snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx.c();
            if (!snowman || snowmanxxxxxxxxxxxxxxxxxxxxxxxxx.a(this, snowmanxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx) != null) {
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowman)) {
                  auh snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxx.a(this, snowmanxxxxxx, snowman, snowman);
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx != null) {
                     return snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }
               } else {
                  snowmanxxxxxxxxx = new auh(auh.a.a, snowman, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxx);
               }
            }
         }

         return snowman ? snowmanxxxxxxxxx : null;
      } else {
         return null;
      }
   }

   public void a(pk var1, String var2, float var3, float var4) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman, snowman.s, snowman.t, snowman.u, snowman, snowman);
      }
   }

   public void a(wn var1, String var2, float var3, float var4) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman, snowman, snowman.s, snowman.t, snowman.u, snowman, snowman);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
   }

   public void a(cj var1, String var2) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman, snowman);
      }
   }

   public void a(cy var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(snowman.c(), snowman.e(), snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public void a(cy var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      this.a(snowman.c(), snowman.e() | snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   private void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   public boolean c(pk var1) {
      this.k.add(snowman);
      return true;
   }

   public boolean d(pk var1) {
      int snowman = ns.c(snowman.s / 16.0);
      int snowmanx = ns.c(snowman.u / 16.0);
      boolean snowmanxx = snowman.n;
      if (snowman instanceof wn) {
         snowmanxx = true;
      }

      if (!snowmanxx && !this.a(snowman, snowmanx, true)) {
         return false;
      } else {
         if (snowman instanceof wn) {
            wn snowmanxxx = (wn)snowman;
            this.j.add(snowmanxxx);
            this.d();
         }

         this.a(snowman, snowmanx).a(snowman);
         this.f.add(snowman);
         this.a(snowman);
         return true;
      }
   }

   protected void a(pk var1) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman);
      }
   }

   protected void b(pk var1) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).b(snowman);
      }
   }

   public void e(pk var1) {
      if (snowman.l != null) {
         snowman.l.a(null);
      }

      if (snowman.m != null) {
         snowman.a(null);
      }

      snowman.J();
      if (snowman instanceof wn) {
         this.j.remove(snowman);
         this.d();
         this.b(snowman);
      }
   }

   public void f(pk var1) {
      snowman.J();
      if (snowman instanceof wn) {
         this.j.remove(snowman);
         this.d();
      }

      int snowman = snowman.ae;
      int snowmanx = snowman.ag;
      if (snowman.ad && this.a(snowman, snowmanx, true)) {
         this.a(snowman, snowmanx).b(snowman);
      }

      this.f.remove(snowman);
      this.b(snowman);
   }

   public void a(ado var1) {
      this.u.add(snowman);
   }

   public void b(ado var1) {
      this.u.remove(snowman);
   }

   public List<aug> a(pk var1, aug var2) {
      List<aug> snowman = Lists.newArrayList();
      int snowmanx = ns.c(snowman.a);
      int snowmanxx = ns.c(snowman.d + 1.0);
      int snowmanxxx = ns.c(snowman.b);
      int snowmanxxxx = ns.c(snowman.e + 1.0);
      int snowmanxxxxx = ns.c(snowman.c);
      int snowmanxxxxxx = ns.c(snowman.f + 1.0);
      ams snowmanxxxxxxx = this.af();
      boolean snowmanxxxxxxxx = snowman.aT();
      boolean snowmanxxxxxxxxx = this.a(snowmanxxxxxxx, snowman);
      alz snowmanxxxxxxxxxx = afi.b.Q();
      cj.a snowmanxxxxxxxxxxx = new cj.a();

      for (int snowmanxxxxxxxxxxxx = snowmanx; snowmanxxxxxxxxxxxx < snowmanxx; snowmanxxxxxxxxxxxx++) {
         for (int snowmanxxxxxxxxxxxxx = snowmanxxxxx; snowmanxxxxxxxxxxxxx < snowmanxxxxxx; snowmanxxxxxxxxxxxxx++) {
            if (this.e(snowmanxxxxxxxxxxx.c(snowmanxxxxxxxxxxxx, 64, snowmanxxxxxxxxxxxxx))) {
               for (int snowmanxxxxxxxxxxxxxx = snowmanxxx - 1; snowmanxxxxxxxxxxxxxx < snowmanxxxx; snowmanxxxxxxxxxxxxxx++) {
                  snowmanxxxxxxxxxxx.c(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx);
                  if (snowmanxxxxxxxx && snowmanxxxxxxxxx) {
                     snowman.h(false);
                  } else if (!snowmanxxxxxxxx && !snowmanxxxxxxxxx) {
                     snowman.h(true);
                  }

                  alz snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
                  if (snowmanxxxxxxx.a(snowmanxxxxxxxxxxx) || !snowmanxxxxxxxxx) {
                     snowmanxxxxxxxxxxxxxxx = this.p(snowmanxxxxxxxxxxx);
                  }

                  snowmanxxxxxxxxxxxxxxx.c().a(this, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowman, snowman, snowman);
               }
            }
         }
      }

      double snowmanxxxxxxxxxxxx = 0.25;
      List<pk> snowmanxxxxxxxxxxxxxx = this.b(snowman, snowman.b(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxx));

      for (int snowmanxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxx.size(); snowmanxxxxxxxxxxxxxxx++) {
         if (snowman.l != snowmanxxxxxxxxxxxxxx && snowman.m != snowmanxxxxxxxxxxxxxx) {
            aug snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx.get(snowmanxxxxxxxxxxxxxxx).S();
            if (snowmanxxxxxxxxxxxxxxxx != null && snowmanxxxxxxxxxxxxxxxx.b(snowman)) {
               snowman.add(snowmanxxxxxxxxxxxxxxxx);
            }

            snowmanxxxxxxxxxxxxxxxx = snowman.j(snowmanxxxxxxxxxxxxxx.get(snowmanxxxxxxxxxxxxxxx));
            if (snowmanxxxxxxxxxxxxxxxx != null && snowmanxxxxxxxxxxxxxxxx.b(snowman)) {
               snowman.add(snowmanxxxxxxxxxxxxxxxx);
            }
         }
      }

      return snowman;
   }

   public boolean a(ams var1, pk var2) {
      double snowman = snowman.b();
      double snowmanx = snowman.c();
      double snowmanxx = snowman.d();
      double snowmanxxx = snowman.e();
      if (snowman.aT()) {
         snowman++;
         snowmanx++;
         snowmanxx--;
         snowmanxxx--;
      } else {
         snowman--;
         snowmanx--;
         snowmanxx++;
         snowmanxxx++;
      }

      return snowman.s > snowman && snowman.s < snowmanxx && snowman.u > snowmanx && snowman.u < snowmanxxx;
   }

   public List<aug> a(aug var1) {
      List<aug> snowman = Lists.newArrayList();
      int snowmanx = ns.c(snowman.a);
      int snowmanxx = ns.c(snowman.d + 1.0);
      int snowmanxxx = ns.c(snowman.b);
      int snowmanxxxx = ns.c(snowman.e + 1.0);
      int snowmanxxxxx = ns.c(snowman.c);
      int snowmanxxxxxx = ns.c(snowman.f + 1.0);
      cj.a snowmanxxxxxxx = new cj.a();

      for (int snowmanxxxxxxxx = snowmanx; snowmanxxxxxxxx < snowmanxx; snowmanxxxxxxxx++) {
         for (int snowmanxxxxxxxxx = snowmanxxxxx; snowmanxxxxxxxxx < snowmanxxxxxx; snowmanxxxxxxxxx++) {
            if (this.e(snowmanxxxxxxx.c(snowmanxxxxxxxx, 64, snowmanxxxxxxxxx))) {
               for (int snowmanxxxxxxxxxx = snowmanxxx - 1; snowmanxxxxxxxxxx < snowmanxxxx; snowmanxxxxxxxxxx++) {
                  snowmanxxxxxxx.c(snowmanxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxx);
                  alz snowmanxxxxxxxxxxx;
                  if (snowmanxxxxxxxx >= -30000000 && snowmanxxxxxxxx < 30000000 && snowmanxxxxxxxxx >= -30000000 && snowmanxxxxxxxxx < 30000000) {
                     snowmanxxxxxxxxxxx = this.p(snowmanxxxxxxx);
                  } else {
                     snowmanxxxxxxxxxxx = afi.h.Q();
                  }

                  snowmanxxxxxxxxxxx.c().a(this, snowmanxxxxxxx, snowmanxxxxxxxxxxx, snowman, snowman, null);
               }
            }
         }
      }

      return snowman;
   }

   public int a(float var1) {
      float snowman = this.c(snowman);
      float snowmanx = 1.0F - (ns.b(snowman * (float) Math.PI * 2.0F) * 2.0F + 0.5F);
      snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
      snowmanx = 1.0F - snowmanx;
      snowmanx = (float)(snowmanx * (1.0 - this.j(snowman) * 5.0F / 16.0));
      snowmanx = (float)(snowmanx * (1.0 - this.h(snowman) * 5.0F / 16.0));
      snowmanx = 1.0F - snowmanx;
      return (int)(snowmanx * 11.0F);
   }

   public float b(float var1) {
      float snowman = this.c(snowman);
      float snowmanx = 1.0F - (ns.b(snowman * (float) Math.PI * 2.0F) * 2.0F + 0.2F);
      snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
      snowmanx = 1.0F - snowmanx;
      snowmanx = (float)(snowmanx * (1.0 - this.j(snowman) * 5.0F / 16.0));
      snowmanx = (float)(snowmanx * (1.0 - this.h(snowman) * 5.0F / 16.0));
      return snowmanx * 0.8F + 0.2F;
   }

   public aui a(pk var1, float var2) {
      float snowman = this.c(snowman);
      float snowmanx = ns.b(snowman * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
      int snowmanxx = ns.c(snowman.s);
      int snowmanxxx = ns.c(snowman.t);
      int snowmanxxxx = ns.c(snowman.u);
      cj snowmanxxxxx = new cj(snowmanxx, snowmanxxx, snowmanxxxx);
      ady snowmanxxxxxx = this.b(snowmanxxxxx);
      float snowmanxxxxxxx = snowmanxxxxxx.a(snowmanxxxxx);
      int snowmanxxxxxxxx = snowmanxxxxxx.a(snowmanxxxxxxx);
      float snowmanxxxxxxxxx = (snowmanxxxxxxxx >> 16 & 0xFF) / 255.0F;
      float snowmanxxxxxxxxxx = (snowmanxxxxxxxx >> 8 & 0xFF) / 255.0F;
      float snowmanxxxxxxxxxxx = (snowmanxxxxxxxx & 0xFF) / 255.0F;
      snowmanxxxxxxxxx *= snowmanx;
      snowmanxxxxxxxxxx *= snowmanx;
      snowmanxxxxxxxxxxx *= snowmanx;
      float snowmanxxxxxxxxxxxx = this.j(snowman);
      if (snowmanxxxxxxxxxxxx > 0.0F) {
         float snowmanxxxxxxxxxxxxx = (snowmanxxxxxxxxx * 0.3F + snowmanxxxxxxxxxx * 0.59F + snowmanxxxxxxxxxxx * 0.11F) * 0.6F;
         float snowmanxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxxx * 0.75F;
         snowmanxxxxxxxxx = snowmanxxxxxxxxx * snowmanxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxx);
         snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * snowmanxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxx);
         snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxx);
      }

      float snowmanxxxxxxxxxxxxx = this.h(snowman);
      if (snowmanxxxxxxxxxxxxx > 0.0F) {
         float snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxxxx * 0.3F + snowmanxxxxxxxxxx * 0.59F + snowmanxxxxxxxxxxx * 0.11F) * 0.2F;
         float snowmanxxxxxxxxxxxxxxx = 1.0F - snowmanxxxxxxxxxxxxx * 0.75F;
         snowmanxxxxxxxxx = snowmanxxxxxxxxx * snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxxx);
         snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxxx);
         snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxxx);
      }

      if (this.J > 0) {
         float snowmanxxxxxxxxxxxxxx = this.J - snowman;
         if (snowmanxxxxxxxxxxxxxx > 1.0F) {
            snowmanxxxxxxxxxxxxxx = 1.0F;
         }

         snowmanxxxxxxxxxxxxxx *= 0.45F;
         snowmanxxxxxxxxx = snowmanxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxx) + 0.8F * snowmanxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxx = snowmanxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxx) + 0.8F * snowmanxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx * (1.0F - snowmanxxxxxxxxxxxxxx) + 1.0F * snowmanxxxxxxxxxxxxxx;
      }

      return new aui(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx);
   }

   public float c(float var1) {
      return this.t.a(this.x.g(), snowman);
   }

   public int x() {
      return this.t.a(this.x.g());
   }

   public float y() {
      return anm.a[this.t.a(this.x.g())];
   }

   public float d(float var1) {
      float snowman = this.c(snowman);
      return snowman * (float) Math.PI * 2.0F;
   }

   public aui e(float var1) {
      float snowman = this.c(snowman);
      float snowmanx = ns.b(snowman * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
      float snowmanxx = (float)(this.d >> 16 & 255L) / 255.0F;
      float snowmanxxx = (float)(this.d >> 8 & 255L) / 255.0F;
      float snowmanxxxx = (float)(this.d & 255L) / 255.0F;
      float snowmanxxxxx = this.j(snowman);
      if (snowmanxxxxx > 0.0F) {
         float snowmanxxxxxx = (snowmanxx * 0.3F + snowmanxxx * 0.59F + snowmanxxxx * 0.11F) * 0.6F;
         float snowmanxxxxxxx = 1.0F - snowmanxxxxx * 0.95F;
         snowmanxx = snowmanxx * snowmanxxxxxxx + snowmanxxxxxx * (1.0F - snowmanxxxxxxx);
         snowmanxxx = snowmanxxx * snowmanxxxxxxx + snowmanxxxxxx * (1.0F - snowmanxxxxxxx);
         snowmanxxxx = snowmanxxxx * snowmanxxxxxxx + snowmanxxxxxx * (1.0F - snowmanxxxxxxx);
      }

      snowmanxx *= snowmanx * 0.9F + 0.1F;
      snowmanxxx *= snowmanx * 0.9F + 0.1F;
      snowmanxxxx *= snowmanx * 0.85F + 0.15F;
      float snowmanxxxxxx = this.h(snowman);
      if (snowmanxxxxxx > 0.0F) {
         float snowmanxxxxxxx = (snowmanxx * 0.3F + snowmanxxx * 0.59F + snowmanxxxx * 0.11F) * 0.2F;
         float snowmanxxxxxxxx = 1.0F - snowmanxxxxxx * 0.95F;
         snowmanxx = snowmanxx * snowmanxxxxxxxx + snowmanxxxxxxx * (1.0F - snowmanxxxxxxxx);
         snowmanxxx = snowmanxxx * snowmanxxxxxxxx + snowmanxxxxxxx * (1.0F - snowmanxxxxxxxx);
         snowmanxxxx = snowmanxxxx * snowmanxxxxxxxx + snowmanxxxxxxx * (1.0F - snowmanxxxxxxxx);
      }

      return new aui(snowmanxx, snowmanxxx, snowmanxxxx);
   }

   public aui f(float var1) {
      float snowman = this.c(snowman);
      return this.t.b(snowman, snowman);
   }

   public cj q(cj var1) {
      return this.f(snowman).h(snowman);
   }

   public cj r(cj var1) {
      amy snowman = this.f(snowman);
      cj snowmanx = new cj(snowman.n(), snowman.g() + 16, snowman.p());

      while (snowmanx.o() >= 0) {
         cj snowmanxx = snowmanx.b();
         arm snowmanxxx = snowman.a(snowmanxx).t();
         if (snowmanxxx.c() && snowmanxxx != arm.j) {
            break;
         }

         snowmanx = snowmanxx;
      }

      return snowmanx;
   }

   public float g(float var1) {
      float snowman = this.c(snowman);
      float snowmanx = 1.0F - (ns.b(snowman * (float) Math.PI * 2.0F) * 2.0F + 0.25F);
      snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
      return snowmanx * snowmanx * 0.5F;
   }

   public void a(cj var1, afh var2, int var3) {
   }

   public void a(cj var1, afh var2, int var3, int var4) {
   }

   public void b(cj var1, afh var2, int var3, int var4) {
   }

   public void i() {
      this.B.a("entities");
      this.B.a("global");

      for (int snowman = 0; snowman < this.k.size(); snowman++) {
         pk snowmanx = this.k.get(snowman);

         try {
            snowmanx.W++;
            snowmanx.t_();
         } catch (Throwable var9) {
            b snowmanxx = b.a(var9, "Ticking entity");
            c snowmanxxx = snowmanxx.a("Entity being ticked");
            if (snowmanx == null) {
               snowmanxxx.a("Entity", "~~NULL~~");
            } else {
               snowmanx.a(snowmanxxx);
            }

            throw new e(snowmanxx);
         }

         if (snowmanx.I) {
            this.k.remove(snowman--);
         }
      }

      this.B.c("remove");
      this.f.removeAll(this.g);

      for (int snowman = 0; snowman < this.g.size(); snowman++) {
         pk snowmanx = this.g.get(snowman);
         int snowmanxx = snowmanx.ae;
         int snowmanxxx = snowmanx.ag;
         if (snowmanx.ad && this.a(snowmanxx, snowmanxxx, true)) {
            this.a(snowmanxx, snowmanxxx).b(snowmanx);
         }
      }

      for (int snowmanx = 0; snowmanx < this.g.size(); snowmanx++) {
         this.b(this.g.get(snowmanx));
      }

      this.g.clear();
      this.B.c("regular");

      for (int snowmanx = 0; snowmanx < this.f.size(); snowmanx++) {
         pk snowmanxx = this.f.get(snowmanx);
         if (snowmanxx.m != null) {
            if (!snowmanxx.m.I && snowmanxx.m.l == snowmanxx) {
               continue;
            }

            snowmanxx.m.l = null;
            snowmanxx.m = null;
         }

         this.B.a("tick");
         if (!snowmanxx.I) {
            try {
               this.g(snowmanxx);
            } catch (Throwable var8) {
               b snowmanxxx = b.a(var8, "Ticking entity");
               c snowmanxxxx = snowmanxxx.a("Entity being ticked");
               snowmanxx.a(snowmanxxxx);
               throw new e(snowmanxxx);
            }
         }

         this.B.b();
         this.B.a("remove");
         if (snowmanxx.I) {
            int snowmanxxx = snowmanxx.ae;
            int snowmanxxxx = snowmanxx.ag;
            if (snowmanxx.ad && this.a(snowmanxxx, snowmanxxxx, true)) {
               this.a(snowmanxxx, snowmanxxxx).b(snowmanxx);
            }

            this.f.remove(snowmanx--);
            this.b(snowmanxx);
         }

         this.B.b();
      }

      this.B.c("blockEntities");
      this.M = true;
      Iterator<akw> snowmanx = this.i.iterator();

      while (snowmanx.hasNext()) {
         akw snowmanxxx = snowmanx.next();
         if (!snowmanxxx.x() && snowmanxxx.t()) {
            cj snowmanxxxx = snowmanxxx.v();
            if (this.e(snowmanxxxx) && this.N.a(snowmanxxxx)) {
               try {
                  ((km)snowmanxxx).c();
               } catch (Throwable var7) {
                  b snowmanxxxxx = b.a(var7, "Ticking block entity");
                  c snowmanxxxxxx = snowmanxxxxx.a("Block entity being ticked");
                  snowmanxxx.a(snowmanxxxxxx);
                  throw new e(snowmanxxxxx);
               }
            }
         }

         if (snowmanxxx.x()) {
            snowmanx.remove();
            this.h.remove(snowmanxxx);
            if (this.e(snowmanxxx.v())) {
               this.f(snowmanxxx.v()).e(snowmanxxx.v());
            }
         }
      }

      this.M = false;
      if (!this.c.isEmpty()) {
         this.i.removeAll(this.c);
         this.h.removeAll(this.c);
         this.c.clear();
      }

      this.B.c("pendingBlockEntities");
      if (!this.b.isEmpty()) {
         for (int snowmanxxxx = 0; snowmanxxxx < this.b.size(); snowmanxxxx++) {
            akw snowmanxxxxx = this.b.get(snowmanxxxx);
            if (!snowmanxxxxx.x()) {
               if (!this.h.contains(snowmanxxxxx)) {
                  this.a(snowmanxxxxx);
               }

               if (this.e(snowmanxxxxx.v())) {
                  this.f(snowmanxxxxx.v()).a(snowmanxxxxx.v(), snowmanxxxxx);
               }

               this.h(snowmanxxxxx.v());
            }
         }

         this.b.clear();
      }

      this.B.b();
      this.B.b();
   }

   public boolean a(akw var1) {
      boolean snowman = this.h.add(snowman);
      if (snowman && snowman instanceof km) {
         this.i.add(snowman);
      }

      return snowman;
   }

   public void a(Collection<akw> var1) {
      if (this.M) {
         this.b.addAll(snowman);
      } else {
         for (akw snowman : snowman) {
            this.h.add(snowman);
            if (snowman instanceof km) {
               this.i.add(snowman);
            }
         }
      }
   }

   public void g(pk var1) {
      this.a(snowman, true);
   }

   public void a(pk var1, boolean var2) {
      int snowman = ns.c(snowman.s);
      int snowmanx = ns.c(snowman.u);
      int snowmanxx = 32;
      if (!snowman || this.a(snowman - snowmanxx, 0, snowmanx - snowmanxx, snowman + snowmanxx, 0, snowmanx + snowmanxx, true)) {
         snowman.P = snowman.s;
         snowman.Q = snowman.t;
         snowman.R = snowman.u;
         snowman.A = snowman.y;
         snowman.B = snowman.z;
         if (snowman && snowman.ad) {
            snowman.W++;
            if (snowman.m != null) {
               snowman.ak();
            } else {
               snowman.t_();
            }
         }

         this.B.a("chunkCheck");
         if (Double.isNaN(snowman.s) || Double.isInfinite(snowman.s)) {
            snowman.s = snowman.P;
         }

         if (Double.isNaN(snowman.t) || Double.isInfinite(snowman.t)) {
            snowman.t = snowman.Q;
         }

         if (Double.isNaN(snowman.u) || Double.isInfinite(snowman.u)) {
            snowman.u = snowman.R;
         }

         if (Double.isNaN(snowman.z) || Double.isInfinite(snowman.z)) {
            snowman.z = snowman.B;
         }

         if (Double.isNaN(snowman.y) || Double.isInfinite(snowman.y)) {
            snowman.y = snowman.A;
         }

         int snowmanxxx = ns.c(snowman.s / 16.0);
         int snowmanxxxx = ns.c(snowman.t / 16.0);
         int snowmanxxxxx = ns.c(snowman.u / 16.0);
         if (!snowman.ad || snowman.ae != snowmanxxx || snowman.af != snowmanxxxx || snowman.ag != snowmanxxxxx) {
            if (snowman.ad && this.a(snowman.ae, snowman.ag, true)) {
               this.a(snowman.ae, snowman.ag).a(snowman, snowman.af);
            }

            if (this.a(snowmanxxx, snowmanxxxxx, true)) {
               snowman.ad = true;
               this.a(snowmanxxx, snowmanxxxxx).a(snowman);
            } else {
               snowman.ad = false;
            }
         }

         this.B.b();
         if (snowman && snowman.ad && snowman.l != null) {
            if (!snowman.l.I && snowman.l.m == snowman) {
               this.g(snowman.l);
            } else {
               snowman.l.m = null;
               snowman.l = null;
            }
         }
      }
   }

   public boolean b(aug var1) {
      return this.a(snowman, null);
   }

   public boolean a(aug var1, pk var2) {
      List<pk> snowman = this.b(null, snowman);

      for (int snowmanx = 0; snowmanx < snowman.size(); snowmanx++) {
         pk snowmanxx = snowman.get(snowmanx);
         if (!snowmanxx.I && snowmanxx.k && snowmanxx != snowman && (snowman == null || snowman.m != snowmanxx && snowman.l != snowmanxx)) {
            return false;
         }
      }

      return true;
   }

   public boolean c(aug var1) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.d);
      int snowmanxx = ns.c(snowman.b);
      int snowmanxxx = ns.c(snowman.e);
      int snowmanxxxx = ns.c(snowman.c);
      int snowmanxxxxx = ns.c(snowman.f);
      cj.a snowmanxxxxxx = new cj.a();

      for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx <= snowmanx; snowmanxxxxxxx++) {
         for (int snowmanxxxxxxxx = snowmanxx; snowmanxxxxxxxx <= snowmanxxx; snowmanxxxxxxxx++) {
            for (int snowmanxxxxxxxxx = snowmanxxxx; snowmanxxxxxxxxx <= snowmanxxxxx; snowmanxxxxxxxxx++) {
               afh snowmanxxxxxxxxxx = this.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx)).c();
               if (snowmanxxxxxxxxxx.t() != arm.a) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean d(aug var1) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.d);
      int snowmanxx = ns.c(snowman.b);
      int snowmanxxx = ns.c(snowman.e);
      int snowmanxxxx = ns.c(snowman.c);
      int snowmanxxxxx = ns.c(snowman.f);
      cj.a snowmanxxxxxx = new cj.a();

      for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx <= snowmanx; snowmanxxxxxxx++) {
         for (int snowmanxxxxxxxx = snowmanxx; snowmanxxxxxxxx <= snowmanxxx; snowmanxxxxxxxx++) {
            for (int snowmanxxxxxxxxx = snowmanxxxx; snowmanxxxxxxxxx <= snowmanxxxxx; snowmanxxxxxxxxx++) {
               afh snowmanxxxxxxxxxx = this.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx)).c();
               if (snowmanxxxxxxxxxx.t().d()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean e(aug var1) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.d + 1.0);
      int snowmanxx = ns.c(snowman.b);
      int snowmanxxx = ns.c(snowman.e + 1.0);
      int snowmanxxxx = ns.c(snowman.c);
      int snowmanxxxxx = ns.c(snowman.f + 1.0);
      if (this.a(snowman, snowmanxx, snowmanxxxx, snowmanx, snowmanxxx, snowmanxxxxx, true)) {
         cj.a snowmanxxxxxx = new cj.a();

         for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx < snowmanx; snowmanxxxxxxx++) {
            for (int snowmanxxxxxxxx = snowmanxx; snowmanxxxxxxxx < snowmanxxx; snowmanxxxxxxxx++) {
               for (int snowmanxxxxxxxxx = snowmanxxxx; snowmanxxxxxxxxx < snowmanxxxxx; snowmanxxxxxxxxx++) {
                  afh snowmanxxxxxxxxxx = this.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx)).c();
                  if (snowmanxxxxxxxxxx == afi.ab || snowmanxxxxxxxxxx == afi.k || snowmanxxxxxxxxxx == afi.l) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean a(aug var1, arm var2, pk var3) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.d + 1.0);
      int snowmanxx = ns.c(snowman.b);
      int snowmanxxx = ns.c(snowman.e + 1.0);
      int snowmanxxxx = ns.c(snowman.c);
      int snowmanxxxxx = ns.c(snowman.f + 1.0);
      if (!this.a(snowman, snowmanxx, snowmanxxxx, snowmanx, snowmanxxx, snowmanxxxxx, true)) {
         return false;
      } else {
         boolean snowmanxxxxxx = false;
         aui snowmanxxxxxxx = new aui(0.0, 0.0, 0.0);
         cj.a snowmanxxxxxxxx = new cj.a();

         for (int snowmanxxxxxxxxx = snowman; snowmanxxxxxxxxx < snowmanx; snowmanxxxxxxxxx++) {
            for (int snowmanxxxxxxxxxx = snowmanxx; snowmanxxxxxxxxxx < snowmanxxx; snowmanxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxx = snowmanxxxx; snowmanxxxxxxxxxxx < snowmanxxxxx; snowmanxxxxxxxxxxx++) {
                  snowmanxxxxxxxx.c(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx);
                  alz snowmanxxxxxxxxxxxx = this.p(snowmanxxxxxxxx);
                  afh snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx.c();
                  if (snowmanxxxxxxxxxxxxx.t() == snowman) {
                     double snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxx + 1 - ahv.b(snowmanxxxxxxxxxxxx.b(ahv.b));
                     if (snowmanxxx >= snowmanxxxxxxxxxxxxxx) {
                        snowmanxxxxxx = true;
                        snowmanxxxxxxx = snowmanxxxxxxxxxxxxx.a(this, snowmanxxxxxxxx, snowman, snowmanxxxxxxx);
                     }
                  }
               }
            }
         }

         if (snowmanxxxxxxx.b() > 0.0 && snowman.aL()) {
            snowmanxxxxxxx = snowmanxxxxxxx.a();
            double snowmanxxxxxxxxx = 0.014;
            snowman.v = snowman.v + snowmanxxxxxxx.a * snowmanxxxxxxxxx;
            snowman.w = snowman.w + snowmanxxxxxxx.b * snowmanxxxxxxxxx;
            snowman.x = snowman.x + snowmanxxxxxxx.c * snowmanxxxxxxxxx;
         }

         return snowmanxxxxxx;
      }
   }

   public boolean a(aug var1, arm var2) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.d + 1.0);
      int snowmanxx = ns.c(snowman.b);
      int snowmanxxx = ns.c(snowman.e + 1.0);
      int snowmanxxxx = ns.c(snowman.c);
      int snowmanxxxxx = ns.c(snowman.f + 1.0);
      cj.a snowmanxxxxxx = new cj.a();

      for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx < snowmanx; snowmanxxxxxxx++) {
         for (int snowmanxxxxxxxx = snowmanxx; snowmanxxxxxxxx < snowmanxxx; snowmanxxxxxxxx++) {
            for (int snowmanxxxxxxxxx = snowmanxxxx; snowmanxxxxxxxxx < snowmanxxxxx; snowmanxxxxxxxxx++) {
               if (this.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx)).c().t() == snowman) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean b(aug var1, arm var2) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.d + 1.0);
      int snowmanxx = ns.c(snowman.b);
      int snowmanxxx = ns.c(snowman.e + 1.0);
      int snowmanxxxx = ns.c(snowman.c);
      int snowmanxxxxx = ns.c(snowman.f + 1.0);
      cj.a snowmanxxxxxx = new cj.a();

      for (int snowmanxxxxxxx = snowman; snowmanxxxxxxx < snowmanx; snowmanxxxxxxx++) {
         for (int snowmanxxxxxxxx = snowmanxx; snowmanxxxxxxxx < snowmanxxx; snowmanxxxxxxxx++) {
            for (int snowmanxxxxxxxxx = snowmanxxxx; snowmanxxxxxxxxx < snowmanxxxxx; snowmanxxxxxxxxx++) {
               alz snowmanxxxxxxxxxx = this.p(snowmanxxxxxx.c(snowmanxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx));
               afh snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.c();
               if (snowmanxxxxxxxxxxx.t() == snowman) {
                  int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx.b(ahv.b);
                  double snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx + 1;
                  if (snowmanxxxxxxxxxxxx < 8) {
                     snowmanxxxxxxxxxxxxx = snowmanxxxxxxxx + 1 - snowmanxxxxxxxxxxxx / 8.0;
                  }

                  if (snowmanxxxxxxxxxxxxx >= snowman.b) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9) {
      return this.a(snowman, snowman, snowman, snowman, snowman, false, snowman);
   }

   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      adi snowman = new adi(this, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      snowman.a();
      snowman.a(true);
      return snowman;
   }

   public float a(aui var1, aug var2) {
      double snowman = 1.0 / ((snowman.d - snowman.a) * 2.0 + 1.0);
      double snowmanx = 1.0 / ((snowman.e - snowman.b) * 2.0 + 1.0);
      double snowmanxx = 1.0 / ((snowman.f - snowman.c) * 2.0 + 1.0);
      double snowmanxxx = (1.0 - Math.floor(1.0 / snowman) * snowman) / 2.0;
      double snowmanxxxx = (1.0 - Math.floor(1.0 / snowmanxx) * snowmanxx) / 2.0;
      if (!(snowman < 0.0) && !(snowmanx < 0.0) && !(snowmanxx < 0.0)) {
         int snowmanxxxxx = 0;
         int snowmanxxxxxx = 0;

         for (float snowmanxxxxxxx = 0.0F; snowmanxxxxxxx <= 1.0F; snowmanxxxxxxx = (float)(snowmanxxxxxxx + snowman)) {
            for (float snowmanxxxxxxxx = 0.0F; snowmanxxxxxxxx <= 1.0F; snowmanxxxxxxxx = (float)(snowmanxxxxxxxx + snowmanx)) {
               for (float snowmanxxxxxxxxx = 0.0F; snowmanxxxxxxxxx <= 1.0F; snowmanxxxxxxxxx = (float)(snowmanxxxxxxxxx + snowmanxx)) {
                  double snowmanxxxxxxxxxx = snowman.a + (snowman.d - snowman.a) * snowmanxxxxxxx;
                  double snowmanxxxxxxxxxxx = snowman.b + (snowman.e - snowman.b) * snowmanxxxxxxxx;
                  double snowmanxxxxxxxxxxxx = snowman.c + (snowman.f - snowman.c) * snowmanxxxxxxxxx;
                  if (this.a(new aui(snowmanxxxxxxxxxx + snowmanxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx + snowmanxxxx), snowman) == null) {
                     snowmanxxxxx++;
                  }

                  snowmanxxxxxx++;
               }
            }
         }

         return (float)snowmanxxxxx / snowmanxxxxxx;
      } else {
         return 0.0F;
      }
   }

   public boolean a(wn var1, cj var2, cq var3) {
      snowman = snowman.a(snowman);
      if (this.p(snowman).c() == afi.ab) {
         this.a(snowman, 1004, snowman, 0);
         this.g(snowman);
         return true;
      } else {
         return false;
      }
   }

   public String z() {
      return "All: " + this.f.size();
   }

   public String A() {
      return this.v.f();
   }

   @Override
   public akw s(cj var1) {
      if (!this.a(snowman)) {
         return null;
      } else {
         akw snowman = null;
         if (this.M) {
            for (int snowmanx = 0; snowmanx < this.b.size(); snowmanx++) {
               akw snowmanxx = this.b.get(snowmanx);
               if (!snowmanxx.x() && snowmanxx.v().equals(snowman)) {
                  snowman = snowmanxx;
                  break;
               }
            }
         }

         if (snowman == null) {
            snowman = this.f(snowman).a(snowman, amy.a.a);
         }

         if (snowman == null) {
            for (int snowmanxx = 0; snowmanxx < this.b.size(); snowmanxx++) {
               akw snowmanxxx = this.b.get(snowmanxx);
               if (!snowmanxxx.x() && snowmanxxx.v().equals(snowman)) {
                  snowman = snowmanxxx;
                  break;
               }
            }
         }

         return snowman;
      }
   }

   public void a(cj var1, akw var2) {
      if (snowman != null && !snowman.x()) {
         if (this.M) {
            snowman.a(snowman);
            Iterator<akw> snowman = this.b.iterator();

            while (snowman.hasNext()) {
               akw snowmanx = snowman.next();
               if (snowmanx.v().equals(snowman)) {
                  snowmanx.y();
                  snowman.remove();
               }
            }

            this.b.add(snowman);
         } else {
            this.a(snowman);
            this.f(snowman).a(snowman, snowman);
         }
      }
   }

   public void t(cj var1) {
      akw snowman = this.s(snowman);
      if (snowman != null && this.M) {
         snowman.y();
         this.b.remove(snowman);
      } else {
         if (snowman != null) {
            this.b.remove(snowman);
            this.h.remove(snowman);
            this.i.remove(snowman);
         }

         this.f(snowman).e(snowman);
      }
   }

   public void b(akw var1) {
      this.c.add(snowman);
   }

   public boolean u(cj var1) {
      alz snowman = this.p(snowman);
      aug snowmanx = snowman.c().a(this, snowman, snowman);
      return snowmanx != null && snowmanx.a() >= 1.0;
   }

   public static boolean a(adq var0, cj var1) {
      alz snowman = snowman.p(snowman);
      afh snowmanx = snowman.c();
      if (snowmanx.t().k() && snowmanx.d()) {
         return true;
      } else if (snowmanx instanceof aju) {
         return snowman.b(aju.b) == aju.a.a;
      } else if (snowmanx instanceof ahh) {
         return snowman.b(ahh.a) == ahh.a.a;
      } else if (snowmanx instanceof ahn) {
         return true;
      } else {
         return snowmanx instanceof ajp ? snowman.b(ajp.a) == 7 : false;
      }
   }

   public boolean d(cj var1, boolean var2) {
      if (!this.a(snowman)) {
         return snowman;
      } else {
         amy snowman = this.v.a(snowman);
         if (snowman.f()) {
            return snowman;
         } else {
            afh snowmanx = this.p(snowman).c();
            return snowmanx.t().k() && snowmanx.d();
         }
      }
   }

   public void B() {
      int snowman = this.a(1.0F);
      if (snowman != this.I) {
         this.I = snowman;
      }
   }

   public void a(boolean var1, boolean var2) {
      this.F = snowman;
      this.G = snowman;
   }

   public void c() {
      this.p();
   }

   protected void C() {
      if (this.x.p()) {
         this.p = 1.0F;
         if (this.x.n()) {
            this.r = 1.0F;
         }
      }
   }

   protected void p() {
      if (!this.t.o()) {
         if (!this.D) {
            int snowman = this.x.A();
            if (snowman > 0) {
               this.x.i(--snowman);
               this.x.f(this.x.n() ? 1 : 2);
               this.x.g(this.x.p() ? 1 : 2);
            }

            int snowmanx = this.x.o();
            if (snowmanx <= 0) {
               if (this.x.n()) {
                  this.x.f(this.s.nextInt(12000) + 3600);
               } else {
                  this.x.f(this.s.nextInt(168000) + 12000);
               }
            } else {
               this.x.f(--snowmanx);
               if (snowmanx <= 0) {
                  this.x.a(!this.x.n());
               }
            }

            this.q = this.r;
            if (this.x.n()) {
               this.r = (float)(this.r + 0.01);
            } else {
               this.r = (float)(this.r - 0.01);
            }

            this.r = ns.a(this.r, 0.0F, 1.0F);
            int snowmanxx = this.x.q();
            if (snowmanxx <= 0) {
               if (this.x.p()) {
                  this.x.g(this.s.nextInt(12000) + 12000);
               } else {
                  this.x.g(this.s.nextInt(168000) + 12000);
               }
            } else {
               this.x.g(--snowmanxx);
               if (snowmanxx <= 0) {
                  this.x.b(!this.x.p());
               }
            }

            this.o = this.p;
            if (this.x.p()) {
               this.p = (float)(this.p + 0.01);
            } else {
               this.p = (float)(this.p - 0.01);
            }

            this.p = ns.a(this.p, 0.0F, 1.0F);
         }
      }
   }

   protected void D() {
      this.E.clear();
      this.B.a("buildList");

      for (int snowman = 0; snowman < this.j.size(); snowman++) {
         wn snowmanx = this.j.get(snowman);
         int snowmanxx = ns.c(snowmanx.s / 16.0);
         int snowmanxxx = ns.c(snowmanx.u / 16.0);
         int snowmanxxxx = this.q();

         for (int snowmanxxxxx = -snowmanxxxx; snowmanxxxxx <= snowmanxxxx; snowmanxxxxx++) {
            for (int snowmanxxxxxx = -snowmanxxxx; snowmanxxxxxx <= snowmanxxxx; snowmanxxxxxx++) {
               this.E.add(new adg(snowmanxxxxx + snowmanxx, snowmanxxxxxx + snowmanxxx));
            }
         }
      }

      this.B.b();
      if (this.L > 0) {
         this.L--;
      }

      this.B.a("playerCheckLight");
      if (!this.j.isEmpty()) {
         int snowman = this.s.nextInt(this.j.size());
         wn snowmanx = this.j.get(snowman);
         int snowmanxx = ns.c(snowmanx.s) + this.s.nextInt(11) - 5;
         int snowmanxxx = ns.c(snowmanx.t) + this.s.nextInt(11) - 5;
         int snowmanxxxx = ns.c(snowmanx.u) + this.s.nextInt(11) - 5;
         this.x(new cj(snowmanxx, snowmanxxx, snowmanxxxx));
      }

      this.B.b();
   }

   protected abstract int q();

   protected void a(int var1, int var2, amy var3) {
      this.B.c("moodSound");
      if (this.L == 0 && !this.D) {
         this.m = this.m * 3 + 1013904223;
         int snowman = this.m >> 2;
         int snowmanx = snowman & 15;
         int snowmanxx = snowman >> 8 & 15;
         int snowmanxxx = snowman >> 16 & 0xFF;
         cj snowmanxxxx = new cj(snowmanx, snowmanxxx, snowmanxx);
         afh snowmanxxxxx = snowman.a(snowmanxxxx);
         snowmanx += snowman;
         snowmanxx += snowman;
         if (snowmanxxxxx.t() == arm.a && this.k(snowmanxxxx) <= this.s.nextInt(8) && this.b(ads.a, snowmanxxxx) <= 0) {
            wn snowmanxxxxxx = this.a(snowmanx + 0.5, snowmanxxx + 0.5, snowmanxx + 0.5, 8.0);
            if (snowmanxxxxxx != null && snowmanxxxxxx.e(snowmanx + 0.5, snowmanxxx + 0.5, snowmanxx + 0.5) > 4.0) {
               this.a(snowmanx + 0.5, snowmanxxx + 0.5, snowmanxx + 0.5, "ambient.cave.cave", 0.7F, 0.8F + this.s.nextFloat() * 0.2F);
               this.L = this.s.nextInt(12000) + 6000;
            }
         }
      }

      this.B.c("checkLight");
      snowman.m();
   }

   protected void h() {
      this.D();
   }

   public void a(afh var1, cj var2, Random var3) {
      this.e = true;
      snowman.b(this, snowman, this.p(snowman), snowman);
      this.e = false;
   }

   public boolean v(cj var1) {
      return this.e(snowman, false);
   }

   public boolean w(cj var1) {
      return this.e(snowman, true);
   }

   public boolean e(cj var1, boolean var2) {
      ady snowman = this.b(snowman);
      float snowmanx = snowman.a(snowman);
      if (snowmanx > 0.15F) {
         return false;
      } else {
         if (snowman.o() >= 0 && snowman.o() < 256 && this.b(ads.b, snowman) < 10) {
            alz snowmanxx = this.p(snowman);
            afh snowmanxxx = snowmanxx.c();
            if ((snowmanxxx == afi.j || snowmanxxx == afi.i) && snowmanxx.b(ahv.b) == 0) {
               if (!snowman) {
                  return true;
               }

               boolean snowmanxxxx = this.F(snowman.e()) && this.F(snowman.f()) && this.F(snowman.c()) && this.F(snowman.d());
               if (!snowmanxxxx) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private boolean F(cj var1) {
      return this.p(snowman).c().t() == arm.h;
   }

   public boolean f(cj var1, boolean var2) {
      ady snowman = this.b(snowman);
      float snowmanx = snowman.a(snowman);
      if (snowmanx > 0.15F) {
         return false;
      } else if (!snowman) {
         return true;
      } else {
         if (snowman.o() >= 0 && snowman.o() < 256 && this.b(ads.b, snowman) < 10) {
            afh snowmanxx = this.p(snowman).c();
            if (snowmanxx.t() == arm.a && afi.aH.d(this, snowman)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean x(cj var1) {
      boolean snowman = false;
      if (!this.t.o()) {
         snowman |= this.c(ads.a, snowman);
      }

      return snowman | this.c(ads.b, snowman);
   }

   private int a(cj var1, ads var2) {
      if (snowman == ads.a && this.i(snowman)) {
         return 15;
      } else {
         afh snowman = this.p(snowman).c();
         int snowmanx = snowman == ads.a ? 0 : snowman.r();
         int snowmanxx = snowman.p();
         if (snowmanxx >= 15 && snowman.r() > 0) {
            snowmanxx = 1;
         }

         if (snowmanxx < 1) {
            snowmanxx = 1;
         }

         if (snowmanxx >= 15) {
            return 0;
         } else if (snowmanx >= 14) {
            return snowmanx;
         } else {
            for (cq snowmanxxx : cq.values()) {
               cj snowmanxxxx = snowman.a(snowmanxxx);
               int snowmanxxxxx = this.b(snowman, snowmanxxxx) - snowmanxx;
               if (snowmanxxxxx > snowmanx) {
                  snowmanx = snowmanxxxxx;
               }

               if (snowmanx >= 14) {
                  return snowmanx;
               }
            }

            return snowmanx;
         }
      }
   }

   public boolean c(ads var1, cj var2) {
      if (!this.a(snowman, 17, false)) {
         return false;
      } else {
         int snowman = 0;
         int snowmanx = 0;
         this.B.a("getBrightness");
         int snowmanxx = this.b(snowman, snowman);
         int snowmanxxx = this.a(snowman, snowman);
         int snowmanxxxx = snowman.n();
         int snowmanxxxxx = snowman.o();
         int snowmanxxxxxx = snowman.p();
         if (snowmanxxx > snowmanxx) {
            this.H[snowmanx++] = 133152;
         } else if (snowmanxxx < snowmanxx) {
            this.H[snowmanx++] = 133152 | snowmanxx << 18;

            while (snowman < snowmanx) {
               int snowmanxxxxxxx = this.H[snowman++];
               int snowmanxxxxxxxx = (snowmanxxxxxxx & 63) - 32 + snowmanxxxx;
               int snowmanxxxxxxxxx = (snowmanxxxxxxx >> 6 & 63) - 32 + snowmanxxxxx;
               int snowmanxxxxxxxxxx = (snowmanxxxxxxx >> 12 & 63) - 32 + snowmanxxxxxx;
               int snowmanxxxxxxxxxxx = snowmanxxxxxxx >> 18 & 15;
               cj snowmanxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx);
               int snowmanxxxxxxxxxxxxx = this.b(snowman, snowmanxxxxxxxxxxxx);
               if (snowmanxxxxxxxxxxxxx == snowmanxxxxxxxxxxx) {
                  this.a(snowman, snowmanxxxxxxxxxxxx, 0);
                  if (snowmanxxxxxxxxxxx > 0) {
                     int snowmanxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxx - snowmanxxxx);
                     int snowmanxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxx - snowmanxxxxx);
                     int snowmanxxxxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxx - snowmanxxxxxx);
                     if (snowmanxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxx < 17) {
                        cj.a snowmanxxxxxxxxxxxxxxxxx = new cj.a();

                        for (cq snowmanxxxxxxxxxxxxxxxxxx : cq.values()) {
                           int snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx.g();
                           int snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx.h();
                           int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx.i();
                           snowmanxxxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx);
                           int snowmanxxxxxxxxxxxxxxxxxxxxxx = Math.max(1, this.p(snowmanxxxxxxxxxxxxxxxxx).c().p());
                           snowmanxxxxxxxxxxxxx = this.b(snowman, snowmanxxxxxxxxxxxxxxxxx);
                           if (snowmanxxxxxxxxxxxxx == snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxx && snowmanx < this.H.length) {
                              this.H[snowmanx++] = snowmanxxxxxxxxxxxxxxxxxxx - snowmanxxxx + 32
                                 | snowmanxxxxxxxxxxxxxxxxxxxx - snowmanxxxxx + 32 << 6
                                 | snowmanxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxx + 32 << 12
                                 | snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxx << 18;
                           }
                        }
                     }
                  }
               }
            }

            snowman = 0;
         }

         this.B.b();
         this.B.a("checkedPosition < toCheckCount");

         while (snowman < snowmanx) {
            int snowmanxxxxxxx = this.H[snowman++];
            int snowmanxxxxxxxx = (snowmanxxxxxxx & 63) - 32 + snowmanxxxx;
            int snowmanxxxxxxxxx = (snowmanxxxxxxx >> 6 & 63) - 32 + snowmanxxxxx;
            int snowmanxxxxxxxxxx = (snowmanxxxxxxx >> 12 & 63) - 32 + snowmanxxxxxx;
            cj snowmanxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx);
            int snowmanxxxxxxxxxxxx = this.b(snowman, snowmanxxxxxxxxxxx);
            int snowmanxxxxxxxxxxxxx = this.a(snowmanxxxxxxxxxxx, snowman);
            if (snowmanxxxxxxxxxxxxx != snowmanxxxxxxxxxxxx) {
               this.a(snowman, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxx);
               if (snowmanxxxxxxxxxxxxx > snowmanxxxxxxxxxxxx) {
                  int snowmanxxxxxxxxxxxxxx = Math.abs(snowmanxxxxxxxx - snowmanxxxx);
                  int snowmanxxxxxxxxxxxxxxx = Math.abs(snowmanxxxxxxxxx - snowmanxxxxx);
                  int snowmanxxxxxxxxxxxxxxxx = Math.abs(snowmanxxxxxxxxxx - snowmanxxxxxx);
                  boolean snowmanxxxxxxxxxxxxxxxxx = snowmanx < this.H.length - 6;
                  if (snowmanxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxx < 17 && snowmanxxxxxxxxxxxxxxxxx) {
                     if (this.b(snowman, snowmanxxxxxxxxxxx.e()) < snowmanxxxxxxxxxxxxx) {
                        this.H[snowmanx++] = snowmanxxxxxxxx - 1 - snowmanxxxx + 32 + (snowmanxxxxxxxxx - snowmanxxxxx + 32 << 6) + (snowmanxxxxxxxxxx - snowmanxxxxxx + 32 << 12);
                     }

                     if (this.b(snowman, snowmanxxxxxxxxxxx.f()) < snowmanxxxxxxxxxxxxx) {
                        this.H[snowmanx++] = snowmanxxxxxxxx + 1 - snowmanxxxx + 32 + (snowmanxxxxxxxxx - snowmanxxxxx + 32 << 6) + (snowmanxxxxxxxxxx - snowmanxxxxxx + 32 << 12);
                     }

                     if (this.b(snowman, snowmanxxxxxxxxxxx.b()) < snowmanxxxxxxxxxxxxx) {
                        this.H[snowmanx++] = snowmanxxxxxxxx - snowmanxxxx + 32 + (snowmanxxxxxxxxx - 1 - snowmanxxxxx + 32 << 6) + (snowmanxxxxxxxxxx - snowmanxxxxxx + 32 << 12);
                     }

                     if (this.b(snowman, snowmanxxxxxxxxxxx.a()) < snowmanxxxxxxxxxxxxx) {
                        this.H[snowmanx++] = snowmanxxxxxxxx - snowmanxxxx + 32 + (snowmanxxxxxxxxx + 1 - snowmanxxxxx + 32 << 6) + (snowmanxxxxxxxxxx - snowmanxxxxxx + 32 << 12);
                     }

                     if (this.b(snowman, snowmanxxxxxxxxxxx.c()) < snowmanxxxxxxxxxxxxx) {
                        this.H[snowmanx++] = snowmanxxxxxxxx - snowmanxxxx + 32 + (snowmanxxxxxxxxx - snowmanxxxxx + 32 << 6) + (snowmanxxxxxxxxxx - 1 - snowmanxxxxxx + 32 << 12);
                     }

                     if (this.b(snowman, snowmanxxxxxxxxxxx.d()) < snowmanxxxxxxxxxxxxx) {
                        this.H[snowmanx++] = snowmanxxxxxxxx - snowmanxxxx + 32 + (snowmanxxxxxxxxx - snowmanxxxxx + 32 << 6) + (snowmanxxxxxxxxxx + 1 - snowmanxxxxxx + 32 << 12);
                     }
                  }
               }
            }
         }

         this.B.b();
         return true;
      }
   }

   public boolean a(boolean var1) {
      return false;
   }

   public List<adw> a(amy var1, boolean var2) {
      return null;
   }

   public List<adw> a(aqe var1, boolean var2) {
      return null;
   }

   public List<pk> b(pk var1, aug var2) {
      return this.a(snowman, snowman, po.d);
   }

   public List<pk> a(pk var1, aug var2, Predicate<? super pk> var3) {
      List<pk> snowman = Lists.newArrayList();
      int snowmanx = ns.c((snowman.a - 2.0) / 16.0);
      int snowmanxx = ns.c((snowman.d + 2.0) / 16.0);
      int snowmanxxx = ns.c((snowman.c - 2.0) / 16.0);
      int snowmanxxxx = ns.c((snowman.f + 2.0) / 16.0);

      for (int snowmanxxxxx = snowmanx; snowmanxxxxx <= snowmanxx; snowmanxxxxx++) {
         for (int snowmanxxxxxx = snowmanxxx; snowmanxxxxxx <= snowmanxxxx; snowmanxxxxxx++) {
            if (this.a(snowmanxxxxx, snowmanxxxxxx, true)) {
               this.a(snowmanxxxxx, snowmanxxxxxx).a(snowman, snowman, snowman, snowman);
            }
         }
      }

      return snowman;
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, Predicate<? super T> var2) {
      List<T> snowman = Lists.newArrayList();

      for (pk snowmanx : this.f) {
         if (snowman.isAssignableFrom(snowmanx.getClass()) && snowman.apply(snowmanx)) {
            snowman.add((T)snowmanx);
         }
      }

      return snowman;
   }

   public <T extends pk> List<T> b(Class<? extends T> var1, Predicate<? super T> var2) {
      List<T> snowman = Lists.newArrayList();

      for (pk snowmanx : this.j) {
         if (snowman.isAssignableFrom(snowmanx.getClass()) && snowman.apply(snowmanx)) {
            snowman.add((T)snowmanx);
         }
      }

      return snowman;
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, aug var2) {
      return this.a(snowman, snowman, po.d);
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, aug var2, Predicate<? super T> var3) {
      int snowman = ns.c((snowman.a - 2.0) / 16.0);
      int snowmanx = ns.c((snowman.d + 2.0) / 16.0);
      int snowmanxx = ns.c((snowman.c - 2.0) / 16.0);
      int snowmanxxx = ns.c((snowman.f + 2.0) / 16.0);
      List<T> snowmanxxxx = Lists.newArrayList();

      for (int snowmanxxxxx = snowman; snowmanxxxxx <= snowmanx; snowmanxxxxx++) {
         for (int snowmanxxxxxx = snowmanxx; snowmanxxxxxx <= snowmanxxx; snowmanxxxxxx++) {
            if (this.a(snowmanxxxxx, snowmanxxxxxx, true)) {
               this.a(snowmanxxxxx, snowmanxxxxxx).a(snowman, snowman, snowmanxxxx, snowman);
            }
         }
      }

      return snowmanxxxx;
   }

   public <T extends pk> T a(Class<? extends T> var1, aug var2, T var3) {
      List<T> snowman = this.a(snowman, snowman);
      T snowmanx = null;
      double snowmanxx = Double.MAX_VALUE;

      for (int snowmanxxx = 0; snowmanxxx < snowman.size(); snowmanxxx++) {
         T snowmanxxxx = (T)snowman.get(snowmanxxx);
         if (snowmanxxxx != snowman && po.d.apply(snowmanxxxx)) {
            double snowmanxxxxx = snowman.h(snowmanxxxx);
            if (!(snowmanxxxxx > snowmanxx)) {
               snowmanx = snowmanxxxx;
               snowmanxx = snowmanxxxxx;
            }
         }
      }

      return snowmanx;
   }

   public pk a(int var1) {
      return this.l.a(snowman);
   }

   public List<pk> E() {
      return this.f;
   }

   public void b(cj var1, akw var2) {
      if (this.e(snowman)) {
         this.f(snowman).e();
      }
   }

   public int a(Class<?> var1) {
      int snowman = 0;

      for (pk snowmanx : this.f) {
         if ((!(snowmanx instanceof ps) || !((ps)snowmanx).bZ()) && snowman.isAssignableFrom(snowmanx.getClass())) {
            snowman++;
         }
      }

      return snowman;
   }

   public void b(Collection<pk> var1) {
      this.f.addAll(snowman);

      for (pk snowman : snowman) {
         this.a(snowman);
      }
   }

   public void c(Collection<pk> var1) {
      this.g.addAll(snowman);
   }

   public boolean a(afh var1, cj var2, boolean var3, cq var4, pk var5, zx var6) {
      afh snowman = this.p(snowman).c();
      aug snowmanx = snowman ? null : snowman.a(this, snowman, snowman.Q());
      if (snowmanx != null && !this.a(snowmanx, snowman)) {
         return false;
      } else {
         return snowman.t() == arm.q && snowman == afi.cf ? true : snowman.t().j() && snowman.a(this, snowman, snowman, snowman);
      }
   }

   public int F() {
      return this.a;
   }

   public void b(int var1) {
      this.a = snowman;
   }

   @Override
   public int a(cj var1, cq var2) {
      alz snowman = this.p(snowman);
      return snowman.c().b(this, snowman, snowman, snowman);
   }

   @Override
   public adr G() {
      return this.x.u();
   }

   public int y(cj var1) {
      int snowman = 0;
      snowman = Math.max(snowman, this.a(snowman.b(), cq.a));
      if (snowman >= 15) {
         return snowman;
      } else {
         snowman = Math.max(snowman, this.a(snowman.a(), cq.b));
         if (snowman >= 15) {
            return snowman;
         } else {
            snowman = Math.max(snowman, this.a(snowman.c(), cq.c));
            if (snowman >= 15) {
               return snowman;
            } else {
               snowman = Math.max(snowman, this.a(snowman.d(), cq.d));
               if (snowman >= 15) {
                  return snowman;
               } else {
                  snowman = Math.max(snowman, this.a(snowman.e(), cq.e));
                  if (snowman >= 15) {
                     return snowman;
                  } else {
                     snowman = Math.max(snowman, this.a(snowman.f(), cq.f));
                     return snowman >= 15 ? snowman : snowman;
                  }
               }
            }
         }
      }
   }

   public boolean b(cj var1, cq var2) {
      return this.c(snowman, snowman) > 0;
   }

   public int c(cj var1, cq var2) {
      alz snowman = this.p(snowman);
      afh snowmanx = snowman.c();
      return snowmanx.v() ? this.y(snowman) : snowmanx.a(this, snowman, snowman, snowman);
   }

   public boolean z(cj var1) {
      if (this.c(snowman.b(), cq.a) > 0) {
         return true;
      } else if (this.c(snowman.a(), cq.b) > 0) {
         return true;
      } else if (this.c(snowman.c(), cq.c) > 0) {
         return true;
      } else if (this.c(snowman.d(), cq.d) > 0) {
         return true;
      } else {
         return this.c(snowman.e(), cq.e) > 0 ? true : this.c(snowman.f(), cq.f) > 0;
      }
   }

   public int A(cj var1) {
      int snowman = 0;

      for (cq snowmanx : cq.values()) {
         int snowmanxx = this.c(snowman.a(snowmanx), snowmanx);
         if (snowmanxx >= 15) {
            return 15;
         }

         if (snowmanxx > snowman) {
            snowman = snowmanxx;
         }
      }

      return snowman;
   }

   public wn a(pk var1, double var2) {
      return this.a(snowman.s, snowman.t, snowman.u, snowman);
   }

   public wn a(double var1, double var3, double var5, double var7) {
      double snowman = -1.0;
      wn snowmanx = null;

      for (int snowmanxx = 0; snowmanxx < this.j.size(); snowmanxx++) {
         wn snowmanxxx = this.j.get(snowmanxx);
         if (po.d.apply(snowmanxxx)) {
            double snowmanxxxx = snowmanxxx.e(snowman, snowman, snowman);
            if ((snowman < 0.0 || snowmanxxxx < snowman * snowman) && (snowman == -1.0 || snowmanxxxx < snowman)) {
               snowman = snowmanxxxx;
               snowmanx = snowmanxxx;
            }
         }
      }

      return snowmanx;
   }

   public boolean b(double var1, double var3, double var5, double var7) {
      for (int snowman = 0; snowman < this.j.size(); snowman++) {
         wn snowmanx = this.j.get(snowman);
         if (po.d.apply(snowmanx)) {
            double snowmanxx = snowmanx.e(snowman, snowman, snowman);
            if (snowman < 0.0 || snowmanxx < snowman * snowman) {
               return true;
            }
         }
      }

      return false;
   }

   public wn a(String var1) {
      for (int snowman = 0; snowman < this.j.size(); snowman++) {
         wn snowmanx = this.j.get(snowman);
         if (snowman.equals(snowmanx.e_())) {
            return snowmanx;
         }
      }

      return null;
   }

   public wn b(UUID var1) {
      for (int snowman = 0; snowman < this.j.size(); snowman++) {
         wn snowmanx = this.j.get(snowman);
         if (snowman.equals(snowmanx.aK())) {
            return snowmanx;
         }
      }

      return null;
   }

   public void H() {
   }

   public void I() throws adn {
      this.w.c();
   }

   public void a(long var1) {
      this.x.b(snowman);
   }

   public long J() {
      return this.x.b();
   }

   public long K() {
      return this.x.f();
   }

   public long L() {
      return this.x.g();
   }

   public void b(long var1) {
      this.x.c(snowman);
   }

   public cj M() {
      cj snowman = new cj(this.x.c(), this.x.d(), this.x.e());
      if (!this.af().a(snowman)) {
         snowman = this.m(new cj(this.af().f(), 0.0, this.af().g()));
      }

      return snowman;
   }

   public void B(cj var1) {
      this.x.a(snowman);
   }

   public void h(pk var1) {
      int snowman = ns.c(snowman.s / 16.0);
      int snowmanx = ns.c(snowman.u / 16.0);
      int snowmanxx = 2;

      for (int snowmanxxx = snowman - snowmanxx; snowmanxxx <= snowman + snowmanxx; snowmanxxx++) {
         for (int snowmanxxxx = snowmanx - snowmanxx; snowmanxxxx <= snowmanx + snowmanxx; snowmanxxxx++) {
            this.a(snowmanxxx, snowmanxxxx);
         }
      }

      if (!this.f.contains(snowman)) {
         this.f.add(snowman);
      }
   }

   public boolean a(wn var1, cj var2) {
      return true;
   }

   public void a(pk var1, byte var2) {
   }

   public amv N() {
      return this.v;
   }

   public void c(cj var1, afh var2, int var3, int var4) {
      snowman.a(this, snowman, this.p(snowman), snowman, snowman);
   }

   public atp O() {
      return this.w;
   }

   public ato P() {
      return this.x;
   }

   public adk Q() {
      return this.x.x();
   }

   public void d() {
   }

   public float h(float var1) {
      return (this.q + (this.r - this.q) * snowman) * this.j(snowman);
   }

   public void i(float var1) {
      this.q = snowman;
      this.r = snowman;
   }

   public float j(float var1) {
      return this.o + (this.p - this.o) * snowman;
   }

   public void k(float var1) {
      this.o = snowman;
      this.p = snowman;
   }

   public boolean R() {
      return this.h(1.0F) > 0.9;
   }

   public boolean S() {
      return this.j(1.0F) > 0.2;
   }

   public boolean C(cj var1) {
      if (!this.S()) {
         return false;
      } else if (!this.i(snowman)) {
         return false;
      } else if (this.q(snowman).o() > snowman.o()) {
         return false;
      } else {
         ady snowman = this.b(snowman);
         if (snowman.d()) {
            return false;
         } else {
            return this.f(snowman, false) ? false : snowman.e();
         }
      }
   }

   public boolean D(cj var1) {
      ady snowman = this.b(snowman);
      return snowman.f();
   }

   public aua T() {
      return this.z;
   }

   public void a(String var1, ate var2) {
      this.z.a(snowman, snowman);
   }

   public ate a(Class<? extends ate> var1, String var2) {
      return this.z.a(snowman, snowman);
   }

   public int b(String var1) {
      return this.z.a(snowman);
   }

   public void a(int var1, cj var2, int var3) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         this.u.get(snowman).a(snowman, snowman, snowman);
      }
   }

   public void b(int var1, cj var2, int var3) {
      this.a(null, snowman, snowman, snowman);
   }

   public void a(wn var1, int var2, cj var3, int var4) {
      try {
         for (int snowman = 0; snowman < this.u.size(); snowman++) {
            this.u.get(snowman).a(snowman, snowman, snowman, snowman);
         }
      } catch (Throwable var8) {
         b snowman = b.a(var8, "Playing level event");
         c snowmanx = snowman.a("Level event being played");
         snowmanx.a("Block coordinates", c.a(snowman));
         snowmanx.a("Event source", snowman);
         snowmanx.a("Event type", snowman);
         snowmanx.a("Event data", snowman);
         throw new e(snowman);
      }
   }

   public int U() {
      return 256;
   }

   public int V() {
      return this.t.o() ? 128 : 256;
   }

   public Random a(int var1, int var2, int var3) {
      long snowman = snowman * 341873128712L + snowman * 132897987541L + this.P().b() + snowman;
      this.s.setSeed(snowman);
      return this.s;
   }

   public cj a(String var1, cj var2) {
      return this.N().a(this, snowman, snowman);
   }

   @Override
   public boolean W() {
      return false;
   }

   public double X() {
      return this.x.u() == adr.c ? 0.0 : 63.0;
   }

   public c a(b var1) {
      c snowman = snowman.a("Affected level", 1);
      snowman.a("Level name", this.x == null ? "????" : this.x.k());
      snowman.a("All players", new Callable<String>() {
         public String a() {
            return adm.this.j.size() + " total; " + adm.this.j.toString();
         }
      });
      snowman.a("Chunk stats", new Callable<String>() {
         public String a() {
            return adm.this.v.f();
         }
      });

      try {
         this.x.a(snowman);
      } catch (Throwable var4) {
         snowman.a("Level Data Unobtainable", var4);
      }

      return snowman;
   }

   public void c(int var1, cj var2, int var3) {
      for (int snowman = 0; snowman < this.u.size(); snowman++) {
         ado snowmanx = this.u.get(snowman);
         snowmanx.b(snowman, snowman, snowman);
      }
   }

   public Calendar Y() {
      if (this.K() % 600L == 0L) {
         this.K.setTimeInMillis(MinecraftServer.az());
      }

      return this.K;
   }

   public void a(double var1, double var3, double var5, double var7, double var9, double var11, dn var13) {
   }

   public auo Z() {
      return this.C;
   }

   public void e(cj var1, afh var2) {
      for (cq snowman : cq.c.a) {
         cj snowmanx = snowman.a(snowman);
         if (this.e(snowmanx)) {
            alz snowmanxx = this.p(snowmanx);
            if (afi.cj.e(snowmanxx.c())) {
               snowmanxx.c().a(this, snowmanx, snowmanxx, snowman);
            } else if (snowmanxx.c().v()) {
               snowmanx = snowmanx.a(snowman);
               snowmanxx = this.p(snowmanx);
               if (afi.cj.e(snowmanxx.c())) {
                  snowmanxx.c().a(this, snowmanx, snowmanxx, snowman);
               }
            }
         }
      }
   }

   public ok E(cj var1) {
      long snowman = 0L;
      float snowmanx = 0.0F;
      if (this.e(snowman)) {
         snowmanx = this.y();
         snowman = this.f(snowman).w();
      }

      return new ok(this.aa(), this.L(), snowman, snowmanx);
   }

   public oj aa() {
      return this.P().y();
   }

   public int ab() {
      return this.I;
   }

   public void c(int var1) {
      this.I = snowman;
   }

   public int ac() {
      return this.J;
   }

   public void d(int var1) {
      this.J = snowman;
   }

   public boolean ad() {
      return this.y;
   }

   public th ae() {
      return this.A;
   }

   public ams af() {
      return this.N;
   }

   public boolean c(int var1, int var2) {
      cj snowman = this.M();
      int snowmanx = snowman * 16 + 8 - snowman.n();
      int snowmanxx = snowman * 16 + 8 - snowman.p();
      int snowmanxxx = 128;
      return snowmanx >= -snowmanxxx && snowmanx <= snowmanxxx && snowmanxx >= -snowmanxxx && snowmanxx <= snowmanxxx;
   }
}
