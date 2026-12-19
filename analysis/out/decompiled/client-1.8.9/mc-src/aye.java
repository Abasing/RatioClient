import java.util.Random;
import org.lwjgl.input.Mouse;

public class aye extends axu implements ayg {
   private static final int y = mr.a * 24 - 112;
   private static final int z = mr.b * 24 - 112;
   private static final int A = mr.c * 24 - 77;
   private static final int B = mr.d * 24 - 77;
   private static final jy C = new jy("textures/gui/achievement/achievement_background.png");
   protected axu a;
   protected int f = 256;
   protected int g = 202;
   protected int h;
   protected int i;
   protected float r = 1.0F;
   protected double s;
   protected double t;
   protected double u;
   protected double v;
   protected double w;
   protected double x;
   private int D;
   private nb E;
   private boolean F = true;

   public aye(axu var1, nb var2) {
      this.a = ☃;
      this.E = ☃;
      int ☃ = 141;
      int ☃x = 141;
      this.s = this.u = this.w = mr.f.a * 24 - ☃ / 2 - 12;
      this.t = this.v = this.x = mr.f.b * 24 - ☃x / 2;
   }

   @Override
   public void b() {
      this.j.u().a(new ig(ig.a.b));
      this.n.clear();
      this.n.add(new awe(1, this.l / 2 + 24, this.m / 2 + 74, 80, 20, bnq.a("gui.done")));
   }

