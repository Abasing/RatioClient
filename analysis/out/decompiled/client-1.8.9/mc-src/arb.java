import java.util.Random;

public class arb extends arh {
   private int[] d = new int[512];
   public double a;
   public double b;
   public double c;
   private static final double[] e = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
   private static final double[] f = new double[]{1.0, 1.0, -1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0};
   private static final double[] g = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};
   private static final double[] h = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
   private static final double[] i = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};

   public arb() {
      this(new Random());
   }

   public arb(Random var1) {
      this.a = ☃.nextDouble() * 256.0;
      this.b = ☃.nextDouble() * 256.0;
      this.c = ☃.nextDouble() * 256.0;
      int ☃ = 0;

      while (☃ < 256) {
         this.d[☃] = ☃++;
      }

      for (int ☃x = 0; ☃x < 256; ☃x++) {
         int ☃xx = ☃.nextInt(256 - ☃x) + ☃x;
         int ☃xxx = this.d[☃x];
         this.d[☃x] = this.d[☃xx];
         this.d[☃xx] = ☃xxx;
         this.d[☃x + 256] = this.d[☃x];
      }
   }

   public final double b(double var1, double var3, double var5) {
      return ☃ + ☃ * (☃ - ☃);
   }

   public final double a(int var1, double var2, double var4) {
      int ☃ = ☃ & 15;
      return h[☃] * ☃ + i[☃] * ☃;
   }

   public final double a(int var1, double var2, double var4, double var6) {
      int ☃ = ☃ & 15;
      return e[☃] * ☃ + f[☃] * ☃ + g[☃] * ☃;
   }

   public void a(double[] var1, double var2, double var4, double var6, int var8, int var9, int var10, double var11, double var13, double var15, double var17) {
      if (☃ == 1) {
         int ☃ = 0;
         int ☃x = 0;
         int ☃xx = 0;
         int ☃xxx = 0;
         double ☃xxxx = 0.0;
         double ☃xxxxx = 0.0;
         int ☃xxxxxx = 0;
         double ☃xxxxxxx = 1.0 / ☃;

         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃; ☃xxxxxxxx++) {
            double ☃xxxxxxxxx = ☃ + ☃xxxxxxxx * ☃ + this.a;
            int ☃xxxxxxxxxx = (int)☃xxxxxxxxx;
            if (☃xxxxxxxxx < ☃xxxxxxxxxx) {
               ☃xxxxxxxxxx--;
            }

            int ☃xxxxxxxxxxx = ☃xxxxxxxxxx & 0xFF;
            ☃xxxxxxxxx -= ☃xxxxxxxxxx;
            double ☃xxxxxxxxxxxx = ☃xxxxxxxxx * ☃xxxxxxxxx * ☃xxxxxxxxx * (☃xxxxxxxxx * (☃xxxxxxxxx * 6.0 - 15.0) + 10.0);

            for (int ☃xxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxx < ☃; ☃xxxxxxxxxxxxx++) {
               double ☃xxxxxxxxxxxxxx = ☃ + ☃xxxxxxxxxxxxx * ☃ + this.c;
               int ☃xxxxxxxxxxxxxxx = (int)☃xxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxx) {
                  ☃xxxxxxxxxxxxxxx--;
               }

               int ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx & 0xFF;
               ☃xxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);
               ☃ = this.d[☃xxxxxxxxxxx] + 0;
               ☃x = this.d[☃] + ☃xxxxxxxxxxxxxxxx;
               ☃xx = this.d[☃xxxxxxxxxxx + 1] + 0;
               ☃xxx = this.d[☃xx] + ☃xxxxxxxxxxxxxxxx;
               ☃xxxx = this.b(☃xxxxxxxxxxxx, this.a(this.d[☃x], ☃xxxxxxxxx, ☃xxxxxxxxxxxxxx), this.a(this.d[☃xxx], ☃xxxxxxxxx - 1.0, 0.0, ☃xxxxxxxxxxxxxx));
               ☃xxxxx = this.b(
                  ☃xxxxxxxxxxxx,
                  this.a(this.d[☃x + 1], ☃xxxxxxxxx, 0.0, ☃xxxxxxxxxxxxxx - 1.0),
                  this.a(this.d[☃xxx + 1], ☃xxxxxxxxx - 1.0, 0.0, ☃xxxxxxxxxxxxxx - 1.0)
               );
               double ☃xxxxxxxxxxxxxxxxxx = this.b(☃xxxxxxxxxxxxxxxxx, ☃xxxx, ☃xxxxx);
               ☃[☃xxxxxx++] += ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxx;
            }
         }
      } else {
         int ☃ = 0;
         double ☃x = 1.0 / ☃;
         int ☃xx = -1;
         int ☃xxx = 0;
         int ☃xxxx = 0;
         int ☃xxxxx = 0;
         int ☃xxxxxx = 0;
         int ☃xxxxxxx = 0;
         int ☃xxxxxxxx = 0;
         double ☃xxxxxxxxx = 0.0;
         double ☃xxxxxxxxxx = 0.0;
         double ☃xxxxxxxxxxx = 0.0;
         double ☃xxxxxxxxxxxx = 0.0;

         for (int ☃xxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxx < ☃; ☃xxxxxxxxxxxxx++) {
            double ☃xxxxxxxxxxxxxx = ☃ + ☃xxxxxxxxxxxxx * ☃ + this.a;
            int ☃xxxxxxxxxxxxxxx = (int)☃xxxxxxxxxxxxxx;
            if (☃xxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxx--;
            }

            int ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx & 0xFF;
            ☃xxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxx;
            double ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);

            for (int ☃xxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxx < ☃; ☃xxxxxxxxxxxxxxxxxx++) {
               double ☃xxxxxxxxxxxxxxxxxxx = ☃ + ☃xxxxxxxxxxxxxxxxxx * ☃ + this.c;
               int ☃xxxxxxxxxxxxxxxxxxxx = (int)☃xxxxxxxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxx) {
                  ☃xxxxxxxxxxxxxxxxxxxx--;
               }

               int ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxx & 0xFF;
               ☃xxxxxxxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxxxxxxx;
               double ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx
                  * ☃xxxxxxxxxxxxxxxxxxx
                  * ☃xxxxxxxxxxxxxxxxxxx
                  * (☃xxxxxxxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);

               for (int ☃xxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxx < ☃; ☃xxxxxxxxxxxxxxxxxxxxxxx++) {
                  double ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃ + ☃xxxxxxxxxxxxxxxxxxxxxxx * ☃ + this.b;
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = (int)☃xxxxxxxxxxxxxxxxxxxxxxxx;
                  if (☃xxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxxxxx) {
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxx--;
                  }

                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxx & 0xFF;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxxxxxxxxxxxx;
                  double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxx
                     * ☃xxxxxxxxxxxxxxxxxxxxxxxx
                     * ☃xxxxxxxxxxxxxxxxxxxxxxxx
                     * (☃xxxxxxxxxxxxxxxxxxxxxxxx * (☃xxxxxxxxxxxxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);
                  if (☃xxxxxxxxxxxxxxxxxxxxxxx == 0 || ☃xxxxxxxxxxxxxxxxxxxxxxxxxx != ☃xx) {
                     ☃xx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
                     ☃xxx = this.d[☃xxxxxxxxxxxxxxxx] + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxx = this.d[☃xxx] + ☃xxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxx = this.d[☃xxx + 1] + ☃xxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxx = this.d[☃xxxxxxxxxxxxxxxx + 1] + ☃xxxxxxxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxx = this.d[☃xxxxxx] + ☃xxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxxx = this.d[☃xxxxxx + 1] + ☃xxxxxxxxxxxxxxxxxxxxx;
                     ☃xxxxxxxxx = this.b(
                        ☃xxxxxxxxxxxxxxxxx,
                        this.a(this.d[☃xxxx], ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx),
                        this.a(this.d[☃xxxxxxx], ☃xxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx)
                     );
                     ☃xxxxxxxxxx = this.b(
                        ☃xxxxxxxxxxxxxxxxx,
                        this.a(this.d[☃xxxxx], ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxx),
                        this.a(this.d[☃xxxxxxxx], ☃xxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxx)
                     );
                     ☃xxxxxxxxxxx = this.b(
                        ☃xxxxxxxxxxxxxxxxx,
                        this.a(this.d[☃xxxx + 1], ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx - 1.0),
                        this.a(this.d[☃xxxxxxx + 1], ☃xxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx - 1.0)
                     );
                     ☃xxxxxxxxxxxx = this.b(
                        ☃xxxxxxxxxxxxxxxxx,
                        this.a(this.d[☃xxxxx + 1], ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxx - 1.0),
                        this.a(this.d[☃xxxxxxxx + 1], ☃xxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxxxxxxx - 1.0, ☃xxxxxxxxxxxxxxxxxxx - 1.0)
                     );
                  }

                  double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx);
                  double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx);
                  double ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                  ☃[☃++] += ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * ☃x;
               }
            }
         }
      }
   }
}
