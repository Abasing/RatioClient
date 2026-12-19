import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpo extends MinecraftServer {
   private static final Logger k = LogManager.getLogger();
   private final ave l;
   private final adp m;
   private boolean n;
   private boolean o;
   private bpr p;

   public bpo(ave var1) {
      super(snowman.O(), new File(snowman.v, a.getName()));
      this.l = snowman;
      this.m = null;
   }

   public bpo(ave var1, String var2, String var3, adp var4) {
      super(new File(snowman.v, "saves"), snowman.O(), new File(snowman.v, a.getName()));
      this.i(snowman.L().c());
      this.j(snowman);
      this.k(snowman);
      this.b(snowman.t());
      this.c(snowman.c());
      this.c(256);
      this.a(new bpn(this));
      this.l = snowman;
      this.m = this.X() ? kx.a : snowman;
   }

   @Override
   protected bd h() {
      return new bpp();
   }

   @Override
   protected void a(String var1, String var2, long var3, adr var5, String var6) {
      this.a(snowman);
      this.d = new le[3];
      this.i = new long[this.d.length][100];
      atp snowman = this.Y().a(snowman, true);
      this.a(this.U(), snowman);
      ato snowmanx = snowman.d();
      if (snowmanx == null) {
         snowmanx = new ato(this.m, snowman);
      } else {
         snowmanx.a(snowman);
      }

      for (int snowmanxx = 0; snowmanxx < this.d.length; snowmanxx++) {
         int snowmanxxx = 0;
         if (snowmanxx == 1) {
            snowmanxxx = -1;
         }

         if (snowmanxx == 2) {
            snowmanxxx = 1;
         }

         if (snowmanxx == 0) {
            if (this.X()) {
               this.d[snowmanxx] = (le)new kx(this, snowman, snowmanx, snowmanxxx, this.c).b();
            } else {
               this.d[snowmanxx] = (le)new le(this, snowman, snowmanx, snowmanxxx, this.c).b();
            }

            this.d[snowmanxx].a(this.m);
         } else {
            this.d[snowmanxx] = (le)new kz(this, snowman, snowmanxxx, this.d[0], this.c).b();
         }

         this.d[snowmanxx].a(new lb(this, this.d[snowmanxx]));
      }

      this.ap().a(this.d);
      if (this.d[0].P().y() == null) {
         this.a(this.l.t.az);
      }

      this.k();
   }

   @Override
   protected boolean i() throws IOException {
      k.info("Starting integrated minecraft server version 1.8.9");
      this.d(true);
      this.e(true);
      this.f(true);
      this.g(true);
      this.h(true);
      k.info("Generating keypair");
      this.a(ng.b());
      this.a(this.U(), this.V(), this.m.d(), this.m.h(), this.m.j());
      this.l(this.S() + " - " + this.d[0].P().k());
      return true;
   }

   @Override
   protected void A() {
      boolean snowman = this.n;
      this.n = ave.A().u() != null && ave.A().V();
      if (!snowman && this.n) {
         k.info("Saving and pausing game...");
         this.ap().j();
         this.a(false);
      }

      if (this.n) {
         synchronized (this.j) {
            while (!this.j.isEmpty()) {
               g.a(this.j.poll(), k);
            }
         }
      } else {
         super.A();
         if (this.l.t.c != this.ap().s()) {
            k.info("Changing view distance to {}, from {}", new Object[]{this.l.t.c, this.ap().s()});
            this.ap().a(this.l.t.c);
         }

         if (this.l.f != null) {
            ato snowmanx = this.d[0].P();
            ato snowmanxx = this.l.f.P();
            if (!snowmanx.z() && snowmanxx.y() != snowmanx.y()) {
               k.info("Changing difficulty to {}, from {}", new Object[]{snowmanxx.y(), snowmanx.y()});
               this.a(snowmanxx.y());
            } else if (snowmanxx.z() && !snowmanx.z()) {
               k.info("Locking difficulty to {}", new Object[]{snowmanxx.y()});

               for (le snowmanxxx : this.d) {
                  if (snowmanxxx != null) {
                     snowmanxxx.P().e(true);
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean l() {
      return false;
   }

   @Override
   public adp.a m() {
      return this.m.e();
   }

   @Override
   public oj n() {
      return this.l.f.P().y();
   }

   @Override
   public boolean o() {
      return this.m.f();
   }

   @Override
   public boolean q() {
      return true;
   }

   @Override
   public boolean r() {
      return true;
   }

   @Override
   public File y() {
      return this.l.v;
   }

   @Override
   public boolean ae() {
      return false;
   }

   @Override
   public boolean ai() {
      return false;
   }

   @Override
   protected void a(b var1) {
      this.l.a(snowman);
   }

   @Override
   public b b(b var1) {
      snowman = super.b(snowman);
      snowman.g().a("Type", new Callable<String>() {
         public String a() throws Exception {
            return "Integrated Server (map_client.txt)";
         }
      });
      snowman.g()
         .a(
            "Is Modded",
            new Callable<String>() {
               public String a() throws Exception {
                  String snowman = ClientBrandRetriever.getClientModName();
                  if (!snowman.equals("vanilla")) {
                     return "Definitely; Client brand changed to '" + snowman + "'";
                  } else {
                     snowman = bpo.this.getServerModName();
                     if (!snowman.equals("vanilla")) {
                        return "Definitely; Server brand changed to '" + snowman + "'";
                     } else {
                        return ave.class.getSigners() == null
                           ? "Very likely; Jar signature invalidated"
                           : "Probably not. Jar signature remains and both client + server brands are untouched.";
                     }
                  }
               }
            }
         );
      return snowman;
   }

   @Override
   public void a(oj var1) {
      super.a(snowman);
      if (this.l.f != null) {
         this.l.f.P().a(snowman);
      }
   }

   @Override
   public void a(or var1) {
      super.a(snowman);
      snowman.a("snooper_partner", this.l.I().f());
   }

   @Override
   public boolean ad() {
      return ave.A().ad();
   }

   @Override
   public String a(adp.a var1, boolean var2) {
      try {
         int snowman = -1;

         try {
            snowman = nj.a();
         } catch (IOException var5) {
         }

         if (snowman <= 0) {
            snowman = 25564;
         }

         this.aq().a(null, snowman);
         k.info("Started on " + snowman);
         this.o = true;
         this.p = new bpr(this.am(), snowman + "");
         this.p.start();
         this.ap().a(snowman);
         this.ap().c(snowman);
         return snowman + "";
      } catch (IOException var6) {
         return null;
      }
   }

   @Override
   public void t() {
      super.t();
      if (this.p != null) {
         this.p.interrupt();
         this.p = null;
      }
   }

   @Override
   public void w() {
      Futures.getUnchecked(this.a(new Runnable() {
         @Override
         public void run() {
            for (lf snowman : Lists.newArrayList(bpo.this.ap().v())) {
               bpo.this.ap().e(snowman);
            }
         }
      }));
      super.w();
      if (this.p != null) {
         this.p.interrupt();
         this.p = null;
      }
   }

   public void a() {
      this.x();
   }

   public boolean b() {
      return this.o;
   }

   @Override
   public void a(adp.a var1) {
      this.ap().a(snowman);
   }

   @Override
   public boolean al() {
      return true;
   }

   @Override
   public int p() {
      return 4;
   }
}
