import java.util.Random;

public class arg {
   private static int[][] e = new int[][]{
      {1, 1, 0}, {-1, 1, 0}, {1, -1, 0}, {-1, -1, 0}, {1, 0, 1}, {-1, 0, 1}, {1, 0, -1}, {-1, 0, -1}, {0, 1, 1}, {0, -1, 1}, {0, 1, -1}, {0, -1, -1}
   };
   public static final double a = Math.sqrt(3.0);
   private int[] f = new int[512];
   public double b;
   public double c;
   public double d;
   private static final double g = 0.5 * (a - 1.0);
   private static final double h = (3.0 - a) / 6.0;

   public arg() {
      this(new Random());
   }

   public arg(Random var1) {
      this.b = ☃.nextDouble() * 256.0;
      this.c = ☃.nextDouble() * 256.0;
      this.d = ☃.nextDouble() * 256.0;
      int ☃ = 0;

      while (☃ < 256) {
         this.f[☃] = ☃++;
      }

      for (int ☃x = 0; ☃x < 256; ☃x++) {
         int ☃xx = ☃.nextInt(256 - ☃x) + ☃x;
         int ☃xxx = this.f[☃x];
         this.f[☃x] = this.f[☃xx];
         this.f[☃xx] = ☃xxx;
         this.f[☃x + 256] = this.f[☃x];
      }
   }

   private static int a(double var0) {
      return ☃ > 0.0 ? (int)☃ : (int)☃ - 1;
   }

   private static double a(int[] var0, double var1, double var3) {
      return ☃[0] * ☃ + ☃[1] * ☃;
   }

   public double a(double var1, double var3) {
      double ☃ = 0.5 * (a - 1.0);
      double ☃x = (☃ + ☃) * ☃;
      int ☃xx = a(☃ + ☃x);
      int ☃xxx = a(☃ + ☃x);
      double ☃xxxx = (3.0 - a) / 6.0;
      double ☃xxxxx = (☃xx + ☃xxx) * ☃xxxx;
      double ☃xxxxxx = ☃xx - ☃xxxxx;
      double ☃xxxxxxx = ☃xxx - ☃xxxxx;
      double ☃xxxxxxxx = ☃ - ☃xxxxxx;
      double ☃xxxxxxxxx = ☃ - ☃xxxxxxx;
      int ☃xxxxxxxxxx;
      int ☃xxxxxxxxxxx;
      if (☃xxxxxxxx > ☃xxxxxxxxx) {
         ☃xxxxxxxxxx = 1;
         ☃xxxxxxxxxxx = 0;
      } else {
         ☃xxxxxxxxxx = 0;
         ☃xxxxxxxxxxx = 1;
      }

      double ☃xxxxxxxxxxxx = ☃xxxxxxxx - ☃xxxxxxxxxx + ☃xxxx;
      double ☃xxxxxxxxxxxxx = ☃xxxxxxxxx - ☃xxxxxxxxxxx + ☃xxxx;
      double ☃xxxxxxxxxxxxxx = ☃xxxxxxxx - 1.0 + 2.0 * ☃xxxx;
      double ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxx - 1.0 + 2.0 * ☃xxxx;
      int ☃xxxxxxxxxxxxxxxx = ☃xx & 0xFF;
      int ☃xxxxxxxxxxxxxxxxx = ☃xxx & 0xFF;
      int ☃xxxxxxxxxxxxxxxxxx = this.f[☃xxxxxxxxxxxxxxxx + this.f[☃xxxxxxxxxxxxxxxxx]] % 12;
      int ☃xxxxxxxxxxxxxxxxxxx = this.f[☃xxxxxxxxxxxxxxxx + ☃xxxxxxxxxx + this.f[☃xxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxx]] % 12;
      int ☃xxxxxxxxxxxxxxxxxxxx = this.f[☃xxxxxxxxxxxxxxxx + 1 + this.f[☃xxxxxxxxxxxxxxxxx + 1]] % 12;
      double ☃xxxxxxxxxxxxxxxxxxxxx = 0.5 - ☃xxxxxxxx * ☃xxxxxxxx - ☃xxxxxxxxx * ☃xxxxxxxxx;
      double ☃xxxxxxxxxxxxxxxxxxxxxx;
      if (☃xxxxxxxxxxxxxxxxxxxxx < 0.0) {
         ☃xxxxxxxxxxxxxxxxxxxxxx = 0.0;
      } else {
         ☃xxxxxxxxxxxxxxxxxxxxx *= ☃xxxxxxxxxxxxxxxxxxxxx;
         ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxx * a(e[☃xxxxxxxxxxxxxxxxxx], ☃xxxxxxxx, ☃xxxxxxxxx);
      }

      double ☃xxxxxxxxxxxxxxxxxxxxxxx = 0.5 - ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx - ☃xxxxxxxxxxxxx * ☃xxxxxxxxxxxxx;
      double ☃xxxxxxxxxxxxxxxxxxxxxxxx;
      if (☃xxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
         ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
      } else {
         ☃xxxxxxxxxxxxxxxxxxxxxxx *= ☃xxxxxxxxxxxxxxxxxxxxxxx;
         ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxx * a(e[☃xxxxxxxxxxxxxxxxxxx], ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx);
      }

      double ☃xxxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx;
      double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
      if (☃xxxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
         ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
      } else {
         ☃xxxxxxxxxxxxxxxxxxxxxxxxx *= ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
         ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxxx * a(e[☃xxxxxxxxxxxxxxxxxxxx], ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx);
      }

      return 70.0 * (☃xxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx);
   }

