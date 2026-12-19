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
      return a(snowman, null, snowman, snowman, snowman);
   }

   public static eu a(File var0, String var1, int var2, int var3, bfw var4) {
      try {
         File snowman = new File(snowman, "screenshots");
         snowman.mkdir();
         if (bqs.i()) {
            snowman = snowman.a;
            snowman = snowman.b;
         }

         int snowmanx = snowman * snowman;
         if (c == null || c.capacity() < snowmanx) {
            c = BufferUtils.createIntBuffer(snowmanx);
            d = new int[snowmanx];
         }

         GL11.glPixelStorei(3333, 1);
         GL11.glPixelStorei(3317, 1);
         ((Buffer)c).clear();
         if (bqs.i()) {
            bfl.i(snowman.g);
            GL11.glGetTexImage(3553, 0, 32993, 33639, c);
         } else {
            GL11.glReadPixels(0, 0, snowman, snowman, 32993, 33639, c);
         }

         c.get(d);
         bml.a(d, snowman, snowman);
         BufferedImage snowmanxx = null;
         if (bqs.i()) {
            snowmanxx = new BufferedImage(snowman.c, snowman.d, 1);
            int snowmanxxx = snowman.b - snowman.d;

            for (int snowmanxxxx = snowmanxxx; snowmanxxxx < snowman.b; snowmanxxxx++) {
               for (int snowmanxxxxx = 0; snowmanxxxxx < snowman.c; snowmanxxxxx++) {
                  snowmanxx.setRGB(snowmanxxxxx, snowmanxxxx - snowmanxxx, d[snowmanxxxx * snowman.a + snowmanxxxxx]);
               }
            }
         } else {
            snowmanxx = new BufferedImage(snowman, snowman, 1);
            snowmanxx.setRGB(0, 0, snowman, snowman, d, 0, snowman);
         }

         File snowmanxxx;
         if (snowman == null) {
            snowmanxxx = a(snowman);
         } else {
            snowmanxxx = new File(snowman, snowman);
         }

         ImageIO.write(snowmanxx, "png", snowmanxxx);
         eu snowmanxxxx = new fa(snowmanxxx.getName());
         snowmanxxxx.b().a(new et(et.a.b, snowmanxxx.getAbsolutePath()));
         snowmanxxxx.b().d(true);
         return new fb("screenshot.success", snowmanxxxx);
      } catch (Exception var11) {
         a.warn("Couldn't save screenshot", var11);
         return new fb("screenshot.failure", var11.getMessage());
      }
   }

   private static File a(File var0) {
      String snowman = b.format(new Date()).toString();
      int snowmanx = 1;

      while (true) {
         File snowmanxx = new File(snowman, snowman + (snowmanx == 1 ? "" : "_" + snowmanx) + ".png");
         if (!snowmanxx.exists()) {
            return snowmanxx;
         }

         snowmanx++;
      }
   }
}
