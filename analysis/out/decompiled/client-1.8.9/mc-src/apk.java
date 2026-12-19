import java.util.Random;

public class apk extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.b);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);

   public apk() {
      super(false);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = ☃.nextInt(5) + 7;
      int ☃x = ☃ - ☃.nextInt(2) - 3;
      int ☃xx = ☃ - ☃x;
      int ☃xxx = 1 + ☃.nextInt(☃xx + 1);
      boolean ☃xxxx = true;
      if (☃.o() >= 1 && ☃.o() + ☃ + 1 <= 256) {
         for (int ☃xxxxx = ☃.o(); ☃xxxxx <= ☃.o() + 1 + ☃ && ☃xxxx; ☃xxxxx++) {
            int ☃xxxxxx = 1;
            if (☃xxxxx - ☃.o() < ☃x) {
               ☃xxxxxx = 0;
            } else {
               ☃xxxxxx = ☃xxx;
            }

            cj.a ☃xxxxxxx = new cj.a();

            for (int ☃xxxxxxxx = ☃.n() - ☃xxxxxx; ☃xxxxxxxx <= ☃.n() + ☃xxxxxx && ☃xxxx; ☃xxxxxxxx++) {
               for (int ☃xxxxxxxxx = ☃.p() - ☃xxxxxx; ☃xxxxxxxxx <= ☃.p() + ☃xxxxxx && ☃xxxx; ☃xxxxxxxxx++) {
                  if (☃xxxxx < 0 || ☃xxxxx >= 256) {
                     ☃xxxx = false;
                  } else if (!this.a(☃.p(☃xxxxxxx.c(☃xxxxxxxx, ☃xxxxx, ☃xxxxxxxxx)).c())) {
                     ☃xxxx = false;
                  }
               }
            }
         }

         if (!☃xxxx) {
            return false;
         } else {
            afh ☃xxxxx = ☃.p(☃.b()).c();
            if ((☃xxxxx == afi.c || ☃xxxxx == afi.d) && ☃.o() < 256 - ☃ - 1) {
               this.a(☃, ☃.b());
               int ☃xxxxxx = 0;

               for (int ☃xxxxxxx = ☃.o() + ☃; ☃xxxxxxx >= ☃.o() + ☃x; ☃xxxxxxx--) {
                  for (int ☃xxxxxxxx = ☃.n() - ☃xxxxxx; ☃xxxxxxxx <= ☃.n() + ☃xxxxxx; ☃xxxxxxxx++) {
                     int ☃xxxxxxxxxx = ☃xxxxxxxx - ☃.n();

                     for (int ☃xxxxxxxxxxx = ☃.p() - ☃xxxxxx; ☃xxxxxxxxxxx <= ☃.p() + ☃xxxxxx; ☃xxxxxxxxxxx++) {
                        int ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx - ☃.p();
                        if (Math.abs(☃xxxxxxxxxx) != ☃xxxxxx || Math.abs(☃xxxxxxxxxxxx) != ☃xxxxxx || ☃xxxxxx <= 0) {
                           cj ☃xxxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxx);
                           if (!☃.p(☃xxxxxxxxxxxxx).c().o()) {
                              this.a(☃, ☃xxxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }

                  if (☃xxxxxx >= 1 && ☃xxxxxxx == ☃.o() + ☃x + 1) {
                     ☃xxxxxx--;
                  } else if (☃xxxxxx < ☃xxx) {
                     ☃xxxxxx++;
                  }
               }

               for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃ - 1; ☃xxxxxxx++) {
                  afh ☃xxxxxxxx = ☃.p(☃.b(☃xxxxxxx)).c();
                  if (☃xxxxxxxx.t() == arm.a || ☃xxxxxxxx.t() == arm.j) {
                     this.a(☃, ☃.b(☃xxxxxxx), a);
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
