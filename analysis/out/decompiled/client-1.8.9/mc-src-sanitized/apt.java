import java.util.Random;

public class apt extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.a);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.a).a(aik.b, false);

   public apt() {
      super(false);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = snowman.nextInt(4) + 5;

      while (snowman.p(snowman.b()).c().t() == arm.h) {
         snowman = snowman.b();
      }

      boolean snowmanx = true;
      if (snowman.o() >= 1 && snowman.o() + snowman + 1 <= 256) {
         for (int snowmanxx = snowman.o(); snowmanxx <= snowman.o() + 1 + snowman; snowmanxx++) {
            int snowmanxxx = 1;
            if (snowmanxx == snowman.o()) {
               snowmanxxx = 0;
            }

            if (snowmanxx >= snowman.o() + 1 + snowman - 2) {
               snowmanxxx = 3;
            }

            cj.a snowmanxxxx = new cj.a();

            for (int snowmanxxxxx = snowman.n() - snowmanxxx; snowmanxxxxx <= snowman.n() + snowmanxxx && snowmanx; snowmanxxxxx++) {
               for (int snowmanxxxxxx = snowman.p() - snowmanxxx; snowmanxxxxxx <= snowman.p() + snowmanxxx && snowmanx; snowmanxxxxxx++) {
                  if (snowmanxx >= 0 && snowmanxx < 256) {
                     afh snowmanxxxxxxx = snowman.p(snowmanxxxx.c(snowmanxxxxx, snowmanxx, snowmanxxxxxx)).c();
                     if (snowmanxxxxxxx.t() != arm.a && snowmanxxxxxxx.t() != arm.j) {
                        if (snowmanxxxxxxx != afi.j && snowmanxxxxxxx != afi.i) {
                           snowmanx = false;
                        } else if (snowmanxx > snowman.o()) {
                           snowmanx = false;
                        }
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
            if ((snowmanxx == afi.c || snowmanxx == afi.d) && snowman.o() < 256 - snowman - 1) {
               this.a(snowman, snowman.b());

               for (int snowmanxxxx = snowman.o() - 3 + snowman; snowmanxxxx <= snowman.o() + snowman; snowmanxxxx++) {
                  int snowmanxxxxx = snowmanxxxx - (snowman.o() + snowman);
                  int snowmanxxxxxxx = 2 - snowmanxxxxx / 2;

                  for (int snowmanxxxxxxxx = snowman.n() - snowmanxxxxxxx; snowmanxxxxxxxx <= snowman.n() + snowmanxxxxxxx; snowmanxxxxxxxx++) {
                     int snowmanxxxxxxxxx = snowmanxxxxxxxx - snowman.n();

                     for (int snowmanxxxxxxxxxx = snowman.p() - snowmanxxxxxxx; snowmanxxxxxxxxxx <= snowman.p() + snowmanxxxxxxx; snowmanxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx - snowman.p();
                        if (Math.abs(snowmanxxxxxxxxx) != snowmanxxxxxxx || Math.abs(snowmanxxxxxxxxxxx) != snowmanxxxxxxx || snowman.nextInt(2) != 0 && snowmanxxxxx != 0) {
                           cj snowmanxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxx, snowmanxxxxxxxxxx);
                           if (!snowman.p(snowmanxxxxxxxxxxxx).c().o()) {
                              this.a(snowman, snowmanxxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }
               }

               for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
                  afh snowmanxxxxx = snowman.p(snowman.b(snowmanxxxx)).c();
                  if (snowmanxxxxx.t() == arm.a || snowmanxxxxx.t() == arm.j || snowmanxxxxx == afi.i || snowmanxxxxx == afi.j) {
                     this.a(snowman, snowman.b(snowmanxxxx), a);
                  }
               }

               for (int snowmanxxxxx = snowman.o() - 3 + snowman; snowmanxxxxx <= snowman.o() + snowman; snowmanxxxxx++) {
                  int snowmanxxxxxxx = snowmanxxxxx - (snowman.o() + snowman);
                  int snowmanxxxxxxxx = 2 - snowmanxxxxxxx / 2;
                  cj.a snowmanxxxxxxxxx = new cj.a();

                  for (int snowmanxxxxxxxxxxx = snowman.n() - snowmanxxxxxxxx; snowmanxxxxxxxxxxx <= snowman.n() + snowmanxxxxxxxx; snowmanxxxxxxxxxxx++) {
                     for (int snowmanxxxxxxxxxxxx = snowman.p() - snowmanxxxxxxxx; snowmanxxxxxxxxxxxx <= snowman.p() + snowmanxxxxxxxx; snowmanxxxxxxxxxxxx++) {
                        snowmanxxxxxxxxx.c(snowmanxxxxxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxxxxx);
                        if (snowman.p(snowmanxxxxxxxxx).c().t() == arm.j) {
                           cj snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxx.e();
                           cj snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxx.f();
                           cj snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.c();
                           cj snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.d();
                           if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(snowman, snowmanxxxxxxxxxxxxx, akk.N);
                           }

                           if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(snowman, snowmanxxxxxxxxxxxxxx, akk.P);
                           }

                           if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(snowman, snowmanxxxxxxxxxxxxxxx, akk.O);
                           }

                           if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxxxxx).c().t() == arm.a) {
                              this.a(snowman, snowmanxxxxxxxxxxxxxxxx, akk.b);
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
      alz snowman = afi.bn.Q().a(snowman, true);
      this.a(snowman, snowman, snowman);
      int snowmanx = 4;

      for (cj var6 = snowman.b(); snowman.p(var6).c().t() == arm.a && snowmanx > 0; snowmanx--) {
         this.a(snowman, var6, snowman);
         var6 = var6.b();
      }
   }
}
