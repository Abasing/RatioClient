import java.util.List;

public class ux extends pk {
   private boolean a = true;
   private double b = 0.07;
   private int c;
   private double d;
   private double e;
   private double f;
   private double g;
   private double h;
   private double i;
   private double ar;
   private double as;

   public ux(adm var1) {
      super(☃);
      this.k = true;
      this.a(1.5F, 0.6F);
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected void h() {
      this.ac.a(17, new Integer(0));
      this.ac.a(18, new Integer(1));
      this.ac.a(19, new Float(0.0F));
   }

   @Override
   public aug j(pk var1) {
      return ☃.aR();
   }

   @Override
   public aug S() {
      return this.aR();
   }

   @Override
   public boolean ae() {
      return true;
   }

   public ux(adm var1, double var2, double var4, double var6) {
      this(☃);
      this.b(☃, ☃, ☃);
      this.v = 0.0;
      this.w = 0.0;
      this.x = 0.0;
      this.p = ☃;
      this.q = ☃;
      this.r = ☃;
   }

   @Override
   public double an() {
      return -0.3;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else if (!this.o.D && !this.I) {
         if (this.l != null && this.l == ☃.j() && ☃ instanceof oy) {
            return false;
         } else {
            this.b(-this.m());
            this.a(10);
            this.a(this.j() + ☃ * 10.0F);
            this.ac();
            boolean ☃ = ☃.j() instanceof wn && ((wn)☃.j()).bA.d;
            if (☃ || this.j() > 40.0F) {
               if (this.l != null) {
                  this.l.a(this);
               }

               if (!☃ && this.o.Q().b("doEntityDrops")) {
                  this.a(zy.aE, 1, 0.0F);
               }

               this.J();
            }

            return true;
         }
      } else {
         return true;
      }
   }

   @Override
   public void ar() {
      this.b(-this.m());
      this.a(10);
      this.a(this.j() * 11.0F);
   }

   @Override
   public boolean ad() {
      return !this.I;
   }

   @Override
   public void a(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10) {
      if (☃ && this.l != null) {
         this.p = this.s = ☃;
         this.q = this.t = ☃;
         this.r = this.u = ☃;
         this.y = ☃;
         this.z = ☃;
         this.c = 0;
         this.b(☃, ☃, ☃);
         this.v = this.i = 0.0;
         this.w = this.ar = 0.0;
         this.x = this.as = 0.0;
      } else {
         if (this.a) {
            this.c = ☃ + 5;
         } else {
            double ☃ = ☃ - this.s;
            double ☃x = ☃ - this.t;
            double ☃xx = ☃ - this.u;
            double ☃xxx = ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
            if (!(☃xxx > 1.0)) {
               return;
            }

            this.c = 3;
         }

         this.d = ☃;
         this.e = ☃;
         this.f = ☃;
         this.g = ☃;
         this.h = ☃;
         this.v = this.i;
         this.w = this.ar;
         this.x = this.as;
      }
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.i = this.v = ☃;
      this.ar = this.w = ☃;
      this.as = this.x = ☃;
   }

   @Override
   public void t_() {
      super.t_();
      if (this.l() > 0) {
         this.a(this.l() - 1);
      }

      if (this.j() > 0.0F) {
         this.a(this.j() - 1.0F);
      }

      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      int ☃ = 5;
      double ☃x = 0.0;

      for (int ☃xx = 0; ☃xx < ☃; ☃xx++) {
         double ☃xxx = this.aR().b + (this.aR().e - this.aR().b) * (☃xx + 0) / ☃ - 0.125;
         double ☃xxxx = this.aR().b + (this.aR().e - this.aR().b) * (☃xx + 1) / ☃ - 0.125;
         aug ☃xxxxx = new aug(this.aR().a, ☃xxx, this.aR().c, this.aR().d, ☃xxxx, this.aR().f);
         if (this.o.b(☃xxxxx, arm.h)) {
            ☃x += 1.0 / ☃;
         }
      }

      double ☃xxx = Math.sqrt(this.v * this.v + this.x * this.x);
      if (☃xxx > 0.2975) {
         double ☃xxxx = Math.cos(this.y * Math.PI / 180.0);
         double ☃xxxxx = Math.sin(this.y * Math.PI / 180.0);

         for (int ☃xxxxxx = 0; ☃xxxxxx < 1.0 + ☃xxx * 60.0; ☃xxxxxx++) {
            double ☃xxxxxxx = this.V.nextFloat() * 2.0F - 1.0F;
            double ☃xxxxxxxx = (this.V.nextInt(2) * 2 - 1) * 0.7;
            if (this.V.nextBoolean()) {
               double ☃xxxxxxxxx = this.s - ☃xxxx * ☃xxxxxxx * 0.8 + ☃xxxxx * ☃xxxxxxxx;
               double ☃xxxxxxxxxx = this.u - ☃xxxxx * ☃xxxxxxx * 0.8 - ☃xxxx * ☃xxxxxxxx;
               this.o.a(cy.f, ☃xxxxxxxxx, this.t - 0.125, ☃xxxxxxxxxx, this.v, this.w, this.x);
            } else {
               double ☃xxxxxxxxx = this.s + ☃xxxx + ☃xxxxx * ☃xxxxxxx * 0.7;
               double ☃xxxxxxxxxx = this.u + ☃xxxxx - ☃xxxx * ☃xxxxxxx * 0.7;
               this.o.a(cy.f, ☃xxxxxxxxx, this.t - 0.125, ☃xxxxxxxxxx, this.v, this.w, this.x);
            }
         }
      }

      if (this.o.D && this.a) {
         if (this.c > 0) {
            double ☃xxxx = this.s + (this.d - this.s) / this.c;
            double ☃xxxxx = this.t + (this.e - this.t) / this.c;
            double ☃xxxxxxx = this.u + (this.f - this.u) / this.c;
            double ☃xxxxxxxx = ns.g(this.g - this.y);
            this.y = (float)(this.y + ☃xxxxxxxx / this.c);
            this.z = (float)(this.z + (this.h - this.z) / this.c);
            this.c--;
            this.b(☃xxxx, ☃xxxxx, ☃xxxxxxx);
            this.b(this.y, this.z);
         } else {
            double ☃xxxx = this.s + this.v;
            double ☃xxxxx = this.t + this.w;
            double ☃xxxxxxx = this.u + this.x;
            this.b(☃xxxx, ☃xxxxx, ☃xxxxxxx);
            if (this.C) {
               this.v *= 0.5;
               this.w *= 0.5;
               this.x *= 0.5;
            }

            this.v *= 0.99F;
            this.w *= 0.95F;
            this.x *= 0.99F;
         }
      } else {
         if (☃x < 1.0) {
            double ☃xxxx = ☃x * 2.0 - 1.0;
            this.w += 0.04F * ☃xxxx;
         } else {
            if (this.w < 0.0) {
               this.w /= 2.0;
            }

            this.w += 0.007F;
         }

         if (this.l instanceof pr) {
            pr ☃xxxx = (pr)this.l;
            float ☃xxxxx = this.l.y + -☃xxxx.aZ * 90.0F;
            this.v = this.v + -Math.sin(☃xxxxx * (float) Math.PI / 180.0F) * this.b * ☃xxxx.ba * 0.05F;
            this.x = this.x + Math.cos(☃xxxxx * (float) Math.PI / 180.0F) * this.b * ☃xxxx.ba * 0.05F;
         }

         double ☃xxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (☃xxxx > 0.35) {
            double ☃xxxxx = 0.35 / ☃xxxx;
            this.v *= ☃xxxxx;
            this.x *= ☃xxxxx;
            ☃xxxx = 0.35;
         }

         if (☃xxxx > ☃xxx && this.b < 0.35) {
            this.b = this.b + (0.35 - this.b) / 35.0;
            if (this.b > 0.35) {
               this.b = 0.35;
            }
         } else {
            this.b = this.b - (this.b - 0.07) / 35.0;
            if (this.b < 0.07) {
               this.b = 0.07;
            }
         }

         for (int ☃xxxxx = 0; ☃xxxxx < 4; ☃xxxxx++) {
            int ☃xxxxxxx = ns.c(this.s + (☃xxxxx % 2 - 0.5) * 0.8);
            int ☃xxxxxxxx = ns.c(this.u + (☃xxxxx / 2 - 0.5) * 0.8);

            for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 2; ☃xxxxxxxxx++) {
               int ☃xxxxxxxxxx = ns.c(this.t) + ☃xxxxxxxxx;
               cj ☃xxxxxxxxxxx = new cj(☃xxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxx);
               afh ☃xxxxxxxxxxxx = this.o.p(☃xxxxxxxxxxx).c();
               if (☃xxxxxxxxxxxx == afi.aH) {
                  this.o.g(☃xxxxxxxxxxx);
                  this.D = false;
               } else if (☃xxxxxxxxxxxx == afi.bx) {
                  this.o.b(☃xxxxxxxxxxx, true);
                  this.D = false;
               }
            }
         }

         if (this.C) {
            this.v *= 0.5;
            this.w *= 0.5;
            this.x *= 0.5;
         }

         this.d(this.v, this.w, this.x);
         if (!this.D || !(☃xxx > 0.2975)) {
            this.v *= 0.99F;
            this.w *= 0.95F;
            this.x *= 0.99F;
         } else if (!this.o.D && !this.I) {
            this.J();
            if (this.o.Q().b("doEntityDrops")) {
               for (int ☃xxxxx = 0; ☃xxxxx < 3; ☃xxxxx++) {
                  this.a(zw.a(afi.f), 1, 0.0F);
               }

               for (int ☃xxxxx = 0; ☃xxxxx < 2; ☃xxxxx++) {
                  this.a(zy.y, 1, 0.0F);
               }
            }
         }

         this.z = 0.0F;
         double ☃xxxxx = this.y;
         double ☃xxxxxxx = this.p - this.s;
         double ☃xxxxxxxx = this.r - this.u;
         if (☃xxxxxxx * ☃xxxxxxx + ☃xxxxxxxx * ☃xxxxxxxx > 0.001) {
            ☃xxxxx = (float)(ns.b(☃xxxxxxxx, ☃xxxxxxx) * 180.0 / Math.PI);
         }

         double ☃xxxxxxxxxx = ns.g(☃xxxxx - this.y);
         if (☃xxxxxxxxxx > 20.0) {
            ☃xxxxxxxxxx = 20.0;
         }

         if (☃xxxxxxxxxx < -20.0) {
            ☃xxxxxxxxxx = -20.0;
         }

         this.y = (float)(this.y + ☃xxxxxxxxxx);
         this.b(this.y, this.z);
         if (!this.o.D) {
            List<pk> ☃xxxxxxxxxxx = this.o.b(this, this.aR().b(0.2F, 0.0, 0.2F));
            if (☃xxxxxxxxxxx != null && !☃xxxxxxxxxxx.isEmpty()) {
               for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx < ☃xxxxxxxxxxx.size(); ☃xxxxxxxxxxxx++) {
                  pk ☃xxxxxxxxxxxxx = ☃xxxxxxxxxxx.get(☃xxxxxxxxxxxx);
                  if (☃xxxxxxxxxxxxx != this.l && ☃xxxxxxxxxxxxx.ae() && ☃xxxxxxxxxxxxx instanceof ux) {
                     ☃xxxxxxxxxxxxx.i(this);
                  }
               }
            }

            if (this.l != null && this.l.I) {
               this.l = null;
            }
         }
      }
   }

   @Override
   public void al() {
      if (this.l != null) {
         double ☃ = Math.cos(this.y * Math.PI / 180.0) * 0.4;
         double ☃x = Math.sin(this.y * Math.PI / 180.0) * 0.4;
         this.l.b(this.s + ☃, this.t + this.an() + this.l.am(), this.u + ☃x);
      }
   }

   @Override
   protected void b(dn var1) {
   }

   @Override
   protected void a(dn var1) {
   }

   @Override
   public boolean e(wn var1) {
      if (this.l != null && this.l instanceof wn && this.l != ☃) {
         return true;
      } else {
         if (!this.o.D) {
            ☃.a(this);
         }

         return true;
      }
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
      if (☃) {
         if (this.O > 3.0F) {
            this.e(this.O, 1.0F);
            if (!this.o.D && !this.I) {
               this.J();
               if (this.o.Q().b("doEntityDrops")) {
                  for (int ☃ = 0; ☃ < 3; ☃++) {
                     this.a(zw.a(afi.f), 1, 0.0F);
                  }

                  for (int ☃ = 0; ☃ < 2; ☃++) {
                     this.a(zy.y, 1, 0.0F);
                  }
               }
            }

            this.O = 0.0F;
         }
      } else if (this.o.p(new cj(this).b()).c().t() != arm.h && ☃ < 0.0) {
         this.O = (float)(this.O - ☃);
      }
   }

   public void a(float var1) {
      this.ac.b(19, ☃);
   }

   public float j() {
      return this.ac.d(19);
   }

   public void a(int var1) {
      this.ac.b(17, ☃);
   }

   public int l() {
      return this.ac.c(17);
   }

   public void b(int var1) {
      this.ac.b(18, ☃);
   }

   public int m() {
      return this.ac.c(18);
   }

   public void a(boolean var1) {
      this.a = ☃;
   }
}
