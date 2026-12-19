import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.List;
import java.util.Random;

public class avo extends avp {
   private static final jy f = new jy("textures/misc/vignette.png");
   private static final jy g = new jy("textures/gui/widgets.png");
   private static final jy h = new jy("textures/misc/pumpkinblur.png");
   private final Random i = new Random();
   private final ave j;
   private final bjh k;
   private final avt l;
   private final awk m;
   private int n;
   private String o = "";
   private int p;
   private boolean q;
   public float a = 1.0F;
   private int r;
   private zx s;
   private final avv t;
   private final awm u;
   private final awh v;
   private int w;
   private String x = "";
   private String y = "";
   private int z;
   private int A;
   private int B;
   private int C = 0;
   private int D = 0;
   private long E = 0L;
   private long F = 0L;

   public avo(ave var1) {
      this.j = snowman;
      this.k = snowman.ag();
      this.t = new avv(snowman);
      this.u = new awm(snowman);
      this.l = new avt(snowman);
      this.m = new awk(snowman);
      this.v = new awh(snowman, this);
      this.a();
   }

   public void a() {
      this.z = 10;
      this.A = 70;
      this.B = 20;
   }

   public void a(float var1) {
      avr snowman = new avr(this.j);
      int snowmanx = snowman.a();
      int snowmanxx = snowman.b();
      this.j.o.j();
      bfl.l();
      if (ave.w()) {
         this.a(this.j.h.c(snowman), snowman);
      } else {
         bfl.a(770, 771, 1, 0);
      }

      zx snowmanxxx = this.j.h.bi.e(3);
      if (this.j.t.aB == 0 && snowmanxxx != null && snowmanxxx.b() == zw.a(afi.aU)) {
         this.e(snowman);
      }

      if (!this.j.h.a(pe.k)) {
         float snowmanxxxx = this.j.h.bI + (this.j.h.bH - this.j.h.bI) * snowman;
         if (snowmanxxxx > 0.0F) {
            this.b(snowmanxxxx, snowman);
         }
      }

      if (this.j.c.a()) {
         this.u.a(snowman, snowman);
      } else {
         this.a(snowman, snowman);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(d);
      bfl.l();
      if (this.b()) {
         bfl.a(775, 769, 1, 0);
         bfl.d();
         this.b(snowmanx / 2 - 7, snowmanxx / 2 - 7, 0, 0, 16, 16);
      }

      bfl.a(770, 771, 1, 0);
      this.j.A.a("bossHealth");
      this.j();
      this.j.A.b();
      if (this.j.c.b()) {
         this.d(snowman);
      }

      bfl.k();
      if (this.j.h.cg() > 0) {
         this.j.A.a("sleep");
         bfl.i();
         bfl.c();
         int snowmanxxxx = this.j.h.cg();
         float snowmanxxxxx = snowmanxxxx / 100.0F;
         if (snowmanxxxxx > 1.0F) {
            snowmanxxxxx = 1.0F - (snowmanxxxx - 100) / 10.0F;
         }

         int snowmanxxxxxx = (int)(220.0F * snowmanxxxxx) << 24 | 1052704;
         a(0, 0, snowmanx, snowmanxx, snowmanxxxxxx);
         bfl.d();
         bfl.j();
         this.j.A.b();
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int snowmanxxxx = snowmanx / 2 - 91;
      if (this.j.h.y()) {
         this.a(snowman, snowmanxxxx);
      } else if (this.j.c.f()) {
         this.b(snowman, snowmanxxxx);
      }

      if (this.j.t.D && !this.j.c.a()) {
         this.a(snowman);
      } else if (this.j.h.v()) {
         this.u.a(snowman);
      }

      if (this.j.t()) {
         this.b(snowman);
      }

      if (this.j.t.aC) {
         this.t.a(snowman);
      }

      if (this.p > 0) {
         this.j.A.a("overlayMessage");
         float snowmanxxxxx = this.p - snowman;
         int snowmanxxxxxx = (int)(snowmanxxxxx * 255.0F / 20.0F);
         if (snowmanxxxxxx > 255) {
            snowmanxxxxxx = 255;
         }

         if (snowmanxxxxxx > 8) {
            bfl.E();
            bfl.b((float)(snowmanx / 2), (float)(snowmanxx - 68), 0.0F);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            int snowmanxxxxxxx = 16777215;
            if (this.q) {
               snowmanxxxxxxx = ns.c(snowmanxxxxx / 50.0F, 0.7F, 0.6F) & 16777215;
            }

            this.f().a(this.o, -this.f().a(this.o) / 2, -4, snowmanxxxxxxx + (snowmanxxxxxx << 24 & 0xFF000000));
            bfl.k();
            bfl.F();
         }

         this.j.A.b();
      }

      if (this.w > 0) {
         this.j.A.a("titleAndSubtitle");
         float snowmanxxxxxxx = this.w - snowman;
         int snowmanxxxxxxxx = 255;
         if (this.w > this.B + this.A) {
            float snowmanxxxxxxxxx = this.z + this.A + this.B - snowmanxxxxxxx;
            snowmanxxxxxxxx = (int)(snowmanxxxxxxxxx * 255.0F / this.z);
         }

         if (this.w <= this.B) {
            snowmanxxxxxxxx = (int)(snowmanxxxxxxx * 255.0F / this.B);
         }

         snowmanxxxxxxxx = ns.a(snowmanxxxxxxxx, 0, 255);
         if (snowmanxxxxxxxx > 8) {
            bfl.E();
            bfl.b((float)(snowmanx / 2), (float)(snowmanxx / 2), 0.0F);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.E();
            bfl.a(4.0F, 4.0F, 4.0F);
            int snowmanxxxxxxxxx = snowmanxxxxxxxx << 24 & 0xFF000000;
            this.f().a(this.x, -this.f().a(this.x) / 2, -10.0F, 16777215 | snowmanxxxxxxxxx, true);
            bfl.F();
            bfl.E();
            bfl.a(2.0F, 2.0F, 2.0F);
            this.f().a(this.y, -this.f().a(this.y) / 2, 5.0F, 16777215 | snowmanxxxxxxxxx, true);
            bfl.F();
            bfl.k();
            bfl.F();
         }

         this.j.A.b();
      }

      auo snowmanxxxxxxxxx = this.j.f.Z();
      auk snowmanxxxxxxxxxx = null;
      aul snowmanxxxxxxxxxxx = snowmanxxxxxxxxx.h(this.j.h.e_());
      if (snowmanxxxxxxxxxxx != null) {
         int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxxx.l().b();
         if (snowmanxxxxxxxxxxxx >= 0) {
            snowmanxxxxxxxxxx = snowmanxxxxxxxxx.a(3 + snowmanxxxxxxxxxxxx);
         }
      }

      auk snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx != null ? snowmanxxxxxxxxxx : snowmanxxxxxxxxx.a(1);
      if (snowmanxxxxxxxxxxxx != null) {
         this.a(snowmanxxxxxxxxxxxx, snowman);
      }

      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.c();
      bfl.E();
      bfl.b(0.0F, (float)(snowmanxx - 48), 0.0F);
      this.j.A.a("chat");
      this.l.a(this.n);
      this.j.A.b();
      bfl.F();
      snowmanxxxxxxxxxxxx = snowmanxxxxxxxxx.a(0);
      if (!this.j.t.al.d() || this.j.E() && this.j.h.a.d().size() <= 1 && snowmanxxxxxxxxxxxx == null) {
         this.v.a(false);
      } else {
         this.v.a(true);
         this.v.a(snowmanx, snowmanxxxxxxxxx, snowmanxxxxxxxxxxxx);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.f();
      bfl.d();
   }

   protected void a(avr var1, float var2) {
      if (this.j.ac() instanceof wn) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.j.P().a(g);
         wn snowman = (wn)this.j.ac();
         int snowmanx = snowman.a() / 2;
         float snowmanxx = this.e;
         this.e = -90.0F;
         this.b(snowmanx - 91, snowman.b() - 22, 0, 0, 182, 22);
         this.b(snowmanx - 91 - 1 + snowman.bi.c * 20, snowman.b() - 22 - 1, 0, 22, 24, 22);
         this.e = snowmanxx;
         bfl.B();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         avc.c();

         for (int snowmanxxx = 0; snowmanxxx < 9; snowmanxxx++) {
            int snowmanxxxx = snowman.a() / 2 - 90 + snowmanxxx * 20 + 2;
            int snowmanxxxxx = snowman.b() - 16 - 3;
            this.a(snowmanxxx, snowmanxxxx, snowmanxxxxx, snowman, snowman);
         }

         avc.a();
         bfl.C();
         bfl.k();
      }
   }

   public void a(avr var1, int var2) {
      this.j.A.a("jumpBar");
      this.j.P().a(avp.d);
      float snowman = this.j.h.z();
      int snowmanx = 182;
      int snowmanxx = (int)(snowman * (snowmanx + 1));
      int snowmanxxx = snowman.b() - 32 + 3;
      this.b(snowman, snowmanxxx, 0, 84, snowmanx, 5);
      if (snowmanxx > 0) {
         this.b(snowman, snowmanxxx, 0, 89, snowmanxx, 5);
      }

      this.j.A.b();
   }

   public void b(avr var1, int var2) {
      this.j.A.a("expBar");
      this.j.P().a(avp.d);
      int snowman = this.j.h.ck();
      if (snowman > 0) {
         int snowmanx = 182;
         int snowmanxx = (int)(this.j.h.bD * (snowmanx + 1));
         int snowmanxxx = snowman.b() - 32 + 3;
         this.b(snowman, snowmanxxx, 0, 64, snowmanx, 5);
         if (snowmanxx > 0) {
            this.b(snowman, snowmanxxx, 0, 69, snowmanxx, 5);
         }
      }

      this.j.A.b();
      if (this.j.h.bB > 0) {
         this.j.A.a("expLevel");
         int snowmanx = 8453920;
         String snowmanxx = "" + this.j.h.bB;
         int snowmanxxx = (snowman.a() - this.f().a(snowmanxx)) / 2;
         int snowmanxxxx = snowman.b() - 31 - 4;
         int snowmanxxxxx = 0;
         this.f().a(snowmanxx, snowmanxxx + 1, snowmanxxxx, 0);
         this.f().a(snowmanxx, snowmanxxx - 1, snowmanxxxx, 0);
         this.f().a(snowmanxx, snowmanxxx, snowmanxxxx + 1, 0);
         this.f().a(snowmanxx, snowmanxxx, snowmanxxxx - 1, 0);
         this.f().a(snowmanxx, snowmanxxx, snowmanxxxx, snowmanx);
         this.j.A.b();
      }
   }

   public void a(avr var1) {
      this.j.A.a("selectedItemName");
      if (this.r > 0 && this.s != null) {
         String snowman = this.s.q();
         if (this.s.s()) {
            snowman = a.u + snowman;
         }

         int snowmanx = (snowman.a() - this.f().a(snowman)) / 2;
         int snowmanxx = snowman.b() - 59;
         if (!this.j.c.b()) {
            snowmanxx += 14;
         }

         int snowmanxxx = (int)(this.r * 256.0F / 10.0F);
         if (snowmanxxx > 255) {
            snowmanxxx = 255;
         }

         if (snowmanxxx > 0) {
            bfl.E();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            this.f().a(snowman, (float)snowmanx, (float)snowmanxx, 16777215 + (snowmanxxx << 24));
            bfl.k();
            bfl.F();
         }
      }

      this.j.A.b();
   }

   public void b(avr var1) {
      this.j.A.a("demo");
      String snowman = "";
      if (this.j.f.K() >= 120500L) {
         snowman = bnq.a("demo.demoExpired");
      } else {
         snowman = bnq.a("demo.remainingTime", nx.a((int)(120500L - this.j.f.K())));
      }

      int snowmanx = this.f().a(snowman);
      this.f().a(snowman, (float)(snowman.a() - snowmanx - 10), 5.0F, 16777215);
      this.j.A.b();
   }

   protected boolean b() {
      if (this.j.t.aC && !this.j.h.cq() && !this.j.t.w) {
         return false;
      } else if (this.j.c.a()) {
         if (this.j.i != null) {
            return true;
         } else {
            if (this.j.s != null && this.j.s.a == auh.a.b) {
               cj snowman = this.j.s.a();
               if (this.j.f.s(snowman) instanceof og) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return true;
      }
   }

   public void c(avr var1) {
      this.m.a(snowman.a() - 10, 10);
   }

   private void a(auk var1, avr var2) {
      auo snowman = snowman.a();
      Collection<aum> snowmanx = snowman.i(snowman);
      List<aum> snowmanxx = Lists.newArrayList(Iterables.filter(snowmanx, new Predicate<aum>() {
         public boolean a(aum var1) {
            return snowman.e() != null && !snowman.e().startsWith("#");
         }
      }));
      if (snowmanxx.size() > 15) {
         snowmanx = Lists.newArrayList(Iterables.skip(snowmanxx, snowmanx.size() - 15));
      } else {
         snowmanx = snowmanxx;
      }

      int snowmanxxx = this.f().a(snowman.d());

      for (aum snowmanxxxx : snowmanx) {
         aul snowmanxxxxx = snowman.h(snowmanxxxx.e());
         String snowmanxxxxxx = aul.a(snowmanxxxxx, snowmanxxxx.e()) + ": " + a.m + snowmanxxxx.c();
         snowmanxxx = Math.max(snowmanxxx, this.f().a(snowmanxxxxxx));
      }

      int snowmanxxxx = snowmanx.size() * this.f().a;
      int snowmanxxxxx = snowman.b() / 2 + snowmanxxxx / 3;
      int snowmanxxxxxx = 3;
      int snowmanxxxxxxx = snowman.a() - snowmanxxx - snowmanxxxxxx;
      int snowmanxxxxxxxx = 0;

      for (aum snowmanxxxxxxxxx : snowmanx) {
         snowmanxxxxxxxx++;
         aul snowmanxxxxxxxxxx = snowman.h(snowmanxxxxxxxxx.e());
         String snowmanxxxxxxxxxxx = aul.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxx.e());
         String snowmanxxxxxxxxxxxx = a.m + "" + snowmanxxxxxxxxx.c();
         int snowmanxxxxxxxxxxxxx = snowmanxxxxx - snowmanxxxxxxxx * this.f().a;
         int snowmanxxxxxxxxxxxxxx = snowman.a() - snowmanxxxxxx + 2;
         a(snowmanxxxxxxx - 2, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx + this.f().a, 1342177280);
         this.f().a(snowmanxxxxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxxxxxxx, 553648127);
         this.f().a(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxx - this.f().a(snowmanxxxxxxxxxxxx), snowmanxxxxxxxxxxxxx, 553648127);
         if (snowmanxxxxxxxx == snowmanx.size()) {
            String snowmanxxxxxxxxxxxxxxx = snowman.d();
            a(snowmanxxxxxxx - 2, snowmanxxxxxxxxxxxxx - this.f().a - 1, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx - 1, 1610612736);
            a(snowmanxxxxxxx - 2, snowmanxxxxxxxxxxxxx - 1, snowmanxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, 1342177280);
            this.f().a(snowmanxxxxxxxxxxxxxxx, snowmanxxxxxxx + snowmanxxx / 2 - this.f().a(snowmanxxxxxxxxxxxxxxx) / 2, snowmanxxxxxxxxxxxxx - this.f().a, 553648127);
         }
      }
   }

   private void d(avr var1) {
      if (this.j.ac() instanceof wn) {
         wn snowman = (wn)this.j.ac();
         int snowmanx = ns.f(snowman.bn());
         boolean snowmanxx = this.F > this.n && (this.F - this.n) / 3L % 2L == 1L;
         if (snowmanx < this.C && snowman.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 20;
         } else if (snowmanx > this.C && snowman.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 10;
         }

         if (ave.J() - this.E > 1000L) {
            this.C = snowmanx;
            this.D = snowmanx;
            this.E = ave.J();
         }

         this.C = snowmanx;
         int snowmanxxx = this.D;
         this.i.setSeed(this.n * 312871);
         boolean snowmanxxxx = false;
         xg snowmanxxxxx = snowman.cl();
         int snowmanxxxxxx = snowmanxxxxx.a();
         int snowmanxxxxxxx = snowmanxxxxx.b();
         qc snowmanxxxxxxxx = snowman.a(vy.a);
         int snowmanxxxxxxxxx = snowman.a() / 2 - 91;
         int snowmanxxxxxxxxxx = snowman.a() / 2 + 91;
         int snowmanxxxxxxxxxxx = snowman.b() - 39;
         float snowmanxxxxxxxxxxxx = (float)snowmanxxxxxxxx.e();
         float snowmanxxxxxxxxxxxxx = snowman.bN();
         int snowmanxxxxxxxxxxxxxx = ns.f((snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx) / 2.0F / 10.0F);
         int snowmanxxxxxxxxxxxxxxx = Math.max(10 - (snowmanxxxxxxxxxxxxxx - 2), 3);
         int snowmanxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx - (snowmanxxxxxxxxxxxxxx - 1) * snowmanxxxxxxxxxxxxxxx - 10;
         float snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx;
         int snowmanxxxxxxxxxxxxxxxxxx = snowman.br();
         int snowmanxxxxxxxxxxxxxxxxxxx = -1;
         if (snowman.a(pe.l)) {
            snowmanxxxxxxxxxxxxxxxxxxx = this.n % ns.f(snowmanxxxxxxxxxxxx + 5.0F);
         }

         this.j.A.a("armor");

         for (int snowmanxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxx < 10; snowmanxxxxxxxxxxxxxxxxxxxx++) {
            if (snowmanxxxxxxxxxxxxxxxxxx > 0) {
               int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx * 8;
               if (snowmanxxxxxxxxxxxxxxxxxxxx * 2 + 1 < snowmanxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, 34, 9, 9, 9);
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxx * 2 + 1 == snowmanxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, 25, 9, 9, 9);
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxx * 2 + 1 > snowmanxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxx, 16, 9, 9, 9);
               }
            }
         }

         this.j.A.c("health");

         for (int snowmanxxxxxxxxxxxxxxxxxxxxxx = ns.f((snowmanxxxxxxxxxxxx + snowmanxxxxxxxxxxxxx) / 2.0F) - 1; snowmanxxxxxxxxxxxxxxxxxxxxxx >= 0; snowmanxxxxxxxxxxxxxxxxxxxxxx--) {
            int snowmanxxxxxxxxxxxxxxxxxxxxxxx = 16;
            if (snowman.a(pe.u)) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxx += 36;
            } else if (snowman.a(pe.v)) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxx += 72;
            }

            int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 0;
            if (snowmanxx) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxx = 1;
            }

            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = ns.f((snowmanxxxxxxxxxxxxxxxxxxxxxx + 1) / 10.0F) - 1;
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxx % 10 * 8;
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxx;
            if (snowmanx <= 4) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx += this.i.nextInt(2);
            }

            if (snowmanxxxxxxxxxxxxxxxxxxxxxx == snowmanxxxxxxxxxxxxxxxxxxx) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx -= 2;
            }

            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
            if (snowman.o.P().t()) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 5;
            }

            this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, 16 + snowmanxxxxxxxxxxxxxxxxxxxxxxxx * 9, 9 * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
            if (snowmanxx) {
               if (snowmanxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < snowmanxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx + 54, 9 * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == snowmanxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx + 63, 9 * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }
            }

            if (snowmanxxxxxxxxxxxxxxxxx > 0.0F) {
               if (snowmanxxxxxxxxxxxxxxxxx == snowmanxxxxxxxxxxxxx && snowmanxxxxxxxxxxxxx % 2.0F == 1.0F) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx + 153, 9 * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               } else {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx + 144, 9 * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }

               snowmanxxxxxxxxxxxxxxxxx -= 2.0F;
            } else {
               if (snowmanxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < snowmanx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx + 36, 9 * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == snowmanx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx + 45, 9 * snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }
            }
         }

         pk snowmanxxxxxxxxxxxxxxxxxxxxxx = snowman.m;
         if (snowmanxxxxxxxxxxxxxxxxxxxxxx == null) {
            this.j.A.c("food");

            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 10; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 16;
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
               if (snowman.a(pe.s)) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += 36;
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 13;
               }

               if (snowman.cl().e() <= 0.0F && this.n % (snowmanxxxxxx * 3 + 1) == 0) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx + (this.i.nextInt(3) - 1);
               }

               if (snowmanxxxx) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1;
               }

               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9;
               this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 16 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 9, 27, 9, 9);
               if (snowmanxxxx) {
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < snowmanxxxxxxx) {
                     this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 54, 27, 9, 9);
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == snowmanxxxxxxx) {
                     this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 63, 27, 9, 9);
                  }
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < snowmanxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 36, 27, 9, 9);
               }

               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == snowmanxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 45, 27, 9, 9);
               }
            }
         } else if (snowmanxxxxxxxxxxxxxxxxxxxxxx instanceof pr) {
            this.j.A.c("mountHealth");
            pr snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (pr)snowmanxxxxxxxxxxxxxxxxxxxxxx;
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (int)Math.ceil(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.bn());
            float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.bu();
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (int)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) / 2;
            if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > 30) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 30;
            }

            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;

            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > 0; snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += 20) {
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.min(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 10);
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx -= snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;

               for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
               ) {
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 52;
                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                  if (snowmanxxxx) {
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1;
                  }

                  int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9;
                  this.b(
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 9,
                     9,
                     9,
                     9
                  );
                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     this.b(
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 36,
                        9,
                        9,
                        9
                     );
                  }

                  if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     this.b(
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 45,
                        9,
                        9,
                        9
                     );
                  }
               }

               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx -= 10;
            }
         }

         this.j.A.c("air");
         if (snowman.a(arm.h)) {
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.j.h.az();
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.f((snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 2) * 10.0 / 300.0);
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.f(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 10.0 / 300.0) - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;

            for (int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
            ) {
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9, snowmanxxxxxxxxxxxxxxxx, 16, 18, 9, 9);
               } else {
                  this.b(snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9, snowmanxxxxxxxxxxxxxxxx, 25, 18, 9, 9);
               }
            }
         }

         this.j.A.b();
      }
   }

   private void j() {
      if (bfc.c != null && bfc.b > 0) {
         bfc.b--;
         avn snowman = this.j.k;
         avr snowmanx = new avr(this.j);
         int snowmanxx = snowmanx.a();
         int snowmanxxx = 182;
         int snowmanxxxx = snowmanxx / 2 - snowmanxxx / 2;
         int snowmanxxxxx = (int)(bfc.a * (snowmanxxx + 1));
         int snowmanxxxxxx = 12;
         this.b(snowmanxxxx, snowmanxxxxxx, 0, 74, snowmanxxx, 5);
         this.b(snowmanxxxx, snowmanxxxxxx, 0, 74, snowmanxxx, 5);
         if (snowmanxxxxx > 0) {
            this.b(snowmanxxxx, snowmanxxxxxx, 0, 79, snowmanxxxxx, 5);
         }

         String snowmanxxxxxxx = bfc.c;
         this.f().a(snowmanxxxxxxx, (float)(snowmanxx / 2 - this.f().a(snowmanxxxxxxx) / 2), (float)(snowmanxxxxxx - 10), 16777215);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.j.P().a(d);
      }
   }

   private void e(avr var1) {
      bfl.i();
      bfl.a(false);
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.c();
      this.j.P().a(h);
      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      snowmanx.a(7, bms.g);
      snowmanx.b(0.0, (double)snowman.b(), -90.0).a(0.0, 1.0).d();
      snowmanx.b((double)snowman.a(), (double)snowman.b(), -90.0).a(1.0, 1.0).d();
      snowmanx.b((double)snowman.a(), 0.0, -90.0).a(1.0, 0.0).d();
      snowmanx.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
      snowman.b();
      bfl.a(true);
      bfl.j();
      bfl.d();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(float var1, avr var2) {
      snowman = 1.0F - snowman;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      ams snowman = this.j.f.af();
      float snowmanx = (float)snowman.a(this.j.h);
      double snowmanxx = Math.min(snowman.o() * snowman.p() * 1000.0, Math.abs(snowman.j() - snowman.h()));
      double snowmanxxx = Math.max((double)snowman.q(), snowmanxx);
      if (snowmanx < snowmanxxx) {
         snowmanx = 1.0F - (float)(snowmanx / snowmanxxx);
      } else {
         snowmanx = 0.0F;
      }

      this.a = (float)(this.a + (snowman - this.a) * 0.01);
      bfl.i();
      bfl.a(false);
      bfl.a(0, 769, 1, 0);
      if (snowmanx > 0.0F) {
         bfl.c(0.0F, snowmanx, snowmanx, 1.0F);
      } else {
         bfl.c(this.a, this.a, this.a, 1.0F);
      }

      this.j.P().a(f);
      bfx snowmanxxxx = bfx.a();
      bfd snowmanxxxxx = snowmanxxxx.c();
      snowmanxxxxx.a(7, bms.g);
      snowmanxxxxx.b(0.0, (double)snowman.b(), -90.0).a(0.0, 1.0).d();
      snowmanxxxxx.b((double)snowman.a(), (double)snowman.b(), -90.0).a(1.0, 1.0).d();
      snowmanxxxxx.b((double)snowman.a(), 0.0, -90.0).a(1.0, 0.0).d();
      snowmanxxxxx.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
      snowmanxxxx.b();
      bfl.a(true);
      bfl.j();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.a(770, 771, 1, 0);
   }

   private void b(float var1, avr var2) {
      if (snowman < 1.0F) {
         snowman *= snowman;
         snowman *= snowman;
         snowman = snowman * 0.8F + 0.2F;
      }

      bfl.c();
      bfl.i();
      bfl.a(false);
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, snowman);
      this.j.P().a(bmh.g);
      bmi snowman = this.j.ae().a().a(afi.aY.Q());
      float snowmanx = snowman.e();
      float snowmanxx = snowman.g();
      float snowmanxxx = snowman.f();
      float snowmanxxxx = snowman.h();
      bfx snowmanxxxxx = bfx.a();
      bfd snowmanxxxxxx = snowmanxxxxx.c();
      snowmanxxxxxx.a(7, bms.g);
      snowmanxxxxxx.b(0.0, (double)snowman.b(), -90.0).a((double)snowmanx, (double)snowmanxxxx).d();
      snowmanxxxxxx.b((double)snowman.a(), (double)snowman.b(), -90.0).a((double)snowmanxxx, (double)snowmanxxxx).d();
      snowmanxxxxxx.b((double)snowman.a(), 0.0, -90.0).a((double)snowmanxxx, (double)snowmanxx).d();
      snowmanxxxxxx.b(0.0, 0.0, -90.0).a((double)snowmanx, (double)snowmanxx).d();
      snowmanxxxxx.b();
      bfl.a(true);
      bfl.j();
      bfl.d();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(int var1, int var2, int var3, float var4, wn var5) {
      zx snowman = snowman.bi.a[snowman];
      if (snowman != null) {
         float snowmanx = snowman.c - snowman;
         if (snowmanx > 0.0F) {
            bfl.E();
            float snowmanxx = 1.0F + snowmanx / 5.0F;
            bfl.b((float)(snowman + 8), (float)(snowman + 12), 0.0F);
            bfl.a(1.0F / snowmanxx, (snowmanxx + 1.0F) / 2.0F, 1.0F);
            bfl.b((float)(-(snowman + 8)), (float)(-(snowman + 12)), 0.0F);
         }

         this.k.b(snowman, snowman, snowman);
         if (snowmanx > 0.0F) {
            bfl.F();
         }

         this.k.a(this.j.k, snowman, snowman, snowman);
      }
   }

   public void c() {
      if (this.p > 0) {
         this.p--;
      }

      if (this.w > 0) {
         this.w--;
         if (this.w <= 0) {
            this.x = "";
            this.y = "";
         }
      }

      this.n++;
      this.m.a();
      if (this.j.h != null) {
         zx snowman = this.j.h.bi.h();
         if (snowman == null) {
            this.r = 0;
         } else if (this.s != null && snowman.b() == this.s.b() && zx.a(snowman, this.s) && (snowman.e() || snowman.i() == this.s.i())) {
            if (this.r > 0) {
               this.r--;
            }
         } else {
            this.r = 40;
         }

         this.s = snowman;
      }
   }

   public void a(String var1) {
      this.a(bnq.a("record.nowPlaying", snowman), true);
   }

   public void a(String var1, boolean var2) {
      this.o = snowman;
      this.p = 60;
      this.q = snowman;
   }

   public void a(String var1, String var2, int var3, int var4, int var5) {
      if (snowman == null && snowman == null && snowman < 0 && snowman < 0 && snowman < 0) {
         this.x = "";
         this.y = "";
         this.w = 0;
      } else if (snowman != null) {
         this.x = snowman;
         this.w = this.z + this.A + this.B;
      } else if (snowman != null) {
         this.y = snowman;
      } else {
         if (snowman >= 0) {
            this.z = snowman;
         }

         if (snowman >= 0) {
            this.A = snowman;
         }

         if (snowman >= 0) {
            this.B = snowman;
         }

         if (this.w > 0) {
            this.w = this.z + this.A + this.B;
         }
      }
   }

   public void a(eu var1, boolean var2) {
      this.a(snowman.c(), snowman);
   }

   public avt d() {
      return this.l;
   }

   public int e() {
      return this.n;
   }

   public avn f() {
      return this.j.k;
   }

   public awm g() {
      return this.u;
   }

   public awh h() {
      return this.v;
   }

   public void i() {
      this.v.a();
   }
}
