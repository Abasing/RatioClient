import java.util.Random;

public class apx extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int snowman = 0; snowman < 10; snowman++) {
         int snowmanx = snowman.n() + snowman.nextInt(8) - snowman.nextInt(8);
         int snowmanxx = snowman.o() + snowman.nextInt(4) - snowman.nextInt(4);
         int snowmanxxx = snowman.p() + snowman.nextInt(8) - snowman.nextInt(8);
         if (snowman.d(new cj(snowmanx, snowmanxx, snowmanxxx)) && afi.bx.d(snowman, new cj(snowmanx, snowmanxx, snowmanxxx))) {
            snowman.a(new cj(snowmanx, snowmanxx, snowmanxxx), afi.bx.Q(), 2);
         }
      }

      return true;
   }
}