   public void a(double[] var1, double var2, double var4, int var6, int var7, double var8, double var10, double var12) {
      int ☃ = 0;

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         double ☃xx = (☃ + ☃x) * ☃ + this.c;

         for (int ☃xxx = 0; ☃xxx < ☃; ☃xxx++) {
            double ☃xxxx = (☃ + ☃xxx) * ☃ + this.b;
            double ☃xxxxx = (☃xxxx + ☃xx) * g;
            int ☃xxxxxx = a(☃xxxx + ☃xxxxx);
            int ☃xxxxxxx = a(☃xx + ☃xxxxx);
            double ☃xxxxxxxx = (☃xxxxxx + ☃xxxxxxx) * h;
            double ☃xxxxxxxxx = ☃xxxxxx - ☃xxxxxxxx;
            double ☃xxxxxxxxxx = ☃xxxxxxx - ☃xxxxxxxx;
            double ☃xxxxxxxxxxx = ☃xxxx - ☃xxxxxxxxx;
            double ☃xxxxxxxxxxxx = ☃xx - ☃xxxxxxxxxx;
            int ☃xxxxxxxxxxxxx;
            int ☃xxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxx > ☃xxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxx = 1;
               ☃xxxxxxxxxxxxxx = 0;
            } else {
               ☃xxxxxxxxxxxxx = 0;
               ☃xxxxxxxxxxxxxx = 1;
            }

            double ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxx - ☃xxxxxxxxxxxxx + h;
            double ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx - ☃xxxxxxxxxxxxxx + h;
            double ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx - 1.0 + 2.0 * h;
            double ☃xxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx - 1.0 + 2.0 * h;
            int ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxx & 0xFF;
            int ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxx & 0xFF;
            int ☃xxxxxxxxxxxxxxxxxxxxx = this.f[☃xxxxxxxxxxxxxxxxxxx + this.f[☃xxxxxxxxxxxxxxxxxxxx]] % 12;
            int ☃xxxxxxxxxxxxxxxxxxxxxx = this.f[☃xxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxx + this.f[☃xxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxx]] % 12;
            int ☃xxxxxxxxxxxxxxxxxxxxxxx = this.f[☃xxxxxxxxxxxxxxxxxxx + 1 + this.f[☃xxxxxxxxxxxxxxxxxxxx + 1]] % 12;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - ☃xxxxxxxxxxx * ☃xxxxxxxxxxx - ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxx;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            } else {
               ☃xxxxxxxxxxxxxxxxxxxxxxxx *= ☃xxxxxxxxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxxxxx * a(e[☃xxxxxxxxxxxxxxxxxxxxx], ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx);
            }

            double ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - ☃xxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            } else {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxx *= ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                  * ☃xxxxxxxxxxxxxxxxxxxxxxxxxx
                  * a(e[☃xxxxxxxxxxxxxxxxxxxxxx], ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
            }

            double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - ☃xxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxx;
            double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            } else {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx *= ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  * a(e[☃xxxxxxxxxxxxxxxxxxxxxxx], ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx);
            }

            ☃[☃++] += 70.0 * (☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * ☃;
         }
      }
   }
}
