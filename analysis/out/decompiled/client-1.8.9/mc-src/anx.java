import com.google.common.base.Objects;
import java.util.Random;

public class anx extends any {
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
         if (!☃xxxxx && ☃ == ☃xxxxxx && ☃ > 1.0F && ☃ > 0) {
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

               if (☃xxxxxxxxxxxxxxxxxxx > 248) {
                  ☃xxxxxxxxxxxxxxxxxxx = 248;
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
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxxx >= 0 && ☃xxxxxxxxxxxxxxxxxxxxxxxxx < 256) {
                           alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx);
                           if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.i || ☃xxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.j) {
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
                  cj.a ☃xxxxxxxxxxxxxxxxxxxxxxx = new cj.a();

                  for (int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxxxxxxxxx++) {
                     double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16 + 0.5 - ☃) / ☃xxxxxxxx;

                     for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                     ) {
                        double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16 + 0.5 - ☃) / ☃xxxxxxxx;
                        boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                        if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 1.0
                           )
                         {
                           for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx;
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxxxxx;
                              ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx--
                           ) {
                              double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 + 0.5 - ☃) / ☃xxxxxxxxx;
                              if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > -0.7
                                 && ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                    < 1.0) {
                                 alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(
                                    ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                 );
                                 alz ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (alz)Objects.firstNonNull(
                                    ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx), afi.a.Q()
                                 );
                                 if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.c || ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.bw) {
                                    ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                                 }

                                 if (this.a(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)) {
                                    if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 < 10) {
                                       ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.l.Q());
                                    } else {
                                       ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.a.Q());
                                       if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.m) {
                                          ☃.a(
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxx,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.b(ajh.a) == ajh.a.b ? afi.cM.Q() : afi.A.Q()
                                          );
                                       }

                                       if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                          && ☃.a(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx).c() == afi.d) {
                                          ☃xxxxxxxxxxxxxxxxxxxxxxx.c(☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16, 0, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃ * 16);
                                          ☃.a(
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxx,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1,
                                             ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             this.c.b(☃xxxxxxxxxxxxxxxxxxxxxxx).ak.c().Q()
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

   protected boolean a(alz var1, alz var2) {
      if (☃.c() == afi.b) {
         return true;
      } else if (☃.c() == afi.d) {
         return true;
      } else if (☃.c() == afi.c) {
         return true;
      } else if (☃.c() == afi.cz) {
         return true;
      } else if (☃.c() == afi.cu) {
         return true;
      } else if (☃.c() == afi.A) {
         return true;
      } else if (☃.c() == afi.cM) {
         return true;
      } else if (☃.c() == afi.bw) {
         return true;
      } else {
         return ☃.c() == afi.aH ? true : (☃.c() == afi.m || ☃.c() == afi.n) && ☃.c().t() != arm.h;
      }
   }

   @Override
   protected void a(adm var1, int var2, int var3, int var4, int var5, ans var6) {
      int ☃ = this.b.nextInt(this.b.nextInt(this.b.nextInt(15) + 1) + 1);
      if (this.b.nextInt(7) != 0) {
         ☃ = 0;
      }

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         double ☃xx = ☃ * 16 + this.b.nextInt(16);
         double ☃xxx = this.b.nextInt(this.b.nextInt(120) + 8);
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
            if (this.b.nextInt(10) == 0) {
               ☃xxxxxxxxx *= this.b.nextFloat() * this.b.nextFloat() * 3.0F + 1.0F;
            }

            this.a(this.b.nextLong(), ☃, ☃, ☃, ☃xx, ☃xxx, ☃xxxx, ☃xxxxxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 0, 0, 1.0);
         }
      }
   }
}
