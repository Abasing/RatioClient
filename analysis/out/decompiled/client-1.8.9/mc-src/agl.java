import java.util.EnumSet;
import java.util.Random;
import java.util.Set;

public class agl extends ahv {
   int a;

   protected agl(arm var1) {
      super(☃);
   }

   private void f(adm var1, cj var2, alz var3) {
      ☃.a(☃, b(this.J).Q().a(b, ☃.b(b)), 2);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      int ☃ = ☃.b(b);
      int ☃x = 1;
      if (this.J == arm.i && !☃.t.n()) {
         ☃x = 2;
      }

      int ☃xx = this.a(☃);
      if (☃ > 0) {
         int ☃xxx = -100;
         this.a = 0;

         for (cq ☃xxxx : cq.c.a) {
            ☃xxx = this.a(☃, ☃.a(☃xxxx), ☃xxx);
         }

         int ☃xxxx = ☃xxx + ☃x;
         if (☃xxxx >= 8 || ☃xxx < 0) {
            ☃xxxx = -1;
         }

         if (this.e((adq)☃, ☃.a()) >= 0) {
            int ☃xxxxx = this.e((adq)☃, ☃.a());
            if (☃xxxxx >= 8) {
               ☃xxxx = ☃xxxxx;
            } else {
               ☃xxxx = ☃xxxxx + 8;
            }
         }

         if (this.a >= 2 && this.J == arm.h) {
            alz ☃xxxxx = ☃.p(☃.b());
            if (☃xxxxx.c().t().a()) {
               ☃xxxx = 0;
            } else if (☃xxxxx.c().t() == this.J && ☃xxxxx.b(b) == 0) {
               ☃xxxx = 0;
            }
         }

         if (this.J == arm.i && ☃ < 8 && ☃xxxx < 8 && ☃xxxx > ☃ && ☃.nextInt(4) != 0) {
            ☃xx *= 4;
         }

         if (☃xxxx == ☃) {
            this.f(☃, ☃, ☃);
         } else {
            ☃ = ☃xxxx;
            if (☃xxxx < 0) {
               ☃.g(☃);
            } else {
               ☃ = ☃.a(b, ☃xxxx);
               ☃.a(☃, ☃, 2);
               ☃.a(☃, this, ☃xx);
               ☃.c(☃, this);
            }
         }
      } else {
         this.f(☃, ☃, ☃);
      }

      alz ☃xxx = ☃.p(☃.b());
      if (this.h(☃, ☃.b(), ☃xxx)) {
         if (this.J == arm.i && ☃.p(☃.b()).c().t() == arm.h) {
            ☃.a(☃.b(), afi.b.Q());
            this.e(☃, ☃.b());
            return;
         }

         if (☃ >= 8) {
            this.a(☃, ☃.b(), ☃xxx, ☃);
         } else {
            this.a(☃, ☃.b(), ☃xxx, ☃ + 8);
         }
      } else if (☃ >= 0 && (☃ == 0 || this.g(☃, ☃.b(), ☃xxx))) {
         Set<cq> ☃xxxxx = this.f(☃, ☃);
         int ☃xxxxxx = ☃ + ☃x;
         if (☃ >= 8) {
            ☃xxxxxx = 1;
         }

         if (☃xxxxxx >= 8) {
            return;
         }

         for (cq ☃xxxxxxx : ☃xxxxx) {
            this.a(☃, ☃.a(☃xxxxxxx), ☃.p(☃.a(☃xxxxxxx)), ☃xxxxxx);
         }
      }
   }

   private void a(adm var1, cj var2, alz var3, int var4) {
      if (this.h(☃, ☃, ☃)) {
         if (☃.c() != afi.a) {
            if (this.J == arm.i) {
               this.e(☃, ☃);
            } else {
               ☃.c().b(☃, ☃, ☃, 0);
            }
         }

         ☃.a(☃, this.Q().a(b, ☃), 3);
      }
   }

   private int a(adm var1, cj var2, int var3, cq var4) {
      int ☃ = 1000;

      for (cq ☃x : cq.c.a) {
         if (☃x != ☃) {
            cj ☃xx = ☃.a(☃x);
            alz ☃xxx = ☃.p(☃xx);
            if (!this.g(☃, ☃xx, ☃xxx) && (☃xxx.c().t() != this.J || ☃xxx.b(b) > 0)) {
               if (!this.g(☃, ☃xx.b(), ☃xxx)) {
                  return ☃;
               }

               if (☃ < 4) {
                  int ☃xxxx = this.a(☃, ☃xx, ☃ + 1, ☃x.d());
                  if (☃xxxx < ☃) {
                     ☃ = ☃xxxx;
                  }
               }
            }
         }
      }

      return ☃;
   }

   private Set<cq> f(adm var1, cj var2) {
      int ☃ = 1000;
      Set<cq> ☃x = EnumSet.noneOf(cq.class);

      for (cq ☃xx : cq.c.a) {
         cj ☃xxx = ☃.a(☃xx);
         alz ☃xxxx = ☃.p(☃xxx);
         if (!this.g(☃, ☃xxx, ☃xxxx) && (☃xxxx.c().t() != this.J || ☃xxxx.b(b) > 0)) {
            int ☃xxxxx;
            if (this.g(☃, ☃xxx.b(), ☃.p(☃xxx.b()))) {
               ☃xxxxx = this.a(☃, ☃xxx, 1, ☃xx.d());
            } else {
               ☃xxxxx = 0;
            }

            if (☃xxxxx < ☃) {
               ☃x.clear();
            }

            if (☃xxxxx <= ☃) {
               ☃x.add(☃xx);
               ☃ = ☃xxxxx;
            }
         }
      }

      return ☃x;
   }

   private boolean g(adm var1, cj var2, alz var3) {
      afh ☃ = ☃.p(☃).c();
      if (☃ instanceof agh || ☃ == afi.an || ☃ == afi.au || ☃ == afi.aM) {
         return true;
      } else {
         return ☃.J == arm.E ? true : ☃.J.c();
      }
   }

   protected int a(adm var1, cj var2, int var3) {
      int ☃ = this.e((adq)☃, ☃);
      if (☃ < 0) {
         return ☃;
      } else {
         if (☃ == 0) {
            this.a++;
         }

         if (☃ >= 8) {
            ☃ = 0;
         }

         return ☃ >= 0 && ☃ >= ☃ ? ☃ : ☃;
      }
   }

   private boolean h(adm var1, cj var2, alz var3) {
      arm ☃ = ☃.c().t();
      return ☃ != this.J && ☃ != arm.i && !this.g(☃, ☃, ☃);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!this.e(☃, ☃, ☃)) {
         ☃.a(☃, this, this.a(☃));
      }
   }
}
