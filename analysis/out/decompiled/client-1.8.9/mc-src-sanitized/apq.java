import java.util.Random;

public class apq extends aot {
   private afh a;

   public apq(afh var1) {
      this.a = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (snowman.d(snowman) && snowman.p(snowman.b()).c() == this.a) {
         int snowman = snowman.nextInt(32) + 6;
         int snowmanx = snowman.nextInt(4) + 1;
         cj.a snowmanxx = new cj.a();

         for (int snowmanxxx = snowman.n() - snowmanx; snowmanxxx <= snowman.n() + snowmanx; snowmanxxx++) {
            for (int snowmanxxxx = snowman.p() - snowmanx; snowmanxxxx <= snowman.p() + snowmanx; snowmanxxxx++) {
               int snowmanxxxxx = snowmanxxx - snowman.n();
               int snowmanxxxxxx = snowmanxxxx - snowman.p();
               if (snowmanxxxxx * snowmanxxxxx + snowmanxxxxxx * snowmanxxxxxx <= snowmanx * snowmanx + 1 && snowman.p(snowmanxx.c(snowmanxxx, snowman.o() - 1, snowmanxxxx)).c() != this.a) {
                  return false;
               }
            }
         }

         for (int snowmanxxx = snowman.o(); snowmanxxx < snowman.o() + snowman && snowmanxxx < 256; snowmanxxx++) {
            for (int snowmanxxxxx = snowman.n() - snowmanx; snowmanxxxxx <= snowman.n() + snowmanx; snowmanxxxxx++) {
               for (int snowmanxxxxxx = snowman.p() - snowmanx; snowmanxxxxxx <= snowman.p() + snowmanx; snowmanxxxxxx++) {
                  int snowmanxxxxxxx = snowmanxxxxx - snowman.n();
                  int snowmanxxxxxxxx = snowmanxxxxxx - snowman.p();
                  if (snowmanxxxxxxx * snowmanxxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx <= snowmanx * snowmanx + 1) {
                     snowman.a(new cj(snowmanxxxxx, snowmanxxx, snowmanxxxxxx), afi.Z.Q(), 2);
                  }
               }
            }
         }

         pk snowmanxxx = new uf(snowman);
         snowmanxxx.b(snowman.n() + 0.5F, snowman.o() + snowman, snowman.p() + 0.5F, snowman.nextFloat() * 360.0F, 0.0F);
         snowman.d(snowmanxxx);
         snowman.a(snowman.b(snowman), afi.h.Q(), 2);
         return true;
      } else {
         return false;
      }
   }
}
