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
      this.a = snowman;
      this.E = snowman;
      int snowman = 141;
      int snowmanx = 141;
      this.s = this.u = this.w = mr.f.a * 24 - snowman / 2 - 12;
      this.t = this.v = this.x = mr.f.b * 24 - snowmanx / 2;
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
         if (snowman.k == 1) {
            this.j.a(this.a);
         }
      }
   }

   @Override
   protected void a(char var1, int var2) {
      if (snowman == this.j.t.af.i()) {
         this.j.a(null);
         this.j.n();
      } else {
         super.a(snowman, snowman);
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
            int snowman = (this.l - this.f) / 2;
            int snowmanx = (this.m - this.g) / 2;
            int snowmanxx = snowman + 8;
            int snowmanxxx = snowmanx + 17;
            if ((this.D == 0 || this.D == 1) && snowman >= snowmanxx && snowman < snowmanxx + 224 && snowman >= snowmanxxx && snowman < snowmanxxx + 155) {
               if (this.D == 0) {
                  this.D = 1;
               } else {
                  this.u = this.u - (snowman - this.h) * this.r;
                  this.v = this.v - (snowman - this.i) * this.r;
                  this.w = this.s = this.u;
                  this.x = this.t = this.v;
               }

               this.h = snowman;
               this.i = snowman;
            }
         } else {
            this.D = 0;
         }

         int snowman = Mouse.getDWheel();
         float snowmanx = this.r;
         if (snowman < 0) {
            this.r += 0.25F;
         } else if (snowman > 0) {
            this.r -= 0.25F;
         }

         this.r = ns.a(this.r, 1.0F, 2.0F);
         if (this.r != snowmanx) {
            float snowmanxx = snowmanx - this.r;
            float snowmanxxx = snowmanx * this.f;
            float snowmanxxxx = snowmanx * this.g;
            float snowmanxxxxx = this.r * this.f;
            float snowmanxxxxxx = this.r * this.g;
            this.u -= (snowmanxxxxx - snowmanxxx) * 0.5F;
            this.v -= (snowmanxxxxxx - snowmanxxxx) * 0.5F;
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
         this.b(snowman, snowman, snowman);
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
         double snowman = this.w - this.u;
         double snowmanx = this.x - this.v;
         if (snowman * snowman + snowmanx * snowmanx < 4.0) {
            this.u += snowman;
            this.v += snowmanx;
         } else {
            this.u += snowman * 0.85;
            this.v += snowmanx * 0.85;
         }
      }
   }

   protected void f() {
      int snowman = (this.l - this.f) / 2;
      int snowmanx = (this.m - this.g) / 2;
      this.q.a(bnq.a("gui.achievements"), snowman + 15, snowmanx + 5, 4210752);
   }

   protected void b(int var1, int var2, float var3) {
      int snowman = ns.c(this.s + (this.u - this.s) * snowman);
      int snowmanx = ns.c(this.t + (this.v - this.t) * snowman);
      if (snowman < y) {
         snowman = y;
      }

      if (snowmanx < z) {
         snowmanx = z;
      }

      if (snowman >= A) {
         snowman = A - 1;
      }

      if (snowmanx >= B) {
         snowmanx = B - 1;
      }

      int snowmanxx = (this.l - this.f) / 2;
      int snowmanxxx = (this.m - this.g) / 2;
      int snowmanxxxx = snowmanxx + 16;
      int snowmanxxxxx = snowmanxxx + 17;
      this.e = 0.0F;
      bfl.c(518);
      bfl.E();
      bfl.b((float)snowmanxxxx, (float)snowmanxxxxx, -200.0F);
      bfl.a(1.0F / this.r, 1.0F / this.r, 0.0F);
      bfl.w();
      bfl.f();
      bfl.B();
      bfl.g();
      int snowmanxxxxxx = snowman + 288 >> 4;
      int snowmanxxxxxxx = snowmanx + 288 >> 4;
      int snowmanxxxxxxxx = (snowman + 288) % 16;
      int snowmanxxxxxxxxx = (snowmanx + 288) % 16;
      int snowmanxxxxxxxxxx = 4;
      int snowmanxxxxxxxxxxx = 8;
      int snowmanxxxxxxxxxxxx = 10;
      int snowmanxxxxxxxxxxxxx = 22;
      int snowmanxxxxxxxxxxxxxx = 37;
      Random snowmanxxxxxxxxxxxxxxx = new Random();
      float snowmanxxxxxxxxxxxxxxxx = 16.0F / this.r;
      float snowmanxxxxxxxxxxxxxxxxx = 16.0F / this.r;

      for (int snowmanxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxx - snowmanxxxxxxxxx < 155.0F; snowmanxxxxxxxxxxxxxxxxxx++) {
         float snowmanxxxxxxxxxxxxxxxxxxx = 0.6F - (snowmanxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx) / 25.0F * 0.3F;
         bfl.c(snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxx, 1.0F);

         for (int snowmanxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxxxxxxxx - snowmanxxxxxxxx < 224.0F; snowmanxxxxxxxxxxxxxxxxxxxx++) {
            snowmanxxxxxxxxxxxxxxx.setSeed(this.j.L().b().hashCode() + snowmanxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxx + (snowmanxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx) * 16);
            int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxx.nextInt(1 + snowmanxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx) + (snowmanxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx) / 2;
            bmi snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(afi.m);
            if (snowmanxxxxxxxxxxxxxxxxxxxxx > 37 || snowmanxxxxxxx + snowmanxxxxxxxxxxxxxxxxxx == 35) {
               afh snowmanxxxxxxxxxxxxxxxxxxxxxxx = afi.h;
               snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx);
            } else if (snowmanxxxxxxxxxxxxxxxxxxxxx == 22) {
               if (snowmanxxxxxxxxxxxxxxx.nextInt(2) == 0) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(afi.ag);
               } else {
                  snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(afi.aC);
               }
            } else if (snowmanxxxxxxxxxxxxxxxxxxxxx == 10) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(afi.p);
            } else if (snowmanxxxxxxxxxxxxxxxxxxxxx == 8) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(afi.q);
            } else if (snowmanxxxxxxxxxxxxxxxxxxxxx > 4) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(afi.b);
            } else if (snowmanxxxxxxxxxxxxxxxxxxxxx > 0) {
               snowmanxxxxxxxxxxxxxxxxxxxxxx = this.a(afi.d);
            }

            this.j.P().a(bmh.g);
            this.a(snowmanxxxxxxxxxxxxxxxxxxxx * 16 - snowmanxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxx * 16 - snowmanxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, 16, 16);
         }
      }

      bfl.j();
      bfl.c(515);
      this.j.P().a(C);

      for (int snowmanxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxx < mr.e.size(); snowmanxxxxxxxxxxxxxxxxxx++) {
         mq snowmanxxxxxxxxxxxxxxxxxxx = mr.e.get(snowmanxxxxxxxxxxxxxxxxxx);
         if (snowmanxxxxxxxxxxxxxxxxxxx.c != null) {
            int snowmanxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.a * 24 - snowman + 11;
            int snowmanxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.b * 24 - snowmanx + 11;
            int snowmanxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.c.a * 24 - snowman + 11;
            int snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.c.b * 24 - snowmanx + 11;
            boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxx = this.E.a(snowmanxxxxxxxxxxxxxxxxxxx);
            boolean snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = this.E.b(snowmanxxxxxxxxxxxxxxxxxxx);
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = this.E.c(snowmanxxxxxxxxxxxxxxxxxxx);
            if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx <= 4) {
               int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = -16777216;
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = -6250336;
               } else if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxx) {
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx = -16711936;
               }

               this.a(snowmanxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               this.b(snowmanxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxx);
               if (snowmanxxxxxxxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxx - 11 - 7, snowmanxxxxxxxxxxxxxxxxxxxxx - 5, 114, 234, 7, 11);
               } else if (snowmanxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxx + 11, snowmanxxxxxxxxxxxxxxxxxxxxx - 5, 107, 234, 7, 11);
               } else if (snowmanxxxxxxxxxxxxxxxxxxxxx > snowmanxxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxx - 5, snowmanxxxxxxxxxxxxxxxxxxxxx - 11 - 7, 96, 234, 11, 7);
               } else if (snowmanxxxxxxxxxxxxxxxxxxxxx < snowmanxxxxxxxxxxxxxxxxxxxxxxx) {
                  this.b(snowmanxxxxxxxxxxxxxxxxxxxx - 5, snowmanxxxxxxxxxxxxxxxxxxxxx + 11, 96, 241, 11, 7);
               }
            }
         }
      }

      mq snowmanxxxxxxxxxxxxxxxxxxx = null;
      float snowmanxxxxxxxxxxxxxxxxxxxx = (snowman - snowmanxxxx) * this.r;
      float snowmanxxxxxxxxxxxxxxxxxxxxx = (snowman - snowmanxxxxx) * this.r;
      avc.c();
      bfl.f();
      bfl.B();
      bfl.g();

      for (int snowmanxxxxxxxxxxxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxxxxxxxxxxxx < mr.e.size(); snowmanxxxxxxxxxxxxxxxxxxxxxx++) {
         mq snowmanxxxxxxxxxxxxxxxxxxxxxxx = mr.e.get(snowmanxxxxxxxxxxxxxxxxxxxxxx);
         int snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx.a * 24 - snowman;
         int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx.b * 24 - snowmanx;
         if (snowmanxxxxxxxxxxxxxxxxxxxxxxxx >= -24
            && snowmanxxxxxxxxxxxxxxxxxxxxxxxxx >= -24
            && snowmanxxxxxxxxxxxxxxxxxxxxxxxx <= 224.0F * this.r
            && snowmanxxxxxxxxxxxxxxxxxxxxxxxxx <= 155.0F * this.r) {
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx = this.E.c(snowmanxxxxxxxxxxxxxxxxxxxxxxx);
            if (this.E.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx)) {
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.75F;
               bfl.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else if (this.E.b(snowmanxxxxxxxxxxxxxxxxxxxxxxx)) {
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 1.0F;
               bfl.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx < 3) {
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.3F;
               bfl.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx == 3) {
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.2F;
               bfl.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            } else {
               if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxx != 4) {
                  continue;
               }

               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.1F;
               bfl.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
            }

            this.j.P().a(C);
            if (snowmanxxxxxxxxxxxxxxxxxxxxxxx.g()) {
               this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxx - 2, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - 2, 26, 202, 26, 26);
            } else {
               this.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxx - 2, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - 2, 0, 202, 26, 26);
            }

            if (!this.E.b(snowmanxxxxxxxxxxxxxxxxxxxxxxx)) {
               float snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = 0.1F;
               bfl.c(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx, 1.0F);
               this.k.a(false);
            }

            bfl.e();
            bfl.o();
            this.k.b(snowmanxxxxxxxxxxxxxxxxxxxxxxx.d, snowmanxxxxxxxxxxxxxxxxxxxxxxxx + 3, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 3);
            bfl.b(770, 771);
            bfl.f();
            if (!this.E.b(snowmanxxxxxxxxxxxxxxxxxxxxxxx)) {
               this.k.a(true);
            }

            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            if (snowmanxxxxxxxxxxxxxxxxxxxx >= snowmanxxxxxxxxxxxxxxxxxxxxxxxx
               && snowmanxxxxxxxxxxxxxxxxxxxx <= snowmanxxxxxxxxxxxxxxxxxxxxxxxx + 22
               && snowmanxxxxxxxxxxxxxxxxxxxxx >= snowmanxxxxxxxxxxxxxxxxxxxxxxxxx
               && snowmanxxxxxxxxxxxxxxxxxxxxx <= snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + 22) {
               snowmanxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxxxxxx;
            }
         }
      }

      bfl.i();
      bfl.l();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      this.j.P().a(C);
      this.b(snowmanxx, snowmanxxx, 0, 0, this.f, this.g);
      this.e = 0.0F;
      bfl.c(515);
      bfl.i();
      bfl.w();
      super.a(snowman, snowman, snowman);
      if (snowmanxxxxxxxxxxxxxxxxxxx != null) {
         String snowmanxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.e().c();
         String snowmanxxxxxxxxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxxxxx.f();
         int snowmanxxxxxxxxxxxxxxxxxxxxxxxxx = snowman + 12;
         int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx = snowman - 4;
         int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.E.c(snowmanxxxxxxxxxxxxxxxxxxx);
         if (this.E.b(snowmanxxxxxxxxxxxxxxxxxxx)) {
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(this.q.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx), 120);
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.q.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            if (this.E.a(snowmanxxxxxxxxxxxxxxxxxxx)) {
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx += 12;
            }

            this.a(
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3 + 12,
               -1073741824,
               -1073741824
            );
            this.q.a(snowmanxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, -6250336);
            if (this.E.a(snowmanxxxxxxxxxxxxxxxxxxx)) {
               this.q
                  .a(
                     bnq.a("achievement.taken"),
                     (float)snowmanxxxxxxxxxxxxxxxxxxxxxxxxx,
                     (float)(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 4),
                     -7302913
                  );
            }
         } else if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx == 3) {
            snowmanxxxxxxxxxxxxxxxxxxxxxxx = bnq.a("achievement.unknown");
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(this.q.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx), 120);
            String snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new fb("achievement.requires", snowmanxxxxxxxxxxxxxxxxxxx.c.e()).c();
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.q.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.a(
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12 + 3,
               -1073741824,
               -1073741824
            );
            this.q
               .a(
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12,
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  -9416624
               );
         } else if (snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxx < 3) {
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Math.max(this.q.a(snowmanxxxxxxxxxxxxxxxxxxxxxxx), 120);
            String snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = new fb("achievement.requires", snowmanxxxxxxxxxxxxxxxxxxx.c.e()).c();
            int snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = this.q.b(snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx);
            this.a(
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx - 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 3,
               snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12 + 3,
               -1073741824,
               -1073741824
            );
            this.q
               .a(
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxx,
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx + 12,
                  snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  -9416624
               );
         } else {
            snowmanxxxxxxxxxxxxxxxxxxxxxxx = null;
         }

         if (snowmanxxxxxxxxxxxxxxxxxxxxxxx != null) {
            this.q
               .a(
                  snowmanxxxxxxxxxxxxxxxxxxxxxxx,
                  (float)snowmanxxxxxxxxxxxxxxxxxxxxxxxxx,
                  (float)snowmanxxxxxxxxxxxxxxxxxxxxxxxxxxxx,
                  this.E.b(snowmanxxxxxxxxxxxxxxxxxxx) ? (snowmanxxxxxxxxxxxxxxxxxxx.g() ? -128 : -1) : (snowmanxxxxxxxxxxxxxxxxxxx.g() ? -8355776 : -8355712)
               );
         }
      }

      bfl.j();
      bfl.e();
      avc.a();
   }

   private bmi a(afh var1) {
      return ave.A().ae().a().a(snowman.Q());
   }

   @Override
   public boolean d() {
      return !this.F;
   }
}
