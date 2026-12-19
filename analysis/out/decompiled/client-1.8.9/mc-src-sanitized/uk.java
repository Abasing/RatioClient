import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.List;

public class uk extends vv implements uc, vx {
   private float[] a = new float[2];
   private float[] b = new float[2];
   private float[] c = new float[2];
   private float[] bm = new float[2];
   private int[] bn = new int[2];
   private int[] bo = new int[2];
   private int bp;
   private static final Predicate<pk> bq = new Predicate<pk>() {
      public boolean a(pk var1) {
         return snowman instanceof pr && ((pr)snowman).bz() != pw.b;
      }
   };

   public uk(adm var1) {
      super(snowman);
      this.i(this.bu());
      this.a(0.9F, 3.5F);
      this.ab = true;
      ((sv)this.s()).d(true);
      this.i.a(0, new ra(this));
      this.i.a(2, new sa(this, 1.0, 40, 20.0F));
      this.i.a(5, new rz(this, 1.0));
      this.i.a(6, new ri(this, wn.class, 8.0F));
      this.i.a(7, new ry(this));
      this.bi.a(1, new sm(this, false));
      this.bi.a(2, new sp<>(this, ps.class, 0, false, false, bq));
      this.b_ = 50;
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(17, new Integer(0));
      this.ac.a(18, new Integer(0));
      this.ac.a(19, new Integer(0));
      this.ac.a(20, new Integer(0));
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Invul", this.cl());
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.r(snowman.f("Invul"));
   }

   @Override
   protected String z() {
      return "mob.wither.idle";
   }

   @Override
   protected String bo() {
      return "mob.wither.hurt";
   }

   @Override
   protected String bp() {
      return "mob.wither.death";
   }

   @Override
   public void m() {
      this.w *= 0.6F;
      if (!this.o.D && this.s(0) > 0) {
         pk snowman = this.o.a(this.s(0));
         if (snowman != null) {
            if (this.t < snowman.t || !this.cm() && this.t < snowman.t + 5.0) {
               if (this.w < 0.0) {
                  this.w = 0.0;
               }

               this.w = this.w + (0.5 - this.w) * 0.6F;
            }

            double snowmanx = snowman.s - this.s;
            double snowmanxx = snowman.u - this.u;
            double snowmanxxx = snowmanx * snowmanx + snowmanxx * snowmanxx;
            if (snowmanxxx > 9.0) {
               double snowmanxxxx = ns.a(snowmanxxx);
               this.v = this.v + (snowmanx / snowmanxxxx * 0.5 - this.v) * 0.6F;
               this.x = this.x + (snowmanxx / snowmanxxxx * 0.5 - this.x) * 0.6F;
            }
         }
      }

      if (this.v * this.v + this.x * this.x > 0.05F) {
         this.y = (float)ns.b(this.x, this.v) * (180.0F / (float)Math.PI) - 90.0F;
      }

      super.m();

      for (int snowman = 0; snowman < 2; snowman++) {
         this.bm[snowman] = this.b[snowman];
         this.c[snowman] = this.a[snowman];
      }

      for (int snowman = 0; snowman < 2; snowman++) {
         int snowmanx = this.s(snowman + 1);
         pk snowmanxx = null;
         if (snowmanx > 0) {
            snowmanxx = this.o.a(snowmanx);
         }

         if (snowmanxx != null) {
            double snowmanxxx = this.t(snowman + 1);
            double snowmanxxxx = this.u(snowman + 1);
            double snowmanxxxxx = this.v(snowman + 1);
            double snowmanxxxxxx = snowmanxx.s - snowmanxxx;
            double snowmanxxxxxxx = snowmanxx.t + snowmanxx.aS() - snowmanxxxx;
            double snowmanxxxxxxxx = snowmanxx.u - snowmanxxxxx;
            double snowmanxxxxxxxxx = ns.a(snowmanxxxxxx * snowmanxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx);
            float snowmanxxxxxxxxxx = (float)(ns.b(snowmanxxxxxxxx, snowmanxxxxxx) * 180.0 / (float) Math.PI) - 90.0F;
            float snowmanxxxxxxxxxxx = (float)(-(ns.b(snowmanxxxxxxx, snowmanxxxxxxxxx) * 180.0 / (float) Math.PI));
            this.a[snowman] = this.b(this.a[snowman], snowmanxxxxxxxxxxx, 40.0F);
            this.b[snowman] = this.b(this.b[snowman], snowmanxxxxxxxxxx, 10.0F);
         } else {
            this.b[snowman] = this.b(this.b[snowman], this.aI, 10.0F);
         }
      }

      boolean snowman = this.cm();

      for (int snowmanxxx = 0; snowmanxxx < 3; snowmanxxx++) {
         double snowmanxxxx = this.t(snowmanxxx);
         double snowmanxxxxx = this.u(snowmanxxx);
         double snowmanxxxxxx = this.v(snowmanxxx);
         this.o.a(cy.l, snowmanxxxx + this.V.nextGaussian() * 0.3F, snowmanxxxxx + this.V.nextGaussian() * 0.3F, snowmanxxxxxx + this.V.nextGaussian() * 0.3F, 0.0, 0.0, 0.0);
         if (snowman && this.o.s.nextInt(4) == 0) {
            this.o
               .a(cy.p, snowmanxxxx + this.V.nextGaussian() * 0.3F, snowmanxxxxx + this.V.nextGaussian() * 0.3F, snowmanxxxxxx + this.V.nextGaussian() * 0.3F, 0.7F, 0.7F, 0.5);
         }
      }

      if (this.cl() > 0) {
         for (int snowmanxxxx = 0; snowmanxxxx < 3; snowmanxxxx++) {
            this.o.a(cy.p, this.s + this.V.nextGaussian() * 1.0, this.t + this.V.nextFloat() * 3.3F, this.u + this.V.nextGaussian() * 1.0, 0.7F, 0.7F, 0.9F);
         }
      }
   }

