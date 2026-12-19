import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.net.Proxy;
import java.net.URL;
import java.net.Proxy.Type;
import java.util.LinkedHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.badlion.a.Ly;
import net.badlion.a.Mx;
import net.badlion.a.aRx;
import net.badlion.a.cw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.x;
import net.optifine.http.HttpPipeline;
import net.optifine.http.HttpRequest;
import net.optifine.http.HttpResponse;
import net.optifine.player.CapeImageBuffer;
import net.optifine.shaders.ShadersTex;
import org.apache.commons.io.FileUtils;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bma extends bme {
   private static final Logger g = LogManager.getLogger();
   private static final AtomicInteger h = new AtomicInteger(0);
   public final File i;
   public final String j;
   public final bfm k;
   public BufferedImage l;
   private Future future;
   private Thread m;
   private boolean n;
   public Boolean imageFound = null;
   public boolean pipeline = false;

   public bma(File var1, String var2, jy var3, bfm var4) {
      super(var3);
      this.i = var1;
      this.j = var2;
      this.k = var4;
   }

   private void g() {
      if (!this.n && this.l != null) {
         this.n = true;
         if (this.f != null) {
            this.c();
         }

         if (Config.isShaders()) {
            ShadersTex.loadSimpleTexture(super.b(), this.l, false, false, Config.getResourceManager(), this.f, this.getMultiTexID());
         } else {
            bml.a(super.b(), this.l);
         }

         if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().getValue()) {
            Mx.Ok().bP(this.b());
         }
      }
   }

   @Override
   public int b() {
      this.g();
      return super.b();
   }

   public void a(BufferedImage var1) {
      this.l = var1;
      aRx.a(this.k);
      this.imageFound = this.l != null;
   }

   @Override
   public void a(bni var1) {
      if (this.l == null && this.f != null) {
         super.a(var1);
      }

      if (this.m == null) {
         if (this.i != null && this.i.isFile() && this.future == null) {
            this.future = db.jp.l(new cw(this, net.badlion.a.Ly.b.SKIN_CACHE));
         } else {
            this.d();
         }
      }
   }

   public void d() {
      db.jp.l(() -> {
         Object var1 = null;
         g.debug("Downloading http texture from {} to {}", new Object[]{this.j, this.i});
         if (this.shouldPipeline()) {
            this.loadPipelined();
         } else {
            try {
               CloseableHttpResponse var2 = x.bAs().execute(new HttpGet(this.j));
               Throwable var3 = null;

               try {
                  if (var2.getStatusLine().getStatusCode() == 200 || !this.pipeline) {
                     BufferedImage var4;
                     if (this.i != null) {
                        FileUtils.copyInputStreamToFile(var2.getEntity().getContent(), this.i);
                        var4 = ImageIO.read(this.i);
                     } else {
                        var4 = bml.a(var2.getEntity().getContent());
                     }

                     if (this.k != null) {
                        var4 = this.k.a(var4);
                     }

                     this.a(var4);
                     return;
                  }
               } catch (Throwable var23) {
                  var3 = var23;
                  throw var23;
               } finally {
                  if (var2 != null) {
                     if (var3 != null) {
                        try {
                           var2.close();
                        } catch (Throwable var22) {
                           var3.addSuppressed(var22);
                        }
                     } else {
                        var2.close();
                     }
                  }
               }
            } catch (Exception var25) {
               g.error("Couldn't download http texture: " + var25.getClass().getName() + ": " + var25.getMessage());
               return;
            } finally {
               this.loadingFinished();
            }
         }
      });
      this.m = Ly.arM;
   }

   public boolean shouldPipeline() {
      if (!this.pipeline) {
         return false;
      } else {
         Proxy var1 = ave.A().O();
         return var1.type() != Type.DIRECT && var1.type() != Type.SOCKS ? false : this.j.startsWith("http://");
      }
   }

   public void loadPipelined() {
      try {
         URL var1 = new URL(this.j);
         String var2 = var1.getFile();
         String var3 = var1.getHost();
         int var4 = var1.getPort();
         if (var4 <= 0) {
            var4 = "https".equals(var1.getProtocol()) ? 443 : 80;
         }

         String var5 = "GET";
         String var6 = "HTTP/1.1";
         LinkedHashMap var7 = new LinkedHashMap();
         var7.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_7_5) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.64 Safari/537.11");
         var7.put("Host", var3);
         var7.put("Accept", "text/html, image/gif, image/png");
         var7.put("Connection", "keep-alive");
         byte[] var8 = new byte[0];
         HttpRequest var9 = new HttpRequest(var3, var4, ave.A().O(), var5, var2, var6, var7, var8);
         HttpResponse var10 = HttpPipeline.executeRequest(var9);
         if (var10.getStatus() / 100 == 2) {
            byte[] var11 = var10.getBody();
            ByteArrayInputStream var12 = new ByteArrayInputStream(var11);
            BufferedImage var13;
            if (this.i != null) {
               FileUtils.copyInputStreamToFile(var12, this.i);
               var13 = ImageIO.read(this.i);
            } else {
               var13 = bml.a(var12);
            }

            if (this.k != null) {
               var13 = this.k.a(var13);
            }

            this.a(var13);
            return;
         }
      } catch (Exception var17) {
         g.error("Couldn't download http texture: " + var17.getClass().getName() + ": " + var17.getMessage());
         return;
      } finally {
         this.loadingFinished();
      }
   }

   public void loadingFinished() {
      this.imageFound = this.l != null;
      if (!this.imageFound && this.k instanceof CapeImageBuffer) {
         CapeImageBuffer var1 = (CapeImageBuffer)this.k;
         var1.cleanup();
      }
   }

   public bfm getImageBuffer() {
      return this.k;
   }
}
