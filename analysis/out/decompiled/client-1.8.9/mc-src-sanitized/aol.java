import java.util.List;
import java.util.Random;

public class aol extends aot {
   private final List<ob> a;
   private final int b;

   public aol(List<ob> var1, int var2) {
      this.a = snowman;
      this.b = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      afh snowman;
      while (((snowman = snowman.p(snowman).c()).t() == arm.a || snowman.t() == arm.j) && snowman.o() > 1) {
         snowman = snowman.b();
      }

      if (snowman.o() < 1) {
         return false;
      } else {
         snowman = snowman.a();

         for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
            cj snowmanxx = snowman.a(snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(3) - snowman.nextInt(3), snowman.nextInt(4) - snowman.nextInt(4));
            if (snowman.d(snowmanxx) && adm.a(snowman, snowmanxx.b())) {
               snowman.a(snowmanxx, afi.ae.Q(), 2);
               akw snowmanxxx = snowman.s(snowmanxx);
               if (snowmanxxx instanceof aky) {
                  ob.a(snowman, this.a, (aky)snowmanxxx, this.b);
               }

               cj snowmanxxxx = snowmanxx.f();
               cj snowmanxxxxx = snowmanxx.e();
               cj snowmanxxxxxx = snowmanxx.c();
               cj snowmanxxxxxxx = snowmanxx.d();
               if (snowman.d(snowmanxxxxx) && adm.a(snowman, snowmanxxxxx.b())) {
                  snowman.a(snowmanxxxxx, afi.aa.Q(), 2);
               }

               if (snowman.d(snowmanxxxx) && adm.a(snowman, snowmanxxxx.b())) {
                  snowman.a(snowmanxxxx, afi.aa.Q(), 2);
               }

               if (snowman.d(snowmanxxxxxx) && adm.a(snowman, snowmanxxxxxx.b())) {
                  snowman.a(snowmanxxxxxx, afi.aa.Q(), 2);
               }

               if (snowman.d(snowmanxxxxxxx) && adm.a(snowman, snowmanxxxxxxx.b())) {
                  snowman.a(snowmanxxxxxxx, afi.aa.Q(), 2);
               }

               return true;
            }
         }

         return false;
      }
   }
}
