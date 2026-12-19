import java.util.Random;

public class ajw extends ahv {
   protected ajw(arm var1) {
      super(snowman);
      this.a(false);
      if (snowman == arm.i) {
         this.a(true);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(snowman, snowman, snowman)) {
         this.f(snowman, snowman, snowman);
      }
   }

   private void f(adm var1, cj var2, alz var3) {
      agl snowman = a(this.J);
      snowman.a(snowman, snowman.Q().a(b, snowman.b(b)), 2);
      snowman.a(snowman, snowman, this.a(snowman));
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (this.J == arm.i) {
         if (snowman.Q().b("doFireTick")) {
            int snowman = snowman.nextInt(3);
            if (snowman > 0) {
               cj snowmanx = snowman;

               for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
                  snowmanx = snowmanx.a(snowman.nextInt(3) - 1, 1, snowman.nextInt(3) - 1);
                  afh snowmanxxx = snowman.p(snowmanx).c();
                  if (snowmanxxx.J == arm.a) {
                     if (this.f(snowman, snowmanx)) {
                        snowman.a(snowmanx, afi.ab.Q());
                        return;
                     }
                  } else if (snowmanxxx.J.c()) {
                     return;
                  }
               }
            } else {
               for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
                  cj snowmanxxx = snowman.a(snowman.nextInt(3) - 1, 0, snowman.nextInt(3) - 1);
                  if (snowman.d(snowmanxxx.a()) && this.m(snowman, snowmanxxx)) {
                     snowman.a(snowmanxxx.a(), afi.ab.Q());
                  }
               }
            }
         }
      }
   }

   protected boolean f(adm var1, cj var2) {
      for (cq snowman : cq.values()) {
         if (this.m(snowman, snowman.a(snowman))) {
            return true;
         }
      }

      return false;
   }

   private boolean m(adm var1, cj var2) {
      return snowman.p(snowman).c().t().h();
   }
}
