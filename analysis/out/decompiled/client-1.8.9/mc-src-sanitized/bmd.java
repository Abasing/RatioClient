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
      this.f = Lists.newArrayList(snowman);
   }

   @Override
   public void a(bni var1) throws IOException {
      this.c();
      BufferedImage snowman = null;

      try {
         for (String snowmanx : this.f) {
            if (snowmanx != null) {
               InputStream snowmanxx = snowman.a(new jy(snowmanx)).b();
               BufferedImage snowmanxxx = bml.a(snowmanxx);
               if (snowman == null) {
                  snowman = new BufferedImage(snowmanxxx.getWidth(), snowmanxxx.getHeight(), 2);
               }

               snowman.getGraphics().drawImage(snowmanxxx, 0, 0, null);
            }
         }
      } catch (IOException var7) {
         g.error("Couldn't load layered image", var7);
         return;
      }

      bml.a(this.b(), snowman);
   }
}
