import java.util.Random;

public class anr extends any {
   private float[] d = new float[1024];

   protected void a(
      long var1,
      int var3,
      int var4,
      ans var5,
      double var6,
      double var8,
      double var10,
      float var12,
      float var13,
      float var14,
      int var15,
      int var16,
      double var17
   ) {
      Random snowman = new Random(snowman);
      double snowmanx = snowman * 16 + 8;
      double snowmanxx = snowman * 16 + 8;
      float snowmanxxx = 0.0F;
      float snowmanxxxx = 0.0F;
      if (snowman <= 0) {
         int snowmanxxxxx = this.a * 16 - 16;
         snowman = snowmanxxxxx - snowman.nextInt(snowmanxxxxx / 4);
      }

      boolean snowmanxxxxx = false;
      if (snowman == -1) {
         snowman = snowman / 2;
         snowmanxxxxx = true;
      }

      float snowmanxxxxxx = 1.0F;

      for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 256; snowmanxxxxxxx++) {
         if (snowmanxxxxxxx == 0 || snowman.nextInt(3) == 0) {
            snowmanxxxxxx = 1.0F + snowman.nextFloat() * snowman.nextFloat() * 1.0F;
         }

         this.d[snowmanxxxxxxx] = snowmanxxxxxx * snowmanxxxxxx;
      }

