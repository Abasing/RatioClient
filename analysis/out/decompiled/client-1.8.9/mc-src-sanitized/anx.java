import com.google.common.base.Objects;
import java.util.Random;

public class anx extends any {
   protected void a(long var1, int var3, int var4, ans var5, double var6, double var8, double var10) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, 1.0F + this.b.nextFloat() * 6.0F, 0.0F, 0.0F, -1, -1, 0.5);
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
      double snowman = snowman * 16 + 8;
      double snowmanx = snowman * 16 + 8;
      float snowmanxx = 0.0F;
      float snowmanxxx = 0.0F;
      Random snowmanxxxx = new Random(snowman);
      if (snowman <= 0) {
         int snowmanxxxxx = this.a * 16 - 16;
         snowman = snowmanxxxxx - snowmanxxxx.nextInt(snowmanxxxxx / 4);
      }

      boolean snowmanxxxxx = false;
      if (snowman == -1) {
         snowman = snowman / 2;
         snowmanxxxxx = true;
      }

      int snowmanxxxxxx = snowmanxxxx.nextInt(snowman / 2) + snowman / 4;

      for (boolean snowmanxxxxxxx = snowmanxxxx.nextInt(6) == 0; snowman < snowman; snowman++) {
         double snowmanxxxxxxxx = 1.5 + ns.a(snowman * (float) Math.PI / snowman) * snowman * 1.0F;
         double snowmanxxxxxxxxx = snowmanxxxxxxxx * snowman;
         float snowmanxxxxxxxxxx = ns.b(snowman);
         float snowmanxxxxxxxxxxx = ns.a(snowman);
         snowman += ns.b(snowman) * snowmanxxxxxxxxxx;
         snowman += snowmanxxxxxxxxxxx;
         snowman += ns.a(snowman) * snowmanxxxxxxxxxx;
         if (snowmanxxxxxxx) {
            snowman *= 0.92F;
         } else {
            snowman *= 0.7F;
         }

         snowman += snowmanxxx * 0.1F;
         snowman += snowmanxx * 0.1F;
         snowmanxxx *= 0.9F;
         snowmanxx *= 0.75F;
         snowmanxxx += (snowmanxxxx.nextFloat() - snowmanxxxx.nextFloat()) * snowmanxxxx.nextFloat() * 2.0F;
         snowmanxx += (snowmanxxxx.nextFloat() - snowmanxxxx.nextFloat()) * snowmanxxxx.nextFloat() * 4.0F;
         if (!snowmanxxxxx && snowman == snowmanxxxxxx && snowman > 1.0F && snowman > 0) {
            this.a(snowmanxxxx.nextLong(), snowman, snowman, snowman, snowman, snowman, snowman, snowmanxxxx.nextFloat() * 0.5F + 0.5F, snowman - (float) (Math.PI / 2), snowman / 3.0F, snowman, snowman, 1.0);
            this.a(snowmanxxxx.nextLong(), snowman, snowman, snowman, snowman, snowman, snowman, snowmanxxxx.nextFloat() * 0.5F + 0.5F, snowman + (float) (Math.PI / 2), snowman / 3.0F, snowman, snowman, 1.0);
            return;
         }

         if (snowmanxxxxx || snowmanxxxx.nextInt(4) != 0) {
            double snowmanxxxxxxxxxxxx = snowman - snowman;
            double snowmanxxxxxxxxxxxxx = snowman - snowmanx;
            double snowmanxxxxxxxxxxxxxx = snowman - snowman;
            double snowmanxxxxxxxxxxxxxxx = snowman + 2.0F + 16.0F;
            if (snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx) {
               return;
            }

            if (!(snowman < snowman - 16.0 - snowmanxxxxxxxx * 2.0)
               && !(snowman < snowmanx - 16.0 - snowmanxxxxxxxx * 2.0)
               && !(snowman > snowman + 16.0 + snowmanxxxxxxxx * 2.0)
               && !(snowman > snowmanx + 16.0 + snowmanxxxxxxxx * 2.0)) {
               int snowmanxxxxxxxxxxxxxxxx = ns.c(snowman - snowmanxxxxxxxx) - snowman * 16 - 1;
               int snowmanxxxxxxxxxxxxxxxxx = ns.c(snowman + snowmanxxxxxxxx) - snowman * 16 + 1;
               int snowmanxxxxxxxxxxxxxxxxxx = ns.c(snowman - snowmanxxxxxxxxx) - 1;
               int snowmanxxxxxxxxxxxxxxxxxxx = ns.c(snowman + snowmanxxxxxxxxx) + 1;
               int snowmanxxxxxxxxxxxxxxxxxxxx = ns.c(snowman - snowmanxxxxxxxx) - snowman * 16 - 1;
               int snowmanxxxxxxxxxxxxxxxxxxxxx = ns.c(snowman + snowmanxxxxxxxx) - snowman * 16 + 1;
               if (snowmanxxxxxxxxxxxxxxxx < 0) {
                  snowmanxxxxxxxxxxxxxxxx = 0;
               }

               if (snowmanxxxxxxxxxxxxxxxxx > 16) {
                  snowmanxxxxxxxxxxxxxxxxx = 16;
               }

               if (snowmanxxxxxxxxxxxxxxxxxx < 1) {
                  snowmanxxxxxxxxxxxxxxxxxx = 1;
               }

               if (snowmanxxxxxxxxxxxxxxxxxxx > 248) {
                  snowmanxxxxxxxxxxxxxxxxxxx = 248;
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxx < 0) {
                  snowmanxxxxxxxxxxxxxxxxxxxx = 0;
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxx > 16) {
                  snowmanxxxxxxxxxxxxxxxxxxxxx = 16;
               }

               boolean snowmanxxxxxxxxxxxxxxxxxxxxxx = false;

               for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx;
                  !snowmanxxxxxxxxxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxxxxxxxxxxx++
               ) {
                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx;
                     !snowmanxxxxxxxxxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxx++
                  ) {
                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx + 1;
                        !snowmanxxxxxxxxxxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxxxxxxxxxxxxxx >= snowmanxxxxxxxxxxxxxxxxxx - 1;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxx--
                     ) {
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxxxxxxxxxxxxxxxx < 256) {
                           alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx);
                           if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.i || snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.j) {
                              snowmanxxxxxxxxxxxxxxxxxxxxxx = true;
                           }

                           if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxx - 1
                              && snowmanxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxx
                              && snowmanxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxx - 1
                              && snowmanxxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxxxx
                              && snowmanxxxxxxxxxxxxxxxxxxxxxxxx != snowmanxxxxxxxxxxxxxxxxxxxxx - 1) {
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx;
                           }
                        }
                     }
                  }
               }

               if (!snowmanxxxxxxxxxxxxxxxxxxxxxx) {
                  cj.a snowmanxxxxxxxxxxxxxxxxxxxxxxx = new cj.a();

                  for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxxxxxxxxx++) {
                     double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16 + 0.5 - snowman) / snowmanxxxxxxxx;

                     for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
                     ) {
                        double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16 + 0.5 - snowman) / snowmanxxxxxxxx;
                        boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
                        if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 1.0
                           )
                         {
                           for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx;
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxxxxx;
                              snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx--
                           ) {
                              double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 + 0.5 - snowman) / snowmanxxxxxxxxx;
                              if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > -0.7
                                 && snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                       + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                    < 1.0) {
                                 alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.a(
                                    snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                 );
                                 alz snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (alz)Objects.firstNonNull(
                                    snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx), afi.a.Q()
                                 );
                                 if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.c || snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.bw) {
                                    snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                                 }

                                 if (this.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx)) {
                                    if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1 < 10) {
                                       snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.l.Q());
                                    } else {
                                       snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, afi.a.Q());
                                       if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.c() == afi.m) {
                                          snowman.a(
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 1,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.b(ajh.a) == ajh.a.b ? afi.cM.Q() : afi.A.Q()
                                          );
                                       }

                                       if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                                          && snowman.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx).c() == afi.d) {
                                          snowmanxxxxxxxxxxxxxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16, 0, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowman * 16);
                                          snowman.a(
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxx,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 1,
                                             snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                                             this.c.b(snowmanxxxxxxxxxxxxxxxxxxxxxxx).ak.c().Q()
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

   protected boolean a(alz var1, alz var2) {
      if (snowman.c() == afi.b) {
         return true;
      } else if (snowman.c() == afi.d) {
         return true;
      } else if (snowman.c() == afi.c) {
         return true;
      } else if (snowman.c() == afi.cz) {
         return true;
      } else if (snowman.c() == afi.cu) {
         return true;
      } else if (snowman.c() == afi.A) {
         return true;
      } else if (snowman.c() == afi.cM) {
         return true;
      } else if (snowman.c() == afi.bw) {
         return true;
      } else {
         return snowman.c() == afi.aH ? true : (snowman.c() == afi.m || snowman.c() == afi.n) && snowman.c().t() != arm.h;
      }
   }

   @Override
   protected void a(adm var1, int var2, int var3, int var4, int var5, ans var6) {
      int snowman = this.b.nextInt(this.b.nextInt(this.b.nextInt(15) + 1) + 1);
      if (this.b.nextInt(7) != 0) {
         snowman = 0;
      }

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         double snowmanxx = snowman * 16 + this.b.nextInt(16);
         double snowmanxxx = this.b.nextInt(this.b.nextInt(120) + 8);
         double snowmanxxxx = snowman * 16 + this.b.nextInt(16);
         int snowmanxxxxx = 1;
         if (this.b.nextInt(4) == 0) {
            this.a(this.b.nextLong(), snowman, snowman, snowman, snowmanxx, snowmanxxx, snowmanxxxx);
            snowmanxxxxx += this.b.nextInt(4);
         }

         for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxxx; snowmanxxxxxx++) {
            float snowmanxxxxxxx = this.b.nextFloat() * (float) Math.PI * 2.0F;
            float snowmanxxxxxxxx = (this.b.nextFloat() - 0.5F) * 2.0F / 8.0F;
            float snowmanxxxxxxxxx = this.b.nextFloat() * 2.0F + this.b.nextFloat();
            if (this.b.nextInt(10) == 0) {
               snowmanxxxxxxxxx *= this.b.nextFloat() * this.b.nextFloat() * 3.0F + 1.0F;
            }

            this.a(this.b.nextLong(), snowman, snowman, snowman, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 0, 0, 1.0);
         }
      }
   }
}
