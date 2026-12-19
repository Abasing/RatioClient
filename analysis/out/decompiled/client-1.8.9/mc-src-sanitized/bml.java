import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class bml {
   private static final Logger c = LogManager.getLogger();
   private static final IntBuffer d = avd.f(4194304);
   public static final blz a = new blz(16, 16);
   public static final int[] b = a.e();
   private static final int[] e;

   public static int a() {
      return bfl.y();
   }

   public static void a(int var0) {
      bfl.h(snowman);
   }

   public static int a(int var0, BufferedImage var1) {
      return a(snowman, snowman, false, false);
   }

   public static void a(int var0, int[] var1, int var2, int var3) {
      b(snowman);
      a(0, snowman, snowman, snowman, 0, 0, false, false, false);
   }

   public static int[][] a(int var0, int var1, int[][] var2) {
      int[][] snowman = new int[snowman + 1][];
      snowman[0] = snowman[0];
      if (snowman > 0) {
         boolean snowmanx = false;

         for (int snowmanxx = 0; snowmanxx < snowman.length; snowmanxx++) {
            if (snowman[0][snowmanxx] >> 24 == 0) {
               snowmanx = true;
               break;
            }
         }

         for (int snowmanxxx = 1; snowmanxxx <= snowman; snowmanxxx++) {
            if (snowman[snowmanxxx] != null) {
               snowman[snowmanxxx] = snowman[snowmanxxx];
            } else {
               int[] snowmanxxxx = snowman[snowmanxxx - 1];
               int[] snowmanxxxxx = new int[snowmanxxxx.length >> 2];
               int snowmanxxxxxx = snowman >> snowmanxxx;
               int snowmanxxxxxxx = snowmanxxxxx.length / snowmanxxxxxx;
               int snowmanxxxxxxxx = snowmanxxxxxx << 1;

               for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowmanxxxxxx; snowmanxxxxxxxxx++) {
                  for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < snowmanxxxxxxx; snowmanxxxxxxxxxx++) {
                     int snowmanxxxxxxxxxxx = 2 * (snowmanxxxxxxxxx + snowmanxxxxxxxxxx * snowmanxxxxxxxx);
                     snowmanxxxxx[snowmanxxxxxxxxx + snowmanxxxxxxxxxx * snowmanxxxxxx] = a(
                        snowmanxxxx[snowmanxxxxxxxxxxx + 0], snowmanxxxx[snowmanxxxxxxxxxxx + 1], snowmanxxxx[snowmanxxxxxxxxxxx + 0 + snowmanxxxxxxxx], snowmanxxxx[snowmanxxxxxxxxxxx + 1 + snowmanxxxxxxxx], snowmanx
                     );
                  }
               }

               snowman[snowmanxxx] = snowmanxxxxx;
            }
         }
      }

      return snowman;
   }

   private static int a(int var0, int var1, int var2, int var3, boolean var4) {
      if (!snowman) {
         int snowman = a(snowman, snowman, snowman, snowman, 24);
         int snowmanx = a(snowman, snowman, snowman, snowman, 16);
         int snowmanxx = a(snowman, snowman, snowman, snowman, 8);
         int snowmanxxx = a(snowman, snowman, snowman, snowman, 0);
         return snowman << 24 | snowmanx << 16 | snowmanxx << 8 | snowmanxxx;
      } else {
         e[0] = snowman;
         e[1] = snowman;
         e[2] = snowman;
         e[3] = snowman;
         float snowman = 0.0F;
         float snowmanx = 0.0F;
         float snowmanxx = 0.0F;
         float snowmanxxx = 0.0F;

         for (int snowmanxxxx = 0; snowmanxxxx < 4; snowmanxxxx++) {
            if (e[snowmanxxxx] >> 24 != 0) {
               snowman += (float)Math.pow((e[snowmanxxxx] >> 24 & 0xFF) / 255.0F, 2.2);
               snowmanx += (float)Math.pow((e[snowmanxxxx] >> 16 & 0xFF) / 255.0F, 2.2);
               snowmanxx += (float)Math.pow((e[snowmanxxxx] >> 8 & 0xFF) / 255.0F, 2.2);
               snowmanxxx += (float)Math.pow((e[snowmanxxxx] >> 0 & 0xFF) / 255.0F, 2.2);
            }
         }

         snowman /= 4.0F;
         snowmanx /= 4.0F;
         snowmanxx /= 4.0F;
         snowmanxxx /= 4.0F;
         int snowmanxxxxx = (int)(Math.pow(snowman, 0.45454545454545453) * 255.0);
         int snowmanxxxxxx = (int)(Math.pow(snowmanx, 0.45454545454545453) * 255.0);
         int snowmanxxxxxxx = (int)(Math.pow(snowmanxx, 0.45454545454545453) * 255.0);
         int snowmanxxxxxxxx = (int)(Math.pow(snowmanxxx, 0.45454545454545453) * 255.0);
         if (snowmanxxxxx < 96) {
            snowmanxxxxx = 0;
         }

         return snowmanxxxxx << 24 | snowmanxxxxxx << 16 | snowmanxxxxxxx << 8 | snowmanxxxxxxxx;
      }
   }

   private static int a(int var0, int var1, int var2, int var3, int var4) {
      float snowman = (float)Math.pow((snowman >> snowman & 0xFF) / 255.0F, 2.2);
      float snowmanx = (float)Math.pow((snowman >> snowman & 0xFF) / 255.0F, 2.2);
      float snowmanxx = (float)Math.pow((snowman >> snowman & 0xFF) / 255.0F, 2.2);
      float snowmanxxx = (float)Math.pow((snowman >> snowman & 0xFF) / 255.0F, 2.2);
      float snowmanxxxx = (float)Math.pow((snowman + snowmanx + snowmanxx + snowmanxxx) * 0.25, 0.45454545454545453);
      return (int)(snowmanxxxx * 255.0);
   }

   public static void a(int[][] var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      for (int snowman = 0; snowman < snowman.length; snowman++) {
         int[] snowmanx = snowman[snowman];
         a(snowman, snowmanx, snowman >> snowman, snowman >> snowman, snowman >> snowman, snowman >> snowman, snowman, snowman, snowman.length > 1);
      }
   }

   private static void a(int var0, int[] var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, boolean var8) {
      int snowman = 4194304 / snowman;
      a(snowman, snowman);
      a(snowman);
      int snowmanx = 0;

      while (snowmanx < snowman * snowman) {
         int snowmanxx = snowmanx / snowman;
         int snowmanxxx = Math.min(snowman, snowman - snowmanxx);
         int snowmanxxxx = snowman * snowmanxxx;
         b(snowman, snowmanx, snowmanxxxx);
         GL11.glTexSubImage2D(3553, snowman, snowman, snowman + snowmanxx, snowman, snowmanxxx, 32993, 33639, d);
         snowmanx += snowman * snowmanxxx;
      }
   }

   public static int a(int var0, BufferedImage var1, boolean var2, boolean var3) {
      a(snowman, snowman.getWidth(), snowman.getHeight());
      return a(snowman, snowman, 0, 0, snowman, snowman);
   }

   public static void a(int var0, int var1, int var2) {
      a(snowman, 0, snowman, snowman);
   }

   public static void a(int var0, int var1, int var2, int var3) {
      a(snowman);
      b(snowman);
      if (snowman >= 0) {
         GL11.glTexParameteri(3553, 33085, snowman);
         GL11.glTexParameterf(3553, 33082, 0.0F);
         GL11.glTexParameterf(3553, 33083, snowman);
         GL11.glTexParameterf(3553, 34049, 0.0F);
      }

      for (int snowman = 0; snowman <= snowman; snowman++) {
         GL11.glTexImage2D(3553, snowman, 6408, snowman >> snowman, snowman >> snowman, 0, 32993, 33639, (IntBuffer)null);
      }
   }

   public static int a(int var0, BufferedImage var1, int var2, int var3, boolean var4, boolean var5) {
      b(snowman);
      a(snowman, snowman, snowman, snowman, snowman);
      return snowman;
   }

   private static void a(BufferedImage var0, int var1, int var2, boolean var3, boolean var4) {
      int snowman = snowman.getWidth();
      int snowmanx = snowman.getHeight();
      int snowmanxx = 4194304 / snowman;
      int[] snowmanxxx = new int[snowmanxx * snowman];
      b(snowman);
      a(snowman);

      for (int snowmanxxxx = 0; snowmanxxxx < snowman * snowmanx; snowmanxxxx += snowman * snowmanxx) {
         int snowmanxxxxx = snowmanxxxx / snowman;
         int snowmanxxxxxx = Math.min(snowmanxx, snowmanx - snowmanxxxxx);
         int snowmanxxxxxxx = snowman * snowmanxxxxxx;
         snowman.getRGB(0, snowmanxxxxx, snowman, snowmanxxxxxx, snowmanxxx, 0, snowman);
         a(snowmanxxx, snowmanxxxxxxx);
         GL11.glTexSubImage2D(3553, 0, snowman, snowman + snowmanxxxxx, snowman, snowmanxxxxxx, 32993, 33639, d);
      }
   }

   private static void a(boolean var0) {
      if (snowman) {
         GL11.glTexParameteri(3553, 10242, 10496);
         GL11.glTexParameteri(3553, 10243, 10496);
      } else {
         GL11.glTexParameteri(3553, 10242, 10497);
         GL11.glTexParameteri(3553, 10243, 10497);
      }
   }

   private static void b(boolean var0) {
      a(snowman, false);
   }

   private static void a(boolean var0, boolean var1) {
      if (snowman) {
         GL11.glTexParameteri(3553, 10241, snowman ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
      } else {
         GL11.glTexParameteri(3553, 10241, snowman ? 9986 : 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
      }
   }

   private static void a(int[] var0, int var1) {
      b(snowman, 0, snowman);
   }

   private static void b(int[] var0, int var1, int var2) {
      int[] snowman = snowman;
      if (ave.A().t.e) {
         snowman = a(snowman);
      }

      ((Buffer)d).clear();
      d.put(snowman, snowman, snowman);
      ((Buffer)d).position(0).limit(snowman);
   }

   static void b(int var0) {
      bfl.i(snowman);
   }

   public static int[] a(bni var0, jy var1) throws IOException {
      BufferedImage snowman = a(snowman.a(snowman).b());
      int snowmanx = snowman.getWidth();
      int snowmanxx = snowman.getHeight();
      int[] snowmanxxx = new int[snowmanx * snowmanxx];
      snowman.getRGB(0, 0, snowmanx, snowmanxx, snowmanxxx, 0, snowmanx);
      return snowmanxxx;
   }

   public static BufferedImage a(InputStream var0) throws IOException {
      BufferedImage var1;
      try {
         var1 = ImageIO.read(snowman);
      } finally {
         IOUtils.closeQuietly(snowman);
      }

      return var1;
   }

   public static int[] a(int[] var0) {
      int[] snowman = new int[snowman.length];

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         snowman[snowmanx] = c(snowman[snowmanx]);
      }

      return snowman;
   }

   public static int c(int var0) {
      int snowman = snowman >> 24 & 0xFF;
      int snowmanx = snowman >> 16 & 0xFF;
      int snowmanxx = snowman >> 8 & 0xFF;
      int snowmanxxx = snowman & 0xFF;
      int snowmanxxxx = (snowmanx * 30 + snowmanxx * 59 + snowmanxxx * 11) / 100;
      int snowmanxxxxx = (snowmanx * 30 + snowmanxx * 70) / 100;
      int snowmanxxxxxx = (snowmanx * 30 + snowmanxxx * 70) / 100;
      return snowman << 24 | snowmanxxxx << 16 | snowmanxxxxx << 8 | snowmanxxxxxx;
   }

   public static void a(int[] var0, int var1, int var2) {
      int[] snowman = new int[snowman];
      int snowmanx = snowman / 2;

      for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
         System.arraycopy(snowman, snowmanxx * snowman, snowman, 0, snowman);
         System.arraycopy(snowman, (snowman - 1 - snowmanxx) * snowman, snowman, snowmanxx * snowman, snowman);
         System.arraycopy(snowman, 0, snowman, (snowman - 1 - snowmanxx) * snowman, snowman);
      }
   }

   static {
      int snowman = -16777216;
      int snowmanx = -524040;
      int[] snowmanxx = new int[]{-524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
      int[] snowmanxxx = new int[]{-16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
      int snowmanxxxx = snowmanxx.length;

      for (int snowmanxxxxx = 0; snowmanxxxxx < 16; snowmanxxxxx++) {
         System.arraycopy(snowmanxxxxx < snowmanxxxx ? snowmanxx : snowmanxxx, 0, b, 16 * snowmanxxxxx, snowmanxxxx);
         System.arraycopy(snowmanxxxxx < snowmanxxxx ? snowmanxxx : snowmanxx, 0, b, 16 * snowmanxxxxx + snowmanxxxx, snowmanxxxx);
      }

      a.d();
      e = new int[4];
   }
}
