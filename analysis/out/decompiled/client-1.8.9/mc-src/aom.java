import java.util.Random;

public class aom extends aot {
   private afm a;

   public aom(afm var1) {
      this.a = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int ☃ = 0; ☃ < 64; ☃++) {
         cj ☃x = ☃.a(☃.nextInt(8) - ☃.nextInt(8), ☃.nextInt(4) - ☃.nextInt(4), ☃.nextInt(8) - ☃.nextInt(8));
         if (☃.d(☃x) && (!☃.t.o() || ☃x.o() < 255) && this.a.f(☃, ☃x, this.a.Q())) {
            ☃.a(☃x, this.a.Q(), 2);
         }
      }

      return true;
   }
}
