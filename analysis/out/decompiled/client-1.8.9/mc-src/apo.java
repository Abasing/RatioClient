import java.util.Random;

public class apo extends aot {
   private afh a;
   private int b;

   public apo(afh var1, int var2) {
      this.a = ☃;
      this.b = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (☃.p(☃).c().t() != arm.h) {
         return false;
      } else {
         int ☃ = ☃.nextInt(this.b - 2) + 2;
         int ☃x = 2;

         for (int ☃xx = ☃.n() - ☃; ☃xx <= ☃.n() + ☃; ☃xx++) {
            for (int ☃xxx = ☃.p() - ☃; ☃xxx <= ☃.p() + ☃; ☃xxx++) {
               int ☃xxxx = ☃xx - ☃.n();
               int ☃xxxxx = ☃xxx - ☃.p();
               if (☃xxxx * ☃xxxx + ☃xxxxx * ☃xxxxx <= ☃ * ☃) {
                  for (int ☃xxxxxx = ☃.o() - ☃x; ☃xxxxxx <= ☃.o() + ☃x; ☃xxxxxx++) {
                     cj ☃xxxxxxx = new cj(☃xx, ☃xxxxxx, ☃xxx);
                     afh ☃xxxxxxxx = ☃.p(☃xxxxxxx).c();
                     if (☃xxxxxxxx == afi.d || ☃xxxxxxxx == afi.c) {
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
