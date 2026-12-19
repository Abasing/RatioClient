import java.util.Random;

public class aoj extends aoh {
   private static final alz a = afi.r.Q().a(ail.b, aio.a.c);
   private static final alz b = afi.t.Q().a(aik.Q, aio.a.c).a(aik.b, false);
   private boolean c;

   public aoj(boolean var1, boolean var2) {
      super(☃);
      this.c = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int ☃ = ☃.nextInt(3) + 5;
      if (this.c) {
         ☃ += ☃.nextInt(7);
      }

      boolean ☃x = true;
      if (☃.o() >= 1 && ☃.o() + ☃ + 1 <= 256) {
         for (int ☃xx = ☃.o(); ☃xx <= ☃.o() + 1 + ☃; ☃xx++) {
            int ☃xxx = 1;
            if (☃xx == ☃.o()) {
               ☃xxx = 0;
            }

            if (☃xx >= ☃.o() + 1 + ☃ - 2) {
               ☃xxx = 2;
            }

            cj.a ☃xxxx = new cj.a();

            for (int ☃xxxxx = ☃.n() - ☃xxx; ☃xxxxx <= ☃.n() + ☃xxx && ☃x; ☃xxxxx++) {
               for (int ☃xxxxxx = ☃.p() - ☃xxx; ☃xxxxxx <= ☃.p() + ☃xxx && ☃x; ☃xxxxxx++) {
                  if (☃xx < 0 || ☃xx >= 256) {
                     ☃x = false;
                  } else if (!this.a(☃.p(☃xxxx.c(☃xxxxx, ☃xx, ☃xxxxxx)).c())) {
                     ☃x = false;
                  }
               }
            }
         }

         if (!☃x) {
            return false;
         } else {
            afh ☃xx = ☃.p(☃.b()).c();
            if ((☃xx == afi.c || ☃xx == afi.d || ☃xx == afi.ak) && ☃.o() < 256 - ☃ - 1) {
               this.a(☃, ☃.b());

               for (int ☃xxxx = ☃.o() - 3 + ☃; ☃xxxx <= ☃.o() + ☃; ☃xxxx++) {
                  int ☃xxxxx = ☃xxxx - (☃.o() + ☃);
                  int ☃xxxxxxx = 1 - ☃xxxxx / 2;

                  for (int ☃xxxxxxxx = ☃.n() - ☃xxxxxxx; ☃xxxxxxxx <= ☃.n() + ☃xxxxxxx; ☃xxxxxxxx++) {
                     int ☃xxxxxxxxx = ☃xxxxxxxx - ☃.n();

                     for (int ☃xxxxxxxxxx = ☃.p() - ☃xxxxxxx; ☃xxxxxxxxxx <= ☃.p() + ☃xxxxxxx; ☃xxxxxxxxxx++) {
                        int ☃xxxxxxxxxxx = ☃xxxxxxxxxx - ☃.p();
                        if (Math.abs(☃xxxxxxxxx) != ☃xxxxxxx || Math.abs(☃xxxxxxxxxxx) != ☃xxxxxxx || ☃.nextInt(2) != 0 && ☃xxxxx != 0) {
                           cj ☃xxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxx, ☃xxxxxxxxxx);
                           afh ☃xxxxxxxxxxxxx = ☃.p(☃xxxxxxxxxxxx).c();
                           if (☃xxxxxxxxxxxxx.t() == arm.a || ☃xxxxxxxxxxxxx.t() == arm.j) {
                              this.a(☃, ☃xxxxxxxxxxxx, b);
                           }
                        }
                     }
                  }
               }

               for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
                  afh ☃xxxxx = ☃.p(☃.b(☃xxxx)).c();
                  if (☃xxxxx.t() == arm.a || ☃xxxxx.t() == arm.j) {
                     this.a(☃, ☃.b(☃xxxx), a);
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
