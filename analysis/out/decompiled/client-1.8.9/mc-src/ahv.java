import java.util.Random;

public abstract class ahv extends afh {
   public static final amn b = amn.a("level", 0, 15);

   protected ahv(arm var1) {
      super(☃);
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
      return this.J == arm.h ? aea.c(☃, ☃) : 16777215;
   }

   public static float b(int var0) {
      if (☃ >= 8) {
         ☃ = 0;
      }

      return (☃ + 1) / 9.0F;
   }

   protected int e(adq var1, cj var2) {
      return ☃.p(☃).c().t() == this.J ? ☃.p(☃).b(b) : -1;
   }

   protected int f(adq var1, cj var2) {
      int ☃ = this.e(☃, ☃);
      return ☃ >= 8 ? 0 : ☃;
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
      return ☃ && ☃.b(b) == 0;
   }

   @Override
   public boolean b(adq var1, cj var2, cq var3) {
      arm ☃ = ☃.p(☃).c().t();
      if (☃ == this.J) {
         return false;
      } else if (☃ == cq.b) {
         return true;
      } else {
         return ☃ == arm.w ? false : super.b(☃, ☃, ☃);
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      if (☃.p(☃).c().t() == this.J) {
         return false;
      } else {
         return ☃ == cq.b ? true : super.a(☃, ☃, ☃);
      }
   }

   public boolean g(adq var1, cj var2) {
      for (int ☃ = -1; ☃ <= 1; ☃++) {
         for (int ☃x = -1; ☃x <= 1; ☃x++) {
            alz ☃xx = ☃.p(☃.a(☃, 0, ☃x));
            afh ☃xxx = ☃xx.c();
            arm ☃xxxx = ☃xxx.t();
            if (☃xxxx != this.J && !☃xxx.o()) {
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
      aui ☃ = new aui(0.0, 0.0, 0.0);
      int ☃x = this.f(☃, ☃);

      for (cq ☃xx : cq.c.a) {
         cj ☃xxx = ☃.a(☃xx);
         int ☃xxxx = this.f(☃, ☃xxx);
         if (☃xxxx < 0) {
            if (!☃.p(☃xxx).c().t().c()) {
               ☃xxxx = this.f(☃, ☃xxx.b());
               if (☃xxxx >= 0) {
                  int ☃xxxxx = ☃xxxx - (☃x - 8);
                  ☃ = ☃.b((☃xxx.n() - ☃.n()) * ☃xxxxx, (☃xxx.o() - ☃.o()) * ☃xxxxx, (☃xxx.p() - ☃.p()) * ☃xxxxx);
               }
            }
         } else if (☃xxxx >= 0) {
            int ☃xxxxx = ☃xxxx - ☃x;
            ☃ = ☃.b((☃xxx.n() - ☃.n()) * ☃xxxxx, (☃xxx.o() - ☃.o()) * ☃xxxxx, (☃xxx.p() - ☃.p()) * ☃xxxxx);
         }
      }

      if (☃.p(☃).b(b) >= 8) {
         for (cq ☃xxx : cq.c.a) {
            cj ☃xxxx = ☃.a(☃xxx);
            if (this.b(☃, ☃xxxx, ☃xxx) || this.b(☃, ☃xxxx.a(), ☃xxx)) {
               ☃ = ☃.a().b(0.0, -6.0, 0.0);
               break;
            }
         }
      }

      return ☃.a();
   }

   @Override
   public aui a(adm var1, cj var2, pk var3, aui var4) {
      return ☃.e(this.h(☃, ☃));
   }

   @Override
   public int a(adm var1) {
      if (this.J == arm.h) {
         return 5;
      } else if (this.J == arm.i) {
         return ☃.t.o() ? 10 : 30;
      } else {
         return 0;
      }
   }

   @Override
   public int c(adq var1, cj var2) {
      int ☃ = ☃.b(☃, 0);
      int ☃x = ☃.b(☃.a(), 0);
      int ☃xx = ☃ & 0xFF;
      int ☃xxx = ☃x & 0xFF;
      int ☃xxxx = ☃ >> 16 & 0xFF;
      int ☃xxxxx = ☃x >> 16 & 0xFF;
      return (☃xx > ☃xxx ? ☃xx : ☃xxx) | (☃xxxx > ☃xxxxx ? ☃xxxx : ☃xxxxx) << 16;
   }

   @Override
   public adf m() {
      return this.J == arm.h ? adf.d : adf.a;
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      double ☃ = ☃.n();
      double ☃x = ☃.o();
      double ☃xx = ☃.p();
      if (this.J == arm.h) {
         int ☃xxx = ☃.b(b);
         if (☃xxx > 0 && ☃xxx < 8) {
            if (☃.nextInt(64) == 0) {
               ☃.a(☃ + 0.5, ☃x + 0.5, ☃xx + 0.5, "liquid.water", ☃.nextFloat() * 0.25F + 0.75F, ☃.nextFloat() * 1.0F + 0.5F, false);
            }
         } else if (☃.nextInt(10) == 0) {
            ☃.a(cy.h, ☃ + ☃.nextFloat(), ☃x + ☃.nextFloat(), ☃xx + ☃.nextFloat(), 0.0, 0.0, 0.0);
         }
      }

      if (this.J == arm.i && ☃.p(☃.a()).c().t() == arm.a && !☃.p(☃.a()).c().c()) {
         if (☃.nextInt(100) == 0) {
            double ☃xxx = ☃ + ☃.nextFloat();
            double ☃xxxx = ☃x + this.F;
            double ☃xxxxx = ☃xx + ☃.nextFloat();
            ☃.a(cy.B, ☃xxx, ☃xxxx, ☃xxxxx, 0.0, 0.0, 0.0);
            ☃.a(☃xxx, ☃xxxx, ☃xxxxx, "liquid.lavapop", 0.2F + ☃.nextFloat() * 0.2F, 0.9F + ☃.nextFloat() * 0.15F, false);
         }

         if (☃.nextInt(200) == 0) {
            ☃.a(☃, ☃x, ☃xx, "liquid.lava", 0.2F + ☃.nextFloat() * 0.2F, 0.9F + ☃.nextFloat() * 0.15F, false);
         }
      }

      if (☃.nextInt(10) == 0 && adm.a(☃, ☃.b())) {
         arm ☃xxx = ☃.p(☃.c(2)).c().t();
         if (!☃xxx.c() && !☃xxx.d()) {
            double ☃xxxx = ☃ + ☃.nextFloat();
            double ☃xxxxx = ☃x - 1.05;
            double ☃xxxxxx = ☃xx + ☃.nextFloat();
            if (this.J == arm.h) {
               ☃.a(cy.s, ☃xxxx, ☃xxxxx, ☃xxxxxx, 0.0, 0.0, 0.0);
            } else {
               ☃.a(cy.t, ☃xxxx, ☃xxxxx, ☃xxxxxx, 0.0, 0.0, 0.0);
            }
         }
      }
   }

   public static double a(adq var0, cj var1, arm var2) {
      aui ☃ = a(☃).h(☃, ☃);
      return ☃.a == 0.0 && ☃.c == 0.0 ? -1000.0 : ns.b(☃.c, ☃.a) - (Math.PI / 2);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(☃, ☃, ☃);
   }

   public boolean e(adm var1, cj var2, alz var3) {
      if (this.J == arm.i) {
         boolean ☃ = false;

         for (cq ☃x : cq.values()) {
            if (☃x != cq.a && ☃.p(☃.a(☃x)).c().t() == arm.h) {
               ☃ = true;
               break;
            }
         }

         if (☃) {
            Integer ☃xx = ☃.b(b);
            if (☃xx == 0) {
               ☃.a(☃, afi.Z.Q());
               this.e(☃, ☃);
               return true;
            }

            if (☃xx <= 4) {
               ☃.a(☃, afi.e.Q());
               this.e(☃, ☃);
               return true;
            }
         }
      }

      return false;
   }

   protected void e(adm var1, cj var2) {
      double ☃ = ☃.n();
      double ☃x = ☃.o();
      double ☃xx = ☃.p();
      ☃.a(☃ + 0.5, ☃x + 0.5, ☃xx + 0.5, "random.fizz", 0.5F, 2.6F + (☃.s.nextFloat() - ☃.s.nextFloat()) * 0.8F);

      for (int ☃xxx = 0; ☃xxx < 8; ☃xxx++) {
         ☃.a(cy.m, ☃ + Math.random(), ☃x + 1.2, ☃xx + Math.random(), 0.0, 0.0, 0.0);
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(b);
   }

   @Override
   protected ama e() {
      return new ama(this, b);
   }

   public static agl a(arm var0) {
      if (☃ == arm.h) {
         return afi.i;
      } else if (☃ == arm.i) {
         return afi.k;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }

   public static ajw b(arm var0) {
      if (☃ == arm.h) {
         return afi.j;
      } else if (☃ == arm.i) {
         return afi.l;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }
}
