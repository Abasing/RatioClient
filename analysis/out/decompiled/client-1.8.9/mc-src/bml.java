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
      bfl.h(☃);
   }

   public static int a(int var0, BufferedImage var1) {
      return a(☃, ☃, false, false);
   }

   public static void a(int var0, int[] var1, int var2, int var3) {
      b(☃);
      a(0, ☃, ☃, ☃, 0, 0, false, false, false);
   }

   public static int[][] a(int var0, int var1, int[][] var2) {
      int[][] ☃ = new int[☃ + 1][];
      ☃[0] = ☃[0];
      if (☃ > 0) {
         boolean ☃x = false;

         for (int ☃xx = 0; ☃xx < ☃.length; ☃xx++) {
            if (☃[0][☃xx] >> 24 == 0) {
               ☃x = true;
               break;
            }
         }

         for (int ☃xxx = 1; ☃xxx <= ☃; ☃xxx++) {
            if (☃[☃xxx] != null) {
               ☃[☃xxx] = ☃[☃xxx];
            } else {
               int[] ☃xxxx = ☃[☃xxx - 1];
               int[] ☃xxxxx = new int[☃xxxx.length >> 2];
               int ☃xxxxxx = ☃ >> ☃xxx;
               int ☃xxxxxxx = ☃xxxxx.length / ☃xxxxxx;
               int ☃xxxxxxxx = ☃xxxxxx << 1;

               for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < ☃xxxxxx; ☃xxxxxxxxx++) {
                  for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < ☃xxxxxxx; ☃xxxxxxxxxx++) {
                     int ☃xxxxxxxxxxx = 2 * (☃xxxxxxxxx + ☃xxxxxxxxxx * ☃xxxxxxxx);
                     ☃xxxxx[☃xxxxxxxxx + ☃xxxxxxxxxx * ☃xxxxxx] = a(
                        ☃xxxx[☃xxxxxxxxxxx + 0], ☃xxxx[☃xxxxxxxxxxx + 1], ☃xxxx[☃xxxxxxxxxxx + 0 + ☃xxxxxxxx], ☃xxxx[☃xxxxxxxxxxx + 1 + ☃xxxxxxxx], ☃x
                     );
                  }
               }

               ☃[☃xxx] = ☃xxxxx;
            }
         }
      }

      return ☃;
   }

   private static int a(int var0, int var1, int var2, int var3, boolean var4) {
      if (!☃) {
         int ☃ = a(☃, ☃, ☃, ☃, 24);
         int ☃x = a(☃, ☃, ☃, ☃, 16);
         int ☃xx = a(☃, ☃, ☃, ☃, 8);
         int ☃xxx = a(☃, ☃, ☃, ☃, 0);
         return ☃ << 24 | ☃x << 16 | ☃xx << 8 | ☃xxx;
      } else {
         e[0] = ☃;
         e[1] = ☃;
         e[2] = ☃;
         e[3] = ☃;
         float ☃ = 0.0F;
         float ☃x = 0.0F;
         float ☃xx = 0.0F;
         float ☃xxx = 0.0F;

         for (int ☃xxxx = 0; ☃xxxx < 4; ☃xxxx++) {
            if (e[☃xxxx] >> 24 != 0) {
               ☃ += (float)Math.pow((e[☃xxxx] >> 24 & 0xFF) / 255.0F, 2.2);
               ☃x += (float)Math.pow((e[☃xxxx] >> 16 & 0xFF) / 255.0F, 2.2);
               ☃xx += (float)Math.pow((e[☃xxxx] >> 8 & 0xFF) / 255.0F, 2.2);
               ☃xxx += (float)Math.pow((e[☃xxxx] >> 0 & 0xFF) / 255.0F, 2.2);
            }
         }

         ☃ /= 4.0F;
         ☃x /= 4.0F;
         ☃xx /= 4.0F;
         ☃xxx /= 4.0F;
         int ☃xxxxx = (int)(Math.pow(☃, 0.45454545454545453) * 255.0);
         int ☃xxxxxx = (int)(Math.pow(☃x, 0.45454545454545453) * 255.0);
         int ☃xxxxxxx = (int)(Math.pow(☃xx, 0.45454545454545453) * 255.0);
         int ☃xxxxxxxx = (int)(Math.pow(☃xxx, 0.45454545454545453) * 255.0);
         if (☃xxxxx < 96) {
            ☃xxxxx = 0;
         }

         return ☃xxxxx << 24 | ☃xxxxxx << 16 | ☃xxxxxxx << 8 | ☃xxxxxxxx;
      }
   }

   private static int a(int var0, int var1, int var2, int var3, int var4) {
      float ☃ = (float)Math.pow((☃ >> ☃ & 0xFF) / 255.0F, 2.2);
      float ☃x = (float)Math.pow((☃ >> ☃ & 0xFF) / 255.0F, 2.2);
      float ☃xx = (float)Math.pow((☃ >> ☃ & 0xFF) / 255.0F, 2.2);
      float ☃xxx = (float)Math.pow((☃ >> ☃ & 0xFF) / 255.0F, 2.2);
      float ☃xxxx = (float)Math.pow((☃ + ☃x + ☃xx + ☃xxx) * 0.25, 0.45454545454545453);
      return (int)(☃xxxx * 255.0);
   }

   public static void a(int[][] var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      for (int ☃ = 0; ☃ < ☃.length; ☃++) {
         int[] ☃x = ☃[☃];
         a(☃, ☃x, ☃ >> ☃, ☃ >> ☃, ☃ >> ☃, ☃ >> ☃, ☃, ☃, ☃.length > 1);
      }
   }

   private static void a(int var0, int[] var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, boolean var8) {
      int ☃ = 4194304 / ☃;
      a(☃, ☃);
      a(☃);
      int ☃x = 0;

      while (☃x < ☃ * ☃) {
         int ☃xx = ☃x / ☃;
         int ☃xxx = Math.min(☃, ☃ - ☃xx);
         int ☃xxxx = ☃ * ☃xxx;
         b(☃, ☃x, ☃xxxx);
         GL11.glTexSubImage2D(3553, ☃, ☃, ☃ + ☃xx, ☃, ☃xxx, 32993, 33639, d);
         ☃x += ☃ * ☃xxx;
      }
   }

   public static int a(int var0, BufferedImage var1, boolean var2, boolean var3) {
      a(☃, ☃.getWidth(), ☃.getHeight());
      return a(☃, ☃, 0, 0, ☃, ☃);
   }

   public static void a(int var0, int var1, int var2) {
      a(☃, 0, ☃, ☃);
   }

   public static void a(int var0, int var1, int var2, int var3) {
      a(☃);
      b(☃);
      if (☃ >= 0) {
         GL11.glTexParameteri(3553, 33085, ☃);
         GL11.glTexParameterf(3553, 33082, 0.0F);
         GL11.glTexParameterf(3553, 33083, ☃);
         GL11.glTexParameterf(3553, 34049, 0.0F);
      }

      for (int ☃ = 0; ☃ <= ☃; ☃++) {
         GL11.glTexImage2D(3553, ☃, 6408, ☃ >> ☃, ☃ >> ☃, 0, 32993, 33639, (IntBuffer)null);
      }
   }

   public static int a(int var0, BufferedImage var1, int var2, int var3, boolean var4, boolean var5) {
      b(☃);
      a(☃, ☃, ☃, ☃, ☃);
      return ☃;
   }

   private static void a(BufferedImage var0, int var1, int var2, boolean var3, boolean var4) {
      int ☃ = ☃.getWidth();
      int ☃x = ☃.getHeight();
      int ☃xx = 4194304 / ☃;
      int[] ☃xxx = new int[☃xx * ☃];
      b(☃);
      a(☃);

      for (int ☃xxxx = 0; ☃xxxx < ☃ * ☃x; ☃xxxx += ☃ * ☃xx) {
         int ☃xxxxx = ☃xxxx / ☃;
         int ☃xxxxxx = Math.min(☃xx, ☃x - ☃xxxxx);
         int ☃xxxxxxx = ☃ * ☃xxxxxx;
         ☃.getRGB(0, ☃xxxxx, ☃, ☃xxxxxx, ☃xxx, 0, ☃);
         a(☃xxx, ☃xxxxxxx);
         GL11.glTexSubImage2D(3553, 0, ☃, ☃ + ☃xxxxx, ☃, ☃xxxxxx, 32993, 33639, d);
      }
   }

   private static void a(boolean var0) {
      if (☃) {
         GL11.glTexParameteri(3553, 10242, 10496);
         GL11.glTexParameteri(3553, 10243, 10496);
      } else {
         GL11.glTexParameteri(3553, 10242, 10497);
         GL11.glTexParameteri(3553, 10243, 10497);
      }
   }

   private static void b(boolean var0) {
      a(☃, false);
   }

   private static void a(boolean var0, boolean var1) {
      if (☃) {
         GL11.glTexParameteri(3553, 10241, ☃ ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
      } else {
         GL11.glTexParameteri(3553, 10241, ☃ ? 9986 : 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
      }
   }

   private static void a(int[] var0, int var1) {
      b(☃, 0, ☃);
   }

   private static void b(int[] var0, int var1, int var2) {
      int[] ☃ = ☃;
      if (ave.A().t.e) {
         ☃ = a(☃);
      }

      ((Buffer)d).clear();
      d.put(☃, ☃, ☃);
      ((Buffer)d).position(0).limit(☃);
   }

   static void b(int var0) {
      bfl.i(☃);
   }

   public static int[] a(bni var0, jy var1) throws IOException {
      BufferedImage ☃ = a(☃.a(☃).b());
      int ☃x = ☃.getWidth();
      int ☃xx = ☃.getHeight();
      int[] ☃xxx = new int[☃x * ☃xx];
      ☃.getRGB(0, 0, ☃x, ☃xx, ☃xxx, 0, ☃x);
      return ☃xxx;
   }

   public static BufferedImage a(InputStream var0) throws IOException {
      BufferedImage var1;
      try {
         var1 = ImageIO.read(☃);
      } finally {
         IOUtils.closeQuietly(☃);
      }

      return var1;
   }

   public static int[] a(int[] var0) {
      int[] ☃ = new int[☃.length];

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         ☃[☃x] = c(☃[☃x]);
      }

      return ☃;
   }

   public static int c(int var0) {
      int ☃ = ☃ >> 24 & 0xFF;
      int ☃x = ☃ >> 16 & 0xFF;
      int ☃xx = ☃ >> 8 & 0xFF;
      int ☃xxx = ☃ & 0xFF;
      int ☃xxxx = (☃x * 30 + ☃xx * 59 + ☃xxx * 11) / 100;
      int ☃xxxxx = (☃x * 30 + ☃xx * 70) / 100;
      int ☃xxxxxx = (☃x * 30 + ☃xxx * 70) / 100;
      return ☃ << 24 | ☃xxxx << 16 | ☃xxxxx << 8 | ☃xxxxxx;
   }

   public static void a(int[] var0, int var1, int var2) {
      int[] ☃ = new int[☃];
      int ☃x = ☃ / 2;

      for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
         System.arraycopy(☃, ☃xx * ☃, ☃, 0, ☃);
         System.arraycopy(☃, (☃ - 1 - ☃xx) * ☃, ☃, ☃xx * ☃, ☃);
         System.arraycopy(☃, 0, ☃, (☃ - 1 - ☃xx) * ☃, ☃);
      }
   }

   static {
      int ☃ = -16777216;
      int ☃x = -524040;
      int[] ☃xx = new int[]{-524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
      int[] ☃xxx = new int[]{-16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
      int ☃xxxx = ☃xx.length;

      for (int ☃xxxxx = 0; ☃xxxxx < 16; ☃xxxxx++) {
         System.arraycopy(☃xxxxx < ☃xxxx ? ☃xx : ☃xxx, 0, b, 16 * ☃xxxxx, ☃xxxx);
         System.arraycopy(☃xxxxx < ☃xxxx ? ☃xxx : ☃xx, 0, b, 16 * ☃xxxxx + ☃xxxx, ☃xxxx);
      }

      a.d();
      e = new int[4];
   }
}
