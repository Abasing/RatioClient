import java.util.Random;

public class anz extends any {
   protected void a(long var1, int var3, int var4, ans var5, double var6, double var8, double var10) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, 1.0F + this.b.nextFloat() * 6.0F, 0.0F, 0.0F, -1, -1, 0.5);
   }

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
      double ☃ = ☃ * 16 + 8;
      double ☃x = ☃ * 16 + 8;
      float ☃xx = 0.0F;
      float ☃xxx = 0.0F;
      Random ☃xxxx = new Random(☃);
      if (☃ <= 0) {
         int ☃xxxxx = this.a * 16 - 16;
         ☃ = ☃xxxxx - ☃xxxx.nextInt(☃xxxxx / 4);
      }

      boolean ☃xxxxx = false;
      if (☃ == -1) {
         ☃ = ☃ / 2;
         ☃xxxxx = true;
      }

      int ☃xxxxxx = ☃xxxx.nextInt(☃ / 2) + ☃ / 4;

      for (boolean ☃xxxxxxx = ☃xxxx.nextInt(6) == 0; ☃ < ☃; ☃++) {
         double ☃xxxxxxxx = 1.5 + ns.a(☃ * (float) Math.PI / ☃) * ☃ * 1.0F;
         double ☃xxxxxxxxx = ☃xxxxxxxx * ☃;
         float ☃xxxxxxxxxx = ns.b(☃);
         float ☃xxxxxxxxxxx = ns.a(☃);
         ☃ += ns.b(☃) * ☃xxxxxxxxxx;
         ☃ += ☃xxxxxxxxxxx;
         ☃ += ns.a(☃) * ☃xxxxxxxxxx;
         if (☃xxxxxxx) {
            ☃ *= 0.92F;
         } else {
            ☃ *= 0.7F;
         }

         ☃ += ☃xxx * 0.1F;
         ☃ += ☃xx * 0.1F;
         ☃xxx *= 0.9F;
         ☃xx *= 0.75F;
         ☃xxx += (☃xxxx.nextFloat() - ☃xxxx.nextFloat()) * ☃xxxx.nextFloat() * 2.0F;
         ☃xx += (☃xxxx.nextFloat() - ☃xxxx.nextFloat()) * ☃xxxx.nextFloat() * 4.0F;
         if (!☃xxxxx && ☃ == ☃xxxxxx && ☃ > 1.0F) {
            this.a(☃xxxx.nextLong(), ☃, ☃, ☃, ☃, ☃, ☃, ☃xxxx.nextFloat() * 0.5F + 0.5F, ☃ - (float) (Math.PI / 2), ☃ / 3.0F, ☃, ☃, 1.0);
            this.a(☃xxxx.nextLong(), ☃, ☃, ☃, ☃, ☃, ☃, ☃xxxx.nextFloat() * 0.5F + 0.5F, ☃ + (float) (Math.PI / 2), ☃ / 3.0F, ☃, ☃, 1.0);
            return;
         }

         if (☃xxxxx || ☃xxxx.nextInt(4) != 0) {
            double ☃xxxxxxxxxxxx = ☃ - ☃;
            double ☃xxxxxxxxxxxxx = ☃ - ☃x;
            double ☃xxxxxxxxxxxxxx = ☃ - ☃;
            double ☃xxxxxxxxxxxxxxx = ☃ + 2.0F + 16.0F;
            if (☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxx * ☃xxxxxxxxxxxxx - ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx) {
               return;
            }

            if (!(☃ < ☃ - 16.0 - ☃xxxxxxxx * 2.0)
               && !(☃ < ☃x - 16.0 - ☃xxxxxxxx * 2.0)
               && !(☃ > ☃ + 16.0 + ☃xxxxxxxx * 2.0)
               && !(☃ > ☃x + 16.0 + ☃xxxxxxxx * 2.0)) {
               int ☃xxxxxxxxxxxxxxxx = ns.c(☃ - ☃xxxxxxxx) - ☃ * 16 - 1;
               int ☃xxxxxxxxxxxxxxxxx = ns.c(☃ + ☃xxxxxxxx) - ☃ * 16 + 1;
               int ☃xxxxxxxxxxxxxxxxxx = ns.c(☃ - ☃xxxxxxxxx) - 1;
               int ☃xxxxxxxxxxxxxxxxxxx = ns.c(☃ + ☃xxxxxxxxx) + 1;
               int ☃xxxxxxxxxxxxxxxxxxxx = ns.c(☃ - ☃xxxxxxxx) - ☃ * 16 - 1;
               int ☃xxxxxxxxxxxxxxxxxxxxx = ns.c(☃ + ☃xxxxxxxx) - ☃ * 16 + 1;
               if (☃xxxxxxxxxxxxxxxx < 0) {
                  ☃xxxxxxxxxxxxxxxx = 0;
               }

               if (☃xxxxxxxxxxxxxxxxx > 16) {
                  ☃xxxxxxxxxxxxxxxxx = 16;
               }

               if (☃xxxxxxxxxxxxxxxxxx < 1) {
                  ☃xxxxxxxxxxxxxxxxxx = 1;
               }

               if (☃xxxxxxxxxxxxxxxxxxx > 120) {
                  ☃xxxxxxxxxxxxxxxxxxx = 120;
               }

               if (☃xxxxxxxxxxxxxxxxxxxx < 0) {
                  ☃xxxxxxxxxxxxxxxxxxxx = 0;
               }

               if (☃xxxxxxxxxxxxxxxxxxxxx > 16) {
                  ☃xxxxxxxxxxxxxxxxxxxxx = 16;
               }

               boolean ☃xxxxxxxxxxxxxxxxxxxxxx = false;

               for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx;
                  !☃xxxxxxxxxxxxxxxxxxxxxx && ☃xxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxx++
               ) {
                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx;
                     !☃xxxxxxxxxxxxxxxxxxxxxx && ☃xxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx + 1;
                        !☃xxxxxxxxxxxxxxxxxxxxxx && ☃xxxxxxxxxxxxxxxxxxxxxxxxx >= ☃xxxxxxxxxxxxxxxxxx - 1;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxx--
                     ) {
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxxx >= 0 && ☃xxxxxxxxxxxxxxxxxxxxxxxxx < 128) {
                           alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx);
                           if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.k || ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.l) {
                              ☃xxxxxxxxxxxxxxxxxxxxxx = true;
                           }

                           if (☃xxxxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxx - 1
                              && ☃xxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxx
                              && ☃xxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxx - 1
                              && ☃xxxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxxxx
                              && ☃xxxxxxxxxxxxxxxxxxxxxxxx != ☃xxxxxxxxxxxxxxxxxxxxx - 1) {
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx;
                           }
                        }
                     }
                  }
               }

               if (!☃xxxxxxxxxxxxxxxxxxxxxx) {
                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16 + 0.5 - ☃) / ☃xxxxxxxx;

                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx++
                     ) {
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16 + 0.5 - ☃) / ☃xxxxxxxx;

                        for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx;
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxxxxx;
                           ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx--
                        ) {
                           double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 + 0.5 - ☃) / ☃xxxxxxxxx;
                           if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > -0.7
                              && ☃xxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxx
                                    + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                    + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                 < 1.0) {
                              alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx);
                              if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.aV
                                 || ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.d
                                 || ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.c) {
                                 ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.a.Q());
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
      int ☃ = this.b.nextInt(this.b.nextInt(this.b.nextInt(10) + 1) + 1);
      if (this.b.nextInt(5) != 0) {
         ☃ = 0;
      }

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         double ☃xx = ☃ * 16 + this.b.nextInt(16);
         double ☃xxx = this.b.nextInt(128);
         double ☃xxxx = ☃ * 16 + this.b.nextInt(16);
         int ☃xxxxx = 1;
         if (this.b.nextInt(4) == 0) {
            this.a(this.b.nextLong(), ☃, ☃, ☃, ☃xx, ☃xxx, ☃xxxx);
            ☃xxxxx += this.b.nextInt(4);
         }

         for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxxx; ☃xxxxxx++) {
            float ☃xxxxxxx = this.b.nextFloat() * (float) Math.PI * 2.0F;
            float ☃xxxxxxxx = (this.b.nextFloat() - 0.5F) * 2.0F / 8.0F;
            float ☃xxxxxxxxx = this.b.nextFloat() * 2.0F + this.b.nextFloat();
            this.a(this.b.nextLong(), ☃, ☃, ☃, ☃xx, ☃xxx, ☃xxxx, ☃xxxxxxxxx * 2.0F, ☃xxxxxxx, ☃xxxxxxxx, 0, 0, 0.5);
         }
      }
   }
}
