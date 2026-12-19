import java.util.List;
import java.util.Random;

public class aol extends aot {
   private final List<ob> a;
   private final int b;

   public aol(List<ob> var1, int var2) {
      this.a = ☃;
      this.b = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      afh ☃;
      while (((☃ = ☃.p(☃).c()).t() == arm.a || ☃.t() == arm.j) && ☃.o() > 1) {
         ☃ = ☃.b();
      }

      if (☃.o() < 1) {
         return false;
      } else {
         ☃ = ☃.a();

         for (int ☃x = 0; ☃x < 4; ☃x++) {
            cj ☃xx = ☃.a(☃.nextInt(4) - ☃.nextInt(4), ☃.nextInt(3) - ☃.nextInt(3), ☃.nextInt(4) - ☃.nextInt(4));
            if (☃.d(☃xx) && adm.a(☃, ☃xx.b())) {
               ☃.a(☃xx, afi.ae.Q(), 2);
               akw ☃xxx = ☃.s(☃xx);
               if (☃xxx instanceof aky) {
                  ob.a(☃, this.a, (aky)☃xxx, this.b);
               }

               cj ☃xxxx = ☃xx.f();
               cj ☃xxxxx = ☃xx.e();
               cj ☃xxxxxx = ☃xx.c();
               cj ☃xxxxxxx = ☃xx.d();
               if (☃.d(☃xxxxx) && adm.a(☃, ☃xxxxx.b())) {
                  ☃.a(☃xxxxx, afi.aa.Q(), 2);
               }

               if (☃.d(☃xxxx) && adm.a(☃, ☃xxxx.b())) {
                  ☃.a(☃xxxx, afi.aa.Q(), 2);
               }

               if (☃.d(☃xxxxxx) && adm.a(☃, ☃xxxxxx.b())) {
                  ☃.a(☃xxxxxx, afi.aa.Q(), 2);
               }

               if (☃.d(☃xxxxxxx) && adm.a(☃, ☃xxxxxxx.b())) {
                  ☃.a(☃xxxxxxx, afi.aa.Q(), 2);
               }

               return true;
            }
         }

         return false;
      }
   }
}
