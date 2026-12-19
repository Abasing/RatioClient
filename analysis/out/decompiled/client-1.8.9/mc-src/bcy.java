import com.google.common.collect.Maps;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.realms.DisconnectedRealmsScreen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bcy implements fj {
   private static final Logger b = LogManager.getLogger();
   private final ek c;
   private final GameProfile d;
   private final axu e;
   private ave f;
   private bdb g;
   private boolean h;
   private final Map<UUID, bdc> i = Maps.newHashMap();
   public int a = 20;
   private boolean j = false;
   private final Random k = new Random();

   public bcy(ave var1, axu var2, ek var3, GameProfile var4) {
      this.f = ☃;
      this.e = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   public void b() {
      this.g = null;
   }

   @Override
   public void a(gt var1) {
      fh.a(☃, this, this.f);
      this.f.c = new bda(this.f, this);
      this.g = new bdb(this, new adp(0L, ☃.c(), false, ☃.b(), ☃.g()), ☃.d(), ☃.e(), this.f.A);
      this.f.t.az = ☃.e();
      this.f.a(this.g);
      this.f.h.am = ☃.d();
      this.f.a(new axs(this));
      this.f.h.d(☃.a());
      this.a = ☃.f();
      this.f.h.k(☃.h());
      this.f.c.a(☃.c());
      this.f.t.c();
      this.c.a(new im("MC|Brand", new em(Unpooled.buffer()).a(ClientBrandRetriever.getClientModName())));
   }

   @Override
   public void a(fk var1) {
      fh.a(☃, this, this.f);
      double ☃ = ☃.b() / 32.0;
      double ☃x = ☃.c() / 32.0;
      double ☃xx = ☃.d() / 32.0;
      pk ☃xxx = null;
      if (☃.j() == 10) {
         ☃xxx = va.a(this.g, ☃, ☃x, ☃xx, va.a.a(☃.k()));
      } else if (☃.j() == 90) {
         pk ☃xxxx = this.g.a(☃.k());
         if (☃xxxx instanceof wn) {
            ☃xxx = new ur(this.g, ☃, ☃x, ☃xx, (wn)☃xxxx);
         }

         ☃.g(0);
      } else if (☃.j() == 60) {
         ☃xxx = new wq(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 61) {
         ☃xxx = new wx(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 71) {
         ☃xxx = new uo(this.g, new cj(ns.c(☃), ns.c(☃x), ns.c(☃xx)), cq.b(☃.k()));
         ☃.g(0);
      } else if (☃.j() == 77) {
         ☃xxx = new up(this.g, new cj(ns.c(☃), ns.c(☃x), ns.c(☃xx)));
         ☃.g(0);
      } else if (☃.j() == 65) {
         ☃xxx = new xa(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 72) {
         ☃xxx = new wr(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 76) {
         ☃xxx = new wt(this.g, ☃, ☃x, ☃xx, null);
      } else if (☃.j() == 63) {
         ☃xxx = new wu(this.g, ☃, ☃x, ☃xx, ☃.e() / 8000.0, ☃.f() / 8000.0, ☃.g() / 8000.0);
         ☃.g(0);
      } else if (☃.j() == 64) {
         ☃xxx = new ww(this.g, ☃, ☃x, ☃xx, ☃.e() / 8000.0, ☃.f() / 8000.0, ☃.g() / 8000.0);
         ☃.g(0);
      } else if (☃.j() == 66) {
         ☃xxx = new xd(this.g, ☃, ☃x, ☃xx, ☃.e() / 8000.0, ☃.f() / 8000.0, ☃.g() / 8000.0);
         ☃.g(0);
      } else if (☃.j() == 62) {
         ☃xxx = new wz(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 73) {
         ☃xxx = new xc(this.g, ☃, ☃x, ☃xx, ☃.k());
         ☃.g(0);
      } else if (☃.j() == 75) {
         ☃xxx = new xb(this.g, ☃, ☃x, ☃xx);
         ☃.g(0);
      } else if (☃.j() == 1) {
         ☃xxx = new ux(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 50) {
         ☃xxx = new vj(this.g, ☃, ☃x, ☃xx, null);
      } else if (☃.j() == 78) {
         ☃xxx = new um(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 51) {
         ☃xxx = new uf(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 2) {
         ☃xxx = new uz(this.g, ☃, ☃x, ☃xx);
      } else if (☃.j() == 70) {
         ☃xxx = new uy(this.g, ☃, ☃x, ☃xx, afh.d(☃.k() & 65535));
         ☃.g(0);
      }

      if (☃xxx != null) {
         ☃xxx.bW = ☃.b();
         ☃xxx.bX = ☃.c();
         ☃xxx.bY = ☃.d();
         ☃xxx.z = ☃.h() * 360 / 256.0F;
         ☃xxx.y = ☃.i() * 360 / 256.0F;
         pk[] ☃xxxx = ☃xxx.aB();
         if (☃xxxx != null) {
            int ☃xxxxx = ☃.a() - ☃xxx.F();

            for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxx.length; ☃xxxxxx++) {
               ☃xxxx[☃xxxxxx].d(☃xxxx[☃xxxxxx].F() + ☃xxxxx);
            }
         }

         ☃xxx.d(☃.a());
         this.g.a(☃.a(), ☃xxx);
         if (☃.k() > 0) {
            if (☃.j() == 60) {
               pk ☃xxxxx = this.g.a(☃.k());
               if (☃xxxxx instanceof pr && ☃xxx instanceof wq) {
                  ((wq)☃xxx).c = ☃xxxxx;
               }
            }

            ☃xxx.i(☃.e() / 8000.0, ☃.f() / 8000.0, ☃.g() / 8000.0);
         }
      }
   }

   @Override
   public void a(fl var1) {
      fh.a(☃, this, this.f);
      pk ☃ = new pp(this.g, ☃.b() / 32.0, ☃.c() / 32.0, ☃.d() / 32.0, ☃.e());
      ☃.bW = ☃.b();
      ☃.bX = ☃.c();
      ☃.bY = ☃.d();
      ☃.y = 0.0F;
      ☃.z = 0.0F;
      ☃.d(☃.a());
      this.g.a(☃.a(), ☃);
   }

   @Override
   public void a(fm var1) {
      fh.a(☃, this, this.f);
      double ☃ = ☃.b() / 32.0;
      double ☃x = ☃.c() / 32.0;
      double ☃xx = ☃.d() / 32.0;
      pk ☃xxx = null;
      if (☃.e() == 1) {
         ☃xxx = new uv(this.g, ☃, ☃x, ☃xx);
      }

      if (☃xxx != null) {
         ☃xxx.bW = ☃.b();
         ☃xxx.bX = ☃.c();
         ☃xxx.bY = ☃.d();
         ☃xxx.y = 0.0F;
         ☃xxx.z = 0.0F;
         ☃xxx.d(☃.a());
         this.g.c(☃xxx);
      }
   }

   @Override
   public void a(fo var1) {
      fh.a(☃, this, this.f);
      uq ☃ = new uq(this.g, ☃.b(), ☃.c(), ☃.d());
      this.g.a(☃.a(), ☃);
   }

   @Override
   public void a(hm var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.a());
      if (☃ != null) {
         ☃.i(☃.b() / 8000.0, ☃.c() / 8000.0, ☃.d() / 8000.0);
      }
   }

   @Override
   public void a(hk var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.b());
      if (☃ != null && ☃.a() != null) {
         ☃.H().a(☃.a());
      }
   }

   @Override
   public void a(fp var1) {
      fh.a(☃, this, this.f);
      double ☃ = ☃.d() / 32.0;
      double ☃x = ☃.e() / 32.0;
      double ☃xx = ☃.f() / 32.0;
      float ☃xxx = ☃.g() * 360 / 256.0F;
      float ☃xxxx = ☃.h() * 360 / 256.0F;
      bex ☃xxxxx = new bex(this.f.f, this.a(☃.c()).a());
      ☃xxxxx.p = ☃xxxxx.P = ☃xxxxx.bW = ☃.d();
      ☃xxxxx.q = ☃xxxxx.Q = ☃xxxxx.bX = ☃.e();
      ☃xxxxx.r = ☃xxxxx.R = ☃xxxxx.bY = ☃.f();
      int ☃xxxxxx = ☃.i();
      if (☃xxxxxx == 0) {
         ☃xxxxx.bi.a[☃xxxxx.bi.c] = null;
      } else {
         ☃xxxxx.bi.a[☃xxxxx.bi.c] = new zx(zw.b(☃xxxxxx), 1, 0);
      }

      ☃xxxxx.a(☃, ☃x, ☃xx, ☃xxx, ☃xxxx);
      this.g.a(☃.b(), ☃xxxxx);
      List<pz.a> ☃xxxxxxx = ☃.a();
      if (☃xxxxxxx != null) {
         ☃xxxxx.H().a(☃xxxxxxx);
      }
   }

   @Override
   public void a(hz var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.a());
      if (☃ != null) {
         ☃.bW = ☃.b();
         ☃.bX = ☃.c();
         ☃.bY = ☃.d();
         double ☃x = ☃.bW / 32.0;
         double ☃xx = ☃.bX / 32.0;
         double ☃xxx = ☃.bY / 32.0;
         float ☃xxxx = ☃.e() * 360 / 256.0F;
         float ☃xxxxx = ☃.f() * 360 / 256.0F;
         if (!(Math.abs(☃.s - ☃x) >= 0.03125) && !(Math.abs(☃.t - ☃xx) >= 0.015625) && !(Math.abs(☃.u - ☃xxx) >= 0.03125)) {
            ☃.a(☃.s, ☃.t, ☃.u, ☃xxxx, ☃xxxxx, 3, true);
         } else {
            ☃.a(☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, 3, true);
         }

         ☃.C = ☃.g();
      }
   }

   @Override
   public void a(hi var1) {
      fh.a(☃, this, this.f);
      if (☃.a() >= 0 && ☃.a() < wm.i()) {
         this.f.h.bi.c = ☃.a();
      }
   }

   @Override
   public void a(gv var1) {
      fh.a(☃, this, this.f);
      pk ☃ = ☃.a(this.g);
      if (☃ != null) {
         ☃.bW = ☃.bW + ☃.a();
         ☃.bX = ☃.bX + ☃.b();
         ☃.bY = ☃.bY + ☃.c();
         double ☃x = ☃.bW / 32.0;
         double ☃xx = ☃.bX / 32.0;
         double ☃xxx = ☃.bY / 32.0;
         float ☃xxxx = ☃.f() ? ☃.d() * 360 / 256.0F : ☃.y;
         float ☃xxxxx = ☃.f() ? ☃.e() * 360 / 256.0F : ☃.z;
         ☃.a(☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx, 3, false);
         ☃.C = ☃.g();
      }
   }

   @Override
   public void a(hf var1) {
      fh.a(☃, this, this.f);
      pk ☃ = ☃.a(this.g);
      if (☃ != null) {
         float ☃x = ☃.a() * 360 / 256.0F;
         ☃.f(☃x);
      }
   }

   @Override
   public void a(hb var1) {
      fh.a(☃, this, this.f);

      for (int ☃ = 0; ☃ < ☃.a().length; ☃++) {
         this.g.e(☃.a()[☃]);
      }
   }

   @Override
   public void a(fi var1) {
      fh.a(☃, this, this.f);
      wn ☃ = this.f.h;
      double ☃x = ☃.a();
      double ☃xx = ☃.b();
      double ☃xxx = ☃.c();
      float ☃xxxx = ☃.d();
      float ☃xxxxx = ☃.e();
      if (☃.f().contains(fi.a.a)) {
         ☃x += ☃.s;
      } else {
         ☃.v = 0.0;
      }

      if (☃.f().contains(fi.a.b)) {
         ☃xx += ☃.t;
      } else {
         ☃.w = 0.0;
      }

      if (☃.f().contains(fi.a.c)) {
         ☃xxx += ☃.u;
      } else {
         ☃.x = 0.0;
      }

      if (☃.f().contains(fi.a.e)) {
         ☃xxxxx += ☃.z;
      }

      if (☃.f().contains(fi.a.d)) {
         ☃xxxx += ☃.y;
      }

      ☃.a(☃x, ☃xx, ☃xxx, ☃xxxx, ☃xxxxx);
      this.c.a(new ip.b(☃.s, ☃.aR().b, ☃.u, ☃.y, ☃.z, false));
      if (!this.h) {
         this.f.h.p = this.f.h.s;
         this.f.h.q = this.f.h.t;
         this.f.h.r = this.f.h.u;
         this.h = true;
         this.f.a(null);
      }
   }

   @Override
   public void a(fz var1) {
      fh.a(☃, this, this.f);

      for (fz.a ☃ : ☃.a()) {
         this.g.b(☃.a(), ☃.c());
      }
   }

   @Override
   public void a(go var1) {
      fh.a(☃, this, this.f);
      if (☃.e()) {
         if (☃.d() == 0) {
            this.g.b(☃.b(), ☃.c(), false);
            return;
         }

         this.g.b(☃.b(), ☃.c(), true);
      }

      this.g.a(☃.b() << 4, 0, ☃.c() << 4, (☃.b() << 4) + 15, 256, (☃.c() << 4) + 15);
      amy ☃ = this.g.a(☃.b(), ☃.c());
      ☃.a(☃.a(), ☃.d(), ☃.e());
      this.g.b(☃.b() << 4, 0, ☃.c() << 4, (☃.b() << 4) + 15, 256, (☃.c() << 4) + 15);
      if (!☃.e() || !(this.g.t instanceof ano)) {
         ☃.l();
      }
   }

   @Override
   public void a(fv var1) {
      fh.a(☃, this, this.f);
      this.g.b(☃.b(), ☃.a());
   }

   @Override
   public void a(gh var1) {
      this.c.a(☃.a());
   }

   @Override
   public void a(eu var1) {
      this.f.a(null);
      if (this.e != null) {
         if (this.e instanceof awr) {
            this.f.a(new DisconnectedRealmsScreen(((awr)this.e).a(), "disconnect.lost", ☃).getProxy());
         } else {
            this.f.a(new axh(this.e, "disconnect.lost", ☃));
         }
      } else {
         this.f.a(new axh(new azh(new aya()), "disconnect.lost", ☃));
      }
   }

   public void a(ff var1) {
      this.c.a(☃);
   }

   @Override
   public void a(hy var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.a());
      pr ☃x = (pr)this.g.a(☃.b());
      if (☃x == null) {
         ☃x = this.f.h;
      }

      if (☃ != null) {
         if (☃ instanceof pp) {
            this.g.a(☃, "random.orb", 0.2F, ((this.k.nextFloat() - this.k.nextFloat()) * 0.7F + 1.0F) * 2.0F);
         } else {
            this.g.a(☃, "random.pop", 0.2F, ((this.k.nextFloat() - this.k.nextFloat()) * 0.7F + 1.0F) * 2.0F);
         }

         this.f.j.a(new bdw(this.g, ☃, ☃x, 0.5F));
         this.g.e(☃.a());
      }
   }

   @Override
   public void a(fy var1) {
      fh.a(☃, this, this.f);
      if (☃.c() == 2) {
         this.f.q.a(☃.a(), false);
      } else {
         this.f.q.d().a(☃.a());
      }
   }

   @Override
   public void a(fq var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.a());
      if (☃ != null) {
         if (☃.b() == 0) {
            pr ☃x = (pr)☃;
            ☃x.bw();
         } else if (☃.b() == 1) {
            ☃.ar();
         } else if (☃.b() == 2) {
            wn ☃x = (wn)☃;
            ☃x.a(false, false, false);
         } else if (☃.b() == 4) {
            this.f.j.a(☃, cy.j);
         } else if (☃.b() == 5) {
            this.f.j.a(☃, cy.k);
         }
      }
   }

   @Override
   public void a(ha var1) {
      fh.a(☃, this, this.f);
      ☃.a(this.g).a(☃.a());
   }

   @Override
   public void a(fn var1) {
      fh.a(☃, this, this.f);
      double ☃ = ☃.d() / 32.0;
      double ☃x = ☃.e() / 32.0;
      double ☃xx = ☃.f() / 32.0;
      float ☃xxx = ☃.j() * 360 / 256.0F;
      float ☃xxxx = ☃.k() * 360 / 256.0F;
      pr ☃xxxxx = (pr)pm.a(☃.c(), this.f.f);
      ☃xxxxx.bW = ☃.d();
      ☃xxxxx.bX = ☃.e();
      ☃xxxxx.bY = ☃.f();
      ☃xxxxx.aI = ☃xxxxx.aK = ☃.l() * 360 / 256.0F;
      pk[] ☃xxxxxx = ☃xxxxx.aB();
      if (☃xxxxxx != null) {
         int ☃xxxxxxx = ☃.b() - ☃xxxxx.F();

         for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃xxxxxx.length; ☃xxxxxxxx++) {
            ☃xxxxxx[☃xxxxxxxx].d(☃xxxxxx[☃xxxxxxxx].F() + ☃xxxxxxx);
         }
      }

      ☃xxxxx.d(☃.b());
      ☃xxxxx.a(☃, ☃x, ☃xx, ☃xxx, ☃xxxx);
      ☃xxxxx.v = ☃.g() / 8000.0F;
      ☃xxxxx.w = ☃.h() / 8000.0F;
      ☃xxxxx.x = ☃.i() / 8000.0F;
      this.g.a(☃.b(), ☃xxxxx);
      List<pz.a> ☃xxxxxxx = ☃.a();
      if (☃xxxxxxx != null) {
         ☃xxxxx.H().a(☃xxxxxxx);
      }
   }

   @Override
   public void a(hu var1) {
      fh.a(☃, this, this.f);
      this.f.f.a(☃.a());
      this.f.f.b(☃.b());
   }

   @Override
   public void a(ht var1) {
      fh.a(☃, this, this.f);
      this.f.h.a(☃.a(), true);
      this.f.f.P().a(☃.a());
   }

   @Override
   public void a(hl var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.b());
      pk ☃x = this.g.a(☃.c());
      if (☃.a() == 0) {
         boolean ☃xx = false;
         if (☃.b() == this.f.h.F()) {
            ☃ = this.f.h;
            if (☃x instanceof ux) {
               ((ux)☃x).a(false);
            }

            ☃xx = ☃.m == null && ☃x != null;
         } else if (☃x instanceof ux) {
            ((ux)☃x).a(true);
         }

         if (☃ == null) {
            return;
         }

         ☃.a(☃x);
         if (☃xx) {
            avh ☃xxx = this.f.t;
            this.f.q.a(bnq.a("mount.onboard", avh.c(☃xxx.ad.i())), false);
         }
      } else if (☃.a() == 1 && ☃ instanceof ps) {
         if (☃x != null) {
            ((ps)☃).a(☃x, false);
         } else {
            ((ps)☃).a(false, false);
         }
      }
   }

   @Override
   public void a(gi var1) {
      fh.a(☃, this, this.f);
      pk ☃ = ☃.a(this.g);
      if (☃ != null) {
         if (☃.a() == 21) {
            this.f.W().a(new bpc((vt)☃));
         } else {
            ☃.a(☃.a());
         }
      }
   }

   @Override
   public void a(hp var1) {
      fh.a(☃, this, this.f);
      this.f.h.n(☃.a());
      this.f.h.cl().a(☃.b());
      this.f.h.cl().b(☃.c());
   }

   @Override
   public void a(ho var1) {
      fh.a(☃, this, this.f);
      this.f.h.a(☃.a(), ☃.b(), ☃.c());
   }

   @Override
   public void a(he var1) {
      fh.a(☃, this, this.f);
      if (☃.a() != this.f.h.am) {
         this.h = false;
         auo ☃ = this.g.Z();
         this.g = new bdb(this, new adp(0L, ☃.c(), false, this.f.f.P().t(), ☃.d()), ☃.a(), ☃.b(), this.f.A);
         this.g.a(☃);
         this.f.a(this.g);
         this.f.h.am = ☃.a();
         this.f.a(new axs(this));
      }

      this.f.a(☃.a());
      this.f.c.a(☃.c());
   }

   @Override
   public void a(gk var1) {
      fh.a(☃, this, this.f);
      adi ☃ = new adi(this.f.f, null, ☃.d(), ☃.e(), ☃.f(), ☃.g(), ☃.h());
      ☃.a(true);
      this.f.h.v = this.f.h.v + ☃.a();
      this.f.h.w = this.f.h.w + ☃.b();
      this.f.h.x = this.f.h.x + ☃.c();
   }

   @Override
   public void a(gc var1) {
      fh.a(☃, this, this.f);
      bew ☃ = this.f.h;
      if ("minecraft:container".equals(☃.b())) {
         ☃.a(new oq(☃.c(), ☃.d()));
         ☃.bk.d = ☃.a();
      } else if ("minecraft:villager".equals(☃.b())) {
         ☃.a(new wg(☃, ☃.c()));
         ☃.bk.d = ☃.a();
      } else if ("EntityHorse".equals(☃.b())) {
         pk ☃x = this.g.a(☃.e());
         if (☃x instanceof tp) {
            ☃.a((tp)☃x, new xj(☃.c(), ☃.d()));
            ☃.bk.d = ☃.a();
         }
      } else if (!☃.f()) {
         ☃.a(new bey(☃.b(), ☃.c()));
         ☃.bk.d = ☃.a();
      } else {
         bez ☃x = new bez(☃.b(), ☃.c(), ☃.d());
         ☃.a((og)☃x);
         ☃.bk.d = ☃.a();
      }
   }

   @Override
   public void a(gf var1) {
      fh.a(☃, this, this.f);
      wn ☃ = this.f.h;
      if (☃.a() == -1) {
         ☃.bi.b(☃.c());
      } else {
         boolean ☃x = false;
         if (this.f.m instanceof ayu) {
            ayu ☃xx = (ayu)this.f.m;
            ☃x = ☃xx.f() != yz.m.a();
         }

         if (☃.a() == 0 && ☃.b() >= 36 && ☃.b() < 45) {
            zx ☃xx = ☃.bj.a(☃.b()).d();
            if (☃.c() != null && (☃xx == null || ☃xx.b < ☃.c().b)) {
               ☃.c().c = 5;
            }

            ☃.bj.a(☃.b(), ☃.c());
         } else if (☃.a() == ☃.bk.d && (☃.a() != 0 || !☃x)) {
            ☃.bk.a(☃.b(), ☃.c());
         }
      }
   }

   @Override
   public void a(ga var1) {
      fh.a(☃, this, this.f);
      xi ☃ = null;
      wn ☃x = this.f.h;
      if (☃.a() == 0) {
         ☃ = ☃x.bj;
      } else if (☃.a() == ☃x.bk.d) {
         ☃ = ☃x.bk;
      }

      if (☃ != null && !☃.c()) {
         this.a(new ii(☃.a(), ☃.b(), true));
      }
   }

   @Override
   public void a(gd var1) {
      fh.a(☃, this, this.f);
      wn ☃ = this.f.h;
      if (☃.a() == 0) {
         ☃.bj.a(☃.b());
      } else if (☃.a() == ☃.bk.d) {
         ☃.bk.a(☃.b());
      }
   }

   @Override
   public void a(gw var1) {
      fh.a(☃, this, this.f);
      akw ☃ = this.g.s(☃.a());
      if (!(☃ instanceof aln)) {
         ☃ = new aln();
         ☃.a(this.g);
         ☃.a(☃.a());
      }

      this.f.h.a((aln)☃);
   }

   @Override
   public void a(hw var1) {
      fh.a(☃, this, this.f);
      boolean ☃ = false;
      if (this.f.f.e(☃.a())) {
         akw ☃x = this.f.f.s(☃.a());
         if (☃x instanceof aln) {
            aln ☃xx = (aln)☃x;
            if (☃xx.b()) {
               System.arraycopy(☃.b(), 0, ☃xx.a, 0, 4);
               ☃xx.p_();
            }

            ☃ = true;
         }
      }

      if (!☃ && this.f.h != null) {
         this.f.h.a(new fa("Unable to locate sign at " + ☃.a().n() + ", " + ☃.a().o() + ", " + ☃.a().p()));
      }
   }

   @Override
   public void a(ft var1) {
      fh.a(☃, this, this.f);
      if (this.f.f.e(☃.a())) {
         akw ☃ = this.f.f.s(☃.a());
         int ☃x = ☃.b();
         if (☃x == 1 && ☃ instanceof all
            || ☃x == 2 && ☃ instanceof akz
            || ☃x == 3 && ☃ instanceof akv
            || ☃x == 4 && ☃ instanceof alo
            || ☃x == 5 && ☃ instanceof alg
            || ☃x == 6 && ☃ instanceof aku) {
            ☃.a(☃.c());
         }
      }
   }

   @Override
   public void a(ge var1) {
      fh.a(☃, this, this.f);
      wn ☃ = this.f.h;
      if (☃.bk != null && ☃.bk.d == ☃.a()) {
         ☃.bk.b(☃.b(), ☃.c());
      }
   }

   @Override
   public void a(hn var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.b());
      if (☃ != null) {
         ☃.c(☃.c(), ☃.a());
      }
   }

   @Override
   public void a(gb var1) {
      fh.a(☃, this, this.f);
      this.f.h.q();
   }

   @Override
   public void a(fu var1) {
      fh.a(☃, this, this.f);
      this.f.f.c(☃.a(), ☃.d(), ☃.b(), ☃.c());
   }

   @Override
   public void a(fs var1) {
      fh.a(☃, this, this.f);
      this.f.f.c(☃.a(), ☃.b(), ☃.c());
   }

   @Override
   public void a(gp var1) {
      fh.a(☃, this, this.f);

      for (int ☃ = 0; ☃ < ☃.a(); ☃++) {
         int ☃x = ☃.a(☃);
         int ☃xx = ☃.b(☃);
         this.g.b(☃x, ☃xx, true);
         this.g.a(☃x << 4, 0, ☃xx << 4, (☃x << 4) + 15, 256, (☃xx << 4) + 15);
         amy ☃xxx = this.g.a(☃x, ☃xx);
         ☃xxx.a(☃.c(☃), ☃.d(☃), true);
         this.g.b(☃x << 4, 0, ☃xx << 4, (☃x << 4) + 15, 256, (☃xx << 4) + 15);
         if (!(this.g.t instanceof ano)) {
            ☃xxx.l();
         }
      }
   }

   @Override
   public void a(gm var1) {
      fh.a(☃, this, this.f);
      wn ☃ = this.f.h;
      int ☃x = ☃.a();
      float ☃xx = ☃.b();
      int ☃xxx = ns.d(☃xx + 0.5F);
      if (☃x >= 0 && ☃x < gm.a.length && gm.a[☃x] != null) {
         ☃.b(new fb(gm.a[☃x]));
      }

      if (☃x == 1) {
         this.g.P().b(true);
         this.g.k(0.0F);
      } else if (☃x == 2) {
         this.g.P().b(false);
         this.g.k(1.0F);
      } else if (☃x == 3) {
         this.f.c.a(adp.a.a(☃xxx));
      } else if (☃x == 4) {
         this.f.a(new ayc());
      } else if (☃x == 5) {
         avh ☃xxxx = this.f.t;
         if (☃xx == 0.0F) {
            this.f.a(new axf());
         } else if (☃xx == 101.0F) {
            this.f.q.d().a(new fb("demo.help.movement", avh.c(☃xxxx.Y.i()), avh.c(☃xxxx.Z.i()), avh.c(☃xxxx.aa.i()), avh.c(☃xxxx.ab.i())));
         } else if (☃xx == 102.0F) {
            this.f.q.d().a(new fb("demo.help.jump", avh.c(☃xxxx.ac.i())));
         } else if (☃xx == 103.0F) {
            this.f.q.d().a(new fb("demo.help.inventory", avh.c(☃xxxx.af.i())));
         }
      } else if (☃x == 6) {
         this.g.a(☃.s, ☃.t + ☃.aS(), ☃.u, "random.successful_hit", 0.18F, 0.45F, false);
      } else if (☃x == 7) {
         this.g.k(☃xx);
      } else if (☃x == 8) {
         this.g.i(☃xx);
      } else if (☃x == 10) {
         this.g.a(cy.P, ☃.s, ☃.t, ☃.u, 0.0, 0.0, 0.0, new int[0]);
         this.g.a(☃.s, ☃.t, ☃.u, "mob.guardian.curse", 1.0F, 1.0F, false);
      }
   }

   @Override
   public void a(gu var1) {
      fh.a(☃, this, this.f);
      atg ☃ = aab.a(☃.a(), this.f.f);
      ☃.a(☃);
      this.f.o.k().a(☃);
   }

   @Override
   public void a(gq var1) {
      fh.a(☃, this, this.f);
      if (☃.a()) {
         this.f.f.a(☃.b(), ☃.d(), ☃.c());
      } else {
         this.f.f.b(☃.b(), ☃.d(), ☃.c());
      }
   }

   @Override
   public void a(fr var1) {
      fh.a(☃, this, this.f);
      boolean ☃ = false;

      for (Entry<mw, Integer> ☃x : ☃.a().entrySet()) {
         mw ☃xx = ☃x.getKey();
         int ☃xxx = ☃x.getValue();
         if (☃xx.d() && ☃xxx > 0) {
            if (this.j && this.f.h.x().a(☃xx) == 0) {
               mq ☃xxxx = (mq)☃xx;
               this.f.p.a(☃xxxx);
               this.f.Y().a(new bqe(☃xxxx), 0L);
               if (☃xx == mr.f) {
                  this.f.t.I = false;
                  this.f.t.b();
               }
            }

            ☃ = true;
         }

         this.f.h.x().a(this.f.h, ☃xx, ☃xxx);
      }

      if (!this.j && !☃ && this.f.t.I) {
         this.f.p.b(mr.f);
      }

      this.j = true;
      if (this.f.m instanceof ayg) {
         ((ayg)this.f.m).a();
      }
   }

   @Override
   public void a(ib var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.b());
      if (☃ instanceof pr) {
         pf ☃x = new pf(☃.c(), ☃.e(), ☃.d(), false, ☃.f());
         ☃x.b(☃.a());
         ((pr)☃).c(☃x);
      }
   }

   @Override
   public void a(gy var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.c);
      pr ☃x = ☃ instanceof pr ? (pr)☃ : null;
      if (☃.a == gy.a.b) {
         long ☃xx = 1000 * ☃.d / 20;
         bqf ☃xxx = new bqf(this.f.h, ☃x);
         this.f.Y().a(☃xxx, 0L - ☃xx, 0L);
      } else if (☃.a == gy.a.c) {
         pk ☃xx = this.g.a(☃.b);
         if (☃xx instanceof wn) {
            bqg ☃xxx = new bqg((wn)☃xx, ☃x);
            ☃xxx.a(☃.e);
            this.f.Y().a(☃xxx, 0L);
         }
      }
   }

   @Override
   public void a(fw var1) {
      fh.a(☃, this, this.f);
      this.f.f.P().a(☃.b());
      this.f.f.P().e(☃.a());
   }

   @Override
   public void a(hh var1) {
      fh.a(☃, this, this.f);
      pk ☃ = ☃.a(this.g);
      if (☃ != null) {
         this.f.a(☃);
      }
   }

   @Override
   public void a(hg var1) {
      fh.a(☃, this, this.f);
      ☃.a(this.g.af());
   }

   @Override
   public void a(hv var1) {
      fh.a(☃, this, this.f);
      hv.a ☃ = ☃.a();
      String ☃x = null;
      String ☃xx = null;
      String ☃xxx = ☃.b() != null ? ☃.b().d() : "";
      switch (☃) {
         case a:
            ☃x = ☃xxx;
            break;
         case b:
            ☃xx = ☃xxx;
            break;
         case e:
            this.f.q.a("", "", -1, -1, -1);
            this.f.q.a();
            return;
      }

      this.f.q.a(☃x, ☃xx, ☃.c(), ☃.d(), ☃.e());
   }

   @Override
   public void a(gl var1) {
      if (!this.c.c()) {
         this.c.a(☃.a());
      }
   }

   @Override
   public void a(hx var1) {
      this.f.q.h().b(☃.a().d().length() == 0 ? null : ☃.a());
      this.f.q.h().a(☃.b().d().length() == 0 ? null : ☃.b());
   }

   @Override
   public void a(hc var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.a());
      if (☃ instanceof pr) {
         ((pr)☃).l(☃.b());
      }
   }

   @Override
   public void a(gz var1) {
      fh.a(☃, this, this.f);

      for (gz.b ☃ : ☃.a()) {
         if (☃.b() == gz.a.e) {
            this.i.remove(☃.a().getId());
         } else {
            bdc ☃x = this.i.get(☃.a().getId());
            if (☃.b() == gz.a.a) {
               ☃x = new bdc(☃);
               this.i.put(☃x.a().getId(), ☃x);
            }

            if (☃x != null) {
               switch (☃.b()) {
                  case a:
                     ☃x.a(☃.c());
                     ☃x.a(☃.b());
                     break;
                  case b:
                     ☃x.a(☃.c());
                     break;
                  case c:
                     ☃x.a(☃.b());
                     break;
                  case d:
                     ☃x.a(☃.d());
               }
            }
         }
      }
   }

   @Override
   public void a(gn var1) {
      this.a(new io(☃.a()));
   }

   @Override
   public void a(gx var1) {
      fh.a(☃, this, this.f);
      wn ☃ = this.f.h;
      ☃.bA.b = ☃.b();
      ☃.bA.d = ☃.d();
      ☃.bA.a = ☃.a();
      ☃.bA.c = ☃.c();
      ☃.bA.a(☃.e());
      ☃.bA.b(☃.f());
   }

   @Override
   public void a(fx var1) {
      fh.a(☃, this, this.f);
      String[] ☃ = ☃.a();
      if (this.f.m instanceof awv) {
         awv ☃x = (awv)this.f.m;
         ☃x.a(☃);
      }
   }

   @Override
   public void a(gs var1) {
      fh.a(☃, this, this.f);
      this.f.f.a(☃.b(), ☃.c(), ☃.d(), ☃.a(), ☃.e(), ☃.f(), false);
   }

   @Override
   public void a(hd var1) {
      final String ☃ = ☃.a();
      final String ☃x = ☃.b();
      if (☃.startsWith("level://")) {
         String ☃xx = ☃.substring("level://".length());
         File ☃xxx = new File(this.f.v, "saves");
         File ☃xxxx = new File(☃xxx, ☃xx);
         if (☃xxxx.isFile()) {
            this.c.a(new iu(☃x, iu.a.d));
            Futures.addCallback(this.f.R().a(☃xxxx), new FutureCallback<Object>() {
               public void onSuccess(Object var1) {
                  bcy.this.c.a(new iu(☃, iu.a.a));
               }

               public void onFailure(Throwable var1) {
                  bcy.this.c.a(new iu(☃, iu.a.c));
               }
            });
         } else {
            this.c.a(new iu(☃x, iu.a.c));
         }
      } else {
         if (this.f.D() != null && this.f.D().b() == bde.a.a) {
            this.c.a(new iu(☃x, iu.a.d));
            Futures.addCallback(this.f.R().a(☃, ☃x), new FutureCallback<Object>() {
               public void onSuccess(Object var1) {
                  bcy.this.c.a(new iu(☃, iu.a.a));
               }

               public void onFailure(Throwable var1) {
                  bcy.this.c.a(new iu(☃, iu.a.c));
               }
            });
         } else if (this.f.D() != null && this.f.D().b() != bde.a.c) {
            this.c.a(new iu(☃x, iu.a.b));
         } else {
            this.f.a(new Runnable() {
               @Override
               public void run() {
                  bcy.this.f.a(new awy(new awx() {
                     @Override
                     public void a(boolean var1, int var2x) {
                        bcy.this.f = ave.A();
                        if (☃) {
                           if (bcy.this.f.D() != null) {
                              bcy.this.f.D().a(bde.a.a);
                           }

                           bcy.this.c.a(new iu(☃, iu.a.d));
                           Futures.addCallback(bcy.this.f.R().a(☃, ☃), new FutureCallback<Object>() {
                              public void onSuccess(Object var1) {
                                 bcy.this.c.a(new iu(☃, iu.a.a));
                              }

                              public void onFailure(Throwable var1) {
                                 bcy.this.c.a(new iu(☃, iu.a.c));
                              }
                           });
                        } else {
                           if (bcy.this.f.D() != null) {
                              bcy.this.f.D().a(bde.a.b);
                           }

                           bcy.this.c.a(new iu(☃, iu.a.b));
                        }

                        bdf.b(bcy.this.f.D());
                        bcy.this.f.a(null);
                     }
                  }, bnq.a("multiplayer.texturePrompt.line1"), bnq.a("multiplayer.texturePrompt.line2"), 0));
               }
            });
         }
      }
   }

   @Override
   public void a(gj var1) {
      fh.a(☃, this, this.f);
      pk ☃ = ☃.a(this.g);
      if (☃ != null) {
         ☃.g(☃.a());
      }
   }

   @Override
   public void a(gg var1) {
      fh.a(☃, this, this.f);
      if ("MC|TrList".equals(☃.a())) {
         em ☃ = ☃.b();

         try {
            int ☃x = ☃.readInt();
            axu ☃xx = this.f.m;
            if (☃xx != null && ☃xx instanceof azd && ☃x == this.f.h.bk.d) {
               acy ☃xxx = ((azd)☃xx).a();
               ada ☃xxxx = ada.b(☃);
               ☃xxx.a(☃xxxx);
            }
         } catch (IOException var10) {
            b.error("Couldn't load trade info", var10);
         } finally {
            ☃.release();
         }
      } else if ("MC|Brand".equals(☃.a())) {
         this.f.h.f(☃.b().c(32767));
      } else if ("MC|BOpen".equals(☃.a())) {
         zx ☃ = this.f.h.bZ();
         if (☃ != null && ☃.b() == zy.bN) {
            this.f.a(new ayo(this.f.h, ☃, false));
         }
      }
   }

   @Override
   public void a(hq var1) {
      fh.a(☃, this, this.f);
      auo ☃ = this.g.Z();
      if (☃.c() == 0) {
         auk ☃x = ☃.a(☃.a(), auu.b);
         ☃x.a(☃.b());
         ☃x.a(☃.d());
      } else {
         auk ☃x = ☃.b(☃.a());
         if (☃.c() == 1) {
            ☃.k(☃x);
         } else if (☃.c() == 2) {
            ☃x.a(☃.b());
            ☃x.a(☃.d());
         }
      }
   }

   @Override
   public void a(hs var1) {
      fh.a(☃, this, this.f);
      auo ☃ = this.g.Z();
      auk ☃x = ☃.b(☃.b());
      if (☃.d() == hs.a.a) {
         aum ☃xx = ☃.c(☃.a(), ☃x);
         ☃xx.c(☃.c());
      } else if (☃.d() == hs.a.b) {
         if (nx.b(☃.b())) {
            ☃.d(☃.a(), null);
         } else if (☃x != null) {
            ☃.d(☃.a(), ☃x);
         }
      }
   }

   @Override
   public void a(hj var1) {
      fh.a(☃, this, this.f);
      auo ☃ = this.g.Z();
      if (☃.b().length() == 0) {
         ☃.a(☃.a(), null);
      } else {
         auk ☃x = ☃.b(☃.b());
         ☃.a(☃.a(), ☃x);
      }
   }

   @Override
   public void a(hr var1) {
      fh.a(☃, this, this.f);
      auo ☃ = this.g.Z();
      aul ☃x;
      if (☃.f() == 0) {
         ☃x = ☃.e(☃.a());
      } else {
         ☃x = ☃.d(☃.a());
      }

      if (☃.f() == 0 || ☃.f() == 2) {
         ☃x.a(☃.b());
         ☃x.b(☃.c());
         ☃x.c(☃.d());
         ☃x.a(a.a(☃.h()));
         ☃x.a(☃.g());
         auq.a ☃xx = auq.a.a(☃.i());
         if (☃xx != null) {
            ☃x.a(☃xx);
         }
      }

      if (☃.f() == 0 || ☃.f() == 3) {
         for (String ☃xx : ☃.e()) {
            ☃.a(☃xx, ☃.a());
         }
      }

      if (☃.f() == 4) {
         for (String ☃xx : ☃.e()) {
            ☃.a(☃xx, ☃x);
         }
      }

      if (☃.f() == 1) {
         ☃.d(☃x);
      }
   }

   @Override
   public void a(gr var1) {
      fh.a(☃, this, this.f);
      if (☃.j() == 0) {
         double ☃ = ☃.i() * ☃.f();
         double ☃x = ☃.i() * ☃.g();
         double ☃xx = ☃.i() * ☃.h();

         try {
            this.g.a(☃.a(), ☃.b(), ☃.c(), ☃.d(), ☃.e(), ☃, ☃x, ☃xx, ☃.k());
         } catch (Throwable var17) {
            b.warn("Could not spawn particle effect " + ☃.a());
         }
      } else {
         for (int ☃ = 0; ☃ < ☃.j(); ☃++) {
            double ☃x = this.k.nextGaussian() * ☃.f();
            double ☃xx = this.k.nextGaussian() * ☃.g();
            double ☃xxx = this.k.nextGaussian() * ☃.h();
            double ☃xxxx = this.k.nextGaussian() * ☃.i();
            double ☃xxxxx = this.k.nextGaussian() * ☃.i();
            double ☃xxxxxx = this.k.nextGaussian() * ☃.i();

            try {
               this.g.a(☃.a(), ☃.b(), ☃.c() + ☃x, ☃.d() + ☃xx, ☃.e() + ☃xxx, ☃xxxx, ☃xxxxx, ☃xxxxxx, ☃.k());
            } catch (Throwable var16) {
               b.warn("Could not spawn particle effect " + ☃.a());
               return;
            }
         }
      }
   }

   @Override
   public void a(ia var1) {
      fh.a(☃, this, this.f);
      pk ☃ = this.g.a(☃.a());
      if (☃ != null) {
         if (!(☃ instanceof pr)) {
            throw new IllegalStateException("Server tried to update attributes of a non-living entity (actually: " + ☃ + ")");
         } else {
            qf ☃x = ((pr)☃).by();

            for (ia.a ☃xx : ☃.b()) {
               qc ☃xxx = ☃x.a(☃xx.a());
               if (☃xxx == null) {
                  ☃xxx = ☃x.b(new qj(null, ☃xx.a(), 0.0, Double.MIN_NORMAL, Double.MAX_VALUE));
               }

               ☃xxx.a(☃xx.b());
               ☃xxx.d();

               for (qd ☃xxxx : ☃xx.c()) {
                  ☃xxx.b(☃xxxx);
               }
            }
         }
      }
   }

   public ek a() {
      return this.c;
   }

   public Collection<bdc> d() {
      return this.i.values();
   }

   public bdc a(UUID var1) {
      return this.i.get(☃);
   }

   public bdc a(String var1) {
      for (bdc ☃ : this.i.values()) {
         if (☃.a().getName().equals(☃)) {
            return ☃;
         }
      }

      return null;
   }

   public GameProfile e() {
      return this.d;
   }
}
