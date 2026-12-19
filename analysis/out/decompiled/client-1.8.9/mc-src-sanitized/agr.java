import java.util.Random;

public class agr extends afh {
   public static boolean N;

   public agr() {
      super(arm.p);
      this.a(yz.b);
   }

   public agr(arm var1) {
      super(snowman);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      snowman.a(snowman, this, this.a(snowman));
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      snowman.a(snowman, this, this.a(snowman));
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         this.f(snowman, snowman);
      }
   }

   private void f(adm var1, cj var2) {
      if (e(snowman, snowman.b()) && snowman.o() >= 0) {
         int snowman = 32;
         if (N || !snowman.a(snowman.a(-snowman, -snowman, -snowman), snowman.a(snowman, snowman, snowman))) {
            snowman.g(snowman);
            cj snowmanx = snowman.b();

            while (e(snowman, snowmanx) && snowmanx.o() > 0) {
               snowmanx = snowmanx.b();
            }

            if (snowmanx.o() > 0) {
               snowman.a(snowmanx.a(), this.Q());
            }
         } else if (!snowman.D) {
            uy snowmanx = new uy(snowman, snowman.n() + 0.5, snowman.o(), snowman.p() + 0.5, snowman.p(snowman));
            this.a(snowmanx);
            snowman.d(snowmanx);
         }
      }
   }

   protected void a(uy var1) {
   }

   @Override
   public int a(adm var1) {
      return 2;
   }

   public static boolean e(adm var0, cj var1) {
      afh snowman = snowman.p(snowman).c();
      arm snowmanx = snowman.J;
      return snowman == afi.ab || snowmanx == arm.a || snowmanx == arm.h || snowmanx == arm.i;
   }

   public void a_(adm var1, cj var2) {
   }
}
