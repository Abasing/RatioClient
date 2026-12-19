import com.google.common.cache.LoadingCache;
import java.util.Random;

public class aip extends ahj {
   public static final amm<cq.a> a = amm.a("axis", cq.a.class, cq.a.a, cq.a.c);

   public aip() {
      super(arm.E, false);
      this.j(this.M.b().a(a, cq.a.a));
      this.a(true);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      super.b(☃, ☃, ☃, ☃);
      if (☃.t.d() && ☃.Q().b("doMobSpawning") && ☃.nextInt(2000) < ☃.aa().a()) {
         int ☃ = ☃.o();
         cj ☃x = ☃;

         while (!adm.a(☃, ☃x) && ☃x.o() > 0) {
            ☃x = ☃x.b();
         }

         if (☃ > 0 && !☃.p(☃x.a()).c().v()) {
            pk ☃xx = aax.a(☃, 57, ☃x.n() + 0.5, ☃x.o() + 1.1, ☃x.p() + 0.5);
            if (☃xx != null) {
               ☃xx.aj = ☃xx.aq();
            }
         }
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public void a(adq var1, cj var2) {
      cq.a ☃ = ☃.p(☃).b(a);
      float ☃x = 0.125F;
      float ☃xx = 0.125F;
      if (☃ == cq.a.a) {
         ☃x = 0.5F;
      }

      if (☃ == cq.a.c) {
         ☃xx = 0.5F;
      }

      this.a(0.5F - ☃x, 0.0F, 0.5F - ☃xx, 0.5F + ☃x, 1.0F, 0.5F + ☃xx);
   }

   public static int a(cq.a var0) {
      if (☃ == cq.a.a) {
         return 1;
      } else {
         return ☃ == cq.a.c ? 2 : 0;
      }
   }

   @Override
   public boolean d() {
      return false;
   }

   public boolean e(adm var1, cj var2) {
      aip.a ☃ = new aip.a(☃, ☃, cq.a.a);
      if (☃.d() && ☃.e == 0) {
         ☃.e();
         return true;
      } else {
         aip.a ☃x = new aip.a(☃, ☃, cq.a.c);
         if (☃x.d() && ☃x.e == 0) {
            ☃x.e();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      cq.a ☃ = ☃.b(a);
      if (☃ == cq.a.a) {
         aip.a ☃x = new aip.a(☃, ☃, cq.a.a);
         if (!☃x.d() || ☃x.e < ☃x.h * ☃x.g) {
            ☃.a(☃, afi.a.Q());
         }
      } else if (☃ == cq.a.c) {
         aip.a ☃x = new aip.a(☃, ☃, cq.a.c);
         if (!☃x.d() || ☃x.e < ☃x.h * ☃x.g) {
            ☃.a(☃, afi.a.Q());
         }
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      cq.a ☃ = null;
      alz ☃x = ☃.p(☃);
      if (☃.p(☃).c() == this) {
         ☃ = ☃x.b(a);
         if (☃ == null) {
            return false;
         }

         if (☃ == cq.a.c && ☃ != cq.f && ☃ != cq.e) {
            return false;
         }

         if (☃ == cq.a.a && ☃ != cq.d && ☃ != cq.c) {
            return false;
         }
      }

      boolean ☃xx = ☃.p(☃.e()).c() == this && ☃.p(☃.f(2)).c() != this;
      boolean ☃xxx = ☃.p(☃.f()).c() == this && ☃.p(☃.g(2)).c() != this;
      boolean ☃xxxx = ☃.p(☃.c()).c() == this && ☃.p(☃.d(2)).c() != this;
      boolean ☃xxxxx = ☃.p(☃.d()).c() == this && ☃.p(☃.e(2)).c() != this;
      boolean ☃xxxxxx = ☃xx || ☃xxx || ☃ == cq.a.a;
      boolean ☃xxxxxxx = ☃xxxx || ☃xxxxx || ☃ == cq.a.c;
      if (☃xxxxxx && ☃ == cq.e) {
         return true;
      } else if (☃xxxxxx && ☃ == cq.f) {
         return true;
      } else {
         return ☃xxxxxxx && ☃ == cq.c ? true : ☃xxxxxxx && ☃ == cq.d;
      }
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public adf m() {
      return adf.d;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (☃.m == null && ☃.l == null) {
         ☃.d(☃);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (☃.nextInt(100) == 0) {
         ☃.a(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5, "portal.portal", 0.5F, ☃.nextFloat() * 0.4F + 0.8F, false);
      }

      for (int ☃ = 0; ☃ < 4; ☃++) {
         double ☃x = ☃.n() + ☃.nextFloat();
         double ☃xx = ☃.o() + ☃.nextFloat();
         double ☃xxx = ☃.p() + ☃.nextFloat();
         double ☃xxxx = (☃.nextFloat() - 0.5) * 0.5;
         double ☃xxxxx = (☃.nextFloat() - 0.5) * 0.5;
         double ☃xxxxxx = (☃.nextFloat() - 0.5) * 0.5;
         int ☃xxxxxxx = ☃.nextInt(2) * 2 - 1;
         if (☃.p(☃.e()).c() != this && ☃.p(☃.f()).c() != this) {
            ☃x = ☃.n() + 0.5 + 0.25 * ☃xxxxxxx;
            ☃xxxx = ☃.nextFloat() * 2.0F * ☃xxxxxxx;
         } else {
            ☃xxx = ☃.p() + 0.5 + 0.25 * ☃xxxxxxx;
            ☃xxxxxx = ☃.nextFloat() * 2.0F * ☃xxxxxxx;
         }

         ☃.a(cy.y, ☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx);
      }
   }

   @Override
   public zw c(adm var1, cj var2) {
      return null;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (☃ & 3) == 2 ? cq.a.c : cq.a.a);
   }

   @Override
   public int c(alz var1) {
      return a(☃.b(a));
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }

   public amd.b f(adm var1, cj var2) {
      cq.a ☃ = cq.a.c;
      aip.a ☃x = new aip.a(☃, ☃, cq.a.a);
      LoadingCache<cj, amc> ☃xx = amd.a(☃, true);
      if (!☃x.d()) {
         ☃ = cq.a.a;
         ☃x = new aip.a(☃, ☃, cq.a.c);
      }

      if (!☃x.d()) {
         return new amd.b(☃, cq.c, cq.b, ☃xx, 1, 1, 1);
      } else {
         int[] ☃xxx = new int[cq.b.values().length];
         cq ☃xxxx = ☃x.c.f();
         cj ☃xxxxx = ☃x.f.b(☃x.a() - 1);

         for (cq.b ☃xxxxxx : cq.b.values()) {
            amd.b ☃xxxxxxx = new amd.b(☃xxxx.c() == ☃xxxxxx ? ☃xxxxx : ☃xxxxx.a(☃x.c, ☃x.b() - 1), cq.a(☃xxxxxx, ☃), cq.b, ☃xx, ☃x.b(), ☃x.a(), 1);

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃x.b(); ☃xxxxxxxx++) {
               for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < ☃x.a(); ☃xxxxxxxxx++) {
                  amc ☃xxxxxxxxxx = ☃xxxxxxx.a(☃xxxxxxxx, ☃xxxxxxxxx, 1);
                  if (☃xxxxxxxxxx.a() != null && ☃xxxxxxxxxx.a().c().t() != arm.a) {
                     ☃xxx[☃xxxxxx.ordinal()]++;
                  }
               }
            }
         }

         cq.b ☃xxxxxx = cq.b.a;

         for (cq.b ☃xxxxxxx : cq.b.values()) {
            if (☃xxx[☃xxxxxxx.ordinal()] < ☃xxx[☃xxxxxx.ordinal()]) {
               ☃xxxxxx = ☃xxxxxxx;
            }
         }

         return new amd.b(☃xxxx.c() == ☃xxxxxx ? ☃xxxxx : ☃xxxxx.a(☃x.c, ☃x.b() - 1), cq.a(☃xxxxxx, ☃), cq.b, ☃xx, ☃x.b(), ☃x.a(), 1);
      }
   }

   public static class a {
      private final adm a;
      private final cq.a b;
      private final cq c;
      private final cq d;
      private int e = 0;
      private cj f;
      private int g;
      private int h;

      public a(adm var1, cj var2, cq.a var3) {
         this.a = ☃;
         this.b = ☃;
         if (☃ == cq.a.a) {
            this.d = cq.f;
            this.c = cq.e;
         } else {
            this.d = cq.c;
            this.c = cq.d;
         }

         cj ☃ = ☃;

         while (☃.o() > ☃.o() - 21 && ☃.o() > 0 && this.a(☃.p(☃.b()).c())) {
            ☃ = ☃.b();
         }

         int ☃x = this.a(☃, this.d) - 1;
         if (☃x >= 0) {
            this.f = ☃.a(this.d, ☃x);
            this.h = this.a(this.f, this.c);
            if (this.h < 2 || this.h > 21) {
               this.f = null;
               this.h = 0;
            }
         }

         if (this.f != null) {
            this.g = this.c();
         }
      }

      protected int a(cj var1, cq var2) {
         int ☃;
         for (☃ = 0; ☃ < 22; ☃++) {
            cj ☃x = ☃.a(☃, ☃);
            if (!this.a(this.a.p(☃x).c()) || this.a.p(☃x.b()).c() != afi.Z) {
               break;
            }
         }

         afh ☃x = this.a.p(☃.a(☃, ☃)).c();
         return ☃x == afi.Z ? ☃ : 0;
      }

      public int a() {
         return this.g;
      }

      public int b() {
         return this.h;
      }

      protected int c() {
         label56:
         for (this.g = 0; this.g < 21; this.g++) {
            for (int ☃ = 0; ☃ < this.h; ☃++) {
               cj ☃x = this.f.a(this.c, ☃).b(this.g);
               afh ☃xx = this.a.p(☃x).c();
               if (!this.a(☃xx)) {
                  break label56;
               }

               if (☃xx == afi.aY) {
                  this.e++;
               }

               if (☃ == 0) {
                  ☃xx = this.a.p(☃x.a(this.d)).c();
                  if (☃xx != afi.Z) {
                     break label56;
                  }
               } else if (☃ == this.h - 1) {
                  ☃xx = this.a.p(☃x.a(this.c)).c();
                  if (☃xx != afi.Z) {
                     break label56;
                  }
               }
            }
         }

         for (int ☃ = 0; ☃ < this.h; ☃++) {
            if (this.a.p(this.f.a(this.c, ☃).b(this.g)).c() != afi.Z) {
               this.g = 0;
               break;
            }
         }

         if (this.g <= 21 && this.g >= 3) {
            return this.g;
         } else {
            this.f = null;
            this.h = 0;
            this.g = 0;
            return 0;
         }
      }

      protected boolean a(afh var1) {
         return ☃.J == arm.a || ☃ == afi.ab || ☃ == afi.aY;
      }

      public boolean d() {
         return this.f != null && this.h >= 2 && this.h <= 21 && this.g >= 3 && this.g <= 21;
      }

      public void e() {
         for (int ☃ = 0; ☃ < this.h; ☃++) {
            cj ☃x = this.f.a(this.c, ☃);

            for (int ☃xx = 0; ☃xx < this.g; ☃xx++) {
               this.a.a(☃x.b(☃xx), afi.aY.Q().a(aip.a, this.b), 2);
            }
         }
      }
   }
}
