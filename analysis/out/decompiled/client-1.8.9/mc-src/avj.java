import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class avj {
   private static final Logger a = LogManager.getLogger();
   private static final DateFormat b = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
   private static IntBuffer c;
   private static int[] d;

   public static eu a(File var0, int var1, int var2, bfw var3) {
      return a(☃, null, ☃, ☃, ☃);
   }

   public static eu a(File var0, String var1, int var2, int var3, bfw var4) {
      try {
         File ☃ = new File(☃, "screenshots");
         ☃.mkdir();
         if (bqs.i()) {
            ☃ = ☃.a;
            ☃ = ☃.b;
         }

         int ☃x = ☃ * ☃;
         if (c == null || c.capacity() < ☃x) {
            c = BufferUtils.createIntBuffer(☃x);
            d = new int[☃x];
         }

         GL11.glPixelStorei(3333, 1);
         GL11.glPixelStorei(3317, 1);
         ((Buffer)c).clear();
         if (bqs.i()) {
            bfl.i(☃.g);
            GL11.glGetTexImage(3553, 0, 32993, 33639, c);
         } else {
            GL11.glReadPixels(0, 0, ☃, ☃, 32993, 33639, c);
         }

         c.get(d);
         bml.a(d, ☃, ☃);
         BufferedImage ☃xx = null;
         if (bqs.i()) {
            ☃xx = new BufferedImage(☃.c, ☃.d, 1);
            int ☃xxx = ☃.b - ☃.d;

            for (int ☃xxxx = ☃xxx; ☃xxxx < ☃.b; ☃xxxx++) {
               for (int ☃xxxxx = 0; ☃xxxxx < ☃.c; ☃xxxxx++) {
                  ☃xx.setRGB(☃xxxxx, ☃xxxx - ☃xxx, d[☃xxxx * ☃.a + ☃xxxxx]);
               }
            }
         } else {
            ☃xx = new BufferedImage(☃, ☃, 1);
            ☃xx.setRGB(0, 0, ☃, ☃, d, 0, ☃);
         }

         File ☃xxx;
         if (☃ == null) {
            ☃xxx = a(☃);
         } else {
            ☃xxx = new File(☃, ☃);
         }

         ImageIO.write(☃xx, "png", ☃xxx);
         eu ☃xxxx = new fa(☃xxx.getName());
         ☃xxxx.b().a(new et(et.a.b, ☃xxx.getAbsolutePath()));
         ☃xxxx.b().d(true);
         return new fb("screenshot.success", ☃xxxx);
      } catch (Exception var11) {
         a.warn("Couldn't save screenshot", var11);
         return new fb("screenshot.failure", var11.getMessage());
      }
   }

   private static File a(File var0) {
      String ☃ = b.format(new Date()).toString();
      int ☃x = 1;

      while (true) {
         File ☃xx = new File(☃, ☃ + (☃x == 1 ? "" : "_" + ☃x) + ".png");
         if (!☃xx.exists()) {
            return ☃xx;
         }

         ☃x++;
      }
   }
}
