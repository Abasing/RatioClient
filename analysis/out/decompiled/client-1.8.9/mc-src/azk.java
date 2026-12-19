import com.google.common.base.Charsets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.image.BufferedImage;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azk implements awd.a {
   private static final Logger a = LogManager.getLogger();
   private static final ThreadPoolExecutor b = new ScheduledThreadPoolExecutor(
      5, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build()
   );
   private static final jy c = new jy("textures/misc/unknown_server.png");
   private static final jy d = new jy("textures/gui/server_selection.png");
   private final azh e;
   private final ave f;
   private final bde g;
   private final jy h;
   private String i;
   private blz j;
   private long k;

   protected azk(azh var1, bde var2) {
      this.e = ☃;
      this.g = ☃;
      this.f = ave.A();
      this.h = new jy("servers/" + ☃.b + "/icon");
      this.j = (blz)this.f.P().b(this.h);
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (!this.g.h) {
         this.g.h = true;
         this.g.e = -2L;
         this.g.d = "";
         this.g.c = "";
         b.submit(new Runnable() {
            @Override
            public void run() {
               try {
                  azk.this.e.g().a(azk.this.g);
               } catch (UnknownHostException var2x) {
                  azk.this.g.e = -1L;
                  azk.this.g.d = a.e + "Can't resolve hostname";
               } catch (Exception var3x) {
                  azk.this.g.e = -1L;
                  azk.this.g.d = a.e + "Can't connect to server.";
               }
            }
         });
      }

      boolean ☃ = this.g.f > 47;
      boolean ☃x = this.g.f < 47;
      boolean ☃xx = ☃ || ☃x;
      this.f.k.a(this.g.a, ☃ + 32 + 3, ☃ + 1, 16777215);
      List<String> ☃xxx = this.f.k.c(this.g.d, ☃ - 32 - 2);

      for (int ☃xxxx = 0; ☃xxxx < Math.min(☃xxx.size(), 2); ☃xxxx++) {
         this.f.k.a(☃xxx.get(☃xxxx), ☃ + 32 + 3, ☃ + 12 + this.f.k.a * ☃xxxx, 8421504);
      }

      String ☃xxxx = ☃xx ? a.e + this.g.g : this.g.c;
      int ☃xxxxx = this.f.k.a(☃xxxx);
      this.f.k.a(☃xxxx, ☃ + ☃ - ☃xxxxx - 15 - 2, ☃ + 1, 8421504);
      int ☃xxxxxx = 0;
      String ☃xxxxxxx = null;
      int ☃xxxxxxxx;
      String ☃xxxxxxxxx;
      if (☃xx) {
         ☃xxxxxxxx = 5;
         ☃xxxxxxxxx = ☃ ? "Client out of date!" : "Server out of date!";
         ☃xxxxxxx = this.g.i;
      } else if (this.g.h && this.g.e != -2L) {
         if (this.g.e < 0L) {
            ☃xxxxxxxx = 5;
         } else if (this.g.e < 150L) {
            ☃xxxxxxxx = 0;
         } else if (this.g.e < 300L) {
            ☃xxxxxxxx = 1;
         } else if (this.g.e < 600L) {
            ☃xxxxxxxx = 2;
         } else if (this.g.e < 1000L) {
            ☃xxxxxxxx = 3;
         } else {
            ☃xxxxxxxx = 4;
         }

         if (this.g.e < 0L) {
            ☃xxxxxxxxx = "(no connection)";
         } else {
            ☃xxxxxxxxx = this.g.e + "ms";
            ☃xxxxxxx = this.g.i;
         }
      } else {
         ☃xxxxxx = 1;
         ☃xxxxxxxx = (int)(ave.J() / 100L + ☃ * 2 & 7L);
         if (☃xxxxxxxx > 4) {
            ☃xxxxxxxx = 8 - ☃xxxxxxxx;
         }

         ☃xxxxxxxxx = "Pinging...";
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.f.P().a(avp.d);
      avp.a(☃ + ☃ - 15, ☃, ☃xxxxxx * 10, 176 + ☃xxxxxxxx * 8, 10, 8, 256.0F, 256.0F);
      if (this.g.c() != null && !this.g.c().equals(this.i)) {
         this.i = this.g.c();
         this.c();
         this.e.h().b();
      }

      if (this.j != null) {
         this.a(☃, ☃, this.h);
      } else {
         this.a(☃, ☃, c);
      }

      int ☃xxxxxxxxxx = ☃ - ☃;
      int ☃xxxxxxxxxxx = ☃ - ☃;
      if (☃xxxxxxxxxx >= ☃ - 15 && ☃xxxxxxxxxx <= ☃ - 5 && ☃xxxxxxxxxxx >= 0 && ☃xxxxxxxxxxx <= 8) {
         this.e.a(☃xxxxxxxxx);
      } else if (☃xxxxxxxxxx >= ☃ - ☃xxxxx - 15 - 2 && ☃xxxxxxxxxx <= ☃ - 15 - 2 && ☃xxxxxxxxxxx >= 0 && ☃xxxxxxxxxxx <= 8) {
         this.e.a(☃xxxxxxx);
      }

      if (this.f.t.A || ☃) {
         this.f.P().a(d);
         avp.a(☃, ☃, ☃ + 32, ☃ + 32, -1601138544);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         int ☃xxxxxxxxxxxx = ☃ - ☃;
         int ☃xxxxxxxxxxxxx = ☃ - ☃;
         if (this.b()) {
            if (☃xxxxxxxxxxxx < 32 && ☃xxxxxxxxxxxx > 16) {
               avp.a(☃, ☃, 0.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(☃, ☃, 0.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         }

         if (this.e.a(this, ☃)) {
            if (☃xxxxxxxxxxxx < 16 && ☃xxxxxxxxxxxxx < 16) {
               avp.a(☃, ☃, 96.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(☃, ☃, 96.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         }

         if (this.e.b(this, ☃)) {
            if (☃xxxxxxxxxxxx < 16 && ☃xxxxxxxxxxxxx > 16) {
               avp.a(☃, ☃, 64.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(☃, ☃, 64.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         }
      }
   }

   protected void a(int var1, int var2, jy var3) {
      this.f.P().a(☃);
      bfl.l();
      avp.a(☃, ☃, 0.0F, 0.0F, 32, 32, 32.0F, 32.0F);
      bfl.k();
   }

   private boolean b() {
      return true;
   }

   private void c() {
      if (this.g.c() == null) {
         this.f.P().c(this.h);
         this.j = null;
      } else {
         ByteBuf ☃ = Unpooled.copiedBuffer(this.g.c(), Charsets.UTF_8);
         ByteBuf ☃x = Base64.decode(☃);

         BufferedImage ☃xx;
         label62: {
            try {
               ☃xx = bml.a(new ByteBufInputStream(☃x));
               Validate.validState(☃xx.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
               Validate.validState(☃xx.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
               break label62;
            } catch (Throwable var8) {
               a.error("Invalid icon for server " + this.g.a + " (" + this.g.b + ")", var8);
               this.g.a(null);
            } finally {
               ☃.release();
               ☃x.release();
            }

            return;
         }

         if (this.j == null) {
            this.j = new blz(☃xx.getWidth(), ☃xx.getHeight());
            this.f.P().a(this.h, this.j);
         }

         ☃xx.getRGB(0, 0, ☃xx.getWidth(), ☃xx.getHeight(), this.j.e(), 0, ☃xx.getWidth());
         this.j.d();
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (☃ <= 32) {
         if (☃ < 32 && ☃ > 16 && this.b()) {
            this.e.b(☃);
            this.e.f();
            return true;
         }

         if (☃ < 16 && ☃ < 16 && this.e.a(this, ☃)) {
            this.e.a(this, ☃, axu.r());
            return true;
         }

         if (☃ < 16 && ☃ > 16 && this.e.b(this, ☃)) {
            this.e.b(this, ☃, axu.r());
            return true;
         }
      }

      this.e.b(☃);
      if (ave.J() - this.k < 250L) {
         this.e.f();
      }

      this.k = ave.J();
      return false;
   }

   @Override
   public void a(int var1, int var2, int var3) {
   }

   @Override
   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   public bde a() {
      return this.g;
   }
}
