import java.util.Random;

public class aps extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.b);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);

   public aps(boolean var1) {
      super(snowman);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = snowman.nextInt(4) + 6;
      int snowmanx = 1 + snowman.nextInt(2);
      int snowmanxx = snowman - snowmanx;
      int snowmanxxx = 2 + snowman.nextInt(2);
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
                  if (snowmanxxxxx >= 0 && snowmanxxxxx < 256) {
                     afh snowmanxxxxxxxxxx = snowman.p(snowmanxxxxxxx.c(snowmanxxxxxxxx, snowmanxxxxx, snowmanxxxxxxxxx)).c();
                     if (snowmanxxxxxxxxxx.t() != arm.a && snowmanxxxxxxxxxx.t() != arm.j) {
                        snowmanxxxx = false;
                     }
                  } else {
                     snowmanxxxx = false;
                  }
               }
            }
         }

         if (!snowmanxxxx) {
            return false;
         } else {
            afh snowmanxxxxx = snowman.p(snowman.b()).c();
            if ((snowmanxxxxx == afi.c || snowmanxxxxx == afi.d || snowmanxxxxx == afi.ak) && snowman.o() < 256 - snowman - 1) {
               this.a(snowman, snowman.b());
               int snowmanxxxxxx = snowman.nextInt(2);
               int snowmanxxxxxxx = 1;
               int snowmanxxxxxxxx = 0;

               for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx <= snowmanxx; snowmanxxxxxxxxxx++) {
                  int snowmanxxxxxxxxxxx = snowman.o() + snowman - snowmanxxxxxxxxxx;

                  for (int snowmanxxxxxxxxxxxx = snowman.n() - snowmanxxxxxx; snowmanxxxxxxxxxxxx <= snowman.n() + snowmanxxxxxx; snowmanxxxxxxxxxxxx++) {
                     int snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx - snowman.n();

                     for (int snowmanxxxxxxxxxxxxxx = snowman.p() - snowmanxxxxxx; snowmanxxxxxxxxxxxxxx <= snowman.p() + snowmanxxxxxx; snowmanxxxxxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx - snowman.p();
                        if (Math.abs(snowmanxxxxxxxxxxxxx) != snowmanxxxxxx || Math.abs(snowmanxxxxxxxxxxxxxxx) != snowmanxxxxxx || snowmanxxxxxx <= 0) {
                           cj snowmanxxxxxxxxxxxxxxxx = new cj(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx);
                           if (!snowman.p(snowmanxxxxxxxxxxxxxxxx).c().o()) {
                              this.a(snowman, snowmanxxxxxxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }

                  if (snowmanxxxxxx >= snowmanxxxxxxx) {
                     snowmanxxxxxx = snowmanxxxxxxxx;
                     snowmanxxxxxxxx = 1;
                     if (++snowmanxxxxxxx > snowmanxxx) {
                        snowmanxxxxxxx = snowmanxxx;
                     }
                  } else {
                     snowmanxxxxxx++;
                  }
               }

               int snowmanxxxxxxxxxx = snowman.nextInt(3);

               for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowman - snowmanxxxxxxxxxx; snowmanxxxxxxxxxxx++) {
                  afh snowmanxxxxxxxxxxxx = snowman.p(snowman.b(snowmanxxxxxxxxxxx)).c();
                  if (snowmanxxxxxxxxxxxx.t() == arm.a || snowmanxxxxxxxxxxxx.t() == arm.j) {
                     this.a(snowman, snowman.b(snowmanxxxxxxxxxxx), a);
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
