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
      super(☃.O(), new File(☃.v, a.getName()));
      this.l = ☃;
      this.m = null;
   }

   public bpo(ave var1, String var2, String var3, adp var4) {
      super(new File(☃.v, "saves"), ☃.O(), new File(☃.v, a.getName()));
      this.i(☃.L().c());
      this.j(☃);
      this.k(☃);
      this.b(☃.t());
      this.c(☃.c());
      this.c(256);
      this.a(new bpn(this));
      this.l = ☃;
      this.m = this.X() ? kx.a : ☃;
   }

   @Override
   protected bd h() {
      return new bpp();
   }

   @Override
   protected void a(String var1, String var2, long var3, adr var5, String var6) {
      this.a(☃);
      this.d = new le[3];
      this.i = new long[this.d.length][100];
      atp ☃ = this.Y().a(☃, true);
      this.a(this.U(), ☃);
      ato ☃x = ☃.d();
      if (☃x == null) {
         ☃x = new ato(this.m, ☃);
      } else {
         ☃x.a(☃);
      }

      for (int ☃xx = 0; ☃xx < this.d.length; ☃xx++) {
         int ☃xxx = 0;
         if (☃xx == 1) {
            ☃xxx = -1;
         }

         if (☃xx == 2) {
            ☃xxx = 1;
         }

         if (☃xx == 0) {
            if (this.X()) {
               this.d[☃xx] = (le)new kx(this, ☃, ☃x, ☃xxx, this.c).b();
            } else {
               this.d[☃xx] = (le)new le(this, ☃, ☃x, ☃xxx, this.c).b();
            }

            this.d[☃xx].a(this.m);
         } else {
            this.d[☃xx] = (le)new kz(this, ☃, ☃xxx, this.d[0], this.c).b();
         }

         this.d[☃xx].a(new lb(this, this.d[☃xx]));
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
      boolean ☃ = this.n;
      this.n = ave.A().u() != null && ave.A().V();
      if (!☃ && this.n) {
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
            ato ☃x = this.d[0].P();
            ato ☃xx = this.l.f.P();
            if (!☃x.z() && ☃xx.y() != ☃x.y()) {
               k.info("Changing difficulty to {}, from {}", new Object[]{☃xx.y(), ☃x.y()});
               this.a(☃xx.y());
            } else if (☃xx.z() && !☃x.z()) {
               k.info("Locking difficulty to {}", new Object[]{☃xx.y()});

               for (le ☃xxx : this.d) {
                  if (☃xxx != null) {
                     ☃xxx.P().e(true);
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
      this.l.a(☃);
   }

   @Override
   public b b(b var1) {
      ☃ = super.b(☃);
      ☃.g().a("Type", new Callable<String>() {
         public String a() throws Exception {
            return "Integrated Server (map_client.txt)";
         }
      });
      ☃.g()
         .a(
            "Is Modded",
            new Callable<String>() {
               public String a() throws Exception {
                  String ☃ = ClientBrandRetriever.getClientModName();
                  if (!☃.equals("vanilla")) {
                     return "Definitely; Client brand changed to '" + ☃ + "'";
                  } else {
                     ☃ = bpo.this.getServerModName();
                     if (!☃.equals("vanilla")) {
                        return "Definitely; Server brand changed to '" + ☃ + "'";
                     } else {
                        return ave.class.getSigners() == null
                           ? "Very likely; Jar signature invalidated"
                           : "Probably not. Jar signature remains and both client + server brands are untouched.";
                     }
                  }
               }
            }
         );
      return ☃;
   }

   @Override
   public void a(oj var1) {
      super.a(☃);
      if (this.l.f != null) {
         this.l.f.P().a(☃);
      }
   }

   @Override
   public void a(or var1) {
      super.a(☃);
      ☃.a("snooper_partner", this.l.I().f());
   }

   @Override
   public boolean ad() {
      return ave.A().ad();
   }

   @Override
   public String a(adp.a var1, boolean var2) {
      try {
         int ☃ = -1;

         try {
            ☃ = nj.a();
         } catch (IOException var5) {
         }

         if (☃ <= 0) {
            ☃ = 25564;
         }

         this.aq().a(null, ☃);
         k.info("Started on " + ☃);
         this.o = true;
         this.p = new bpr(this.am(), ☃ + "");
         this.p.start();
         this.ap().a(☃);
         this.ap().c(☃);
         return ☃ + "";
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
            for (lf ☃ : Lists.newArrayList(bpo.this.ap().v())) {
               bpo.this.ap().e(☃);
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
      this.ap().a(☃);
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
