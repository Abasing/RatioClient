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
      this.j = ☃;
      this.k = ☃.ag();
      this.t = new avv(☃);
      this.u = new awm(☃);
      this.l = new avt(☃);
      this.m = new awk(☃);
      this.v = new awh(☃, this);
      this.a();
   }

   public void a() {
      this.z = 10;
      this.A = 70;
      this.B = 20;
   }

   public void a(float var1) {
      avr ☃ = new avr(this.j);
      int ☃x = ☃.a();
      int ☃xx = ☃.b();
      this.j.o.j();
      bfl.l();
      if (ave.w()) {
         this.a(this.j.h.c(☃), ☃);
      } else {
         bfl.a(770, 771, 1, 0);
      }

      zx ☃xxx = this.j.h.bi.e(3);
      if (this.j.t.aB == 0 && ☃xxx != null && ☃xxx.b() == zw.a(afi.aU)) {
         this.e(☃);
      }

      if (!this.j.h.a(pe.k)) {
         float ☃xxxx = this.j.h.bI + (this.j.h.bH - this.j.h.bI) * ☃;
         if (☃xxxx > 0.0F) {
            this.b(☃xxxx, ☃);
         }
      }

      if (this.j.c.a()) {
         this.u.a(☃, ☃);
      } else {
         this.a(☃, ☃);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(d);
      bfl.l();
      if (this.b()) {
         bfl.a(775, 769, 1, 0);
         bfl.d();
         this.b(☃x / 2 - 7, ☃xx / 2 - 7, 0, 0, 16, 16);
      }

      bfl.a(770, 771, 1, 0);
      this.j.A.a("bossHealth");
      this.j();
      this.j.A.b();
      if (this.j.c.b()) {
         this.d(☃);
      }

      bfl.k();
      if (this.j.h.cg() > 0) {
         this.j.A.a("sleep");
         bfl.i();
         bfl.c();
         int ☃xxxx = this.j.h.cg();
         float ☃xxxxx = ☃xxxx / 100.0F;
         if (☃xxxxx > 1.0F) {
            ☃xxxxx = 1.0F - (☃xxxx - 100) / 10.0F;
         }

         int ☃xxxxxx = (int)(220.0F * ☃xxxxx) << 24 | 1052704;
         a(0, 0, ☃x, ☃xx, ☃xxxxxx);
         bfl.d();
         bfl.j();
         this.j.A.b();
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      int ☃xxxx = ☃x / 2 - 91;
      if (this.j.h.y()) {
         this.a(☃, ☃xxxx);
      } else if (this.j.c.f()) {
         this.b(☃, ☃xxxx);
      }

      if (this.j.t.D && !this.j.c.a()) {
         this.a(☃);
      } else if (this.j.h.v()) {
         this.u.a(☃);
      }

      if (this.j.t()) {
         this.b(☃);
      }

      if (this.j.t.aC) {
         this.t.a(☃);
      }

      if (this.p > 0) {
         this.j.A.a("overlayMessage");
         float ☃xxxxx = this.p - ☃;
         int ☃xxxxxx = (int)(☃xxxxx * 255.0F / 20.0F);
         if (☃xxxxxx > 255) {
            ☃xxxxxx = 255;
         }

         if (☃xxxxxx > 8) {
            bfl.E();
            bfl.b((float)(☃x / 2), (float)(☃xx - 68), 0.0F);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            int ☃xxxxxxx = 16777215;
            if (this.q) {
               ☃xxxxxxx = ns.c(☃xxxxx / 50.0F, 0.7F, 0.6F) & 16777215;
            }

            this.f().a(this.o, -this.f().a(this.o) / 2, -4, ☃xxxxxxx + (☃xxxxxx << 24 & 0xFF000000));
            bfl.k();
            bfl.F();
         }

         this.j.A.b();
      }

      if (this.w > 0) {
         this.j.A.a("titleAndSubtitle");
         float ☃xxxxxxx = this.w - ☃;
         int ☃xxxxxxxx = 255;
         if (this.w > this.B + this.A) {
            float ☃xxxxxxxxx = this.z + this.A + this.B - ☃xxxxxxx;
            ☃xxxxxxxx = (int)(☃xxxxxxxxx * 255.0F / this.z);
         }

         if (this.w <= this.B) {
            ☃xxxxxxxx = (int)(☃xxxxxxx * 255.0F / this.B);
         }

         ☃xxxxxxxx = ns.a(☃xxxxxxxx, 0, 255);
         if (☃xxxxxxxx > 8) {
            bfl.E();
            bfl.b((float)(☃x / 2), (float)(☃xx / 2), 0.0F);
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.E();
            bfl.a(4.0F, 4.0F, 4.0F);
            int ☃xxxxxxxxx = ☃xxxxxxxx << 24 & 0xFF000000;
            this.f().a(this.x, -this.f().a(this.x) / 2, -10.0F, 16777215 | ☃xxxxxxxxx, true);
            bfl.F();
            bfl.E();
            bfl.a(2.0F, 2.0F, 2.0F);
            this.f().a(this.y, -this.f().a(this.y) / 2, 5.0F, 16777215 | ☃xxxxxxxxx, true);
            bfl.F();
            bfl.k();
            bfl.F();
         }

         this.j.A.b();
      }

      auo ☃xxxxxxxxx = this.j.f.Z();
      auk ☃xxxxxxxxxx = null;
      aul ☃xxxxxxxxxxx = ☃xxxxxxxxx.h(this.j.h.e_());
      if (☃xxxxxxxxxxx != null) {
         int ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.l().b();
         if (☃xxxxxxxxxxxx >= 0) {
            ☃xxxxxxxxxx = ☃xxxxxxxxx.a(3 + ☃xxxxxxxxxxxx);
         }
      }

      auk ☃xxxxxxxxxxxx = ☃xxxxxxxxxx != null ? ☃xxxxxxxxxx : ☃xxxxxxxxx.a(1);
      if (☃xxxxxxxxxxxx != null) {
         this.a(☃xxxxxxxxxxxx, ☃);
      }

      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.c();
      bfl.E();
      bfl.b(0.0F, (float)(☃xx - 48), 0.0F);
      this.j.A.a("chat");
      this.l.a(this.n);
      this.j.A.b();
      bfl.F();
      ☃xxxxxxxxxxxx = ☃xxxxxxxxx.a(0);
      if (!this.j.t.al.d() || this.j.E() && this.j.h.a.d().size() <= 1 && ☃xxxxxxxxxxxx == null) {
         this.v.a(false);
      } else {
         this.v.a(true);
         this.v.a(☃x, ☃xxxxxxxxx, ☃xxxxxxxxxxxx);
      }

      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.f();
      bfl.d();
   }

   protected void a(avr var1, float var2) {
      if (this.j.ac() instanceof wn) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.j.P().a(g);
         wn ☃ = (wn)this.j.ac();
         int ☃x = ☃.a() / 2;
         float ☃xx = this.e;
         this.e = -90.0F;
         this.b(☃x - 91, ☃.b() - 22, 0, 0, 182, 22);
         this.b(☃x - 91 - 1 + ☃.bi.c * 20, ☃.b() - 22 - 1, 0, 22, 24, 22);
         this.e = ☃xx;
         bfl.B();
         bfl.l();
         bfl.a(770, 771, 1, 0);
         avc.c();

         for (int ☃xxx = 0; ☃xxx < 9; ☃xxx++) {
            int ☃xxxx = ☃.a() / 2 - 90 + ☃xxx * 20 + 2;
            int ☃xxxxx = ☃.b() - 16 - 3;
            this.a(☃xxx, ☃xxxx, ☃xxxxx, ☃, ☃);
         }

         avc.a();
         bfl.C();
         bfl.k();
      }
   }

   public void a(avr var1, int var2) {
      this.j.A.a("jumpBar");
      this.j.P().a(avp.d);
      float ☃ = this.j.h.z();
      int ☃x = 182;
      int ☃xx = (int)(☃ * (☃x + 1));
      int ☃xxx = ☃.b() - 32 + 3;
      this.b(☃, ☃xxx, 0, 84, ☃x, 5);
      if (☃xx > 0) {
         this.b(☃, ☃xxx, 0, 89, ☃xx, 5);
      }

      this.j.A.b();
   }

   public void b(avr var1, int var2) {
      this.j.A.a("expBar");
      this.j.P().a(avp.d);
      int ☃ = this.j.h.ck();
      if (☃ > 0) {
         int ☃x = 182;
         int ☃xx = (int)(this.j.h.bD * (☃x + 1));
         int ☃xxx = ☃.b() - 32 + 3;
         this.b(☃, ☃xxx, 0, 64, ☃x, 5);
         if (☃xx > 0) {
            this.b(☃, ☃xxx, 0, 69, ☃xx, 5);
         }
      }

      this.j.A.b();
      if (this.j.h.bB > 0) {
         this.j.A.a("expLevel");
         int ☃x = 8453920;
         String ☃xx = "" + this.j.h.bB;
         int ☃xxx = (☃.a() - this.f().a(☃xx)) / 2;
         int ☃xxxx = ☃.b() - 31 - 4;
         int ☃xxxxx = 0;
         this.f().a(☃xx, ☃xxx + 1, ☃xxxx, 0);
         this.f().a(☃xx, ☃xxx - 1, ☃xxxx, 0);
         this.f().a(☃xx, ☃xxx, ☃xxxx + 1, 0);
         this.f().a(☃xx, ☃xxx, ☃xxxx - 1, 0);
         this.f().a(☃xx, ☃xxx, ☃xxxx, ☃x);
         this.j.A.b();
      }
   }

   public void a(avr var1) {
      this.j.A.a("selectedItemName");
      if (this.r > 0 && this.s != null) {
         String ☃ = this.s.q();
         if (this.s.s()) {
            ☃ = a.u + ☃;
         }

         int ☃x = (☃.a() - this.f().a(☃)) / 2;
         int ☃xx = ☃.b() - 59;
         if (!this.j.c.b()) {
            ☃xx += 14;
         }

         int ☃xxx = (int)(this.r * 256.0F / 10.0F);
         if (☃xxx > 255) {
            ☃xxx = 255;
         }

         if (☃xxx > 0) {
            bfl.E();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            this.f().a(☃, (float)☃x, (float)☃xx, 16777215 + (☃xxx << 24));
            bfl.k();
            bfl.F();
         }
      }

      this.j.A.b();
   }

   public void b(avr var1) {
      this.j.A.a("demo");
      String ☃ = "";
      if (this.j.f.K() >= 120500L) {
         ☃ = bnq.a("demo.demoExpired");
      } else {
         ☃ = bnq.a("demo.remainingTime", nx.a((int)(120500L - this.j.f.K())));
      }

      int ☃x = this.f().a(☃);
      this.f().a(☃, (float)(☃.a() - ☃x - 10), 5.0F, 16777215);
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
               cj ☃ = this.j.s.a();
               if (this.j.f.s(☃) instanceof og) {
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
      this.m.a(☃.a() - 10, 10);
   }

   private void a(auk var1, avr var2) {
      auo ☃ = ☃.a();
      Collection<aum> ☃x = ☃.i(☃);
      List<aum> ☃xx = Lists.newArrayList(Iterables.filter(☃x, new Predicate<aum>() {
         public boolean a(aum var1) {
            return ☃.e() != null && !☃.e().startsWith("#");
         }
      }));
      if (☃xx.size() > 15) {
         ☃x = Lists.newArrayList(Iterables.skip(☃xx, ☃x.size() - 15));
      } else {
         ☃x = ☃xx;
      }

      int ☃xxx = this.f().a(☃.d());

      for (aum ☃xxxx : ☃x) {
         aul ☃xxxxx = ☃.h(☃xxxx.e());
         String ☃xxxxxx = aul.a(☃xxxxx, ☃xxxx.e()) + ": " + a.m + ☃xxxx.c();
         ☃xxx = Math.max(☃xxx, this.f().a(☃xxxxxx));
      }

      int ☃xxxx = ☃x.size() * this.f().a;
      int ☃xxxxx = ☃.b() / 2 + ☃xxxx / 3;
      int ☃xxxxxx = 3;
      int ☃xxxxxxx = ☃.a() - ☃xxx - ☃xxxxxx;
      int ☃xxxxxxxx = 0;

      for (aum ☃xxxxxxxxx : ☃x) {
         ☃xxxxxxxx++;
         aul ☃xxxxxxxxxx = ☃.h(☃xxxxxxxxx.e());
         String ☃xxxxxxxxxxx = aul.a(☃xxxxxxxxxx, ☃xxxxxxxxx.e());
         String ☃xxxxxxxxxxxx = a.m + "" + ☃xxxxxxxxx.c();
         int ☃xxxxxxxxxxxxx = ☃xxxxx - ☃xxxxxxxx * this.f().a;
         int ☃xxxxxxxxxxxxxx = ☃.a() - ☃xxxxxx + 2;
         a(☃xxxxxxx - 2, ☃xxxxxxxxxxxxx, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx + this.f().a, 1342177280);
         this.f().a(☃xxxxxxxxxxx, ☃xxxxxxx, ☃xxxxxxxxxxxxx, 553648127);
         this.f().a(☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxxx - this.f().a(☃xxxxxxxxxxxx), ☃xxxxxxxxxxxxx, 553648127);
         if (☃xxxxxxxx == ☃x.size()) {
            String ☃xxxxxxxxxxxxxxx = ☃.d();
            a(☃xxxxxxx - 2, ☃xxxxxxxxxxxxx - this.f().a - 1, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx - 1, 1610612736);
            a(☃xxxxxxx - 2, ☃xxxxxxxxxxxxx - 1, ☃xxxxxxxxxxxxxx, ☃xxxxxxxxxxxxx, 1342177280);
            this.f().a(☃xxxxxxxxxxxxxxx, ☃xxxxxxx + ☃xxx / 2 - this.f().a(☃xxxxxxxxxxxxxxx) / 2, ☃xxxxxxxxxxxxx - this.f().a, 553648127);
         }
      }
   }

   private void d(avr var1) {
      if (this.j.ac() instanceof wn) {
         wn ☃ = (wn)this.j.ac();
         int ☃x = ns.f(☃.bn());
         boolean ☃xx = this.F > this.n && (this.F - this.n) / 3L % 2L == 1L;
         if (☃x < this.C && ☃.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 20;
         } else if (☃x > this.C && ☃.Z > 0) {
            this.E = ave.J();
            this.F = this.n + 10;
         }

         if (ave.J() - this.E > 1000L) {
            this.C = ☃x;
            this.D = ☃x;
            this.E = ave.J();
         }

         this.C = ☃x;
         int ☃xxx = this.D;
         this.i.setSeed(this.n * 312871);
         boolean ☃xxxx = false;
         xg ☃xxxxx = ☃.cl();
         int ☃xxxxxx = ☃xxxxx.a();
         int ☃xxxxxxx = ☃xxxxx.b();
         qc ☃xxxxxxxx = ☃.a(vy.a);
         int ☃xxxxxxxxx = ☃.a() / 2 - 91;
         int ☃xxxxxxxxxx = ☃.a() / 2 + 91;
         int ☃xxxxxxxxxxx = ☃.b() - 39;
         float ☃xxxxxxxxxxxx = (float)☃xxxxxxxx.e();
         float ☃xxxxxxxxxxxxx = ☃.bN();
         int ☃xxxxxxxxxxxxxx = ns.f((☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxx) / 2.0F / 10.0F);
         int ☃xxxxxxxxxxxxxxx = Math.max(10 - (☃xxxxxxxxxxxxxx - 2), 3);
         int ☃xxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx - (☃xxxxxxxxxxxxxx - 1) * ☃xxxxxxxxxxxxxxx - 10;
         float ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx;
         int ☃xxxxxxxxxxxxxxxxxx = ☃.br();
         int ☃xxxxxxxxxxxxxxxxxxx = -1;
         if (☃.a(pe.l)) {
            ☃xxxxxxxxxxxxxxxxxxx = this.n % ns.f(☃xxxxxxxxxxxx + 5.0F);
         }

         this.j.A.a("armor");

         for (int ☃xxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxx < 10; ☃xxxxxxxxxxxxxxxxxxxx++) {
            if (☃xxxxxxxxxxxxxxxxxx > 0) {
               int ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxx * 8;
               if (☃xxxxxxxxxxxxxxxxxxxx * 2 + 1 < ☃xxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, 34, 9, 9, 9);
               }

               if (☃xxxxxxxxxxxxxxxxxxxx * 2 + 1 == ☃xxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, 25, 9, 9, 9);
               }

               if (☃xxxxxxxxxxxxxxxxxxxx * 2 + 1 > ☃xxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, 16, 9, 9, 9);
               }
            }
         }

         this.j.A.c("health");

         for (int ☃xxxxxxxxxxxxxxxxxxxxxx = ns.f((☃xxxxxxxxxxxx + ☃xxxxxxxxxxxxx) / 2.0F) - 1; ☃xxxxxxxxxxxxxxxxxxxxxx >= 0; ☃xxxxxxxxxxxxxxxxxxxxxx--) {
            int ☃xxxxxxxxxxxxxxxxxxxxxxx = 16;
            if (☃.a(pe.u)) {
               ☃xxxxxxxxxxxxxxxxxxxxxxx += 36;
            } else if (☃.a(pe.v)) {
               ☃xxxxxxxxxxxxxxxxxxxxxxx += 72;
            }

            int ☃xxxxxxxxxxxxxxxxxxxxxxxx = 0;
            if (☃xx) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxx = 1;
            }

            int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ns.f((☃xxxxxxxxxxxxxxxxxxxxxx + 1) / 10.0F) - 1;
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxx % 10 * 8;
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxx;
            if (☃x <= 4) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx += this.i.nextInt(2);
            }

            if (☃xxxxxxxxxxxxxxxxxxxxxx == ☃xxxxxxxxxxxxxxxxxxx) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx -= 2;
            }

            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
            if (☃.o.P().t()) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 5;
            }

            this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, 16 + ☃xxxxxxxxxxxxxxxxxxxxxxxx * 9, 9 * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
            if (☃xx) {
               if (☃xxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < ☃xxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx + 54, 9 * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == ☃xxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx + 63, 9 * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }
            }

            if (☃xxxxxxxxxxxxxxxxx > 0.0F) {
               if (☃xxxxxxxxxxxxxxxxx == ☃xxxxxxxxxxxxx && ☃xxxxxxxxxxxxx % 2.0F == 1.0F) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx + 153, 9 * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               } else {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx + 144, 9 * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }

               ☃xxxxxxxxxxxxxxxxx -= 2.0F;
            } else {
               if (☃xxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < ☃x) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx + 36, 9 * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == ☃x) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx + 45, 9 * ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 9, 9);
               }
            }
         }

         pk ☃xxxxxxxxxxxxxxxxxxxxxx = ☃.m;
         if (☃xxxxxxxxxxxxxxxxxxxxxx == null) {
            this.j.A.c("food");

            for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 10; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx++) {
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 16;
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
               if (☃.a(pe.s)) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += 36;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 13;
               }

               if (☃.cl().e() <= 0.0F && this.n % (☃xxxxxx * 3 + 1) == 0) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx + (this.i.nextInt(3) - 1);
               }

               if (☃xxxx) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1;
               }

               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9;
               this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 16 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 9, 27, 9, 9);
               if (☃xxxx) {
                  if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < ☃xxxxxxx) {
                     this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 54, 27, 9, 9);
                  }

                  if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == ☃xxxxxxx) {
                     this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 63, 27, 9, 9);
                  }
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 < ☃xxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 36, 27, 9, 9);
               }

               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 == ☃xxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 45, 27, 9, 9);
               }
            }
         } else if (☃xxxxxxxxxxxxxxxxxxxxxx instanceof pr) {
            this.j.A.c("mountHealth");
            pr ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (pr)☃xxxxxxxxxxxxxxxxxxxxxx;
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (int)Math.ceil(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx.bn());
            float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx.bu();
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = (int)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 0.5F) / 2;
            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > 30) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 30;
            }

            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxx;

            for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx > 0; ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += 20) {
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.min(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 10);
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx -= ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;

               for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
               ) {
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 52;
                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
                  if (☃xxxx) {
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1;
                  }

                  int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9;
                  this.b(
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                     ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 9,
                     9,
                     9,
                     9
                  );
                  if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     this.b(
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 36,
                        9,
                        9,
                        9
                     );
                  }

                  if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 2 + 1 + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                     this.b(
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                        ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 45,
                        9,
                        9,
                        9
                     );
                  }
               }

               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx -= 10;
            }
         }

         this.j.A.c("air");
         if (☃.a(arm.h)) {
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.j.h.az();
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.f((☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 2) * 10.0 / 300.0);
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = ns.f(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 10.0 / 300.0) - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;

            for (int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx++
            ) {
               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9, ☃xxxxxxxxxxxxxxxx, 16, 18, 9, 9);
               } else {
                  this.b(☃xxxxxxxxxx - ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx * 8 - 9, ☃xxxxxxxxxxxxxxxx, 25, 18, 9, 9);
               }
            }
         }

         this.j.A.b();
      }
   }

   private void j() {
      if (bfc.c != null && bfc.b > 0) {
         bfc.b--;
         avn ☃ = this.j.k;
         avr ☃x = new avr(this.j);
         int ☃xx = ☃x.a();
         int ☃xxx = 182;
         int ☃xxxx = ☃xx / 2 - ☃xxx / 2;
         int ☃xxxxx = (int)(bfc.a * (☃xxx + 1));
         int ☃xxxxxx = 12;
         this.b(☃xxxx, ☃xxxxxx, 0, 74, ☃xxx, 5);
         this.b(☃xxxx, ☃xxxxxx, 0, 74, ☃xxx, 5);
         if (☃xxxxx > 0) {
            this.b(☃xxxx, ☃xxxxxx, 0, 79, ☃xxxxx, 5);
         }

         String ☃xxxxxxx = bfc.c;
         this.f().a(☃xxxxxxx, (float)(☃xx / 2 - this.f().a(☃xxxxxxx) / 2), (float)(☃xxxxxx - 10), 16777215);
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
      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      ☃x.a(7, bms.g);
      ☃x.b(0.0, (double)☃.b(), -90.0).a(0.0, 1.0).d();
      ☃x.b((double)☃.a(), (double)☃.b(), -90.0).a(1.0, 1.0).d();
      ☃x.b((double)☃.a(), 0.0, -90.0).a(1.0, 0.0).d();
      ☃x.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
      ☃.b();
      bfl.a(true);
      bfl.j();
      bfl.d();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(float var1, avr var2) {
      ☃ = 1.0F - ☃;
      ☃ = ns.a(☃, 0.0F, 1.0F);
      ams ☃ = this.j.f.af();
      float ☃x = (float)☃.a(this.j.h);
      double ☃xx = Math.min(☃.o() * ☃.p() * 1000.0, Math.abs(☃.j() - ☃.h()));
      double ☃xxx = Math.max((double)☃.q(), ☃xx);
      if (☃x < ☃xxx) {
         ☃x = 1.0F - (float)(☃x / ☃xxx);
      } else {
         ☃x = 0.0F;
      }

      this.a = (float)(this.a + (☃ - this.a) * 0.01);
      bfl.i();
      bfl.a(false);
      bfl.a(0, 769, 1, 0);
      if (☃x > 0.0F) {
         bfl.c(0.0F, ☃x, ☃x, 1.0F);
      } else {
         bfl.c(this.a, this.a, this.a, 1.0F);
      }

      this.j.P().a(f);
      bfx ☃xxxx = bfx.a();
      bfd ☃xxxxx = ☃xxxx.c();
      ☃xxxxx.a(7, bms.g);
      ☃xxxxx.b(0.0, (double)☃.b(), -90.0).a(0.0, 1.0).d();
      ☃xxxxx.b((double)☃.a(), (double)☃.b(), -90.0).a(1.0, 1.0).d();
      ☃xxxxx.b((double)☃.a(), 0.0, -90.0).a(1.0, 0.0).d();
      ☃xxxxx.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
      ☃xxxx.b();
      bfl.a(true);
      bfl.j();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.a(770, 771, 1, 0);
   }

   private void b(float var1, avr var2) {
      if (☃ < 1.0F) {
         ☃ *= ☃;
         ☃ *= ☃;
         ☃ = ☃ * 0.8F + 0.2F;
      }

      bfl.c();
      bfl.i();
      bfl.a(false);
      bfl.a(770, 771, 1, 0);
      bfl.c(1.0F, 1.0F, 1.0F, ☃);
      this.j.P().a(bmh.g);
      bmi ☃ = this.j.ae().a().a(afi.aY.Q());
      float ☃x = ☃.e();
      float ☃xx = ☃.g();
      float ☃xxx = ☃.f();
      float ☃xxxx = ☃.h();
      bfx ☃xxxxx = bfx.a();
      bfd ☃xxxxxx = ☃xxxxx.c();
      ☃xxxxxx.a(7, bms.g);
      ☃xxxxxx.b(0.0, (double)☃.b(), -90.0).a((double)☃x, (double)☃xxxx).d();
      ☃xxxxxx.b((double)☃.a(), (double)☃.b(), -90.0).a((double)☃xxx, (double)☃xxxx).d();
      ☃xxxxxx.b((double)☃.a(), 0.0, -90.0).a((double)☃xxx, (double)☃xx).d();
      ☃xxxxxx.b(0.0, 0.0, -90.0).a((double)☃x, (double)☃xx).d();
      ☃xxxxx.b();
      bfl.a(true);
      bfl.j();
      bfl.d();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void a(int var1, int var2, int var3, float var4, wn var5) {
      zx ☃ = ☃.bi.a[☃];
      if (☃ != null) {
         float ☃x = ☃.c - ☃;
         if (☃x > 0.0F) {
            bfl.E();
            float ☃xx = 1.0F + ☃x / 5.0F;
            bfl.b((float)(☃ + 8), (float)(☃ + 12), 0.0F);
            bfl.a(1.0F / ☃xx, (☃xx + 1.0F) / 2.0F, 1.0F);
            bfl.b((float)(-(☃ + 8)), (float)(-(☃ + 12)), 0.0F);
         }

         this.k.b(☃, ☃, ☃);
         if (☃x > 0.0F) {
            bfl.F();
         }

         this.k.a(this.j.k, ☃, ☃, ☃);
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
         zx ☃ = this.j.h.bi.h();
         if (☃ == null) {
            this.r = 0;
         } else if (this.s != null && ☃.b() == this.s.b() && zx.a(☃, this.s) && (☃.e() || ☃.i() == this.s.i())) {
            if (this.r > 0) {
               this.r--;
            }
         } else {
            this.r = 40;
         }

         this.s = ☃;
      }
   }

   public void a(String var1) {
      this.a(bnq.a("record.nowPlaying", ☃), true);
   }

   public void a(String var1, boolean var2) {
      this.o = ☃;
      this.p = 60;
      this.q = ☃;
   }

   public void a(String var1, String var2, int var3, int var4, int var5) {
      if (☃ == null && ☃ == null && ☃ < 0 && ☃ < 0 && ☃ < 0) {
         this.x = "";
         this.y = "";
         this.w = 0;
      } else if (☃ != null) {
         this.x = ☃;
         this.w = this.z + this.A + this.B;
      } else if (☃ != null) {
         this.y = ☃;
      } else {
         if (☃ >= 0) {
            this.z = ☃;
         }

         if (☃ >= 0) {
            this.A = ☃;
         }

         if (☃ >= 0) {
            this.B = ☃;
         }

         if (this.w > 0) {
            this.w = this.z + this.A + this.B;
         }
      }
   }

   public void a(eu var1, boolean var2) {
      this.a(☃.c(), ☃);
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
