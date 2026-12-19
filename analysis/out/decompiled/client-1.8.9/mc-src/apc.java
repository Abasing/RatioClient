import java.util.Random;

public class apc extends aot {
   private afh a;

   public apc(afh var1) {
      this.a = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      ☃ = ☃.a(-8, 0, -8);

      while (☃.o() > 5 && ☃.d(☃)) {
         ☃ = ☃.b();
      }

      if (☃.o() <= 4) {
         return false;
      } else {
         ☃ = ☃.c(4);
         boolean[] ☃ = new boolean[2048];
         int ☃x = ☃.nextInt(4) + 4;

         for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
            double ☃xxx = ☃.nextDouble() * 6.0 + 3.0;
            double ☃xxxx = ☃.nextDouble() * 4.0 + 2.0;
            double ☃xxxxx = ☃.nextDouble() * 6.0 + 3.0;
            double ☃xxxxxx = ☃.nextDouble() * (16.0 - ☃xxx - 2.0) + 1.0 + ☃xxx / 2.0;
            double ☃xxxxxxx = ☃.nextDouble() * (8.0 - ☃xxxx - 4.0) + 2.0 + ☃xxxx / 2.0;
            double ☃xxxxxxxx = ☃.nextDouble() * (16.0 - ☃xxxxx - 2.0) + 1.0 + ☃xxxxx / 2.0;

            for (int ☃xxxxxxxxx = 1; ☃xxxxxxxxx < 15; ☃xxxxxxxxx++) {
               for (int ☃xxxxxxxxxx = 1; ☃xxxxxxxxxx < 15; ☃xxxxxxxxxx++) {
                  for (int ☃xxxxxxxxxxx = 1; ☃xxxxxxxxxxx < 7; ☃xxxxxxxxxxx++) {
                     double ☃xxxxxxxxxxxx = (☃xxxxxxxxx - ☃xxxxxx) / (☃xxx / 2.0);
                     double ☃xxxxxxxxxxxxx = (☃xxxxxxxxxxx - ☃xxxxxxx) / (☃xxxx / 2.0);
                     double ☃xxxxxxxxxxxxxx = (☃xxxxxxxxxx - ☃xxxxxxxx) / (☃xxxxx / 2.0);
                     double ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxx * ☃xxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx;
                     if (☃xxxxxxxxxxxxxxx < 1.0) {
                        ☃[(☃xxxxxxxxx * 16 + ☃xxxxxxxxxx) * 8 + ☃xxxxxxxxxxx] = true;
                     }
                  }
               }
            }
         }

         for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
               for (int ☃xxxx = 0; ☃xxxx < 8; ☃xxxx++) {
                  boolean ☃xxxxx = !☃[(☃xx * 16 + ☃xxx) * 8 + ☃xxxx]
                     && (
                        ☃xx < 15 && ☃[((☃xx + 1) * 16 + ☃xxx) * 8 + ☃xxxx]
                           || ☃xx > 0 && ☃[((☃xx - 1) * 16 + ☃xxx) * 8 + ☃xxxx]
                           || ☃xxx < 15 && ☃[(☃xx * 16 + ☃xxx + 1) * 8 + ☃xxxx]
                           || ☃xxx > 0 && ☃[(☃xx * 16 + (☃xxx - 1)) * 8 + ☃xxxx]
                           || ☃xxxx < 7 && ☃[(☃xx * 16 + ☃xxx) * 8 + ☃xxxx + 1]
                           || ☃xxxx > 0 && ☃[(☃xx * 16 + ☃xxx) * 8 + (☃xxxx - 1)]
                     );
                  if (☃xxxxx) {
                     arm ☃xxxxxx = ☃.p(☃.a(☃xx, ☃xxxx, ☃xxx)).c().t();
                     if (☃xxxx >= 4 && ☃xxxxxx.d()) {
                        return false;
                     }

                     if (☃xxxx < 4 && !☃xxxxxx.a() && ☃.p(☃.a(☃xx, ☃xxxx, ☃xxx)).c() != this.a) {
                        return false;
                     }
                  }
               }
            }
         }

         for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
               for (int ☃xxxxx = 0; ☃xxxxx < 8; ☃xxxxx++) {
                  if (☃[(☃xx * 16 + ☃xxx) * 8 + ☃xxxxx]) {
                     ☃.a(☃.a(☃xx, ☃xxxxx, ☃xxx), ☃xxxxx >= 4 ? afi.a.Q() : this.a.Q(), 2);
                  }
               }
            }
         }

         for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
               for (int ☃xxxxxxx = 4; ☃xxxxxxx < 8; ☃xxxxxxx++) {
                  if (☃[(☃xx * 16 + ☃xxx) * 8 + ☃xxxxxxx]) {
                     cj ☃xxxxxxxx = ☃.a(☃xx, ☃xxxxxxx - 1, ☃xxx);
                     if (☃.p(☃xxxxxxxx).c() == afi.d && ☃.b(ads.a, ☃.a(☃xx, ☃xxxxxxx, ☃xxx)) > 0) {
                        ady ☃xxxxxxxxx = ☃.b(☃xxxxxxxx);
                        if (☃xxxxxxxxx.ak.c() == afi.bw) {
                           ☃.a(☃xxxxxxxx, afi.bw.Q(), 2);
                        } else {
                           ☃.a(☃xxxxxxxx, afi.c.Q(), 2);
                        }
                     }
                  }
               }
            }
         }

         if (this.a.t() == arm.i) {
            for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
               for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
                  for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < 8; ☃xxxxxxxx++) {
                     boolean ☃xxxxxxxxx = !☃[(☃xx * 16 + ☃xxx) * 8 + ☃xxxxxxxx]
                        && (
                           ☃xx < 15 && ☃[((☃xx + 1) * 16 + ☃xxx) * 8 + ☃xxxxxxxx]
                              || ☃xx > 0 && ☃[((☃xx - 1) * 16 + ☃xxx) * 8 + ☃xxxxxxxx]
                              || ☃xxx < 15 && ☃[(☃xx * 16 + ☃xxx + 1) * 8 + ☃xxxxxxxx]
                              || ☃xxx > 0 && ☃[(☃xx * 16 + (☃xxx - 1)) * 8 + ☃xxxxxxxx]
                              || ☃xxxxxxxx < 7 && ☃[(☃xx * 16 + ☃xxx) * 8 + ☃xxxxxxxx + 1]
                              || ☃xxxxxxxx > 0 && ☃[(☃xx * 16 + ☃xxx) * 8 + (☃xxxxxxxx - 1)]
                        );
                     if (☃xxxxxxxxx && (☃xxxxxxxx < 4 || ☃.nextInt(2) != 0) && ☃.p(☃.a(☃xx, ☃xxxxxxxx, ☃xxx)).c().t().a()) {
                        ☃.a(☃.a(☃xx, ☃xxxxxxxx, ☃xxx), afi.b.Q(), 2);
                     }
                  }
               }
            }
         }

         if (this.a.t() == arm.h) {
            for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
               for (int ☃xxx = 0; ☃xxx < 16; ☃xxx++) {
                  int ☃xxxxxxxxx = 4;
                  if (☃.v(☃.a(☃xx, ☃xxxxxxxxx, ☃xxx))) {
                     ☃.a(☃.a(☃xx, ☃xxxxxxxxx, ☃xxx), afi.aI.Q(), 2);
                  }
               }
            }
         }

         return true;
      }
   }
}
