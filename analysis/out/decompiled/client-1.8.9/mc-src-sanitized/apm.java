import java.util.Random;

public class apm extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int snowman = 0; snowman < 20; snowman++) {
         cj snowmanx = snowman.a(snowman.nextInt(4) - snowman.nextInt(4), 0, snowman.nextInt(4) - snowman.nextInt(4));
         if (snowman.d(snowmanx)) {
            cj snowmanxx = snowmanx.b();
            if (snowman.p(snowmanxx.e()).c().t() == arm.h || snowman.p(snowmanxx.f()).c().t() == arm.h || snowman.p(snowmanxx.c()).c().t() == arm.h || snowman.p(snowmanxx.d()).c().t() == arm.h) {
               int snowmanxxx = 2 + snowman.nextInt(snowman.nextInt(3) + 1);

               for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx; snowmanxxxx++) {
                  if (afi.aM.e(snowman, snowmanx)) {
                     snowman.a(snowmanx.b(snowmanxxxx), afi.aM.Q(), 2);
                  }
               }
            }
         }
      }

      return true;
   }
}
