import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bme extends bly {
   private static final Logger g = LogManager.getLogger();
   protected final jy f;

   public bme(jy var1) {
      this.f = ☃;
   }

   @Override
   public void a(bni var1) throws IOException {
      this.c();
      InputStream ☃ = null;

      try {
         bnh ☃x = ☃.a(this.f);
         ☃ = ☃x.b();
         BufferedImage ☃xx = bml.a(☃);
         boolean ☃xxx = false;
         boolean ☃xxxx = false;
         if (☃x.c()) {
            try {
               bon ☃xxxxx = ☃x.a("texture");
               if (☃xxxxx != null) {
                  ☃xxx = ☃xxxxx.a();
                  ☃xxxx = ☃xxxxx.b();
               }
            } catch (RuntimeException var11) {
               g.warn("Failed reading metadata of: " + this.f, var11);
            }
         }

         bml.a(this.b(), ☃xx, ☃xxx, ☃xxxx);
      } finally {
         if (☃ != null) {
            ☃.close();
         }
      }
   }
}
