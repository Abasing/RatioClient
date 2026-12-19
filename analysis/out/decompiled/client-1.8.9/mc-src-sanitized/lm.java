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
      this.d = snowman;
      this.a = snowman;
      snowman.a(this);
      this.b = snowman;
      snowman.a = this;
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
      final fa snowman = new fa(snowman);
      this.a.a(new gh(snowman), new GenericFutureListener<Future<? super Void>>() {
         public void operationComplete(Future<? super Void> var1) throws Exception {
            lm.this.a.a(snowman);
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
      fh.a(snowman, this, this.b.u());
      this.b.a(snowman.a(), snowman.b(), snowman.c(), snowman.d());
   }

   private boolean b(ip var1) {
      return !Doubles.isFinite(snowman.a()) || !Doubles.isFinite(snowman.b()) || !Doubles.isFinite(snowman.c()) || !Floats.isFinite(snowman.e()) || !Floats.isFinite(snowman.d());
   }

   @Override
   public void a(ip var1) {
      fh.a(snowman, this, this.b.u());
      if (this.b(snowman)) {
         this.c("Invalid move packet received");
      } else {
         le snowman = this.d.a(this.b.am);
         this.h = true;
         if (!this.b.i) {
            double snowmanx = this.b.s;
            double snowmanxx = this.b.t;
            double snowmanxxx = this.b.u;
            double snowmanxxxx = 0.0;
            double snowmanxxxxx = snowman.a() - this.o;
            double snowmanxxxxxx = snowman.b() - this.p;
            double snowmanxxxxxxx = snowman.c() - this.q;
            if (snowman.g()) {
               snowmanxxxx = snowmanxxxxx * snowmanxxxxx + snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxx * snowmanxxxxxxx;
               if (!this.r && snowmanxxxx < 0.25) {
                  this.r = true;
               }
            }

            if (this.r) {
               this.f = this.e;
               if (this.b.m != null) {
                  float snowmanxxxxxxxx = this.b.y;
                  float snowmanxxxxxxxxx = this.b.z;
                  this.b.m.al();
                  double snowmanxxxxxxxxxx = this.b.s;
                  double snowmanxxxxxxxxxxx = this.b.t;
                  double snowmanxxxxxxxxxxxx = this.b.u;
                  if (snowman.h()) {
                     snowmanxxxxxxxx = snowman.d();
                     snowmanxxxxxxxxx = snowman.e();
                  }

                  this.b.C = snowman.f();
                  this.b.l();
                  this.b.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx);
                  if (this.b.m != null) {
                     this.b.m.al();
                  }

                  this.d.ap().d(this.b);
                  if (this.b.m != null) {
                     if (snowmanxxxx > 4.0) {
                        pk snowmanxxxxxxxxxxxxx = this.b.m;
                        this.b.a.a(new hz(snowmanxxxxxxxxxxxxx));
                        this.a(this.b.s, this.b.t, this.b.u, this.b.y, this.b.z);
                     }

                     this.b.m.ai = true;
                  }

                  if (this.r) {
                     this.o = this.b.s;
                     this.p = this.b.t;
                     this.q = this.b.u;
                  }

                  snowman.g(this.b);
                  return;
               }

               if (this.b.bJ()) {
                  this.b.l();
                  this.b.a(this.o, this.p, this.q, this.b.y, this.b.z);
                  snowman.g(this.b);
                  return;
               }

               double snowmanxxxxxxxxxxxxx = this.b.t;
               this.o = this.b.s;
               this.p = this.b.t;
               this.q = this.b.u;
               double snowmanxxxxxxxxxxxxxx = this.b.s;
               double snowmanxxxxxxxxxxxxxxx = this.b.t;
               double snowmanxxxxxxxxxxxxxxxx = this.b.u;
               float snowmanxxxxxxxxxxxxxxxxx = this.b.y;
               float snowmanxxxxxxxxxxxxxxxxxx = this.b.z;
               if (snowman.g() && snowman.b() == -999.0) {
                  snowman.a(false);
               }

               if (snowman.g()) {
                  snowmanxxxxxxxxxxxxxx = snowman.a();
                  snowmanxxxxxxxxxxxxxxx = snowman.b();
                  snowmanxxxxxxxxxxxxxxxx = snowman.c();
                  if (Math.abs(snowman.a()) > 3.0E7 || Math.abs(snowman.c()) > 3.0E7) {
                     this.c("Illegal position");
                     return;
                  }
               }

               if (snowman.h()) {
                  snowmanxxxxxxxxxxxxxxxxx = snowman.d();
                  snowmanxxxxxxxxxxxxxxxxxx = snowman.e();
               }

               this.b.l();
               this.b.a(this.o, this.p, this.q, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx);
               if (!this.r) {
                  return;
               }

               double snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx - this.b.s;
               double snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx - this.b.t;
               double snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx - this.b.u;
               double snowmanxxxxxxxxxxxxxxxxxxxxxx = this.b.v * this.b.v + this.b.w * this.b.w + this.b.x * this.b.x;
               double snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx
                  + snowmanxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxx
                  + snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxx;
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxx > 100.0 && (!this.d.T() || !this.d.S().equals(this.b.e_()))) {
                  c.warn(
                     this.b.e_()
                        + " moved too quickly! "
                        + snowmanxxxxxxxxxxxxxxxxxxx
                        + ","
                        + snowmanxxxxxxxxxxxxxxxxxxxx
                        + ","
                        + snowmanxxxxxxxxxxxxxxxxxxxxx
                        + " ("
                        + snowmanxxxxxxxxxxxxxxxxxxx
                        + ", "
                        + snowmanxxxxxxxxxxxxxxxxxxxx
                        + ", "
                        + snowmanxxxxxxxxxxxxxxxxxxxxx
                        + ")"
                  );
                  this.a(this.o, this.p, this.q, this.b.y, this.b.z);
                  return;
               }

               float snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0.0625F;
               boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.a(this.b, this.b.aR().d(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx))
                  .isEmpty();
               if (this.b.C && !snowman.f() && snowmanxxxxxxxxxxxxxxxxxxxx > 0.0) {
                  this.b.bF();
               }

               this.b.d(snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx);
               this.b.C = snowman.f();
               snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxx - this.b.s;
               snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx - this.b.t;
               if (snowmanxxxxxxxxxxxxxxxxxxxx > -0.5 || snowmanxxxxxxxxxxxxxxxxxxxx < 0.5) {
                  snowmanxxxxxxxxxxxxxxxxxxxx = 0.0;
               }

               snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx - this.b.u;
               snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxx
                  + snowmanxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxx
                  + snowmanxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxxxxxx;
               boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = false;
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxx > 0.0625 && !this.b.bJ() && !this.b.c.d()) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = true;
                  c.warn(this.b.e_() + " moved wrongly!");
               }

               this.b.a(snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx);
               this.b.k(this.b.s - snowmanx, this.b.t - snowmanxx, this.b.u - snowmanxxx);
               if (!this.b.T) {
                  boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman.a(
                        this.b, this.b.aR().d(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx)
                     )
                     .isEmpty();
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx && (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx || !snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx) && !this.b.bJ()) {
                     this.a(this.o, this.p, this.q, snowmanxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx);
                     return;
                  }
               }

               aug snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.b
                  .aR()
                  .b(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxx)
                  .a(0.0, -0.55, 0.0);
               if (this.d.ak() || this.b.bA.c || snowman.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx)) {
                  this.g = 0;
               } else if (snowmanxxxxxxxxxxxxxxxxxxxx >= -0.03125) {
                  this.g++;
                  if (this.g > 80) {
                     c.warn(this.b.e_() + " was kicked for floating too long!");
                     this.c("Flying is not enabled on this server");
                     return;
                  }
               }

               this.b.C = snowman.f();
               this.d.ap().d(this.b);
               this.b.a(this.b.t - snowmanxxxxxxxxxxxxx, snowman.f());
            } else if (this.e - this.f > 20) {
               this.a(this.o, this.p, this.q, this.b.y, this.b.z);
            }
         }
      }
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.a(snowman, snowman, snowman, snowman, snowman, Collections.emptySet());
   }

   public void a(double var1, double var3, double var5, float var7, float var8, Set<fi.a> var9) {
      this.r = false;
      this.o = snowman;
      this.p = snowman;
      this.q = snowman;
      if (snowman.contains(fi.a.a)) {
         this.o = this.o + this.b.s;
      }

      if (snowman.contains(fi.a.b)) {
         this.p = this.p + this.b.t;
      }

      if (snowman.contains(fi.a.c)) {
         this.q = this.q + this.b.u;
      }

      float snowman = snowman;
      float snowmanx = snowman;
      if (snowman.contains(fi.a.d)) {
         snowman = snowman + this.b.y;
      }

      if (snowman.contains(fi.a.e)) {
         snowmanx = snowman + this.b.z;
      }

      this.b.a(this.o, this.p, this.q, snowman, snowmanx);
      this.b.a.a(new fi(snowman, snowman, snowman, snowman, snowman, snowman));
   }

   @Override
   public void a(ir var1) {
      fh.a(snowman, this, this.b.u());
      le snowman = this.d.a(this.b.am);
      cj snowmanx = snowman.a();
      this.b.z();
      switch (snowman.c()) {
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
            double snowmanxx = this.b.s - (snowmanx.n() + 0.5);
            double snowmanxxx = this.b.t - (snowmanx.o() + 0.5) + 1.5;
            double snowmanxxxx = this.b.u - (snowmanx.p() + 0.5);
            double snowmanxxxxx = snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx;
            if (snowmanxxxxx > 36.0) {
               return;
            } else if (snowmanx.o() >= this.d.an()) {
               return;
            } else {
               if (snowman.c() == ir.a.a) {
                  if (!this.d.a(snowman, snowmanx, this.b) && snowman.af().a(snowmanx)) {
                     this.b.c.a(snowmanx, snowman.b());
                  } else {
                     this.b.a.a(new fv(snowman, snowmanx));
                  }
               } else {
                  if (snowman.c() == ir.a.c) {
                     this.b.c.a(snowmanx);
                  } else if (snowman.c() == ir.a.b) {
                     this.b.c.e();
                  }

                  if (snowman.p(snowmanx).c().t() != arm.a) {
                     this.b.a.a(new fv(snowman, snowmanx));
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
      fh.a(snowman, this, this.b.u());
      le snowman = this.d.a(this.b.am);
      zx snowmanx = this.b.bi.h();
      boolean snowmanxx = false;
      cj snowmanxxx = snowman.a();
      cq snowmanxxxx = cq.a(snowman.b());
      this.b.z();
      if (snowman.b() == 255) {
         if (snowmanx == null) {
            return;
         }

         this.b.c.a(this.b, snowman, snowmanx);
      } else if (snowmanxxx.o() < this.d.an() - 1 || snowmanxxxx != cq.b && snowmanxxx.o() < this.d.an()) {
         if (this.r && this.b.e(snowmanxxx.n() + 0.5, snowmanxxx.o() + 0.5, snowmanxxx.p() + 0.5) < 64.0 && !this.d.a(snowman, snowmanxxx, this.b) && snowman.af().a(snowmanxxx)) {
            this.b.c.a(this.b, snowman, snowmanx, snowmanxxx, snowmanxxxx, snowman.d(), snowman.e(), snowman.f());
         }

         snowmanxx = true;
      } else {
         fb snowmanxxxxx = new fb("build.tooHigh", this.d.an());
         snowmanxxxxx.b().a(a.m);
         this.b.a.a(new fy(snowmanxxxxx));
         snowmanxx = true;
      }

      if (snowmanxx) {
         this.b.a.a(new fv(snowman, snowmanxxx));
         this.b.a.a(new fv(snowman, snowmanxxx.a(snowmanxxxx)));
      }

      snowmanx = this.b.bi.h();
      if (snowmanx != null && snowmanx.b == 0) {
         this.b.bi.a[this.b.bi.c] = null;
         snowmanx = null;
      }

      if (snowmanx == null || snowmanx.l() == 0) {
         this.b.g = true;
         this.b.bi.a[this.b.bi.c] = zx.b(this.b.bi.a[this.b.bi.c]);
         yg snowmanxxxxx = this.b.bk.a(this.b.bi, this.b.bi.c);
         this.b.bk.b();
         this.b.g = false;
         if (!zx.b(this.b.bi.h(), snowman.c())) {
            this.a(new gf(this.b.bk.d, snowmanxxxxx.e, this.b.bi.h()));
         }
      }
   }

   @Override
   public void a(iz var1) {
      fh.a(snowman, this, this.b.u());
      if (this.b.v()) {
         pk snowman = null;

         for (le snowmanx : this.d.d) {
            if (snowmanx != null) {
               snowman = snowman.a(snowmanx);
               if (snowman != null) {
                  break;
               }
            }
         }

         if (snowman != null) {
            this.b.e(this.b);
            this.b.a(null);
            if (snowman.o != this.b.o) {
               le snowmanxx = this.b.u();
               le snowmanxxx = (le)snowman.o;
               this.b.am = snowman.am;
               this.a(new he(this.b.am, snowmanxx.aa(), snowmanxx.P().u(), this.b.c.b()));
               snowmanxx.f(this.b);
               this.b.I = false;
               this.b.b(snowman.s, snowman.t, snowman.u, snowman.y, snowman.z);
               if (this.b.ai()) {
                  snowmanxx.a(this.b, false);
                  snowmanxxx.d(this.b);
                  snowmanxxx.a(this.b, false);
               }

               this.b.a(snowmanxxx);
               this.d.ap().a(this.b, snowmanxx);
               this.b.a(snowman.s, snowman.t, snowman.u);
               this.b.c.a(snowmanxxx);
               this.d.ap().b(this.b, snowmanxxx);
               this.d.ap().f(this.b);
            } else {
               this.b.a(snowman.s, snowman.t, snowman.u);
            }
         }
      }
   }

   @Override
   public void a(iu var1) {
   }

   @Override
   public void a(eu var1) {
      c.info(this.b.e_() + " lost connection: " + snowman);
      this.d.aH();
      fb snowman = new fb("multiplayer.player.left", this.b.f_());
      snowman.b().a(a.o);
      this.d.ap().a(snowman);
      this.b.q();
      this.d.ap().e(this.b);
      if (this.d.T() && this.b.e_().equals(this.d.S())) {
         c.info("Stopping singleplayer server as player logged out");
         this.d.w();
      }
   }

   public void a(final ff var1) {
      if (snowman instanceof fy) {
         fy snowman = (fy)snowman;
         wn.b snowmanx = this.b.y();
         if (snowmanx == wn.b.c) {
            return;
         }

         if (snowmanx == wn.b.b && !snowman.b()) {
            return;
         }
      }

      try {
         this.a.a(snowman);
      } catch (Throwable var5) {
         b snowmanxx = b.a(var5, "Sending packet");
         c snowmanxxx = snowmanxx.a("Packet being sent");
         snowmanxxx.a("Packet class", new Callable<String>() {
            public String a() throws Exception {
               return snowman.getClass().getCanonicalName();
            }
         });
         throw new e(snowmanxx);
      }
   }

   @Override
   public void a(iv var1) {
      fh.a(snowman, this, this.b.u());
      if (snowman.a() >= 0 && snowman.a() < wm.i()) {
         this.b.bi.c = snowman.a();
         this.b.z();
      } else {
         c.warn(this.b.e_() + " tried to set an invalid carried item");
      }
   }

   @Override
   public void a(ie var1) {
      fh.a(snowman, this, this.b.u());
      if (this.b.y() == wn.b.c) {
         fb snowman = new fb("chat.cannotSend");
         snowman.b().a(a.m);
         this.a(new fy(snowman));
      } else {
         this.b.z();
         String snowman = snowman.a();
         snowman = StringUtils.normalizeSpace(snowman);

         for (int snowmanx = 0; snowmanx < snowman.length(); snowmanx++) {
            if (!f.a(snowman.charAt(snowmanx))) {
               this.c("Illegal characters in chat");
               return;
            }
         }

         if (snowman.startsWith("/")) {
            this.d(snowman);
         } else {
            eu snowmanxx = new fb("chat.type.text", this.b.f_(), snowman);
            this.d.ap().a(snowmanxx, false);
         }

         this.l += 20;
         if (this.l > 200 && !this.d.ap().h(this.b.cd())) {
            this.c("disconnect.spam");
         }
      }
   }

   private void d(String var1) {
      this.d.P().a(this.b, snowman);
   }

   @Override
   public void a(iy var1) {
      fh.a(snowman, this, this.b.u());
      this.b.z();
      this.b.bw();
   }

   @Override
   public void a(is var1) {
      fh.a(snowman, this, this.b.u());
      this.b.z();
      switch (snowman.b()) {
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
               ((tp)this.b.m).v(snowman.c());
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
      fh.a(snowman, this, this.b.u());
      le snowman = this.d.a(this.b.am);
      pk snowmanx = snowman.a(snowman);
      this.b.z();
      if (snowmanx != null) {
         boolean snowmanxx = this.b.t(snowmanx);
         double snowmanxxx = 36.0;
         if (!snowmanxx) {
            snowmanxxx = 9.0;
         }

         if (this.b.h(snowmanx) < snowmanxxx) {
            if (snowman.a() == in.a.a) {
               this.b.u(snowmanx);
            } else if (snowman.a() == in.a.c) {
               snowmanx.a(this.b, snowman.b());
            } else if (snowman.a() == in.a.b) {
               if (snowmanx instanceof uz || snowmanx instanceof pp || snowmanx instanceof wq || snowmanx == this.b) {
                  this.c("Attempting to attack an invalid entity");
                  this.d.f("Player " + this.b.e_() + " tried to attack an invalid entity");
                  return;
               }

               this.b.f(snowmanx);
            }
         }
      }
   }

   @Override
   public void a(ig var1) {
      fh.a(snowman, this, this.b.u());
      this.b.z();
      ig.a snowman = snowman.a();
      switch (snowman) {
         case a:
            if (this.b.i) {
               this.b = this.d.ap().a(this.b, 0, true);
            } else if (this.b.u().P().t()) {
               if (this.d.T() && this.b.e_().equals(this.d.S())) {
                  this.b.a.c("You have died. Game over, man, it's game over!");
                  this.d.aa();
               } else {
                  md snowmanx = new md(this.b.cd(), null, "(You just lost the game)", null, "Death in Hardcore");
                  this.d.ap().h().a(snowmanx);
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
      fh.a(snowman, this, this.b.u());
      this.b.p();
   }

   @Override
   public void a(ik var1) {
      fh.a(snowman, this, this.b.u());
      this.b.z();
      if (this.b.bk.d == snowman.a() && this.b.bk.c(this.b)) {
         if (this.b.v()) {
            List<zx> snowman = Lists.newArrayList();

            for (int snowmanx = 0; snowmanx < this.b.bk.c.size(); snowmanx++) {
               snowman.add(this.b.bk.c.get(snowmanx).d());
            }

            this.b.a(this.b.bk, snowman);
         } else {
            zx snowman = this.b.bk.a(snowman.b(), snowman.c(), snowman.f(), this.b);
            if (zx.b(snowman.e(), snowman)) {
               this.b.a.a(new ga(snowman.a(), snowman.d(), true));
               this.b.g = true;
               this.b.bk.b();
               this.b.o();
               this.b.g = false;
            } else {
               this.n.a(this.b.bk.d, snowman.d());
               this.b.a.a(new ga(snowman.a(), snowman.d(), false));
               this.b.bk.a(this.b, false);
               List<zx> snowmanx = Lists.newArrayList();

               for (int snowmanxx = 0; snowmanxx < this.b.bk.c.size(); snowmanxx++) {
                  snowmanx.add(this.b.bk.c.get(snowmanxx).d());
               }

               this.b.a(this.b.bk, snowmanx);
            }
         }
      }
   }

   @Override
   public void a(ij var1) {
      fh.a(snowman, this, this.b.u());
      this.b.z();
      if (this.b.bk.d == snowman.a() && this.b.bk.c(this.b) && !this.b.v()) {
         this.b.bk.a(this.b, snowman.b());
         this.b.bk.b();
      }
   }

   @Override
   public void a(iw var1) {
      fh.a(snowman, this, this.b.u());
      if (this.b.c.d()) {
         boolean snowman = snowman.a() < 0;
         zx snowmanx = snowman.b();
         if (snowmanx != null && snowmanx.n() && snowmanx.o().b("BlockEntityTag", 10)) {
            dn snowmanxx = snowmanx.o().m("BlockEntityTag");
            if (snowmanxx.c("x") && snowmanxx.c("y") && snowmanxx.c("z")) {
               cj snowmanxxx = new cj(snowmanxx.f("x"), snowmanxx.f("y"), snowmanxx.f("z"));
               akw snowmanxxxx = this.b.o.s(snowmanxxx);
               if (snowmanxxxx != null) {
                  dn snowmanxxxxx = new dn();
                  snowmanxxxx.b(snowmanxxxxx);
                  snowmanxxxxx.o("x");
                  snowmanxxxxx.o("y");
                  snowmanxxxxx.o("z");
                  snowmanx.a("BlockEntityTag", snowmanxxxxx);
               }
            }
         }

         boolean snowmanxx = snowman.a() >= 1 && snowman.a() < 36 + wm.i();
         boolean snowmanxxx = snowmanx == null || snowmanx.b() != null;
         boolean snowmanxxxx = snowmanx == null || snowmanx.i() >= 0 && snowmanx.b <= 64 && snowmanx.b > 0;
         if (snowmanxx && snowmanxxx && snowmanxxxx) {
            if (snowmanx == null) {
               this.b.bj.a(snowman.a(), null);
            } else {
               this.b.bj.a(snowman.a(), snowmanx);
            }

            this.b.bj.a(this.b, true);
         } else if (snowman && snowmanxxx && snowmanxxxx && this.m < 200) {
            this.m += 20;
            uz snowmanxxxxx = this.b.a(snowmanx, true);
            if (snowmanxxxxx != null) {
               snowmanxxxxx.j();
            }
         }
      }
   }

   @Override
   public void a(ii var1) {
      fh.a(snowman, this, this.b.u());
      Short snowman = this.n.a(this.b.bk.d);
      if (snowman != null && snowman.b() == snowman && this.b.bk.d == snowman.a() && !this.b.bk.c(this.b) && !this.b.v()) {
         this.b.bk.a(this.b, true);
      }
   }

   @Override
   public void a(ix var1) {
      fh.a(snowman, this, this.b.u());
      this.b.z();
      le snowman = this.d.a(this.b.am);
      cj snowmanx = snowman.a();
      if (snowman.e(snowmanx)) {
         akw snowmanxx = snowman.s(snowmanx);
         if (!(snowmanxx instanceof aln)) {
            return;
         }

         aln snowmanxxx = (aln)snowmanxx;
         if (!snowmanxxx.b() || snowmanxxx.c() != this.b) {
            this.d.f("Player " + this.b.e_() + " just tried to change non-editable sign");
            return;
         }

         eu[] snowmanxxxx = snowman.b();

         for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.length; snowmanxxxxx++) {
            snowmanxxx.a[snowmanxxxxx] = new fa(a.a(snowmanxxxx[snowmanxxxxx].c()));
         }

         snowmanxxx.p_();
         snowman.h(snowmanx);
      }
   }

   @Override
   public void a(io var1) {
      if (snowman.a() == this.i) {
         int snowman = (int)(this.d() - this.j);
         this.b.h = (this.b.h * 3 + snowman) / 4;
      }
   }

   private long d() {
      return System.nanoTime() / 1000000L;
   }

   @Override
   public void a(iq var1) {
      fh.a(snowman, this, this.b.u());
      this.b.bA.b = snowman.b() && this.b.bA.c;
   }

   @Override
   public void a(id var1) {
      fh.a(snowman, this, this.b.u());
      List<String> snowman = Lists.newArrayList();

      for (String snowmanx : this.d.a(this.b, snowman.a(), snowman.b())) {
         snowman.add(snowmanx);
      }

      this.b.a.a(new fx(snowman.toArray(new String[snowman.size()])));
   }

   @Override
   public void a(ih var1) {
      fh.a(snowman, this, this.b.u());
      this.b.a(snowman);
   }

   @Override
   public void a(im var1) {
      fh.a(snowman, this, this.b.u());
      if ("MC|BEdit".equals(snowman.a())) {
         em snowman = new em(Unpooled.wrappedBuffer(snowman.b()));

         try {
            zx snowmanx = snowman.i();
            if (snowmanx == null) {
               return;
            }

            if (!abc.b(snowmanx.o())) {
               throw new IOException("Invalid book tag!");
            }

            zx snowmanxx = this.b.bi.h();
            if (snowmanxx != null) {
               if (snowmanx.b() == zy.bM && snowmanx.b() == snowmanxx.b()) {
                  snowmanxx.a("pages", snowmanx.o().c("pages", 8));
               }

               return;
            }
         } catch (Exception var36) {
            c.error("Couldn't handle book info", var36);
            return;
         } finally {
            snowman.release();
         }

         return;
      } else if ("MC|BSign".equals(snowman.a())) {
         em snowman = new em(Unpooled.wrappedBuffer(snowman.b()));

         try {
            zx snowmanxx = snowman.i();
            if (snowmanxx == null) {
               return;
            }

            if (!abd.b(snowmanxx.o())) {
               throw new IOException("Invalid book tag!");
            }

            zx snowmanxxx = this.b.bi.h();
            if (snowmanxxx != null) {
               if (snowmanxx.b() == zy.bN && snowmanxxx.b() == zy.bM) {
                  snowmanxxx.a("author", new ea(this.b.e_()));
                  snowmanxxx.a("title", new ea(snowmanxx.o().j("title")));
                  snowmanxxx.a("pages", snowmanxx.o().c("pages", 8));
                  snowmanxxx.a(zy.bN);
               }

               return;
            }
         } catch (Exception var38) {
            c.error("Couldn't sign book", var38);
            return;
         } finally {
            snowman.release();
         }

         return;
      } else if ("MC|TrSel".equals(snowman.a())) {
         try {
            int snowman = snowman.b().readInt();
            xi snowmanxxx = this.b.bk;
            if (snowmanxxx instanceof yb) {
               ((yb)snowmanxxx).d(snowman);
            }
         } catch (Exception var35) {
            c.error("Couldn't select trade", var35);
         }
      } else if ("MC|AdvCdm".equals(snowman.a())) {
         if (!this.d.al()) {
            this.b.a(new fb("advMode.notEnabled"));
         } else if (this.b.a(2, "") && this.b.bA.d) {
            em snowman = snowman.b();

            try {
               int snowmanxxx = snowman.readByte();
               adc snowmanxxxx = null;
               if (snowmanxxx == 0) {
                  akw snowmanxxxxx = this.b.o.s(new cj(snowman.readInt(), snowman.readInt(), snowman.readInt()));
                  if (snowmanxxxxx instanceof akz) {
                     snowmanxxxx = ((akz)snowmanxxxxx).b();
                  }
               } else if (snowmanxxx == 1) {
                  pk snowmanxxxxx = this.b.o.a(snowman.readInt());
                  if (snowmanxxxxx instanceof vc) {
                     snowmanxxxx = ((vc)snowmanxxxxx).j();
                  }
               }

               String snowmanxxxxx = snowman.c(snowman.readableBytes());
               boolean snowmanxxxxxx = snowman.readBoolean();
               if (snowmanxxxx != null) {
                  snowmanxxxx.a(snowmanxxxxx);
                  snowmanxxxx.a(snowmanxxxxxx);
                  if (!snowmanxxxxxx) {
                     snowmanxxxx.b(null);
                  }

                  snowmanxxxx.h();
                  this.b.a(new fb("advMode.setCommand.success", snowmanxxxxx));
               }
            } catch (Exception var33) {
               c.error("Couldn't set command block", var33);
            } finally {
               snowman.release();
            }
         } else {
            this.b.a(new fb("advMode.notAllowed"));
         }
      } else if ("MC|Beacon".equals(snowman.a())) {
         if (this.b.bk instanceof xl) {
            try {
               em snowman = snowman.b();
               int snowmanxxxxx = snowman.readInt();
               int snowmanxxxxxx = snowman.readInt();
               xl snowmanxxxxxxx = (xl)this.b.bk;
               yg snowmanxxxxxxxx = snowmanxxxxxxx.a(0);
               if (snowmanxxxxxxxx.e()) {
                  snowmanxxxxxxxx.a(1);
                  og snowmanxxxxxxxxx = snowmanxxxxxxx.e();
                  snowmanxxxxxxxxx.b(1, snowmanxxxxx);
                  snowmanxxxxxxxxx.b(2, snowmanxxxxxx);
                  snowmanxxxxxxxxx.p_();
               }
            } catch (Exception var32) {
               c.error("Couldn't set beacon", var32);
            }
         }
      } else if ("MC|ItemName".equals(snowman.a()) && this.b.bk instanceof xk) {
         xk snowman = (xk)this.b.bk;
         if (snowman.b() != null && snowman.b().readableBytes() >= 1) {
            String snowmanxxxxx = f.a(snowman.b().c(32767));
            if (snowmanxxxxx.length() <= 30) {
               snowman.a(snowmanxxxxx);
            }
         } else {
            snowman.a("");
         }
      }
   }
}