   @Override
   protected void a(avs var1) {
      if (!this.F) {
         if (☃.k == 1) {
            this.j.a(this.a);
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (☃ == this.j.t.af.i()) {
         this.j.a(null);
         this.j.n();
      } else {
         super.a(☃, ☃);
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (this.F) {
         this.c();
         this.a(this.q, bnq.a("multiplayer.downloadingStats"), this.l / 2, this.m / 2, 16777215);
         this.a(this.q, c_[(int)(ave.J() / 150L % c_.length)], this.l / 2, this.m / 2 + this.q.a * 2, 16777215);
      } else {
         if (Mouse.isButtonDown(0)) {
            int ☃ = (this.l - this.f) / 2;
            int ☃x = (this.m - this.g) / 2;
            int ☃xx = ☃ + 8;
            int ☃xxx = ☃x + 17;
            if ((this.D == 0 || this.D == 1) && ☃ >= ☃xx && ☃ < ☃xx + 224 && ☃ >= ☃xxx && ☃ < ☃xxx + 155) {
               if (this.D == 0) {
                  this.D = 1;
               } else {
                  this.u = this.u - (☃ - this.h) * this.r;
                  this.v = this.v - (☃ - this.i) * this.r;
                  this.w = this.s = this.u;
                  this.x = this.t = this.v;
               }

               this.h = ☃;
               this.i = ☃;
            }
         } else {
            this.D = 0;
         }

         int ☃ = Mouse.getDWheel();
         float ☃x = this.r;
         if (☃ < 0) {
            this.r += 0.25F;
         } else if (☃ > 0) {
            this.r -= 0.25F;
         }

         this.r = ns.a(this.r, 1.0F, 2.0F);
         if (this.r != ☃x) {
            float ☃xx = ☃x - this.r;
            float ☃xxx = ☃x * this.f;
            float ☃xxxx = ☃x * this.g;
            float ☃xxxxx = this.r * this.f;
            float ☃xxxxxx = this.r * this.g;
            this.u -= (☃xxxxx - ☃xxx) * 0.5F;
            this.v -= (☃xxxxxx - ☃xxxx) * 0.5F;
            this.w = this.s = this.u;
            this.x = this.t = this.v;
         }

         if (this.w < y) {
            this.w = y;
         }

         if (this.x < z) {
            this.x = z;
         }

         if (this.w >= A) {
            this.w = A - 1;
         }

         if (this.x >= B) {
            this.x = B - 1;
         }

         this.c();
         this.b(☃, ☃, ☃);
         bfl.f();
         bfl.i();
         this.f();
         bfl.e();
         bfl.j();
      }
   }

   @Override
   public void a() {
      if (this.F) {
         this.F = false;
      }
   }

   @Override
   public void e() {
      if (!this.F) {
         this.s = this.u;
         this.t = this.v;
         double ☃ = this.w - this.u;
         double ☃x = this.x - this.v;
         if (☃ * ☃ + ☃x * ☃x < 4.0) {
            this.u += ☃;
            this.v += ☃x;
         } else {
            this.u += ☃ * 0.85;
            this.v += ☃x * 0.85;
         }
      }
   }

   protected void f() {
      int ☃ = (this.l - this.f) / 2;
      int ☃x = (this.m - this.g) / 2;
      this.q.a(bnq.a("gui.achievements"), ☃ + 15, ☃x + 5, 4210752);
   }

   protected void b(int var1, int var2, float var3) {
      int ☃ = ns.c(this.s + (this.u - this.s) * ☃);
      int ☃x = ns.c(this.t + (this.v - this.t) * ☃);
      if (☃ < y) {
         ☃ = y;
      }

      if (☃x < z) {
         ☃x = z;
      }

      if (☃ >= A) {
         ☃ = A - 1;
      }

      if (☃x >= B) {
         ☃x = B - 1;
      }

      int ☃xx = (this.l - this.f) / 2;
      int ☃xxx = (this.m - this.g) / 2;
      int ☃xxxx = ☃xx + 16;
      int ☃xxxxx = ☃xxx + 17;
      this.e = 0.0F;
      bfl.c(518);
      bfl.E();
      bfl.b((float)☃xxxx, (float)☃xxxxx, -200.0F);
      bfl.a(1.0F / this.r, 1.0F / this.r, 0.0F);
      bfl.w();
      bfl.f();
      bfl.B();
      bfl.g();
      int ☃xxxxxx = ☃ + 288 >> 4;
      int ☃xxxxxxx = ☃x + 288 >> 4;
      int ☃xxxxxxxx = (☃ + 288) % 16;
      int ☃xxxxxxxxx = (☃x + 288) % 16;
      int ☃xxxxxxxxxx = 4;
      int ☃xxxxxxxxxxx = 8;
      int ☃xxxxxxxxxxxx = 10;
      int ☃xxxxxxxxxxxxx = 22;
      int ☃xxxxxxxxxxxxxx = 37;
      Random ☃xxxxxxxxxxxxxxx = new Random();
      float ☃xxxxxxxxxxxxxxxx = 16.0F / this.r;
      float ☃xxxxxxxxxxxxxxxxx = 16.0F / this.r;

      for (int ☃xxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxx - ☃xxxxxxxxx < 155.0F; ☃xxxxxxxxxxxxxxxxxx++) {
         float ☃xxxxxxxxxxxxxxxxxxx = 0.6F - (☃xxxxxxx + ☃xxxxxxxxxxxxxxxxxx) / 25.0F * 0.3F;
         bfl.c(☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxx, 1.0F);

         for (int ☃xxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxx * ☃xxxxxxxxxxxxxxxxx - ☃xxxxxxxx < 224.0F; ☃xxxxxxxxxxxxxxxxxxxx++) {
            ☃xxxxxxxxxxxxxxx.setSeed(this.j.L().b().hashCode() + ☃xxxxxx + ☃xxxxxxxxxxxxxxxxxxxx + (☃xxxxxxx + ☃xxxxxxxxxxxxxxxxxx) * 16);
            int ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxx.nextInt(1 + ☃xxxxxxx + ☃xxxxxxxxxxxxxxxxxx) + (☃xxxxxxx + ☃xxxxxxxxxxxxxxxxxx) / 2;
            bmi ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(afi.m);
            if (☃xxxxxxxxxxxxxxxxxxxxx > 37 || ☃xxxxxxx + ☃xxxxxxxxxxxxxxxxxx == 35) {
               afh ☃xxxxxxxxxxxxxxxxxxxxxxx = afi.h;
               ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(☃xxxxxxxxxxxxxxxxxxxxxxx);
            } else if (☃xxxxxxxxxxxxxxxxxxxxx == 22) {
               if (☃xxxxxxxxxxxxxxx.nextInt(2) == 0) {
                  ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(afi.ag);
               } else {
                  ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(afi.aC);
               }
            } else if (☃xxxxxxxxxxxxxxxxxxxxx == 10) {
               ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(afi.p);
            } else if (☃xxxxxxxxxxxxxxxxxxxxx == 8) {
               ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(afi.q);
            } else if (☃xxxxxxxxxxxxxxxxxxxxx > 4) {
               ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(afi.b);
            } else if (☃xxxxxxxxxxxxxxxxxxxxx > 0) {
               ☃xxxxxxxxxxxxxxxxxxxxxx = this.a(afi.d);
            }

            this.j.P().a(bmh.g);
            this.a(☃xxxxxxxxxxxxxxxxxxxx * 16 - ☃xxxxxxxx, ☃xxxxxxxxxxxxxxxxxx * 16 - ☃xxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, 16, 16);
         }
      }

      bfl.j();
      bfl.c(515);
      this.j.P().a(C);

      for (int ☃xxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxx < mr.e.size(); ☃xxxxxxxxxxxxxxxxxx++) {
         mq ☃xxxxxxxxxxxxxxxxxxx = mr.e.get(☃xxxxxxxxxxxxxxxxxx);
         if (☃xxxxxxxxxxxxxxxxxxx.c != null) {
            int ☃xxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.a * 24 - ☃ + 11;
            int ☃xxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.b * 24 - ☃x + 11;
            int ☃xxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.c.a * 24 - ☃ + 11;
            int ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.c.b * 24 - ☃x + 11;
            boolean ☃xxxxxxxxxxxxxxxxxxxxxxxx = this.E.a(☃xxxxxxxxxxxxxxxxxxx);
            boolean ☃xxxxxxxxxxxxxxxxxxxxxxxxx = this.E.b(☃xxxxxxxxxxxxxxxxxxx);
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = this.E.c(☃xxxxxxxxxxxxxxxxxxx);
            if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx <= 4) {
               int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = -16777216;
               if (☃xxxxxxxxxxxxxxxxxxxxxxxx) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = -6250336;
               } else if (☃xxxxxxxxxxxxxxxxxxxxxxxxx) {
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx = -16711936;
               }

               this.a(☃xxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx);
               this.b(☃xxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxx);
               if (☃xxxxxxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxx - 11 - 7, ☃xxxxxxxxxxxxxxxxxxxxx - 5, 114, 234, 7, 11);
               } else if (☃xxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxx + 11, ☃xxxxxxxxxxxxxxxxxxxxx - 5, 107, 234, 7, 11);
               } else if (☃xxxxxxxxxxxxxxxxxxxxx > ☃xxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxx - 5, ☃xxxxxxxxxxxxxxxxxxxxx - 11 - 7, 96, 234, 11, 7);
               } else if (☃xxxxxxxxxxxxxxxxxxxxx < ☃xxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(☃xxxxxxxxxxxxxxxxxxxx - 5, ☃xxxxxxxxxxxxxxxxxxxxx + 11, 96, 241, 11, 7);
               }
            }
         }
      }

      mq ☃xxxxxxxxxxxxxxxxxxx = null;
      float ☃xxxxxxxxxxxxxxxxxxxx = (☃ - ☃xxxx) * this.r;
      float ☃xxxxxxxxxxxxxxxxxxxxx = (☃ - ☃xxxxx) * this.r;
      avc.c();
      bfl.f();
      bfl.B();
      bfl.g();

      for (int ☃xxxxxxxxxxxxxxxxxxxxxx = 0; ☃xxxxxxxxxxxxxxxxxxxxxx < mr.e.size(); ☃xxxxxxxxxxxxxxxxxxxxxx++) {
         mq ☃xxxxxxxxxxxxxxxxxxxxxxx = mr.e.get(☃xxxxxxxxxxxxxxxxxxxxxx);
         int ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.a * 24 - ☃;
         int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx.b * 24 - ☃x;
         if (☃xxxxxxxxxxxxxxxxxxxxxxxx >= -24
            && ☃xxxxxxxxxxxxxxxxxxxxxxxxx >= -24
            && ☃xxxxxxxxxxxxxxxxxxxxxxxx <= 224.0F * this.r
            && ☃xxxxxxxxxxxxxxxxxxxxxxxxx <= 155.0F * this.r) {
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxx = this.E.c(☃xxxxxxxxxxxxxxxxxxxxxxx);
            if (this.E.a(☃xxxxxxxxxxxxxxxxxxxxxxx)) {
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.75F;
               bfl.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else if (this.E.b(☃xxxxxxxxxxxxxxxxxxxxxxx)) {
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1.0F;
               bfl.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx < 3) {
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.3F;
               bfl.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx == 3) {
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.2F;
               bfl.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else {
               if (☃xxxxxxxxxxxxxxxxxxxxxxxxxx != 4) {
                  continue;
               }

               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.1F;
               bfl.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            }

            this.j.P().a(C);
            if (☃xxxxxxxxxxxxxxxxxxxxxxx.g()) {
               this.b(☃xxxxxxxxxxxxxxxxxxxxxxxx - 2, ☃xxxxxxxxxxxxxxxxxxxxxxxxx - 2, 26, 202, 26, 26);
            } else {
               this.b(☃xxxxxxxxxxxxxxxxxxxxxxxx - 2, ☃xxxxxxxxxxxxxxxxxxxxxxxxx - 2, 0, 202, 26, 26);
            }

            if (!this.E.b(☃xxxxxxxxxxxxxxxxxxxxxxx)) {
               float ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.1F;
               bfl.c(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
               this.k.a(false);
            }

            bfl.e();
            bfl.o();
            this.k.b(☃xxxxxxxxxxxxxxxxxxxxxxx.d, ☃xxxxxxxxxxxxxxxxxxxxxxxx + 3, ☃xxxxxxxxxxxxxxxxxxxxxxxxx + 3);
            bfl.b(770, 771);
            bfl.f();
            if (!this.E.b(☃xxxxxxxxxxxxxxxxxxxxxxx)) {
               this.k.a(true);
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            if (☃xxxxxxxxxxxxxxxxxxxx >= ☃xxxxxxxxxxxxxxxxxxxxxxxx
               && ☃xxxxxxxxxxxxxxxxxxxx <= ☃xxxxxxxxxxxxxxxxxxxxxxxx + 22
               && ☃xxxxxxxxxxxxxxxxxxxxx >= ☃xxxxxxxxxxxxxxxxxxxxxxxxx
               && ☃xxxxxxxxxxxxxxxxxxxxx <= ☃xxxxxxxxxxxxxxxxxxxxxxxxx + 22) {
               ☃xxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxxxxxx;
            }
         }
      }

      bfl.i();
      bfl.l();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(C);
      this.b(☃xx, ☃xxx, 0, 0, this.f, this.g);
      this.e = 0.0F;
      bfl.c(515);
      bfl.i();
      bfl.w();
      super.a(☃, ☃, ☃);
      if (☃xxxxxxxxxxxxxxxxxxx != null) {
         String ☃xxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.e().c();
         String ☃xxxxxxxxxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxxxxx.f();
         int ☃xxxxxxxxxxxxxxxxxxxxxxxxx = ☃ + 12;
         int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx = ☃ - 4;
         int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.E.c(☃xxxxxxxxxxxxxxxxxxx);
         if (this.E.b(☃xxxxxxxxxxxxxxxxxxx)) {
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(this.q.a(☃xxxxxxxxxxxxxxxxxxxxxxx), 120);
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.q.b(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            if (this.E.a(☃xxxxxxxxxxxxxxxxxxx)) {
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += 12;
            }

            this.a(
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3 + 12,
               -1073741824,
               -1073741824
            );
            this.q.a(☃xxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, -6250336);
            if (this.E.a(☃xxxxxxxxxxxxxxxxxxx)) {
               this.q
                  .a(
                     bnq.a("achievement.taken"),
                     (float)☃xxxxxxxxxxxxxxxxxxxxxxxxx,
                     (float)(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 4),
                     -7302913
                  );
            }
         } else if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 3) {
            ☃xxxxxxxxxxxxxxxxxxxxxxx = bnq.a("achievement.unknown");
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(this.q.a(☃xxxxxxxxxxxxxxxxxxxxxxx), 120);
            String ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new fb("achievement.requires", ☃xxxxxxxxxxxxxxxxxxx.c.e()).c();
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.q.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.a(
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12 + 3,
               -1073741824,
               -1073741824
            );
            this.q
               .a(
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12,
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  -9416624
               );
         } else if (☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 3) {
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(this.q.a(☃xxxxxxxxxxxxxxxxxxxxxxx), 120);
            String ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new fb("achievement.requires", ☃xxxxxxxxxxxxxxxxxxx.c.e()).c();
            int ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.q.b(☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.a(
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3,
               ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12 + 3,
               -1073741824,
               -1073741824
            );
            this.q
               .a(
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxx,
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12,
                  ☃xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  -9416624
               );
         } else {
            ☃xxxxxxxxxxxxxxxxxxxxxxx = null;
         }

         if (☃xxxxxxxxxxxxxxxxxxxxxxx != null) {
            this.q
               .a(
                  ☃xxxxxxxxxxxxxxxxxxxxxxx,
                  (float)☃xxxxxxxxxxxxxxxxxxxxxxxxx,
                  (float)☃xxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  this.E.b(☃xxxxxxxxxxxxxxxxxxx) ? (☃xxxxxxxxxxxxxxxxxxx.g() ? -128 : -1) : (☃xxxxxxxxxxxxxxxxxxx.g() ? -8355776 : -8355712)
               );
         }
      }

      bfl.j();
      bfl.e();
      avc.a();
   }

   private bmi a(afh var1) {
      return ave.A().ae().a().a(☃.Q());
   }

   @Override
   public boolean d() {
      return !this.F;
   }
}
