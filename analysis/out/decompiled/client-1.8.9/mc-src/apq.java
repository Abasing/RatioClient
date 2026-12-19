import java.util.Random;

public class apq extends aot {
   private afh a;

   public apq(afh var1) {
      this.a = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (☃.d(☃) && ☃.p(☃.b()).c() == this.a) {
         int ☃ = ☃.nextInt(32) + 6;
         int ☃x = ☃.nextInt(4) + 1;
         cj.a ☃xx = new cj.a();

         for (int ☃xxx = ☃.n() - ☃x; ☃xxx <= ☃.n() + ☃x; ☃xxx++) {
            for (int ☃xxxx = ☃.p() - ☃x; ☃xxxx <= ☃.p() + ☃x; ☃xxxx++) {
               int ☃xxxxx = ☃xxx - ☃.n();
               int ☃xxxxxx = ☃xxxx - ☃.p();
               if (☃xxxxx * ☃xxxxx + ☃xxxxxx * ☃xxxxxx <= ☃x * ☃x + 1 && ☃.p(☃xx.c(☃xxx, ☃.o() - 1, ☃xxxx)).c() != this.a) {
                  return false;
               }
            }
         }

         for (int ☃xxx = ☃.o(); ☃xxx < ☃.o() + ☃ && ☃xxx < 256; ☃xxx++) {
            for (int ☃xxxxx = ☃.n() - ☃x; ☃xxxxx <= ☃.n() + ☃x; ☃xxxxx++) {
               for (int ☃xxxxxx = ☃.p() - ☃x; ☃xxxxxx <= ☃.p() + ☃x; ☃xxxxxx++) {
                  int ☃xxxxxxx = ☃xxxxx - ☃.n();
                  int ☃xxxxxxxx = ☃xxxxxx - ☃.p();
                  if (☃xxxxxxx * ☃xxxxxxx + ☃xxxxxxxx * ☃xxxxxxxx <= ☃x * ☃x + 1) {
                     ☃.a(new cj(☃xxxxx, ☃xxx, ☃xxxxxx), afi.Z.Q(), 2);
                  }
               }
            }
         }

         pk ☃xxx = new uf(☃);
         ☃xxx.b(☃.n() + 0.5F, ☃.o() + ☃, ☃.p() + 0.5F, ☃.nextFloat() * 360.0F, 0.0F);
         ☃.d(☃xxx);
         ☃.a(☃.b(☃), afi.h.Q(), 2);
         return true;
      } else {
         return false;
      }
   }
}
