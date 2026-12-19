import java.util.Random;

public class apv extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.a);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.a).a(ahs.b, false);
   private final int c;
   private final boolean d;
   private final alz e;
   private final alz f;

   public apv(boolean var1) {
      this(snowman, 4, a, b, false);
   }

   public apv(boolean var1, int var2, alz var3, alz var4, boolean var5) {
      super(snowman);
      this.c = snowman;
      this.e = snowman;
      this.f = snowman;
      this.d = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = snowman.nextInt(3) + this.c;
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
            if ((snowmanxx == afi.c || snowmanxx == afi.d || snowmanxx == afi.ak) && snowman.o() < 256 - snowman - 1) {
               this.a(snowman, snowman.b());
               int snowmanxxxx = 3;
               int snowmanxxxxx = 0;

               for (int snowmanxxxxxxx = snowman.o() - snowmanxxxx + snowman; snowmanxxxxxxx <= snowman.o() + snowman; snowmanxxxxxxx++) {
                  int snowmanxxxxxxxx = snowmanxxxxxxx - (snowman.o() + snowman);
                  int snowmanxxxxxxxxx = snowmanxxxxx + 1 - snowmanxxxxxxxx / 2;

                  for (int snowmanxxxxxxxxxx = snowman.n() - snowmanxxxxxxxxx; snowmanxxxxxxxxxx <= snowman.n() + snowmanxxxxxxxxx; snowmanxxxxxxxxxx++) {
                     int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx - snowman.n();

                     for (int snowmanxxxxxxxxxxxx = snowman.p() - snowmanxxxxxxxxx; snowmanxxxxxxxxxxxx <= snowman.p() + snowmanxxxxxxxxx; snowmanxxxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx - snowman.p();
                        if (Math.abs(snowmanxxxxxxxxxxx) != snowmanxxxxxxxxx || Math.abs(snowmanxxxxxxxxxxxxx) != snowmanxxxxxxxxx || snowman.nextInt(2) != 0 && snowmanxxxxxxxx != 0) {
                           cj snowmanxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxxx);
                           afh snowmanxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxx).c();
                           if (snowmanxxxxxxxxxxxxxxx.t() == arm.a || snowmanxxxxxxxxxxxxxxx.t() == arm.j || snowmanxxxxxxxxxxxxxxx.t() == arm.l) {
                              this.a(snowman, snowmanxxxxxxxxxxxxxx, this.f);
                           }
                        }
                     }
                  }
               }

               for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman; snowmanxxxxxxx++) {
                  afh snowmanxxxxxxxx = snowman.p(snowman.b(snowmanxxxxxxx)).c();
                  if (snowmanxxxxxxxx.t() == arm.a || snowmanxxxxxxxx.t() == arm.j || snowmanxxxxxxxx.t() == arm.l) {
                     this.a(snowman, snowman.b(snowmanxxxxxxx), this.e);
                     if (this.d && snowmanxxxxxxx > 0) {
                        if (snowman.nextInt(3) > 0 && snowman.d(snowman.a(-1, snowmanxxxxxxx, 0))) {
                           this.a(snowman, snowman.a(-1, snowmanxxxxxxx, 0), akk.N);
                        }

                        if (snowman.nextInt(3) > 0 && snowman.d(snowman.a(1, snowmanxxxxxxx, 0))) {
                           this.a(snowman, snowman.a(1, snowmanxxxxxxx, 0), akk.P);
                        }

                        if (snowman.nextInt(3) > 0 && snowman.d(snowman.a(0, snowmanxxxxxxx, -1))) {
                           this.a(snowman, snowman.a(0, snowmanxxxxxxx, -1), akk.O);
                        }

                        if (snowman.nextInt(3) > 0 && snowman.d(snowman.a(0, snowmanxxxxxxx, 1))) {
                           this.a(snowman, snowman.a(0, snowmanxxxxxxx, 1), akk.b);
                        }
                     }
                  }
               }

               if (this.d) {
                  for (int snowmanxxxxxxxx = snowman.o() - 3 + snowman; snowmanxxxxxxxx <= snowman.o() + snowman; snowmanxxxxxxxx++) {
                     int snowmanxxxxxxxxx = snowmanxxxxxxxx - (snowman.o() + snowman);
                     int snowmanxxxxxxxxxx = 2 - snowmanxxxxxxxxx / 2;
                     cj.a snowmanxxxxxxxxxxx = new cj.a();

                     for (int snowmanxxxxxxxxxxxxx = snowman.n() - snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxxx <= snowman.n() + snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxxx = snowman.p() - snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxxxx <= snowman.p() + snowmanxxxxxxxxxx; snowmanxxxxxxxxxxxxxx++) {
                           snowmanxxxxxxxxxxx.c(snowmanxxxxxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxxxxxxx);
                           if (snowman.p(snowmanxxxxxxxxxxx).c().t() == arm.j) {
                              cj snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.e();
                              cj snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.f();
                              cj snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.c();
                              cj snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.d();
                              if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(snowman, snowmanxxxxxxxxxxxxxxx, akk.N);
                              }

                              if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(snowman, snowmanxxxxxxxxxxxxxxxx, akk.P);
                              }

                              if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(snowman, snowmanxxxxxxxxxxxxxxxxx, akk.O);
                              }

                              if (snowman.nextInt(4) == 0 && snowman.p(snowmanxxxxxxxxxxxxxxxxxx).c().t() == arm.a) {
                                 this.b(snowman, snowmanxxxxxxxxxxxxxxxxxx, akk.b);
                              }
                           }
                        }
                     }
                  }

                  if (snowman.nextInt(5) == 0 && snowman > 5) {
                     for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < 2; snowmanxxxxxxxx++) {
                        for (cq snowmanxxxxxxxxx : cq.c.a) {
                           if (snowman.nextInt(4 - snowmanxxxxxxxx) == 0) {
                              cq snowmanxxxxxxxxxx = snowmanxxxxxxxxx.d();
                              this.a(snowman, snowman.nextInt(3), snowman.a(snowmanxxxxxxxxxx.g(), snowman - 5 + snowmanxxxxxxxx, snowmanxxxxxxxxxx.i()), snowmanxxxxxxxxx);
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

   private void a(adm var1, int var2, cj var3, cq var4) {
      this.a(snowman, snowman, afi.bN.Q().a(afu.a, snowman).a(afu.O, snowman));
   }

   private void a(adm var1, cj var2, amk var3) {
      this.a(snowman, snowman, afi.bn.Q().a(snowman, true));
   }

   private void b(adm var1, cj var2, amk var3) {
      this.a(snowman, snowman, snowman);
      int snowman = 4;

      for (cj var5 = snowman.b(); snowman.p(var5).c().t() == arm.a && snowman > 0; snowman--) {
         this.a(snowman, var5, snowman);
         var5 = var5.b();
      }
   }
}
