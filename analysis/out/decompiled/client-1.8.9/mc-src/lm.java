import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Floats;
import com.google.common.util.concurrent.Futures;
import io.netty.buffer.Unpooled;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lm implements ic, km {
   private static final Logger c = LogManager.getLogger();
   public final ek a;
   private final MinecraftServer d;
   public lf b;
   private int e;
   private int f;
   private int g;
   private boolean h;
   private int i;
   private long j;
   private long k;
   private int l;
   private int m;
   private nm<Short> n = new nm<>();
   private double o;
   private double p;
   private double q;
   private boolean r = true;

   public lm(MinecraftServer var1, ek var2, lf var3) {
      this.d = ☃;
      this.a = ☃;
      ☃.a(this);
      this.b = ☃;
      ☃.a = this;
   }

   @Override
   public void c() {
      this.h = false;
      this.e++;
      this.d.c.a("keepAlive");
      if (this.e - this.k > 40L) {
         this.k = this.e;
         this.j = this.d();
         this.i = (int)this.j;
         this.a(new gn(this.i));
      }

      this.d.c.b();
      if (this.l > 0) {
         this.l--;
      }

      if (this.m > 0) {
         this.m--;
      }

      if (this.b.D() > 0L && this.d.aA() > 0 && MinecraftServer.az() - this.b.D() > this.d.aA() * 1000 * 60) {
         this.c("You have been idle for too long!");
      }
   }

   public ek a() {
      return this.a;
   }

   public void c(String var1) {
      final fa ☃ = new fa(☃);
      this.a.a(new gh(☃), new GenericFutureListener<Future<? super Void>>() {
         public void operationComplete(Future<? super Void> var1) throws Exception {
            lm.this.a.a(☃);
         }
      });
      this.a.k();
      Futures.getUnchecked(this.d.a(new Runnable() {
         @Override
         public void run() {
            lm.this.a.l();
         }
      }));
   }

   @Override
   public void a(it var1) {
      fh.a(☃, this, this.b.u());
      this.b.a(☃.a(), ☃.b(), ☃.c(), ☃.d());
   }

   private boolean b(ip var1) {
      return !Doubles.isFinite(☃.a()) || !Doubles.isFinite(☃.b()) || !Doubles.isFinite(☃.c()) || !Floats.isFinite(☃.e()) || !Floats.isFinite(☃.d());
   }

   @Override
   public void a(ip var1) {
      fh.a(☃, this, this.b.u());
      if (this.b(☃)) {
         this.c("Invalid move packet received");
      } else {
         le ☃ = this.d.a(this.b.am);
         this.h = true;
         if (!this.b.i) {
            double ☃x = this.b.s;
            double ☃xx = this.b.t;
            double ☃xxx = this.b.u;
            double ☃xxxx = 0.0;
            double ☃xxxxx = ☃.a() - this.o;
            double ☃xxxxxx = ☃.b() - this.p;
            double ☃xxxxxxx = ☃.c() - this.q;
            if (☃.g()) {
               ☃xxxx = ☃xxxxx * ☃xxxxx + ☃xxxxxx * ☃xxxxxx + ☃xxxxxxx * ☃xxxxxxx;
               if (!this.r && ☃xxxx < 0.25) {
                  this.r = true;
               }
            }

            if (this.r) {
               this.f = this.e;
               if (this.b.m != null) {
                  float ☃xxxxxxxx = this.b.y;
                  float ☃xxxxxxxxx = this.b.z;
                  this.b.m.al();
                  double ☃xxxxxxxxxx = this.b.s;
                  double ☃xxxxxxxxxxx = this.b.t;
                  double ☃xxxxxxxxxxxx = this.b.u;
                  if (☃.h()) {
                     ☃xxxxxxxx = ☃.d();
                     ☃xxxxxxxxx = ☃.e();
                  }

                  this.b.C = ☃.f();
                  this.b.l();
                  this.b.a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx);
                  if (this.b.m != null) {
                     this.b.m.al();
                  }

                  this.d.ap().d(this.b);
                  if (this.b.m != null) {
                     if (☃xxxx > 4.0) {
                        pk ☃xxxxxxxxxxxxx = this.b.m;
                        this.b.a.a(new hz(☃xxxxxxxxxxxxx));
                        this.a(this.b.s, this.b.t, this.b.u, this.b.y, this.b.z);
                     }

                     this.b.m.ai = true;
                  }

                  if (this.r) {
                     this.o = this.b.s;
                     this.p = this.b.t;
                     this.q = this.b.u;
                  }

                  ☃.g(this.b);
                  return;
               }

               if (this.b.bJ()) {
                  this.b.l();
                  this.b.a(this.o, this.p, this.q, this.b.y, this.b.z);
                  ☃.g(this.b);
                  return;
               }

               double ☃xxxxxxxxxxxxx = this.b.t;
               this.o = this.b.s;
               this.p = this.b.t;
               this.q = this.b.u;
               double ☃xxxxxxxxxxxxxx = this.b.s;
               double ☃xxxxxxxxxxxxxxx = this.b.t;
               double ☃xxxxxxxxxxxxxxxx = this.b.u;
               float ☃xxxxxxxxxxxxxxxxx = this.b.y;
               float ☃xxxxxxxxxxxxxxxxxx = this.b.z;
               if (☃.g() && ☃.b() == -999.0) {
                  ☃.a(false);
               }

               if (☃.g()) {
                  ☃xxxxxxxxxxxxxx = ☃.a();
                  ☃xxxxxxxxxxxxxxx = ☃.b();
                  ☃xxxxxxxxxxxxxxxx = ☃.c();
                  if (Math.abs(☃.a()) > 3.0E7 || Math.abs(☃.c()) > 3.0E7) {
                     this.c("Illegal position");
                     return;
                  }
               }

               if (☃.h()) {
                  ☃xxxxxxxxxxxxxxxxx = ☃.d();
                  ☃xxxxxxxxxxxxxxxxxx = ☃.e();
               }

               this.b.l();
               this.b.a(this.o, this.p, this.q, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx);
               if (!this.r) {
                  return;
               }

               double ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx - this.b.s;
               double ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx - this.b.t;
               double ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx - this.b.u;
               double ☃xxxxxxxxxxxxxxxxxxxxxx = this.b.v * this.b.v + this.b.w * this.b.w + this.b.x * this.b.x;
               double ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx
                  + ☃xxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxx
                  + ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxx;
               if (☃xxxxxxxxxxxxxxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxx > 100.0 && (!this.d.T() || !this.d.S().equals(this.b.e_()))) {
                  c.warn(
                     this.b.e_()
                        + " moved too quickly! "
                        + ☃xxxxxxxxxxxxxxxxxxx
                        + ","
                        + ☃xxxxxxxxxxxxxxxxxxxx
                        + ","
                        + ☃xxxxxxxxxxxxxxxxxxxxx
                        + " ("
                        + ☃xxxxxxxxxxxxxxxxxxx
                        + ", "
                        + ☃xxxxxxxxxxxxxxxxxxxx
                        + ", "
                        + ☃xxxxxxxxxxxxxxxxxxxxx
                        + ")"
                  );
                  this.a(this.o, this.p, this.q, this.b.y, this.b.z);
                  return;
               }

               float ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0.0625F;
               boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(this.b, this.b.aR().d(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx))
                  .isEmpty();
               if (this.b.C && !☃.f() && ☃xxxxxxxxxxxxxxxxxxxx > 0.0) {
                  this.b.bF();
               }

               this.b.d(☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx);
               this.b.C = ☃.f();
               ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxx - this.b.s;
               ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx - this.b.t;
               if (☃xxxxxxxxxxxxxxxxxxxx > -0.5 || ☃xxxxxxxxxxxxxxxxxxxx < 0.5) {
                  ☃xxxxxxxxxxxxxxxxxxxx = 0.0;
               }

               ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx - this.b.u;
               ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxx
                  + ☃xxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxx
                  + ☃xxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxxxxxx;
               boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = false;
               if (☃xxxxxxxxxxxxxxxxxxxxxxx > 0.0625 && !this.b.bJ() && !this.b.c.d()) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                  c.warn(this.b.e_() + " moved wrongly!");
               }

               this.b.a(☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx);
               this.b.k(this.b.s - ☃x, this.b.t - ☃xx, this.b.u - ☃xxx);
               if (!this.b.T) {
                  boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃.a(
                        this.b, this.b.aR().d(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .isEmpty();
                  if (☃xxxxxxxxxxxxxxxxxxxxxxxxx && (☃xxxxxxxxxxxxxxxxxxxxxxxxxx || !☃xxxxxxxxxxxxxxxxxxxxxxxxxxx) && !this.b.bJ()) {
                     this.a(this.o, this.p, this.q, ☃xxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxx);
                     return;
                  }
               }

               aug ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b
                  .aR()
                  .b(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(0.0, -0.55, 0.0);
               if (this.d.ak() || this.b.bA.c || ☃.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxx)) {
                  this.g = 0;
               } else if (☃xxxxxxxxxxxxxxxxxxxx >= -0.03125) {
                  this.g++;
                  if (this.g > 80) {
                     c.warn(this.b.e_() + " was kicked for floating too long!");
                     this.c("Flying is not enabled on this server");
                     return;
                  }
               }

               this.b.C = ☃.f();
               this.d.ap().d(this.b);
               this.b.a(this.b.t - ☃xxxxxxxxxxxxx, ☃.f());
            } else if (this.e - this.f > 20) {
               this.a(this.o, this.p, this.q, this.b.y, this.b.z);
            }
         }
      }
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.a(☃, ☃, ☃, ☃, ☃, Collections.emptySet());
   }

   public void a(double var1, double var3, double var5, float var7, float var8, Set<fi.a> var9) {
      this.r = false;
      this.o = ☃;
      this.p = ☃;
      this.q = ☃;
      if (☃.contains(fi.a.a)) {
         this.o = this.o + this.b.s;
      }

      if (☃.contains(fi.a.b)) {
         this.p = this.p + this.b.t;
      }

      if (☃.contains(fi.a.c)) {
         this.q = this.q + this.b.u;
      }

      float ☃ = ☃;
      float ☃x = ☃;
      if (☃.contains(fi.a.d)) {
         ☃ = ☃ + this.b.y;
      }

      if (☃.contains(fi.a.e)) {
         ☃x = ☃ + this.b.z;
      }

      this.b.a(this.o, this.p, this.q, ☃, ☃x);
      this.b.a.a(new fi(☃, ☃, ☃, ☃, ☃, ☃));
   }

   @Override
   public void a(ir var1) {
      fh.a(☃, this, this.b.u());
      le ☃ = this.d.a(this.b.am);
      cj ☃x = ☃.a();
      this.b.z();
      switch (☃.c()) {
         case e:
            if (!this.b.v()) {
               this.b.a(false);
            }

            return;
         case d:
            if (!this.b.v()) {
               this.b.a(true);
            }

            return;
         case f:
            this.b.bU();
            return;
         case a:
         case b:
         case c:
            double ☃xx = this.b.s - (☃x.n() + 0.5);
            double ☃xxx = this.b.t - (☃x.o() + 0.5) + 1.5;
            double ☃xxxx = this.b.u - (☃x.p() + 0.5);
            double ☃xxxxx = ☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx;
            if (☃xxxxx > 36.0) {
               return;
            } else if (☃x.o() >= this.d.an()) {
               return;
            } else {
               if (☃.c() == ir.a.a) {
                  if (!this.d.a(☃, ☃x, this.b) && ☃.af().a(☃x)) {
                     this.b.c.a(☃x, ☃.b());
                  } else {
                     this.b.a.a(new fv(☃, ☃x));
                  }
               } else {
                  if (☃.c() == ir.a.c) {
                     this.b.c.a(☃x);
                  } else if (☃.c() == ir.a.b) {
                     this.b.c.e();
                  }

                  if (☃.p(☃x).c().t() != arm.a) {
                     this.b.a.a(new fv(☃, ☃x));
                  }
               }

               return;
            }
         default:
            throw new IllegalArgumentException("Invalid player action");
      }
   }

   @Override
   public void a(ja var1) {
      fh.a(☃, this, this.b.u());
      le ☃ = this.d.a(this.b.am);
      zx ☃x = this.b.bi.h();
      boolean ☃xx = false;
      cj ☃xxx = ☃.a();
      cq ☃xxxx = cq.a(☃.b());
      this.b.z();
      if (☃.b() == 255) {
         if (☃x == null) {
            return;
         }

         this.b.c.a(this.b, ☃, ☃x);
      } else if (☃xxx.o() < this.d.an() - 1 || ☃xxxx != cq.b && ☃xxx.o() < this.d.an()) {
         if (this.r && this.b.e(☃xxx.n() + 0.5, ☃xxx.o() + 0.5, ☃xxx.p() + 0.5) < 64.0 && !this.d.a(☃, ☃xxx, this.b) && ☃.af().a(☃xxx)) {
            this.b.c.a(this.b, ☃, ☃x, ☃xxx, ☃xxxx, ☃.d(), ☃.e(), ☃.f());
         }

         ☃xx = true;
      } else {
         fb ☃xxxxx = new fb("build.tooHigh", this.d.an());
         ☃xxxxx.b().a(a.m);
         this.b.a.a(new fy(☃xxxxx));
         ☃xx = true;
      }

      if (☃xx) {
         this.b.a.a(new fv(☃, ☃xxx));
         this.b.a.a(new fv(☃, ☃xxx.a(☃xxxx)));
      }

      ☃x = this.b.bi.h();
      if (☃x != null && ☃x.b == 0) {
         this.b.bi.a[this.b.bi.c] = null;
         ☃x = null;
      }

      if (☃x == null || ☃x.l() == 0) {
         this.b.g = true;
         this.b.bi.a[this.b.bi.c] = zx.b(this.b.bi.a[this.b.bi.c]);
         yg ☃xxxxx = this.b.bk.a(this.b.bi, this.b.bi.c);
         this.b.bk.b();
         this.b.g = false;
         if (!zx.b(this.b.bi.h(), ☃.c())) {
            this.a(new gf(this.b.bk.d, ☃xxxxx.e, this.b.bi.h()));
         }
      }
   }

   @Override
   public void a(iz var1) {
      fh.a(☃, this, this.b.u());
      if (this.b.v()) {
         pk ☃ = null;

         for (le ☃x : this.d.d) {
            if (☃x != null) {
               ☃ = ☃.a(☃x);
               if (☃ != null) {
                  break;
               }
            }
         }

         if (☃ != null) {
            this.b.e(this.b);
            this.b.a(null);
            if (☃.o != this.b.o) {
               le ☃xx = this.b.u();
               le ☃xxx = (le)☃.o;
               this.b.am = ☃.am;
               this.a(new he(this.b.am, ☃xx.aa(), ☃xx.P().u(), this.b.c.b()));
               ☃xx.f(this.b);
               this.b.I = false;
               this.b.b(☃.s, ☃.t, ☃.u, ☃.y, ☃.z);
               if (this.b.ai()) {
                  ☃xx.a(this.b, false);
                  ☃xxx.d(this.b);
                  ☃xxx.a(this.b, false);
               }

               this.b.a(☃xxx);
               this.d.ap().a(this.b, ☃xx);
               this.b.a(☃.s, ☃.t, ☃.u);
               this.b.c.a(☃xxx);
               this.d.ap().b(this.b, ☃xxx);
               this.d.ap().f(this.b);
            } else {
               this.b.a(☃.s, ☃.t, ☃.u);
            }
         }
      }
   }

   @Override
   public void a(iu var1) {
   }

   @Override
   public void a(eu var1) {
      c.info(this.b.e_() + " lost connection: " + ☃);
      this.d.aH();
      fb ☃ = new fb("multiplayer.player.left", this.b.f_());
      ☃.b().a(a.o);
      this.d.ap().a(☃);
      this.b.q();
      this.d.ap().e(this.b);
      if (this.d.T() && this.b.e_().equals(this.d.S())) {
         c.info("Stopping singleplayer server as player logged out");
         this.d.w();
      }
   }

   public void a(final ff var1) {
      if (☃ instanceof fy) {
         fy ☃ = (fy)☃;
         wn.b ☃x = this.b.y();
         if (☃x == wn.b.c) {
            return;
         }

         if (☃x == wn.b.b && !☃.b()) {
            return;
         }
      }

      try {
         this.a.a(☃);
      } catch (Throwable var5) {
         b ☃xx = b.a(var5, "Sending packet");
         c ☃xxx = ☃xx.a("Packet being sent");
         ☃xxx.a("Packet class", new Callable<String>() {
            public String a() throws Exception {
               return ☃.getClass().getCanonicalName();
            }
         });
         throw new e(☃xx);
      }
   }

   @Override
   public void a(iv var1) {
      fh.a(☃, this, this.b.u());
      if (☃.a() >= 0 && ☃.a() < wm.i()) {
         this.b.bi.c = ☃.a();
         this.b.z();
      } else {
         c.warn(this.b.e_() + " tried to set an invalid carried item");
      }
   }

   @Override
   public void a(ie var1) {
      fh.a(☃, this, this.b.u());
      if (this.b.y() == wn.b.c) {
         fb ☃ = new fb("chat.cannotSend");
         ☃.b().a(a.m);
         this.a(new fy(☃));
      } else {
         this.b.z();
         String ☃ = ☃.a();
         ☃ = StringUtils.normalizeSpace(☃);

         for (int ☃x = 0; ☃x < ☃.length(); ☃x++) {
            if (!f.a(☃.charAt(☃x))) {
               this.c("Illegal characters in chat");
               return;
            }
         }

         if (☃.startsWith("/")) {
            this.d(☃);
         } else {
            eu ☃xx = new fb("chat.type.text", this.b.f_(), ☃);
            this.d.ap().a(☃xx, false);
         }

         this.l += 20;
         if (this.l > 200 && !this.d.ap().h(this.b.cd())) {
            this.c("disconnect.spam");
         }
      }
   }

   private void d(String var1) {
      this.d.P().a(this.b, ☃);
   }

   @Override
   public void a(iy var1) {
      fh.a(☃, this, this.b.u());
      this.b.z();
      this.b.bw();
   }

   @Override
   public void a(is var1) {
      fh.a(☃, this, this.b.u());
      this.b.z();
      switch (☃.b()) {
         case a:
            this.b.c(true);
            break;
         case b:
            this.b.c(false);
            break;
         case d:
            this.b.d(true);
            break;
         case e:
            this.b.d(false);
            break;
         case c:
            this.b.a(false, true, true);
            this.r = false;
            break;
         case f:
            if (this.b.m instanceof tp) {
               ((tp)this.b.m).v(☃.c());
            }
            break;
         case g:
            if (this.b.m instanceof tp) {
               ((tp)this.b.m).g(this.b);
            }
            break;
         default:
            throw new IllegalArgumentException("Invalid client command!");
      }
   }

   @Override
   public void a(in var1) {
      fh.a(☃, this, this.b.u());
      le ☃ = this.d.a(this.b.am);
      pk ☃x = ☃.a(☃);
      this.b.z();
      if (☃x != null) {
         boolean ☃xx = this.b.t(☃x);
         double ☃xxx = 36.0;
         if (!☃xx) {
            ☃xxx = 9.0;
         }

         if (this.b.h(☃x) < ☃xxx) {
            if (☃.a() == in.a.a) {
               this.b.u(☃x);
            } else if (☃.a() == in.a.c) {
               ☃x.a(this.b, ☃.b());
            } else if (☃.a() == in.a.b) {
               if (☃x instanceof uz || ☃x instanceof pp || ☃x instanceof wq || ☃x == this.b) {
                  this.c("Attempting to attack an invalid entity");
                  this.d.f("Player " + this.b.e_() + " tried to attack an invalid entity");
                  return;
               }

               this.b.f(☃x);
            }
         }
      }
   }

   @Override
   public void a(ig var1) {
      fh.a(☃, this, this.b.u());
      this.b.z();
      ig.a ☃ = ☃.a();
      switch (☃) {
         case a:
            if (this.b.i) {
               this.b = this.d.ap().a(this.b, 0, true);
            } else if (this.b.u().P().t()) {
               if (this.d.T() && this.b.e_().equals(this.d.S())) {
                  this.b.a.c("You have died. Game over, man, it's game over!");
                  this.d.aa();
               } else {
                  md ☃x = new md(this.b.cd(), null, "(You just lost the game)", null, "Death in Hardcore");
                  this.d.ap().h().a(☃x);
                  this.b.a.c("You have died. Game over, man, it's game over!");
               }
            } else {
               if (this.b.bn() > 0.0F) {
                  return;
               }

               this.b = this.d.ap().a(this.b, 0, false);
            }
            break;
         case b:
            this.b.A().a(this.b);
            break;
         case c:
            this.b.b(mr.f);
      }
   }

   @Override
   public void a(il var1) {
      fh.a(☃, this, this.b.u());
      this.b.p();
   }

   @Override
   public void a(ik var1) {
      fh.a(☃, this, this.b.u());
      this.b.z();
      if (this.b.bk.d == ☃.a() && this.b.bk.c(this.b)) {
         if (this.b.v()) {
            List<zx> ☃ = Lists.newArrayList();

            for (int ☃x = 0; ☃x < this.b.bk.c.size(); ☃x++) {
               ☃.add(this.b.bk.c.get(☃x).d());
            }

            this.b.a(this.b.bk, ☃);
         } else {
            zx ☃ = this.b.bk.a(☃.b(), ☃.c(), ☃.f(), this.b);
            if (zx.b(☃.e(), ☃)) {
               this.b.a.a(new ga(☃.a(), ☃.d(), true));
               this.b.g = true;
               this.b.bk.b();
               this.b.o();
               this.b.g = false;
            } else {
               this.n.a(this.b.bk.d, ☃.d());
               this.b.a.a(new ga(☃.a(), ☃.d(), false));
               this.b.bk.a(this.b, false);
               List<zx> ☃x = Lists.newArrayList();

               for (int ☃xx = 0; ☃xx < this.b.bk.c.size(); ☃xx++) {
                  ☃x.add(this.b.bk.c.get(☃xx).d());
               }

               this.b.a(this.b.bk, ☃x);
            }
         }
      }
   }

   @Override
   public void a(ij var1) {
      fh.a(☃, this, this.b.u());
      this.b.z();
      if (this.b.bk.d == ☃.a() && this.b.bk.c(this.b) && !this.b.v()) {
         this.b.bk.a(this.b, ☃.b());
         this.b.bk.b();
      }
   }

   @Override
   public void a(iw var1) {
      fh.a(☃, this, this.b.u());
      if (this.b.c.d()) {
         boolean ☃ = ☃.a() < 0;
         zx ☃x = ☃.b();
         if (☃x != null && ☃x.n() && ☃x.o().b("BlockEntityTag", 10)) {
            dn ☃xx = ☃x.o().m("BlockEntityTag");
            if (☃xx.c("x") && ☃xx.c("y") && ☃xx.c("z")) {
               cj ☃xxx = new cj(☃xx.f("x"), ☃xx.f("y"), ☃xx.f("z"));
               akw ☃xxxx = this.b.o.s(☃xxx);
               if (☃xxxx != null) {
                  dn ☃xxxxx = new dn();
                  ☃xxxx.b(☃xxxxx);
                  ☃xxxxx.o("x");
                  ☃xxxxx.o("y");
                  ☃xxxxx.o("z");
                  ☃x.a("BlockEntityTag", ☃xxxxx);
               }
            }
         }

         boolean ☃xx = ☃.a() >= 1 && ☃.a() < 36 + wm.i();
         boolean ☃xxx = ☃x == null || ☃x.b() != null;
         boolean ☃xxxx = ☃x == null || ☃x.i() >= 0 && ☃x.b <= 64 && ☃x.b > 0;
         if (☃xx && ☃xxx && ☃xxxx) {
            if (☃x == null) {
               this.b.bj.a(☃.a(), null);
            } else {
               this.b.bj.a(☃.a(), ☃x);
            }

            this.b.bj.a(this.b, true);
         } else if (☃ && ☃xxx && ☃xxxx && this.m < 200) {
            this.m += 20;
            uz ☃xxxxx = this.b.a(☃x, true);
            if (☃xxxxx != null) {
               ☃xxxxx.j();
            }
         }
      }
   }

   @Override
   public void a(ii var1) {
      fh.a(☃, this, this.b.u());
      Short ☃ = this.n.a(this.b.bk.d);
      if (☃ != null && ☃.b() == ☃ && this.b.bk.d == ☃.a() && !this.b.bk.c(this.b) && !this.b.v()) {
         this.b.bk.a(this.b, true);
      }
   }

   @Override
   public void a(ix var1) {
      fh.a(☃, this, this.b.u());
      this.b.z();
      le ☃ = this.d.a(this.b.am);
      cj ☃x = ☃.a();
      if (☃.e(☃x)) {
         akw ☃xx = ☃.s(☃x);
         if (!(☃xx instanceof aln)) {
            return;
         }

         aln ☃xxx = (aln)☃xx;
         if (!☃xxx.b() || ☃xxx.c() != this.b) {
            this.d.f("Player " + this.b.e_() + " just tried to change non-editable sign");
            return;
         }

         eu[] ☃xxxx = ☃.b();

         for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.length; ☃xxxxx++) {
            ☃xxx.a[☃xxxxx] = new fa(a.a(☃xxxx[☃xxxxx].c()));
         }

         ☃xxx.p_();
         ☃.h(☃x);
      }
   }

   @Override
   public void a(io var1) {
      if (☃.a() == this.i) {
         int ☃ = (int)(this.d() - this.j);
         this.b.h = (this.b.h * 3 + ☃) / 4;
      }
   }

   private long d() {
      return System.nanoTime() / 1000000L;
   }

   @Override
   public void a(iq var1) {
      fh.a(☃, this, this.b.u());
      this.b.bA.b = ☃.b() && this.b.bA.c;
   }

   @Override
   public void a(id var1) {
      fh.a(☃, this, this.b.u());
      List<String> ☃ = Lists.newArrayList();

      for (String ☃x : this.d.a(this.b, ☃.a(), ☃.b())) {
         ☃.add(☃x);
      }

      this.b.a.a(new fx(☃.toArray(new String[☃.size()])));
   }

   @Override
   public void a(ih var1) {
      fh.a(☃, this, this.b.u());
      this.b.a(☃);
   }

   @Override
   public void a(im var1) {
      fh.a(☃, this, this.b.u());
      if ("MC|BEdit".equals(☃.a())) {
         em ☃ = new em(Unpooled.wrappedBuffer(☃.b()));

         try {
            zx ☃x = ☃.i();
            if (☃x == null) {
               return;
            }

            if (!abc.b(☃x.o())) {
               throw new IOException("Invalid book tag!");
            }

            zx ☃xx = this.b.bi.h();
            if (☃xx != null) {
               if (☃x.b() == zy.bM && ☃x.b() == ☃xx.b()) {
                  ☃xx.a("pages", ☃x.o().c("pages", 8));
               }

               return;
            }
         } catch (Exception var36) {
            c.error("Couldn't handle book info", var36);
            return;
         } finally {
            ☃.release();
         }

         return;
      } else if ("MC|BSign".equals(☃.a())) {
         em ☃ = new em(Unpooled.wrappedBuffer(☃.b()));

         try {
            zx ☃xx = ☃.i();
            if (☃xx == null) {
               return;
            }

            if (!abd.b(☃xx.o())) {
               throw new IOException("Invalid book tag!");
            }

            zx ☃xxx = this.b.bi.h();
            if (☃xxx != null) {
               if (☃xx.b() == zy.bN && ☃xxx.b() == zy.bM) {
                  ☃xxx.a("author", new ea(this.b.e_()));
                  ☃xxx.a("title", new ea(☃xx.o().j("title")));
                  ☃xxx.a("pages", ☃xx.o().c("pages", 8));
                  ☃xxx.a(zy.bN);
               }

               return;
            }
         } catch (Exception var38) {
            c.error("Couldn't sign book", var38);
            return;
         } finally {
            ☃.release();
         }

         return;
      } else if ("MC|TrSel".equals(☃.a())) {
         try {
            int ☃ = ☃.b().readInt();
            xi ☃xxx = this.b.bk;
            if (☃xxx instanceof yb) {
               ((yb)☃xxx).d(☃);
            }
         } catch (Exception var35) {
            c.error("Couldn't select trade", var35);
         }
      } else if ("MC|AdvCdm".equals(☃.a())) {
         if (!this.d.al()) {
            this.b.a(new fb("advMode.notEnabled"));
         } else if (this.b.a(2, "") && this.b.bA.d) {
            em ☃ = ☃.b();

            try {
               int ☃xxx = ☃.readByte();
               adc ☃xxxx = null;
               if (☃xxx == 0) {
                  akw ☃xxxxx = this.b.o.s(new cj(☃.readInt(), ☃.readInt(), ☃.readInt()));
                  if (☃xxxxx instanceof akz) {
                     ☃xxxx = ((akz)☃xxxxx).b();
                  }
               } else if (☃xxx == 1) {
                  pk ☃xxxxx = this.b.o.a(☃.readInt());
                  if (☃xxxxx instanceof vc) {
                     ☃xxxx = ((vc)☃xxxxx).j();
                  }
               }

               String ☃xxxxx = ☃.c(☃.readableBytes());
               boolean ☃xxxxxx = ☃.readBoolean();
               if (☃xxxx != null) {
                  ☃xxxx.a(☃xxxxx);
                  ☃xxxx.a(☃xxxxxx);
                  if (!☃xxxxxx) {
                     ☃xxxx.b(null);
                  }

                  ☃xxxx.h();
                  this.b.a(new fb("advMode.setCommand.success", ☃xxxxx));
               }
            } catch (Exception var33) {
               c.error("Couldn't set command block", var33);
            } finally {
               ☃.release();
            }
         } else {
            this.b.a(new fb("advMode.notAllowed"));
         }
      } else if ("MC|Beacon".equals(☃.a())) {
         if (this.b.bk instanceof xl) {
            try {
               em ☃ = ☃.b();
               int ☃xxxxx = ☃.readInt();
               int ☃xxxxxx = ☃.readInt();
               xl ☃xxxxxxx = (xl)this.b.bk;
               yg ☃xxxxxxxx = ☃xxxxxxx.a(0);
               if (☃xxxxxxxx.e()) {
                  ☃xxxxxxxx.a(1);
                  og ☃xxxxxxxxx = ☃xxxxxxx.e();
                  ☃xxxxxxxxx.b(1, ☃xxxxx);
                  ☃xxxxxxxxx.b(2, ☃xxxxxx);
                  ☃xxxxxxxxx.p_();
               }
            } catch (Exception var32) {
               c.error("Couldn't set beacon", var32);
            }
         }
      } else if ("MC|ItemName".equals(☃.a()) && this.b.bk instanceof xk) {
         xk ☃ = (xk)this.b.bk;
         if (☃.b() != null && ☃.b().readableBytes() >= 1) {
            String ☃xxxxx = f.a(☃.b().c(32767));
            if (☃xxxxx.length() <= 30) {
               ☃.a(☃xxxxx);
            }
         } else {
            ☃.a("");
         }
      }
   }
}
