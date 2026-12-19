import java.util.Random;

public class ard extends arh {
   private arg[] a;
   private int b;

   public ard(Random var1, int var2) {
      this.b = ☃;
      this.a = new arg[☃];

      for (int ☃ = 0; ☃ < ☃; ☃++) {
         this.a[☃] = new arg(☃);
      }
   }

   public double a(double var1, double var3) {
      double ☃ = 0.0;
      double ☃x = 1.0;

      for (int ☃xx = 0; ☃xx < this.b; ☃xx++) {
         ☃ += this.a[☃xx].a(☃ * ☃x, ☃ * ☃x) / ☃x;
         ☃x /= 2.0;
      }

      return ☃;
   }

   public double[] a(double[] var1, double var2, double var4, int var6, int var7, double var8, double var10, double var12) {
      return this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, 0.5);
   }

   public double[] a(double[] var1, double var2, double var4, int var6, int var7, double var8, double var10, double var12, double var14) {
      if (☃ != null && ☃.length >= ☃ * ☃) {
         for (int ☃ = 0; ☃ < ☃.length; ☃++) {
            ☃[☃] = 0.0;
         }
      } else {
         ☃ = new double[☃ * ☃];
      }

      double ☃ = 1.0;
      double ☃x = 1.0;

      for (int ☃xx = 0; ☃xx < this.b; ☃xx++) {
         this.a[☃xx].a(☃, ☃, ☃, ☃, ☃, ☃ * ☃x * ☃, ☃ * ☃x * ☃, 0.55 / ☃);
         ☃x *= ☃;
         ☃ *= ☃;
      }

      return ☃;
   }
}
