import java.util.Random;

public class apa extends aot {
   private afh a = afi.cB;
   private int b;

   public apa(int var1) {
      this.b = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (☃.d(☃) && ☃.o() > 2) {
         ☃ = ☃.b();
      }

      if (☃.p(☃).c() != afi.aJ) {
         return false;
      } else {
         int ☃ = ☃.nextInt(this.b - 2) + 2;
         int ☃x = 1;

         for (int ☃xx = ☃.n() - ☃; ☃xx <= ☃.n() + ☃; ☃xx++) {
            for (int ☃xxx = ☃.p() - ☃; ☃xxx <= ☃.p() + ☃; ☃xxx++) {
               int ☃xxxx = ☃xx - ☃.n();
               int ☃xxxxx = ☃xxx - ☃.p();
               if (☃xxxx * ☃xxxx + ☃xxxxx * ☃xxxxx <= ☃ * ☃) {
                  for (int ☃xxxxxx = ☃.o() - ☃x; ☃xxxxxx <= ☃.o() + ☃x; ☃xxxxxx++) {
                     cj ☃xxxxxxx = new cj(☃xx, ☃xxxxxx, ☃xxx);
                     afh ☃xxxxxxxx = ☃.p(☃xxxxxxx).c();
                     if (☃xxxxxxxx == afi.d || ☃xxxxxxxx == afi.aJ || ☃xxxxxxxx == afi.aI) {
                        ☃.a(☃xxxxxxx, this.a.Q(), 2);
                     }
                  }
               }
            }
         }

         return true;
      }
   }
}
