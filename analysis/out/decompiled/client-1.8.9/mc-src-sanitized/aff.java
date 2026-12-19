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
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof akv) {
            snowman.a((og)((akv)snowman));
            snowman.b(na.N);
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
      super.a(snowman, snowman, snowman, snowman, snowman);
      if (snowman.s()) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof akv) {
            ((akv)snowman).a(snowman.q());
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      akw snowman = snowman.s(snowman);
      if (snowman instanceof akv) {
         ((akv)snowman).m();
         snowman.c(snowman, this, 1, 0);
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
            amy snowman = snowman.f(snowman);

            for (int snowmanx = snowman.o() - 1; snowmanx >= 0; snowmanx--) {
               final cj snowmanxx = new cj(snowman.n(), snowmanx, snowman.p());
               if (!snowman.d(snowmanxx)) {
                  break;
               }

               alz snowmanxxx = snowman.p(snowmanxx);
               if (snowmanxxx.c() == afi.bY) {
                  ((le)snowman).a(new Runnable() {
                     @Override
                     public void run() {
                        akw snowman = snowman.s(snowman);
                        if (snowman instanceof akv) {
                           ((akv)snowman).m();
                           snowman.c(snowman, afi.bY, 1, 0);
                        }
                     }
                  });
               }
            }
         }
      });
   }
}
