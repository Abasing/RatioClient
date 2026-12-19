import java.util.Random;

public class app extends aoh {
   private static final alz a = afi.s.Q().a(aig.b, aio.a.e);
   private static final alz b = afi.u.Q().a(aif.Q, aio.a.e).a(ahs.b, false);

   public app(boolean var1) {
      super(☃);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = ☃.nextInt(3) + ☃.nextInt(3) + 5;
      boolean ☃x = true;
      if (☃.o() >= 1 && ☃.o() + ☃ + 1 <= 256) {
         for (int ☃xx = ☃.o(); ☃xx <= ☃.o() + 1 + ☃; ☃xx++) {
            int ☃xxx = 1;
            if (☃xx == ☃.o()) {
               ☃xxx = 0;
            }

            if (☃xx >= ☃.o() + 1 + ☃ - 2) {
               ☃xxx = 2;
            }

            cj.a ☃xxxx = new cj.a();

            for (int ☃xxxxx = ☃.n() - ☃xxx; ☃xxxxx <= ☃.n() + ☃xxx && ☃x; ☃xxxxx++) {
               for (int ☃xxxxxx = ☃.p() - ☃xxx; ☃xxxxxx <= ☃.p() + ☃xxx && ☃x; ☃xxxxxx++) {
                  if (☃xx < 0 || ☃xx >= 256) {
                     ☃x = false;
                  } else if (!this.a(☃.p(☃xxxx.c(☃xxxxx, ☃xx, ☃xxxxxx)).c())) {
                     ☃x = false;
                  }
               }
            }
         }

         if (!☃x) {
            return false;
         } else {
            afh ☃xx = ☃.p(☃.b()).c();
            if ((☃xx == afi.c || ☃xx == afi.d) && ☃.o() < 256 - ☃ - 1) {
               this.a(☃, ☃.b());
               cq ☃xxxx = cq.c.a.a(☃);
               int ☃xxxxx = ☃ - ☃.nextInt(4) - 1;
               int ☃xxxxxxx = 3 - ☃.nextInt(3);
               int ☃xxxxxxxx = ☃.n();
               int ☃xxxxxxxxx = ☃.p();
               int ☃xxxxxxxxxx = 0;

               for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃; ☃xxxxxxxxxxx++) {
                  int ☃xxxxxxxxxxxx = ☃.o() + ☃xxxxxxxxxxx;
                  if (☃xxxxxxxxxxx >= ☃xxxxx && ☃xxxxxxx > 0) {
                     ☃xxxxxxxx += ☃xxxx.g();
                     ☃xxxxxxxxx += ☃xxxx.i();
                     ☃xxxxxxx--;
                  }

                  cj ☃xxxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxx);
                  arm ☃xxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxx).c().t();
                  if (☃xxxxxxxxxxxxxx == arm.a || ☃xxxxxxxxxxxxxx == arm.j) {
                     this.b(☃, ☃xxxxxxxxxxxxx);
                     ☃xxxxxxxxxx = ☃xxxxxxxxxxxx;
                  }
               }

               cj ☃xxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxx);

               for (int ☃xxxxxxxxxxxxx = -3; ☃xxxxxxxxxxxxx <= 3; ☃xxxxxxxxxxxxx++) {
                  for (int ☃xxxxxxxxxxxxxx = -3; ☃xxxxxxxxxxxxxx <= 3; ☃xxxxxxxxxxxxxx++) {
                     if (Math.abs(☃xxxxxxxxxxxxx) != 3 || Math.abs(☃xxxxxxxxxxxxxx) != 3) {
                        this.c(☃, ☃xxxxxxxxxxx.a(☃xxxxxxxxxxxxx, 0, ☃xxxxxxxxxxxxxx));
                     }
                  }
               }

               ☃xxxxxxxxxxx = ☃xxxxxxxxxxx.a();

