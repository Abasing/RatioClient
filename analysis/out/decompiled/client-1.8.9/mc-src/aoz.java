import java.util.Random;

public class aoz extends aot {
   private afh a;

   public aoz(afh var1) {
      super(true);
      this.a = ☃;
   }

   public aoz() {
      super(false);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (this.a == null) {
         this.a = ☃.nextBoolean() ? afi.bg : afi.bh;
      }

      int ☃ = ☃.nextInt(3) + 4;
      boolean ☃x = true;
      if (☃.o() >= 1 && ☃.o() + ☃ + 1 < 256) {
         for (int ☃xx = ☃.o(); ☃xx <= ☃.o() + 1 + ☃; ☃xx++) {
            int ☃xxx = 3;
            if (☃xx <= ☃.o() + 3) {
               ☃xxx = 0;
            }

            cj.a ☃xxxx = new cj.a();

            for (int ☃xxxxx = ☃.n() - ☃xxx; ☃xxxxx <= ☃.n() + ☃xxx && ☃x; ☃xxxxx++) {
               for (int ☃xxxxxx = ☃.p() - ☃xxx; ☃xxxxxx <= ☃.p() + ☃xxx && ☃x; ☃xxxxxx++) {
                  if (☃xx >= 0 && ☃xx < 256) {
                     afh ☃xxxxxxx = ☃.p(☃xxxx.c(☃xxxxx, ☃xx, ☃xxxxxx)).c();
                     if (☃xxxxxxx.t() != arm.a && ☃xxxxxxx.t() != arm.j) {
                        ☃x = false;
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
            if (☃xx != afi.d && ☃xx != afi.c && ☃xx != afi.bw) {
               return false;
            } else {
               int ☃xxx = ☃.o() + ☃;
               if (this.a == afi.bh) {
                  ☃xxx = ☃.o() + ☃ - 3;
               }

               for (int ☃xxxx = ☃xxx; ☃xxxx <= ☃.o() + ☃; ☃xxxx++) {
                  int ☃xxxxx = 1;
                  if (☃xxxx < ☃.o() + ☃) {
                     ☃xxxxx++;
                  }

                  if (this.a == afi.bg) {
                     ☃xxxxx = 3;
                  }

                  int ☃xxxxxxx = ☃.n() - ☃xxxxx;
                  int ☃xxxxxxxx = ☃.n() + ☃xxxxx;
                  int ☃xxxxxxxxx = ☃.p() - ☃xxxxx;
                  int ☃xxxxxxxxxx = ☃.p() + ☃xxxxx;

                  for (int ☃xxxxxxxxxxx = ☃xxxxxxx; ☃xxxxxxxxxxx <= ☃xxxxxxxx; ☃xxxxxxxxxxx++) {
                     for (int ☃xxxxxxxxxxxx = ☃xxxxxxxxx; ☃xxxxxxxxxxxx <= ☃xxxxxxxxxx; ☃xxxxxxxxxxxx++) {
                        int ☃xxxxxxxxxxxxx = 5;
                        if (☃xxxxxxxxxxx == ☃xxxxxxx) {
                           ☃xxxxxxxxxxxxx--;
                        } else if (☃xxxxxxxxxxx == ☃xxxxxxxx) {
                           ☃xxxxxxxxxxxxx++;
                        }

                        if (☃xxxxxxxxxxxx == ☃xxxxxxxxx) {
                           ☃xxxxxxxxxxxxx -= 3;
                        } else if (☃xxxxxxxxxxxx == ☃xxxxxxxxxx) {
                           ☃xxxxxxxxxxxxx += 3;
                        }

                        aho.a ☃xxxxxxxxxxxxxx = aho.a.a(☃xxxxxxxxxxxxx);
                        if (this.a == afi.bg || ☃xxxx < ☃.o() + ☃) {
                           if ((☃xxxxxxxxxxx == ☃xxxxxxx || ☃xxxxxxxxxxx == ☃xxxxxxxx) && (☃xxxxxxxxxxxx == ☃xxxxxxxxx || ☃xxxxxxxxxxxx == ☃xxxxxxxxxx)) {
                              continue;
                           }

                           if (☃xxxxxxxxxxx == ☃.n() - (☃xxxxx - 1) && ☃xxxxxxxxxxxx == ☃xxxxxxxxx) {
                              ☃xxxxxxxxxxxxxx = aho.a.a;
                           }

                           if (☃xxxxxxxxxxx == ☃xxxxxxx && ☃xxxxxxxxxxxx == ☃.p() - (☃xxxxx - 1)) {
                              ☃xxxxxxxxxxxxxx = aho.a.a;
                           }

                           if (☃xxxxxxxxxxx == ☃.n() + (☃xxxxx - 1) && ☃xxxxxxxxxxxx == ☃xxxxxxxxx) {
                              ☃xxxxxxxxxxxxxx = aho.a.c;
                           }

                           if (☃xxxxxxxxxxx == ☃xxxxxxxx && ☃xxxxxxxxxxxx == ☃.p() - (☃xxxxx - 1)) {
                              ☃xxxxxxxxxxxxxx = aho.a.c;
                           }

                           if (☃xxxxxxxxxxx == ☃.n() - (☃xxxxx - 1) && ☃xxxxxxxxxxxx == ☃xxxxxxxxxx) {
                              ☃xxxxxxxxxxxxxx = aho.a.g;
                           }

                           if (☃xxxxxxxxxxx == ☃xxxxxxx && ☃xxxxxxxxxxxx == ☃.p() + (☃xxxxx - 1)) {
                              ☃xxxxxxxxxxxxxx = aho.a.g;
                           }

                           if (☃xxxxxxxxxxx == ☃.n() + (☃xxxxx - 1) && ☃xxxxxxxxxxxx == ☃xxxxxxxxxx) {
                              ☃xxxxxxxxxxxxxx = aho.a.i;
                           }

                           if (☃xxxxxxxxxxx == ☃xxxxxxxx && ☃xxxxxxxxxxxx == ☃.p() + (☃xxxxx - 1)) {
                              ☃xxxxxxxxxxxxxx = aho.a.i;
                           }
                        }

                        if (☃xxxxxxxxxxxxxx == aho.a.e && ☃xxxx < ☃.o() + ☃) {
                           ☃xxxxxxxxxxxxxx = aho.a.k;
                        }

                        if (☃.o() >= ☃.o() + ☃ - 1 || ☃xxxxxxxxxxxxxx != aho.a.k) {
                           cj ☃xxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxx, ☃xxxx, ☃xxxxxxxxxxxx);
                           if (!☃.p(☃xxxxxxxxxxxxxxx).c().o()) {
                              this.a(☃, ☃xxxxxxxxxxxxxxx, this.a.Q().a(aho.a, ☃xxxxxxxxxxxxxx));
                           }
                        }
                     }
                  }
               }

               for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
                  afh ☃xxxxxxx = ☃.p(☃.b(☃xxxx)).c();
                  if (!☃xxxxxxx.o()) {
                     this.a(☃, ☃.b(☃xxxx), this.a.Q().a(aho.a, aho.a.j));
                  }
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }
}
