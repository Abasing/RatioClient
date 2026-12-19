import java.util.Random;

public class arc extends arh {
   private arb[] a;
   private int b;

   public arc(Random var1, int var2) {
      this.b = snowman;
      this.a = new arb[snowman];

      for (int snowman = 0; snowman < snowman; snowman++) {
         this.a[snowman] = new arb(snowman);
      }
   }

   public double[] a(double[] var1, int var2, int var3, int var4, int var5, int var6, int var7, double var8, double var10, double var12) {
      if (snowman == null) {
         snowman = new double[snowman * snowman * snowman];
      } else {
         for (int snowman = 0; snowman < snowman.length; snowman++) {
            snowman[snowman] = 0.0;
         }
      }

      double snowman = 1.0;

      for (int snowmanx = 0; snowmanx < this.b; snowmanx++) {
         double snowmanxx = snowman * snowman * snowman;
         double snowmanxxx = snowman * snowman * snowman;
         double snowmanxxxx = snowman * snowman * snowman;
         long snowmanxxxxx = ns.d(snowmanxx);
         long snowmanxxxxxx = ns.d(snowmanxxxx);
         snowmanxx -= snowmanxxxxx;
         snowmanxxxx -= snowmanxxxxxx;
         snowmanxxxxx %= 16777216L;
         snowmanxxxxxx %= 16777216L;
         snowmanxx += snowmanxxxxx;
         snowmanxxxx += snowmanxxxxxx;
         this.a[snowmanx].a(snowman, snowmanxx, snowmanxxx, snowmanxxxx, snowman, snowman, snowman, snowman * snowman, snowman * snowman, snowman * snowman, snowman);
         snowman /= 2.0;
      }

      return snowman;
   }

   public double[] a(double[] var1, int var2, int var3, int var4, int var5, double var6, double var8, double var10) {
      return this.a(snowman, snowman, 10, snowman, snowman, 1, snowman, snowman, 1.0, snowman);
   }
}
