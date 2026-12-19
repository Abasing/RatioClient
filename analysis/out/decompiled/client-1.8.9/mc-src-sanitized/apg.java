import java.util.Random;

public abstract class apg extends aoh {
   protected final int a;
   protected final alz b;
   protected final alz c;
   protected int d;

   public apg(boolean var1, int var2, int var3, alz var4, alz var5) {
      super(snowman);
      this.a = snowman;
      this.d = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   protected int a(Random var1) {
      int snowman = snowman.nextInt(3) + this.a;
      if (this.d > 1) {
         snowman += snowman.nextInt(this.d);
      }

      return snowman;
   }

   private boolean c(adm var1, cj var2, int var3) {
      boolean snowman = true;
      if (snowman.o() >= 1 && snowman.o() + snowman + 1 <= 256) {
         for (int snowmanx = 0; snowmanx <= 1 + snowman; snowmanx++) {
            int snowmanxx = 2;
            if (snowmanx == 0) {
               snowmanxx = 1;
            } else if (snowmanx >= 1 + snowman - 2) {
               snowmanxx = 2;
            }

            for (int snowmanxxx = -snowmanxx; snowmanxxx <= snowmanxx && snowman; snowmanxxx++) {
               for (int snowmanxxxx = -snowmanxx; snowmanxxxx <= snowmanxx && snowman; snowmanxxxx++) {
                  if (snowman.o() + snowmanx < 0 || snowman.o() + snowmanx >= 256 || !this.a(snowman.p(snowman.a(snowmanxxx, snowmanx, snowmanxxxx)).c())) {
                     snowman = false;
                  }
               }
            }
         }

         return snowman;
      } else {
         return false;
      }
   }

   private boolean a(cj var1, adm var2) {
      cj snowman = snowman.b();
      afh snowmanx = snowman.p(snowman).c();
      if ((snowmanx == afi.c || snowmanx == afi.d) && snowman.o() >= 2) {
         this.a(snowman, snowman);
         this.a(snowman, snowman.f());
         this.a(snowman, snowman.d());
         this.a(snowman, snowman.d().f());
         return true;
      } else {
         return false;
      }
   }

   protected boolean a(adm var1, Random var2, cj var3, int var4) {
      return this.c(snowman, snowman, snowman) && this.a(snowman, snowman);
   }

   protected void a(adm var1, cj var2, int var3) {
      int snowman = snowman * snowman;

      for (int snowmanx = -snowman; snowmanx <= snowman + 1; snowmanx++) {
         for (int snowmanxx = -snowman; snowmanxx <= snowman + 1; snowmanxx++) {
            int snowmanxxx = snowmanx - 1;
            int snowmanxxxx = snowmanxx - 1;
            if (snowmanx * snowmanx + snowmanxx * snowmanxx <= snowman || snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx <= snowman || snowmanx * snowmanx + snowmanxxxx * snowmanxxxx <= snowman || snowmanxxx * snowmanxxx + snowmanxx * snowmanxx <= snowman) {
               cj snowmanxxxxx = snowman.a(snowmanx, 0, snowmanxx);
               arm snowmanxxxxxx = snowman.p(snowmanxxxxx).c().t();
               if (snowmanxxxxxx == arm.a || snowmanxxxxxx == arm.j) {
                  this.a(snowman, snowmanxxxxx, this.c);
               }
            }
         }
      }
   }

   protected void b(adm var1, cj var2, int var3) {
      int snowman = snowman * snowman;

      for (int snowmanx = -snowman; snowmanx <= snowman; snowmanx++) {
         for (int snowmanxx = -snowman; snowmanxx <= snowman; snowmanxx++) {
            if (snowmanx * snowmanx + snowmanxx * snowmanxx <= snowman) {
               cj snowmanxxx = snowman.a(snowmanx, 0, snowmanxx);
               arm snowmanxxxx = snowman.p(snowmanxxx).c().t();
               if (snowmanxxxx == arm.a || snowmanxxxx == arm.j) {
                  this.a(snowman, snowmanxxx, this.c);
               }
            }
         }
      }
   }
}
