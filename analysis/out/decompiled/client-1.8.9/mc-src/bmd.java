import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmd extends bly {
   private static final Logger g = LogManager.getLogger();
   public final List<String> f;

   public bmd(String... var1) {
      this.f = Lists.newArrayList(☃);
   }

   @Override
   public void a(bni var1) throws IOException {
      this.c();
      BufferedImage ☃ = null;

      try {
         for (String ☃x : this.f) {
            if (☃x != null) {
               InputStream ☃xx = ☃.a(new jy(☃x)).b();
               BufferedImage ☃xxx = bml.a(☃xx);
               if (☃ == null) {
                  ☃ = new BufferedImage(☃xxx.getWidth(), ☃xxx.getHeight(), 2);
               }

               ☃.getGraphics().drawImage(☃xxx, 0, 0, null);
            }
         }
      } catch (IOException var7) {
         g.error("Couldn't load layered image", var7);
         return;
      }

      bml.a(this.b(), ☃);
   }
}
