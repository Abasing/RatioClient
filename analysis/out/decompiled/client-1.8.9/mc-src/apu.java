import java.util.Random;

public class apu extends aot {
   private final alz a;

   public apu(akc.a var1) {
      this.a = afi.H.Q().a(akc.a, ☃);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      afh ☃;
      while (((☃ = ☃.p(☃).c()).t() == arm.a || ☃.t() == arm.j) && ☃.o() > 0) {
         ☃ = ☃.b();
      }

      for (int ☃x = 0; ☃x < 128; ☃x++) {
         cj ☃xx = ☃.a(☃.nextInt(8) - ☃.nextInt(8), ☃.nextInt(4) - ☃.nextInt(4), ☃.nextInt(8) - ☃.nextInt(8));
         if (☃.d(☃xx) && afi.H.f(☃, ☃xx, this.a)) {
            ☃.a(☃xx, this.a, 2);
         }
      }

      return true;
   }
}
