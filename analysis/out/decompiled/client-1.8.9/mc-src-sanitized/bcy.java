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
      this.f = snowman;
      this.e = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   public void b() {
      this.g = null;
   }

   @Override
   public void a(gt var1) {
      fh.a(snowman, this, this.f);
      this.f.c = new bda(this.f, this);
      this.g = new bdb(this, new adp(0L, snowman.c(), false, snowman.b(), snowman.g()), snowman.d(), snowman.e(), this.f.A);
      this.f.t.az = snowman.e();
      this.f.a(this.g);
      this.f.h.am = snowman.d();
      this.f.a(new axs(this));
      this.f.h.d(snowman.a());
      this.a = snowman.f();
      this.f.h.k(snowman.h());
      this.f.c.a(snowman.c());
      this.f.t.c();
      this.c.a(new im("MC|Brand", new em(Unpooled.buffer()).a(ClientBrandRetriever.getClientModName())));
   }

   @Override
   public void a(fk var1) {
      fh.a(snowman, this, this.f);
      double snowman = snowman.b() / 32.0;
      double snowmanx = snowman.c() / 32.0;
      double snowmanxx = snowman.d() / 32.0;
      pk snowmanxxx = null;
      if (snowman.j() == 10) {
         snowmanxxx = va.a(this.g, snowman, snowmanx, snowmanxx, va.a.a(snowman.k()));
      } else if (snowman.j() == 90) {
         pk snowmanxxxx = this.g.a(snowman.k());
         if (snowmanxxxx instanceof wn) {
            snowmanxxx = new ur(this.g, snowman, snowmanx, snowmanxx, (wn)snowmanxxxx);
         }

         snowman.g(0);
      } else if (snowman.j() == 60) {
         snowmanxxx = new wq(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 61) {
         snowmanxxx = new wx(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 71) {
         snowmanxxx = new uo(this.g, new cj(ns.c(snowman), ns.c(snowmanx), ns.c(snowmanxx)), cq.b(snowman.k()));
         snowman.g(0);
      } else if (snowman.j() == 77) {
         snowmanxxx = new up(this.g, new cj(ns.c(snowman), ns.c(snowmanx), ns.c(snowmanxx)));
         snowman.g(0);
      } else if (snowman.j() == 65) {
         snowmanxxx = new xa(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 72) {
         snowmanxxx = new wr(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 76) {
         snowmanxxx = new wt(this.g, snowman, snowmanx, snowmanxx, null);
      } else if (snowman.j() == 63) {
         snowmanxxx = new wu(this.g, snowman, snowmanx, snowmanxx, snowman.e() / 8000.0, snowman.f() / 8000.0, snowman.g() / 8000.0);
         snowman.g(0);
      } else if (snowman.j() == 64) {
         snowmanxxx = new ww(this.g, snowman, snowmanx, snowmanxx, snowman.e() / 8000.0, snowman.f() / 8000.0, snowman.g() / 8000.0);
         snowman.g(0);
      } else if (snowman.j() == 66) {
         snowmanxxx = new xd(this.g, snowman, snowmanx, snowmanxx, snowman.e() / 8000.0, snowman.f() / 8000.0, snowman.g() / 8000.0);
         snowman.g(0);
      } else if (snowman.j() == 62) {
         snowmanxxx = new wz(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 73) {
         snowmanxxx = new xc(this.g, snowman, snowmanx, snowmanxx, snowman.k());
         snowman.g(0);
      } else if (snowman.j() == 75) {
         snowmanxxx = new xb(this.g, snowman, snowmanx, snowmanxx);
         snowman.g(0);
      } else if (snowman.j() == 1) {
         snowmanxxx = new ux(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 50) {
         snowmanxxx = new vj(this.g, snowman, snowmanx, snowmanxx, null);
      } else if (snowman.j() == 78) {
         snowmanxxx = new um(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 51) {
         snowmanxxx = new uf(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 2) {
         snowmanxxx = new uz(this.g, snowman, snowmanx, snowmanxx);
      } else if (snowman.j() == 70) {
         snowmanxxx = new uy(this.g, snowman, snowmanx, snowmanxx, afh.d(snowman.k() & 65535));
         snowman.g(0);
      }

      if (snowmanxxx != null) {
         snowmanxxx.bW = snowman.b();
         snowmanxxx.bX = snowman.c();
         snowmanxxx.bY = snowman.d();
         snowmanxxx.z = snowman.h() * 360 / 256.0F;
         snowmanxxx.y = snowman.i() * 360 / 256.0F;
         pk[] snowmanxxxx = snowmanxxx.aB();
         if (snowmanxxxx != null) {
            int snowmanxxxxx = snowman.a() - snowmanxxx.F();

            for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxx.length; snowmanxxxxxx++) {
               snowmanxxxx[snowmanxxxxxx].d(snowmanxxxx[snowmanxxxxxx].F() + snowmanxxxxx);
            }
         }

         snowmanxxx.d(snowman.a());
         this.g.a(snowman.a(), snowmanxxx);
         if (snowman.k() > 0) {
            if (snowman.j() == 60) {
               pk snowmanxxxxx = this.g.a(snowman.k());
               if (snowmanxxxxx instanceof pr && snowmanxxx instanceof wq) {
                  ((wq)snowmanxxx).c = snowmanxxxxx;
               }
            }

            snowmanxxx.i(snowman.e() / 8000.0, snowman.f() / 8000.0, snowman.g() / 8000.0);
         }
      }
   }

   @Override
   public void a(fl var1) {
      fh.a(snowman, this, this.f);
      pk snowman = new pp(this.g, snowman.b() / 32.0, snowman.c() / 32.0, snowman.d() / 32.0, snowman.e());
      snowman.bW = snowman.b();
      snowman.bX = snowman.c();
      snowman.bY = snowman.d();
      snowman.y = 0.0F;
      snowman.z = 0.0F;
      snowman.d(snowman.a());
      this.g.a(snowman.a(), snowman);
   }

   @Override
   public void a(fm var1) {
      fh.a(snowman, this, this.f);
      double snowman = snowman.b() / 32.0;
      double snowmanx = snowman.c() / 32.0;
      double snowmanxx = snowman.d() / 32.0;
      pk snowmanxxx = null;
      if (snowman.e() == 1) {
         snowmanxxx = new uv(this.g, snowman, snowmanx, snowmanxx);
      }

      if (snowmanxxx != null) {
         snowmanxxx.bW = snowman.b();
         snowmanxxx.bX = snowman.c();
         snowmanxxx.bY = snowman.d();
         snowmanxxx.y = 0.0F;
         snowmanxxx.z = 0.0F;
         snowmanxxx.d(snowman.a());
         this.g.c(snowmanxxx);
      }
   }

   @Override
   public void a(fo var1) {
      fh.a(snowman, this, this.f);
      uq snowman = new uq(this.g, snowman.b(), snowman.c(), snowman.d());
      this.g.a(snowman.a(), snowman);
   }

   @Override
   public void a(hm var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.a());
      if (snowman != null) {
         snowman.i(snowman.b() / 8000.0, snowman.c() / 8000.0, snowman.d() / 8000.0);
      }
   }

   @Override
   public void a(hk var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.b());
      if (snowman != null && snowman.a() != null) {
         snowman.H().a(snowman.a());
      }
   }

   @Override
   public void a(fp var1) {
      fh.a(snowman, this, this.f);
      double snowman = snowman.d() / 32.0;
      double snowmanx = snowman.e() / 32.0;
      double snowmanxx = snowman.f() / 32.0;
      float snowmanxxx = snowman.g() * 360 / 256.0F;
      float snowmanxxxx = snowman.h() * 360 / 256.0F;
      bex snowmanxxxxx = new bex(this.f.f, this.a(snowman.c()).a());
      snowmanxxxxx.p = snowmanxxxxx.P = snowmanxxxxx.bW = snowman.d();
      snowmanxxxxx.q = snowmanxxxxx.Q = snowmanxxxxx.bX = snowman.e();
      snowmanxxxxx.r = snowmanxxxxx.R = snowmanxxxxx.bY = snowman.f();
      int snowmanxxxxxx = snowman.i();
      if (snowmanxxxxxx == 0) {
         snowmanxxxxx.bi.a[snowmanxxxxx.bi.c] = null;
      } else {
         snowmanxxxxx.bi.a[snowmanxxxxx.bi.c] = new zx(zw.b(snowmanxxxxxx), 1, 0);
      }

      snowmanxxxxx.a(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx);
      this.g.a(snowman.b(), snowmanxxxxx);
      List<pz.a> snowmanxxxxxxx = snowman.a();
      if (snowmanxxxxxxx != null) {
         snowmanxxxxx.H().a(snowmanxxxxxxx);
      }
   }

   @Override
   public void a(hz var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.a());
      if (snowman != null) {
         snowman.bW = snowman.b();
         snowman.bX = snowman.c();
         snowman.bY = snowman.d();
         double snowmanx = snowman.bW / 32.0;
         double snowmanxx = snowman.bX / 32.0;
         double snowmanxxx = snowman.bY / 32.0;
         float snowmanxxxx = snowman.e() * 360 / 256.0F;
         float snowmanxxxxx = snowman.f() * 360 / 256.0F;
         if (!(Math.abs(snowman.s - snowmanx) >= 0.03125) && !(Math.abs(snowman.t - snowmanxx) >= 0.015625) && !(Math.abs(snowman.u - snowmanxxx) >= 0.03125)) {
            snowman.a(snowman.s, snowman.t, snowman.u, snowmanxxxx, snowmanxxxxx, 3, true);
         } else {
            snowman.a(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, 3, true);
         }

         snowman.C = snowman.g();
      }
   }

   @Override
   public void a(hi var1) {
      fh.a(snowman, this, this.f);
      if (snowman.a() >= 0 && snowman.a() < wm.i()) {
         this.f.h.bi.c = snowman.a();
      }
   }

   @Override
   public void a(gv var1) {
      fh.a(snowman, this, this.f);
      pk snowman = snowman.a(this.g);
      if (snowman != null) {
         snowman.bW = snowman.bW + snowman.a();
         snowman.bX = snowman.bX + snowman.b();
         snowman.bY = snowman.bY + snowman.c();
         double snowmanx = snowman.bW / 32.0;
         double snowmanxx = snowman.bX / 32.0;
         double snowmanxxx = snowman.bY / 32.0;
         float snowmanxxxx = snowman.f() ? snowman.d() * 360 / 256.0F : snowman.y;
         float snowmanxxxxx = snowman.f() ? snowman.e() * 360 / 256.0F : snowman.z;
         snowman.a(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx, 3, false);
         snowman.C = snowman.g();
      }
   }

   @Override
   public void a(hf var1) {
      fh.a(snowman, this, this.f);
      pk snowman = snowman.a(this.g);
      if (snowman != null) {
         float snowmanx = snowman.a() * 360 / 256.0F;
         snowman.f(snowmanx);
      }
   }

   @Override
   public void a(hb var1) {
      fh.a(snowman, this, this.f);

      for (int snowman = 0; snowman < snowman.a().length; snowman++) {
         this.g.e(snowman.a()[snowman]);
      }
   }

   @Override
   public void a(fi var1) {
      fh.a(snowman, this, this.f);
      wn snowman = this.f.h;
      double snowmanx = snowman.a();
      double snowmanxx = snowman.b();
      double snowmanxxx = snowman.c();
      float snowmanxxxx = snowman.d();
      float snowmanxxxxx = snowman.e();
      if (snowman.f().contains(fi.a.a)) {
         snowmanx += snowman.s;
      } else {
         snowman.v = 0.0;
      }

      if (snowman.f().contains(fi.a.b)) {
         snowmanxx += snowman.t;
      } else {
         snowman.w = 0.0;
      }

      if (snowman.f().contains(fi.a.c)) {
         snowmanxxx += snowman.u;
      } else {
         snowman.x = 0.0;
      }

      if (snowman.f().contains(fi.a.e)) {
         snowmanxxxxx += snowman.z;
      }

      if (snowman.f().contains(fi.a.d)) {
         snowmanxxxx += snowman.y;
      }

      snowman.a(snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
      this.c.a(new ip.b(snowman.s, snowman.aR().b, snowman.u, snowman.y, snowman.z, false));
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
      fh.a(snowman, this, this.f);

      for (fz.a snowman : snowman.a()) {
         this.g.b(snowman.a(), snowman.c());
      }
   }

   @Override
   public void a(go var1) {
      fh.a(snowman, this, this.f);
      if (snowman.e()) {
         if (snowman.d() == 0) {
            this.g.b(snowman.b(), snowman.c(), false);
            return;
         }

         this.g.b(snowman.b(), snowman.c(), true);
      }

      this.g.a(snowman.b() << 4, 0, snowman.c() << 4, (snowman.b() << 4) + 15, 256, (snowman.c() << 4) + 15);
      amy snowman = this.g.a(snowman.b(), snowman.c());
      snowman.a(snowman.a(), snowman.d(), snowman.e());
      this.g.b(snowman.b() << 4, 0, snowman.c() << 4, (snowman.b() << 4) + 15, 256, (snowman.c() << 4) + 15);
      if (!snowman.e() || !(this.g.t instanceof ano)) {
         snowman.l();
      }
   }

   @Override
   public void a(fv var1) {
      fh.a(snowman, this, this.f);
      this.g.b(snowman.b(), snowman.a());
   }

   @Override
   public void a(gh var1) {
      this.c.a(snowman.a());
   }

   @Override
   public void a(eu var1) {
      this.f.a(null);
      if (this.e != null) {
         if (this.e instanceof awr) {
            this.f.a(new DisconnectedRealmsScreen(((awr)this.e).a(), "disconnect.lost", snowman).getProxy());
         } else {
            this.f.a(new axh(this.e, "disconnect.lost", snowman));
         }
      } else {
         this.f.a(new axh(new azh(new aya()), "disconnect.lost", snowman));
      }
   }

   public void a(ff var1) {
      this.c.a(snowman);
   }

   @Override
   public void a(hy var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.a());
      pr snowmanx = (pr)this.g.a(snowman.b());
      if (snowmanx == null) {
         snowmanx = this.f.h;
      }

      if (snowman != null) {
         if (snowman instanceof pp) {
            this.g.a(snowman, "random.orb", 0.2F, ((this.k.nextFloat() - this.k.nextFloat()) * 0.7F + 1.0F) * 2.0F);
         } else {
            this.g.a(snowman, "random.pop", 0.2F, ((this.k.nextFloat() - this.k.nextFloat()) * 0.7F + 1.0F) * 2.0F);
         }

         this.f.j.a(new bdw(this.g, snowman, snowmanx, 0.5F));
         this.g.e(snowman.a());
      }
   }

   @Override
   public void a(fy var1) {
      fh.a(snowman, this, this.f);
      if (snowman.c() == 2) {
         this.f.q.a(snowman.a(), false);
      } else {
         this.f.q.d().a(snowman.a());
      }
   }

   @Override
   public void a(fq var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.a());
      if (snowman != null) {
         if (snowman.b() == 0) {
            pr snowmanx = (pr)snowman;
            snowmanx.bw();
         } else if (snowman.b() == 1) {
            snowman.ar();
         } else if (snowman.b() == 2) {
            wn snowmanx = (wn)snowman;
            snowmanx.a(false, false, false);
         } else if (snowman.b() == 4) {
            this.f.j.a(snowman, cy.j);
         } else if (snowman.b() == 5) {
            this.f.j.a(snowman, cy.k);
         }
      }
   }

   @Override
   public void a(ha var1) {
      fh.a(snowman, this, this.f);
      snowman.a(this.g).a(snowman.a());
   }

   @Override
   public void a(fn var1) {
      fh.a(snowman, this, this.f);
      double snowman = snowman.d() / 32.0;
      double snowmanx = snowman.e() / 32.0;
      double snowmanxx = snowman.f() / 32.0;
      float snowmanxxx = snowman.j() * 360 / 256.0F;
      float snowmanxxxx = snowman.k() * 360 / 256.0F;
      pr snowmanxxxxx = (pr)pm.a(snowman.c(), this.f.f);
      snowmanxxxxx.bW = snowman.d();
      snowmanxxxxx.bX = snowman.e();
      snowmanxxxxx.bY = snowman.f();
      snowmanxxxxx.aI = snowmanxxxxx.aK = snowman.l() * 360 / 256.0F;
      pk[] snowmanxxxxxx = snowmanxxxxx.aB();
      if (snowmanxxxxxx != null) {
         int snowmanxxxxxxx = snowman.b() - snowmanxxxxx.F();

         for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxxxxxx.length; snowmanxxxxxxxx++) {
            snowmanxxxxxx[snowmanxxxxxxxx].d(snowmanxxxxxx[snowmanxxxxxxxx].F() + snowmanxxxxxxx);
         }
      }

      snowmanxxxxx.d(snowman.b());
      snowmanxxxxx.a(snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx);
      snowmanxxxxx.v = snowman.g() / 8000.0F;
      snowmanxxxxx.w = snowman.h() / 8000.0F;
      snowmanxxxxx.x = snowman.i() / 8000.0F;
      this.g.a(snowman.b(), snowmanxxxxx);
      List<pz.a> snowmanxxxxxxx = snowman.a();
      if (snowmanxxxxxxx != null) {
         snowmanxxxxx.H().a(snowmanxxxxxxx);
      }
   }

   @Override
   public void a(hu var1) {
      fh.a(snowman, this, this.f);
      this.f.f.a(snowman.a());
      this.f.f.b(snowman.b());
   }

   @Override
   public void a(ht var1) {
      fh.a(snowman, this, this.f);
      this.f.h.a(snowman.a(), true);
      this.f.f.P().a(snowman.a());
   }

   @Override
   public void a(hl var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.b());
      pk snowmanx = this.g.a(snowman.c());
      if (snowman.a() == 0) {
         boolean snowmanxx = false;
         if (snowman.b() == this.f.h.F()) {
            snowman = this.f.h;
            if (snowmanx instanceof ux) {
               ((ux)snowmanx).a(false);
            }

            snowmanxx = snowman.m == null && snowmanx != null;
         } else if (snowmanx instanceof ux) {
            ((ux)snowmanx).a(true);
         }

         if (snowman == null) {
            return;
         }

         snowman.a(snowmanx);
         if (snowmanxx) {
            avh snowmanxxx = this.f.t;
            this.f.q.a(bnq.a("mount.onboard", avh.c(snowmanxxx.ad.i())), false);
         }
      } else if (snowman.a() == 1 && snowman instanceof ps) {
         if (snowmanx != null) {
            ((ps)snowman).a(snowmanx, false);
         } else {
            ((ps)snowman).a(false, false);
         }
      }
   }

   @Override
   public void a(gi var1) {
      fh.a(snowman, this, this.f);
      pk snowman = snowman.a(this.g);
      if (snowman != null) {
         if (snowman.a() == 21) {
            this.f.W().a(new bpc((vt)snowman));
         } else {
            snowman.a(snowman.a());
         }
      }
   }

   @Override
   public void a(hp var1) {
      fh.a(snowman, this, this.f);
      this.f.h.n(snowman.a());
      this.f.h.cl().a(snowman.b());
      this.f.h.cl().b(snowman.c());
   }

   @Override
   public void a(ho var1) {
      fh.a(snowman, this, this.f);
      this.f.h.a(snowman.a(), snowman.b(), snowman.c());
   }

   @Override
   public void a(he var1) {
      fh.a(snowman, this, this.f);
      if (snowman.a() != this.f.h.am) {
         this.h = false;
         auo snowman = this.g.Z();
         this.g = new bdb(this, new adp(0L, snowman.c(), false, this.f.f.P().t(), snowman.d()), snowman.a(), snowman.b(), this.f.A);
         this.g.a(snowman);
         this.f.a(this.g);
         this.f.h.am = snowman.a();
         this.f.a(new axs(this));
      }

      this.f.a(snowman.a());
      this.f.c.a(snowman.c());
   }

   @Override
   public void a(gk var1) {
      fh.a(snowman, this, this.f);
      adi snowman = new adi(this.f.f, null, snowman.d(), snowman.e(), snowman.f(), snowman.g(), snowman.h());
      snowman.a(true);
      this.f.h.v = this.f.h.v + snowman.a();
      this.f.h.w = this.f.h.w + snowman.b();
      this.f.h.x = this.f.h.x + snowman.c();
   }

   @Override
   public void a(gc var1) {
      fh.a(snowman, this, this.f);
      bew snowman = this.f.h;
      if ("minecraft:container".equals(snowman.b())) {
         snowman.a(new oq(snowman.c(), snowman.d()));
         snowman.bk.d = snowman.a();
      } else if ("minecraft:villager".equals(snowman.b())) {
         snowman.a(new wg(snowman, snowman.c()));
         snowman.bk.d = snowman.a();
      } else if ("EntityHorse".equals(snowman.b())) {
         pk snowmanx = this.g.a(snowman.e());
         if (snowmanx instanceof tp) {
            snowman.a((tp)snowmanx, new xj(snowman.c(), snowman.d()));
            snowman.bk.d = snowman.a();
         }
      } else if (!snowman.f()) {
         snowman.a(new bey(snowman.b(), snowman.c()));
         snowman.bk.d = snowman.a();
      } else {
         bez snowmanx = new bez(snowman.b(), snowman.c(), snowman.d());
         snowman.a((og)snowmanx);
         snowman.bk.d = snowman.a();
      }
   }

   @Override
   public void a(gf var1) {
      fh.a(snowman, this, this.f);
      wn snowman = this.f.h;
      if (snowman.a() == -1) {
         snowman.bi.b(snowman.c());
      } else {
         boolean snowmanx = false;
         if (this.f.m instanceof ayu) {
            ayu snowmanxx = (ayu)this.f.m;
            snowmanx = snowmanxx.f() != yz.m.a();
         }

         if (snowman.a() == 0 && snowman.b() >= 36 && snowman.b() < 45) {
            zx snowmanxx = snowman.bj.a(snowman.b()).d();
            if (snowman.c() != null && (snowmanxx == null || snowmanxx.b < snowman.c().b)) {
               snowman.c().c = 5;
            }

            snowman.bj.a(snowman.b(), snowman.c());
         } else if (snowman.a() == snowman.bk.d && (snowman.a() != 0 || !snowmanx)) {
            snowman.bk.a(snowman.b(), snowman.c());
         }
      }
   }

   @Override
   public void a(ga var1) {
      fh.a(snowman, this, this.f);
      xi snowman = null;
      wn snowmanx = this.f.h;
      if (snowman.a() == 0) {
         snowman = snowmanx.bj;
      } else if (snowman.a() == snowmanx.bk.d) {
         snowman = snowmanx.bk;
      }

      if (snowman != null && !snowman.c()) {
         this.a(new ii(snowman.a(), snowman.b(), true));
      }
   }

   @Override
   public void a(gd var1) {
      fh.a(snowman, this, this.f);
      wn snowman = this.f.h;
      if (snowman.a() == 0) {
         snowman.bj.a(snowman.b());
      } else if (snowman.a() == snowman.bk.d) {
         snowman.bk.a(snowman.b());
      }
   }

   @Override
   public void a(gw var1) {
      fh.a(snowman, this, this.f);
      akw snowman = this.g.s(snowman.a());
      if (!(snowman instanceof aln)) {
         snowman = new aln();
         snowman.a(this.g);
         snowman.a(snowman.a());
      }

      this.f.h.a((aln)snowman);
   }

   @Override
   public void a(hw var1) {
      fh.a(snowman, this, this.f);
      boolean snowman = false;
      if (this.f.f.e(snowman.a())) {
         akw snowmanx = this.f.f.s(snowman.a());
         if (snowmanx instanceof aln) {
            aln snowmanxx = (aln)snowmanx;
            if (snowmanxx.b()) {
               System.arraycopy(snowman.b(), 0, snowmanxx.a, 0, 4);
               snowmanxx.p_();
            }

            snowman = true;
         }
      }

      if (!snowman && this.f.h != null) {
         this.f.h.a(new fa("Unable to locate sign at " + snowman.a().n() + ", " + snowman.a().o() + ", " + snowman.a().p()));
      }
   }

   @Override
   public void a(ft var1) {
      fh.a(snowman, this, this.f);
      if (this.f.f.e(snowman.a())) {
         akw snowman = this.f.f.s(snowman.a());
         int snowmanx = snowman.b();
         if (snowmanx == 1 && snowman instanceof all
            || snowmanx == 2 && snowman instanceof akz
            || snowmanx == 3 && snowman instanceof akv
            || snowmanx == 4 && snowman instanceof alo
            || snowmanx == 5 && snowman instanceof alg
            || snowmanx == 6 && snowman instanceof aku) {
            snowman.a(snowman.c());
         }
      }
   }

   @Override
   public void a(ge var1) {
      fh.a(snowman, this, this.f);
      wn snowman = this.f.h;
      if (snowman.bk != null && snowman.bk.d == snowman.a()) {
         snowman.bk.b(snowman.b(), snowman.c());
      }
   }

   @Override
   public void a(hn var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.b());
      if (snowman != null) {
         snowman.c(snowman.c(), snowman.a());
      }
   }

   @Override
   public void a(gb var1) {
      fh.a(snowman, this, this.f);
      this.f.h.q();
   }

   @Override
   public void a(fu var1) {
      fh.a(snowman, this, this.f);
      this.f.f.c(snowman.a(), snowman.d(), snowman.b(), snowman.c());
   }

   @Override
   public void a(fs var1) {
      fh.a(snowman, this, this.f);
      this.f.f.c(snowman.a(), snowman.b(), snowman.c());
   }

   @Override
   public void a(gp var1) {
      fh.a(snowman, this, this.f);

      for (int snowman = 0; snowman < snowman.a(); snowman++) {
         int snowmanx = snowman.a(snowman);
         int snowmanxx = snowman.b(snowman);
         this.g.b(snowmanx, snowmanxx, true);
         this.g.a(snowmanx << 4, 0, snowmanxx << 4, (snowmanx << 4) + 15, 256, (snowmanxx << 4) + 15);
         amy snowmanxxx = this.g.a(snowmanx, snowmanxx);
         snowmanxxx.a(snowman.c(snowman), snowman.d(snowman), true);
         this.g.b(snowmanx << 4, 0, snowmanxx << 4, (snowmanx << 4) + 15, 256, (snowmanxx << 4) + 15);
         if (!(this.g.t instanceof ano)) {
            snowmanxxx.l();
         }
      }
   }

   @Override
   public void a(gm var1) {
      fh.a(snowman, this, this.f);
      wn snowman = this.f.h;
      int snowmanx = snowman.a();
      float snowmanxx = snowman.b();
      int snowmanxxx = ns.d(snowmanxx + 0.5F);
      if (snowmanx >= 0 && snowmanx < gm.a.length && gm.a[snowmanx] != null) {
         snowman.b(new fb(gm.a[snowmanx]));
      }

      if (snowmanx == 1) {
         this.g.P().b(true);
         this.g.k(0.0F);
      } else if (snowmanx == 2) {
         this.g.P().b(false);
         this.g.k(1.0F);
      } else if (snowmanx == 3) {
         this.f.c.a(adp.a.a(snowmanxxx));
      } else if (snowmanx == 4) {
         this.f.a(new ayc());
      } else if (snowmanx == 5) {
         avh snowmanxxxx = this.f.t;
         if (snowmanxx == 0.0F) {
            this.f.a(new axf());
         } else if (snowmanxx == 101.0F) {
            this.f.q.d().a(new fb("demo.help.movement", avh.c(snowmanxxxx.Y.i()), avh.c(snowmanxxxx.Z.i()), avh.c(snowmanxxxx.aa.i()), avh.c(snowmanxxxx.ab.i())));
         } else if (snowmanxx == 102.0F) {
            this.f.q.d().a(new fb("demo.help.jump", avh.c(snowmanxxxx.ac.i())));
         } else if (snowmanxx == 103.0F) {
            this.f.q.d().a(new fb("demo.help.inventory", avh.c(snowmanxxxx.af.i())));
         }
      } else if (snowmanx == 6) {
         this.g.a(snowman.s, snowman.t + snowman.aS(), snowman.u, "random.successful_hit", 0.18F, 0.45F, false);
      } else if (snowmanx == 7) {
         this.g.k(snowmanxx);
      } else if (snowmanx == 8) {
         this.g.i(snowmanxx);
      } else if (snowmanx == 10) {
         this.g.a(cy.P, snowman.s, snowman.t, snowman.u, 0.0, 0.0, 0.0, new int[0]);
         this.g.a(snowman.s, snowman.t, snowman.u, "mob.guardian.curse", 1.0F, 1.0F, false);
      }
   }

   @Override
   public void a(gu var1) {
      fh.a(snowman, this, this.f);
      atg snowman = aab.a(snowman.a(), this.f.f);
      snowman.a(snowman);
      this.f.o.k().a(snowman);
   }

   @Override
   public void a(gq var1) {
      fh.a(snowman, this, this.f);
      if (snowman.a()) {
         this.f.f.a(snowman.b(), snowman.d(), snowman.c());
      } else {
         this.f.f.b(snowman.b(), snowman.d(), snowman.c());
      }
   }

   @Override
   public void a(fr var1) {
      fh.a(snowman, this, this.f);
      boolean snowman = false;

      for (Entry<mw, Integer> snowmanx : snowman.a().entrySet()) {
         mw snowmanxx = snowmanx.getKey();
         int snowmanxxx = snowmanx.getValue();
         if (snowmanxx.d() && snowmanxxx > 0) {
            if (this.j && this.f.h.x().a(snowmanxx) == 0) {
               mq snowmanxxxx = (mq)snowmanxx;
               this.f.p.a(snowmanxxxx);
               this.f.Y().a(new bqe(snowmanxxxx), 0L);
               if (snowmanxx == mr.f) {
                  this.f.t.I = false;
                  this.f.t.b();
               }
            }

            snowman = true;
         }

         this.f.h.x().a(this.f.h, snowmanxx, snowmanxxx);
      }

      if (!this.j && !snowman && this.f.t.I) {
         this.f.p.b(mr.f);
      }

      this.j = true;
      if (this.f.m instanceof ayg) {
         ((ayg)this.f.m).a();
      }
   }

   @Override
   public void a(ib var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.b());
      if (snowman instanceof pr) {
         pf snowmanx = new pf(snowman.c(), snowman.e(), snowman.d(), false, snowman.f());
         snowmanx.b(snowman.a());
         ((pr)snowman).c(snowmanx);
      }
   }

   @Override
   public void a(gy var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.c);
      pr snowmanx = snowman instanceof pr ? (pr)snowman : null;
      if (snowman.a == gy.a.b) {
         long snowmanxx = 1000 * snowman.d / 20;
         bqf snowmanxxx = new bqf(this.f.h, snowmanx);
         this.f.Y().a(snowmanxxx, 0L - snowmanxx, 0L);
      } else if (snowman.a == gy.a.c) {
         pk snowmanxx = this.g.a(snowman.b);
         if (snowmanxx instanceof wn) {
            bqg snowmanxxx = new bqg((wn)snowmanxx, snowmanx);
            snowmanxxx.a(snowman.e);
            this.f.Y().a(snowmanxxx, 0L);
         }
      }
   }

   @Override
   public void a(fw var1) {
      fh.a(snowman, this, this.f);
      this.f.f.P().a(snowman.b());
      this.f.f.P().e(snowman.a());
   }

   @Override
   public void a(hh var1) {
      fh.a(snowman, this, this.f);
      pk snowman = snowman.a(this.g);
      if (snowman != null) {
         this.f.a(snowman);
      }
   }

   @Override
   public void a(hg var1) {
      fh.a(snowman, this, this.f);
      snowman.a(this.g.af());
   }

   @Override
   public void a(hv var1) {
      fh.a(snowman, this, this.f);
      hv.a snowman = snowman.a();
      String snowmanx = null;
      String snowmanxx = null;
      String snowmanxxx = snowman.b() != null ? snowman.b().d() : "";
      switch (snowman) {
         case a:
            snowmanx = snowmanxxx;
            break;
         case b:
            snowmanxx = snowmanxxx;
            break;
         case e:
            this.f.q.a("", "", -1, -1, -1);
            this.f.q.a();
            return;
      }

      this.f.q.a(snowmanx, snowmanxx, snowman.c(), snowman.d(), snowman.e());
   }

   @Override
   public void a(gl var1) {
      if (!this.c.c()) {
         this.c.a(snowman.a());
      }
   }

   @Override
   public void a(hx var1) {
      this.f.q.h().b(snowman.a().d().length() == 0 ? null : snowman.a());
      this.f.q.h().a(snowman.b().d().length() == 0 ? null : snowman.b());
   }

   @Override
   public void a(hc var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.a());
      if (snowman instanceof pr) {
         ((pr)snowman).l(snowman.b());
      }
   }

   @Override
   public void a(gz var1) {
      fh.a(snowman, this, this.f);

      for (gz.b snowman : snowman.a()) {
         if (snowman.b() == gz.a.e) {
            this.i.remove(snowman.a().getId());
         } else {
            bdc snowmanx = this.i.get(snowman.a().getId());
            if (snowman.b() == gz.a.a) {
               snowmanx = new bdc(snowman);
               this.i.put(snowmanx.a().getId(), snowmanx);
            }

            if (snowmanx != null) {
               switch (snowman.b()) {
                  case a:
                     snowmanx.a(snowman.c());
                     snowmanx.a(snowman.b());
                     break;
                  case b:
                     snowmanx.a(snowman.c());
                     break;
                  case c:
                     snowmanx.a(snowman.b());
                     break;
                  case d:
                     snowmanx.a(snowman.d());
               }
            }
         }
      }
   }

   @Override
   public void a(gn var1) {
      this.a(new io(snowman.a()));
   }

   @Override
   public void a(gx var1) {
      fh.a(snowman, this, this.f);
      wn snowman = this.f.h;
      snowman.bA.b = snowman.b();
      snowman.bA.d = snowman.d();
      snowman.bA.a = snowman.a();
      snowman.bA.c = snowman.c();
      snowman.bA.a(snowman.e());
      snowman.bA.b(snowman.f());
   }

   @Override
   public void a(fx var1) {
      fh.a(snowman, this, this.f);
      String[] snowman = snowman.a();
      if (this.f.m instanceof awv) {
         awv snowmanx = (awv)this.f.m;
         snowmanx.a(snowman);
      }
   }

   @Override
   public void a(gs var1) {
      fh.a(snowman, this, this.f);
      this.f.f.a(snowman.b(), snowman.c(), snowman.d(), snowman.a(), snowman.e(), snowman.f(), false);
   }

   @Override
   public void a(hd var1) {
      final String snowman = snowman.a();
      final String snowmanx = snowman.b();
      if (snowman.startsWith("level://")) {
         String snowmanxx = snowman.substring("level://".length());
         File snowmanxxx = new File(this.f.v, "saves");
         File snowmanxxxx = new File(snowmanxxx, snowmanxx);
         if (snowmanxxxx.isFile()) {
            this.c.a(new iu(snowmanx, iu.a.d));
            Futures.addCallback(this.f.R().a(snowmanxxxx), new FutureCallback<Object>() {
               public void onSuccess(Object var1) {
                  bcy.this.c.a(new iu(snowman, iu.a.a));
               }

               public void onFailure(Throwable var1) {
                  bcy.this.c.a(new iu(snowman, iu.a.c));
               }
            });
         } else {
            this.c.a(new iu(snowmanx, iu.a.c));
         }
      } else {
         if (this.f.D() != null && this.f.D().b() == bde.a.a) {
            this.c.a(new iu(snowmanx, iu.a.d));
            Futures.addCallback(this.f.R().a(snowman, snowmanx), new FutureCallback<Object>() {
               public void onSuccess(Object var1) {
                  bcy.this.c.a(new iu(snowman, iu.a.a));
               }

               public void onFailure(Throwable var1) {
                  bcy.this.c.a(new iu(snowman, iu.a.c));
               }
            });
         } else if (this.f.D() != null && this.f.D().b() != bde.a.c) {
            this.c.a(new iu(snowmanx, iu.a.b));
         } else {
            this.f.a(new Runnable() {
               @Override
               public void run() {
                  bcy.this.f.a(new awy(new awx() {
                     @Override
                     public void a(boolean var1, int var2x) {
                        bcy.this.f = ave.A();
                        if (snowman) {
                           if (bcy.this.f.D() != null) {
                              bcy.this.f.D().a(bde.a.a);
                           }

                           bcy.this.c.a(new iu(snowman, iu.a.d));
                           Futures.addCallback(bcy.this.f.R().a(snowman, snowman), new FutureCallback<Object>() {
                              public void onSuccess(Object var1) {
                                 bcy.this.c.a(new iu(snowman, iu.a.a));
                              }

                              public void onFailure(Throwable var1) {
                                 bcy.this.c.a(new iu(snowman, iu.a.c));
                              }
                           });
                        } else {
                           if (bcy.this.f.D() != null) {
                              bcy.this.f.D().a(bde.a.b);
                           }

                           bcy.this.c.a(new iu(snowman, iu.a.b));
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
      fh.a(snowman, this, this.f);
      pk snowman = snowman.a(this.g);
      if (snowman != null) {
         snowman.g(snowman.a());
      }
   }

   @Override
   public void a(gg var1) {
      fh.a(snowman, this, this.f);
      if ("MC|TrList".equals(snowman.a())) {
         em snowman = snowman.b();

         try {
            int snowmanx = snowman.readInt();
            axu snowmanxx = this.f.m;
            if (snowmanxx != null && snowmanxx instanceof azd && snowmanx == this.f.h.bk.d) {
               acy snowmanxxx = ((azd)snowmanxx).a();
               ada snowmanxxxx = ada.b(snowman);
               snowmanxxx.a(snowmanxxxx);
            }
         } catch (IOException var10) {
            b.error("Couldn't load trade info", var10);
         } finally {
            snowman.release();
         }
      } else if ("MC|Brand".equals(snowman.a())) {
         this.f.h.f(snowman.b().c(32767));
      } else if ("MC|BOpen".equals(snowman.a())) {
         zx snowman = this.f.h.bZ();
         if (snowman != null && snowman.b() == zy.bN) {
            this.f.a(new ayo(this.f.h, snowman, false));
         }
      }
   }

   @Override
   public void a(hq var1) {
      fh.a(snowman, this, this.f);
      auo snowman = this.g.Z();
      if (snowman.c() == 0) {
         auk snowmanx = snowman.a(snowman.a(), auu.b);
         snowmanx.a(snowman.b());
         snowmanx.a(snowman.d());
      } else {
         auk snowmanx = snowman.b(snowman.a());
         if (snowman.c() == 1) {
            snowman.k(snowmanx);
         } else if (snowman.c() == 2) {
            snowmanx.a(snowman.b());
            snowmanx.a(snowman.d());
         }
      }
   }

   @Override
   public void a(hs var1) {
      fh.a(snowman, this, this.f);
      auo snowman = this.g.Z();
      auk snowmanx = snowman.b(snowman.b());
      if (snowman.d() == hs.a.a) {
         aum snowmanxx = snowman.c(snowman.a(), snowmanx);
         snowmanxx.c(snowman.c());
      } else if (snowman.d() == hs.a.b) {
         if (nx.b(snowman.b())) {
            snowman.d(snowman.a(), null);
         } else if (snowmanx != null) {
            snowman.d(snowman.a(), snowmanx);
         }
      }
   }

   @Override
   public void a(hj var1) {
      fh.a(snowman, this, this.f);
      auo snowman = this.g.Z();
      if (snowman.b().length() == 0) {
         snowman.a(snowman.a(), null);
      } else {
         auk snowmanx = snowman.b(snowman.b());
         snowman.a(snowman.a(), snowmanx);
      }
   }

   @Override
   public void a(hr var1) {
      fh.a(snowman, this, this.f);
      auo snowman = this.g.Z();
      aul snowmanx;
      if (snowman.f() == 0) {
         snowmanx = snowman.e(snowman.a());
      } else {
         snowmanx = snowman.d(snowman.a());
      }

      if (snowman.f() == 0 || snowman.f() == 2) {
         snowmanx.a(snowman.b());
         snowmanx.b(snowman.c());
         snowmanx.c(snowman.d());
         snowmanx.a(a.a(snowman.h()));
         snowmanx.a(snowman.g());
         auq.a snowmanxx = auq.a.a(snowman.i());
         if (snowmanxx != null) {
            snowmanx.a(snowmanxx);
         }
      }

      if (snowman.f() == 0 || snowman.f() == 3) {
         for (String snowmanxx : snowman.e()) {
            snowman.a(snowmanxx, snowman.a());
         }
      }

      if (snowman.f() == 4) {
         for (String snowmanxx : snowman.e()) {
            snowman.a(snowmanxx, snowmanx);
         }
      }

      if (snowman.f() == 1) {
         snowman.d(snowmanx);
      }
   }

   @Override
   public void a(gr var1) {
      fh.a(snowman, this, this.f);
      if (snowman.j() == 0) {
         double snowman = snowman.i() * snowman.f();
         double snowmanx = snowman.i() * snowman.g();
         double snowmanxx = snowman.i() * snowman.h();

         try {
            this.g.a(snowman.a(), snowman.b(), snowman.c(), snowman.d(), snowman.e(), snowman, snowmanx, snowmanxx, snowman.k());
         } catch (Throwable var17) {
            b.warn("Could not spawn particle effect " + snowman.a());
         }
      } else {
         for (int snowman = 0; snowman < snowman.j(); snowman++) {
            double snowmanx = this.k.nextGaussian() * snowman.f();
            double snowmanxx = this.k.nextGaussian() * snowman.g();
            double snowmanxxx = this.k.nextGaussian() * snowman.h();
            double snowmanxxxx = this.k.nextGaussian() * snowman.i();
            double snowmanxxxxx = this.k.nextGaussian() * snowman.i();
            double snowmanxxxxxx = this.k.nextGaussian() * snowman.i();

            try {
               this.g.a(snowman.a(), snowman.b(), snowman.c() + snowmanx, snowman.d() + snowmanxx, snowman.e() + snowmanxxx, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowman.k());
            } catch (Throwable var16) {
               b.warn("Could not spawn particle effect " + snowman.a());
               return;
            }
         }
      }
   }

   @Override
   public void a(ia var1) {
      fh.a(snowman, this, this.f);
      pk snowman = this.g.a(snowman.a());
      if (snowman != null) {
         if (!(snowman instanceof pr)) {
            throw new IllegalStateException("Server tried to update attributes of a non-living entity (actually: " + snowman + ")");
         } else {
            qf snowmanx = ((pr)snowman).by();

            for (ia.a snowmanxx : snowman.b()) {
               qc snowmanxxx = snowmanx.a(snowmanxx.a());
               if (snowmanxxx == null) {
                  snowmanxxx = snowmanx.b(new qj(null, snowmanxx.a(), 0.0, Double.MIN_NORMAL, Double.MAX_VALUE));
               }

               snowmanxxx.a(snowmanxx.b());
               snowmanxxx.d();

               for (qd snowmanxxxx : snowmanxx.c()) {
                  snowmanxxx.b(snowmanxxxx);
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
      return this.i.get(snowman);
   }

   public bdc a(String var1) {
      for (bdc snowman : this.i.values()) {
         if (snowman.a().getName().equals(snowman)) {
            return snowman;
         }
      }

      return null;
   }

   public GameProfile e() {
      return this.d;
   }
}
