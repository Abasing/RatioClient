import java.util.Random;

public class aon extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int ☃ = 0; ☃ < 10; ☃++) {
         cj ☃x = ☃.a(☃.nextInt(8) - ☃.nextInt(8), ☃.nextInt(4) - ☃.nextInt(4), ☃.nextInt(8) - ☃.nextInt(8));
         if (☃.d(☃x)) {
            int ☃xx = 1 + ☃.nextInt(☃.nextInt(3) + 1);

            for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
               if (afi.aK.e(☃, ☃x)) {
                  ☃.a(☃x.b(☃xxx), afi.aK.Q(), 2);
               }
            }
         }
      }

      return true;
   }
}
