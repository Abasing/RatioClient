import java.util.Random;

public class app extends aoh {
   private static final alz a = afi.s.Q().a(aig.b, aio.a.e);
   private static final alz b = afi.u.Q().a(aif.Q, aio.a.e).a(ahs.b, false);

   public app(boolean var1) {
      super(snowman);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = snowman.nextInt(3) + snowman.nextInt(3) + 5;
      boolean snowmanx = true;
      if (snowman.o() >= 1 && snowman.o() + snowman + 1 <= 256) {
         for (int snowmanxx = snowman.o(); snowmanxx <= snowman.o() + 1 + snowman; snowmanxx++) {
            int snowmanxxx = 1;
            if (snowmanxx == snowman.o()) {
               snowmanxxx = 0;
            }

            if (snowmanxx >= snowman.o() + 1 + snowman - 2) {
               snowmanxxx = 2;
            }

            cj.a snowmanxxxx = new cj.a();

            for (int snowmanxxxxx = snowman.n() - snowmanxxx; snowmanxxxxx <= snowman.n() + snowmanxxx && snowmanx; snowmanxxxxx++) {
               for (int snowmanxxxxxx = snowman.p() - snowmanxxx; snowmanxxxxxx <= snowman.p() + snowmanxxx && snowmanx; snowmanxxxxxx++) {
                  if (snowmanxx < 0 || snowmanxx >= 256) {
                     snowmanx = false;
                  } else if (!this.a(snowman.p(snowmanxxxx.c(snowmanxxxxx, snowmanxx, snowmanxxxxxx)).c())) {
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
               cq snowmanxxxx = cq.c.a.a(snowman);
               int snowmanxxxxx = snowman - snowman.nextInt(4) - 1;
               int snowmanxxxxxxx = 3 - snowman.nextInt(3);
               int snowmanxxxxxxxx = snowman.n();
               int snowmanxxxxxxxxx = snowman.p();
               int snowmanxxxxxxxxxx = 0;

               for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxx++) {
                  int snowmanxxxxxxxxxxxx = snowman.o() + snowmanxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxx >= snowmanxxxxx && snowmanxxxxxxx > 0) {
                     snowmanxxxxxxxx += snowmanxxxx.g();
                     snowmanxxxxxxxxx += snowmanxxxx.i();
                     snowmanxxxxxxx--;
                  }

                  cj snowmanxxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxx);
                  arm snowmanxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxx).c().t();
                  if (snowmanxxxxxxxxxxxxxx == arm.a || snowmanxxxxxxxxxxxxxx == arm.j) {
                     this.b(snowman, snowmanxxxxxxxxxxxxx);
                     snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxx;
                  }
               }

               cj snowmanxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxx);

               for (int snowmanxxxxxxxxxxxxx = -3; snowmanxxxxxxxxxxxxx <= 3; snowmanxxxxxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxxxxxx = -3; snowmanxxxxxxxxxxxxxx <= 3; snowmanxxxxxxxxxxxxxx++) {
                     if (Math.abs(snowmanxxxxxxxxxxxxx) != 3 || Math.abs(snowmanxxxxxxxxxxxxxx) != 3) {
                        this.c(snowman, snowmanxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxx, 0, snowmanxxxxxxxxxxxxxx));
                     }
                  }
               }

               snowmanxxxxxxxxxxx = snowmanxxxxxxxxxxx.a();

               for (int snowmanxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxx <= 1; snowmanxxxxxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxx <= 1; snowmanxxxxxxxxxxxxxxx++) {
                     this.c(snowman, snowmanxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxx, 0, snowmanxxxxxxxxxxxxxxx));
                  }
               }

               this.c(snowman, snowmanxxxxxxxxxxx.g(2));
               this.c(snowman, snowmanxxxxxxxxxxx.f(2));
               this.c(snowman, snowmanxxxxxxxxxxx.e(2));
               this.c(snowman, snowmanxxxxxxxxxxx.d(2));
               snowmanxxxxxxxx = snowman.n();
               snowmanxxxxxxxxx = snowman.p();
               cq snowmanxxxxxxxxxxxxx = cq.c.a.a(snowman);
               if (snowmanxxxxxxxxxxxxx != snowmanxxxx) {
                  int snowmanxxxxxxxxxxxxxxx = snowmanxxxxx - snowman.nextInt(2) - 1;
                  int snowmanxxxxxxxxxxxxxxxx = 1 + snowman.nextInt(3);
                  snowmanxxxxxxxxxx = 0;

                  for (int snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxx < snowman && snowmanxxxxxxxxxxxxxxxx > 0; snowmanxxxxxxxxxxxxxxxx--) {
                     if (snowmanxxxxxxxxxxxxxxxxx >= 1) {
                        int snowmanxxxxxxxxxxxxxxxxxx = snowman.o() + snowmanxxxxxxxxxxxxxxxxx;
                        snowmanxxxxxxxx += snowmanxxxxxxxxxxxxx.g();
                        snowmanxxxxxxxxx += snowmanxxxxxxxxxxxxx.i();
                        cj snowmanxxxxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxx);
                        arm snowmanxxxxxxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxxxxxxx).c().t();
                        if (snowmanxxxxxxxxxxxxxxxxxxxx == arm.a || snowmanxxxxxxxxxxxxxxxxxxxx == arm.j) {
                           this.b(snowman, snowmanxxxxxxxxxxxxxxxxxxx);
                           snowmanxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxx;
                        }
                     }

                     snowmanxxxxxxxxxxxxxxxxx++;
                  }

                  if (snowmanxxxxxxxxxx > 0) {
                     cj snowmanxxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxx);

                     for (int snowmanxxxxxxxxxxxxxxxxxx = -2; snowmanxxxxxxxxxxxxxxxxxx <= 2; snowmanxxxxxxxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxxxxxxxx = -2; snowmanxxxxxxxxxxxxxxxxxxx <= 2; snowmanxxxxxxxxxxxxxxxxxxx++) {
                           if (Math.abs(snowmanxxxxxxxxxxxxxxxxxx) != 2 || Math.abs(snowmanxxxxxxxxxxxxxxxxxxx) != 2) {
                              this.c(snowman, snowmanxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxx, 0, snowmanxxxxxxxxxxxxxxxxxxx));
                           }
                        }
                     }

                     snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxx.a();

                     for (int snowmanxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxx <= 1; snowmanxxxxxxxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxxxx <= 1; snowmanxxxxxxxxxxxxxxxxxxxx++) {
                           this.c(snowman, snowmanxxxxxxxxxxxxxxxxx.a(snowmanxxxxxxxxxxxxxxxxxx, 0, snowmanxxxxxxxxxxxxxxxxxxxx));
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
      this.a(snowman, snowman, a);
   }

   private void c(adm var1, cj var2) {
      arm snowman = snowman.p(snowman).c().t();
      if (snowman == arm.a || snowman == arm.j) {
         this.a(snowman, snowman, b);
      }
   }
}
