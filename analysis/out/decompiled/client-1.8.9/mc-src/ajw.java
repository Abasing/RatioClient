import java.util.Random;

public class ajw extends ahv {
   protected ajw(arm var1) {
      super(☃);
      this.a(false);
      if (☃ == arm.i) {
         this.a(true);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!this.e(☃, ☃, ☃)) {
         this.f(☃, ☃, ☃);
      }
   }

   private void f(adm var1, cj var2, alz var3) {
      agl ☃ = a(this.J);
      ☃.a(☃, ☃.Q().a(b, ☃.b(b)), 2);
      ☃.a(☃, ☃, this.a(☃));
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (this.J == arm.i) {
         if (☃.Q().b("doFireTick")) {
            int ☃ = ☃.nextInt(3);
            if (☃ > 0) {
               cj ☃x = ☃;

               for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
                  ☃x = ☃x.a(☃.nextInt(3) - 1, 1, ☃.nextInt(3) - 1);
                  afh ☃xxx = ☃.p(☃x).c();
                  if (☃xxx.J == arm.a) {
                     if (this.f(☃, ☃x)) {
                        ☃.a(☃x, afi.ab.Q());
                        return;
                     }
                  } else if (☃xxx.J.c()) {
                     return;
                  }
               }
            } else {
               for (int ☃x = 0; ☃x < 3; ☃x++) {
                  cj ☃xxx = ☃.a(☃.nextInt(3) - 1, 0, ☃.nextInt(3) - 1);
                  if (☃.d(☃xxx.a()) && this.m(☃, ☃xxx)) {
                     ☃.a(☃xxx.a(), afi.ab.Q());
                  }
               }
            }
         }
      }
   }

   protected boolean f(adm var1, cj var2) {
      for (cq ☃ : cq.values()) {
         if (this.m(☃, ☃.a(☃))) {
            return true;
         }
      }

      return false;
   }

   private boolean m(adm var1, cj var2) {
      return ☃.p(☃).c().t().h();
   }
}
