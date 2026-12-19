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
      Random ☃ = new Random(☃);
      double ☃x = ☃ * 16 + 8;
      double ☃xx = ☃ * 16 + 8;
      float ☃xxx = 0.0F;
      float ☃xxxx = 0.0F;
      if (☃ <= 0) {
         int ☃xxxxx = this.a * 16 - 16;
         ☃ = ☃xxxxx - ☃.nextInt(☃xxxxx / 4);
      }

      boolean ☃xxxxx = false;
      if (☃ == -1) {
         ☃ = ☃ / 2;
         ☃xxxxx = true;
      }

      float ☃xxxxxx = 1.0F;

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < 256; ☃xxxxxxx++) {
         if (☃xxxxxxx == 0 || ☃.nextInt(3) == 0) {
            ☃xxxxxx = 1.0F + ☃.nextFloat() * ☃.nextFloat() * 1.0F;
         }

         this.d[☃xxxxxxx] = ☃xxxxxx * ☃xxxxxx;
      }

      for (; ☃ < ☃; ☃++) {
         double ☃xxxxxxx = 1.5 + ns.a(☃ * (float) Math.PI / ☃) * ☃ * 1.0F;
         double ☃xxxxxxxx = ☃xxxxxxx * ☃;
         ☃xxxxxxx *= ☃.nextFloat() * 0.25 + 0.75;
         ☃xxxxxxxx *= ☃.nextFloat() * 0.25 + 0.75;
         float ☃xxxxxxxxx = ns.b(☃);
         float ☃xxxxxxxxxx = ns.a(☃);
         ☃ += ns.b(☃) * ☃xxxxxxxxx;
         ☃ += ☃xxxxxxxxxx;
         ☃ += ns.a(☃) * ☃xxxxxxxxx;
         ☃ *= 0.7F;
         ☃ += ☃xxxx * 0.05F;
         ☃ += ☃xxx * 0.05F;
         ☃xxxx *= 0.8F;
         ☃xxx *= 0.5F;
         ☃xxxx += (☃.nextFloat() - ☃.nextFloat()) * ☃.nextFloat() * 2.0F;
         ☃xxx += (☃.nextFloat() - ☃.nextFloat()) * ☃.nextFloat() * 4.0F;
         if (☃xxxxx || ☃.nextInt(4) != 0) {
            double ☃xxxxxxxxxxx = ☃ - ☃x;
            double ☃xxxxxxxxxxxx = ☃ - ☃xx;
            double ☃xxxxxxxxxxxxx = ☃ - ☃;
            double ☃xxxxxxxxxxxxxx = ☃ + 2.0F + 16.0F;
            if (☃xxxxxxxxxxx * ☃xxxxxxxxxxx + ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx - ☃xxxxxxxxxxxxx * ☃xxxxxxxxxxxxx > ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx) {
               return;
            }

            if (!(☃ < ☃x - 16.0 - ☃xxxxxxx * 2.0)
               && !(☃ < ☃xx - 16.0 - ☃xxxxxxx * 2.0)
               && !(☃ > ☃x + 16.0 + ☃xxxxxxx * 2.0)
               && !(☃ > ☃xx + 16.0 + ☃xxxxxxx * 2.0)) {
               int ☃xxxxxxxxxxxxxxx = ns.c(☃ - ☃xxxxxxx) - ☃ * 16 - 1;
               int ☃xxxxxxxxxxxxxxxx = ns.c(☃ + ☃xxxxxxx) - ☃ * 16 + 1;
               int ☃xxxxxxxxxxxxxxxxx = ns.c(☃ - ☃xxxxxxxx) - 1;
               int ☃xxxxxxxxxxxxxxxxxx = ns.c(☃ + ☃xxxxxxxx) + 1;
               int ☃xxxxxxxxxxxxxxxxxxx = ns.c(☃ - ☃xxxxxxx) - ☃ * 16 - 1;
               int ☃xxxxxxxxxxxxxxxxxxxx = ns.c(☃ + ☃xxxxxxx) - ☃ * 16 + 1;
               if (☃xxxxxxxxxxxxxxx < 0) {
                  ☃xxxxxxxxxxxxxxx = 0;
               }

               if (☃xxxxxxxxxxxxxxxx > 16) {
                  ☃xxxxxxxxxxxxxxxx = 16;
               }

               if (☃xxxxxxxxxxxxxxxxx < 1) {
                  ☃xxxxxxxxxxxxxxxxx = 1;
               }

               if (☃xxxxxxxxxxxxxxxxxx > 248) {
                  ☃xxxxxxxxxxxxxxxxxx = 248;
               }

               if (☃xxxxxxxxxxxxxxxxxxx < 0) {
                  ☃xxxxxxxxxxxxxxxxxxx = 0;
               }

               if (☃xxxxxxxxxxxxxxxxxxxx > 16) {
                  ☃xxxxxxxxxxxxxxxxxxxx = 16;
               }

               boolean ☃xxxxxxxxxxxxxxxxxxxxx = false;

               for (int ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx;
                  !☃xxxxxxxxxxxxxxxxxxxxx && ☃xxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxx++
               ) {
                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx;
                     !☃xxxxxxxxxxxxxxxxxxxxx && ☃xxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx + 1;
                        !☃xxxxxxxxxxxxxxxxxxxxx && ☃xxxxxxxxxxxxxxxxxxxxxxxx >= ☃xxxxxxxxxxxxxxxxx - 1;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxx--
                     ) {
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxx >= 0 && ☃xxxxxxxxxxxxxxxxxxxxxxxx < 256) {
                           alz ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx);
                           if (☃xxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.i || ☃xxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.j) {
                              ☃xxxxxxxxxxxxxxxxxxxxx = true;
                           }

                           if (☃xxxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxx - 1
                              && ☃xxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxx
                              && ☃xxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxx - 1
                              && ☃xxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxxx
                              && ☃xxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxxxx - 1) {
                              ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx;
                           }
                        }
                     }
                  }
               }

               if (!☃xxxxxxxxxxxxxxxxxxxxx) {
                  cj.a ☃xxxxxxxxxxxxxxxxxxxxxx = new cj.a();

                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16 + 0.5 - ☃) / ☃xxxxxxx;

                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx++
                     ) {
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16 + 0.5 - ☃) / ☃xxxxxxx;
                        boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx < 1.0) {
                           for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx;
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxxxx;
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx--
                           ) {
                              double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 + 0.5 - ☃) / ☃xxxxxxxx;
                              if ((☃xxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx)
                                       * this.d[☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1]
                                    + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx / 6.0
                                 < 1.0) {
                                 alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(
                                    ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx
                                 );
                                 if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.c) {
                                    ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                                 }

                                 if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.b
                                    || ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.d
                                    || ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.c) {
                                    if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 < 10) {
                                       ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.k.Q());
                                    } else {
                                       ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.a.Q());
                                       if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                          && ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx).c() == afi.d) {
                                          ☃xxxxxxxxxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16, 0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16);
                                          ☃.a(
                                             ☃xxxxxxxxxxxxxxxxxxxxxxx,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             this.c.b(☃xxxxxxxxxxxxxxxxxxxxxx).ak
                                          );
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (☃xxxxx) {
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
         double ☃ = ☃ * 16 + this.b.nextInt(16);
         double ☃x = this.b.nextInt(this.b.nextInt(40) + 8) + 20;
         double ☃xx = ☃ * 16 + this.b.nextInt(16);
         int ☃xxx = 1;

         for (int ☃xxxx = 0; ☃xxxx < ☃xxx; ☃xxxx++) {
            float ☃xxxxx = this.b.nextFloat() * (float) Math.PI * 2.0F;
            float ☃xxxxxx = (this.b.nextFloat() - 0.5F) * 2.0F / 8.0F;
            float ☃xxxxxxx = (this.b.nextFloat() * 2.0F + this.b.nextFloat()) * 2.0F;
            this.a(this.b.nextLong(), ☃, ☃, ☃, ☃, ☃x, ☃xx, ☃xxxxxxx, ☃xxxxx, ☃xxxxxx, 0, 0, 3.0);
         }
      }
   }
}
