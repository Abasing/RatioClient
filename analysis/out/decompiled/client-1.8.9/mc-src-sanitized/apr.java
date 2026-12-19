import java.util.Random;

public class apr extends aot {
   private afh a;

   public apr(afh var1) {
      this.a = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (snowman.p(snowman.a()).c() != afi.b) {
         return false;
      } else if (snowman.p(snowman.b()).c() != afi.b) {
         return false;
      } else if (snowman.p(snowman).c().t() != arm.a && snowman.p(snowman).c() != afi.b) {
         return false;
      } else {
         int snowman = 0;
         if (snowman.p(snowman.e()).c() == afi.b) {
            snowman++;
         }

         if (snowman.p(snowman.f()).c() == afi.b) {
            snowman++;
         }

         if (snowman.p(snowman.c()).c() == afi.b) {
            snowman++;
         }

         if (snowman.p(snowman.d()).c() == afi.b) {
            snowman++;
         }

         int snowmanx = 0;
         if (snowman.d(snowman.e())) {
            snowmanx++;
         }

         if (snowman.d(snowman.f())) {
            snowmanx++;
         }

         if (snowman.d(snowman.c())) {
            snowmanx++;
         }

         if (snowman.d(snowman.d())) {
            snowmanx++;
         }

         if (snowman == 3 && snowmanx == 1) {
            snowman.a(snowman, this.a.Q(), 2);
            snowman.a(this.a, snowman, snowman);
         }

         return true;
      }
   }
}
