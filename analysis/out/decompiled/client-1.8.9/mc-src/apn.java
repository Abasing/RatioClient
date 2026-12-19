import java.util.Random;

public class apn extends aoh {
   private static final alz a = afi.s.Q().a(aig.b, aio.a.f);
   private static final alz b = afi.u.Q().a(aif.Q, aio.a.f).a(ahs.b, false);

   public apn(boolean var1) {
      super(☃);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = ☃.nextInt(3) + ☃.nextInt(2) + 6;
      int ☃x = ☃.n();
      int ☃xx = ☃.o();
      int ☃xxx = ☃.p();
      if (☃xx >= 1 && ☃xx + ☃ + 1 < 256) {
         cj ☃xxxx = ☃.b();
         afh ☃xxxxx = ☃.p(☃xxxx).c();
         if (☃xxxxx != afi.c && ☃xxxxx != afi.d) {
            return false;
         } else if (!this.a(☃, ☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃xxxx);
            this.a(☃, ☃xxxx.f());
            this.a(☃, ☃xxxx.d());
            this.a(☃, ☃xxxx.d().f());
            cq ☃xxxxxx = cq.c.a.a(☃);
            int ☃xxxxxxx = ☃ - ☃.nextInt(4);
            int ☃xxxxxxxx = 2 - ☃.nextInt(3);
            int ☃xxxxxxxxx = ☃x;
            int ☃xxxxxxxxxx = ☃xxx;
            int ☃xxxxxxxxxxx = ☃xx + ☃ - 1;

            for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃; ☃xxxxxxxxxxxx++) {
               if (☃xxxxxxxxxxxx >= ☃xxxxxxx && ☃xxxxxxxx > 0) {
                  ☃xxxxxxxxx += ☃xxxxxx.g();
                  ☃xxxxxxxxxx += ☃xxxxxx.i();
                  ☃xxxxxxxx--;
               }

               int ☃xxxxxxxxxxxxx = ☃xx + ☃xxxxxxxxxxxx;
               cj ☃xxxxxxxxxxxxxx = new cj(☃xxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxx);
               arm ☃xxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxx).c().t();
               if (☃xxxxxxxxxxxxxxx == arm.a || ☃xxxxxxxxxxxxxxx == arm.j) {
                  this.b(☃, ☃xxxxxxxxxxxxxx);
                  this.b(☃, ☃xxxxxxxxxxxxxx.f());
                  this.b(☃, ☃xxxxxxxxxxxxxx.d());
                  this.b(☃, ☃xxxxxxxxxxxxxx.f().d());
               }
            }

            for (int ☃xxxxxxxxxxxx = -2; ☃xxxxxxxxxxxx <= 0; ☃xxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxx = -2; ☃xxxxxxxxxxxxx <= 0; ☃xxxxxxxxxxxxx++) {
                  int ☃xxxxxxxxxxxxxx = -1;
                  this.a(☃, ☃xxxxxxxxx + ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxx + ☃xxxxxxxxxxxxx);
                  this.a(☃, 1 + ☃xxxxxxxxx - ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxx + ☃xxxxxxxxxxxxx);
                  this.a(☃, ☃xxxxxxxxx + ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxx, 1 + ☃xxxxxxxxxx - ☃xxxxxxxxxxxxx);
                  this.a(☃, 1 + ☃xxxxxxxxx - ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + ☃xxxxxxxxxxxxxx, 1 + ☃xxxxxxxxxx - ☃xxxxxxxxxxxxx);
                  if ((☃xxxxxxxxxxxx > -2 || ☃xxxxxxxxxxxxx > -1) && (☃xxxxxxxxxxxx != -1 || ☃xxxxxxxxxxxxx != -2)) {
                     int var28 = 1;
                     this.a(☃, ☃xxxxxxxxx + ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + var28, ☃xxxxxxxxxx + ☃xxxxxxxxxxxxx);
                     this.a(☃, 1 + ☃xxxxxxxxx - ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + var28, ☃xxxxxxxxxx + ☃xxxxxxxxxxxxx);
                     this.a(☃, ☃xxxxxxxxx + ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + var28, 1 + ☃xxxxxxxxxx - ☃xxxxxxxxxxxxx);
                     this.a(☃, 1 + ☃xxxxxxxxx - ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx + var28, 1 + ☃xxxxxxxxxx - ☃xxxxxxxxxxxxx);
                  }
               }
            }

