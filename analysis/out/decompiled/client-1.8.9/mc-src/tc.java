import java.util.Random;

public class tc {
   private static aui a = new aui(0.0, 0.0, 0.0);

   public static aui a(py var0, int var1, int var2) {
      return c(☃, ☃, ☃, null);
   }

   public static aui a(py var0, int var1, int var2, aui var3) {
      a = ☃.a(☃.s, ☃.t, ☃.u);
      return c(☃, ☃, ☃, a);
   }

   public static aui b(py var0, int var1, int var2, aui var3) {
      a = new aui(☃.s, ☃.t, ☃.u).d(☃);
      return c(☃, ☃, ☃, a);
   }

   private static aui c(py var0, int var1, int var2, aui var3) {
      Random ☃ = ☃.bc();
      boolean ☃x = false;
      int ☃xx = 0;
      int ☃xxx = 0;
      int ☃xxxx = 0;
      float ☃xxxxx = -99999.0F;
      boolean ☃xxxxxx;
      if (☃.ck()) {
         double ☃xxxxxxx = ☃.ch().c(ns.c(☃.s), ns.c(☃.t), ns.c(☃.u)) + 4.0;
         double ☃xxxxxxxx = ☃.ci() + ☃;
         ☃xxxxxx = ☃xxxxxxx < ☃xxxxxxxx * ☃xxxxxxxx;
      } else {
         ☃xxxxxx = false;
      }

      for (int ☃xxxxxxx = 0; ☃xxxxxxx < 10; ☃xxxxxxx++) {
         int ☃xxxxxxxx = ☃.nextInt(2 * ☃ + 1) - ☃;
         int ☃xxxxxxxxx = ☃.nextInt(2 * ☃ + 1) - ☃;
         int ☃xxxxxxxxxx = ☃.nextInt(2 * ☃ + 1) - ☃;
         if (☃ == null || !(☃xxxxxxxx * ☃.a + ☃xxxxxxxxxx * ☃.c < 0.0)) {
            if (☃.ck() && ☃ > 1) {
               cj ☃xxxxxxxxxxx = ☃.ch();
               if (☃.s > ☃xxxxxxxxxxx.n()) {
                  ☃xxxxxxxx -= ☃.nextInt(☃ / 2);
               } else {
                  ☃xxxxxxxx += ☃.nextInt(☃ / 2);
               }

               if (☃.u > ☃xxxxxxxxxxx.p()) {
                  ☃xxxxxxxxxx -= ☃.nextInt(☃ / 2);
               } else {
                  ☃xxxxxxxxxx += ☃.nextInt(☃ / 2);
               }
            }

            ☃xxxxxxxx += ns.c(☃.s);
            ☃xxxxxxxxx += ns.c(☃.t);
            ☃xxxxxxxxxx += ns.c(☃.u);
            cj ☃xxxxxxxxxxxx = new cj(☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx);
            if (!☃xxxxxx || ☃.e(☃xxxxxxxxxxxx)) {
               float ☃xxxxxxxxxxxxx = ☃.a(☃xxxxxxxxxxxx);
               if (☃xxxxxxxxxxxxx > ☃xxxxx) {
                  ☃xxxxx = ☃xxxxxxxxxxxxx;
                  ☃xx = ☃xxxxxxxx;
                  ☃xxx = ☃xxxxxxxxx;
                  ☃xxxx = ☃xxxxxxxxxx;
                  ☃x = true;
               }
            }
         }
      }

      return ☃x ? new aui(☃xx, ☃xxx, ☃xxxx) : null;
   }
}
