import java.util.Random;

public class aoq extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      afh snowman;
      while (((snowman = snowman.p(snowman).c()).t() == arm.a || snowman.t() == arm.j) && snowman.o() > 0) {
         snowman = snowman.b();
      }

      for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
         cj snowmanxx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(8) - snowman.nextInt(8));
         if (snowman.d(snowmanxx) && afi.I.f(snowman, snowmanxx, afi.I.Q())) {
            snowman.a(snowmanxx, afi.I.Q(), 2);
         }
      }

      return true;
   }
}
