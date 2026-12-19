import java.util.Random;

public class apm extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int ☃ = 0; ☃ < 20; ☃++) {
         cj ☃x = ☃.a(☃.nextInt(4) - ☃.nextInt(4), 0, ☃.nextInt(4) - ☃.nextInt(4));
         if (☃.d(☃x)) {
            cj ☃xx = ☃x.b();
            if (☃.p(☃xx.e()).c().t() == arm.h || ☃.p(☃xx.f()).c().t() == arm.h || ☃.p(☃xx.c()).c().t() == arm.h || ☃.p(☃xx.d()).c().t() == arm.h) {
               int ☃xxx = 2 + ☃.nextInt(☃.nextInt(3) + 1);

               for (int ☃xxxx = 0; ☃xxxx < ☃xxx; ☃xxxx++) {
                  if (afi.aM.e(☃, ☃x)) {
                     ☃.a(☃x.b(☃xxxx), afi.aM.Q(), 2);
                  }
               }
            }
         }
      }

      return true;
   }
}
