import java.util.Random;

public class aos extends aot {
   private agi.b a;

   public void a(agi.b var1) {
      this.a = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      boolean ☃ = false;

      for (int ☃x = 0; ☃x < 64; ☃x++) {
         cj ☃xx = ☃.a(☃.nextInt(8) - ☃.nextInt(8), ☃.nextInt(4) - ☃.nextInt(4), ☃.nextInt(8) - ☃.nextInt(8));
         if (☃.d(☃xx) && (!☃.t.o() || ☃xx.o() < 254) && afi.cF.d(☃, ☃xx)) {
            afi.cF.a(☃, ☃xx, this.a, 2);
            ☃ = true;
         }
      }

      return ☃;
   }
}
