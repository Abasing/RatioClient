import java.util.Random;

public class tc {
   private static aui a = new aui(0.0, 0.0, 0.0);

   public static aui a(py var0, int var1, int var2) {
      return c(snowman, snowman, snowman, null);
   }

   public static aui a(py var0, int var1, int var2, aui var3) {
      a = snowman.a(snowman.s, snowman.t, snowman.u);
      return c(snowman, snowman, snowman, a);
   }

   public static aui b(py var0, int var1, int var2, aui var3) {
      a = new aui(snowman.s, snowman.t, snowman.u).d(snowman);
      return c(snowman, snowman, snowman, a);
   }

   private static aui c(py var0, int var1, int var2, aui var3) {
      Random snowman = snowman.bc();
      boolean snowmanx = false;
      int snowmanxx = 0;
      int snowmanxxx = 0;
      int snowmanxxxx = 0;
      float snowmanxxxxx = -99999.0F;
      boolean snowmanxxxxxx;
      if (snowman.ck()) {
         double snowmanxxxxxxx = snowman.ch().c(ns.c(snowman.s), ns.c(snowman.t), ns.c(snowman.u)) + 4.0;
         double snowmanxxxxxxxx = snowman.ci() + snowman;
         snowmanxxxxxx = snowmanxxxxxxx < snowmanxxxxxxxx * snowmanxxxxxxxx;
      } else {
         snowmanxxxxxx = false;
      }

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 10; snowmanxxxxxxx++) {
         int snowmanxxxxxxxx = snowman.nextInt(2 * snowman + 1) - snowman;
         int snowmanxxxxxxxxx = snowman.nextInt(2 * snowman + 1) - snowman;
         int snowmanxxxxxxxxxx = snowman.nextInt(2 * snowman + 1) - snowman;
         if (snowman == null || !(snowmanxxxxxxxx * snowman.a + snowmanxxxxxxxxxx * snowman.c < 0.0)) {
            if (snowman.ck() && snowman > 1) {
               cj snowmanxxxxxxxxxxx = snowman.ch();
               if (snowman.s > snowmanxxxxxxxxxxx.n()) {
                  snowmanxxxxxxxx -= snowman.nextInt(snowman / 2);
               } else {
                  snowmanxxxxxxxx += snowman.nextInt(snowman / 2);
               }

               if (snowman.u > snowmanxxxxxxxxxxx.p()) {
                  snowmanxxxxxxxxxx -= snowman.nextInt(snowman / 2);
               } else {
                  snowmanxxxxxxxxxx += snowman.nextInt(snowman / 2);
               }
            }

            snowmanxxxxxxxx += ns.c(snowman.s);
            snowmanxxxxxxxxx += ns.c(snowman.t);
            snowmanxxxxxxxxxx += ns.c(snowman.u);
            cj snowmanxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx);
            if (!snowmanxxxxxx || snowman.e(snowmanxxxxxxxxxxxx)) {
               float snowmanxxxxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxxxx);
               if (snowmanxxxxxxxxxxxxx > snowmanxxxxx) {
                  snowmanxxxxx = snowmanxxxxxxxxxxxxx;
                  snowmanxx = snowmanxxxxxxxx;
                  snowmanxxx = snowmanxxxxxxxxx;
                  snowmanxxxx = snowmanxxxxxxxxxx;
                  snowmanx = true;
               }
            }
         }
      }

      return snowmanx ? new aui(snowmanxx, snowmanxxx, snowmanxxxx) : null;
   }
}
