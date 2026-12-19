import java.util.Random;

public class aoz extends aot {
   private afh a;

   public aoz(afh var1) {
      super(true);
      this.a = snowman;
   }

   public aoz() {
      super(false);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (this.a == null) {
         this.a = snowman.nextBoolean() ? afi.bg : afi.bh;
      }

      int snowman = snowman.nextInt(3) + 4;
      boolean snowmanx = true;
      if (snowman.o() >= 1 && snowman.o() + snowman + 1 < 256) {
         for (int snowmanxx = snowman.o(); snowmanxx <= snowman.o() + 1 + snowman; snowmanxx++) {
            int snowmanxxx = 3;
            if (snowmanxx <= snowman.o() + 3) {
               snowmanxxx = 0;
            }

            cj.a snowmanxxxx = new cj.a();

            for (int snowmanxxxxx = snowman.n() - snowmanxxx; snowmanxxxxx <= snowman.n() + snowmanxxx && snowmanx; snowmanxxxxx++) {
               for (int snowmanxxxxxx = snowman.p() - snowmanxxx; snowmanxxxxxx <= snowman.p() + snowmanxxx && snowmanx; snowmanxxxxxx++) {
                  if (snowmanxx >= 0 && snowmanxx < 256) {
                     afh snowmanxxxxxxx = snowman.p(snowmanxxxx.c(snowmanxxxxx, snowmanxx, snowmanxxxxxx)).c();
                     if (snowmanxxxxxxx.t() != arm.a && snowmanxxxxxxx.t() != arm.j) {
                        snowmanx = false;
                     }
                  } else {
                     snowmanx = false;
                  }
               }
            }
         }

         if (!snowmanx) {
            return false;
         } else {
            afh snowmanxx = snowman.p(snowman.b()).c();
            if (snowmanxx != afi.d && snowmanxx != afi.c && snowmanxx != afi.bw) {
               return false;
            } else {
               int snowmanxxx = snowman.o() + snowman;
               if (this.a == afi.bh) {
                  snowmanxxx = snowman.o() + snowman - 3;
               }

               for (int snowmanxxxx = snowmanxxx; snowmanxxxx <= snowman.o() + snowman; snowmanxxxx++) {
                  int snowmanxxxxx = 1;
                  if (snowmanxxxx < snowman.o() + snowman) {
                     snowmanxxxxx++;
                  }

                  if (this.a == afi.bg) {
                     snowmanxxxxx = 3;
                  }

                  int snowmanxxxxxxx = snowman.n() - snowmanxxxxx;
                  int snowmanxxxxxxxx = snowman.n() + snowmanxxxxx;
                  int snowmanxxxxxxxxx = snowman.p() - snowmanxxxxx;
                  int snowmanxxxxxxxxxx = snowman.p() + snowmanxxxxx;

                  for (int snowmanxxxxxxxxxxx = snowmanxxxxxxx; snowmanxxxxxxxxxxx <= snowmanxxxxxxxx; snowmanxxxxxxxxxxx++) {
                     for (int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx; snowmanxxxxxxxxxxxx <= snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxxxx = 5;
                        if (snowmanxxxxxxxxxxx == snowmanxxxxxxx) {
                           snowmanxxxxxxxxxxxxx--;
                        } else if (snowmanxxxxxxxxxxx == snowmanxxxxxxxx) {
                           snowmanxxxxxxxxxxxxx++;
                        }

                        if (snowmanxxxxxxxxxxxx == snowmanxxxxxxxxx) {
                           snowmanxxxxxxxxxxxxx -= 3;
                        } else if (snowmanxxxxxxxxxxxx == snowmanxxxxxxxxxx) {
                           snowmanxxxxxxxxxxxxx += 3;
                        }

                        aho.a snowmanxxxxxxxxxxxxxx = aho.a.a(snowmanxxxxxxxxxxxxx);
                        if (this.a == afi.bg || snowmanxxxx < snowman.o() + snowman) {
                           if ((snowmanxxxxxxxxxxx == snowmanxxxxxxx || snowmanxxxxxxxxxxx == snowmanxxxxxxxx) && (snowmanxxxxxxxxxxxx == snowmanxxxxxxxxx || snowmanxxxxxxxxxxxx == snowmanxxxxxxxxxx)) {
                              continue;
                           }

                           if (snowmanxxxxxxxxxxx == snowman.n() - (snowmanxxxxx - 1) && snowmanxxxxxxxxxxxx == snowmanxxxxxxxxx) {
                              snowmanxxxxxxxxxxxxxx = aho.a.a;
                           }

                           if (snowmanxxxxxxxxxxx == snowmanxxxxxxx && snowmanxxxxxxxxxxxx == snowman.p() - (snowmanxxxxx - 1)) {
                              snowmanxxxxxxxxxxxxxx = aho.a.a;
                           }

                           if (snowmanxxxxxxxxxxx == snowman.n() + (snowmanxxxxx - 1) && snowmanxxxxxxxxxxxx == snowmanxxxxxxxxx) {
                              snowmanxxxxxxxxxxxxxx = aho.a.c;
                           }

                           if (snowmanxxxxxxxxxxx == snowmanxxxxxxxx && snowmanxxxxxxxxxxxx == snowman.p() - (snowmanxxxxx - 1)) {
                              snowmanxxxxxxxxxxxxxx = aho.a.c;
                           }

                           if (snowmanxxxxxxxxxxx == snowman.n() - (snowmanxxxxx - 1) && snowmanxxxxxxxxxxxx == snowmanxxxxxxxxxx) {
                              snowmanxxxxxxxxxxxxxx = aho.a.g;
                           }

                           if (snowmanxxxxxxxxxxx == snowmanxxxxxxx && snowmanxxxxxxxxxxxx == snowman.p() + (snowmanxxxxx - 1)) {
                              snowmanxxxxxxxxxxxxxx = aho.a.g;
                           }

                           if (snowmanxxxxxxxxxxx == snowman.n() + (snowmanxxxxx - 1) && snowmanxxxxxxxxxxxx == snowmanxxxxxxxxxx) {
                              snowmanxxxxxxxxxxxxxx = aho.a.i;
                           }

                           if (snowmanxxxxxxxxxxx == snowmanxxxxxxxx && snowmanxxxxxxxxxxxx == snowman.p() + (snowmanxxxxx - 1)) {
                              snowmanxxxxxxxxxxxxxx = aho.a.i;
                           }
                        }

                        if (snowmanxxxxxxxxxxxxxx == aho.a.e && snowmanxxxx < snowman.o() + snowman) {
                           snowmanxxxxxxxxxxxxxx = aho.a.k;
                        }

                        if (snowman.o() >= snowman.o() + snowman - 1 || snowmanxxxxxxxxxxxxxx != aho.a.k) {
                           cj snowmanxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxx, snowmanxxxx, snowmanxxxxxxxxxxxx);
                           if (!snowman.p(snowmanxxxxxxxxxxxxxxx).c().o()) {
                              this.a(snowman, snowmanxxxxxxxxxxxxxxx, this.a.Q().a(aho.a, snowmanxxxxxxxxxxxxxx));
                           }
                        }
                     }
                  }
               }

               for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
                  afh snowmanxxxxxxx = snowman.p(snowman.b(snowmanxxxx)).c();
                  if (!snowmanxxxxxxx.o()) {
                     this.a(snowman, snowman.b(snowmanxxxx), this.a.Q().a(aho.a, aho.a.j));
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
