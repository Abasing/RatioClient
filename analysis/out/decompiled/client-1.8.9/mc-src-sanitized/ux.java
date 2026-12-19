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
      super(snowman);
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
      return snowman.aR();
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
      this(snowman);
      this.b(snowman, snowman, snowman);
      this.v = 0.0;
      this.w = 0.0;
      this.x = 0.0;
      this.p = snowman;
      this.q = snowman;
      this.r = snowman;
   }

   @Override
   public double an() {
      return -0.3;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else if (!this.o.D && !this.I) {
         if (this.l != null && this.l == snowman.j() && snowman instanceof oy) {
            return false;
         } else {
            this.b(-this.m());
            this.a(10);
            this.a(this.j() + snowman * 10.0F);
            this.ac();
            boolean snowman = snowman.j() instanceof wn && ((wn)snowman.j()).bA.d;
            if (snowman || this.j() > 40.0F) {
               if (this.l != null) {
                  this.l.a(this);
               }

               if (!snowman && this.o.Q().b("doEntityDrops")) {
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
      if (snowman && this.l != null) {
         this.p = this.s = snowman;
         this.q = this.t = snowman;
         this.r = this.u = snowman;
         this.y = snowman;
         this.z = snowman;
         this.c = 0;
         this.b(snowman, snowman, snowman);
         this.v = this.i = 0.0;
         this.w = this.ar = 0.0;
         this.x = this.as = 0.0;
      } else {
         if (this.a) {
            this.c = snowman + 5;
         } else {
            double snowman = snowman - this.s;
            double snowmanx = snowman - this.t;
            double snowmanxx = snowman - this.u;
            double snowmanxxx = snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
            if (!(snowmanxxx > 1.0)) {
               return;
            }

            this.c = 3;
         }

         this.d = snowman;
         this.e = snowman;
         this.f = snowman;
         this.g = snowman;
         this.h = snowman;
         this.v = this.i;
         this.w = this.ar;
         this.x = this.as;
      }
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.i = this.v = snowman;
      this.ar = this.w = snowman;
      this.as = this.x = snowman;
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
      int snowman = 5;
      double snowmanx = 0.0;

      for (int snowmanxx = 0; snowmanxx < snowman; snowmanxx++) {
         double snowmanxxx = this.aR().b + (this.aR().e - this.aR().b) * (snowmanxx + 0) / snowman - 0.125;
         double snowmanxxxx = this.aR().b + (this.aR().e - this.aR().b) * (snowmanxx + 1) / snowman - 0.125;
         aug snowmanxxxxx = new aug(this.aR().a, snowmanxxx, this.aR().c, this.aR().d, snowmanxxxx, this.aR().f);
         if (this.o.b(snowmanxxxxx, arm.h)) {
            snowmanx += 1.0 / snowman;
         }
      }

      double snowmanxxx = Math.sqrt(this.v * this.v + this.x * this.x);
      if (snowmanxxx > 0.2975) {
         double snowmanxxxx = Math.cos(this.y * Math.PI / 180.0);
         double snowmanxxxxx = Math.sin(this.y * Math.PI / 180.0);

         for (int snowmanxxxxxx = 0; snowmanxxxxxx < 1.0 + snowmanxxx * 60.0; snowmanxxxxxx++) {
            double snowmanxxxxxxx = this.V.nextFloat() * 2.0F - 1.0F;
            double snowmanxxxxxxxx = (this.V.nextInt(2) * 2 - 1) * 0.7;
            if (this.V.nextBoolean()) {
               double snowmanxxxxxxxxx = this.s - snowmanxxxx * snowmanxxxxxxx * 0.8 + snowmanxxxxx * snowmanxxxxxxxx;
               double snowmanxxxxxxxxxx = this.u - snowmanxxxxx * snowmanxxxxxxx * 0.8 - snowmanxxxx * snowmanxxxxxxxx;
               this.o.a(cy.f, snowmanxxxxxxxxx, this.t - 0.125, snowmanxxxxxxxxxx, this.v, this.w, this.x);
            } else {
               double snowmanxxxxxxxxx = this.s + snowmanxxxx + snowmanxxxxx * snowmanxxxxxxx * 0.7;
               double snowmanxxxxxxxxxx = this.u + snowmanxxxxx - snowmanxxxx * snowmanxxxxxxx * 0.7;
               this.o.a(cy.f, snowmanxxxxxxxxx, this.t - 0.125, snowmanxxxxxxxxxx, this.v, this.w, this.x);
            }
         }
      }

      if (this.o.D && this.a) {
         if (this.c > 0) {
            double snowmanxxxx = this.s + (this.d - this.s) / this.c;
            double snowmanxxxxx = this.t + (this.e - this.t) / this.c;
            double snowmanxxxxxxx = this.u + (this.f - this.u) / this.c;
            double snowmanxxxxxxxx = ns.g(this.g - this.y);
            this.y = (float)(this.y + snowmanxxxxxxxx / this.c);
            this.z = (float)(this.z + (this.h - this.z) / this.c);
            this.c--;
            this.b(snowmanxxxx, snowmanxxxxx, snowmanxxxxxxx);
            this.b(this.y, this.z);
         } else {
            double snowmanxxxx = this.s + this.v;
            double snowmanxxxxx = this.t + this.w;
            double snowmanxxxxxxx = this.u + this.x;
            this.b(snowmanxxxx, snowmanxxxxx, snowmanxxxxxxx);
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
         if (snowmanx < 1.0) {
            double snowmanxxxx = snowmanx * 2.0 - 1.0;
            this.w += 0.04F * snowmanxxxx;
         } else {
            if (this.w < 0.0) {
               this.w /= 2.0;
            }

            this.w += 0.007F;
         }

         if (this.l instanceof pr) {
            pr snowmanxxxx = (pr)this.l;
            float snowmanxxxxx = this.l.y + -snowmanxxxx.aZ * 90.0F;
            this.v = this.v + -Math.sin(snowmanxxxxx * (float) Math.PI / 180.0F) * this.b * snowmanxxxx.ba * 0.05F;
            this.x = this.x + Math.cos(snowmanxxxxx * (float) Math.PI / 180.0F) * this.b * snowmanxxxx.ba * 0.05F;
         }

         double snowmanxxxx = Math.sqrt(this.v * this.v + this.x * this.x);
         if (snowmanxxxx > 0.35) {
            double snowmanxxxxx = 0.35 / snowmanxxxx;
            this.v *= snowmanxxxxx;
            this.x *= snowmanxxxxx;
            snowmanxxxx = 0.35;
         }

         if (snowmanxxxx > snowmanxxx && this.b < 0.35) {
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

         for (int snowmanxxxxx = 0; snowmanxxxxx < 4; snowmanxxxxx++) {
            int snowmanxxxxxxx = ns.c(this.s + (snowmanxxxxx % 2 - 0.5) * 0.8);
            int snowmanxxxxxxxx = ns.c(this.u + (snowmanxxxxx / 2 - 0.5) * 0.8);

            for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 2; snowmanxxxxxxxxx++) {
               int snowmanxxxxxxxxxx = ns.c(this.t) + snowmanxxxxxxxxx;
               cj snowmanxxxxxxxxxxx = new cj(snowmanxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxx);
               afh snowmanxxxxxxxxxxxx = this.o.p(snowmanxxxxxxxxxxx).c();
               if (snowmanxxxxxxxxxxxx == afi.aH) {
                  this.o.g(snowmanxxxxxxxxxxx);
                  this.D = false;
               } else if (snowmanxxxxxxxxxxxx == afi.bx) {
                  this.o.b(snowmanxxxxxxxxxxx, true);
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
         if (!this.D || !(snowmanxxx > 0.2975)) {
            this.v *= 0.99F;
            this.w *= 0.95F;
            this.x *= 0.99F;
         } else if (!this.o.D && !this.I) {
            this.J();
            if (this.o.Q().b("doEntityDrops")) {
               for (int snowmanxxxxx = 0; snowmanxxxxx < 3; snowmanxxxxx++) {
                  this.a(zw.a(afi.f), 1, 0.0F);
               }

               for (int snowmanxxxxx = 0; snowmanxxxxx < 2; snowmanxxxxx++) {
                  this.a(zy.y, 1, 0.0F);
               }
            }
         }

         this.z = 0.0F;
         double snowmanxxxxx = this.y;
         double snowmanxxxxxxx = this.p - this.s;
         double snowmanxxxxxxxx = this.r - this.u;
         if (snowmanxxxxxxx * snowmanxxxxxxx + snowmanxxxxxxxx * snowmanxxxxxxxx > 0.001) {
            snowmanxxxxx = (float)(ns.b(snowmanxxxxxxxx, snowmanxxxxxxx) * 180.0 / Math.PI);
         }

         double snowmanxxxxxxxxxx = ns.g(snowmanxxxxx - this.y);
         if (snowmanxxxxxxxxxx > 20.0) {
            snowmanxxxxxxxxxx = 20.0;
         }

         if (snowmanxxxxxxxxxx < -20.0) {
            snowmanxxxxxxxxxx = -20.0;
         }

         this.y = (float)(this.y + snowmanxxxxxxxxxx);
         this.b(this.y, this.z);
         if (!this.o.D) {
            List<pk> snowmanxxxxxxxxxxx = this.o.b(this, this.aR().b(0.2F, 0.0, 0.2F));
            if (snowmanxxxxxxxxxxx != null && !snowmanxxxxxxxxxxx.isEmpty()) {
               for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx < snowmanxxxxxxxxxxx.size(); snowmanxxxxxxxxxxxx++) {
                  pk snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxxx.get(snowmanxxxxxxxxxxxx);
                  if (snowmanxxxxxxxxxxxxx != this.l && snowmanxxxxxxxxxxxxx.ae() && snowmanxxxxxxxxxxxxx instanceof ux) {
                     snowmanxxxxxxxxxxxxx.i(this);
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
         double snowman = Math.cos(this.y * Math.PI / 180.0) * 0.4;
         double snowmanx = Math.sin(this.y * Math.PI / 180.0) * 0.4;
         this.l.b(this.s + snowman, this.t + this.an() + this.l.am(), this.u + snowmanx);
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
      if (this.l != null && this.l instanceof wn && this.l != snowman) {
         return true;
      } else {
         if (!this.o.D) {
            snowman.a(this);
         }

         return true;
      }
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
      if (snowman) {
         if (this.O > 3.0F) {
            this.e(this.O, 1.0F);
            if (!this.o.D && !this.I) {
               this.J();
               if (this.o.Q().b("doEntityDrops")) {
                  for (int snowman = 0; snowman < 3; snowman++) {
                     this.a(zw.a(afi.f), 1, 0.0F);
                  }

                  for (int snowman = 0; snowman < 2; snowman++) {
                     this.a(zy.y, 1, 0.0F);
                  }
               }
            }

            this.O = 0.0F;
         }
      } else if (this.o.p(new cj(this).b()).c().t() != arm.h && snowman < 0.0) {
         this.O = (float)(this.O - snowman);
      }
   }

   public void a(float var1) {
      this.ac.b(19, snowman);
   }

   public float j() {
      return this.ac.d(19);
   }

   public void a(int var1) {
      this.ac.b(17, snowman);
   }

   public int l() {
      return this.ac.c(17);
   }

   public void b(int var1) {
      this.ac.b(18, snowman);
   }

   public int m() {
      return this.ac.c(18);
   }

   public void a(boolean var1) {
      this.a = snowman;
   }
}
