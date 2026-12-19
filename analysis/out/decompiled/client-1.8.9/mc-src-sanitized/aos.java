import java.util.Random;

public class aos extends aot {
   private agi.b a;

   public void a(agi.b var1) {
      this.a = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      boolean snowman = false;

      for (int snowmanx = 0; snowmanx < 64; snowmanx++) {
         cj snowmanxx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(8) - snowman.nextInt(8));
         if (snowman.d(snowmanxx) && (!snowman.t.o() || snowmanxx.o() < 254) && afi.cF.d(snowman, snowmanxx)) {
            afi.cF.a(snowman, snowmanxx, this.a, 2);
            snowman = true;
         }
      }

      return snowman;
   }
}
