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
      this.w = ☃;
      this.B = ☃;
      this.x = ☃;
      this.t = ☃;
      this.D = ☃;
      this.N = ☃.r();
   }

   public adm b() {
      return this;
   }

   @Override
   public ady b(final cj var1) {
      if (this.e(☃)) {
         amy ☃ = this.f(☃);

         try {
            return ☃.a(☃, this.t.m());
         } catch (Throwable var6) {
            b ☃x = b.a(var6, "Getting biome");
            c ☃xx = ☃x.a("Coordinates of biome request");
            ☃xx.a("Location", new Callable<String>() {
               public String a() throws Exception {
                  return c.a(☃);
               }
            });
            throw new e(☃x);
         }
      } else {
         return this.t.m().a(☃, ady.q);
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
      cj ☃ = new cj(☃.n(), this.F(), ☃.p());

      while (!this.d(☃.a())) {
         ☃ = ☃.a();
      }

      return this.p(☃).c();
   }

   private boolean a(cj var1) {
      return ☃.n() >= -30000000 && ☃.p() >= -30000000 && ☃.n() < 30000000 && ☃.p() < 30000000 && ☃.o() >= 0 && ☃.o() < 256;
   }

   @Override
   public boolean d(cj var1) {
      return this.p(☃).c().t() == arm.a;
   }

   public boolean e(cj var1) {
      return this.a(☃, true);
   }

   public boolean a(cj var1, boolean var2) {
      return !this.a(☃) ? false : this.a(☃.n() >> 4, ☃.p() >> 4, ☃);
   }

   public boolean a(cj var1, int var2) {
      return this.a(☃, ☃, true);
   }

   public boolean a(cj var1, int var2, boolean var3) {
      return this.a(☃.n() - ☃, ☃.o() - ☃, ☃.p() - ☃, ☃.n() + ☃, ☃.o() + ☃, ☃.p() + ☃, ☃);
   }

   public boolean a(cj var1, cj var2) {
      return this.a(☃, ☃, true);
   }

   public boolean a(cj var1, cj var2, boolean var3) {
      return this.a(☃.n(), ☃.o(), ☃.p(), ☃.n(), ☃.o(), ☃.p(), ☃);
   }

   public boolean a(aqe var1) {
      return this.b(☃, true);
   }

   public boolean b(aqe var1, boolean var2) {
      return this.a(☃.a, ☃.b, ☃.c, ☃.d, ☃.e, ☃.f, ☃);
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      if (☃ >= 0 && ☃ < 256) {
         ☃ >>= 4;
         ☃ >>= 4;
         ☃ >>= 4;
         ☃ >>= 4;

         for (int ☃ = ☃; ☃ <= ☃; ☃++) {
            for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
               if (!this.a(☃, ☃x, ☃)) {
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
      return this.v.a(☃, ☃) && (☃ || !this.v.d(☃, ☃).f());
   }

   public amy f(cj var1) {
      return this.a(☃.n() >> 4, ☃.p() >> 4);
   }

   public amy a(int var1, int var2) {
      return this.v.d(☃, ☃);
   }

   public boolean a(cj var1, alz var2, int var3) {
      if (!this.a(☃)) {
         return false;
      } else if (!this.D && this.x.u() == adr.g) {
         return false;
      } else {
         amy ☃ = this.f(☃);
         afh ☃x = ☃.c();
         alz ☃xx = ☃.a(☃, ☃);
         if (☃xx == null) {
            return false;
         } else {
            afh ☃xxx = ☃xx.c();
            if (☃x.p() != ☃xxx.p() || ☃x.r() != ☃xxx.r()) {
               this.B.a("checkLight");
               this.x(☃);
               this.B.b();
            }

            if ((☃ & 2) != 0 && (!this.D || (☃ & 4) == 0) && ☃.i()) {
               this.h(☃);
            }

            if (!this.D && (☃ & 1) != 0) {
               this.b(☃, ☃xx.c());
               if (☃x.O()) {
                  this.e(☃, ☃x);
               }
            }

            return true;
         }
      }
   }

   public boolean g(cj var1) {
      return this.a(☃, afi.a.Q(), 3);
   }

   public boolean b(cj var1, boolean var2) {
      alz ☃ = this.p(☃);
      afh ☃x = ☃.c();
      if (☃x.t() == arm.a) {
         return false;
      } else {
         this.b(2001, ☃, afh.f(☃));
         if (☃) {
            ☃x.b(this, ☃, ☃, 0);
         }

         return this.a(☃, afi.a.Q(), 3);
      }
   }

   public boolean a(cj var1, alz var2) {
      return this.a(☃, ☃, 3);
   }

   public void h(cj var1) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃);
      }
   }

   public void b(cj var1, afh var2) {
      if (this.x.u() != adr.g) {
         this.c(☃, ☃);
      }
   }

   public void a(int var1, int var2, int var3, int var4) {
      if (☃ > ☃) {
         int ☃ = ☃;
         ☃ = ☃;
         ☃ = ☃;
      }

      if (!this.t.o()) {
         for (int ☃ = ☃; ☃ <= ☃; ☃++) {
            this.c(ads.a, new cj(☃, ☃, ☃));
         }
      }

      this.b(☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void b(cj var1, cj var2) {
      this.b(☃.n(), ☃.o(), ☃.p(), ☃.n(), ☃.o(), ☃.p());
   }

   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   public void c(cj var1, afh var2) {
      this.d(☃.e(), ☃);
      this.d(☃.f(), ☃);
      this.d(☃.b(), ☃);
      this.d(☃.a(), ☃);
      this.d(☃.c(), ☃);
      this.d(☃.d(), ☃);
   }

   public void a(cj var1, afh var2, cq var3) {
      if (☃ != cq.e) {
         this.d(☃.e(), ☃);
      }

      if (☃ != cq.f) {
         this.d(☃.f(), ☃);
      }

      if (☃ != cq.a) {
         this.d(☃.b(), ☃);
      }

      if (☃ != cq.b) {
         this.d(☃.a(), ☃);
      }

      if (☃ != cq.c) {
         this.d(☃.c(), ☃);
      }

      if (☃ != cq.d) {
         this.d(☃.d(), ☃);
      }
   }

   public void d(cj var1, final afh var2) {
      if (!this.D) {
         alz ☃ = this.p(☃);

         try {
            ☃.c().a(this, ☃, ☃, ☃);
         } catch (Throwable var7) {
            b ☃x = b.a(var7, "Exception while updating neighbours");
            c ☃xx = ☃x.a("Block being updated");
            ☃xx.a("Source block type", new Callable<String>() {
               public String a() throws Exception {
                  try {
                     return String.format("ID #%d (%s // %s)", afh.a(☃), ☃.a(), ☃.getClass().getCanonicalName());
                  } catch (Throwable var2x) {
                     return "ID #" + afh.a(☃);
                  }
               }
            });
            c.a(☃xx, ☃, ☃);
            throw new e(☃x);
         }
      }
   }

   public boolean a(cj var1, afh var2) {
      return false;
   }

   public boolean i(cj var1) {
      return this.f(☃).d(☃);
   }

   public boolean j(cj var1) {
      if (☃.o() >= this.F()) {
         return this.i(☃);
      } else {
         cj ☃ = new cj(☃.n(), this.F(), ☃.p());
         if (!this.i(☃)) {
            return false;
         } else {
            for (cj var4 = ☃.b(); var4.o() > ☃.o(); var4 = var4.b()) {
               afh ☃x = this.p(var4).c();
               if (☃x.p() > 0 && !☃x.t().d()) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   public int k(cj var1) {
      if (☃.o() < 0) {
         return 0;
      } else {
         if (☃.o() >= 256) {
            ☃ = new cj(☃.n(), 255, ☃.p());
         }

         return this.f(☃).a(☃, 0);
      }
   }

   public int l(cj var1) {
      return this.c(☃, true);
   }

   public int c(cj var1, boolean var2) {
      if (☃.n() < -30000000 || ☃.p() < -30000000 || ☃.n() >= 30000000 || ☃.p() >= 30000000) {
         return 15;
      } else if (☃ && this.p(☃).c().s()) {
         int ☃ = this.c(☃.a(), false);
         int ☃x = this.c(☃.f(), false);
         int ☃xx = this.c(☃.e(), false);
         int ☃xxx = this.c(☃.d(), false);
         int ☃xxxx = this.c(☃.c(), false);
         if (☃x > ☃) {
            ☃ = ☃x;
         }

         if (☃xx > ☃) {
            ☃ = ☃xx;
         }

         if (☃xxx > ☃) {
            ☃ = ☃xxx;
         }

         if (☃xxxx > ☃) {
            ☃ = ☃xxxx;
         }

         return ☃;
      } else if (☃.o() < 0) {
         return 0;
      } else {
         if (☃.o() >= 256) {
            ☃ = new cj(☃.n(), 255, ☃.p());
         }

         amy ☃xxxxx = this.f(☃);
         return ☃xxxxx.a(☃, this.I);
      }
   }

   public cj m(cj var1) {
      int ☃;
      if (☃.n() >= -30000000 && ☃.p() >= -30000000 && ☃.n() < 30000000 && ☃.p() < 30000000) {
         if (this.a(☃.n() >> 4, ☃.p() >> 4, true)) {
            ☃ = this.a(☃.n() >> 4, ☃.p() >> 4).b(☃.n() & 15, ☃.p() & 15);
         } else {
            ☃ = 0;
         }
      } else {
         ☃ = this.F() + 1;
      }

      return new cj(☃.n(), ☃, ☃.p());
   }

   public int b(int var1, int var2) {
      if (☃ >= -30000000 && ☃ >= -30000000 && ☃ < 30000000 && ☃ < 30000000) {
         if (!this.a(☃ >> 4, ☃ >> 4, true)) {
            return 0;
         } else {
            amy ☃ = this.a(☃ >> 4, ☃ >> 4);
            return ☃.v();
         }
      } else {
         return this.F() + 1;
      }
   }

   public int a(ads var1, cj var2) {
      if (this.t.o() && ☃ == ads.a) {
         return 0;
      } else {
         if (☃.o() < 0) {
            ☃ = new cj(☃.n(), 0, ☃.p());
         }

         if (!this.a(☃)) {
            return ☃.c;
         } else if (!this.e(☃)) {
            return ☃.c;
         } else if (this.p(☃).c().s()) {
            int ☃ = this.b(☃, ☃.a());
            int ☃x = this.b(☃, ☃.f());
            int ☃xx = this.b(☃, ☃.e());
            int ☃xxx = this.b(☃, ☃.d());
            int ☃xxxx = this.b(☃, ☃.c());
            if (☃x > ☃) {
               ☃ = ☃x;
            }

            if (☃xx > ☃) {
               ☃ = ☃xx;
            }

            if (☃xxx > ☃) {
               ☃ = ☃xxx;
            }

            if (☃xxxx > ☃) {
               ☃ = ☃xxxx;
            }

            return ☃;
         } else {
            amy ☃xxxxx = this.f(☃);
            return ☃xxxxx.a(☃, ☃);
         }
      }
   }

   public int b(ads var1, cj var2) {
      if (☃.o() < 0) {
         ☃ = new cj(☃.n(), 0, ☃.p());
      }

      if (!this.a(☃)) {
         return ☃.c;
      } else if (!this.e(☃)) {
         return ☃.c;
      } else {
         amy ☃ = this.f(☃);
         return ☃.a(☃, ☃);
      }
   }

   public void a(ads var1, cj var2, int var3) {
      if (this.a(☃)) {
         if (this.e(☃)) {
            amy ☃ = this.f(☃);
            ☃.a(☃, ☃, ☃);
            this.n(☃);
         }
      }
   }

   public void n(cj var1) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).b(☃);
      }
   }

   @Override
   public int b(cj var1, int var2) {
      int ☃ = this.a(ads.a, ☃);
      int ☃x = this.a(ads.b, ☃);
      if (☃x < ☃) {
         ☃x = ☃;
      }

      return ☃ << 20 | ☃x << 4;
   }

   public float o(cj var1) {
      return this.t.p()[this.l(☃)];
   }

   @Override
   public alz p(cj var1) {
      if (!this.a(☃)) {
         return afi.a.Q();
      } else {
         amy ☃ = this.f(☃);
         return ☃.g(☃);
      }
   }

   public boolean w() {
      return this.I < 4;
   }

   public auh a(aui var1, aui var2) {
      return this.a(☃, ☃, false, false, false);
   }

   public auh a(aui var1, aui var2, boolean var3) {
      return this.a(☃, ☃, ☃, false, false);
   }

   public auh a(aui var1, aui var2, boolean var3, boolean var4, boolean var5) {
      if (Double.isNaN(☃.a) || Double.isNaN(☃.b) || Double.isNaN(☃.c)) {
         return null;
      } else if (!Double.isNaN(☃.a) && !Double.isNaN(☃.b) && !Double.isNaN(☃.c)) {
         int ☃ = ns.c(☃.a);
         int ☃x = ns.c(☃.b);
         int ☃xx = ns.c(☃.c);
         int ☃xxx = ns.c(☃.a);
         int ☃xxxx = ns.c(☃.b);
         int ☃xxxxx = ns.c(☃.c);
         cj ☃xxxxxx = new cj(☃xxx, ☃xxxx, ☃xxxxx);
         alz ☃xxxxxxx = this.p(☃xxxxxx);
         afh ☃xxxxxxxx = ☃xxxxxxx.c();
         if ((!☃ || ☃xxxxxxxx.a(this, ☃xxxxxx, ☃xxxxxxx) != null) && ☃xxxxxxxx.a(☃xxxxxxx, ☃)) {
            auh ☃xxxxxxxxx = ☃xxxxxxxx.a(this, ☃xxxxxx, ☃, ☃);
            if (☃xxxxxxxxx != null) {
               return ☃xxxxxxxxx;
            }
         }

         auh ☃xxxxxxxxx = null;
         int ☃xxxxxxxxxx = 200;

         while (☃xxxxxxxxxx-- >= 0) {
            if (Double.isNaN(☃.a) || Double.isNaN(☃.b) || Double.isNaN(☃.c)) {
               return null;
            }

            if (☃xxx == ☃ && ☃xxxx == ☃x && ☃xxxxx == ☃xx) {
               return ☃ ? ☃xxxxxxxxx : null;
            }

            boolean ☃xxxxxxxxxxx = true;
            boolean ☃xxxxxxxxxxxx = true;
            boolean ☃xxxxxxxxxxxxx = true;
            double ☃xxxxxxxxxxxxxx = 999.0;
            double ☃xxxxxxxxxxxxxxx = 999.0;
            double ☃xxxxxxxxxxxxxxxx = 999.0;
            if (☃ > ☃xxx) {
               ☃xxxxxxxxxxxxxx = ☃xxx + 1.0;
            } else if (☃ < ☃xxx) {
               ☃xxxxxxxxxxxxxx = ☃xxx + 0.0;
            } else {
               ☃xxxxxxxxxxx = false;
            }

            if (☃x > ☃xxxx) {
               ☃xxxxxxxxxxxxxxx = ☃xxxx + 1.0;
            } else if (☃x < ☃xxxx) {
               ☃xxxxxxxxxxxxxxx = ☃xxxx + 0.0;
            } else {
               ☃xxxxxxxxxxxx = false;
            }

            if (☃xx > ☃xxxxx) {
               ☃xxxxxxxxxxxxxxxx = ☃xxxxx + 1.0;
            } else if (☃xx < ☃xxxxx) {
               ☃xxxxxxxxxxxxxxxx = ☃xxxxx + 0.0;
            } else {
               ☃xxxxxxxxxxxxx = false;
            }

            double ☃xxxxxxxxxxxxxxxxx = 999.0;
            double ☃xxxxxxxxxxxxxxxxxx = 999.0;
            double ☃xxxxxxxxxxxxxxxxxxx = 999.0;
            double ☃xxxxxxxxxxxxxxxxxxxx = ☃.a - ☃.a;
            double ☃xxxxxxxxxxxxxxxxxxxxx = ☃.b - ☃.b;
            double ☃xxxxxxxxxxxxxxxxxxxxxx = ☃.c - ☃.c;
            if (☃xxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxx - ☃.a) / ☃xxxxxxxxxxxxxxxxxxxx;
            }

            if (☃xxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxx - ☃.b) / ☃xxxxxxxxxxxxxxxxxxxxx;
            }

            if (☃xxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxx - ☃.c) / ☃xxxxxxxxxxxxxxxxxxxxxx;
            }

            if (☃xxxxxxxxxxxxxxxxx == -0.0) {
               ☃xxxxxxxxxxxxxxxxx = -1.0E-4;
            }

            if (☃xxxxxxxxxxxxxxxxxx == -0.0) {
               ☃xxxxxxxxxxxxxxxxxx = -1.0E-4;
            }

            if (☃xxxxxxxxxxxxxxxxxxx == -0.0) {
               ☃xxxxxxxxxxxxxxxxxxx = -1.0E-4;
            }

            cq ☃xxxxxxxxxxxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxx && ☃xxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃ > ☃xxx ? cq.e : cq.f;
               ☃ = new aui(☃xxxxxxxxxxxxxx, ☃.b + ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx, ☃.c + ☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx);
            } else if (☃xxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃x > ☃xxxx ? cq.a : cq.b;
               ☃ = new aui(☃.a + ☃xxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃.c + ☃xxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx);
            } else {
               ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xx > ☃xxxxx ? cq.c : cq.d;
               ☃ = new aui(☃.a + ☃xxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx, ☃.b + ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
            }

            ☃xxx = ns.c(☃.a) - (☃xxxxxxxxxxxxxxxxxxxxxxx == cq.f ? 1 : 0);
            ☃xxxx = ns.c(☃.b) - (☃xxxxxxxxxxxxxxxxxxxxxxx == cq.b ? 1 : 0);
            ☃xxxxx = ns.c(☃.c) - (☃xxxxxxxxxxxxxxxxxxxxxxx == cq.d ? 1 : 0);
            ☃xxxxxx = new cj(☃xxx, ☃xxxx, ☃xxxxx);
            alz ☃xxxxxxxxxxxxxxxxxxxxxxxx = this.p(☃xxxxxx);
            afh ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx.c();
            if (!☃ || ☃xxxxxxxxxxxxxxxxxxxxxxxxx.a(this, ☃xxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx) != null) {
               if (☃xxxxxxxxxxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃)) {
                  auh ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx.a(this, ☃xxxxxx, ☃, ☃);
                  if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx != null) {
                     return ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
                  }
               } else {
                  ☃xxxxxxxxx = new auh(auh.a.a, ☃, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxx);
               }
            }
         }

         return ☃ ? ☃xxxxxxxxx : null;
      } else {
         return null;
      }
   }

   public void a(pk var1, String var2, float var3, float var4) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃, ☃.s, ☃.t, ☃.u, ☃, ☃);
      }
   }

   public void a(wn var1, String var2, float var3, float var4) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃, ☃, ☃.s, ☃.t, ☃.u, ☃, ☃);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   public void a(double var1, double var3, double var5, String var7, float var8, float var9, boolean var10) {
   }

   public void a(cj var1, String var2) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃, ☃);
      }
   }

   public void a(cy var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      this.a(☃.c(), ☃.e(), ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void a(cy var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      this.a(☃.c(), ☃.e() | ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   private void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   public boolean c(pk var1) {
      this.k.add(☃);
      return true;
   }

   public boolean d(pk var1) {
      int ☃ = ns.c(☃.s / 16.0);
      int ☃x = ns.c(☃.u / 16.0);
      boolean ☃xx = ☃.n;
      if (☃ instanceof wn) {
         ☃xx = true;
      }

      if (!☃xx && !this.a(☃, ☃x, true)) {
         return false;
      } else {
         if (☃ instanceof wn) {
            wn ☃xxx = (wn)☃;
            this.j.add(☃xxx);
            this.d();
         }

         this.a(☃, ☃x).a(☃);
         this.f.add(☃);
         this.a(☃);
         return true;
      }
   }

   protected void a(pk var1) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃);
      }
   }

   protected void b(pk var1) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).b(☃);
      }
   }

   public void e(pk var1) {
      if (☃.l != null) {
         ☃.l.a(null);
      }

      if (☃.m != null) {
         ☃.a(null);
      }

      ☃.J();
      if (☃ instanceof wn) {
         this.j.remove(☃);
         this.d();
         this.b(☃);
      }
   }

   public void f(pk var1) {
      ☃.J();
      if (☃ instanceof wn) {
         this.j.remove(☃);
         this.d();
      }

      int ☃ = ☃.ae;
      int ☃x = ☃.ag;
      if (☃.ad && this.a(☃, ☃x, true)) {
         this.a(☃, ☃x).b(☃);
      }

      this.f.remove(☃);
      this.b(☃);
   }

   public void a(ado var1) {
      this.u.add(☃);
   }

   public void b(ado var1) {
      this.u.remove(☃);
   }

   public List<aug> a(pk var1, aug var2) {
      List<aug> ☃ = Lists.newArrayList();
      int ☃x = ns.c(☃.a);
      int ☃xx = ns.c(☃.d + 1.0);
      int ☃xxx = ns.c(☃.b);
      int ☃xxxx = ns.c(☃.e + 1.0);
      int ☃xxxxx = ns.c(☃.c);
      int ☃xxxxxx = ns.c(☃.f + 1.0);
      ams ☃xxxxxxx = this.af();
      boolean ☃xxxxxxxx = ☃.aT();
      boolean ☃xxxxxxxxx = this.a(☃xxxxxxx, ☃);
      alz ☃xxxxxxxxxx = afi.b.Q();
      cj.a ☃xxxxxxxxxxx = new cj.a();

      for (int ☃xxxxxxxxxxxx = ☃x; ☃xxxxxxxxxxxx < ☃xx; ☃xxxxxxxxxxxx++) {
         for (int ☃xxxxxxxxxxxxx = ☃xxxxx; ☃xxxxxxxxxxxxx < ☃xxxxxx; ☃xxxxxxxxxxxxx++) {
            if (this.e(☃xxxxxxxxxxx.c(☃xxxxxxxxxxxx, 64, ☃xxxxxxxxxxxxx))) {
               for (int ☃xxxxxxxxxxxxxx = ☃xxx - 1; ☃xxxxxxxxxxxxxx < ☃xxxx; ☃xxxxxxxxxxxxxx++) {
                  ☃xxxxxxxxxxx.c(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx);
                  if (☃xxxxxxxx && ☃xxxxxxxxx) {
                     ☃.h(false);
                  } else if (!☃xxxxxxxx && !☃xxxxxxxxx) {
                     ☃.h(true);
                  }

                  alz ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxx;
                  if (☃xxxxxxx.a(☃xxxxxxxxxxx) || !☃xxxxxxxxx) {
                     ☃xxxxxxxxxxxxxxx = this.p(☃xxxxxxxxxxx);
                  }

                  ☃xxxxxxxxxxxxxxx.c().a(this, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃, ☃, ☃);
               }
            }
         }
      }

      double ☃xxxxxxxxxxxx = 0.25;
      List<pk> ☃xxxxxxxxxxxxxx = this.b(☃, ☃.b(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxx));

      for (int ☃xxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxx.size(); ☃xxxxxxxxxxxxxxx++) {
         if (☃.l != ☃xxxxxxxxxxxxxx && ☃.m != ☃xxxxxxxxxxxxxx) {
            aug ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx.get(☃xxxxxxxxxxxxxxx).S();
            if (☃xxxxxxxxxxxxxxxx != null && ☃xxxxxxxxxxxxxxxx.b(☃)) {
               ☃.add(☃xxxxxxxxxxxxxxxx);
            }

            ☃xxxxxxxxxxxxxxxx = ☃.j(☃xxxxxxxxxxxxxx.get(☃xxxxxxxxxxxxxxx));
            if (☃xxxxxxxxxxxxxxxx != null && ☃xxxxxxxxxxxxxxxx.b(☃)) {
               ☃.add(☃xxxxxxxxxxxxxxxx);
            }
         }
      }

      return ☃;
   }

   public boolean a(ams var1, pk var2) {
      double ☃ = ☃.b();
      double ☃x = ☃.c();
      double ☃xx = ☃.d();
      double ☃xxx = ☃.e();
      if (☃.aT()) {
         ☃++;
         ☃x++;
         ☃xx--;
         ☃xxx--;
      } else {
         ☃--;
         ☃x--;
         ☃xx++;
         ☃xxx++;
      }

      return ☃.s > ☃ && ☃.s < ☃xx && ☃.u > ☃x && ☃.u < ☃xxx;
   }

   public List<aug> a(aug var1) {
      List<aug> ☃ = Lists.newArrayList();
      int ☃x = ns.c(☃.a);
      int ☃xx = ns.c(☃.d + 1.0);
      int ☃xxx = ns.c(☃.b);
      int ☃xxxx = ns.c(☃.e + 1.0);
      int ☃xxxxx = ns.c(☃.c);
      int ☃xxxxxx = ns.c(☃.f + 1.0);
      cj.a ☃xxxxxxx = new cj.a();

      for (int ☃xxxxxxxx = ☃x; ☃xxxxxxxx < ☃xx; ☃xxxxxxxx++) {
         for (int ☃xxxxxxxxx = ☃xxxxx; ☃xxxxxxxxx < ☃xxxxxx; ☃xxxxxxxxx++) {
            if (this.e(☃xxxxxxx.c(☃xxxxxxxx, 64, ☃xxxxxxxxx))) {
               for (int ☃xxxxxxxxxx = ☃xxx - 1; ☃xxxxxxxxxx < ☃xxxx; ☃xxxxxxxxxx++) {
                  ☃xxxxxxx.c(☃xxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxx);
                  alz ☃xxxxxxxxxxx;
                  if (☃xxxxxxxx >= -30000000 && ☃xxxxxxxx < 30000000 && ☃xxxxxxxxx >= -30000000 && ☃xxxxxxxxx < 30000000) {
                     ☃xxxxxxxxxxx = this.p(☃xxxxxxx);
                  } else {
                     ☃xxxxxxxxxxx = afi.h.Q();
                  }

                  ☃xxxxxxxxxxx.c().a(this, ☃xxxxxxx, ☃xxxxxxxxxxx, ☃, ☃, null);
               }
            }
         }
      }

      return ☃;
   }

   public int a(float var1) {
      float ☃ = this.c(☃);
      float ☃x = 1.0F - (ns.b(☃ * (float) Math.PI * 2.0F) * 2.0F + 0.5F);
      ☃x = ns.a(☃x, 0.0F, 1.0F);
      ☃x = 1.0F - ☃x;
      ☃x = (float)(☃x * (1.0 - this.j(☃) * 5.0F / 16.0));
      ☃x = (float)(☃x * (1.0 - this.h(☃) * 5.0F / 16.0));
      ☃x = 1.0F - ☃x;
      return (int)(☃x * 11.0F);
   }

   public float b(float var1) {
      float ☃ = this.c(☃);
      float ☃x = 1.0F - (ns.b(☃ * (float) Math.PI * 2.0F) * 2.0F + 0.2F);
      ☃x = ns.a(☃x, 0.0F, 1.0F);
      ☃x = 1.0F - ☃x;
      ☃x = (float)(☃x * (1.0 - this.j(☃) * 5.0F / 16.0));
      ☃x = (float)(☃x * (1.0 - this.h(☃) * 5.0F / 16.0));
      return ☃x * 0.8F + 0.2F;
   }

   public aui a(pk var1, float var2) {
      float ☃ = this.c(☃);
      float ☃x = ns.b(☃ * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      ☃x = ns.a(☃x, 0.0F, 1.0F);
      int ☃xx = ns.c(☃.s);
      int ☃xxx = ns.c(☃.t);
      int ☃xxxx = ns.c(☃.u);
      cj ☃xxxxx = new cj(☃xx, ☃xxx, ☃xxxx);
      ady ☃xxxxxx = this.b(☃xxxxx);
      float ☃xxxxxxx = ☃xxxxxx.a(☃xxxxx);
      int ☃xxxxxxxx = ☃xxxxxx.a(☃xxxxxxx);
      float ☃xxxxxxxxx = (☃xxxxxxxx >> 16 & 0xFF) / 255.0F;
      float ☃xxxxxxxxxx = (☃xxxxxxxx >> 8 & 0xFF) / 255.0F;
      float ☃xxxxxxxxxxx = (☃xxxxxxxx & 0xFF) / 255.0F;
      ☃xxxxxxxxx *= ☃x;
      ☃xxxxxxxxxx *= ☃x;
      ☃xxxxxxxxxxx *= ☃x;
      float ☃xxxxxxxxxxxx = this.j(☃);
      if (☃xxxxxxxxxxxx > 0.0F) {
         float ☃xxxxxxxxxxxxx = (☃xxxxxxxxx * 0.3F + ☃xxxxxxxxxx * 0.59F + ☃xxxxxxxxxxx * 0.11F) * 0.6F;
         float ☃xxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxxx * 0.75F;
         ☃xxxxxxxxx = ☃xxxxxxxxx * ☃xxxxxxxxxxxxxx + ☃xxxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxx);
         ☃xxxxxxxxxx = ☃xxxxxxxxxx * ☃xxxxxxxxxxxxxx + ☃xxxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxx);
         ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxxxxxxxxxxxx + ☃xxxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxx);
      }

      float ☃xxxxxxxxxxxxx = this.h(☃);
      if (☃xxxxxxxxxxxxx > 0.0F) {
         float ☃xxxxxxxxxxxxxx = (☃xxxxxxxxx * 0.3F + ☃xxxxxxxxxx * 0.59F + ☃xxxxxxxxxxx * 0.11F) * 0.2F;
         float ☃xxxxxxxxxxxxxxx = 1.0F - ☃xxxxxxxxxxxxx * 0.75F;
         ☃xxxxxxxxx = ☃xxxxxxxxx * ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxxx);
         ☃xxxxxxxxxx = ☃xxxxxxxxxx * ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxxx);
         ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxxx);
      }

      if (this.J > 0) {
         float ☃xxxxxxxxxxxxxx = this.J - ☃;
         if (☃xxxxxxxxxxxxxx > 1.0F) {
            ☃xxxxxxxxxxxxxx = 1.0F;
         }

         ☃xxxxxxxxxxxxxx *= 0.45F;
         ☃xxxxxxxxx = ☃xxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxx) + 0.8F * ☃xxxxxxxxxxxxxx;
         ☃xxxxxxxxxx = ☃xxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxx) + 0.8F * ☃xxxxxxxxxxxxxx;
         ☃xxxxxxxxxxx = ☃xxxxxxxxxxx * (1.0F - ☃xxxxxxxxxxxxxx) + 1.0F * ☃xxxxxxxxxxxxxx;
      }

      return new aui(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx);
   }

   public float c(float var1) {
      return this.t.a(this.x.g(), ☃);
   }

   public int x() {
      return this.t.a(this.x.g());
   }

   public float y() {
      return anm.a[this.t.a(this.x.g())];
   }

   public float d(float var1) {
      float ☃ = this.c(☃);
      return ☃ * (float) Math.PI * 2.0F;
   }

   public aui e(float var1) {
      float ☃ = this.c(☃);
      float ☃x = ns.b(☃ * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      ☃x = ns.a(☃x, 0.0F, 1.0F);
      float ☃xx = (float)(this.d >> 16 & 255L) / 255.0F;
      float ☃xxx = (float)(this.d >> 8 & 255L) / 255.0F;
      float ☃xxxx = (float)(this.d & 255L) / 255.0F;
      float ☃xxxxx = this.j(☃);
      if (☃xxxxx > 0.0F) {
         float ☃xxxxxx = (☃xx * 0.3F + ☃xxx * 0.59F + ☃xxxx * 0.11F) * 0.6F;
         float ☃xxxxxxx = 1.0F - ☃xxxxx * 0.95F;
         ☃xx = ☃xx * ☃xxxxxxx + ☃xxxxxx * (1.0F - ☃xxxxxxx);
         ☃xxx = ☃xxx * ☃xxxxxxx + ☃xxxxxx * (1.0F - ☃xxxxxxx);
         ☃xxxx = ☃xxxx * ☃xxxxxxx + ☃xxxxxx * (1.0F - ☃xxxxxxx);
      }

      ☃xx *= ☃x * 0.9F + 0.1F;
      ☃xxx *= ☃x * 0.9F + 0.1F;
      ☃xxxx *= ☃x * 0.85F + 0.15F;
      float ☃xxxxxx = this.h(☃);
      if (☃xxxxxx > 0.0F) {
         float ☃xxxxxxx = (☃xx * 0.3F + ☃xxx * 0.59F + ☃xxxx * 0.11F) * 0.2F;
         float ☃xxxxxxxx = 1.0F - ☃xxxxxx * 0.95F;
         ☃xx = ☃xx * ☃xxxxxxxx + ☃xxxxxxx * (1.0F - ☃xxxxxxxx);
         ☃xxx = ☃xxx * ☃xxxxxxxx + ☃xxxxxxx * (1.0F - ☃xxxxxxxx);
         ☃xxxx = ☃xxxx * ☃xxxxxxxx + ☃xxxxxxx * (1.0F - ☃xxxxxxxx);
      }

      return new aui(☃xx, ☃xxx, ☃xxxx);
   }

   public aui f(float var1) {
      float ☃ = this.c(☃);
      return this.t.b(☃, ☃);
   }

   public cj q(cj var1) {
      return this.f(☃).h(☃);
   }

   public cj r(cj var1) {
      amy ☃ = this.f(☃);
      cj ☃x = new cj(☃.n(), ☃.g() + 16, ☃.p());

      while (☃x.o() >= 0) {
         cj ☃xx = ☃x.b();
         arm ☃xxx = ☃.a(☃xx).t();
         if (☃xxx.c() && ☃xxx != arm.j) {
            break;
         }

         ☃x = ☃xx;
      }

      return ☃x;
   }

   public float g(float var1) {
      float ☃ = this.c(☃);
      float ☃x = 1.0F - (ns.b(☃ * (float) Math.PI * 2.0F) * 2.0F + 0.25F);
      ☃x = ns.a(☃x, 0.0F, 1.0F);
      return ☃x * ☃x * 0.5F;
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

      for (int ☃ = 0; ☃ < this.k.size(); ☃++) {
         pk ☃x = this.k.get(☃);

         try {
            ☃x.W++;
            ☃x.t_();
         } catch (Throwable var9) {
            b ☃xx = b.a(var9, "Ticking entity");
            c ☃xxx = ☃xx.a("Entity being ticked");
            if (☃x == null) {
               ☃xxx.a("Entity", "~~NULL~~");
            } else {
               ☃x.a(☃xxx);
            }

            throw new e(☃xx);
         }

         if (☃x.I) {
            this.k.remove(☃--);
         }
      }

      this.B.c("remove");
      this.f.removeAll(this.g);

      for (int ☃ = 0; ☃ < this.g.size(); ☃++) {
         pk ☃x = this.g.get(☃);
         int ☃xx = ☃x.ae;
         int ☃xxx = ☃x.ag;
         if (☃x.ad && this.a(☃xx, ☃xxx, true)) {
            this.a(☃xx, ☃xxx).b(☃x);
         }
      }

      for (int ☃x = 0; ☃x < this.g.size(); ☃x++) {
         this.b(this.g.get(☃x));
      }

      this.g.clear();
      this.B.c("regular");

      for (int ☃x = 0; ☃x < this.f.size(); ☃x++) {
         pk ☃xx = this.f.get(☃x);
         if (☃xx.m != null) {
            if (!☃xx.m.I && ☃xx.m.l == ☃xx) {
               continue;
            }

            ☃xx.m.l = null;
            ☃xx.m = null;
         }

         this.B.a("tick");
         if (!☃xx.I) {
            try {
               this.g(☃xx);
            } catch (Throwable var8) {
               b ☃xxx = b.a(var8, "Ticking entity");
               c ☃xxxx = ☃xxx.a("Entity being ticked");
               ☃xx.a(☃xxxx);
               throw new e(☃xxx);
            }
         }

         this.B.b();
         this.B.a("remove");
         if (☃xx.I) {
            int ☃xxx = ☃xx.ae;
            int ☃xxxx = ☃xx.ag;
            if (☃xx.ad && this.a(☃xxx, ☃xxxx, true)) {
               this.a(☃xxx, ☃xxxx).b(☃xx);
            }

            this.f.remove(☃x--);
            this.b(☃xx);
         }

         this.B.b();
      }

      this.B.c("blockEntities");
      this.M = true;
      Iterator<akw> ☃x = this.i.iterator();

      while (☃x.hasNext()) {
         akw ☃xxx = ☃x.next();
         if (!☃xxx.x() && ☃xxx.t()) {
            cj ☃xxxx = ☃xxx.v();
            if (this.e(☃xxxx) && this.N.a(☃xxxx)) {
               try {
                  ((km)☃xxx).c();
               } catch (Throwable var7) {
                  b ☃xxxxx = b.a(var7, "Ticking block entity");
                  c ☃xxxxxx = ☃xxxxx.a("Block entity being ticked");
                  ☃xxx.a(☃xxxxxx);
                  throw new e(☃xxxxx);
               }
            }
         }

         if (☃xxx.x()) {
            ☃x.remove();
            this.h.remove(☃xxx);
            if (this.e(☃xxx.v())) {
               this.f(☃xxx.v()).e(☃xxx.v());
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
         for (int ☃xxxx = 0; ☃xxxx < this.b.size(); ☃xxxx++) {
            akw ☃xxxxx = this.b.get(☃xxxx);
            if (!☃xxxxx.x()) {
               if (!this.h.contains(☃xxxxx)) {
                  this.a(☃xxxxx);
               }

               if (this.e(☃xxxxx.v())) {
                  this.f(☃xxxxx.v()).a(☃xxxxx.v(), ☃xxxxx);
               }

               this.h(☃xxxxx.v());
            }
         }

         this.b.clear();
      }

      this.B.b();
      this.B.b();
   }

   public boolean a(akw var1) {
      boolean ☃ = this.h.add(☃);
      if (☃ && ☃ instanceof km) {
         this.i.add(☃);
      }

      return ☃;
   }

   public void a(Collection<akw> var1) {
      if (this.M) {
         this.b.addAll(☃);
      } else {
         for (akw ☃ : ☃) {
            this.h.add(☃);
            if (☃ instanceof km) {
               this.i.add(☃);
            }
         }
      }
   }

   public void g(pk var1) {
      this.a(☃, true);
   }

   public void a(pk var1, boolean var2) {
      int ☃ = ns.c(☃.s);
      int ☃x = ns.c(☃.u);
      int ☃xx = 32;
      if (!☃ || this.a(☃ - ☃xx, 0, ☃x - ☃xx, ☃ + ☃xx, 0, ☃x + ☃xx, true)) {
         ☃.P = ☃.s;
         ☃.Q = ☃.t;
         ☃.R = ☃.u;
         ☃.A = ☃.y;
         ☃.B = ☃.z;
         if (☃ && ☃.ad) {
            ☃.W++;
            if (☃.m != null) {
               ☃.ak();
            } else {
               ☃.t_();
            }
         }

         this.B.a("chunkCheck");
         if (Double.isNaN(☃.s) || Double.isInfinite(☃.s)) {
            ☃.s = ☃.P;
         }

         if (Double.isNaN(☃.t) || Double.isInfinite(☃.t)) {
            ☃.t = ☃.Q;
         }

         if (Double.isNaN(☃.u) || Double.isInfinite(☃.u)) {
            ☃.u = ☃.R;
         }

         if (Double.isNaN(☃.z) || Double.isInfinite(☃.z)) {
            ☃.z = ☃.B;
         }

         if (Double.isNaN(☃.y) || Double.isInfinite(☃.y)) {
            ☃.y = ☃.A;
         }

         int ☃xxx = ns.c(☃.s / 16.0);
         int ☃xxxx = ns.c(☃.t / 16.0);
         int ☃xxxxx = ns.c(☃.u / 16.0);
         if (!☃.ad || ☃.ae != ☃xxx || ☃.af != ☃xxxx || ☃.ag != ☃xxxxx) {
            if (☃.ad && this.a(☃.ae, ☃.ag, true)) {
               this.a(☃.ae, ☃.ag).a(☃, ☃.af);
            }

            if (this.a(☃xxx, ☃xxxxx, true)) {
               ☃.ad = true;
               this.a(☃xxx, ☃xxxxx).a(☃);
            } else {
               ☃.ad = false;
            }
         }

         this.B.b();
         if (☃ && ☃.ad && ☃.l != null) {
            if (!☃.l.I && ☃.l.m == ☃) {
               this.g(☃.l);
            } else {
               ☃.l.m = null;
               ☃.l = null;
            }
         }
      }
   }

   public boolean b(aug var1) {
      return this.a(☃, null);
   }

   public boolean a(aug var1, pk var2) {
      List<pk> ☃ = this.b(null, ☃);

      for (int ☃x = 0; ☃x < ☃.size(); ☃x++) {
         pk ☃xx = ☃.get(☃x);
         if (!☃xx.I && ☃xx.k && ☃xx != ☃ && (☃ == null || ☃.m != ☃xx && ☃.l != ☃xx)) {
            return false;
         }
      }

      return true;
   }

   public boolean c(aug var1) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.d);
      int ☃xx = ns.c(☃.b);
      int ☃xxx = ns.c(☃.e);
      int ☃xxxx = ns.c(☃.c);
      int ☃xxxxx = ns.c(☃.f);
      cj.a ☃xxxxxx = new cj.a();

      for (int ☃xxxxxxx = ☃; ☃xxxxxxx <= ☃x; ☃xxxxxxx++) {
         for (int ☃xxxxxxxx = ☃xx; ☃xxxxxxxx <= ☃xxx; ☃xxxxxxxx++) {
            for (int ☃xxxxxxxxx = ☃xxxx; ☃xxxxxxxxx <= ☃xxxxx; ☃xxxxxxxxx++) {
               afh ☃xxxxxxxxxx = this.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx)).c();
               if (☃xxxxxxxxxx.t() != arm.a) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean d(aug var1) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.d);
      int ☃xx = ns.c(☃.b);
      int ☃xxx = ns.c(☃.e);
      int ☃xxxx = ns.c(☃.c);
      int ☃xxxxx = ns.c(☃.f);
      cj.a ☃xxxxxx = new cj.a();

      for (int ☃xxxxxxx = ☃; ☃xxxxxxx <= ☃x; ☃xxxxxxx++) {
         for (int ☃xxxxxxxx = ☃xx; ☃xxxxxxxx <= ☃xxx; ☃xxxxxxxx++) {
            for (int ☃xxxxxxxxx = ☃xxxx; ☃xxxxxxxxx <= ☃xxxxx; ☃xxxxxxxxx++) {
               afh ☃xxxxxxxxxx = this.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx)).c();
               if (☃xxxxxxxxxx.t().d()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean e(aug var1) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.d + 1.0);
      int ☃xx = ns.c(☃.b);
      int ☃xxx = ns.c(☃.e + 1.0);
      int ☃xxxx = ns.c(☃.c);
      int ☃xxxxx = ns.c(☃.f + 1.0);
      if (this.a(☃, ☃xx, ☃xxxx, ☃x, ☃xxx, ☃xxxxx, true)) {
         cj.a ☃xxxxxx = new cj.a();

         for (int ☃xxxxxxx = ☃; ☃xxxxxxx < ☃x; ☃xxxxxxx++) {
            for (int ☃xxxxxxxx = ☃xx; ☃xxxxxxxx < ☃xxx; ☃xxxxxxxx++) {
               for (int ☃xxxxxxxxx = ☃xxxx; ☃xxxxxxxxx < ☃xxxxx; ☃xxxxxxxxx++) {
                  afh ☃xxxxxxxxxx = this.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx)).c();
                  if (☃xxxxxxxxxx == afi.ab || ☃xxxxxxxxxx == afi.k || ☃xxxxxxxxxx == afi.l) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean a(aug var1, arm var2, pk var3) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.d + 1.0);
      int ☃xx = ns.c(☃.b);
      int ☃xxx = ns.c(☃.e + 1.0);
      int ☃xxxx = ns.c(☃.c);
      int ☃xxxxx = ns.c(☃.f + 1.0);
      if (!this.a(☃, ☃xx, ☃xxxx, ☃x, ☃xxx, ☃xxxxx, true)) {
         return false;
      } else {
         boolean ☃xxxxxx = false;
         aui ☃xxxxxxx = new aui(0.0, 0.0, 0.0);
         cj.a ☃xxxxxxxx = new cj.a();

         for (int ☃xxxxxxxxx = ☃; ☃xxxxxxxxx < ☃x; ☃xxxxxxxxx++) {
            for (int ☃xxxxxxxxxx = ☃xx; ☃xxxxxxxxxx < ☃xxx; ☃xxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxx = ☃xxxx; ☃xxxxxxxxxxx < ☃xxxxx; ☃xxxxxxxxxxx++) {
                  ☃xxxxxxxx.c(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx);
                  alz ☃xxxxxxxxxxxx = this.p(☃xxxxxxxx);
                  afh ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx.c();
                  if (☃xxxxxxxxxxxxx.t() == ☃) {
                     double ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxx + 1 - ahv.b(☃xxxxxxxxxxxx.b(ahv.b));
                     if (☃xxx >= ☃xxxxxxxxxxxxxx) {
                        ☃xxxxxx = true;
                        ☃xxxxxxx = ☃xxxxxxxxxxxxx.a(this, ☃xxxxxxxx, ☃, ☃xxxxxxx);
                     }
                  }
               }
            }
         }

         if (☃xxxxxxx.b() > 0.0 && ☃.aL()) {
            ☃xxxxxxx = ☃xxxxxxx.a();
            double ☃xxxxxxxxx = 0.014;
            ☃.v = ☃.v + ☃xxxxxxx.a * ☃xxxxxxxxx;
            ☃.w = ☃.w + ☃xxxxxxx.b * ☃xxxxxxxxx;
            ☃.x = ☃.x + ☃xxxxxxx.c * ☃xxxxxxxxx;
         }

         return ☃xxxxxx;
      }
   }

   public boolean a(aug var1, arm var2) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.d + 1.0);
      int ☃xx = ns.c(☃.b);
      int ☃xxx = ns.c(☃.e + 1.0);
      int ☃xxxx = ns.c(☃.c);
      int ☃xxxxx = ns.c(☃.f + 1.0);
      cj.a ☃xxxxxx = new cj.a();

      for (int ☃xxxxxxx = ☃; ☃xxxxxxx < ☃x; ☃xxxxxxx++) {
         for (int ☃xxxxxxxx = ☃xx; ☃xxxxxxxx < ☃xxx; ☃xxxxxxxx++) {
            for (int ☃xxxxxxxxx = ☃xxxx; ☃xxxxxxxxx < ☃xxxxx; ☃xxxxxxxxx++) {
               if (this.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx)).c().t() == ☃) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean b(aug var1, arm var2) {
      int ☃ = ns.c(☃.a);
      int ☃x = ns.c(☃.d + 1.0);
      int ☃xx = ns.c(☃.b);
      int ☃xxx = ns.c(☃.e + 1.0);
      int ☃xxxx = ns.c(☃.c);
      int ☃xxxxx = ns.c(☃.f + 1.0);
      cj.a ☃xxxxxx = new cj.a();

      for (int ☃xxxxxxx = ☃; ☃xxxxxxx < ☃x; ☃xxxxxxx++) {
         for (int ☃xxxxxxxx = ☃xx; ☃xxxxxxxx < ☃xxx; ☃xxxxxxxx++) {
            for (int ☃xxxxxxxxx = ☃xxxx; ☃xxxxxxxxx < ☃xxxxx; ☃xxxxxxxxx++) {
               alz ☃xxxxxxxxxx = this.p(☃xxxxxx.c(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx));
               afh ☃xxxxxxxxxxx = ☃xxxxxxxxxx.c();
               if (☃xxxxxxxxxxx.t() == ☃) {
                  int ☃xxxxxxxxxxxx = ☃xxxxxxxxxx.b(ahv.b);
                  double ☃xxxxxxxxxxxxx = ☃xxxxxxxx + 1;
                  if (☃xxxxxxxxxxxx < 8) {
                     ☃xxxxxxxxxxxxx = ☃xxxxxxxx + 1 - ☃xxxxxxxxxxxx / 8.0;
                  }

                  if (☃xxxxxxxxxxxxx >= ☃.b) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9) {
      return this.a(☃, ☃, ☃, ☃, ☃, false, ☃);
   }

   public adi a(pk var1, double var2, double var4, double var6, float var8, boolean var9, boolean var10) {
      adi ☃ = new adi(this, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      ☃.a();
      ☃.a(true);
      return ☃;
   }

   public float a(aui var1, aug var2) {
      double ☃ = 1.0 / ((☃.d - ☃.a) * 2.0 + 1.0);
      double ☃x = 1.0 / ((☃.e - ☃.b) * 2.0 + 1.0);
      double ☃xx = 1.0 / ((☃.f - ☃.c) * 2.0 + 1.0);
      double ☃xxx = (1.0 - Math.floor(1.0 / ☃) * ☃) / 2.0;
      double ☃xxxx = (1.0 - Math.floor(1.0 / ☃xx) * ☃xx) / 2.0;
      if (!(☃ < 0.0) && !(☃x < 0.0) && !(☃xx < 0.0)) {
         int ☃xxxxx = 0;
         int ☃xxxxxx = 0;

         for (float ☃xxxxxxx = 0.0F; ☃xxxxxxx <= 1.0F; ☃xxxxxxx = (float)(☃xxxxxxx + ☃)) {
            for (float ☃xxxxxxxx = 0.0F; ☃xxxxxxxx <= 1.0F; ☃xxxxxxxx = (float)(☃xxxxxxxx + ☃x)) {
               for (float ☃xxxxxxxxx = 0.0F; ☃xxxxxxxxx <= 1.0F; ☃xxxxxxxxx = (float)(☃xxxxxxxxx + ☃xx)) {
                  double ☃xxxxxxxxxx = ☃.a + (☃.d - ☃.a) * ☃xxxxxxx;
                  double ☃xxxxxxxxxxx = ☃.b + (☃.e - ☃.b) * ☃xxxxxxxx;
                  double ☃xxxxxxxxxxxx = ☃.c + (☃.f - ☃.c) * ☃xxxxxxxxx;
                  if (this.a(new aui(☃xxxxxxxxxx + ☃xxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx + ☃xxxx), ☃) == null) {
                     ☃xxxxx++;
                  }

                  ☃xxxxxx++;
               }
            }
         }

         return (float)☃xxxxx / ☃xxxxxx;
      } else {
         return 0.0F;
      }
   }

   public boolean a(wn var1, cj var2, cq var3) {
      ☃ = ☃.a(☃);
      if (this.p(☃).c() == afi.ab) {
         this.a(☃, 1004, ☃, 0);
         this.g(☃);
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
      if (!this.a(☃)) {
         return null;
      } else {
         akw ☃ = null;
         if (this.M) {
            for (int ☃x = 0; ☃x < this.b.size(); ☃x++) {
               akw ☃xx = this.b.get(☃x);
               if (!☃xx.x() && ☃xx.v().equals(☃)) {
                  ☃ = ☃xx;
                  break;
               }
            }
         }

         if (☃ == null) {
            ☃ = this.f(☃).a(☃, amy.a.a);
         }

         if (☃ == null) {
            for (int ☃xx = 0; ☃xx < this.b.size(); ☃xx++) {
               akw ☃xxx = this.b.get(☃xx);
               if (!☃xxx.x() && ☃xxx.v().equals(☃)) {
                  ☃ = ☃xxx;
                  break;
               }
            }
         }

         return ☃;
      }
   }

   public void a(cj var1, akw var2) {
      if (☃ != null && !☃.x()) {
         if (this.M) {
            ☃.a(☃);
            Iterator<akw> ☃ = this.b.iterator();

            while (☃.hasNext()) {
               akw ☃x = ☃.next();
               if (☃x.v().equals(☃)) {
                  ☃x.y();
                  ☃.remove();
               }
            }

            this.b.add(☃);
         } else {
            this.a(☃);
            this.f(☃).a(☃, ☃);
         }
      }
   }

   public void t(cj var1) {
      akw ☃ = this.s(☃);
      if (☃ != null && this.M) {
         ☃.y();
         this.b.remove(☃);
      } else {
         if (☃ != null) {
            this.b.remove(☃);
            this.h.remove(☃);
            this.i.remove(☃);
         }

         this.f(☃).e(☃);
      }
   }

   public void b(akw var1) {
      this.c.add(☃);
   }

   public boolean u(cj var1) {
      alz ☃ = this.p(☃);
      aug ☃x = ☃.c().a(this, ☃, ☃);
      return ☃x != null && ☃x.a() >= 1.0;
   }

   public static boolean a(adq var0, cj var1) {
      alz ☃ = ☃.p(☃);
      afh ☃x = ☃.c();
      if (☃x.t().k() && ☃x.d()) {
         return true;
      } else if (☃x instanceof aju) {
         return ☃.b(aju.b) == aju.a.a;
      } else if (☃x instanceof ahh) {
         return ☃.b(ahh.a) == ahh.a.a;
      } else if (☃x instanceof ahn) {
         return true;
      } else {
         return ☃x instanceof ajp ? ☃.b(ajp.a) == 7 : false;
      }
   }

   public boolean d(cj var1, boolean var2) {
      if (!this.a(☃)) {
         return ☃;
      } else {
         amy ☃ = this.v.a(☃);
         if (☃.f()) {
            return ☃;
         } else {
            afh ☃x = this.p(☃).c();
            return ☃x.t().k() && ☃x.d();
         }
      }
   }

   public void B() {
      int ☃ = this.a(1.0F);
      if (☃ != this.I) {
         this.I = ☃;
      }
   }

   public void a(boolean var1, boolean var2) {
      this.F = ☃;
      this.G = ☃;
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
            int ☃ = this.x.A();
            if (☃ > 0) {
               this.x.i(--☃);
               this.x.f(this.x.n() ? 1 : 2);
               this.x.g(this.x.p() ? 1 : 2);
            }

            int ☃x = this.x.o();
            if (☃x <= 0) {
               if (this.x.n()) {
                  this.x.f(this.s.nextInt(12000) + 3600);
               } else {
                  this.x.f(this.s.nextInt(168000) + 12000);
               }
            } else {
               this.x.f(--☃x);
               if (☃x <= 0) {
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
            int ☃xx = this.x.q();
            if (☃xx <= 0) {
               if (this.x.p()) {
                  this.x.g(this.s.nextInt(12000) + 12000);
               } else {
                  this.x.g(this.s.nextInt(168000) + 12000);
               }
            } else {
               this.x.g(--☃xx);
               if (☃xx <= 0) {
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

      for (int ☃ = 0; ☃ < this.j.size(); ☃++) {
         wn ☃x = this.j.get(☃);
         int ☃xx = ns.c(☃x.s / 16.0);
         int ☃xxx = ns.c(☃x.u / 16.0);
         int ☃xxxx = this.q();

         for (int ☃xxxxx = -☃xxxx; ☃xxxxx <= ☃xxxx; ☃xxxxx++) {
            for (int ☃xxxxxx = -☃xxxx; ☃xxxxxx <= ☃xxxx; ☃xxxxxx++) {
               this.E.add(new adg(☃xxxxx + ☃xx, ☃xxxxxx + ☃xxx));
            }
         }
      }

      this.B.b();
      if (this.L > 0) {
         this.L--;
      }

      this.B.a("playerCheckLight");
      if (!this.j.isEmpty()) {
         int ☃ = this.s.nextInt(this.j.size());
         wn ☃x = this.j.get(☃);
         int ☃xx = ns.c(☃x.s) + this.s.nextInt(11) - 5;
         int ☃xxx = ns.c(☃x.t) + this.s.nextInt(11) - 5;
         int ☃xxxx = ns.c(☃x.u) + this.s.nextInt(11) - 5;
         this.x(new cj(☃xx, ☃xxx, ☃xxxx));
      }

      this.B.b();
   }

   protected abstract int q();

   protected void a(int var1, int var2, amy var3) {
      this.B.c("moodSound");
      if (this.L == 0 && !this.D) {
         this.m = this.m * 3 + 1013904223;
         int ☃ = this.m >> 2;
         int ☃x = ☃ & 15;
         int ☃xx = ☃ >> 8 & 15;
         int ☃xxx = ☃ >> 16 & 0xFF;
         cj ☃xxxx = new cj(☃x, ☃xxx, ☃xx);
         afh ☃xxxxx = ☃.a(☃xxxx);
         ☃x += ☃;
         ☃xx += ☃;
         if (☃xxxxx.t() == arm.a && this.k(☃xxxx) <= this.s.nextInt(8) && this.b(ads.a, ☃xxxx) <= 0) {
            wn ☃xxxxxx = this.a(☃x + 0.5, ☃xxx + 0.5, ☃xx + 0.5, 8.0);
            if (☃xxxxxx != null && ☃xxxxxx.e(☃x + 0.5, ☃xxx + 0.5, ☃xx + 0.5) > 4.0) {
               this.a(☃x + 0.5, ☃xxx + 0.5, ☃xx + 0.5, "ambient.cave.cave", 0.7F, 0.8F + this.s.nextFloat() * 0.2F);
               this.L = this.s.nextInt(12000) + 6000;
            }
         }
      }

      this.B.c("checkLight");
      ☃.m();
   }

   protected void h() {
      this.D();
   }

   public void a(afh var1, cj var2, Random var3) {
      this.e = true;
      ☃.b(this, ☃, this.p(☃), ☃);
      this.e = false;
   }

   public boolean v(cj var1) {
      return this.e(☃, false);
   }

   public boolean w(cj var1) {
      return this.e(☃, true);
   }

   public boolean e(cj var1, boolean var2) {
      ady ☃ = this.b(☃);
      float ☃x = ☃.a(☃);
      if (☃x > 0.15F) {
         return false;
      } else {
         if (☃.o() >= 0 && ☃.o() < 256 && this.b(ads.b, ☃) < 10) {
            alz ☃xx = this.p(☃);
            afh ☃xxx = ☃xx.c();
            if ((☃xxx == afi.j || ☃xxx == afi.i) && ☃xx.b(ahv.b) == 0) {
               if (!☃) {
                  return true;
               }

               boolean ☃xxxx = this.F(☃.e()) && this.F(☃.f()) && this.F(☃.c()) && this.F(☃.d());
               if (!☃xxxx) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private boolean F(cj var1) {
      return this.p(☃).c().t() == arm.h;
   }

   public boolean f(cj var1, boolean var2) {
      ady ☃ = this.b(☃);
      float ☃x = ☃.a(☃);
      if (☃x > 0.15F) {
         return false;
      } else if (!☃) {
         return true;
      } else {
         if (☃.o() >= 0 && ☃.o() < 256 && this.b(ads.b, ☃) < 10) {
            afh ☃xx = this.p(☃).c();
            if (☃xx.t() == arm.a && afi.aH.d(this, ☃)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean x(cj var1) {
      boolean ☃ = false;
      if (!this.t.o()) {
         ☃ |= this.c(ads.a, ☃);
      }

      return ☃ | this.c(ads.b, ☃);
   }

   private int a(cj var1, ads var2) {
      if (☃ == ads.a && this.i(☃)) {
         return 15;
      } else {
         afh ☃ = this.p(☃).c();
         int ☃x = ☃ == ads.a ? 0 : ☃.r();
         int ☃xx = ☃.p();
         if (☃xx >= 15 && ☃.r() > 0) {
            ☃xx = 1;
         }

         if (☃xx < 1) {
            ☃xx = 1;
         }

         if (☃xx >= 15) {
            return 0;
         } else if (☃x >= 14) {
            return ☃x;
         } else {
            for (cq ☃xxx : cq.values()) {
               cj ☃xxxx = ☃.a(☃xxx);
               int ☃xxxxx = this.b(☃, ☃xxxx) - ☃xx;
               if (☃xxxxx > ☃x) {
                  ☃x = ☃xxxxx;
               }

               if (☃x >= 14) {
                  return ☃x;
               }
            }

            return ☃x;
         }
      }
   }

   public boolean c(ads var1, cj var2) {
      if (!this.a(☃, 17, false)) {
         return false;
      } else {
         int ☃ = 0;
         int ☃x = 0;
         this.B.a("getBrightness");
         int ☃xx = this.b(☃, ☃);
         int ☃xxx = this.a(☃, ☃);
         int ☃xxxx = ☃.n();
         int ☃xxxxx = ☃.o();
         int ☃xxxxxx = ☃.p();
         if (☃xxx > ☃xx) {
            this.H[☃x++] = 133152;
         } else if (☃xxx < ☃xx) {
            this.H[☃x++] = 133152 | ☃xx << 18;

            while (☃ < ☃x) {
               int ☃xxxxxxx = this.H[☃++];
               int ☃xxxxxxxx = (☃xxxxxxx & 63) - 32 + ☃xxxx;
               int ☃xxxxxxxxx = (☃xxxxxxx >> 6 & 63) - 32 + ☃xxxxx;
               int ☃xxxxxxxxxx = (☃xxxxxxx >> 12 & 63) - 32 + ☃xxxxxx;
               int ☃xxxxxxxxxxx = ☃xxxxxxx >> 18 & 15;
               cj ☃xxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx);
               int ☃xxxxxxxxxxxxx = this.b(☃, ☃xxxxxxxxxxxx);
               if (☃xxxxxxxxxxxxx == ☃xxxxxxxxxxx) {
                  this.a(☃, ☃xxxxxxxxxxxx, 0);
                  if (☃xxxxxxxxxxx > 0) {
                     int ☃xxxxxxxxxxxxxx = ns.a(☃xxxxxxxx - ☃xxxx);
                     int ☃xxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxx - ☃xxxxx);
                     int ☃xxxxxxxxxxxxxxxx = ns.a(☃xxxxxxxxxx - ☃xxxxxx);
                     if (☃xxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxx < 17) {
                        cj.a ☃xxxxxxxxxxxxxxxxx = new cj.a();

                        for (cq ☃xxxxxxxxxxxxxxxxxx : cq.values()) {
                           int ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxx + ☃xxxxxxxxxxxxxxxxxx.g();
                           int ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx.h();
                           int ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx.i();
                           ☃xxxxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx);
                           int ☃xxxxxxxxxxxxxxxxxxxxxx = Math.max(1, this.p(☃xxxxxxxxxxxxxxxxx).c().p());
                           ☃xxxxxxxxxxxxx = this.b(☃, ☃xxxxxxxxxxxxxxxxx);
                           if (☃xxxxxxxxxxxxx == ☃xxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxx && ☃x < this.H.length) {
                              this.H[☃x++] = ☃xxxxxxxxxxxxxxxxxxx - ☃xxxx + 32
                                 | ☃xxxxxxxxxxxxxxxxxxxx - ☃xxxxx + 32 << 6
                                 | ☃xxxxxxxxxxxxxxxxxxxxx - ☃xxxxxx + 32 << 12
                                 | ☃xxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxx << 18;
                           }
                        }
                     }
                  }
               }
            }

            ☃ = 0;
         }

         this.B.b();
         this.B.a("checkedPosition < toCheckCount");

         while (☃ < ☃x) {
            int ☃xxxxxxx = this.H[☃++];
            int ☃xxxxxxxx = (☃xxxxxxx & 63) - 32 + ☃xxxx;
            int ☃xxxxxxxxx = (☃xxxxxxx >> 6 & 63) - 32 + ☃xxxxx;
            int ☃xxxxxxxxxx = (☃xxxxxxx >> 12 & 63) - 32 + ☃xxxxxx;
            cj ☃xxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx);
            int ☃xxxxxxxxxxxx = this.b(☃, ☃xxxxxxxxxxx);
            int ☃xxxxxxxxxxxxx = this.a(☃xxxxxxxxxxx, ☃);
            if (☃xxxxxxxxxxxxx != ☃xxxxxxxxxxxx) {
               this.a(☃, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxx);
               if (☃xxxxxxxxxxxxx > ☃xxxxxxxxxxxx) {
                  int ☃xxxxxxxxxxxxxx = Math.abs(☃xxxxxxxx - ☃xxxx);
                  int ☃xxxxxxxxxxxxxxx = Math.abs(☃xxxxxxxxx - ☃xxxxx);
                  int ☃xxxxxxxxxxxxxxxx = Math.abs(☃xxxxxxxxxx - ☃xxxxxx);
                  boolean ☃xxxxxxxxxxxxxxxxx = ☃x < this.H.length - 6;
                  if (☃xxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxx < 17 && ☃xxxxxxxxxxxxxxxxx) {
                     if (this.b(☃, ☃xxxxxxxxxxx.e()) < ☃xxxxxxxxxxxxx) {
                        this.H[☃x++] = ☃xxxxxxxx - 1 - ☃xxxx + 32 + (☃xxxxxxxxx - ☃xxxxx + 32 << 6) + (☃xxxxxxxxxx - ☃xxxxxx + 32 << 12);
                     }

                     if (this.b(☃, ☃xxxxxxxxxxx.f()) < ☃xxxxxxxxxxxxx) {
                        this.H[☃x++] = ☃xxxxxxxx + 1 - ☃xxxx + 32 + (☃xxxxxxxxx - ☃xxxxx + 32 << 6) + (☃xxxxxxxxxx - ☃xxxxxx + 32 << 12);
                     }

                     if (this.b(☃, ☃xxxxxxxxxxx.b()) < ☃xxxxxxxxxxxxx) {
                        this.H[☃x++] = ☃xxxxxxxx - ☃xxxx + 32 + (☃xxxxxxxxx - 1 - ☃xxxxx + 32 << 6) + (☃xxxxxxxxxx - ☃xxxxxx + 32 << 12);
                     }

                     if (this.b(☃, ☃xxxxxxxxxxx.a()) < ☃xxxxxxxxxxxxx) {
                        this.H[☃x++] = ☃xxxxxxxx - ☃xxxx + 32 + (☃xxxxxxxxx + 1 - ☃xxxxx + 32 << 6) + (☃xxxxxxxxxx - ☃xxxxxx + 32 << 12);
                     }

                     if (this.b(☃, ☃xxxxxxxxxxx.c()) < ☃xxxxxxxxxxxxx) {
                        this.H[☃x++] = ☃xxxxxxxx - ☃xxxx + 32 + (☃xxxxxxxxx - ☃xxxxx + 32 << 6) + (☃xxxxxxxxxx - 1 - ☃xxxxxx + 32 << 12);
                     }

                     if (this.b(☃, ☃xxxxxxxxxxx.d()) < ☃xxxxxxxxxxxxx) {
                        this.H[☃x++] = ☃xxxxxxxx - ☃xxxx + 32 + (☃xxxxxxxxx - ☃xxxxx + 32 << 6) + (☃xxxxxxxxxx + 1 - ☃xxxxxx + 32 << 12);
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
      return this.a(☃, ☃, po.d);
   }

   public List<pk> a(pk var1, aug var2, Predicate<? super pk> var3) {
      List<pk> ☃ = Lists.newArrayList();
      int ☃x = ns.c((☃.a - 2.0) / 16.0);
      int ☃xx = ns.c((☃.d + 2.0) / 16.0);
      int ☃xxx = ns.c((☃.c - 2.0) / 16.0);
      int ☃xxxx = ns.c((☃.f + 2.0) / 16.0);

      for (int ☃xxxxx = ☃x; ☃xxxxx <= ☃xx; ☃xxxxx++) {
         for (int ☃xxxxxx = ☃xxx; ☃xxxxxx <= ☃xxxx; ☃xxxxxx++) {
            if (this.a(☃xxxxx, ☃xxxxxx, true)) {
               this.a(☃xxxxx, ☃xxxxxx).a(☃, ☃, ☃, ☃);
            }
         }
      }

      return ☃;
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, Predicate<? super T> var2) {
      List<T> ☃ = Lists.newArrayList();

      for (pk ☃x : this.f) {
         if (☃.isAssignableFrom(☃x.getClass()) && ☃.apply(☃x)) {
            ☃.add((T)☃x);
         }
      }

      return ☃;
   }

   public <T extends pk> List<T> b(Class<? extends T> var1, Predicate<? super T> var2) {
      List<T> ☃ = Lists.newArrayList();

      for (pk ☃x : this.j) {
         if (☃.isAssignableFrom(☃x.getClass()) && ☃.apply(☃x)) {
            ☃.add((T)☃x);
         }
      }

      return ☃;
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, aug var2) {
      return this.a(☃, ☃, po.d);
   }

   public <T extends pk> List<T> a(Class<? extends T> var1, aug var2, Predicate<? super T> var3) {
      int ☃ = ns.c((☃.a - 2.0) / 16.0);
      int ☃x = ns.c((☃.d + 2.0) / 16.0);
      int ☃xx = ns.c((☃.c - 2.0) / 16.0);
      int ☃xxx = ns.c((☃.f + 2.0) / 16.0);
      List<T> ☃xxxx = Lists.newArrayList();

      for (int ☃xxxxx = ☃; ☃xxxxx <= ☃x; ☃xxxxx++) {
         for (int ☃xxxxxx = ☃xx; ☃xxxxxx <= ☃xxx; ☃xxxxxx++) {
            if (this.a(☃xxxxx, ☃xxxxxx, true)) {
               this.a(☃xxxxx, ☃xxxxxx).a(☃, ☃, ☃xxxx, ☃);
            }
         }
      }

      return ☃xxxx;
   }

   public <T extends pk> T a(Class<? extends T> var1, aug var2, T var3) {
      List<T> ☃ = this.a(☃, ☃);
      T ☃x = null;
      double ☃xx = Double.MAX_VALUE;

      for (int ☃xxx = 0; ☃xxx < ☃.size(); ☃xxx++) {
         T ☃xxxx = (T)☃.get(☃xxx);
         if (☃xxxx != ☃ && po.d.apply(☃xxxx)) {
            double ☃xxxxx = ☃.h(☃xxxx);
            if (!(☃xxxxx > ☃xx)) {
               ☃x = ☃xxxx;
               ☃xx = ☃xxxxx;
            }
         }
      }

      return ☃x;
   }

   public pk a(int var1) {
      return this.l.a(☃);
   }

   public List<pk> E() {
      return this.f;
   }

   public void b(cj var1, akw var2) {
      if (this.e(☃)) {
         this.f(☃).e();
      }
   }

   public int a(Class<?> var1) {
      int ☃ = 0;

      for (pk ☃x : this.f) {
         if ((!(☃x instanceof ps) || !((ps)☃x).bZ()) && ☃.isAssignableFrom(☃x.getClass())) {
            ☃++;
         }
      }

      return ☃;
   }

   public void b(Collection<pk> var1) {
      this.f.addAll(☃);

      for (pk ☃ : ☃) {
         this.a(☃);
      }
   }

   public void c(Collection<pk> var1) {
      this.g.addAll(☃);
   }

   public boolean a(afh var1, cj var2, boolean var3, cq var4, pk var5, zx var6) {
      afh ☃ = this.p(☃).c();
      aug ☃x = ☃ ? null : ☃.a(this, ☃, ☃.Q());
      if (☃x != null && !this.a(☃x, ☃)) {
         return false;
      } else {
         return ☃.t() == arm.q && ☃ == afi.cf ? true : ☃.t().j() && ☃.a(this, ☃, ☃, ☃);
      }
   }

   public int F() {
      return this.a;
   }

   public void b(int var1) {
      this.a = ☃;
   }

   @Override
   public int a(cj var1, cq var2) {
      alz ☃ = this.p(☃);
      return ☃.c().b(this, ☃, ☃, ☃);
   }

   @Override
   public adr G() {
      return this.x.u();
   }

   public int y(cj var1) {
      int ☃ = 0;
      ☃ = Math.max(☃, this.a(☃.b(), cq.a));
      if (☃ >= 15) {
         return ☃;
      } else {
         ☃ = Math.max(☃, this.a(☃.a(), cq.b));
         if (☃ >= 15) {
            return ☃;
         } else {
            ☃ = Math.max(☃, this.a(☃.c(), cq.c));
            if (☃ >= 15) {
               return ☃;
            } else {
               ☃ = Math.max(☃, this.a(☃.d(), cq.d));
               if (☃ >= 15) {
                  return ☃;
               } else {
                  ☃ = Math.max(☃, this.a(☃.e(), cq.e));
                  if (☃ >= 15) {
                     return ☃;
                  } else {
                     ☃ = Math.max(☃, this.a(☃.f(), cq.f));
                     return ☃ >= 15 ? ☃ : ☃;
                  }
               }
            }
         }
      }
   }

   public boolean b(cj var1, cq var2) {
      return this.c(☃, ☃) > 0;
   }

   public int c(cj var1, cq var2) {
      alz ☃ = this.p(☃);
      afh ☃x = ☃.c();
      return ☃x.v() ? this.y(☃) : ☃x.a(this, ☃, ☃, ☃);
   }

   public boolean z(cj var1) {
      if (this.c(☃.b(), cq.a) > 0) {
         return true;
      } else if (this.c(☃.a(), cq.b) > 0) {
         return true;
      } else if (this.c(☃.c(), cq.c) > 0) {
         return true;
      } else if (this.c(☃.d(), cq.d) > 0) {
         return true;
      } else {
         return this.c(☃.e(), cq.e) > 0 ? true : this.c(☃.f(), cq.f) > 0;
      }
   }

   public int A(cj var1) {
      int ☃ = 0;

      for (cq ☃x : cq.values()) {
         int ☃xx = this.c(☃.a(☃x), ☃x);
         if (☃xx >= 15) {
            return 15;
         }

         if (☃xx > ☃) {
            ☃ = ☃xx;
         }
      }

      return ☃;
   }

   public wn a(pk var1, double var2) {
      return this.a(☃.s, ☃.t, ☃.u, ☃);
   }

   public wn a(double var1, double var3, double var5, double var7) {
      double ☃ = -1.0;
      wn ☃x = null;

      for (int ☃xx = 0; ☃xx < this.j.size(); ☃xx++) {
         wn ☃xxx = this.j.get(☃xx);
         if (po.d.apply(☃xxx)) {
            double ☃xxxx = ☃xxx.e(☃, ☃, ☃);
            if ((☃ < 0.0 || ☃xxxx < ☃ * ☃) && (☃ == -1.0 || ☃xxxx < ☃)) {
               ☃ = ☃xxxx;
               ☃x = ☃xxx;
            }
         }
      }

      return ☃x;
   }

   public boolean b(double var1, double var3, double var5, double var7) {
      for (int ☃ = 0; ☃ < this.j.size(); ☃++) {
         wn ☃x = this.j.get(☃);
         if (po.d.apply(☃x)) {
            double ☃xx = ☃x.e(☃, ☃, ☃);
            if (☃ < 0.0 || ☃xx < ☃ * ☃) {
               return true;
            }
         }
      }

      return false;
   }

   public wn a(String var1) {
      for (int ☃ = 0; ☃ < this.j.size(); ☃++) {
         wn ☃x = this.j.get(☃);
         if (☃.equals(☃x.e_())) {
            return ☃x;
         }
      }

      return null;
   }

   public wn b(UUID var1) {
      for (int ☃ = 0; ☃ < this.j.size(); ☃++) {
         wn ☃x = this.j.get(☃);
         if (☃.equals(☃x.aK())) {
            return ☃x;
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
      this.x.b(☃);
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
      this.x.c(☃);
   }

   public cj M() {
      cj ☃ = new cj(this.x.c(), this.x.d(), this.x.e());
      if (!this.af().a(☃)) {
         ☃ = this.m(new cj(this.af().f(), 0.0, this.af().g()));
      }

      return ☃;
   }

   public void B(cj var1) {
      this.x.a(☃);
   }

   public void h(pk var1) {
      int ☃ = ns.c(☃.s / 16.0);
      int ☃x = ns.c(☃.u / 16.0);
      int ☃xx = 2;

      for (int ☃xxx = ☃ - ☃xx; ☃xxx <= ☃ + ☃xx; ☃xxx++) {
         for (int ☃xxxx = ☃x - ☃xx; ☃xxxx <= ☃x + ☃xx; ☃xxxx++) {
            this.a(☃xxx, ☃xxxx);
         }
      }

      if (!this.f.contains(☃)) {
         this.f.add(☃);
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
      ☃.a(this, ☃, this.p(☃), ☃, ☃);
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
      return (this.q + (this.r - this.q) * ☃) * this.j(☃);
   }

   public void i(float var1) {
      this.q = ☃;
      this.r = ☃;
   }

   public float j(float var1) {
      return this.o + (this.p - this.o) * ☃;
   }

   public void k(float var1) {
      this.o = ☃;
      this.p = ☃;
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
      } else if (!this.i(☃)) {
         return false;
      } else if (this.q(☃).o() > ☃.o()) {
         return false;
      } else {
         ady ☃ = this.b(☃);
         if (☃.d()) {
            return false;
         } else {
            return this.f(☃, false) ? false : ☃.e();
         }
      }
   }

   public boolean D(cj var1) {
      ady ☃ = this.b(☃);
      return ☃.f();
   }

   public aua T() {
      return this.z;
   }

   public void a(String var1, ate var2) {
      this.z.a(☃, ☃);
   }

   public ate a(Class<? extends ate> var1, String var2) {
      return this.z.a(☃, ☃);
   }

   public int b(String var1) {
      return this.z.a(☃);
   }

   public void a(int var1, cj var2, int var3) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         this.u.get(☃).a(☃, ☃, ☃);
      }
   }

   public void b(int var1, cj var2, int var3) {
      this.a(null, ☃, ☃, ☃);
   }

   public void a(wn var1, int var2, cj var3, int var4) {
      try {
         for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
            this.u.get(☃).a(☃, ☃, ☃, ☃);
         }
      } catch (Throwable var8) {
         b ☃ = b.a(var8, "Playing level event");
         c ☃x = ☃.a("Level event being played");
         ☃x.a("Block coordinates", c.a(☃));
         ☃x.a("Event source", ☃);
         ☃x.a("Event type", ☃);
         ☃x.a("Event data", ☃);
         throw new e(☃);
      }
   }

   public int U() {
      return 256;
   }

   public int V() {
      return this.t.o() ? 128 : 256;
   }

   public Random a(int var1, int var2, int var3) {
      long ☃ = ☃ * 341873128712L + ☃ * 132897987541L + this.P().b() + ☃;
      this.s.setSeed(☃);
      return this.s;
   }

   public cj a(String var1, cj var2) {
      return this.N().a(this, ☃, ☃);
   }

   @Override
   public boolean W() {
      return false;
   }

   public double X() {
      return this.x.u() == adr.c ? 0.0 : 63.0;
   }

   public c a(b var1) {
      c ☃ = ☃.a("Affected level", 1);
      ☃.a("Level name", this.x == null ? "????" : this.x.k());
      ☃.a("All players", new Callable<String>() {
         public String a() {
            return adm.this.j.size() + " total; " + adm.this.j.toString();
         }
      });
      ☃.a("Chunk stats", new Callable<String>() {
         public String a() {
            return adm.this.v.f();
         }
      });

      try {
         this.x.a(☃);
      } catch (Throwable var4) {
         ☃.a("Level Data Unobtainable", var4);
      }

      return ☃;
   }

   public void c(int var1, cj var2, int var3) {
      for (int ☃ = 0; ☃ < this.u.size(); ☃++) {
         ado ☃x = this.u.get(☃);
         ☃x.b(☃, ☃, ☃);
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
      for (cq ☃ : cq.c.a) {
         cj ☃x = ☃.a(☃);
         if (this.e(☃x)) {
            alz ☃xx = this.p(☃x);
            if (afi.cj.e(☃xx.c())) {
               ☃xx.c().a(this, ☃x, ☃xx, ☃);
            } else if (☃xx.c().v()) {
               ☃x = ☃x.a(☃);
               ☃xx = this.p(☃x);
               if (afi.cj.e(☃xx.c())) {
                  ☃xx.c().a(this, ☃x, ☃xx, ☃);
               }
            }
         }
      }
   }

   public ok E(cj var1) {
      long ☃ = 0L;
      float ☃x = 0.0F;
      if (this.e(☃)) {
         ☃x = this.y();
         ☃ = this.f(☃).w();
      }

      return new ok(this.aa(), this.L(), ☃, ☃x);
   }

   public oj aa() {
      return this.P().y();
   }

   public int ab() {
      return this.I;
   }

   public void c(int var1) {
      this.I = ☃;
   }

   public int ac() {
      return this.J;
   }

   public void d(int var1) {
      this.J = ☃;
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
      cj ☃ = this.M();
      int ☃x = ☃ * 16 + 8 - ☃.n();
      int ☃xx = ☃ * 16 + 8 - ☃.p();
      int ☃xxx = 128;
      return ☃x >= -☃xxx && ☃x <= ☃xxx && ☃xx >= -☃xxx && ☃xx <= ☃xxx;
   }
}
