import java.util.Random;

public abstract class ahs extends akg {
   public static final amk a = amk.a("decayable");
   public static final amk b = amk.a("check_decay");
   int[] N;
   protected int O;
   protected boolean P;

   public ahs() {
      super(arm.j, false);
      this.a(true);
      this.a(yz.c);
      this.c(0.2F);
      this.e(1);
      this.a(h);
   }

   @Override
   public int H() {
      return adj.a(0.5, 1.0);
   }

   @Override
   public int h(alz var1) {
      return adj.c();
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return aea.b(snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      int snowman = 1;
      int snowmanx = snowman + 1;
      int snowmanxx = snowman.n();
      int snowmanxxx = snowman.o();
      int snowmanxxxx = snowman.p();
      if (snowman.a(new cj(snowmanxx - snowmanx, snowmanxxx - snowmanx, snowmanxxxx - snowmanx), new cj(snowmanxx + snowmanx, snowmanxxx + snowmanx, snowmanxxxx + snowmanx))) {
         for (int snowmanxxxxx = -snowman; snowmanxxxxx <= snowman; snowmanxxxxx++) {
            for (int snowmanxxxxxx = -snowman; snowmanxxxxxx <= snowman; snowmanxxxxxx++) {
               for (int snowmanxxxxxxx = -snowman; snowmanxxxxxxx <= snowman; snowmanxxxxxxx++) {
                  cj snowmanxxxxxxxx = snowman.a(snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
                  alz snowmanxxxxxxxxx = snowman.p(snowmanxxxxxxxx);
                  if (snowmanxxxxxxxxx.c().t() == arm.j && !snowmanxxxxxxxxx.b(b)) {
                     snowman.a(snowmanxxxxxxxx, snowmanxxxxxxxxx.a(b, true), 4);
                  }
               }
            }
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         if (snowman.b(b) && snowman.b(a)) {
            int snowman = 4;
            int snowmanx = snowman + 1;
            int snowmanxx = snowman.n();
            int snowmanxxx = snowman.o();
            int snowmanxxxx = snowman.p();
            int snowmanxxxxx = 32;
            int snowmanxxxxxx = snowmanxxxxx * snowmanxxxxx;
            int snowmanxxxxxxx = snowmanxxxxx / 2;
            if (this.N == null) {
               this.N = new int[snowmanxxxxx * snowmanxxxxx * snowmanxxxxx];
            }

            if (snowman.a(new cj(snowmanxx - snowmanx, snowmanxxx - snowmanx, snowmanxxxx - snowmanx), new cj(snowmanxx + snowmanx, snowmanxxx + snowmanx, snowmanxxxx + snowmanx))) {
               cj.a snowmanxxxxxxxx = new cj.a();

               for (int snowmanxxxxxxxxx = -snowman; snowmanxxxxxxxxx <= snowman; snowmanxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxx = -snowman; snowmanxxxxxxxxxx <= snowman; snowmanxxxxxxxxxx++) {
                     for (int snowmanxxxxxxxxxxx = -snowman; snowmanxxxxxxxxxxx <= snowman; snowmanxxxxxxxxxxx++) {
                        afh snowmanxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxx.c(snowmanxx + snowmanxxxxxxxxx, snowmanxxx + snowmanxxxxxxxxxx, snowmanxxxx + snowmanxxxxxxxxxxx)).c();
                        if (snowmanxxxxxxxxxxxx != afi.r && snowmanxxxxxxxxxxxx != afi.s) {
                           if (snowmanxxxxxxxxxxxx.t() == arm.j) {
                              this.N[(snowmanxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxx + snowmanxxxxxxx] = -2;
                           } else {
                              this.N[(snowmanxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxx + snowmanxxxxxxx] = -1;
                           }
                        } else {
                           this.N[(snowmanxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxx + snowmanxxxxxxx] = 0;
                        }
                     }
                  }
               }

               for (int snowmanxxxxxxxxx = 1; snowmanxxxxxxxxx <= 4; snowmanxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxx = -snowman; snowmanxxxxxxxxxx <= snowman; snowmanxxxxxxxxxx++) {
                     for (int snowmanxxxxxxxxxxxx = -snowman; snowmanxxxxxxxxxxxx <= snowman; snowmanxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxx = -snowman; snowmanxxxxxxxxxxxxx <= snowman; snowmanxxxxxxxxxxxxx++) {
                           if (this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] == snowmanxxxxxxxxx - 1) {
                              if (this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx - 1) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] == -2) {
                                 this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx - 1) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] = snowmanxxxxxxxxx;
                              }

                              if (this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx + 1) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] == -2) {
                                 this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx + 1) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] = snowmanxxxxxxxxx;
                              }

                              if (this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx - 1) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] == -2) {
                                 this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx - 1) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] = snowmanxxxxxxxxx;
                              }

                              if (this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx + 1) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] == -2) {
                                 this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx + 1) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx] = snowmanxxxxxxxxx;
                              }

                              if (this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + (snowmanxxxxxxxxxxxxx + snowmanxxxxxxx - 1)] == -2) {
                                 this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + (snowmanxxxxxxxxxxxxx + snowmanxxxxxxx - 1)] = snowmanxxxxxxxxx;
                              }

                              if (this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx + 1] == -2) {
                                 this.N[(snowmanxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxxx + (snowmanxxxxxxxxxxxx + snowmanxxxxxxx) * snowmanxxxxx + snowmanxxxxxxxxxxxxx + snowmanxxxxxxx + 1] = snowmanxxxxxxxxx;
                              }
                           }
                        }
                     }
                  }
               }
            }

            int snowmanxxxxxxxx = this.N[snowmanxxxxxxx * snowmanxxxxxx + snowmanxxxxxxx * snowmanxxxxx + snowmanxxxxxxx];
            if (snowmanxxxxxxxx >= 0) {
               snowman.a(snowman, snowman.a(b, false), 4);
            } else {
               this.e(snowman, snowman);
            }
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.C(snowman.a()) && !adm.a(snowman, snowman.b()) && snowman.nextInt(15) == 1) {
         double snowman = snowman.n() + snowman.nextFloat();
         double snowmanx = snowman.o() - 0.05;
         double snowmanxx = snowman.p() + snowman.nextFloat();
         snowman.a(cy.s, snowman, snowmanx, snowmanxx, 0.0, 0.0, 0.0);
      }
   }

   private void e(adm var1, cj var2) {
      this.b(snowman, snowman, snowman.p(snowman), 0);
      snowman.g(snowman);
   }

   @Override
   public int a(Random var1) {
      return snowman.nextInt(20) == 0 ? 1 : 0;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.g);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!snowman.D) {
         int snowman = this.d(snowman);
         if (snowman > 0) {
            snowman -= 2 << snowman;
            if (snowman < 10) {
               snowman = 10;
            }
         }

         if (snowman.s.nextInt(snowman) == 0) {
            zw snowmanx = this.a(snowman, snowman.s, snowman);
            a(snowman, snowman, new zx(snowmanx, 1, this.a(snowman)));
         }

         snowman = 200;
         if (snowman > 0) {
            snowman -= 10 << snowman;
            if (snowman < 40) {
               snowman = 40;
            }
         }

         this.a(snowman, snowman, snowman, snowman);
      }
   }

   protected void a(adm var1, cj var2, alz var3, int var4) {
   }

   protected int d(alz var1) {
      return 20;
   }

   @Override
   public boolean c() {
      return !this.R;
   }

   public void b(boolean var1) {
      this.P = snowman;
      this.R = snowman;
      this.O = snowman ? 0 : 1;
   }

   @Override
   public adf m() {
      return this.P ? adf.b : adf.a;
   }

   @Override
   public boolean w() {
      return false;
   }

   public abstract aio.a b(int var1);
}
