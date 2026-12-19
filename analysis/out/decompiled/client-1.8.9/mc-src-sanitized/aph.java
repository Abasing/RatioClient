import java.util.Random;

public class aph extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int snowman = 0; snowman < 64; snowman++) {
         cj snowmanx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(8) - snowman.nextInt(8));
         if (afi.bk.d(snowman, snowmanx) && snowman.p(snowmanx.b()).c() == afi.c) {
            snowman.a(snowmanx, afi.bk.Q(), 2);
         }
      }

      return true;
   }
}
