import java.util.Random;

public class aok extends aot {
   private final afh a;
   private final int b;

   public aok(afh var1, int var2) {
      super(false);
      this.a = ☃;
      this.b = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (☃.o() > 3) {
         if (!☃.d(☃.b())) {
            afh ☃ = ☃.p(☃.b()).c();
            if (☃ == afi.c || ☃ == afi.d || ☃ == afi.b) {
               break;
            }
         }

         ☃ = ☃.b();
      }

      if (☃.o() <= 3) {
         return false;
      } else {
         int ☃ = this.b;

         for (int ☃x = 0; ☃ >= 0 && ☃x < 3; ☃x++) {
            int ☃xx = ☃ + ☃.nextInt(2);
            int ☃xxx = ☃ + ☃.nextInt(2);
            int ☃xxxx = ☃ + ☃.nextInt(2);
            float ☃xxxxx = (☃xx + ☃xxx + ☃xxxx) * 0.333F + 0.5F;

            for (cj ☃xxxxxx : cj.a(☃.a(-☃xx, -☃xxx, -☃xxxx), ☃.a(☃xx, ☃xxx, ☃xxxx))) {
               if (☃xxxxxx.i(☃) <= ☃xxxxx * ☃xxxxx) {
                  ☃.a(☃xxxxxx, this.a.Q(), 4);
               }
            }

            ☃ = ☃.a(-(☃ + 1) + ☃.nextInt(2 + ☃ * 2), 0 - ☃.nextInt(2), -(☃ + 1) + ☃.nextInt(2 + ☃ * 2));
         }

         return true;
      }
   }
}
