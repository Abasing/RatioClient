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
      this.a = snowman.nextDouble() * 256.0;
      this.b = snowman.nextDouble() * 256.0;
      this.c = snowman.nextDouble() * 256.0;
      int snowman = 0;

      while (snowman < 256) {
         this.d[snowman] = snowman++;
      }

      for (int snowmanx = 0; snowmanx < 256; snowmanx++) {
         int snowmanxx = snowman.nextInt(256 - snowmanx) + snowmanx;
         int snowmanxxx = this.d[snowmanx];
         this.d[snowmanx] = this.d[snowmanxx];
         this.d[snowmanxx] = snowmanxxx;
         this.d[snowmanx + 256] = this.d[snowmanx];
      }
   }

   public final double b(double var1, double var3, double var5) {
      return snowman + snowman * (snowman - snowman);
   }

   public final double a(int var1, double var2, double var4) {
      int snowman = snowman & 15;
      return h[snowman] * snowman + i[snowman] * snowman;
   }

   public final double a(int var1, double var2, double var4, double var6) {
      int snowman = snowman & 15;
      return e[snowman] * snowman + f[snowman] * snowman + g[snowman] * snowman;
   }

   public void a(double[] var1, double var2, double var4, double var6, int var8, int var9, int var10, double var11, double var13, double var15, double var17) {
      if (snowman == 1) {
         int snowman = 0;
         int snowmanx = 0;
         int snowmanxx = 0;
         int snowmanxxx = 0;
         double snowmanxxxx = 0.0;
         double snowmanxxxxx = 0.0;
         int snowmanxxxxxx = 0;
         double snowmanxxxxxxx = 1.0 / snowman;

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowman; snowmanxxxxxxxx++) {
            double snowmanxxxxxxxxx = snowman + snowmanxxxxxxxx * snowman + this.a;
            int snowmanxxxxxxxxxx = (int)snowmanxxxxxxxxx;
            if (snowmanxxxxxxxxx < snowmanxxxxxxxxxx) {
               snowmanxxxxxxxxxx--;
            }

            int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx & 0xFF;
            snowmanxxxxxxxxx -= snowmanxxxxxxxxxx;
            double snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx * snowmanxxxxxxxxx * snowmanxxxxxxxxx * (snowmanxxxxxxxxx * (snowmanxxxxxxxxx * 6.0 - 15.0) + 10.0);

            for (int snowmanxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxxxx++) {
               double snowmanxxxxxxxxxxxxxx = snowman + snowmanxxxxxxxxxxxxx * snowman + this.c;
               int snowmanxxxxxxxxxxxxxxx = (int)snowmanxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxx) {
                  snowmanxxxxxxxxxxxxxxx--;
               }

               int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx & 0xFF;
               snowmanxxxxxxxxxxxxxx -= snowmanxxxxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);
               snowman = this.d[snowmanxxxxxxxxxxx] + 0;
               snowmanx = this.d[snowman] + snowmanxxxxxxxxxxxxxxxx;
               snowmanxx = this.d[snowmanxxxxxxxxxxx + 1] + 0;
               snowmanxxx = this.d[snowmanxx] + snowmanxxxxxxxxxxxxxxxx;
               snowmanxxxx = this.b(snowmanxxxxxxxxxxxx, this.a(this.d[snowmanx], snowmanxxxxxxxxx, snowmanxxxxxxxxxxxxxx), this.a(this.d[snowmanxxx], snowmanxxxxxxxxx - 1.0, 0.0, snowmanxxxxxxxxxxxxxx));
               snowmanxxxxx = this.b(
                  snowmanxxxxxxxxxxxx,
                  this.a(this.d[snowmanx + 1], snowmanxxxxxxxxx, 0.0, snowmanxxxxxxxxxxxxxx - 1.0),
                  this.a(this.d[snowmanxxx + 1], snowmanxxxxxxxxx - 1.0, 0.0, snowmanxxxxxxxxxxxxxx - 1.0)
               );
               double snowmanxxxxxxxxxxxxxxxxxx = this.b(snowmanxxxxxxxxxxxxxxxxx, snowmanxxxx, snowmanxxxxx);
               snowman[snowmanxxxxxx++] += snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxx;
            }
         }
      } else {
         int snowman = 0;
         double snowmanx = 1.0 / snowman;
         int snowmanxx = -1;
         int snowmanxxx = 0;
         int snowmanxxxx = 0;
         int snowmanxxxxx = 0;
         int snowmanxxxxxx = 0;
         int snowmanxxxxxxx = 0;
         int snowmanxxxxxxxx = 0;
         double snowmanxxxxxxxxx = 0.0;
         double snowmanxxxxxxxxxx = 0.0;
         double snowmanxxxxxxxxxxx = 0.0;
         double snowmanxxxxxxxxxxxx = 0.0;

         for (int snowmanxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxxxx++) {
            double snowmanxxxxxxxxxxxxxx = snowman + snowmanxxxxxxxxxxxxx * snowman + this.a;
            int snowmanxxxxxxxxxxxxxxx = (int)snowmanxxxxxxxxxxxxxx;
            if (snowmanxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxx--;
            }

            int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx & 0xFF;
            snowmanxxxxxxxxxxxxxx -= snowmanxxxxxxxxxxxxxxx;
            double snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);

            for (int snowmanxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxxxxxxxxx++) {
               double snowmanxxxxxxxxxxxxxxxxxxx = snowman + snowmanxxxxxxxxxxxxxxxxxx * snowman + this.c;
               int snowmanxxxxxxxxxxxxxxxxxxxx = (int)snowmanxxxxxxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxx) {
                  snowmanxxxxxxxxxxxxxxxxxxxx--;
               }

               int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxx & 0xFF;
               snowmanxxxxxxxxxxxxxxxxxxx -= snowmanxxxxxxxxxxxxxxxxxxxx;
               double snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx
                  * snowmanxxxxxxxxxxxxxxxxxxx
                  * snowmanxxxxxxxxxxxxxxxxxxx
                  * (snowmanxxxxxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);

               for (int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxx < snowman; snowmanxxxxxxxxxxxxxxxxxxxxxxx++) {
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowman + snowmanxxxxxxxxxxxxxxxxxxxxxxx * snowman + this.b;
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = (int)snowmanxxxxxxxxxxxxxxxxxxxxxxxx;
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxx--;
                  }

                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxx & 0xFF;
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxx -= snowmanxxxxxxxxxxxxxxxxxxxxxxxxx;
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxx
                     * snowmanxxxxxxxxxxxxxxxxxxxxxxxx
                     * snowmanxxxxxxxxxxxxxxxxxxxxxxxx
                     * (snowmanxxxxxxxxxxxxxxxxxxxxxxxx * (snowmanxxxxxxxxxxxxxxxxxxxxxxxx * 6.0 - 15.0) + 10.0);
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxx == 0 || snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx != snowmanxx) {
                     snowmanxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxx = this.d[snowmanxxxxxxxxxxxxxxxx] + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxx = this.d[snowmanxxx] + snowmanxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxx = this.d[snowmanxxx + 1] + snowmanxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxx = this.d[snowmanxxxxxxxxxxxxxxxx + 1] + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxx = this.d[snowmanxxxxxx] + snowmanxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxxx = this.d[snowmanxxxxxx + 1] + snowmanxxxxxxxxxxxxxxxxxxxxx;
                     snowmanxxxxxxxxx = this.b(
                        snowmanxxxxxxxxxxxxxxxxx,
                        this.a(this.d[snowmanxxxx], snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx),
                        this.a(this.d[snowmanxxxxxxx], snowmanxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx)
                     );
                     snowmanxxxxxxxxxx = this.b(
                        snowmanxxxxxxxxxxxxxxxxx,
                        this.a(this.d[snowmanxxxxx], snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxx),
                        this.a(this.d[snowmanxxxxxxxx], snowmanxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxx)
                     );
                     snowmanxxxxxxxxxxx = this.b(
                        snowmanxxxxxxxxxxxxxxxxx,
                        this.a(this.d[snowmanxxxx + 1], snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx - 1.0),
                        this.a(this.d[snowmanxxxxxxx + 1], snowmanxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx - 1.0)
                     );
                     snowmanxxxxxxxxxxxx = this.b(
                        snowmanxxxxxxxxxxxxxxxxx,
                        this.a(this.d[snowmanxxxxx + 1], snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxx - 1.0),
                        this.a(this.d[snowmanxxxxxxxx + 1], snowmanxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxxxxxxx - 1.0, snowmanxxxxxxxxxxxxxxxxxxx - 1.0)
                     );
                  }

                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx);
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx);
                  double snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
                  snowman[snowman++] += snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanx;
               }
            }
         }
      }
   }
}
