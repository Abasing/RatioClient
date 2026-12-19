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
      this.g = ☃;
      this.h = ☃;
      this.i = ☃;
   }

   @Override
   public void a(bni var1) throws IOException {
      this.c();

      BufferedImage ☃;
      try {
         BufferedImage ☃x = bml.a(☃.a(this.g).b());
         int ☃xx = ☃x.getType();
         if (☃xx == 0) {
            ☃xx = 6;
         }

         ☃ = new BufferedImage(☃x.getWidth(), ☃x.getHeight(), ☃xx);
         Graphics ☃xxx = ☃.getGraphics();
         ☃xxx.drawImage(☃x, 0, 0, null);

         for (int ☃xxxx = 0; ☃xxxx < 17 && ☃xxxx < this.h.size() && ☃xxxx < this.i.size(); ☃xxxx++) {
            String ☃xxxxx = this.h.get(☃xxxx);
            arn ☃xxxxxx = this.i.get(☃xxxx).e();
            if (☃xxxxx != null) {
               InputStream ☃xxxxxxx = ☃.a(new jy(☃xxxxx)).b();
               BufferedImage ☃xxxxxxxx = bml.a(☃xxxxxxx);
               if (☃xxxxxxxx.getWidth() == ☃.getWidth() && ☃xxxxxxxx.getHeight() == ☃.getHeight() && ☃xxxxxxxx.getType() == 6) {
                  for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < ☃xxxxxxxx.getHeight(); ☃xxxxxxxxx++) {
                     for (int ☃xxxxxxxxxx = 0; ☃xxxxxxxxxx < ☃xxxxxxxx.getWidth(); ☃xxxxxxxxxx++) {
                        int ☃xxxxxxxxxxx = ☃xxxxxxxx.getRGB(☃xxxxxxxxxx, ☃xxxxxxxxx);
                        if ((☃xxxxxxxxxxx & 0xFF000000) != 0) {
                           int ☃xxxxxxxxxxxx = (☃xxxxxxxxxxx & 0xFF0000) << 8 & 0xFF000000;
                           int ☃xxxxxxxxxxxxx = ☃x.getRGB(☃xxxxxxxxxx, ☃xxxxxxxxx);
                           int ☃xxxxxxxxxxxxxx = ns.d(☃xxxxxxxxxxxxx, ☃xxxxxx.L) & 16777215;
                           ☃xxxxxxxx.setRGB(☃xxxxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxxxx | ☃xxxxxxxxxxxxxx);
                        }
                     }
                  }

                  ☃.getGraphics().drawImage(☃xxxxxxxx, 0, 0, null);
               }
            }
         }
      } catch (IOException var17) {
         f.error("Couldn't load layered image", var17);
         return;
      }

      bml.a(this.b(), ☃);
   }
}
