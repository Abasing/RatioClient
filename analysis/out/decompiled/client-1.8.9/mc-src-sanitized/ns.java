import java.util.Random;
import java.util.UUID;

public class ns {
   public static final float a = c(2.0F);
   private static final float[] b = new float[65536];
   private static final int[] c;
   private static final double d;
   private static final double[] e;
   private static final double[] f;

   public static float a(float var0) {
      return b[(int)(snowman * 10430.378F) & 65535];
   }

   public static float b(float var0) {
      return b[(int)(snowman * 10430.378F + 16384.0F) & 65535];
   }

   public static float c(float var0) {
      return (float)Math.sqrt(snowman);
   }

   public static float a(double var0) {
      return (float)Math.sqrt(snowman);
   }

   public static int d(float var0) {
      int snowman = (int)snowman;
      return snowman < snowman ? snowman - 1 : snowman;
   }

   public static int b(double var0) {
      return (int)(snowman + 1024.0) - 1024;
   }

   public static int c(double var0) {
      int snowman = (int)snowman;
      return snowman < snowman ? snowman - 1 : snowman;
   }

   public static long d(double var0) {
      long snowman = (long)snowman;
      return snowman < snowman ? snowman - 1L : snowman;
   }

   public static int e(double var0) {
      return (int)(snowman >= 0.0 ? snowman : -snowman + 1.0);
   }

   public static float e(float var0) {
      return snowman >= 0.0F ? snowman : -snowman;
   }

   public static int a(int var0) {
      return snowman >= 0 ? snowman : -snowman;
   }

   public static int f(float var0) {
      int snowman = (int)snowman;
      return snowman > snowman ? snowman + 1 : snowman;
   }

   public static int f(double var0) {
      int snowman = (int)snowman;
      return snowman > snowman ? snowman + 1 : snowman;
   }

   public static int a(int var0, int var1, int var2) {
      if (snowman < snowman) {
         return snowman;
      } else {
         return snowman > snowman ? snowman : snowman;
      }
   }

   public static float a(float var0, float var1, float var2) {
      if (snowman < snowman) {
         return snowman;
      } else {
         return snowman > snowman ? snowman : snowman;
      }
   }

   public static double a(double var0, double var2, double var4) {
      if (snowman < snowman) {
         return snowman;
      } else {
         return snowman > snowman ? snowman : snowman;
      }
   }

   public static double b(double var0, double var2, double var4) {
      if (snowman < 0.0) {
         return snowman;
      } else {
         return snowman > 1.0 ? snowman : snowman + (snowman - snowman) * snowman;
      }
   }

   public static double a(double var0, double var2) {
      if (snowman < 0.0) {
         snowman = -snowman;
      }

      if (snowman < 0.0) {
         snowman = -snowman;
      }

      return snowman > snowman ? snowman : snowman;
   }

   public static int a(int var0, int var1) {
      return snowman < 0 ? -((-snowman - 1) / snowman) - 1 : snowman / snowman;
   }

   public static int a(Random var0, int var1, int var2) {
      return snowman >= snowman ? snowman : snowman.nextInt(snowman - snowman + 1) + snowman;
   }

   public static float a(Random var0, float var1, float var2) {
      return snowman >= snowman ? snowman : snowman.nextFloat() * (snowman - snowman) + snowman;
   }

   public static double a(Random var0, double var1, double var3) {
      return snowman >= snowman ? snowman : snowman.nextDouble() * (snowman - snowman) + snowman;
   }

   public static double a(long[] var0) {
      long snowman = 0L;

      for (long snowmanx : snowman) {
         snowman += snowmanx;
      }

      return (double)snowman / snowman.length;
   }

   public static boolean a(float var0, float var1) {
      return e(snowman - snowman) < 1.0E-5F;
   }

   public static int b(int var0, int var1) {
      return (snowman % snowman + snowman) % snowman;
   }

   public static float g(float var0) {
      snowman %= 360.0F;
      if (snowman >= 180.0F) {
         snowman -= 360.0F;
      }

      if (snowman < -180.0F) {
         snowman += 360.0F;
      }

      return snowman;
   }

   public static double g(double var0) {
      snowman %= 360.0;
      if (snowman >= 180.0) {
         snowman -= 360.0;
      }

      if (snowman < -180.0) {
         snowman += 360.0;
      }

      return snowman;
   }

