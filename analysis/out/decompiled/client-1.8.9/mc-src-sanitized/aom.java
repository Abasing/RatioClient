import java.util.Random;

public class aom extends aot {
   private afm a;

   public aom(afm var1) {
      this.a = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int snowman = 0; snowman < 64; snowman++) {
         cj snowmanx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(8) - snowman.nextInt(8));
         if (snowman.d(snowmanx) && (!snowman.t.o() || snowmanx.o() < 255) && this.a.f(snowman, snowmanx, this.a.Q())) {
            snowman.a(snowmanx, this.a.Q(), 2);
         }
      }

      return true;
   }
}
