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
      cl ☃ = new cl(☃, ☃);
      alc ☃x = ☃.h();
      if (☃x != null) {
         int ☃xx = ☃x.m();
         if (☃xx < 0) {
            ☃.b(1001, ☃, 0);
         } else {
            zx ☃xxx = ☃x.a(☃xx);
            if (☃xxx != null) {
               cq ☃xxxx = ☃.p(☃).b(a);
               cj ☃xxxxx = ☃.a(☃xxxx);
               og ☃xxxxxx = alj.b(☃, ☃xxxxx.n(), ☃xxxxx.o(), ☃xxxxx.p());
               zx ☃xxxxxxx;
               if (☃xxxxxx == null) {
                  ☃xxxxxxx = this.P.a(☃, ☃xxx);
                  if (☃xxxxxxx != null && ☃xxxxxxx.b <= 0) {
                     ☃xxxxxxx = null;
                  }
               } else {
                  ☃xxxxxxx = alj.a(☃xxxxxx, ☃xxx.k().a(1), ☃xxxx.d());
                  if (☃xxxxxxx == null) {
                     ☃xxxxxxx = ☃xxx.k();
                     if (--☃xxxxxxx.b <= 0) {
                        ☃xxxxxxx = null;
                     }
                  } else {
                     ☃xxxxxxx = ☃xxx.k();
                  }
               }

               ☃x.a(☃xx, ☃xxxxxxx);
            }
         }
      }
   }
}
