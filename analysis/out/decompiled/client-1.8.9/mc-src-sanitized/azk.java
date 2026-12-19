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
      this.e = snowman;
      this.g = snowman;
      this.f = ave.A();
      this.h = new jy("servers/" + snowman.b + "/icon");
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

      boolean snowman = this.g.f > 47;
      boolean snowmanx = this.g.f < 47;
      boolean snowmanxx = snowman || snowmanx;
      this.f.k.a(this.g.a, snowman + 32 + 3, snowman + 1, 16777215);
      List<String> snowmanxxx = this.f.k.c(this.g.d, snowman - 32 - 2);

      for (int snowmanxxxx = 0; snowmanxxxx < Math.min(snowmanxxx.size(), 2); snowmanxxxx++) {
         this.f.k.a(snowmanxxx.get(snowmanxxxx), snowman + 32 + 3, snowman + 12 + this.f.k.a * snowmanxxxx, 8421504);
      }

      String snowmanxxxx = snowmanxx ? a.e + this.g.g : this.g.c;
      int snowmanxxxxx = this.f.k.a(snowmanxxxx);
      this.f.k.a(snowmanxxxx, snowman + snowman - snowmanxxxxx - 15 - 2, snowman + 1, 8421504);
      int snowmanxxxxxx = 0;
      String snowmanxxxxxxx = null;
      int snowmanxxxxxxxx;
      String snowmanxxxxxxxxx;
      if (snowmanxx) {
         snowmanxxxxxxxx = 5;
         snowmanxxxxxxxxx = snowman ? "Client out of date!" : "Server out of date!";
         snowmanxxxxxxx = this.g.i;
      } else if (this.g.h && this.g.e != -2L) {
         if (this.g.e < 0L) {
            snowmanxxxxxxxx = 5;
         } else if (this.g.e < 150L) {
            snowmanxxxxxxxx = 0;
         } else if (this.g.e < 300L) {
            snowmanxxxxxxxx = 1;
         } else if (this.g.e < 600L) {
            snowmanxxxxxxxx = 2;
         } else if (this.g.e < 1000L) {
            snowmanxxxxxxxx = 3;
         } else {
            snowmanxxxxxxxx = 4;
         }

         if (this.g.e < 0L) {
            snowmanxxxxxxxxx = "(no connection)";
         } else {
            snowmanxxxxxxxxx = this.g.e + "ms";
            snowmanxxxxxxx = this.g.i;
         }
      } else {
         snowmanxxxxxx = 1;
         snowmanxxxxxxxx = (int)(ave.J() / 100L + snowman * 2 & 7L);
         if (snowmanxxxxxxxx > 4) {
            snowmanxxxxxxxx = 8 - snowmanxxxxxxxx;
         }

         snowmanxxxxxxxxx = "Pinging...";
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.f.P().a(avp.d);
      avp.a(snowman + snowman - 15, snowman, snowmanxxxxxx * 10, 176 + snowmanxxxxxxxx * 8, 10, 8, 256.0F, 256.0F);
      if (this.g.c() != null && !this.g.c().equals(this.i)) {
         this.i = this.g.c();
         this.c();
         this.e.h().b();
      }

      if (this.j != null) {
         this.a(snowman, snowman, this.h);
      } else {
         this.a(snowman, snowman, c);
      }

      int snowmanxxxxxxxxxx = snowman - snowman;
      int snowmanxxxxxxxxxxx = snowman - snowman;
      if (snowmanxxxxxxxxxx >= snowman - 15 && snowmanxxxxxxxxxx <= snowman - 5 && snowmanxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxx <= 8) {
         this.e.a(snowmanxxxxxxxxx);
      } else if (snowmanxxxxxxxxxx >= snowman - snowmanxxxxx - 15 - 2 && snowmanxxxxxxxxxx <= snowman - 15 - 2 && snowmanxxxxxxxxxxx >= 0 && snowmanxxxxxxxxxxx <= 8) {
         this.e.a(snowmanxxxxxxx);
      }

      if (this.f.t.A || snowman) {
         this.f.P().a(d);
         avp.a(snowman, snowman, snowman + 32, snowman + 32, -1601138544);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         int snowmanxxxxxxxxxxxx = snowman - snowman;
         int snowmanxxxxxxxxxxxxx = snowman - snowman;
         if (this.b()) {
            if (snowmanxxxxxxxxxxxx < 32 && snowmanxxxxxxxxxxxx > 16) {
               avp.a(snowman, snowman, 0.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(snowman, snowman, 0.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         }

         if (this.e.a(this, snowman)) {
            if (snowmanxxxxxxxxxxxx < 16 && snowmanxxxxxxxxxxxxx < 16) {
               avp.a(snowman, snowman, 96.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(snowman, snowman, 96.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         }

         if (this.e.b(this, snowman)) {
            if (snowmanxxxxxxxxxxxx < 16 && snowmanxxxxxxxxxxxxx > 16) {
               avp.a(snowman, snowman, 64.0F, 32.0F, 32, 32, 256.0F, 256.0F);
            } else {
               avp.a(snowman, snowman, 64.0F, 0.0F, 32, 32, 256.0F, 256.0F);
            }
         }
      }
   }

   protected void a(int var1, int var2, jy var3) {
      this.f.P().a(snowman);
      bfl.l();
      avp.a(snowman, snowman, 0.0F, 0.0F, 32, 32, 32.0F, 32.0F);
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
         ByteBuf snowman = Unpooled.copiedBuffer(this.g.c(), Charsets.UTF_8);
         ByteBuf snowmanx = Base64.decode(snowman);

         BufferedImage snowmanxx;
         label62: {
            try {
               snowmanxx = bml.a(new ByteBufInputStream(snowmanx));
               Validate.validState(snowmanxx.getWidth() == 64, "Must be 64 pixels wide", new Object[0]);
               Validate.validState(snowmanxx.getHeight() == 64, "Must be 64 pixels high", new Object[0]);
               break label62;
            } catch (Throwable var8) {
               a.error("Invalid icon for server " + this.g.a + " (" + this.g.b + ")", var8);
               this.g.a(null);
            } finally {
               snowman.release();
               snowmanx.release();
            }

            return;
         }

         if (this.j == null) {
            this.j = new blz(snowmanxx.getWidth(), snowmanxx.getHeight());
            this.f.P().a(this.h, this.j);
         }

         snowmanxx.getRGB(0, 0, snowmanxx.getWidth(), snowmanxx.getHeight(), this.j.e(), 0, snowmanxx.getWidth());
         this.j.d();
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (snowman <= 32) {
         if (snowman < 32 && snowman > 16 && this.b()) {
            this.e.b(snowman);
            this.e.f();
            return true;
         }

         if (snowman < 16 && snowman < 16 && this.e.a(this, snowman)) {
            this.e.a(this, snowman, axu.r());
            return true;
         }

         if (snowman < 16 && snowman > 16 && this.e.b(this, snowman)) {
            this.e.b(this, snowman, axu.r());
            return true;
         }
      }

      this.e.b(snowman);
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
