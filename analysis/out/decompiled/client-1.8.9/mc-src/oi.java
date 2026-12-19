import java.util.Random;

public class oi {
   private static final Random a = new Random();

   public static void a(adm var0, cj var1, og var2) {
      a(☃, (double)☃.n(), (double)☃.o(), (double)☃.p(), ☃);
   }

   public static void a(adm var0, pk var1, og var2) {
      a(☃, ☃.s, ☃.t, ☃.u, ☃);
   }

   private static void a(adm var0, double var1, double var3, double var5, og var7) {
      for (int ☃ = 0; ☃ < ☃.o_(); ☃++) {
         zx ☃x = ☃.a(☃);
         if (☃x != null) {
            a(☃, ☃, ☃, ☃, ☃x);
         }
      }
   }

   private static void a(adm var0, double var1, double var3, double var5, zx var7) {
      float ☃ = a.nextFloat() * 0.8F + 0.1F;
      float ☃x = a.nextFloat() * 0.8F + 0.1F;
      float ☃xx = a.nextFloat() * 0.8F + 0.1F;

      while (☃.b > 0) {
         int ☃xxx = a.nextInt(21) + 10;
         if (☃xxx > ☃.b) {
            ☃xxx = ☃.b;
         }

         ☃.b -= ☃xxx;
         uz ☃xxxx = new uz(☃, ☃ + ☃, ☃ + ☃x, ☃ + ☃xx, new zx(☃.b(), ☃xxx, ☃.i()));
         if (☃.n()) {
            ☃xxxx.l().d((dn)☃.o().b());
         }

         float ☃xxxxx = 0.05F;
         ☃xxxx.v = a.nextGaussian() * ☃xxxxx;
         ☃xxxx.w = a.nextGaussian() * ☃xxxxx + 0.2F;
         ☃xxxx.x = a.nextGaussian() * ☃xxxxx;
         ☃.d(☃xxxx);
      }
   }
}
