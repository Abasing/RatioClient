import java.util.Random;

public class aou extends aot {
   private agw a;
   private alz b;

   public aou(agw var1, agw.a var2) {
      this.a(☃, ☃);
   }

   public void a(agw var1, agw.a var2) {
      this.a = ☃;
      this.b = ☃.Q().a(☃.n(), ☃);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int ☃ = 0; ☃ < 64; ☃++) {
         cj ☃x = ☃.a(☃.nextInt(8) - ☃.nextInt(8), ☃.nextInt(4) - ☃.nextInt(4), ☃.nextInt(8) - ☃.nextInt(8));
         if (☃.d(☃x) && (!☃.t.o() || ☃x.o() < 255) && this.a.f(☃, ☃x, this.b)) {
            ☃.a(☃x, this.b, 2);
         }
      }

      return true;
   }
}
