import java.util.Random;

public class aps extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.b);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);

   public aps(boolean var1) {
      super(☃);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = ☃.nextInt(4) + 6;
      int ☃x = 1 + ☃.nextInt(2);
      int ☃xx = ☃ - ☃x;
      int ☃xxx = 2 + ☃.nextInt(2);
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
                  if (☃xxxxx >= 0 && ☃xxxxx < 256) {
                     afh ☃xxxxxxxxxx = ☃.p(☃xxxxxxx.c(☃xxxxxxxx, ☃xxxxx, ☃xxxxxxxxx)).c();
                     if (☃xxxxxxxxxx.t() != arm.a && ☃xxxxxxxxxx.t() != arm.j) {
                        ☃xxxx = false;
                     }
                  } else {
                     ☃xxxx = false;
                  }
               }
            }
         }

         if (!☃xxxx) {
            return false;
         } else {
            afh ☃xxxxx = ☃.p(☃.b()).c();
            if ((☃xxxxx == afi.c || ☃xxxxx == afi.d || ☃xxxxx == afi.ak) && ☃.o() < 256 - ☃ - 1) {
               this.a(☃, ☃.b());
               int ☃xxxxxx = ☃.nextInt(2);
               int ☃xxxxxxx = 1;
               int ☃xxxxxxxx = 0;

               for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx <= ☃xx; ☃xxxxxxxxxx++) {
                  int ☃xxxxxxxxxxx = ☃.o() + ☃ - ☃xxxxxxxxxx;

                  for (int ☃xxxxxxxxxxxx = ☃.n() - ☃xxxxxx; ☃xxxxxxxxxxxx <= ☃.n() + ☃xxxxxx; ☃xxxxxxxxxxxx++) {
                     int ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxxx - ☃.n();

                     for (int ☃xxxxxxxxxxxxxx = ☃.p() - ☃xxxxxx; ☃xxxxxxxxxxxxxx <= ☃.p() + ☃xxxxxx; ☃xxxxxxxxxxxxxx++) {
                        int ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx - ☃.p();
                        if (Math.abs(☃xxxxxxxxxxxxx) != ☃xxxxxx || Math.abs(☃xxxxxxxxxxxxxxx) != ☃xxxxxx || ☃xxxxxx <= 0) {
                           cj ☃xxxxxxxxxxxxxxxx = new cj(☃xxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxxxx);
                           if (!☃.p(☃xxxxxxxxxxxxxxxx).c().o()) {
                              this.a(☃, ☃xxxxxxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }

                  if (☃xxxxxx >= ☃xxxxxxx) {
                     ☃xxxxxx = ☃xxxxxxxx;
                     ☃xxxxxxxx = 1;
                     if (++☃xxxxxxx > ☃xxx) {
                        ☃xxxxxxx = ☃xxx;
                     }
                  } else {
                     ☃xxxxxx++;
                  }
               }

               int ☃xxxxxxxxxx = ☃.nextInt(3);

               for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃ - ☃xxxxxxxxxx; ☃xxxxxxxxxxx++) {
                  afh ☃xxxxxxxxxxxx = ☃.p(☃.b(☃xxxxxxxxxxx)).c();
                  if (☃xxxxxxxxxxxx.t() == arm.a || ☃xxxxxxxxxxxx.t() == arm.j) {
                     this.a(☃, ☃.b(☃xxxxxxxxxxx), a);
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
