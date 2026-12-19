import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bme extends bly {
   private static final Logger g = LogManager.getLogger();
   protected final jy f;

   public bme(jy var1) {
      this.f = snowman;
   }

   @Override
   public void a(bni var1) throws IOException {
      this.c();
      InputStream snowman = null;

      try {
         bnh snowmanx = snowman.a(this.f);
         snowman = snowmanx.b();
         BufferedImage snowmanxx = bml.a(snowman);
         boolean snowmanxxx = false;
         boolean snowmanxxxx = false;
         if (snowmanx.c()) {
            try {
               bon snowmanxxxxx = snowmanx.a("texture");
               if (snowmanxxxxx != null) {
                  snowmanxxx = snowmanxxxxx.a();
                  snowmanxxxx = snowmanxxxxx.b();
               }
            } catch (RuntimeException var11) {
               g.warn("Failed reading metadata of: " + this.f, var11);
            }
         }

         bml.a(this.b(), snowmanxx, snowmanxxx, snowmanxxxx);
      } finally {
         if (snowman != null) {
            snowman.close();
         }
      }
   }
}
