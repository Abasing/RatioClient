import java.util.Random;

public abstract class ahv extends afh {
   public static final amn b = amn.a("level", 0, 15);

   protected ahv(arm var1) {
      super(snowman);
      this.j(this.M.b().a(b, 0));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.a(true);
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return this.J != arm.i;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return this.J == arm.h ? aea.c(snowman, snowman) : 16777215;
   }

   public static float b(int var0) {
      if (snowman >= 8) {
         snowman = 0;
      }

      return (snowman + 1) / 9.0F;
   }

   protected int e(adq var1, cj var2) {
      return snowman.p(snowman).c().t() == this.J ? snowman.p(snowman).b(b) : -1;
   }

   protected int f(adq var1, cj var2) {
      int snowman = this.e(snowman, snowman);
      return snowman >= 8 ? 0 : snowman;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean a(alz var1, boolean var2) {
      return snowman && snowman.b(b) == 0;
   }

   @Override
   public boolean b(adq var1, cj var2, cq var3) {
      arm snowman = snowman.p(snowman).c().t();
      if (snowman == this.J) {
         return false;
      } else if (snowman == cq.b) {
         return true;
      } else {
         return snowman == arm.w ? false : super.b(snowman, snowman, snowman);
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      if (snowman.p(snowman).c().t() == this.J) {
         return false;
      } else {
         return snowman == cq.b ? true : super.a(snowman, snowman, snowman);
      }
   }

   public boolean g(adq var1, cj var2) {
      for (int snowman = -1; snowman <= 1; snowman++) {
         for (int snowmanx = -1; snowmanx <= 1; snowmanx++) {
            alz snowmanxx = snowman.p(snowman.a(snowman, 0, snowmanx));
            afh snowmanxxx = snowmanxx.c();
            arm snowmanxxxx = snowmanxxx.t();
            if (snowmanxxxx != this.J && !snowmanxxx.o()) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public int b() {
      return 1;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   protected aui h(adq var1, cj var2) {
      aui snowman = new aui(0.0, 0.0, 0.0);
      int snowmanx = this.f(snowman, snowman);

      for (cq snowmanxx : cq.c.a) {
         cj snowmanxxx = snowman.a(snowmanxx);
         int snowmanxxxx = this.f(snowman, snowmanxxx);
         if (snowmanxxxx < 0) {
            if (!snowman.p(snowmanxxx).c().t().c()) {
               snowmanxxxx = this.f(snowman, snowmanxxx.b());
               if (snowmanxxxx >= 0) {
                  int snowmanxxxxx = snowmanxxxx - (snowmanx - 8);
                  snowman = snowman.b((snowmanxxx.n() - snowman.n()) * snowmanxxxxx, (snowmanxxx.o() - snowman.o()) * snowmanxxxxx, (snowmanxxx.p() - snowman.p()) * snowmanxxxxx);
               }
            }
         } else if (snowmanxxxx >= 0) {
            int snowmanxxxxx = snowmanxxxx - snowmanx;
            snowman = snowman.b((snowmanxxx.n() - snowman.n()) * snowmanxxxxx, (snowmanxxx.o() - snowman.o()) * snowmanxxxxx, (snowmanxxx.p() - snowman.p()) * snowmanxxxxx);
         }
      }

      if (snowman.p(snowman).b(b) >= 8) {
         for (cq snowmanxxx : cq.c.a) {
            cj snowmanxxxx = snowman.a(snowmanxxx);
            if (this.b(snowman, snowmanxxxx, snowmanxxx) || this.b(snowman, snowmanxxxx.a(), snowmanxxx)) {
               snowman = snowman.a().b(0.0, -6.0, 0.0);
               break;
            }
         }
      }

      return snowman.a();
   }

   @Override
   public aui a(adm var1, cj var2, pk var3, aui var4) {
      return snowman.e(this.h(snowman, snowman));
   }

   @Override
   public int a(adm var1) {
      if (this.J == arm.h) {
         return 5;
      } else if (this.J == arm.i) {
         return snowman.t.o() ? 10 : 30;
      } else {
         return 0;
      }
   }

   @Override
   public int c(adq var1, cj var2) {
      int snowman = snowman.b(snowman, 0);
      int snowmanx = snowman.b(snowman.a(), 0);
      int snowmanxx = snowman & 0xFF;
      int snowmanxxx = snowmanx & 0xFF;
      int snowmanxxxx = snowman >> 16 & 0xFF;
      int snowmanxxxxx = snowmanx >> 16 & 0xFF;
      return (snowmanxx > snowmanxxx ? snowmanxx : snowmanxxx) | (snowmanxxxx > snowmanxxxxx ? snowmanxxxx : snowmanxxxxx) << 16;
   }

   @Override
   public adf m() {
      return this.J == arm.h ? adf.d : adf.a;
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      double snowman = snowman.n();
      double snowmanx = snowman.o();
      double snowmanxx = snowman.p();
      if (this.J == arm.h) {
         int snowmanxxx = snowman.b(b);
         if (snowmanxxx > 0 && snowmanxxx < 8) {
            if (snowman.nextInt(64) == 0) {
               snowman.a(snowman + 0.5, snowmanx + 0.5, snowmanxx + 0.5, "liquid.water", snowman.nextFloat() * 0.25F + 0.75F, snowman.nextFloat() * 1.0F + 0.5F, false);
            }
         } else if (snowman.nextInt(10) == 0) {
            snowman.a(cy.h, snowman + snowman.nextFloat(), snowmanx + snowman.nextFloat(), snowmanxx + snowman.nextFloat(), 0.0, 0.0, 0.0);
         }
      }

      if (this.J == arm.i && snowman.p(snowman.a()).c().t() == arm.a && !snowman.p(snowman.a()).c().c()) {
         if (snowman.nextInt(100) == 0) {
            double snowmanxxx = snowman + snowman.nextFloat();
            double snowmanxxxx = snowmanx + this.F;
            double snowmanxxxxx = snowmanxx + snowman.nextFloat();
            snowman.a(cy.B, snowmanxxx, snowmanxxxx, snowmanxxxxx, 0.0, 0.0, 0.0);
            snowman.a(snowmanxxx, snowmanxxxx, snowmanxxxxx, "liquid.lavapop", 0.2F + snowman.nextFloat() * 0.2F, 0.9F + snowman.nextFloat() * 0.15F, false);
         }

         if (snowman.nextInt(200) == 0) {
            snowman.a(snowman, snowmanx, snowmanxx, "liquid.lava", 0.2F + snowman.nextFloat() * 0.2F, 0.9F + snowman.nextFloat() * 0.15F, false);
         }
      }

      if (snowman.nextInt(10) == 0 && adm.a(snowman, snowman.b())) {
         arm snowmanxxx = snowman.p(snowman.c(2)).c().t();
         if (!snowmanxxx.c() && !snowmanxxx.d()) {
            double snowmanxxxx = snowman + snowman.nextFloat();
            double snowmanxxxxx = snowmanx - 1.05;
            double snowmanxxxxxx = snowmanxx + snowman.nextFloat();
            if (this.J == arm.h) {
               snowman.a(cy.s, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, 0.0, 0.0, 0.0);
            } else {
               snowman.a(cy.t, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, 0.0, 0.0, 0.0);
            }
         }
      }
   }

   public static double a(adq var0, cj var1, arm var2) {
      aui snowman = a(snowman).h(snowman, snowman);
      return snowman.a == 0.0 && snowman.c == 0.0 ? -1000.0 : ns.b(snowman.c, snowman.a) - (Math.PI / 2);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(snowman, snowman, snowman);
   }

   public boolean e(adm var1, cj var2, alz var3) {
      if (this.J == arm.i) {
         boolean snowman = false;

         for (cq snowmanx : cq.values()) {
            if (snowmanx != cq.a && snowman.p(snowman.a(snowmanx)).c().t() == arm.h) {
               snowman = true;
               break;
            }
         }

         if (snowman) {
            Integer snowmanxx = snowman.b(b);
            if (snowmanxx == 0) {
               snowman.a(snowman, afi.Z.Q());
               this.e(snowman, snowman);
               return true;
            }

            if (snowmanxx <= 4) {
               snowman.a(snowman, afi.e.Q());
               this.e(snowman, snowman);
               return true;
            }
         }
      }

      return false;
   }

   protected void e(adm var1, cj var2) {
      double snowman = snowman.n();
      double snowmanx = snowman.o();
      double snowmanxx = snowman.p();
      snowman.a(snowman + 0.5, snowmanx + 0.5, snowmanxx + 0.5, "random.fizz", 0.5F, 2.6F + (snowman.s.nextFloat() - snowman.s.nextFloat()) * 0.8F);

      for (int snowmanxxx = 0; snowmanxxx < 8; snowmanxxx++) {
         snowman.a(cy.m, snowman + Math.random(), snowmanx + 1.2, snowmanxx + Math.random(), 0.0, 0.0, 0.0);
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(b);
   }

   @Override
   protected ama e() {
      return new ama(this, b);
   }

   public static agl a(arm var0) {
      if (snowman == arm.h) {
         return afi.i;
      } else if (snowman == arm.i) {
         return afi.k;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }

   public static ajw b(arm var0) {
      if (snowman == arm.h) {
         return afi.j;
      } else if (snowman == arm.i) {
         return afi.l;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }
}
