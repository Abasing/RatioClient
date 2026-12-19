import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awz extends axu {
   private static final AtomicInteger a = new AtomicInteger(0);
   private static final Logger f = LogManager.getLogger();
   private ek g;
   private boolean h;
   private final axu i;

   public awz(axu var1, ave var2, bde var3) {
      this.j = snowman;
      this.i = snowman;
      bdd snowman = bdd.a(snowman.b);
      snowman.a(null);
      snowman.a(snowman);
      this.a(snowman.a(), snowman.b());
   }

   public awz(axu var1, ave var2, String var3, int var4) {
      this.j = snowman;
      this.i = snowman;
      snowman.a(null);
      this.a(snowman, snowman);
   }

   private void a(final String var1, final int var2) {
      f.info("Connecting to " + snowman + ", " + snowman);
      (new Thread("Server Connector #" + a.incrementAndGet()) {
         @Override
         public void run() {
            InetAddress snowman = null;

            try {
               if (awz.this.h) {
                  return;
               }

               snowman = InetAddress.getByName(snowman);
               awz.this.g = ek.a(snowman, snowman, awz.this.j.t.f());
               awz.this.g.a(new bcx(awz.this.g, awz.this.j, awz.this.i));
               awz.this.g.a(new jc(47, snowman, snowman, el.d));
               awz.this.g.a(new jl(awz.this.j.L().e()));
            } catch (UnknownHostException var5) {
               if (awz.this.h) {
                  return;
               }

               awz.f.error("Couldn't connect to server", var5);
               awz.this.j.a(new axh(awz.this.i, "connect.failed", new fb("disconnect.genericReason", "Unknown host")));
            } catch (Exception var6) {
               if (awz.this.h) {
                  return;
               }

               awz.f.error("Couldn't connect to server", var6);
               String snowmanx = var6.toString();
               if (snowman != null) {
                  String snowmanxx = snowman.toString() + ":" + snowman;
                  snowmanx = snowmanx.replaceAll(snowmanxx, "");
               }

               awz.this.j.a(new axh(awz.this.i, "connect.failed", new fb("disconnect.genericReason", snowmanx)));
            }
         }
      }).start();
   }

   @Override
   public void e() {
      if (this.g != null) {
         if (this.g.g()) {
            this.g.a();
         } else {
            this.g.l();
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   public void b() {
      this.n.clear();
      this.n.add(new avs(0, this.l / 2 - 100, this.m / 4 + 120 + 12, bnq.a("gui.cancel")));
   }

   @Override
   protected void a(avs var1) {
      if (snowman.k == 0) {
         this.h = true;
         if (this.g != null) {
            this.g.a(new fa("Aborted"));
         }

         this.j.a(this.i);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      if (this.g == null) {
         this.a(this.q, bnq.a("connect.connecting"), this.l / 2, this.m / 2 - 50, 16777215);
      } else {
         this.a(this.q, bnq.a("connect.authorizing"), this.l / 2, this.m / 2 - 50, 16777215);
      }

      super.a(snowman, snowman, snowman);
   }
}
