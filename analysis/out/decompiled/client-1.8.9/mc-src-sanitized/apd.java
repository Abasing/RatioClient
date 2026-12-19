import java.util.Random;

public class apd extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (!snowman.d(snowman)) {
         return false;
      } else if (snowman.p(snowman.a()).c() != afi.aV) {
         return false;
      } else {
         snowman.a(snowman, afi.aX.Q(), 2);

         for (int snowman = 0; snowman < 1500; snowman++) {
            cj snowmanx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), -snowman.nextInt(12), snowman.nextInt(8) - snowman.nextInt(8));
            if (snowman.p(snowmanx).c().t() == arm.a) {
               int snowmanxx = 0;

               for (cq snowmanxxx : cq.values()) {
                  if (snowman.p(snowmanx.a(snowmanxxx)).c() == afi.aX) {
                     snowmanxx++;
                  }

                  if (snowmanxx > 1) {
                     break;
                  }
               }

               if (snowmanxx == 1) {
                  snowman.a(snowmanx, afi.aX.Q(), 2);
               }
            }
         }

         return true;
      }
   }
}