   public static int a(String var0, int var1) {
      try {
         return Integer.parseInt(snowman);
      } catch (Throwable var3) {
         return snowman;
      }
   }

   public static int a(String var0, int var1, int var2) {
      return Math.max(snowman, a(snowman, snowman));
   }

   public static double a(String var0, double var1) {
      try {
         return Double.parseDouble(snowman);
      } catch (Throwable var4) {
         return snowman;
      }
   }

   public static double a(String var0, double var1, double var3) {
      return Math.max(snowman, a(snowman, snowman));
   }

   public static int b(int var0) {
      int snowman = snowman - 1;
      snowman |= snowman >> 1;
      snowman |= snowman >> 2;
      snowman |= snowman >> 4;
      snowman |= snowman >> 8;
      snowman |= snowman >> 16;
      return snowman + 1;
   }

   private static boolean d(int var0) {
      return snowman != 0 && (snowman & snowman - 1) == 0;
   }

   private static int e(int var0) {
      snowman = d(snowman) ? snowman : b(snowman);
      return c[(int)(snowman * 125613361L >> 27) & 31];
   }

   public static int c(int var0) {
      return e(snowman) - (d(snowman) ? 0 : 1);
   }

   public static int c(int var0, int var1) {
      if (snowman == 0) {
         return 0;
      } else if (snowman == 0) {
         return snowman;
      } else {
         if (snowman < 0) {
            snowman *= -1;
         }

         int snowman = snowman % snowman;
         return snowman == 0 ? snowman : snowman + snowman - snowman;
      }
   }

   public static int b(float var0, float var1, float var2) {
      return b(d(snowman * 255.0F), d(snowman * 255.0F), d(snowman * 255.0F));
   }

   public static int b(int var0, int var1, int var2) {
      int var3 = (snowman << 8) + snowman;
      return (var3 << 8) + snowman;
   }

   public static int d(int var0, int var1) {
      int snowman = (snowman & 0xFF0000) >> 16;
      int snowmanx = (snowman & 0xFF0000) >> 16;
      int snowmanxx = (snowman & 0xFF00) >> 8;
      int snowmanxxx = (snowman & 0xFF00) >> 8;
      int snowmanxxxx = (snowman & 0xFF) >> 0;
      int snowmanxxxxx = (snowman & 0xFF) >> 0;
      int snowmanxxxxxx = (int)((float)snowman * snowmanx / 255.0F);
      int snowmanxxxxxxx = (int)((float)snowmanxx * snowmanxxx / 255.0F);
      int snowmanxxxxxxxx = (int)((float)snowmanxxxx * snowmanxxxxx / 255.0F);
      return snowman & 0xFF000000 | snowmanxxxxxx << 16 | snowmanxxxxxxx << 8 | snowmanxxxxxxxx;
   }

   public static double h(double var0) {
      return snowman - Math.floor(snowman);
   }

   public static long a(df var0) {
      return c(snowman.n(), snowman.o(), snowman.p());
   }

   public static long c(int var0, int var1, int var2) {
      long snowman = snowman * 3129871 ^ snowman * 116129781L ^ snowman;
      return snowman * snowman * 42317861L + snowman * 11L;
   }

   public static UUID a(Random var0) {
      long snowman = snowman.nextLong() & -61441L | 16384L;
      long snowmanx = snowman.nextLong() & 4611686018427387903L | Long.MIN_VALUE;
      return new UUID(snowman, snowmanx);
   }

   public static double c(double var0, double var2, double var4) {
      return (snowman - snowman) / (snowman - snowman);
   }

