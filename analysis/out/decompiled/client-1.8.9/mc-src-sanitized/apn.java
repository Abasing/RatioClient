import java.util.Random;

public class apn extends aoh {
   private static final alz a = afi.s.Q().a(aig.b, aio.a.f);
   private static final alz b = afi.u.Q().a(aif.Q, aio.a.f).a(ahs.b, false);

   public apn(boolean var1) {
      super(snowman);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = snowman.nextInt(3) + snowman.nextInt(2) + 6;
      int snowmanx = snowman.n();
      int snowmanxx = snowman.o();
      int snowmanxxx = snowman.p();
      if (snowmanxx >= 1 && snowmanxx + snowman + 1 < 256) {
         cj snowmanxxxx = snowman.b();
         afh snowmanxxxxx = snowman.p(snowmanxxxx).c();
         if (snowmanxxxxx != afi.c && snowmanxxxxx != afi.d) {
            return false;
         } else if (!this.a(snowman, snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowmanxxxx);
            this.a(snowman, snowmanxxxx.f());
            this.a(snowman, snowmanxxxx.d());
            this.a(snowman, snowmanxxxx.d().f());
            cq snowmanxxxxxx = cq.c.a.a(snowman);
            int snowmanxxxxxxx = snowman - snowman.nextInt(4);
            int snowmanxxxxxxxx = 2 - snowman.nextInt(3);
            int snowmanxxxxxxxxx = snowmanx;
            int snowmanxxxxxxxxxx = snowmanxxx;
            int snowmanxxxxxxxxxxx = snowmanxx + snowman - 1;

            for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxxx++) {
               if (snowmanxxxxxxxxxxxx >= snowmanxxxxxxx && snowmanxxxxxxxx > 0) {
                  snowmanxxxxxxxxx += snowmanxxxxxx.g();
                  snowmanxxxxxxxxxx += snowmanxxxxxx.i();
                  snowmanxxxxxxxx--;
               }

               int snowmanxxxxxxxxxxxxx = snowmanxx + snowmanxxxxxxxxxxxx;
               cj snowmanxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxx);
               arm snowmanxxxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxxxx).c().t();
               if (snowmanxxxxxxxxxxxxxxx == arm.a || snowmanxxxxxxxxxxxxxxx == arm.j) {
                  this.b(snowman, snowmanxxxxxxxxxxxxxx);
                  this.b(snowman, snowmanxxxxxxxxxxxxxx.f());
                  this.b(snowman, snowmanxxxxxxxxxxxxxx.d());
                  this.b(snowman, snowmanxxxxxxxxxxxxxx.f().d());
               }
            }

