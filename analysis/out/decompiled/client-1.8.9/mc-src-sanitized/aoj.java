import java.util.Random;

public class aoj extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.c);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.c).a(aik.b, false);
   private boolean c;

   public aoj(boolean var1, boolean var2) {
      super(snowman);
      this.c = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = snowman.nextInt(3) + 5;
      if (this.c) {
         snowman += snowman.nextInt(7);
      }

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

               for (int snowmanxxxx = snowman.o() - 3 + snowman; snowmanxxxx <= snowman.o() + snowman; snowmanxxxx++) {
                  int snowmanxxxxx = snowmanxxxx - (snowman.o() + snowman);
                  int snowmanxxxxxxx = 1 - snowmanxxxxx / 2;

                  for (int snowmanxxxxxxxx = snowman.n() - snowmanxxxxxxx; snowmanxxxxxxxx <= snowman.n() + snowmanxxxxxxx; snowmanxxxxxxxx++) {
                     int snowmanxxxxxxxxx = snowmanxxxxxxxx - snowman.n();

                     for (int snowmanxxxxxxxxxx = snowman.p() - snowmanxxxxxxx; snowmanxxxxxxxxxx <= snowman.p() + snowmanxxxxxxx; snowmanxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx - snowman.p();
                        if (Math.abs(snowmanxxxxxxxxx) != snowmanxxxxxxx || Math.abs(snowmanxxxxxxxxxxx) != snowmanxxxxxxx || snowman.nextInt(2) != 0 && snowmanxxxxx != 0) {
                           cj snowmanxxxxxxxxxxxx = new cj(snowmanxxxxxxxx, snowmanxxxx, snowmanxxxxxxxxxx);
                           afh snowmanxxxxxxxxxxxxx = snowman.p(snowmanxxxxxxxxxxxx).c();
                           if (snowmanxxxxxxxxxxxxx.t() == arm.a || snowmanxxxxxxxxxxxxx.t() == arm.j) {
                              this.a(snowman, snowmanxxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }
               }

               for (int snowmanxxxx = 0; snowmanxxxx < snowman; snowmanxxxx++) {
                  afh snowmanxxxxx = snowman.p(snowman.b(snowmanxxxx)).c();
                  if (snowmanxxxxx.t() == arm.a || snowmanxxxxx.t() == arm.j) {
                     this.a(snowman, snowman.b(snowmanxxxx), a);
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
