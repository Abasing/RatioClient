import java.util.Random;

public class aox extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (!☃.d(☃)) {
         return false;
      } else if (☃.p(☃.a()).c() != afi.aV) {
         return false;
      } else {
         ☃.a(☃, afi.aX.Q(), 2);

         for (int ☃ = 0; ☃ < 1500; ☃++) {
            cj ☃x = ☃.a(☃.nextInt(8) - ☃.nextInt(8), -☃.nextInt(12), ☃.nextInt(8) - ☃.nextInt(8));
            if (☃.p(☃x).c().t() == arm.a) {
               int ☃xx = 0;

               for (cq ☃xxx : cq.values()) {
                  if (☃.p(☃x.a(☃xxx)).c() == afi.aX) {
                     ☃xx++;
                  }

                  if (☃xx > 1) {
                     break;
                  }
               }

               if (☃xx == 1) {
                  ☃.a(☃x, afi.aX.Q(), 2);
               }
            }
         }

         return true;
      }
   }
}
