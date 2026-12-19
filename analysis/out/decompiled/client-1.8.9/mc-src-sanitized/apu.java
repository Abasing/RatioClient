import java.util.Random;

public class apu extends aot {
   private final alz a;

   public apu(akc.a var1) {
      this.a = afi.H.Q().a(akc.a, snowman);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      afh snowman;
      while (((snowman = snowman.p(snowman).c()).t() == arm.a || snowman.t() == arm.j) && snowman.o() > 0) {
         snowman = snowman.b();
      }

      for (int snowmanx = 0; snowmanx < 128; snowmanx++) {
         cj snowmanxx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(8) - snowman.nextInt(8));
         if (snowman.d(snowmanxx) && afi.H.f(snowman, snowmanxx, this.a)) {
            snowman.a(snowmanxx, this.a, 2);
         }
      }

      return true;
   }
}
