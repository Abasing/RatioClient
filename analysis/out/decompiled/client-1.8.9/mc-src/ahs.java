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
      return aea.b(☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      int ☃ = 1;
      int ☃x = ☃ + 1;
      int ☃xx = ☃.n();
      int ☃xxx = ☃.o();
      int ☃xxxx = ☃.p();
      if (☃.a(new cj(☃xx - ☃x, ☃xxx - ☃x, ☃xxxx - ☃x), new cj(☃xx + ☃x, ☃xxx + ☃x, ☃xxxx + ☃x))) {
         for (int ☃xxxxx = -☃; ☃xxxxx <= ☃; ☃xxxxx++) {
            for (int ☃xxxxxx = -☃; ☃xxxxxx <= ☃; ☃xxxxxx++) {
               for (int ☃xxxxxxx = -☃; ☃xxxxxxx <= ☃; ☃xxxxxxx++) {
                  cj ☃xxxxxxxx = ☃.a(☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
                  alz ☃xxxxxxxxx = ☃.p(☃xxxxxxxx);
                  if (☃xxxxxxxxx.c().t() == arm.j && !☃xxxxxxxxx.b(b)) {
                     ☃.a(☃xxxxxxxx, ☃xxxxxxxxx.a(b, true), 4);
                  }
               }
            }
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         if (☃.b(b) && ☃.b(a)) {
            int ☃ = 4;
            int ☃x = ☃ + 1;
            int ☃xx = ☃.n();
            int ☃xxx = ☃.o();
            int ☃xxxx = ☃.p();
            int ☃xxxxx = 32;
            int ☃xxxxxx = ☃xxxxx * ☃xxxxx;
            int ☃xxxxxxx = ☃xxxxx / 2;
            if (this.N == null) {
               this.N = new int[☃xxxxx * ☃xxxxx * ☃xxxxx];
            }

            if (☃.a(new cj(☃xx - ☃x, ☃xxx - ☃x, ☃xxxx - ☃x), new cj(☃xx + ☃x, ☃xxx + ☃x, ☃xxxx + ☃x))) {
               cj.a ☃xxxxxxxx = new cj.a();

               for (int ☃xxxxxxxxx = -☃; ☃xxxxxxxxx <= ☃; ☃xxxxxxxxx++) {
                  for (int ☃xxxxxxxxxx = -☃; ☃xxxxxxxxxx <= ☃; ☃xxxxxxxxxx++) {
                     for (int ☃xxxxxxxxxxx = -☃; ☃xxxxxxxxxxx <= ☃; ☃xxxxxxxxxxx++) {
                        afh ☃xxxxxxxxxxxx = ☃.p(☃xxxxxxxx.c(☃xx + ☃xxxxxxxxx, ☃xxx + ☃xxxxxxxxxx, ☃xxxx + ☃xxxxxxxxxxx)).c();
                        if (☃xxxxxxxxxxxx != afi.r && ☃xxxxxxxxxxxx != afi.s) {
                           if (☃xxxxxxxxxxxx.t() == arm.j) {
                              this.N[(☃xxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxx + ☃xxxxxxx] = -2;
                           } else {
                              this.N[(☃xxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxx + ☃xxxxxxx] = -1;
                           }
                        } else {
                           this.N[(☃xxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxx + ☃xxxxxxx] = 0;
                        }
                     }
                  }
               }

               for (int ☃xxxxxxxxx = 1; ☃xxxxxxxxx <= 4; ☃xxxxxxxxx++) {
                  for (int ☃xxxxxxxxxx = -☃; ☃xxxxxxxxxx <= ☃; ☃xxxxxxxxxx++) {
                     for (int ☃xxxxxxxxxxxx = -☃; ☃xxxxxxxxxxxx <= ☃; ☃xxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxx = -☃; ☃xxxxxxxxxxxxx <= ☃; ☃xxxxxxxxxxxxx++) {
                           if (this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] == ☃xxxxxxxxx - 1) {
                              if (this.N[(☃xxxxxxxxxx + ☃xxxxxxx - 1) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] == -2) {
                                 this.N[(☃xxxxxxxxxx + ☃xxxxxxx - 1) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] = ☃xxxxxxxxx;
                              }

                              if (this.N[(☃xxxxxxxxxx + ☃xxxxxxx + 1) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] == -2) {
                                 this.N[(☃xxxxxxxxxx + ☃xxxxxxx + 1) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] = ☃xxxxxxxxx;
                              }

                              if (this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx - 1) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] == -2) {
                                 this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx - 1) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] = ☃xxxxxxxxx;
                              }

                              if (this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx + 1) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] == -2) {
                                 this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx + 1) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx] = ☃xxxxxxxxx;
                              }

                              if (this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + (☃xxxxxxxxxxxxx + ☃xxxxxxx - 1)] == -2) {
                                 this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + (☃xxxxxxxxxxxxx + ☃xxxxxxx - 1)] = ☃xxxxxxxxx;
                              }

                              if (this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx + 1] == -2) {
                                 this.N[(☃xxxxxxxxxx + ☃xxxxxxx) * ☃xxxxxx + (☃xxxxxxxxxxxx + ☃xxxxxxx) * ☃xxxxx + ☃xxxxxxxxxxxxx + ☃xxxxxxx + 1] = ☃xxxxxxxxx;
                              }
                           }
                        }
                     }
                  }
               }
            }

            int ☃xxxxxxxx = this.N[☃xxxxxxx * ☃xxxxxx + ☃xxxxxxx * ☃xxxxx + ☃xxxxxxx];
            if (☃xxxxxxxx >= 0) {
               ☃.a(☃, ☃.a(b, false), 4);
            } else {
               this.e(☃, ☃);
            }
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (☃.C(☃.a()) && !adm.a(☃, ☃.b()) && ☃.nextInt(15) == 1) {
         double ☃ = ☃.n() + ☃.nextFloat();
         double ☃x = ☃.o() - 0.05;
         double ☃xx = ☃.p() + ☃.nextFloat();
         ☃.a(cy.s, ☃, ☃x, ☃xx, 0.0, 0.0, 0.0);
      }
   }

   private void e(adm var1, cj var2) {
      this.b(☃, ☃, ☃.p(☃), 0);
      ☃.g(☃);
   }

   @Override
   public int a(Random var1) {
      return ☃.nextInt(20) == 0 ? 1 : 0;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.g);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, float var4, int var5) {
      if (!☃.D) {
         int ☃ = this.d(☃);
         if (☃ > 0) {
            ☃ -= 2 << ☃;
            if (☃ < 10) {
               ☃ = 10;
            }
         }

         if (☃.s.nextInt(☃) == 0) {
            zw ☃x = this.a(☃, ☃.s, ☃);
            a(☃, ☃, new zx(☃x, 1, this.a(☃)));
         }

         ☃ = 200;
         if (☃ > 0) {
            ☃ -= 10 << ☃;
            if (☃ < 40) {
               ☃ = 40;
            }
         }

         this.a(☃, ☃, ☃, ☃);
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
      this.P = ☃;
      this.R = ☃;
      this.O = ☃ ? 0 : 1;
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
