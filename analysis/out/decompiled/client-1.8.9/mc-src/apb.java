import java.util.Random;

public class apb extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (☃.d(☃) && ☃.o() > 2) {
         ☃ = ☃.b();
      }

      if (☃.p(☃).c() != afi.aJ) {
         return false;
      } else {
         ☃ = ☃.b(☃.nextInt(4));
         int ☃ = ☃.nextInt(4) + 7;
         int ☃x = ☃ / 4 + ☃.nextInt(2);
         if (☃x > 1 && ☃.nextInt(60) == 0) {
            ☃ = ☃.b(10 + ☃.nextInt(30));
         }

         for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
            float ☃xxx = (1.0F - (float)☃xx / ☃) * ☃x;
            int ☃xxxx = ns.f(☃xxx);

            for (int ☃xxxxx = -☃xxxx; ☃xxxxx <= ☃xxxx; ☃xxxxx++) {
               float ☃xxxxxx = ns.a(☃xxxxx) - 0.25F;

               for (int ☃xxxxxxx = -☃xxxx; ☃xxxxxxx <= ☃xxxx; ☃xxxxxxx++) {
                  float ☃xxxxxxxx = ns.a(☃xxxxxxx) - 0.25F;
                  if ((☃xxxxx == 0 && ☃xxxxxxx == 0 || !(☃xxxxxx * ☃xxxxxx + ☃xxxxxxxx * ☃xxxxxxxx > ☃xxx * ☃xxx))
                     && (☃xxxxx != -☃xxxx && ☃xxxxx != ☃xxxx && ☃xxxxxxx != -☃xxxx && ☃xxxxxxx != ☃xxxx || !(☃.nextFloat() > 0.75F))) {
                     afh ☃xxxxxxxxx = ☃.p(☃.a(☃xxxxx, ☃xx, ☃xxxxxxx)).c();
                     if (☃xxxxxxxxx.t() == arm.a || ☃xxxxxxxxx == afi.d || ☃xxxxxxxxx == afi.aJ || ☃xxxxxxxxx == afi.aI) {
                        this.a(☃, ☃.a(☃xxxxx, ☃xx, ☃xxxxxxx), afi.cB.Q());
                     }

                     if (☃xx != 0 && ☃xxxx > 1) {
                        ☃xxxxxxxxx = ☃.p(☃.a(☃xxxxx, -☃xx, ☃xxxxxxx)).c();
                        if (☃xxxxxxxxx.t() == arm.a || ☃xxxxxxxxx == afi.d || ☃xxxxxxxxx == afi.aJ || ☃xxxxxxxxx == afi.aI) {
                           this.a(☃, ☃.a(☃xxxxx, -☃xx, ☃xxxxxxx), afi.cB.Q());
                        }
                     }
                  }
               }
            }
         }

         int ☃xx = ☃x - 1;
         if (☃xx < 0) {
            ☃xx = 0;
         } else if (☃xx > 1) {
            ☃xx = 1;
         }

         for (int ☃xxx = -☃xx; ☃xxx <= ☃xx; ☃xxx++) {
            for (int ☃xxxx = -☃xx; ☃xxxx <= ☃xx; ☃xxxx++) {
               cj ☃xxxxx = ☃.a(☃xxx, -1, ☃xxxx);
               int ☃xxxxxx = 50;
               if (Math.abs(☃xxx) == 1 && Math.abs(☃xxxx) == 1) {
                  ☃xxxxxx = ☃.nextInt(5);
               }

               while (☃xxxxx.o() > 50) {
                  afh ☃xxxxxxxx = ☃.p(☃xxxxx).c();
                  if (☃xxxxxxxx.t() != arm.a && ☃xxxxxxxx != afi.d && ☃xxxxxxxx != afi.aJ && ☃xxxxxxxx != afi.aI && ☃xxxxxxxx != afi.cB) {
                     break;
                  }

                  this.a(☃, ☃xxxxx, afi.cB.Q());
                  ☃xxxxx = ☃xxxxx.b();
                  if (--☃xxxxxx <= 0) {
                     ☃xxxxx = ☃xxxxx.c(☃.nextInt(5) + 1);
                     ☃xxxxxx = ☃.nextInt(5);
                  }
               }
            }
         }

         return true;
      }
   }
}
