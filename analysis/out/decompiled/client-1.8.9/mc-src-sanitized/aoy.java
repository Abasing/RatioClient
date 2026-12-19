import java.util.Random;

public class aoy extends aot {
   private final afh a;
   private final boolean b;

   public aoy(afh var1, boolean var2) {
      this.a = snowman;
      this.b = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      if (snowman.p(snowman.a()).c() != afi.aV) {
         return false;
      } else if (snowman.p(snowman).c().t() != arm.a && snowman.p(snowman).c() != afi.aV) {
         return false;
      } else {
         int snowman = 0;
         if (snowman.p(snowman.e()).c() == afi.aV) {
            snowman++;
         }

         if (snowman.p(snowman.f()).c() == afi.aV) {
            snowman++;
         }

         if (snowman.p(snowman.c()).c() == afi.aV) {
            snowman++;
         }

         if (snowman.p(snowman.d()).c() == afi.aV) {
            snowman++;
         }

         if (snowman.p(snowman.b()).c() == afi.aV) {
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

         if (snowman.d(snowman.b())) {
            snowmanx++;
         }

         if (!this.b && snowman == 4 && snowmanx == 1 || snowman == 5) {
            snowman.a(snowman, this.a.Q(), 2);
            snowman.a(this.a, snowman, snowman);
         }

         return true;
      }
   }
}
