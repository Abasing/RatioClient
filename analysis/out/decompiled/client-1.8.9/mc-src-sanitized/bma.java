import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bma extends bme {
   private static final Logger g = LogManager.getLogger();
   private static final AtomicInteger h = new AtomicInteger(0);
   private final File i;
   private final String j;
   private final bfm k;
   private BufferedImage l;
   private Thread m;
   private boolean n;

   public bma(File var1, String var2, jy var3, bfm var4) {
      super(snowman);
      this.i = snowman;
      this.j = snowman;
      this.k = snowman;
   }

   private void g() {
      if (!this.n) {
         if (this.l != null) {
            if (this.f != null) {
               this.c();
            }

            bml.a(super.b(), this.l);
            this.n = true;
         }
      }
   }

   @Override
   public int b() {
      this.g();
      return super.b();
   }

   public void a(BufferedImage var1) {
      this.l = snowman;
      if (this.k != null) {
         this.k.a();
      }
   }

   @Override
   public void a(bni var1) throws IOException {
      if (this.l == null && this.f != null) {
         super.a(snowman);
      }

      if (this.m == null) {
         if (this.i != null && this.i.isFile()) {
            g.debug("Loading http texture from local cache ({})", new Object[]{this.i});

            try {
               this.l = ImageIO.read(this.i);
               if (this.k != null) {
                  this.a(this.k.a(this.l));
               }
            } catch (IOException var3) {
               g.error("Couldn't load skin " + this.i, var3);
               this.d();
            }
         } else {
            this.d();
         }
      }
   }

   protected void d() {
      this.m = new Thread("Texture Downloader #" + h.incrementAndGet()) {
         @Override
         public void run() {
            HttpURLConnection snowman = null;
            bma.g.debug("Downloading http texture from {} to {}", new Object[]{bma.this.j, bma.this.i});

            try {
               snowman = (HttpURLConnection)new URL(bma.this.j).openConnection(ave.A().O());
               snowman.setDoInput(true);
               snowman.setDoOutput(false);
               snowman.connect();
               if (snowman.getResponseCode() / 100 == 2) {
                  BufferedImage snowmanx;
                  if (bma.this.i != null) {
                     FileUtils.copyInputStreamToFile(snowman.getInputStream(), bma.this.i);
                     snowmanx = ImageIO.read(bma.this.i);
                  } else {
                     snowmanx = bml.a(snowman.getInputStream());
                  }

                  if (bma.this.k != null) {
                     snowmanx = bma.this.k.a(snowmanx);
                  }

                  bma.this.a(snowmanx);
                  return;
               }
            } catch (Exception var6) {
               bma.g.error("Couldn't download http texture", var6);
               return;
            } finally {
               if (snowman != null) {
                  snowman.disconnect();
               }
            }
         }
      };
      this.m.setDaemon(true);
      this.m.start();
   }
}
