import java.util.Random;

public class apc extends aot {
   private afh a;

   public apc(afh var1) {
      this.a = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      snowman = snowman.a(-8, 0, -8);

      while (snowman.o() > 5 && snowman.d(snowman)) {
         snowman = snowman.b();
      }

      if (snowman.o() <= 4) {
         return false;
      } else {
         snowman = snowman.c(4);
         boolean[] snowman = new boolean[2048];
         int snowmanx = snowman.nextInt(4) + 4;

         for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
            double snowmanxxx = snowman.nextDouble() * 6.0 + 3.0;
            double snowmanxxxx = snowman.nextDouble() * 4.0 + 2.0;
            double snowmanxxxxx = snowman.nextDouble() * 6.0 + 3.0;
            double snowmanxxxxxx = snowman.nextDouble() * (16.0 - snowmanxxx - 2.0) + 1.0 + snowmanxxx / 2.0;
            double snowmanxxxxxxx = snowman.nextDouble() * (8.0 - snowmanxxxx - 4.0) + 2.0 + snowmanxxxx / 2.0;
            double snowmanxxxxxxxx = snowman.nextDouble() * (16.0 - snowmanxxxxx - 2.0) + 1.0 + snowmanxxxxx / 2.0;

            for (int snowmanxxxxxxxxx = 1; snowmanxxxxxxxxx < 15; snowmanxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxx = 1; snowmanxxxxxxxxxx < 15; snowmanxxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxxx = 1; snowmanxxxxxxxxxxx < 7; snowmanxxxxxxxxxxx++) {
                     double snowmanxxxxxxxxxxxx = (snowmanxxxxxxxxx - snowmanxxxxxx) / (snowmanxxx / 2.0);
                     double snowmanxxxxxxxxxxxxx = (snowmanxxxxxxxxxxx - snowmanxxxxxxx) / (snowmanxxxx / 2.0);
                     double snowmanxxxxxxxxxxxxxx = (snowmanxxxxxxxxxx - snowmanxxxxxxxx) / (snowmanxxxxx / 2.0);
                     double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx;
                     if (snowmanxxxxxxxxxxxxxxx < 1.0) {
                        snowman[(snowmanxxxxxxxxx * 16 + snowmanxxxxxxxxxx) * 8 + snowmanxxxxxxxxxxx] = true;
                     }
                  }
               }
            }
         }

         for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
               for (int snowmanxxxx = 0; snowmanxxxx < 8; snowmanxxxx++) {
                  boolean snowmanxxxxx = !snowman[(snowmanxx * 16 + snowmanxxx) * 8 + snowmanxxxx]
                     && (
                        snowmanxx < 15 && snowman[((snowmanxx + 1) * 16 + snowmanxxx) * 8 + snowmanxxxx]
                           || snowmanxx > 0 && snowman[((snowmanxx - 1) * 16 + snowmanxxx) * 8 + snowmanxxxx]
                           || snowmanxxx < 15 && snowman[(snowmanxx * 16 + snowmanxxx + 1) * 8 + snowmanxxxx]
                           || snowmanxxx > 0 && snowman[(snowmanxx * 16 + (snowmanxxx - 1)) * 8 + snowmanxxxx]
                           || snowmanxxxx < 7 && snowman[(snowmanxx * 16 + snowmanxxx) * 8 + snowmanxxxx + 1]
                           || snowmanxxxx > 0 && snowman[(snowmanxx * 16 + snowmanxxx) * 8 + (snowmanxxxx - 1)]
                     );
                  if (snowmanxxxxx) {
                     arm snowmanxxxxxx = snowman.p(snowman.a(snowmanxx, snowmanxxxx, snowmanxxx)).c().t();
                     if (snowmanxxxx >= 4 && snowmanxxxxxx.d()) {
                        return false;
                     }

                     if (snowmanxxxx < 4 && !snowmanxxxxxx.a() && snowman.p(snowman.a(snowmanxx, snowmanxxxx, snowmanxxx)).c() != this.a) {
                        return false;
                     }
                  }
               }
            }
         }

         for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
               for (int snowmanxxxxx = 0; snowmanxxxxx < 8; snowmanxxxxx++) {
                  if (snowman[(snowmanxx * 16 + snowmanxxx) * 8 + snowmanxxxxx]) {
                     snowman.a(snowman.a(snowmanxx, snowmanxxxxx, snowmanxxx), snowmanxxxxx >= 4 ? afi.a.Q() : this.a.Q(), 2);
                  }
               }
            }
         }

         for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
               for (int snowmanxxxxxxx = 4; snowmanxxxxxxx < 8; snowmanxxxxxxx++) {
                  if (snowman[(snowmanxx * 16 + snowmanxxx) * 8 + snowmanxxxxxxx]) {
                     cj snowmanxxxxxxxx = snowman.a(snowmanxx, snowmanxxxxxxx - 1, snowmanxxx);
                     if (snowman.p(snowmanxxxxxxxx).c() == afi.d && snowman.b(ads.a, snowman.a(snowmanxx, snowmanxxxxxxx, snowmanxxx)) > 0) {
                        ady snowmanxxxxxxxxx = snowman.b(snowmanxxxxxxxx);
                        if (snowmanxxxxxxxxx.ak.c() == afi.bw) {
                           snowman.a(snowmanxxxxxxxx, afi.bw.Q(), 2);
                        } else {
                           snowman.a(snowmanxxxxxxxx, afi.c.Q(), 2);
                        }
                     }
                  }
               }
            }
         }

         if (this.a.t() == arm.i) {
            for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
               for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
                  for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < 8; snowmanxxxxxxxx++) {
                     boolean snowmanxxxxxxxxx = !snowman[(snowmanxx * 16 + snowmanxxx) * 8 + snowmanxxxxxxxx]
                        && (
                           snowmanxx < 15 && snowman[((snowmanxx + 1) * 16 + snowmanxxx) * 8 + snowmanxxxxxxxx]
                              || snowmanxx > 0 && snowman[((snowmanxx - 1) * 16 + snowmanxxx) * 8 + snowmanxxxxxxxx]
                              || snowmanxxx < 15 && snowman[(snowmanxx * 16 + snowmanxxx + 1) * 8 + snowmanxxxxxxxx]
                              || snowmanxxx > 0 && snowman[(snowmanxx * 16 + (snowmanxxx - 1)) * 8 + snowmanxxxxxxxx]
                              || snowmanxxxxxxxx < 7 && snowman[(snowmanxx * 16 + snowmanxxx) * 8 + snowmanxxxxxxxx + 1]
                              || snowmanxxxxxxxx > 0 && snowman[(snowmanxx * 16 + snowmanxxx) * 8 + (snowmanxxxxxxxx - 1)]
                        );
                     if (snowmanxxxxxxxxx && (snowmanxxxxxxxx < 4 || snowman.nextInt(2) != 0) && snowman.p(snowman.a(snowmanxx, snowmanxxxxxxxx, snowmanxxx)).c().t().a()) {
                        snowman.a(snowman.a(snowmanxx, snowmanxxxxxxxx, snowmanxxx), afi.b.Q(), 2);
                     }
                  }
               }
            }
         }

         if (this.a.t() == arm.h) {
            for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
               for (int snowmanxxx = 0; snowmanxxx < 16; snowmanxxx++) {
                  int snowmanxxxxxxxxx = 4;
                  if (snowman.v(snowman.a(snowmanxx, snowmanxxxxxxxxx, snowmanxxx))) {
                     snowman.a(snowman.a(snowmanxx, snowmanxxxxxxxxx, snowmanxxx), afi.aI.Q(), 2);
                  }
               }
            }
         }

         return true;
      }
   }
}
