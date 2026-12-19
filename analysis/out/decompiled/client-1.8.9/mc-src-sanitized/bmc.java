import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmc extends bly {
   private static final Logger f = LogManager.getLogger();
   private final jy g;
   private final List<String> h;
   private final List<zd> i;

   public bmc(jy var1, List<String> var2, List<zd> var3) {
      this.g = snowman;
      this.h = snowman;
      this.i = snowman;
   }

   @Override
   public void a(bni var1) throws IOException {
      this.c();

      BufferedImage snowman;
      try {
         BufferedImage snowmanx = bml.a(snowman.a(this.g).b());
         int snowmanxx = snowmanx.getType();
         if (snowmanxx == 0) {
            snowmanxx = 6;
         }

         snowman = new BufferedImage(snowmanx.getWidth(), snowmanx.getHeight(), snowmanxx);
         Graphics snowmanxxx = snowman.getGraphics();
         snowmanxxx.drawImage(snowmanx, 0, 0, null);

         for (int snowmanxxxx = 0; snowmanxxxx < 17 && snowmanxxxx < this.h.size() && snowmanxxxx < this.i.size(); snowmanxxxx++) {
            String snowmanxxxxx = this.h.get(snowmanxxxx);
            arn snowmanxxxxxx = this.i.get(snowmanxxxx).e();
            if (snowmanxxxxx != null) {
               InputStream snowmanxxxxxxx = snowman.a(new jy(snowmanxxxxx)).b();
               BufferedImage snowmanxxxxxxxx = bml.a(snowmanxxxxxxx);
               if (snowmanxxxxxxxx.getWidth() == snowman.getWidth() && snowmanxxxxxxxx.getHeight() == snowman.getHeight() && snowmanxxxxxxxx.getType() == 6) {
                  for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < snowmanxxxxxxxx.getHeight(); snowmanxxxxxxxxx++) {
                     for (int snowmanxxxxxxxxxx = 0; snowmanxxxxxxxxxx < snowmanxxxxxxxx.getWidth(); snowmanxxxxxxxxxx++) {
                        int snowmanxxxxxxxxxxx = snowmanxxxxxxxx.getRGB(snowmanxxxxxxxxxx, snowmanxxxxxxxxx);
                        if ((snowmanxxxxxxxxxxx & 0xFF000000) != 0) {
                           int snowmanxxxxxxxxxxxx = (snowmanxxxxxxxxxxx & 0xFF0000) << 8 & 0xFF000000;
                           int snowmanxxxxxxxxxxxxx = snowmanx.getRGB(snowmanxxxxxxxxxx, snowmanxxxxxxxxx);
                           int snowmanxxxxxxxxxxxxxx = ns.d(snowmanxxxxxxxxxxxxx, snowmanxxxxxx.L) & 16777215;
                           snowmanxxxxxxxx.setRGB(snowmanxxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxxxx | snowmanxxxxxxxxxxxxxx);
                        }
                     }
                  }

                  snowman.getGraphics().drawImage(snowmanxxxxxxxx, 0, 0, null);
               }
            }
         }
      } catch (IOException var17) {
         f.error("Couldn't load layered image", var17);
         return;
      }

      bml.a(this.b(), snowman);
   }
}
