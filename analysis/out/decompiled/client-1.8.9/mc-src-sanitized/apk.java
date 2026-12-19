import java.util.Random;

public class apk extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.b);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);

   public apk() {
      super(false);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = snowman.nextInt(5) + 7;
      int snowmanx = snowman - snowman.nextInt(2) - 3;
      int snowmanxx = snowman - snowmanx;
      int snowmanxxx = 1 + snowman.nextInt(snowmanxx + 1);
      boolean snowmanxxxx = true;
      if (snowman.o() >= 1 && snowman.o() + snowman + 1 <= 256) {
         for (int snowmanxxxxx = snowman.o(); snowmanxxxxx <= snowman.o() + 1 + snowman && snowmanxxxx; snowmanxxxxx++) {
            int snowmanxxxxxx = 1;
            if (snowmanxxxxx - snowman.o() < snowmanx) {
               snowmanxxxxxx = 0;
            } else {
               snowmanxxxxxx = snowmanxxx;
            }

            cj.a snowmanxxxxxxx = new cj.a();

            for (int snowmanxxxxxxxx = snowman.n() - snowmanxxxxxx; snowmanxxxxxxxx <= snowman.n() + snowmanxxxxxx && snowmanxxxx; snowmanxxxxxxxx++) {
               for (int snowmanxxxxxxxxx = snowman.p() - snowmanxxxxxx; snowmanxxxxxxxxx <= snowman.p() + snowmanxxxxxx && snowmanxxxx; snowmanxxxxxxxxx++) {
                  if (snowmanxxxxx < 0 || snowmanxxxxx >= 256) {
                     snowmanxxxx = false;
                  } else if (!this.a(snowman.p(snowmanxxxxxxx.c(snowmanxxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxx)).c())) {
                     snowmanxxxx = false;
                  }
               }
            }
         }

         if (!snowmanxxxx) {
            return false;
         } else {
            afh snowmanxxxxx = snowman.p(snowman.b()).c();
            if ((snowmanxxxxx == afi.c || snowmanxxxxx == afi.d) && snowman.o() < 256 - snowman - 1) {
               this.a(snowman, snowman.b());
               int snowmanxxxxxx = 0;

               for (int snowmanxxxxxxx = snowman.o() + snowman; snowmanxxxxxxx >= snowman.o() + snowmanx; snowmanxxxxxxx--) {
                  for (int snowmanxxxxxxxx = snowman.n() - snowmanxxxxxx; snowmanxxxxxxxx <= snowman.n() + snowmanxxxxxx; snowmanxxxxxxxx++) {
                     int snowmanxxxxxxxxxx = snowmanxxxxxxxx - snowman.n();

                     for (int snowmanxxxxxxxxxxx = snowman.p() - snowmanxxxxxx; snowmanxxxxxxxxxxx <= snowman.p() + snowmanxxxxxx; snowmanxxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx - snowman.p();
                        if (Math.abs(snowmanxxxxxxxxxx) != snowmanxxxxxx || Math.abs(snowmanxxxxxxxxxxxx) != snowmanxxxxxx || snowmanxxxxxx <= 0) {
                           cj snowmanxxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxx);
                           if (!snowman.p(snowmanxxxxxxxxxxxxx).c().o()) {
                              this.a(snowman, snowmanxxxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }

                  if (snowmanxxxxxx >= 1 && snowmanxxxxxxx == snowman.o() + snowmanx + 1) {
                     snowmanxxxxxx--;
                  } else if (snowmanxxxxxx < snowmanxxx) {
                     snowmanxxxxxx++;
                  }
               }

               for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowman - 1; snowmanxxxxxxx++) {
                  afh snowmanxxxxxxxx = snowman.p(snowman.b(snowmanxxxxxxx)).c();
                  if (snowmanxxxxxxxx.t() == arm.a || snowmanxxxxxxxx.t() == arm.j) {
                     this.a(snowman, snowman.b(snowmanxxxxxxx), a);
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
}
