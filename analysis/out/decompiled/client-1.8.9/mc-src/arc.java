import java.util.Random;

public class arc extends arh {
   private arb[] a;
   private int b;

   public arc(Random var1, int var2) {
      this.b = ☃;
      this.a = new arb[☃];

      for (int ☃ = 0; ☃ < ☃; ☃++) {
         this.a[☃] = new arb(☃);
      }
   }

   public double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8, double var10, double var12) {
      if (☃ == null) {
         ☃ = new double[☃ * ☃ * ☃];
      } else {
         for (int ☃ = 0; ☃ < ☃.length; ☃++) {
            ☃[☃] = 0.0;
         }
      }

      double ☃ = 1.0;

      for (int ☃x = 0; ☃x < this.b; ☃x++) {
         double ☃xx = ☃ * ☃ * ☃;
         double ☃xxx = ☃ * ☃ * ☃;
         double ☃xxxx = ☃ * ☃ * ☃;
         long ☃xxxxx = ns.d(☃xx);
         long ☃xxxxxx = ns.d(☃xxxx);
         ☃xx -= ☃xxxxx;
         ☃xxxx -= ☃xxxxxx;
         ☃xxxxx %= 16777216L;
         ☃xxxxxx %= 16777216L;
         ☃xx += ☃xxxxx;
         ☃xxxx += ☃xxxxxx;
         this.a[☃x].a(☃, ☃xx, ☃xxx, ☃xxxx, ☃, ☃, ☃, ☃ * ☃, ☃ * ☃, ☃ * ☃, ☃);
         ☃ /= 2.0;
      }

      return ☃;
   }

   public double[] a(double[] var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10) {
      return this.a(☃, ☃, 10, ☃, ☃, 1, ☃, ☃, 1.0, ☃);
   }
}
