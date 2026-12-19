public class aff extends afc {
   public aff() {
      super(arm.s, arn.G);
      this.c(3.0F);
      this.a(yz.f);
   }

   @Override
   public akw a(adm var1, int var2) {
      return new akv();
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof akv) {
            ☃.a((og)((akv)☃));
            ☃.b(na.N);
         }

         return true;
      }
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
   public int b() {
      return 3;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      super.a(☃, ☃, ☃, ☃, ☃);
      if (☃.s()) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof akv) {
            ((akv)☃).a(☃.q());
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      akw ☃ = ☃.s(☃);
      if (☃ instanceof akv) {
         ((akv)☃).m();
         ☃.c(☃, this, 1, 0);
      }
   }

   @Override
   public adf m() {
      return adf.c;
   }

   public static void f(final adm var0, final cj var1) {
      nj.a.submit(new Runnable() {
         @Override
         public void run() {
            amy ☃ = ☃.f(☃);

            for (int ☃x = ☃.o() - 1; ☃x >= 0; ☃x--) {
               final cj ☃xx = new cj(☃.n(), ☃x, ☃.p());
               if (!☃.d(☃xx)) {
                  break;
               }

               alz ☃xxx = ☃.p(☃xx);
               if (☃xxx.c() == afi.bY) {
                  ((le)☃).a(new Runnable() {
                     @Override
                     public void run() {
                        akw ☃ = ☃.s(☃);
                        if (☃ instanceof akv) {
                           ((akv)☃).m();
                           ☃.c(☃, afi.bY, 1, 0);
                        }
                     }
                  });
               }
            }
         }
      });
   }
}
