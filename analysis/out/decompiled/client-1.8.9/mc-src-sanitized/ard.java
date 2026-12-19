import java.util.Random;

public class ard extends arh {
   private arg[] a;
   private int b;

   public ard(Random var1, int var2) {
      this.b = snowman;
      this.a = new arg[snowman];

      for (int snowman = 0; snowman < snowman; snowman++) {
         this.a[snowman] = new arg(snowman);
      }
   }

   public double a(double var1, double var3) {
      double snowman = 0.0;
      double snowmanx = 1.0;

      for (int snowmanxx = 0; snowmanxx < this.b; snowmanxx++) {
         snowman += this.a[snowmanxx].a(snowman * snowmanx, snowman * snowmanx) / snowmanx;
         snowmanx /= 2.0;
      }

      return snowman;
   }

   public double[] a(double[] var1, double var2, double var4, int var6, int var7, double var8, double var10, double var12) {
      return this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, 0.5);
   }

   public double[] a(double[] var1, double var2, double var4, int var6, int var7, double var8, double var10, double var12, double var14) {
      if (snowman != null && snowman.length >= snowman * snowman) {
         for (int snowman = 0; snowman < snowman.length; snowman++) {
            snowman[snowman] = 0.0;
         }
      } else {
         snowman = new double[snowman * snowman];
      }

      double snowman = 1.0;
      double snowmanx = 1.0;

      for (int snowmanxx = 0; snowmanxx < this.b; snowmanxx++) {
         this.a[snowmanxx].a(snowman, snowman, snowman, snowman, snowman, snowman * snowmanx * snowman, snowman * snowmanx * snowman, 0.55 / snowman);
         snowmanx *= snowman;
         snowman *= snowman;
      }

      return snowman;
   }
}