   @Override
   protected void E() {
      if (this.cl() > 0) {
         int snowman = this.cl() - 1;
         if (snowman <= 0) {
            this.o.a(this, this.s, this.t + this.aS(), this.u, 7.0F, false, this.o.Q().b("mobGriefing"));
            this.o.a(1013, new cj(this), 0);
         }

         this.r(snowman);
         if (this.W % 10 == 0) {
            this.h(10.0F);
         }
      } else {
         super.E();

         for (int snowmanx = 1; snowmanx < 3; snowmanx++) {
            if (this.W >= this.bn[snowmanx - 1]) {
               this.bn[snowmanx - 1] = this.W + 10 + this.V.nextInt(10);
               if ((this.o.aa() == oj.c || this.o.aa() == oj.d) && this.bo[snowmanx - 1]++ > 15) {
                  float snowmanxx = 10.0F;
                  float snowmanxxx = 5.0F;
                  double snowmanxxxx = ns.a(this.V, this.s - snowmanxx, this.s + snowmanxx);
                  double snowmanxxxxx = ns.a(this.V, this.t - snowmanxxx, this.t + snowmanxxx);
                  double snowmanxxxxxx = ns.a(this.V, this.u - snowmanxx, this.u + snowmanxx);
                  this.a(snowmanx + 1, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, true);
                  this.bo[snowmanx - 1] = 0;
               }

               int snowmanxx = this.s(snowmanx);
               if (snowmanxx > 0) {
                  pk snowmanxxx = this.o.a(snowmanxx);
                  if (snowmanxxx == null || !snowmanxxx.ai() || this.h(snowmanxxx) > 900.0 || !this.t(snowmanxxx)) {
                     this.b(snowmanx, 0);
                  } else if (snowmanxxx instanceof wn && ((wn)snowmanxxx).bA.a) {
                     this.b(snowmanx, 0);
                  } else {
                     this.a(snowmanx + 1, (pr)snowmanxxx);
                     this.bn[snowmanx - 1] = this.W + 40 + this.V.nextInt(20);
                     this.bo[snowmanx - 1] = 0;
                  }
               } else {
                  List<pr> snowmanxxx = this.o.a(pr.class, this.aR().b(20.0, 8.0, 20.0), Predicates.and(bq, po.d));

                  for (int snowmanxxxx = 0; snowmanxxxx < 10 && !snowmanxxx.isEmpty(); snowmanxxxx++) {
                     pr snowmanxxxxx = snowmanxxx.get(this.V.nextInt(snowmanxxx.size()));
                     if (snowmanxxxxx != this && snowmanxxxxx.ai() && this.t(snowmanxxxxx)) {
                        if (snowmanxxxxx instanceof wn) {
                           if (!((wn)snowmanxxxxx).bA.a) {
                              this.b(snowmanx, snowmanxxxxx.F());
                           }
                        } else {
                           this.b(snowmanx, snowmanxxxxx.F());
                        }
                        break;
                     }

                     snowmanxxx.remove(snowmanxxxxx);
                  }
               }
            }
         }

         if (this.u() != null) {
            this.b(0, this.u().F());
         } else {
            this.b(0, 0);
         }

         if (this.bp > 0) {
            this.bp--;
            if (this.bp == 0 && this.o.Q().b("mobGriefing")) {
               int snowmanxx = ns.c(this.t);
               int snowmanxxx = ns.c(this.s);
               int snowmanxxxx = ns.c(this.u);
               boolean snowmanxxxxx = false;

               for (int snowmanxxxxxx = -1; snowmanxxxxxx <= 1; snowmanxxxxxx++) {
                  for (int snowmanxxxxxxx = -1; snowmanxxxxxxx <= 1; snowmanxxxxxxx++) {
                     for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx <= 3; snowmanxxxxxxxx++) {
                        int snowmanxxxxxxxxx = snowmanxxx + snowmanxxxxxx;
                        int snowmanxxxxxxxxxx = snowmanxx + snowmanxxxxxxxx;
                        int snowmanxxxxxxxxxxx = snowmanxxxx + snowmanxxxxxxx;
                        cj snowmanxxxxxxxxxxxx = new cj(snowmanxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx);
                        afh snowmanxxxxxxxxxxxxx = this.o.p(snowmanxxxxxxxxxxxx).c();
                        if (snowmanxxxxxxxxxxxxx.t() != arm.a && a(snowmanxxxxxxxxxxxxx)) {
                           snowmanxxxxx = this.o.b(snowmanxxxxxxxxxxxx, true) || snowmanxxxxx;
                        }
                     }
                  }
               }

               if (snowmanxxxxx) {
                  this.o.a(null, 1012, new cj(this), 0);
               }
            }
         }

         if (this.W % 20 == 0) {
            this.h(1.0F);
         }
      }
   }

   public static boolean a(afh var0) {
      return snowman != afi.h && snowman != afi.bF && snowman != afi.bG && snowman != afi.bX && snowman != afi.cv;
   }

   @Override
   public void n() {
      this.r(220);
      this.i(this.bu() / 3.0F);
   }

   @Override
   public void aA() {
   }

   @Override
   public int br() {
      return 4;
   }

   private double t(int var1) {
      if (snowman <= 0) {
         return this.s;
      } else {
         float snowman = (this.aI + 180 * (snowman - 1)) / 180.0F * (float) Math.PI;
         float snowmanx = ns.b(snowman);
         return this.s + snowmanx * 1.3;
      }
   }

   private double u(int var1) {
      return snowman <= 0 ? this.t + 3.0 : this.t + 2.2;
   }

   private double v(int var1) {
      if (snowman <= 0) {
         return this.u;
      } else {
         float snowman = (this.aI + 180 * (snowman - 1)) / 180.0F * (float) Math.PI;
         float snowmanx = ns.a(snowman);
         return this.u + snowmanx * 1.3;
      }
   }

   private float b(float var1, float var2, float var3) {
      float snowman = ns.g(snowman - snowman);
      if (snowman > snowman) {
         snowman = snowman;
      }

      if (snowman < -snowman) {
         snowman = -snowman;
      }

      return snowman + snowman;
   }

   private void a(int var1, pr var2) {
      this.a(snowman, snowman.s, snowman.t + snowman.aS() * 0.5, snowman.u, snowman == 0 && this.V.nextFloat() < 0.001F);
   }

   private void a(int var1, double var2, double var4, double var6, boolean var8) {
      this.o.a(null, 1014, new cj(this), 0);
      double snowman = this.t(snowman);
      double snowmanx = this.u(snowman);
      double snowmanxx = this.v(snowman);
      double snowmanxxx = snowman - snowman;
      double snowmanxxxx = snowman - snowmanx;
      double snowmanxxxxx = snowman - snowmanxx;
      xd snowmanxxxxxx = new xd(this.o, this, snowmanxxx, snowmanxxxx, snowmanxxxxx);
      if (snowman) {
         snowmanxxxxxx.a(true);
      }

      snowmanxxxxxx.t = snowmanx;
      snowmanxxxxxx.s = snowman;
      snowmanxxxxxx.u = snowmanxx;
      this.o.d(snowmanxxxxxx);
   }

   @Override
   public void a(pr var1, float var2) {
      this.a(0, snowman);
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else if (snowman == ow.f || snowman.j() instanceof uk) {
         return false;
      } else if (this.cl() > 0 && snowman != ow.j) {
         return false;
      } else {
         if (this.cm()) {
            pk snowman = snowman.i();
            if (snowman instanceof wq) {
               return false;
            }
         }

         pk snowman = snowman.j();
         if (snowman != null && !(snowman instanceof wn) && snowman instanceof pr && ((pr)snowman).bz() == this.bz()) {
            return false;
         } else {
            if (this.bp <= 0) {
               this.bp = 20;
            }

            for (int snowmanx = 0; snowmanx < this.bo.length; snowmanx++) {
               this.bo[snowmanx] = this.bo[snowmanx] + 3;
            }

            return super.a(snowman, snowman);
         }
      }
   }

   @Override
   protected void b(boolean var1, int var2) {
      uz snowman = this.a(zy.bZ, 1);
      if (snowman != null) {
         snowman.u();
      }

      if (!this.o.D) {
         for (wn snowmanx : this.o.a(wn.class, this.aR().b(50.0, 100.0, 50.0))) {
            snowmanx.b(mr.J);
         }
      }
   }

   @Override
   protected void D() {
      this.aQ = 0;
   }

   @Override
   public int b(float var1) {
      return 15728880;
   }

   @Override
   public void e(float var1, float var2) {
   }

   @Override
   public void c(pf var1) {
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(300.0);
      this.a(vy.d).a(0.6F);
      this.a(vy.b).a(40.0);
   }

   public float a(int var1) {
      return this.b[snowman];
   }

   public float b(int var1) {
      return this.a[snowman];
   }

   public int cl() {
      return this.ac.c(20);
   }

   public void r(int var1) {
      this.ac.b(20, snowman);
   }

   public int s(int var1) {
      return this.ac.c(17 + snowman);
   }

   public void b(int var1, int var2) {
      this.ac.b(17 + snowman, snowman);
   }

   public boolean cm() {
      return this.bn() <= this.bu() / 2.0F;
   }

   @Override
   public pw bz() {
      return pw.b;
   }

   @Override
   public void a(pk var1) {
      this.m = null;
   }
}