               for (int ☃xxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxx <= 1; ☃xxxxxxxxxxxxx++) {
                  for (int ☃xxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxx <= 1; ☃xxxxxxxxxxxxxxx++) {
                     this.c(☃, ☃xxxxxxxxxxx.a(☃xxxxxxxxxxxxx, 0, ☃xxxxxxxxxxxxxxx));
                  }
               }

               this.c(☃, ☃xxxxxxxxxxx.g(2));
               this.c(☃, ☃xxxxxxxxxxx.f(2));
               this.c(☃, ☃xxxxxxxxxxx.e(2));
               this.c(☃, ☃xxxxxxxxxxx.d(2));
               ☃xxxxxxxx = ☃.n();
               ☃xxxxxxxxx = ☃.p();
               cq ☃xxxxxxxxxxxxx = cq.c.a.a(☃);
               if (☃xxxxxxxxxxxxx != ☃xxxx) {
                  int ☃xxxxxxxxxxxxxxx = ☃xxxxx - ☃.nextInt(2) - 1;
                  int ☃xxxxxxxxxxxxxxxx = 1 + ☃.nextInt(3);
                  ☃xxxxxxxxxx = 0;

                  for (int ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx; ☃xxxxxxxxxxxxxxxxx < ☃ && ☃xxxxxxxxxxxxxxxx > 0; ☃xxxxxxxxxxxxxxxx--) {
                     if (☃xxxxxxxxxxxxxxxxx >= 1) {
                        int ☃xxxxxxxxxxxxxxxxxx = ☃.o() + ☃xxxxxxxxxxxxxxxxx;
                        ☃xxxxxxxx += ☃xxxxxxxxxxxxx.g();
                        ☃xxxxxxxxx += ☃xxxxxxxxxxxxx.i();
                        cj ☃xxxxxxxxxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxxxxxxxxxxx, ☃xxxxxxxxx);
                        arm ☃xxxxxxxxxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxxxxxxxxx).c().t();
                        if (☃xxxxxxxxxxxxxxxxxxxx == arm.a || ☃xxxxxxxxxxxxxxxxxxxx == arm.j) {
                           this.b(☃, ☃xxxxxxxxxxxxxxxxxxx);
                           ☃xxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxx;
                        }
                     }

                     ☃xxxxxxxxxxxxxxxxx++;
                  }

                  if (☃xxxxxxxxxx > 0) {
                     cj ☃xxxxxxxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxx);

                     for (int ☃xxxxxxxxxxxxxxxxxx = -2; ☃xxxxxxxxxxxxxxxxxx <= 2; ☃xxxxxxxxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxxxxxxxx = -2; ☃xxxxxxxxxxxxxxxxxxx <= 2; ☃xxxxxxxxxxxxxxxxxxx++) {
                           if (Math.abs(☃xxxxxxxxxxxxxxxxxx) != 2 || Math.abs(☃xxxxxxxxxxxxxxxxxxx) != 2) {
                              this.c(☃, ☃xxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxx, 0, ☃xxxxxxxxxxxxxxxxxxx));
                           }
                        }
                     }

                     ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxx.a();

                     for (int ☃xxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxx <= 1; ☃xxxxxxxxxxxxxxxxxx++) {
                        for (int ☃xxxxxxxxxxxxxxxxxxxx = -1; ☃xxxxxxxxxxxxxxxxxxxx <= 1; ☃xxxxxxxxxxxxxxxxxxxx++) {
                           this.c(☃, ☃xxxxxxxxxxxxxxxxx.a(☃xxxxxxxxxxxxxxxxxx, 0, ☃xxxxxxxxxxxxxxxxxxxx));
                        }
                     }
                  }
               }

               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void b(adm var1, cj var2) {
      this.a(☃, ☃, a);
   }

   private void c(adm var1, cj var2) {
      arm ☃ = ☃.p(☃).c().t();
      if (☃ == arm.a || ☃ == arm.j) {
         this.a(☃, ☃, b);
      }
   }
}
