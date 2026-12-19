import java.util.Random;

public class aon extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int snowman = 0; snowman < 10; snowman++) {
         cj snowmanx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(8) - snowman.nextInt(8));
         if (snowman.d(snowmanx)) {
            int snowmanxx = 1 + snowman.nextInt(snowman.nextInt(3) + 1);

            for (int snowmanxxx = 0; snowmanxxx < snowmanxx; snowmanxxx++) {
               if (afi.aK.e(snowman, snowmanx)) {
                  snowman.a(snowmanx.b(snowmanxxx), afi.aK.Q(), 2);
               }
            }
         }
      }

      return true;
   }
}
