import java.util.Random;

public class apa extends aot {
   private afh a = afi.cB;
   private int b;

   public apa(int var1) {
      this.b = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (snowman.d(snowman) && snowman.o() > 2) {
         snowman = snowman.b();
      }

      if (snowman.p(snowman).c() != afi.aJ) {
         return false;
      } else {
         int snowman = snowman.nextInt(this.b - 2) + 2;
         int snowmanx = 1;

         for (int snowmanxx = snowman.n() - snowman; snowmanxx <= snowman.n() + snowman; snowmanxx++) {
            for (int snowmanxxx = snowman.p() - snowman; snowmanxxx <= snowman.p() + snowman; snowmanxxx++) {
               int snowmanxxxx = snowmanxx - snowman.n();
               int snowmanxxxxx = snowmanxxx - snowman.p();
               if (snowmanxxxx * snowmanxxxx + snowmanxxxxx * snowmanxxxxx <= snowman * snowman) {
                  for (int snowmanxxxxxx = snowman.o() - snowmanx; snowmanxxxxxx <= snowman.o() + snowmanx; snowmanxxxxxx++) {
                     cj snowmanxxxxxxx = new cj(snowmanxx, snowmanxxxxxx, snowmanxxx);
                     afh snowmanxxxxxxxx = snowman.p(snowmanxxxxxxx).c();
                     if (snowmanxxxxxxxx == afi.d || snowmanxxxxxxxx == afi.aJ || snowmanxxxxxxxx == afi.aI) {
                        snowman.a(snowmanxxxxxxx, this.a.Q(), 2);
                     }
                  }
               }
            }
         }

         return true;
      }
   }
}
