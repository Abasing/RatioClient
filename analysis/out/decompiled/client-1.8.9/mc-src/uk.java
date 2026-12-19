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
         return ☃ instanceof pr && ((pr)☃).bz() != pw.b;
      }
   };

   public uk(adm var1) {
      super(☃);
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
      super.b(☃);
      ☃.a("Invul", this.cl());
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.r(☃.f("Invul"));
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
         pk ☃ = this.o.a(this.s(0));
         if (☃ != null) {
            if (this.t < ☃.t || !this.cm() && this.t < ☃.t + 5.0) {
               if (this.w < 0.0) {
                  this.w = 0.0;
               }

               this.w = this.w + (0.5 - this.w) * 0.6F;
            }

            double ☃x = ☃.s - this.s;
            double ☃xx = ☃.u - this.u;
            double ☃xxx = ☃x * ☃x + ☃xx * ☃xx;
            if (☃xxx > 9.0) {
               double ☃xxxx = ns.a(☃xxx);
               this.v = this.v + (☃x / ☃xxxx * 0.5 - this.v) * 0.6F;
               this.x = this.x + (☃xx / ☃xxxx * 0.5 - this.x) * 0.6F;
            }
         }
      }

      if (this.v * this.v + this.x * this.x > 0.05F) {
         this.y = (float)ns.b(this.x, this.v) * (180.0F / (float)Math.PI) - 90.0F;
      }

      super.m();

      for (int ☃ = 0; ☃ < 2; ☃++) {
         this.bm[☃] = this.b[☃];
         this.c[☃] = this.a[☃];
      }

      for (int ☃ = 0; ☃ < 2; ☃++) {
         int ☃x = this.s(☃ + 1);
         pk ☃xx = null;
         if (☃x > 0) {
            ☃xx = this.o.a(☃x);
         }

         if (☃xx != null) {
            double ☃xxx = this.t(☃ + 1);
            double ☃xxxx = this.u(☃ + 1);
            double ☃xxxxx = this.v(☃ + 1);
            double ☃xxxxxx = ☃xx.s - ☃xxx;
            double ☃xxxxxxx = ☃xx.t + ☃xx.aS() - ☃xxxx;
            double ☃xxxxxxxx = ☃xx.u - ☃xxxxx;
            double ☃xxxxxxxxx = ns.a(☃xxxxxx * ☃xxxxxx + ☃xxxxxxxx * ☃xxxxxxxx);
            float ☃xxxxxxxxxx = (float)(ns.b(☃xxxxxxxx, ☃xxxxxx) * 180.0 / (float) Math.PI) - 90.0F;
            float ☃xxxxxxxxxxx = (float)(-(ns.b(☃xxxxxxx, ☃xxxxxxxxx) * 180.0 / (float) Math.PI));
            this.a[☃] = this.b(this.a[☃], ☃xxxxxxxxxxx, 40.0F);
            this.b[☃] = this.b(this.b[☃], ☃xxxxxxxxxx, 10.0F);
         } else {
            this.b[☃] = this.b(this.b[☃], this.aI, 10.0F);
         }
      }

      boolean ☃ = this.cm();

      for (int ☃xxx = 0; ☃xxx < 3; ☃xxx++) {
         double ☃xxxx = this.t(☃xxx);
         double ☃xxxxx = this.u(☃xxx);
         double ☃xxxxxx = this.v(☃xxx);
         this.o.a(cy.l, ☃xxxx + this.V.nextGaussian() * 0.3F, ☃xxxxx + this.V.nextGaussian() * 0.3F, ☃xxxxxx + this.V.nextGaussian() * 0.3F, 0.0, 0.0, 0.0);
         if (☃ && this.o.s.nextInt(4) == 0) {
            this.o
               .a(cy.p, ☃xxxx + this.V.nextGaussian() * 0.3F, ☃xxxxx + this.V.nextGaussian() * 0.3F, ☃xxxxxx + this.V.nextGaussian() * 0.3F, 0.7F, 0.7F, 0.5);
         }
      }

      if (this.cl() > 0) {
         for (int ☃xxxx = 0; ☃xxxx < 3; ☃xxxx++) {
            this.o.a(cy.p, this.s + this.V.nextGaussian() * 1.0, this.t + this.V.nextFloat() * 3.3F, this.u + this.V.nextGaussian() * 1.0, 0.7F, 0.7F, 0.9F);
         }
      }
   }

   @Override
   protected void E() {
      if (this.cl() > 0) {
         int ☃ = this.cl() - 1;
         if (☃ <= 0) {
            this.o.a(this, this.s, this.t + this.aS(), this.u, 7.0F, false, this.o.Q().b("mobGriefing"));
            this.o.a(1013, new cj(this), 0);
         }

         this.r(☃);
         if (this.W % 10 == 0) {
            this.h(10.0F);
         }
      } else {
         super.E();

         for (int ☃x = 1; ☃x < 3; ☃x++) {
            if (this.W >= this.bn[☃x - 1]) {
               this.bn[☃x - 1] = this.W + 10 + this.V.nextInt(10);
               if ((this.o.aa() == oj.c || this.o.aa() == oj.d) && this.bo[☃x - 1]++ > 15) {
                  float ☃xx = 10.0F;
                  float ☃xxx = 5.0F;
                  double ☃xxxx = ns.a(this.V, this.s - ☃xx, this.s + ☃xx);
                  double ☃xxxxx = ns.a(this.V, this.t - ☃xxx, this.t + ☃xxx);
                  double ☃xxxxxx = ns.a(this.V, this.u - ☃xx, this.u + ☃xx);
                  this.a(☃x + 1, ☃xxxx, ☃xxxxx, ☃xxxxxx, true);
                  this.bo[☃x - 1] = 0;
               }

               int ☃xx = this.s(☃x);
               if (☃xx > 0) {
                  pk ☃xxx = this.o.a(☃xx);
                  if (☃xxx == null || !☃xxx.ai() || this.h(☃xxx) > 900.0 || !this.t(☃xxx)) {
                     this.b(☃x, 0);
                  } else if (☃xxx instanceof wn && ((wn)☃xxx).bA.a) {
                     this.b(☃x, 0);
                  } else {
                     this.a(☃x + 1, (pr)☃xxx);
                     this.bn[☃x - 1] = this.W + 40 + this.V.nextInt(20);
                     this.bo[☃x - 1] = 0;
                  }
               } else {
                  List<pr> ☃xxx = this.o.a(pr.class, this.aR().b(20.0, 8.0, 20.0), Predicates.and(bq, po.d));

                  for (int ☃xxxx = 0; ☃xxxx < 10 && !☃xxx.isEmpty(); ☃xxxx++) {
                     pr ☃xxxxx = ☃xxx.get(this.V.nextInt(☃xxx.size()));
                     if (☃xxxxx != this && ☃xxxxx.ai() && this.t(☃xxxxx)) {
                        if (☃xxxxx instanceof wn) {
                           if (!((wn)☃xxxxx).bA.a) {
                              this.b(☃x, ☃xxxxx.F());
                           }
                        } else {
                           this.b(☃x, ☃xxxxx.F());
                        }
                        break;
                     }

                     ☃xxx.remove(☃xxxxx);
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
               int ☃xx = ns.c(this.t);
               int ☃xxx = ns.c(this.s);
               int ☃xxxx = ns.c(this.u);
               boolean ☃xxxxx = false;

               for (int ☃xxxxxx = -1; ☃xxxxxx <= 1; ☃xxxxxx++) {
                  for (int ☃xxxxxxx = -1; ☃xxxxxxx <= 1; ☃xxxxxxx++) {
                     for (int ☃xxxxxxxx = 0; ☃xxxxxxxx <= 3; ☃xxxxxxxx++) {
                        int ☃xxxxxxxxx = ☃xxx + ☃xxxxxx;
                        int ☃xxxxxxxxxx = ☃xx + ☃xxxxxxxx;
                        int ☃xxxxxxxxxxx = ☃xxxx + ☃xxxxxxx;
                        cj ☃xxxxxxxxxxxx = new cj(☃xxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxx);
                        afh ☃xxxxxxxxxxxxx = this.o.p(☃xxxxxxxxxxxx).c();
                        if (☃xxxxxxxxxxxxx.t() != arm.a && a(☃xxxxxxxxxxxxx)) {
                           ☃xxxxx = this.o.b(☃xxxxxxxxxxxx, true) || ☃xxxxx;
                        }
                     }
                  }
               }

               if (☃xxxxx) {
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
      return ☃ != afi.h && ☃ != afi.bF && ☃ != afi.bG && ☃ != afi.bX && ☃ != afi.cv;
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
      if (☃ <= 0) {
         return this.s;
      } else {
         float ☃ = (this.aI + 180 * (☃ - 1)) / 180.0F * (float) Math.PI;
         float ☃x = ns.b(☃);
         return this.s + ☃x * 1.3;
      }
   }

   private double u(int var1) {
      return ☃ <= 0 ? this.t + 3.0 : this.t + 2.2;
   }

   private double v(int var1) {
      if (☃ <= 0) {
         return this.u;
      } else {
         float ☃ = (this.aI + 180 * (☃ - 1)) / 180.0F * (float) Math.PI;
         float ☃x = ns.a(☃);
         return this.u + ☃x * 1.3;
      }
   }

   private float b(float var1, float var2, float var3) {
      float ☃ = ns.g(☃ - ☃);
      if (☃ > ☃) {
         ☃ = ☃;
      }

      if (☃ < -☃) {
         ☃ = -☃;
      }

      return ☃ + ☃;
   }

   private void a(int var1, pr var2) {
      this.a(☃, ☃.s, ☃.t + ☃.aS() * 0.5, ☃.u, ☃ == 0 && this.V.nextFloat() < 0.001F);
   }

   private void a(int var1, double var2, double var4, double var6, boolean var8) {
      this.o.a(null, 1014, new cj(this), 0);
      double ☃ = this.t(☃);
      double ☃x = this.u(☃);
      double ☃xx = this.v(☃);
      double ☃xxx = ☃ - ☃;
      double ☃xxxx = ☃ - ☃x;
      double ☃xxxxx = ☃ - ☃xx;
      xd ☃xxxxxx = new xd(this.o, this, ☃xxx, ☃xxxx, ☃xxxxx);
      if (☃) {
         ☃xxxxxx.a(true);
      }

      ☃xxxxxx.t = ☃x;
      ☃xxxxxx.s = ☃;
      ☃xxxxxx.u = ☃xx;
      this.o.d(☃xxxxxx);
   }

   @Override
   public void a(pr var1, float var2) {
      this.a(0, ☃);
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else if (☃ == ow.f || ☃.j() instanceof uk) {
         return false;
      } else if (this.cl() > 0 && ☃ != ow.j) {
         return false;
      } else {
         if (this.cm()) {
            pk ☃ = ☃.i();
            if (☃ instanceof wq) {
               return false;
            }
         }

         pk ☃ = ☃.j();
         if (☃ != null && !(☃ instanceof wn) && ☃ instanceof pr && ((pr)☃).bz() == this.bz()) {
            return false;
         } else {
            if (this.bp <= 0) {
               this.bp = 20;
            }

            for (int ☃x = 0; ☃x < this.bo.length; ☃x++) {
               this.bo[☃x] = this.bo[☃x] + 3;
            }

            return super.a(☃, ☃);
         }
      }
   }

   @Override
   protected void b(boolean var1, int var2) {
      uz ☃ = this.a(zy.bZ, 1);
      if (☃ != null) {
         ☃.u();
      }

      if (!this.o.D) {
         for (wn ☃x : this.o.a(wn.class, this.aR().b(50.0, 100.0, 50.0))) {
            ☃x.b(mr.J);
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
      return this.b[☃];
   }

   public float b(int var1) {
      return this.a[☃];
   }

   public int cl() {
      return this.ac.c(20);
   }

   public void r(int var1) {
      this.ac.b(20, ☃);
   }

   public int s(int var1) {
      return this.ac.c(17 + ☃);
   }

   public void b(int var1, int var2) {
      this.ac.b(17 + ☃, ☃);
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