   public static double b(double var0, double var2) {
      double snowman = snowman * snowman + snowman * snowman;
      if (Double.isNaN(snowman)) {
         return Double.NaN;
      } else {
         boolean snowmanx = snowman < 0.0;
         if (snowmanx) {
            snowman = -snowman;
         }

         boolean snowmanxx = snowman < 0.0;
         if (snowmanxx) {
            snowman = -snowman;
         }

         boolean snowmanxxx = snowman > snowman;
         if (snowmanxxx) {
            double snowmanxxxx = snowman;
            snowman = snowman;
            snowman = snowmanxxxx;
         }

         double snowmanxxxx = i(snowman);
         snowman *= snowmanxxxx;
         snowman *= snowmanxxxx;
         double snowmanxxxxx = d + snowman;
         int snowmanxxxxxx = (int)Double.doubleToRawLongBits(snowmanxxxxx);
         double snowmanxxxxxxx = e[snowmanxxxxxx];
         double snowmanxxxxxxxx = f[snowmanxxxxxx];
         double snowmanxxxxxxxxx = snowmanxxxxx - d;
         double snowmanxxxxxxxxxx = snowman * snowmanxxxxxxxx - snowman * snowmanxxxxxxxxx;
         double snowmanxxxxxxxxxxx = (6.0 + snowmanxxxxxxxxxx * snowmanxxxxxxxxxx) * snowmanxxxxxxxxxx * 0.16666666666666666;
         double snowmanxxxxxxxxxxxx = snowmanxxxxxxx + snowmanxxxxxxxxxxx;
         if (snowmanxxx) {
            snowmanxxxxxxxxxxxx = (Math.PI / 2) - snowmanxxxxxxxxxxxx;
         }

         if (snowmanxx) {
            snowmanxxxxxxxxxxxx = Math.PI - snowmanxxxxxxxxxxxx;
         }

         if (snowmanx) {
            snowmanxxxxxxxxxxxx = -snowmanxxxxxxxxxxxx;
         }

         return snowmanxxxxxxxxxxxx;
      }
   }

   public static double i(double var0) {
      double snowman = 0.5 * snowman;
      long snowmanx = Double.doubleToRawLongBits(snowman);
      snowmanx = 6910469410427058090L - (snowmanx >> 1);
      snowman = Double.longBitsToDouble(snowmanx);
      return snowman * (1.5 - snowman * snowman * snowman);
   }

   public static int c(float var0, float var1, float var2) {
      int snowman = (int)(snowman * 6.0F) % 6;
      float snowmanx = snowman * 6.0F - snowman;
      float snowmanxx = snowman * (1.0F - snowman);
      float snowmanxxx = snowman * (1.0F - snowmanx * snowman);
      float snowmanxxxx = snowman * (1.0F - (1.0F - snowmanx) * snowman);
      float snowmanxxxxx;
      float snowmanxxxxxx;
      float snowmanxxxxxxx;
      switch (snowman) {
         case 0:
            snowmanxxxxx = snowman;
            snowmanxxxxxx = snowmanxxxx;
            snowmanxxxxxxx = snowmanxx;
            break;
         case 1:
            snowmanxxxxx = snowmanxxx;
            snowmanxxxxxx = snowman;
            snowmanxxxxxxx = snowmanxx;
            break;
         case 2:
            snowmanxxxxx = snowmanxx;
            snowmanxxxxxx = snowman;
            snowmanxxxxxxx = snowmanxxxx;
            break;
         case 3:
            snowmanxxxxx = snowmanxx;
            snowmanxxxxxx = snowmanxxx;
            snowmanxxxxxxx = snowman;
            break;
         case 4:
            snowmanxxxxx = snowmanxxxx;
            snowmanxxxxxx = snowmanxx;
            snowmanxxxxxxx = snowman;
            break;
         case 5:
            snowmanxxxxx = snowman;
            snowmanxxxxxx = snowmanxx;
            snowmanxxxxxxx = snowmanxxx;
            break;
         default:
            throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + snowman + ", " + snowman + ", " + snowman);
      }

      int snowman = a((int)(snowmanxxxxx * 255.0F), 0, 255);
      int snowmanx = a((int)(snowmanxxxxxx * 255.0F), 0, 255);
      int snowmanxx = a((int)(snowmanxxxxxxx * 255.0F), 0, 255);
      return snowman << 16 | snowmanx << 8 | snowmanxx;
   }

   static {
      for (int snowman = 0; snowman < 65536; snowman++) {
         b[snowman] = (float)Math.sin(snowman * Math.PI * 2.0 / 65536.0);
      }

      c = new int[]{0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9};
      d = Double.longBitsToDouble(4805340802404319232L);
      e = new double[257];
      f = new double[257];

      for (int snowman = 0; snowman < 257; snowman++) {
         double snowmanx = snowman / 256.0;
         double snowmanxx = Math.asin(snowmanx);
         f[snowman] = Math.cos(snowmanxx);
         e[snowman] = snowmanxx;
      }
   }
}
