import java.util.EnumSet;
import java.util.Random;
import java.util.Set;

public class agl extends ahv {
   int a;

   protected agl(arm var1) {
      super(snowman);
   }

   private void f(adm var1, cj var2, alz var3) {
      snowman.a(snowman, b(this.J).Q().a(b, snowman.b(b)), 2);
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      int snowman = snowman.b(b);
      int snowmanx = 1;
      if (this.J == arm.i && !snowman.t.n()) {
         snowmanx = 2;
      }

      int snowmanxx = this.a(snowman);
      if (snowman > 0) {
         int snowmanxxx = -100;
         this.a = 0;

         for (cq snowmanxxxx : cq.c.a) {
            snowmanxxx = this.a(snowman, snowman.a(snowmanxxxx), snowmanxxx);
         }

         int snowmanxxxx = snowmanxxx + snowmanx;
         if (snowmanxxxx >= 8 || snowmanxxx < 0) {
            snowmanxxxx = -1;
         }

         if (this.e((adq)snowman, snowman.a()) >= 0) {
            int snowmanxxxxx = this.e((adq)snowman, snowman.a());
            if (snowmanxxxxx >= 8) {
               snowmanxxxx = snowmanxxxxx;
            } else {
               snowmanxxxx = snowmanxxxxx + 8;
            }
         }

         if (this.a >= 2 && this.J == arm.h) {
            alz snowmanxxxxx = snowman.p(snowman.b());
            if (snowmanxxxxx.c().t().a()) {
               snowmanxxxx = 0;
            } else if (snowmanxxxxx.c().t() == this.J && snowmanxxxxx.b(b) == 0) {
               snowmanxxxx = 0;
            }
         }

         if (this.J == arm.i && snowman < 8 && snowmanxxxx < 8 && snowmanxxxx > snowman && snowman.nextInt(4) != 0) {
            snowmanxx *= 4;
         }

         if (snowmanxxxx == snowman) {
            this.f(snowman, snowman, snowman);
         } else {
            snowman = snowmanxxxx;
            if (snowmanxxxx < 0) {
               snowman.g(snowman);
            } else {
               snowman = snowman.a(b, snowmanxxxx);
               snowman.a(snowman, snowman, 2);
               snowman.a(snowman, this, snowmanxx);
               snowman.c(snowman, this);
            }
         }
      } else {
         this.f(snowman, snowman, snowman);
      }

      alz snowmanxxx = snowman.p(snowman.b());
      if (this.h(snowman, snowman.b(), snowmanxxx)) {
         if (this.J == arm.i && snowman.p(snowman.b()).c().t() == arm.h) {
            snowman.a(snowman.b(), afi.b.Q());
            this.e(snowman, snowman.b());
            return;
         }

         if (snowman >= 8) {
            this.a(snowman, snowman.b(), snowmanxxx, snowman);
         } else {
            this.a(snowman, snowman.b(), snowmanxxx, snowman + 8);
         }
      } else if (snowman >= 0 && (snowman == 0 || this.g(snowman, snowman.b(), snowmanxxx))) {
         Set<cq> snowmanxxxxx = this.f(snowman, snowman);
         int snowmanxxxxxx = snowman + snowmanx;
         if (snowman >= 8) {
            snowmanxxxxxx = 1;
         }

         if (snowmanxxxxxx >= 8) {
            return;
         }

         for (cq snowmanxxxxxxx : snowmanxxxxx) {
            this.a(snowman, snowman.a(snowmanxxxxxxx), snowman.p(snowman.a(snowmanxxxxxxx)), snowmanxxxxxx);
         }
      }
   }

   private void a(adm var1, cj var2, alz var3, int var4) {
      if (this.h(snowman, snowman, snowman)) {
         if (snowman.c() != afi.a) {
            if (this.J == arm.i) {
               this.e(snowman, snowman);
            } else {
               snowman.c().b(snowman, snowman, snowman, 0);
            }
         }

         snowman.a(snowman, this.Q().a(b, snowman), 3);
      }
   }

   private int a(adm var1, cj var2, int var3, cq var4) {
      int snowman = 1000;

      for (cq snowmanx : cq.c.a) {
         if (snowmanx != snowman) {
            cj snowmanxx = snowman.a(snowmanx);
            alz snowmanxxx = snowman.p(snowmanxx);
            if (!this.g(snowman, snowmanxx, snowmanxxx) && (snowmanxxx.c().t() != this.J || snowmanxxx.b(b) > 0)) {
               if (!this.g(snowman, snowmanxx.b(), snowmanxxx)) {
                  return snowman;
               }

               if (snowman < 4) {
                  int snowmanxxxx = this.a(snowman, snowmanxx, snowman + 1, snowmanx.d());
                  if (snowmanxxxx < snowman) {
                     snowman = snowmanxxxx;
                  }
               }
            }
         }
      }

      return snowman;
   }

   private Set<cq> f(adm var1, cj var2) {
      int snowman = 1000;
      Set<cq> snowmanx = EnumSet.noneOf(cq.class);

      for (cq snowmanxx : cq.c.a) {
         cj snowmanxxx = snowman.a(snowmanxx);
         alz snowmanxxxx = snowman.p(snowmanxxx);
         if (!this.g(snowman, snowmanxxx, snowmanxxxx) && (snowmanxxxx.c().t() != this.J || snowmanxxxx.b(b) > 0)) {
            int snowmanxxxxx;
            if (this.g(snowman, snowmanxxx.b(), snowman.p(snowmanxxx.b()))) {
               snowmanxxxxx = this.a(snowman, snowmanxxx, 1, snowmanxx.d());
            } else {
               snowmanxxxxx = 0;
            }

            if (snowmanxxxxx < snowman) {
               snowmanx.clear();
            }

            if (snowmanxxxxx <= snowman) {
               snowmanx.add(snowmanxx);
               snowman = snowmanxxxxx;
            }
         }
      }

      return snowmanx;
   }

   private boolean g(adm var1, cj var2, alz var3) {
      afh snowman = snowman.p(snowman).c();
      if (snowman instanceof agh || snowman == afi.an || snowman == afi.au || snowman == afi.aM) {
         return true;
      } else {
         return snowman.J == arm.E ? true : snowman.J.c();
      }
   }

   protected int a(adm var1, cj var2, int var3) {
      int snowman = this.e((adq)snowman, snowman);
      if (snowman < 0) {
         return snowman;
      } else {
         if (snowman == 0) {
            this.a++;
         }

         if (snowman >= 8) {
            snowman = 0;
         }

         return snowman >= 0 && snowman >= snowman ? snowman : snowman;
      }
   }

   private boolean h(adm var1, cj var2, alz var3) {
      arm snowman = snowman.c().t();
      return snowman != this.J && snowman != arm.i && !this.g(snowman, snowman, snowman);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (!this.e(snowman, snowman, snowman)) {
         snowman.a(snowman, this, this.a(snowman));
      }
   }
}
