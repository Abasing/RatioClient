import java.util.Random;

public class apb extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (snowman.d(snowman) && snowman.o() > 2) {
         snowman = snowman.b();
      }

      if (snowman.p(snowman).c() != afi.aJ) {
         return false;
      } else {
         snowman = snowman.b(snowman.nextInt(4));
         int snowman = snowman.nextInt(4) + 7;
         int snowmanx = snowman / 4 + snowman.nextInt(2);
         if (snowmanx > 1 && snowman.nextInt(60) == 0) {
            snowman = snowman.b(10 + snowman.nextInt(30));
         }

         for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
            float snowmanxxx = (1.0F - (float)snowmanxx / snowman) * snowmanx;
            int snowmanxxxx = ns.f(snowmanxxx);

            for (int snowmanxxxxx = -snowmanxxxx; snowmanxxxxx <= snowmanxxxx; snowmanxxxxx++) {
               float snowmanxxxxxx = ns.a(snowmanxxxxx) - 0.25F;

               for (int snowmanxxxxxxx = -snowmanxxxx; snowmanxxxxxxx <= snowmanxxxx; snowmanxxxxxxx++) {
                  float snowmanxxxxxxxx = ns.a(snowmanxxxxxxx) - 0.25F;
                  if ((snowmanxxxxx == 0 && snowmanxxxxxxx == 0 || !(snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx > snowmanxxx * snowmanxxx))
                     && (snowmanxxxxx != -snowmanxxxx && snowmanxxxxx != snowmanxxxx && snowmanxxxxxxx != -snowmanxxxx && snowmanxxxxxxx != snowmanxxxx || !(snowman.nextFloat() > 0.75F))) {
                     afh snowmanxxxxxxxxx = snowman.p(snowman.a(snowmanxxxxx, snowmanxx, snowmanxxxxxxx)).c();
                     if (snowmanxxxxxxxxx.t() == arm.a || snowmanxxxxxxxxx == afi.d || snowmanxxxxxxxxx == afi.aJ || snowmanxxxxxxxxx == afi.aI) {
                        this.a(snowman, snowman.a(snowmanxxxxx, snowmanxx, snowmanxxxxxxx), afi.cB.Q());
                     }

                     if (snowmanxx != 0 && snowmanxxxx > 1) {
                        snowmanxxxxxxxxx = snowman.p(snowman.a(snowmanxxxxx, -snowmanxx, snowmanxxxxxxx)).c();
                        if (snowmanxxxxxxxxx.t() == arm.a || snowmanxxxxxxxxx == afi.d || snowmanxxxxxxxxx == afi.aJ || snowmanxxxxxxxxx == afi.aI) {
                           this.a(snowman, snowman.a(snowmanxxxxx, -snowmanxx, snowmanxxxxxxx), afi.cB.Q());
                        }
                     }
                  }
               }
            }
         }

         int snowmanxx = snowmanx - 1;
         if (snowmanxx < 0) {
            snowmanxx = 0;
         } else if (snowmanxx > 1) {
            snowmanxx = 1;
         }

         for (int snowmanxxx = -snowmanxx; snowmanxxx <= snowmanxx; snowmanxxx++) {
            for (int snowmanxxxx = -snowmanxx; snowmanxxxx <= snowmanxx; snowmanxxxx++) {
               cj snowmanxxxxx = snowman.a(snowmanxxx, -1, snowmanxxxx);
               int snowmanxxxxxx = 50;
               if (Math.abs(snowmanxxx) == 1 && Math.abs(snowmanxxxx) == 1) {
                  snowmanxxxxxx = snowman.nextInt(5);
               }

               while (snowmanxxxxx.o() > 50) {
                  afh snowmanxxxxxxxx = snowman.p(snowmanxxxxx).c();
                  if (snowmanxxxxxxxx.t() != arm.a && snowmanxxxxxxxx != afi.d && snowmanxxxxxxxx != afi.aJ && snowmanxxxxxxxx != afi.aI && snowmanxxxxxxxx != afi.cB) {
                     break;
                  }

                  this.a(snowman, snowmanxxxxx, afi.cB.Q());
                  snowmanxxxxx = snowmanxxxxx.b();
                  if (--snowmanxxxxxx <= 0) {
                     snowmanxxxxx = snowmanxxxxx.c(snowman.nextInt(5) + 1);
                     snowmanxxxxxx = snowman.nextInt(5);
                  }
               }
            }
         }

         return true;
      }
   }
}
