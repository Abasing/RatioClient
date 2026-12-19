import java.util.Random;

public class bjk extends biv<uv> {
   public bjk(biu var1) {
      super(snowman);
   }

   public void a(uv var1, double var2, double var4, double var6, float var8, float var9) {
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      bfl.x();
      bfl.f();
      bfl.l();
      bfl.b(770, 1);
      double[] snowmanxx = new double[8];
      double[] snowmanxxx = new double[8];
      double snowmanxxxx = 0.0;
      double snowmanxxxxx = 0.0;
      Random snowmanxxxxxx = new Random(snowman.a);

      for (int snowmanxxxxxxx = 7; snowmanxxxxxxx >= 0; snowmanxxxxxxx--) {
         snowmanxx[snowmanxxxxxxx] = snowmanxxxx;
         snowmanxxx[snowmanxxxxxxx] = snowmanxxxxx;
         snowmanxxxx += snowmanxxxxxx.nextInt(11) - 5;
         snowmanxxxxx += snowmanxxxxxx.nextInt(11) - 5;
      }

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 4; snowmanxxxxxxx++) {
         Random snowmanxxxxxxxx = new Random(snowman.a);

         for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 3; snowmanxxxxxxxxx++) {
            int snowmanxxxxxxxxxx = 7;
            int snowmanxxxxxxxxxxx = 0;
            if (snowmanxxxxxxxxx > 0) {
               snowmanxxxxxxxxxx = 7 - snowmanxxxxxxxxx;
            }

            if (snowmanxxxxxxxxx > 0) {
               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx - 2;
            }

            double snowmanxxxxxxxxxxxx = snowmanxx[snowmanxxxxxxxxxx] - snowmanxxxx;
            double snowmanxxxxxxxxxxxxx = snowmanxxx[snowmanxxxxxxxxxx] - snowmanxxxxx;

            for (int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxxxx >= snowmanxxxxxxxxxxx; snowmanxxxxxxxxxxxxxx--) {
               double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxx == 0) {
                  snowmanxxxxxxxxxxxx += snowmanxxxxxxxx.nextInt(11) - 5;
                  snowmanxxxxxxxxxxxxx += snowmanxxxxxxxx.nextInt(11) - 5;
               } else {
                  snowmanxxxxxxxxxxxx += snowmanxxxxxxxx.nextInt(31) - 15;
                  snowmanxxxxxxxxxxxxx += snowmanxxxxxxxx.nextInt(31) - 15;
               }

               snowmanx.a(5, bms.f);
               float snowmanxxxxxxxxxxxxxxxxx = 0.5F;
               float snowmanxxxxxxxxxxxxxxxxxx = 0.45F;
               float snowmanxxxxxxxxxxxxxxxxxxx = 0.45F;
               float snowmanxxxxxxxxxxxxxxxxxxxx = 0.5F;
               double snowmanxxxxxxxxxxxxxxxxxxxxx = 0.1 + snowmanxxxxxxx * 0.2;
               if (snowmanxxxxxxxxx == 0) {
                  snowmanxxxxxxxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxx * 0.1 + 1.0;
               }

               double snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.1 + snowmanxxxxxxx * 0.2;
               if (snowmanxxxxxxxxx == 0) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxx *= (snowmanxxxxxxxxxxxxxx - 1) * 0.1 + 1.0;
               }

               for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < 5; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowman + 0.5 - snowmanxxxxxxxxxxxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowman + 0.5 - snowmanxxxxxxxxxxxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx == 1 || snowmanxxxxxxxxxxxxxxxxxxxxxxx == 2) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxx * 2.0;
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx == 2 || snowmanxxxxxxxxxxxxxxxxxxxxxxx == 3) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxx * 2.0;
                  }

                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman + 0.5 - snowmanxxxxxxxxxxxxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman + 0.5 - snowmanxxxxxxxxxxxxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx == 1 || snowmanxxxxxxxxxxxxxxxxxxxxxxx == 2) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxx * 2.0;
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx == 2 || snowmanxxxxxxxxxxxxxxxxxxxxxxx == 3) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx += snowmanxxxxxxxxxxxxxxxxxxxxxx * 2.0;
                  }

                  snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxx, snowman + snowmanxxxxxxxxxxxxxx * 16, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx)
                     .a(0.45F, 0.45F, 0.5F, 0.3F)
                     .d();
                  snowmanx.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx, snowman + (snowmanxxxxxxxxxxxxxx + 1) * 16, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxx)
                     .a(0.45F, 0.45F, 0.5F, 0.3F)
                     .d();
               }

               snowman.b();
            }
         }
      }

      bfl.k();
      bfl.e();
      bfl.w();
   }

   protected jy a(uv var1) {
      return null;
   }
}