      for (; snowman < snowman; snowman++) {
         double snowmanxxxxxxx = 1.5 + ns.a(snowman * (float) Math.PI / snowman) * snowman * 1.0F;
         double snowmanxxxxxxxx = snowmanxxxxxxx * snowman;
         snowmanxxxxxxx *= snowman.nextFloat() * 0.25 + 0.75;
         snowmanxxxxxxxx *= snowman.nextFloat() * 0.25 + 0.75;
         float snowmanxxxxxxxxx = ns.b(snowman);
         float snowmanxxxxxxxxxx = ns.a(snowman);
         snowman += ns.b(snowman) * snowmanxxxxxxxxx;
         snowman += snowmanxxxxxxxxxx;
         snowman += ns.a(snowman) * snowmanxxxxxxxxx;
         snowman *= 0.7F;
         snowman += snowmanxxxx * 0.05F;
         snowman += snowmanxxx * 0.05F;
         snowmanxxxx *= 0.8F;
         snowmanxxx *= 0.5F;
         snowmanxxxx += (snowman.nextFloat() - snowman.nextFloat()) * snowman.nextFloat() * 2.0F;
         snowmanxxx += (snowman.nextFloat() - snowman.nextFloat()) * snowman.nextFloat() * 4.0F;
         if (snowmanxxxxx || snowman.nextInt(4) != 0) {
            double snowmanxxxxxxxxxxx = snowman - snowmanx;
            double snowmanxxxxxxxxxxxx = snowman - snowmanxx;
            double snowmanxxxxxxxxxxxxx = snowman - snowman;
            double snowmanxxxxxxxxxxxxxx = snowman + 2.0F + 16.0F;
            if (snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx - snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx) {
               return;
            }

            if (!(snowman < snowmanx - 16.0 - snowmanxxxxxxx * 2.0)
               && !(snowman < snowmanxx - 16.0 - snowmanxxxxxxx * 2.0)
               && !(snowman > snowmanx + 16.0 + snowmanxxxxxxx * 2.0)
               && !(snowman > snowmanxx + 16.0 + snowmanxxxxxxx * 2.0)) {
               int snowmanxxxxxxxxxxxxxxx = ns.c(snowman - snowmanxxxxxxx) - snowman * 16 - 1;
               int snowmanxxxxxxxxxxxxxxxx = ns.c(snowman + snowmanxxxxxxx) - snowman * 16 + 1;
               int snowmanxxxxxxxxxxxxxxxxx = ns.c(snowman - snowmanxxxxxxxx) - 1;
               int snowmanxxxxxxxxxxxxxxxxxx = ns.c(snowman + snowmanxxxxxxxx) + 1;
               int snowmanxxxxxxxxxxxxxxxxxxx = ns.c(snowman - snowmanxxxxxxx) - snowman * 16 - 1;
               int snowmanxxxxxxxxxxxxxxxxxxxx = ns.c(snowman + snowmanxxxxxxx) - snowman * 16 + 1;
               if (snowmanxxxxxxxxxxxxxxx < 0) {
                  snowmanxxxxxxxxxxxxxxx = 0;
               }

               if (snowmanxxxxxxxxxxxxxxxx > 16) {
                  snowmanxxxxxxxxxxxxxxxx = 16;
               }

               if (snowmanxxxxxxxxxxxxxxxxx < 1) {
                  snowmanxxxxxxxxxxxxxxxxx = 1;
               }

               if (snowmanxxxxxxxxxxxxxxxxxx > 248) {
                  snowmanxxxxxxxxxxxxxxxxxx = 248;
               }

               if (snowmanxxxxxxxxxxxxxxxxxxx < 0) {
                  snowmanxxxxxxxxxxxxxxxxxxx = 0;
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxx > 16) {
                  snowmanxxxxxxxxxxxxxxxxxxxx = 16;
               }

               boolean snowmanxxxxxxxxxxxxxxxxxxxxx = false;

               for (int snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx;
                  !snowmanxxxxxxxxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxxxxxxxxxx++
               ) {
                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx;
                     !snowmanxxxxxxxxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx + 1;
                        !snowmanxxxxxxxxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxxxxxxxxxxxxx >= snowmanxxxxxxxxxxxxxxxxx - 1;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxx--
                     ) {
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxxxxxxxxxxxxxxx < 256) {
                           alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx);
                           if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.i || snowmanxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.j) {
                              snowmanxxxxxxxxxxxxxxxxxxxxx = true;
                           }

                           if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxx - 1
                              && snowmanxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxx
                              && snowmanxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxx - 1
                              && snowmanxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxxx
                              && snowmanxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxxxx - 1) {
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx;
                           }
                        }
                     }
                  }
               }

               if (!snowmanxxxxxxxxxxxxxxxxxxxxx) {
                  cj.a snowmanxxxxxxxxxxxxxxxxxxxxxx = new cj.a();

                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16 + 0.5 - snowman) / snowmanxxxxxxx;

                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                     ) {
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16 + 0.5 - snowman) / snowmanxxxxxxx;
                        boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 1.0) {
                           for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx;
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxxxx;
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx--
                           ) {
                              double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 + 0.5 - snowman) / snowmanxxxxxxxx;
                              if ((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                                       * this.d[snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1]
                                    + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / 6.0
                                 < 1.0) {
                                 alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.a(
                                    snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                 );
                                 if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.c) {
                                    snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                                 }

                                 if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.b
                                    || snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.d
                                    || snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.c) {
                                    if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 < 10) {
                                       snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.k.Q());
                                    } else {
                                       snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.a.Q());
                                       if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                          && snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx).c() == afi.d) {
                                          snowmanxxxxxxxxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16, 0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16);
                                          snowman.a(
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             this.c.b(snowmanxxxxxxxxxxxxxxxxxxxxxx).ak
                                          );
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (snowmanxxxxx) {
                     break;
                  }
               }
            }
         }
      }
   }

   @Override
   protected void a(adm var1, int var2, int var3, int var4, int var5, ans var6) {
      if (this.b.nextInt(50) == 0) {
         double snowman = snowman * 16 + this.b.nextInt(16);
         double snowmanx = this.b.nextInt(this.b.nextInt(40) + 8) + 20;
         double snowmanxx = snowman * 16 + this.b.nextInt(16);
         int snowmanxxx = 1;

         for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx; snowmanxxxx++) {
            float snowmanxxxxx = this.b.nextFloat() * (float) Math.PI * 2.0F;
            float snowmanxxxxxx = (this.b.nextFloat() - 0.5F) * 2.0F / 8.0F;
            float snowmanxxxxxxx = (this.b.nextFloat() * 2.0F + this.b.nextFloat()) * 2.0F;
            this.a(this.b.nextLong(), snowman, snowman, snowman, snowman, snowmanx, snowmanxx, snowmanxxxxxxx, snowmanxxxxx, snowmanxxxxxx, 0, 0, 3.0);
         }
      }
   }
}
