import java.util.Random;

public class apf extends apg {
   private static final alz e = afi.r.Q().a(ail.b, aio.a.b);
   private static final alz f = afi.t.Q().a(aik.Q, aio.a.b).a(ahs.b, false);
   private static final alz g = afi.d.Q().a(agf.a, agf.a.c);
   private boolean h;

   public apf(boolean var1, boolean var2) {
      super(snowman, 13, 15, e, f);
      this.h = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      int snowman = this.a(snowman);
      if (!this.a(snowman, snowman, snowman, snowman)) {
         return false;
      } else {
         this.a(snowman, snowman.n(), snowman.p(), snowman.o() + snowman, 0, snowman);

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            afh snowmanxx = snowman.p(snowman.b(snowmanx)).c();
            if (snowmanxx.t() == arm.a || snowmanxx.t() == arm.j) {
               this.a(snowman, snowman.b(snowmanx), this.b);
            }

            if (snowmanx < snowman - 1) {
               snowmanxx = snowman.p(snowman.a(1, snowmanx, 0)).c();
               if (snowmanxx.t() == arm.a || snowmanxx.t() == arm.j) {
                  this.a(snowman, snowman.a(1, snowmanx, 0), this.b);
               }

               snowmanxx = snowman.p(snowman.a(1, snowmanx, 1)).c();
               if (snowmanxx.t() == arm.a || snowmanxx.t() == arm.j) {
                  this.a(snowman, snowman.a(1, snowmanx, 1), this.b);
               }

               snowmanxx = snowman.p(snowman.a(0, snowmanx, 1)).c();
               if (snowmanxx.t() == arm.a || snowmanxx.t() == arm.j) {
                  this.a(snowman, snowman.a(0, snowmanx, 1), this.b);
               }
            }
         }

         return true;
      }
   }

   private void a(adm var1, int var2, int var3, int var4, int var5, Random var6) {
      int snowman = snowman.nextInt(5) + (this.h ? this.a : 3);
      int snowmanx = 0;

      for (int snowmanxx = snowman - snowman; snowmanxx <= snowman; snowmanxx++) {
         int snowmanxxx = snowman - snowmanxx;
         int snowmanxxxx = snowman + ns.d((float)snowmanxxx / snowman * 3.5F);
         this.a(snowman, new cj(snowman, snowmanxx, snowman), snowmanxxxx + (snowmanxxx > 0 && snowmanxxxx == snowmanx && (snowmanxx & 1) == 0 ? 1 : 0));
         snowmanx = snowmanxxxx;
      }
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      this.b(snowman, snowman.e().c());
      this.b(snowman, snowman.g(2).c());
      this.b(snowman, snowman.e().e(2));
      this.b(snowman, snowman.g(2).e(2));

      for (int snowman = 0; snowman < 5; snowman++) {
         int snowmanx = snowman.nextInt(64);
         int snowmanxx = snowmanx % 8;
         int snowmanxxx = snowmanx / 8;
         if (snowmanxx == 0 || snowmanxx == 7 || snowmanxxx == 0 || snowmanxxx == 7) {
            this.b(snowman, snowman.a(-3 + snowmanxx, 0, -3 + snowmanxxx));
         }
      }
   }

   private void b(adm var1, cj var2) {
      for (int snowman = -2; snowman <= 2; snowman++) {
         for (int snowmanx = -2; snowmanx <= 2; snowmanx++) {
            if (Math.abs(snowman) != 2 || Math.abs(snowmanx) != 2) {
               this.c(snowman, snowman.a(snowman, 0, snowmanx));
            }
         }
      }
   }

   private void c(adm var1, cj var2) {
      for (int snowman = 2; snowman >= -3; snowman--) {
         cj snowmanx = snowman.b(snowman);
         afh snowmanxx = snowman.p(snowmanx).c();
         if (snowmanxx == afi.c || snowmanxx == afi.d) {
            this.a(snowman, snowmanx, g);
            break;
         }

         if (snowmanxx.t() != arm.a && snowman < 0) {
            break;
         }
      }
   }
}