            for (int snowmanxxxxxxxxxxxx = -2; snowmanxxxxxxxxxxxx <= 0; snowmanxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxx = -2; snowmanxxxxxxxxxxxxx <= 0; snowmanxxxxxxxxxxxxx++) {
                  int snowmanxxxxxxxxxxxxxx = -1;
                  this.a(snowman, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxx);
                  this.a(snowman, 1 + snowmanxxxxxxxxx - snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxx);
                  this.a(snowman, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx, 1 + snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxx);
                  this.a(snowman, 1 + snowmanxxxxxxxxx - snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx, 1 + snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxx);
                  if ((snowmanxxxxxxxxxxxx > -2 || snowmanxxxxxxxxxxxxx > -1) && (snowmanxxxxxxxxxxxx != -1 || snowmanxxxxxxxxxxxxx != -2)) {
                     int var28 = 1;
                     this.a(snowman, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + var28, snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxx);
                     this.a(snowman, 1 + snowmanxxxxxxxxx - snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + var28, snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxx);
                     this.a(snowman, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + var28, 1 + snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxx);
                     this.a(snowman, 1 + snowmanxxxxxxxxx - snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx + var28, 1 + snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxx);
                  }
               }
            }

            if (snowman.nextBoolean()) {
               this.a(snowman, snowmanxxxxxxxxx, snowmanxxxxxxxxxxx + 2, snowmanxxxxxxxxxx);
               this.a(snowman, snowmanxxxxxxxxx + 1, snowmanxxxxxxxxxxx + 2, snowmanxxxxxxxxxx);
               this.a(snowman, snowmanxxxxxxxxx + 1, snowmanxxxxxxxxxxx + 2, snowmanxxxxxxxxxx + 1);
               this.a(snowman, snowmanxxxxxxxxx, snowmanxxxxxxxxxxx + 2, snowmanxxxxxxxxxx + 1);
            }

            for (int snowmanxxxxxxxxxxxx = -3; snowmanxxxxxxxxxxxx <= 4; snowmanxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxxx = -3; snowmanxxxxxxxxxxxxxx <= 4; snowmanxxxxxxxxxxxxxx++) {
                  if ((snowmanxxxxxxxxxxxx != -3 || snowmanxxxxxxxxxxxxxx != -3)
                     && (snowmanxxxxxxxxxxxx != -3 || snowmanxxxxxxxxxxxxxx != 4)
                     && (snowmanxxxxxxxxxxxx != 4 || snowmanxxxxxxxxxxxxxx != -3)
                     && (snowmanxxxxxxxxxxxx != 4 || snowmanxxxxxxxxxxxxxx != 4)
                     && (Math.abs(snowmanxxxxxxxxxxxx) < 3 || Math.abs(snowmanxxxxxxxxxxxxxx) < 3)) {
                     this.a(snowman, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxx);
                  }
               }
            }

            for (int snowmanxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxx <= 2; snowmanxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxx <= 2; snowmanxxxxxxxxxxxxxxx++) {
                  if ((snowmanxxxxxxxxxxxx < 0 || snowmanxxxxxxxxxxxx > 1 || snowmanxxxxxxxxxxxxxxx < 0 || snowmanxxxxxxxxxxxxxxx > 1) && snowman.nextInt(3) <= 0) {
                     int snowmanxxxxxxxxxxxxxxxx = snowman.nextInt(3) + 2;

                     for (int snowmanxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxx; snowmanxxxxxxxxxxxxxxxxx++) {
                        this.b(snowman, new cj(snowmanx + snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxx - 1, snowmanxxx + snowmanxxxxxxxxxxxxxxx));
                     }

                     for (int snowmanxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxx <= 1; snowmanxxxxxxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxxxxxxx = -1; snowmanxxxxxxxxxxxxxxxxxx <= 1; snowmanxxxxxxxxxxxxxxxxxx++) {
                           this.a(snowman, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx);
                        }
                     }

                     for (int snowmanxxxxxxxxxxxxxxxxx = -2; snowmanxxxxxxxxxxxxxxxxx <= 2; snowmanxxxxxxxxxxxxxxxxx++) {
                        for (int snowmanxxxxxxxxxxxxxxxxxx = -2; snowmanxxxxxxxxxxxxxxxxxx <= 2; snowmanxxxxxxxxxxxxxxxxxx++) {
                           if (Math.abs(snowmanxxxxxxxxxxxxxxxxx) != 2 || Math.abs(snowmanxxxxxxxxxxxxxxxxxx) != 2) {
                              this.a(snowman, snowmanxxxxxxxxx + snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx - 1, snowmanxxxxxxxxxx + snowmanxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx);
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
      int snowman = snowman.n();
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p();
      cj.a snowmanxxx = new cj.a();

      for (int snowmanxxxx = 0; snowmanxxxx <= snowman + 1; snowmanxxxx++) {
         int snowmanxxxxx = 1;
         if (snowmanxxxx == 0) {
            snowmanxxxxx = 0;
         }

         if (snowmanxxxx >= snowman - 1) {
            snowmanxxxxx = 2;
         }

         for (int snowmanxxxxxx = -snowmanxxxxx; snowmanxxxxxx <= snowmanxxxxx; snowmanxxxxxx++) {
            for (int snowmanxxxxxxx = -snowmanxxxxx; snowmanxxxxxxx <= snowmanxxxxx; snowmanxxxxxxx++) {
               if (!this.a(snowman.p(snowmanxxx.c(snowman + snowmanxxxxxx, snowmanx + snowmanxxxx, snowmanxx + snowmanxxxxxxx)).c())) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private void b(adm var1, cj var2) {
      if (this.a(snowman.p(snowman).c())) {
         this.a(snowman, snowman, a);
      }
   }

   private void a(adm var1, int var2, int var3, int var4) {
      cj snowman = new cj(snowman, snowman, snowman);
      afh snowmanx = snowman.p(snowman).c();
      if (snowmanx.t() == arm.a) {
         this.a(snowman, snowman, b);
      }
   }
}
