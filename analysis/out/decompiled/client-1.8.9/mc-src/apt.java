import java.util.Random;

public class apt extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.a);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.a).a(aik.b, false);

   public apt() {
      super(false);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = ☃.nextInt(4) + 5;

      while (☃.p(☃.b()).c().t() == arm.h) {
         ☃ = ☃.b();
      }

      boolean ☃x = true;
      if (☃.o() >= 1 && ☃.o() + ☃ + 1 <= 256) {
         for (int ☃xx = ☃.o(); ☃xx <= ☃.o() + 1 + ☃; ☃xx++) {
            int ☃xxx = 1;
            if (☃xx == ☃.o()) {
               ☃xxx = 0;
            }

            if (☃xx >= ☃.o() + 1 + ☃ - 2) {
               ☃xxx = 3;
            }

            cj.a ☃xxxx = new cj.a();

            for (int ☃xxxxx = ☃.n() - ☃xxx; ☃xxxxx <= ☃.n() + ☃xxx && ☃x; ☃xxxxx++) {
               for (int ☃xxxxxx = ☃.p() - ☃xxx; ☃xxxxxx <= ☃.p() + ☃xxx && ☃x; ☃xxxxxx++) {
                  if (☃xx >= 0 && ☃xx < 256) {
                     afh ☃xxxxxxx = ☃.p(☃xxxx.c(☃xxxxx, ☃xx, ☃xxxxxx)).c();
                     if (☃xxxxxxx.t() != arm.a && ☃xxxxxxx.t() != arm.j) {
                        if (☃xxxxxxx != afi.j && ☃xxxxxxx != afi.i) {
                           ☃x = false;
                        } else if (☃xx > ☃.o()) {
                           ☃x = false;
                        }
                     }
                  } else {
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

               for (int ☃xxxx = ☃.o() - 3 + ☃; ☃xxxx <= ☃.o() + ☃; ☃xxxx++) {
                  int ☃xxxxx = ☃xxxx - (☃.o() + ☃);
                  int ☃xxxxxxx = 2 - ☃xxxxx / 2;

                  for (int ☃xxxxxxxx = ☃.n() - ☃xxxxxxx; ☃xxxxxxxx <= ☃.n() + ☃xxxxxxx; ☃xxxxxxxx++) {
                     int ☃xxxxxxxxx = ☃xxxxxxxx - ☃.n();

                     for (int ☃xxxxxxxxxx = ☃.p() - ☃xxxxxxx; ☃xxxxxxxxxx <= ☃.p() + ☃xxxxxxx; ☃xxxxxxxxxx++) {
                        int ☃xxxxxxxxxxx = ☃xxxxxxxxxx - ☃.p();
                        if (Math.abs(☃xxxxxxxxx) != ☃xxxxxxx || Math.abs(☃xxxxxxxxxxx) != ☃xxxxxxx || ☃.nextInt(2) != 0 && ☃xxxxx != 0) {
                           cj ☃xxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxx, ☃xxxxxxxxxx);
                           if (!☃.p(☃xxxxxxxxxxxx).c().o()) {
                              this.a(☃, ☃xxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }
               }

               for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
                  afh ☃xxxxx = ☃.p(☃.b(☃xxxx)).c();
                  if (☃xxxxx.t() == arm.a || ☃xxxxx.t() == arm.j || ☃xxxxx == afi.i || ☃xxxxx == afi.j) {
                     this.a(☃, ☃.b(☃xxxx), a);
                  }
               }

               for (int ☃xxxxx = ☃.o() - 3 + ☃; ☃xxxxx <= ☃.o() + ☃; ☃xxxxx++) {
                  int ☃xxxxxxx = ☃xxxxx - (☃.o() + ☃);
                  int ☃xxxxxxxx = 2 - ☃xxxxxxx / 2;
                  cj.a ☃xxxxxxxxx = new cj.a();

                  for (int ☃xxxxxxxxxxx = ☃.n() - ☃xxxxxxxx; ☃xxxxxxxxxxx <= ☃.n() + ☃xxxxxxxx; ☃xxxxxxxxxxx++) {
                     for (int ☃xxxxxxxxxxxx = ☃.p() - ☃xxxxxxxx; ☃xxxxxxxxxxxx <= ☃.p() + ☃xxxxxxxx; ☃xxxxxxxxxxxx++) {
                        ☃xxxxxxxxx.c(☃xxxxxxxxxxx, ☃xxxxx, ☃xxxxxxxxxxxx);
                        if (☃.p(☃xxxxxxxxx).c().t() == arm.j) {
                           cj ☃xxxxxxxxxxxxx = ☃xxxxxxxxx.e();
                           cj ☃xxxxxxxxxxxxxx = ☃xxxxxxxxx.f();
                           cj ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxx.c();
                           cj ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxx.d();
                           if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(☃, ☃xxxxxxxxxxxxx, akk.N);
                           }

                           if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(☃, ☃xxxxxxxxxxxxxx, akk.P);
                           }

                           if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(☃, ☃xxxxxxxxxxxxxxx, akk.O);
                           }

                           if (☃.nextInt(4) == 0 && ☃.p(☃xxxxxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(☃, ☃xxxxxxxxxxxxxxxx, akk.b);
                           }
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

   private void a(adm var1, cj var2, amk var3) {
      alz ☃ = afi.bn.Q().a(☃, true);
      this.a(☃, ☃, ☃);
      int ☃x = 4;

      for (cj var6 = ☃.b(); ☃.p(var6).c().t() == arm.a && ☃x > 0; ☃x--) {
         this.a(☃, var6, ☃);
         var6 = var6.b();
      }
   }
}
