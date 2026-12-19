import java.util.Random;

public abstract class apg extends aoh {
   protected final int a;
   protected final alz b;
   protected final alz c;
   protected int d;

   public apg(boolean var1, int var2, int var3, alz var4, alz var5) {
      super(☃);
      this.a = ☃;
      this.d = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   protected int a(Random var1) {
      int ☃ = ☃.nextInt(3) + this.a;
      if (this.d > 1) {
         ☃ += ☃.nextInt(this.d);
      }

      return ☃;
   }

   private boolean c(adm var1, cj var2, int var3) {
      boolean ☃ = true;
      if (☃.o() >= 1 && ☃.o() + ☃ + 1 <= 256) {
         for (int ☃x = 0; ☃x <= 1 + ☃; ☃x++) {
            int ☃xx = 2;
            if (☃x == 0) {
               ☃xx = 1;
            } else if (☃x >= 1 + ☃ - 2) {
               ☃xx = 2;
            }

            for (int ☃xxx = -☃xx; ☃xxx <= ☃xx && ☃; ☃xxx++) {
               for (int ☃xxxx = -☃xx; ☃xxxx <= ☃xx && ☃; ☃xxxx++) {
                  if (☃.o() + ☃x < 0 || ☃.o() + ☃x >= 256 || !this.a(☃.p(☃.a(☃xxx, ☃x, ☃xxxx)).c())) {
                     ☃ = false;
                  }
               }
            }
         }

         return ☃;
      } else {
         return false;
      }
   }

   private boolean a(cj var1, adm var2) {
      cj ☃ = ☃.b();
      afh ☃x = ☃.p(☃).c();
      if ((☃x == afi.c || ☃x == afi.d) && ☃.o() >= 2) {
         this.a(☃, ☃);
         this.a(☃, ☃.f());
         this.a(☃, ☃.d());
         this.a(☃, ☃.d().f());
         return true;
      } else {
         return false;
      }
   }

   protected boolean a(adm var1, Random var2, cj var3, int var4) {
      return this.c(☃, ☃, ☃) && this.a(☃, ☃);
   }

   protected void a(adm var1, cj var2, int var3) {
      int ☃ = ☃ * ☃;

      for (int ☃x = -☃; ☃x <= ☃ + 1; ☃x++) {
         for (int ☃xx = -☃; ☃xx <= ☃ + 1; ☃xx++) {
            int ☃xxx = ☃x - 1;
            int ☃xxxx = ☃xx - 1;
            if (☃x * ☃x + ☃xx * ☃xx <= ☃ || ☃xxx * ☃xxx + ☃xxxx * ☃xxxx <= ☃ || ☃x * ☃x + ☃xxxx * ☃xxxx <= ☃ || ☃xxx * ☃xxx + ☃xx * ☃xx <= ☃) {
               cj ☃xxxxx = ☃.a(☃x, 0, ☃xx);
               arm ☃xxxxxx = ☃.p(☃xxxxx).c().t();
               if (☃xxxxxx == arm.a || ☃xxxxxx == arm.j) {
                  this.a(☃, ☃xxxxx, this.c);
               }
            }
         }
      }
   }

   protected void b(adm var1, cj var2, int var3) {
      int ☃ = ☃ * ☃;

      for (int ☃x = -☃; ☃x <= ☃; ☃x++) {
         for (int ☃xx = -☃; ☃xx <= ☃; ☃xx++) {
            if (☃x * ☃x + ☃xx * ☃xx <= ☃) {
               cj ☃xxx = ☃.a(☃x, 0, ☃xx);
               arm ☃xxxx = ☃.p(☃xxx).c().t();
               if (☃xxxx == arm.a || ☃xxxx == arm.j) {
                  this.a(☃, ☃xxx, this.c);
               }
            }
         }
      }
   }
}