            if (☃.nextBoolean()) {
               this.a(☃, ☃xxxxxxxxx, ☃xxxxxxxxxxx + 2, ☃xxxxxxxxxx);
               this.a(☃, ☃xxxxxxxxx + 1, ☃xxxxxxxxxxx + 2, ☃xxxxxxxxxx);
               this.a(☃, ☃xxxxxxxxx + 1, ☃xxxxxxxxxxx + 2, ☃xxxxxxxxxx + 1);
               this.a(☃, ☃xxxxxxxxx, ☃xxxxxxxxxxx + 2, ☃xxxxxxxxxx + 1);
            }

            for (int ☃xxxxxxxxxxxx = -3; ☃xxxxxxxxxxxx <= 4; ☃xxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxxx = -3; ☃xxxxxxxxxxxxxx <= 4; ☃xxxxxxxxxxxxxx++) {
                  if ((☃xxxxxxxxxxxx != -3 || ☃xxxxxxxxxxxxxx != -3)
                     && (☃xxxxxxxxxxxx != -3 || ☃xxxxxxxxxxxxxx != 4)
                     && (☃xxxxxxxxxxxx != 4 || ☃xxxxxxxxxxxxxx != -3)
                     && (☃xxxxxxxxxxxx != 4 || ☃xxxxxxxxxxxxxx != 4)
                     && (Math.abs(☃xxxxxxxxxxxx) < 3 || Math.abs(☃xxxxxxxxxxxxxx) < 3)) {
                     this.a(☃, ☃xxxxxxxxx + ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxx);
                  }
               }
            }

            for (int ☃xxxxxxxxxxxx = -1; ☃xxxxxxxxxxxx <= 2; ☃xxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxx <= 2; ☃xxxxxxxxxxxxxxx++) {
                  if ((☃xxxxxxxxxxxx < 0 || ☃xxxxxxxxxxxx > 1 || ☃xxxxxxxxxxxxxxx < 0 || ☃xxxxxxxxxxxxxxx > 1) && ☃.nextInt(3) <= 0) {
                     int ☃xxxxxxxxxxxxxxxx = ☃.nextInt(3) + 2;

                     for (int ☃xxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxx++) {
                        this.b(☃, new cj(☃x + ☃xxxxxxxxxxxx, ☃xxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxx - 1, ☃xxx + ☃xxxxxxxxxxxxxxx));
                     }

                     for (int ☃xxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxx <= 1; ☃xxxxxxxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxx <= 1; ☃xxxxxxxxxxxxxxxxxx++) {
                           this.a(☃, ☃xxxxxxxxx + ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx);
                        }
                     }

                     for (int ☃xxxxxxxxxxxxxxxxx = -2; ☃xxxxxxxxxxxxxxxxx <= 2; ☃xxxxxxxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxxxxxxx = -2; ☃xxxxxxxxxxxxxxxxxx <= 2; ☃xxxxxxxxxxxxxxxxxx++) {
                           if (Math.abs(☃xxxxxxxxxxxxxxxxx) != 2 || Math.abs(☃xxxxxxxxxxxxxxxxxx) != 2) {
                              this.a(☃, ☃xxxxxxxxx + ☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx - 1, ☃xxxxxxxxxx + ☃xxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxx);
                           }
                        }
                     }
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private boolean a(adm var1, cj var2, int var3) {
      int ☃ = ☃.n();
      int ☃x = ☃.o();
      int ☃xx = ☃.p();
      cj.a ☃xxx = new cj.a();

      for (int ☃xxxx = 0; ☃xxxx <= ☃ + 1; ☃xxxx++) {
         int ☃xxxxx = 1;
         if (☃xxxx == 0) {
            ☃xxxxx = 0;
         }

         if (☃xxxx >= ☃ - 1) {
            ☃xxxxx = 2;
         }

         for (int ☃xxxxxx = -☃xxxxx; ☃xxxxxx <= ☃xxxxx; ☃xxxxxx++) {
            for (int ☃xxxxxxx = -☃xxxxx; ☃xxxxxxx <= ☃xxxxx; ☃xxxxxxx++) {
               if (!this.a(☃.p(☃xxx.c(☃ + ☃xxxxxx, ☃x + ☃xxxx, ☃xx + ☃xxxxxxx)).c())) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private void b(adm var1, cj var2) {
      if (this.a(☃.p(☃).c())) {
         this.a(☃, ☃, a);
      }
   }

   private void a(adm var1, int var2, int var3, int var4) {
      cj ☃ = new cj(☃, ☃, ☃);
      afh ☃x = ☃.p(☃).c();
      if (☃x.t() == arm.a) {
         this.a(☃, ☃, b);
      }
   }
}
