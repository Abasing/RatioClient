import java.util.Random;

public class aok extends aot {
   private final afh a;
   private final int b;

   public aok(afh var1, int var2) {
      super(false);
      this.a = snowman;
      this.b = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (snowman.o() > 3) {
         if (!snowman.d(snowman.b())) {
            afh snowman = snowman.p(snowman.b()).c();
            if (snowman == afi.c || snowman == afi.d || snowman == afi.b) {
               break;
            }
         }

         snowman = snowman.b();
      }

      if (snowman.o() <= 3) {
         return false;
      } else {
         int snowman = this.b;

         for (int snowmanx = 0; snowman >= 0 && snowmanx < 3; snowmanx++) {
            int snowmanxx = snowman + snowman.nextInt(2);
            int snowmanxxx = snowman + snowman.nextInt(2);
            int snowmanxxxx = snowman + snowman.nextInt(2);
            float snowmanxxxxx = (snowmanxx + snowmanxxx + snowmanxxxx) * 0.333F + 0.5F;

            for (cj snowmanxxxxxx : cj.a(snowman.a(-snowmanxx, -snowmanxxx, -snowmanxxxx), snowman.a(snowmanxx, snowmanxxx, snowmanxxxx))) {
               if (snowmanxxxxxx.i(snowman) <= snowmanxxxxx * snowmanxxxxx) {
                  snowman.a(snowmanxxxxxx, this.a.Q(), 4);
               }
            }

            snowman = snowman.a(-(snowman + 1) + snowman.nextInt(2 + snowman * 2), 0 - snowman.nextInt(2), -(snowman + 1) + snowman.nextInt(2 + snowman * 2));
         }

         return true;
      }
   }
}
