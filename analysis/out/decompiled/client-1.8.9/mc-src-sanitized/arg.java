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
      this.b = snowman.nextDouble() * 256.0;
      this.c = snowman.nextDouble() * 256.0;
      this.d = snowman.nextDouble() * 256.0;
      int snowman = 0;

      while (snowman < 256) {
         this.f[snowman] = snowman++;
      }

      for (int snowmanx = 0; snowmanx < 256; snowmanx++) {
         int snowmanxx = snowman.nextInt(256 - snowmanx) + snowmanx;
         int snowmanxxx = this.f[snowmanx];
         this.f[snowmanx] = this.f[snowmanxx];
         this.f[snowmanxx] = snowmanxxx;
         this.f[snowmanx + 256] = this.f[snowmanx];
      }
   }

   private static int a(double var0) {
      return snowman > 0.0 ? (int)snowman : (int)snowman - 1;
   }

   private static double a(int[] var0, double var1, double var3) {
      return snowman[0] * snowman + snowman[1] * snowman;
   }

   public double a(double var1, double var3) {
      double snowman = 0.5 * (a - 1.0);
      double snowmanx = (snowman + snowman) * snowman;
      int snowmanxx = a(snowman + snowmanx);
      int snowmanxxx = a(snowman + snowmanx);
      double snowmanxxxx = (3.0 - a) / 6.0;
      double snowmanxxxxx = (snowmanxx + snowmanxxx) * snowmanxxxx;
      double snowmanxxxxxx = snowmanxx - snowmanxxxxx;
      double snowmanxxxxxxx = snowmanxxx - snowmanxxxxx;
      double snowmanxxxxxxxx = snowman - snowmanxxxxxx;
      double snowmanxxxxxxxxx = snowman - snowmanxxxxxxx;
      int snowmanxxxxxxxxxx;
      int snowmanxxxxxxxxxxx;
      if (snowmanxxxxxxxx > snowmanxxxxxxxxx) {
         snowmanxxxxxxxxxx = 1;
         snowmanxxxxxxxxxxx = 0;
      } else {
         snowmanxxxxxxxxxx = 0;
         snowmanxxxxxxxxxxx = 1;
      }

      double snowmanxxxxxxxxxxxx = snowmanxxxxxxxx - snowmanxxxxxxxxxx + snowmanxxxx;
      double snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxx - snowmanxxxxxxxxxxx + snowmanxxxx;
      double snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxx - 1.0 + 2.0 * snowmanxxxx;
      double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxx - 1.0 + 2.0 * snowmanxxxx;
      int snowmanxxxxxxxxxxxxxxxx = snowmanxx & 0xFF;
      int snowmanxxxxxxxxxxxxxxxxx = snowmanxxx & 0xFF;
      int snowmanxxxxxxxxxxxxxxxxxx = this.f[snowmanxxxxxxxxxxxxxxxx + this.f[snowmanxxxxxxxxxxxxxxxxx]] % 12;
      int snowmanxxxxxxxxxxxxxxxxxxx = this.f[snowmanxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxx + this.f[snowmanxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxx]] % 12;
      int snowmanxxxxxxxxxxxxxxxxxxxx = this.f[snowmanxxxxxxxxxxxxxxxx + 1 + this.f[snowmanxxxxxxxxxxxxxxxxx + 1]] % 12;
      double snowmanxxxxxxxxxxxxxxxxxxxxx = 0.5 - snowmanxxxxxxxx * snowmanxxxxxxxx - snowmanxxxxxxxxx * snowmanxxxxxxxxx;
      double snowmanxxxxxxxxxxxxxxxxxxxxxx;
      if (snowmanxxxxxxxxxxxxxxxxxxxxx < 0.0) {
         snowmanxxxxxxxxxxxxxxxxxxxxxx = 0.0;
      } else {
         snowmanxxxxxxxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxx * a(e[snowmanxxxxxxxxxxxxxxxxxx], snowmanxxxxxxxx, snowmanxxxxxxxxx);
      }

      double snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx - snowmanxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxx;
      double snowmanxxxxxxxxxxxxxxxxxxxxxxxx;
      if (snowmanxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
         snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
      } else {
         snowmanxxxxxxxxxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxx * a(e[snowmanxxxxxxxxxxxxxxxxxxx], snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx);
      }

      double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx;
      double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
      if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
         snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
      } else {
         snowmanxxxxxxxxxxxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
         snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * a(e[snowmanxxxxxxxxxxxxxxxxxxxx], snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx);
      }

      return 70.0 * (snowmanxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx);
   }

   public void a(double[] var1, double var2, double var4, int var6, int var7, double var8, double var10, double var12) {
      int snowman = 0;

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         double snowmanxx = (snowman + snowmanx) * snowman + this.c;

         for (int snowmanxxx = 0; snowmanxxx < snowman; snowmanxxx++) {
            double snowmanxxxx = (snowman + snowmanxxx) * snowman + this.b;
            double snowmanxxxxx = (snowmanxxxx + snowmanxx) * g;
            int snowmanxxxxxx = a(snowmanxxxx + snowmanxxxxx);
            int snowmanxxxxxxx = a(snowmanxx + snowmanxxxxx);
            double snowmanxxxxxxxx = (snowmanxxxxxx + snowmanxxxxxxx) * h;
            double snowmanxxxxxxxxx = snowmanxxxxxx - snowmanxxxxxxxx;
            double snowmanxxxxxxxxxx = snowmanxxxxxxx - snowmanxxxxxxxx;
            double snowmanxxxxxxxxxxx = snowmanxxxx - snowmanxxxxxxxxx;
            double snowmanxxxxxxxxxxxx = snowmanxx - snowmanxxxxxxxxxx;
            int snowmanxxxxxxxxxxxxx;
            int snowmanxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxx > snowmanxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxx = 1;
               snowmanxxxxxxxxxxxxxx = 0;
            } else {
               snowmanxxxxxxxxxxxxx = 0;
               snowmanxxxxxxxxxxxxxx = 1;
            }

            double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxx + h;
            double snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxx + h;
            double snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx - 1.0 + 2.0 * h;
            double snowmanxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx - 1.0 + 2.0 * h;
            int snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxx & 0xFF;
            int snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxx & 0xFF;
            int snowmanxxxxxxxxxxxxxxxxxxxxx = this.f[snowmanxxxxxxxxxxxxxxxxxxx + this.f[snowmanxxxxxxxxxxxxxxxxxxxx]] % 12;
            int snowmanxxxxxxxxxxxxxxxxxxxxxx = this.f[snowmanxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx + this.f[snowmanxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxx]] % 12;
            int snowmanxxxxxxxxxxxxxxxxxxxxxxx = this.f[snowmanxxxxxxxxxxxxxxxxxxx + 1 + this.f[snowmanxxxxxxxxxxxxxxxxxxxx + 1]] % 12;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - snowmanxxxxxxxxxxx * snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxx * snowmanxxxxxxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            } else {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxxxxx * a(e[snowmanxxxxxxxxxxxxxxxxxxxxx], snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
            }

            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            } else {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                  * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx
                  * a(e[snowmanxxxxxxxxxxxxxxxxxxxxxx], snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx);
            }

            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.5 - snowmanxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 0.0) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.0;
            } else {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx *= snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx
                  * a(e[snowmanxxxxxxxxxxxxxxxxxxxxxxx], snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx);
            }

            snowman[snowman++] += 70.0 * (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) * snowman;
         }
      }
   }
}
