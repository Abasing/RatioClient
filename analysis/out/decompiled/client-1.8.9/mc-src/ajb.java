import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class ajb extends afh {
   public static final amm<ajb.a> a = amm.a("north", ajb.a.class);
   public static final amm<ajb.a> b = amm.a("east", ajb.a.class);
   public static final amm<ajb.a> N = amm.a("south", ajb.a.class);
   public static final amm<ajb.a> O = amm.a("west", ajb.a.class);
   public static final amn P = amn.a("power", 0, 15);
   private boolean Q = true;
   private final Set<cj> R = Sets.newHashSet();

   public ajb() {
      super(arm.q);
      this.j(this.M.b().a(a, ajb.a.c).a(b, ajb.a.c).a(N, ajb.a.c).a(O, ajb.a.c).a(P, 0));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      ☃ = ☃.a(O, this.c(☃, ☃, cq.e));
      ☃ = ☃.a(b, this.c(☃, ☃, cq.f));
      ☃ = ☃.a(a, this.c(☃, ☃, cq.c));
      return ☃.a(N, this.c(☃, ☃, cq.d));
   }

   private ajb.a c(adq var1, cj var2, cq var3) {
      cj ☃ = ☃.a(☃);
      afh ☃x = ☃.p(☃.a(☃)).c();
      if (!a(☃.p(☃), ☃) && (☃x.u() || !d(☃.p(☃.b())))) {
         afh ☃xx = ☃.p(☃.a()).c();
         return !☃xx.u() && ☃x.u() && d(☃.p(☃.a())) ? ajb.a.a : ajb.a.c;
      } else {
         return ajb.a.b;
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      alz ☃ = ☃.p(☃);
      return ☃.c() != this ? super.a(☃, ☃, ☃) : this.b(☃.b(P));
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return adm.a(☃, ☃.b()) || ☃.p(☃.b()).c() == afi.aX;
   }

   private alz e(adm var1, cj var2, alz var3) {
      ☃ = this.a(☃, ☃, ☃, ☃);
      List<cj> ☃ = Lists.newArrayList(this.R);
      this.R.clear();

      for (cj ☃x : ☃) {
         ☃.c(☃x, this);
      }

      return ☃;
   }

   private alz a(adm var1, cj var2, cj var3, alz var4) {
      alz ☃ = ☃;
      int ☃x = ☃.b(P);
      int ☃xx = 0;
      ☃xx = this.a(☃, ☃, ☃xx);
      this.Q = false;
      int ☃xxx = ☃.A(☃);
      this.Q = true;
      if (☃xxx > 0 && ☃xxx > ☃xx - 1) {
         ☃xx = ☃xxx;
      }

      int ☃xxxx = 0;

      for (cq ☃xxxxx : cq.c.a) {
         cj ☃xxxxxx = ☃.a(☃xxxxx);
         boolean ☃xxxxxxx = ☃xxxxxx.n() != ☃.n() || ☃xxxxxx.p() != ☃.p();
         if (☃xxxxxxx) {
            ☃xxxx = this.a(☃, ☃xxxxxx, ☃xxxx);
         }

         if (☃.p(☃xxxxxx).c().v() && !☃.p(☃.a()).c().v()) {
            if (☃xxxxxxx && ☃.o() >= ☃.o()) {
               ☃xxxx = this.a(☃, ☃xxxxxx.a(), ☃xxxx);
            }
         } else if (!☃.p(☃xxxxxx).c().v() && ☃xxxxxxx && ☃.o() <= ☃.o()) {
            ☃xxxx = this.a(☃, ☃xxxxxx.b(), ☃xxxx);
         }
      }

      if (☃xxxx > ☃xx) {
         ☃xx = ☃xxxx - 1;
      } else if (☃xx > 0) {
         ☃xx--;
      } else {
         ☃xx = 0;
      }

      if (☃xxx > ☃xx - 1) {
         ☃xx = ☃xxx;
      }

      if (☃x != ☃xx) {
         ☃ = ☃.a(P, ☃xx);
         if (☃.p(☃) == ☃) {
            ☃.a(☃, ☃, 2);
         }

         this.R.add(☃);

         for (cq ☃xxxxx : cq.values()) {
            this.R.add(☃.a(☃xxxxx));
         }
      }

      return ☃;
   }

   private void e(adm var1, cj var2) {
      if (☃.p(☃).c() == this) {
         ☃.c(☃, this);

         for (cq ☃ : cq.values()) {
            ☃.c(☃.a(☃), this);
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!☃.D) {
         this.e(☃, ☃, ☃);

         for (cq ☃ : cq.c.b) {
            ☃.c(☃.a(☃), this);
         }

         for (cq ☃ : cq.c.a) {
            this.e(☃, ☃.a(☃));
         }

         for (cq ☃ : cq.c.a) {
            cj ☃x = ☃.a(☃);
            if (☃.p(☃x).c().v()) {
               this.e(☃, ☃x.a());
            } else {
               this.e(☃, ☃x.b());
            }
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      super.b(☃, ☃, ☃);
      if (!☃.D) {
         for (cq ☃ : cq.values()) {
            ☃.c(☃.a(☃), this);
         }

         this.e(☃, ☃, ☃);

         for (cq ☃ : cq.c.a) {
            this.e(☃, ☃.a(☃));
         }

         for (cq ☃ : cq.c.a) {
            cj ☃x = ☃.a(☃);
            if (☃.p(☃x).c().v()) {
               this.e(☃, ☃x.a());
            } else {
               this.e(☃, ☃x.b());
            }
         }
      }
   }

   private int a(adm var1, cj var2, int var3) {
      if (☃.p(☃).c() != this) {
         return ☃;
      } else {
         int ☃ = ☃.p(☃).b(P);
         return ☃ > ☃ ? ☃ : ☃;
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D) {
         if (this.d(☃, ☃)) {
            this.e(☃, ☃, ☃);
         } else {
            this.b(☃, ☃, ☃, 0);
            ☃.g(☃);
         }
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.aC;
   }

   @Override
   public int b(adq var1, cj var2, alz var3, cq var4) {
      return !this.Q ? 0 : this.a(☃, ☃, ☃, ☃);
   }

   @Override
   public int a(adq var1, cj var2, alz var3, cq var4) {
      if (!this.Q) {
         return 0;
      } else {
         int ☃ = ☃.b(P);
         if (☃ == 0) {
            return 0;
         } else if (☃ == cq.b) {
            return ☃;
         } else {
            EnumSet<cq> ☃x = EnumSet.noneOf(cq.class);

            for (cq ☃xx : cq.c.a) {
               if (this.d(☃, ☃, ☃xx)) {
                  ☃x.add(☃xx);
               }
            }

            if (☃.k().c() && ☃x.isEmpty()) {
               return ☃;
            } else {
               return ☃x.contains(☃) && !☃x.contains(☃.f()) && !☃x.contains(☃.e()) ? ☃ : 0;
            }
         }
      }
   }

   private boolean d(adq var1, cj var2, cq var3) {
      cj ☃ = ☃.a(☃);
      alz ☃x = ☃.p(☃);
      afh ☃xx = ☃x.c();
      boolean ☃xxx = ☃xx.v();
      boolean ☃xxxx = ☃.p(☃.a()).c().v();
      if (!☃xxxx && ☃xxx && e(☃, ☃.a())) {
         return true;
      } else if (a(☃x, ☃)) {
         return true;
      } else {
         return ☃xx == afi.bc && ☃x.b(agd.O) == ☃ ? true : !☃xxx && e(☃, ☃.b());
      }
   }

   protected static boolean e(adq var0, cj var1) {
      return d(☃.p(☃));
   }

   protected static boolean d(alz var0) {
      return a(☃, null);
   }

   protected static boolean a(alz var0, cq var1) {
      afh ☃ = ☃.c();
      if (☃ == afi.af) {
         return true;
      } else if (afi.bb.e(☃)) {
         cq ☃x = ☃.b(ajf.O);
         return ☃x == ☃ || ☃x.d() == ☃;
      } else {
         return ☃.i() && ☃ != null;
      }
   }

   @Override
   public boolean i() {
      return this.Q;
   }

   private int b(int var1) {
      float ☃ = ☃ / 15.0F;
      float ☃x = ☃ * 0.6F + 0.4F;
      if (☃ == 0) {
         ☃x = 0.3F;
      }

      float ☃xx = ☃ * ☃ * 0.7F - 0.5F;
      float ☃xxx = ☃ * ☃ * 0.6F - 0.7F;
      if (☃xx < 0.0F) {
         ☃xx = 0.0F;
      }

      if (☃xxx < 0.0F) {
         ☃xxx = 0.0F;
      }

      int ☃xxxx = ns.a((int)(☃x * 255.0F), 0, 255);
      int ☃xxxxx = ns.a((int)(☃xx * 255.0F), 0, 255);
      int ☃xxxxxx = ns.a((int)(☃xxx * 255.0F), 0, 255);
      return 0xFF000000 | ☃xxxx << 16 | ☃xxxxx << 8 | ☃xxxxxx;
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      int ☃ = ☃.b(P);
      if (☃ != 0) {
         double ☃x = ☃.n() + 0.5 + (☃.nextFloat() - 0.5) * 0.2;
         double ☃xx = ☃.o() + 0.0625F;
         double ☃xxx = ☃.p() + 0.5 + (☃.nextFloat() - 0.5) * 0.2;
         float ☃xxxx = ☃ / 15.0F;
         float ☃xxxxx = ☃xxxx * 0.6F + 0.4F;
         float ☃xxxxxx = Math.max(0.0F, ☃xxxx * ☃xxxx * 0.7F - 0.5F);
         float ☃xxxxxxx = Math.max(0.0F, ☃xxxx * ☃xxxx * 0.6F - 0.7F);
         ☃.a(cy.E, ☃x, ☃xx, ☃xxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
      }
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.aC;
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(P, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(P);
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O, P);
   }

   static enum a implements nw {
      a("up"),
      b("side"),
      c("none");

      private final String d;

      private a(String var3) {
         this.d = ☃;
      }

      @Override
      public String toString() {
         return this.l();
      }

      @Override
      public String l() {
         return this.d;
      }
   }
}
