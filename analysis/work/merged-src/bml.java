import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.IntBuffer;
import net.badlion.clientcommon.hooks.o;
import net.optifine.Mipmaps;
import net.optifine.reflect.Reflector;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class bml {
   private static final Logger c = LogManager.getLogger();
   private static final IntBuffer d = o.ape;
   public static final blz a = new blz(16, 16);
   public static final int[] b = a.e();
   private static final int[] e;

   public static int a() {
      return bfl.y();
   }

   public static void a(int var0) {
      bfl.h(var0);
   }

   public static int a(int var0, BufferedImage var1) {
      return a(var0, var1, false, false);
   }

   public static void a(int var0, int[] var1, int var2, int var3) {
      b(var0);
      a(0, var1, var2, var3, 0, 0, false, false, false);
   }

   public static int[][] a(int var0, int var1, int[][] var2) {
      return o.generateMipmapData(var0, var1, var2);
   }

   private static int a(int var0, int var1, int var2, int var3, boolean var4) {
      return Mipmaps.alphaBlend(var0, var1, var2, var3);
   }

   private static int a(int var0, int var1, int var2, int var3, int var4) {
      float var5 = (float)Math.pow((var0 >> var4 & 0xFF) / 255.0F, 2.2);
      float var6 = (float)Math.pow((var1 >> var4 & 0xFF) / 255.0F, 2.2);
      float var7 = (float)Math.pow((var2 >> var4 & 0xFF) / 255.0F, 2.2);
      float var8 = (float)Math.pow((var3 >> var4 & 0xFF) / 255.0F, 2.2);
      float var9 = (float)Math.pow((var5 + var6 + var7 + var8) * 0.25, 0.45454545454545453);
      return (int)(var9 * 255.0);
   }

   public static void a(int[][] var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      for (int var7 = 0; var7 < var0.length; var7++) {
         int[] var8 = var0[var7];
         a(var7, var8, var1 >> var7, var2 >> var7, var3 >> var7, var4 >> var7, var5, var6, var0.length > 1);
      }
   }

   private static void a(int var0, int[] var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7, boolean var8) {
      o.uploadTextureSub(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int a(int var0, BufferedImage var1, boolean var2, boolean var3) {
      a(var0, var1.getWidth(), var1.getHeight());
      return a(var0, var1, 0, 0, var2, var3);
   }

   public static int uploadTextureImageAllocate(int var0, int[] var1, int var2, int var3, boolean var4, boolean var5) {
      a(var0, var2, var3);
      return uploadTextureImageSub(var0, var1, var2, var3, 0, 0, var4, var5);
   }

   public static void a(int var0, int var1, int var2) {
      a(var0, 0, var1, var2);
   }

   public static void a(int var0, int var1, int var2, int var3) {
      Class<bml> var4 = bml.class;
      if (Reflector.SplashScreen.exists()) {
         var4 = Reflector.SplashScreen.getTargetClass();
      }

      synchronized (var4) {
         a(var0);
         b(var0);
      }

      if (var1 >= 0) {
         GL11.glTexParameteri(3553, 33085, var1);
         GL11.glTexParameterf(3553, 33082, 0.0F);
         GL11.glTexParameterf(3553, 33083, var1);
         GL11.glTexParameterf(3553, 34049, 0.0F);
      }

      for (int var5 = 0; var5 <= var1; var5++) {
         GL11.glTexImage2D(3553, var5, 32856, var2 >> var5, var3 >> var5, 0, 32993, 33639, (IntBuffer)null);
      }
   }

   public static int uploadTextureImageSub(int var0, int[] var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
      b(var0);
      uploadTextureImageSubImpl(var1, var2, var3, var4, var5, var6, var7);
      return var0;
   }

   public static int a(int var0, BufferedImage var1, int var2, int var3, boolean var4, boolean var5) {
      b(var0);
      a(var1, var2, var3, var4, var5);
      return var0;
   }

   private static void uploadTextureImageSubImpl(int[] var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      o.uploadTextureImageSubImpl(var0, var1, var2, var3, var4, var5, var6);
   }

   private static void a(BufferedImage var0, int var1, int var2, boolean var3, boolean var4) {
      o.uploadTextureImageSubImpl(var0, var1, var2, var3, var4);
   }

   public static void a(boolean var0) {
      if (var0) {
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
      } else {
         GL11.glTexParameteri(3553, 10242, 10497);
         GL11.glTexParameteri(3553, 10243, 10497);
      }
   }

   private static void b(boolean var0) {
      a(var0, false);
   }

   public static void a(boolean var0, boolean var1) {
      if (var0) {
         GL11.glTexParameteri(3553, 10241, var1 ? 9987 : 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
      } else {
         int var2 = Config.getMipmapType();
         GL11.glTexParameteri(3553, 10241, var1 ? var2 : 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
      }
   }

   private static void a(int[] var0, int var1) {
      b(var0, 0, var1);
   }

   private static void b(int[] var0, int var1, int var2) {
      int[] var3 = var0;
      if (ave.A().t.e) {
         var3 = a(var0);
      }

      ((Buffer)d).clear();
      d.put(var3, var1, var2);
      ((Buffer)d).position(0).limit(var2);
   }

   static void b(int var0) {
      bfl.i(var0);
   }

   public static int[] a(bni var0, jy var1) {
      return var0.getResourceImage(var1).readImageData().bBL();
   }

   public static BufferedImage a(InputStream var0) {
      return o.readBufferedImage(var0);
   }

   public static int[] a(int[] var0) {
      int[] var1 = new int[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = c(var0[var2]);
      }

      return var1;
   }

   public static int c(int var0) {
      int var1 = var0 >> 24 & 0xFF;
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      int var5 = (var2 * 30 + var3 * 59 + var4 * 11) / 100;
      int var6 = (var2 * 30 + var3 * 70) / 100;
      int var7 = (var2 * 30 + var4 * 70) / 100;
      return var1 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   public static void a(int[] var0, int var1, int var2) {
      int[] var3 = new int[var1];
      int var4 = var2 / 2;

      for (int var5 = 0; var5 < var4; var5++) {
         System.arraycopy(var0, var5 * var1, var3, 0, var1);
         System.arraycopy(var0, (var2 - 1 - var5) * var1, var0, var5 * var1, var1);
         System.arraycopy(var3, 0, var0, (var2 - 1 - var5) * var1, var1);
      }
   }

   static {
      int var0 = -16777216;
      int var1 = -524040;
      int[] var2 = new int[]{-524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
      int[] var3 = new int[]{-16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
      int var4 = var2.length;

      for (int var5 = 0; var5 < 16; var5++) {
         System.arraycopy(var5 < var4 ? var2 : var3, 0, b, 16 * var5, var4);
         System.arraycopy(var5 < var4 ? var3 : var2, 0, b, 16 * var5 + var4, var4);
      }

      a.d();
      e = new int[4];
   }
}
