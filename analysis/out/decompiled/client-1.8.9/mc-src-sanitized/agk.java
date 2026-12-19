public class agk extends agg {
   private final cr P = new cn();

   @Override
   protected cr a(zx var1) {
      return this.P;
   }

   @Override
   public akw a(adm var1, int var2) {
      return new ald();
   }

   @Override
   protected void f(adm var1, cj var2) {
      cl snowman = new cl(snowman, snowman);
      alc snowmanx = snowman.h();
      if (snowmanx != null) {
         int snowmanxx = snowmanx.m();
         if (snowmanxx < 0) {
            snowman.b(1001, snowman, 0);
         } else {
            zx snowmanxxx = snowmanx.a(snowmanxx);
            if (snowmanxxx != null) {
               cq snowmanxxxx = snowman.p(snowman).b(a);
               cj snowmanxxxxx = snowman.a(snowmanxxxx);
               og snowmanxxxxxx = alj.b(snowman, snowmanxxxxx.n(), snowmanxxxxx.o(), snowmanxxxxx.p());
               zx snowmanxxxxxxx;
               if (snowmanxxxxxx == null) {
                  snowmanxxxxxxx = this.P.a(snowman, snowmanxxx);
                  if (snowmanxxxxxxx != null && snowmanxxxxxxx.b <= 0) {
                     snowmanxxxxxxx = null;
                  }
               } else {
                  snowmanxxxxxxx = alj.a(snowmanxxxxxx, snowmanxxx.k().a(1), snowmanxxxx.d());
                  if (snowmanxxxxxxx == null) {
                     snowmanxxxxxxx = snowmanxxx.k();
                     if (--snowmanxxxxxxx.b <= 0) {
                        snowmanxxxxxxx = null;
                     }
                  } else {
                     snowmanxxxxxxx = snowmanxxx.k();
                  }
               }

               snowmanx.a(snowmanxx, snowmanxxxxxxx);
            }
         }
      }
   }
}
