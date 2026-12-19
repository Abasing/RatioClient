public class vl extends vv {
   private float a = 0.5F;
   private int b;

   public vl(adm var1) {
      super(☃);
      this.ab = true;
      this.b_ = 10;
      this.i.a(4, new vl.a(this));
      this.i.a(5, new rp(this, 1.0));
      this.i.a(7, new rz(this, 1.0));
      this.i.a(8, new ri(this, wn.class, 8.0F));
      this.i.a(8, new ry(this));
      this.bi.a(1, new sm(this, true));
      this.bi.a(2, new sp<>(this, wn.class, true));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.e).a(6.0);
      this.a(vy.d).a(0.23F);
      this.a(vy.b).a(48.0);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, new Byte((byte)0));
   }

   @Override
   protected String z() {
      return "mob.blaze.breathe";
   }

   @Override
   protected String bo() {
      return "mob.blaze.hit";
   }

   @Override
   protected String bp() {
      return "mob.blaze.death";
   }

   @Override
   public int b(float var1) {
      return 15728880;
   }

   @Override
   public float c(float var1) {
      return 1.0F;
   }

   @Override
   public void m() {
      if (!this.C && this.w < 0.0) {
         this.w *= 0.6;
      }

      if (this.o.D) {
         if (this.V.nextInt(24) == 0 && !this.R()) {
            this.o.a(this.s + 0.5, this.t + 0.5, this.u + 0.5, "fire.fire", 1.0F + this.V.nextFloat(), this.V.nextFloat() * 0.7F + 0.3F, false);
         }

         for (int ☃ = 0; ☃ < 2; ☃++) {
            this.o
               .a(
                  cy.m,
                  this.s + (this.V.nextDouble() - 0.5) * this.J,
                  this.t + this.V.nextDouble() * this.K,
                  this.u + (this.V.nextDouble() - 0.5) * this.J,
                  0.0,
                  0.0,
                  0.0
               );
         }
      }

      super.m();
   }

   @Override
   protected void E() {
      if (this.U()) {
         this.a(ow.f, 1.0F);
      }

      this.b--;
      if (this.b <= 0) {
         this.b = 100;
         this.a = 0.5F + (float)this.V.nextGaussian() * 3.0F;
      }

      pr ☃ = this.u();
      if (☃ != null && ☃.t + ☃.aS() > this.t + this.aS() + this.a) {
         this.w = this.w + (0.3F - this.w) * 0.3F;
         this.ai = true;
      }

      super.E();
   }

   @Override
   public void e(float var1, float var2) {
   }

   @Override
   protected zw A() {
      return zy.bv;
   }

   @Override
   public boolean at() {
      return this.n();
   }

   @Override
   protected void b(boolean var1, int var2) {
      if (☃) {
         int ☃ = this.V.nextInt(2 + ☃);

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            this.a(zy.bv, 1);
         }
      }
   }

   public boolean n() {
      return (this.ac.a(16) & 1) != 0;
   }

   public void a(boolean var1) {
      byte ☃ = this.ac.a(16);
      if (☃) {
         ☃ = (byte)(☃ | 1);
      } else {
         ☃ = (byte)(☃ & -2);
      }

      this.ac.b(16, ☃);
   }

   @Override
   protected boolean n_() {
      return true;
   }

   static class a extends rd {
      private vl a;
      private int b;
      private int c;

      public a(vl var1) {
         this.a = ☃;
         this.a(3);
      }

      @Override
      public boolean a() {
         pr ☃ = this.a.u();
         return ☃ != null && ☃.ai();
      }

      @Override
      public void c() {
         this.b = 0;
      }

      @Override
      public void d() {
         this.a.a(false);
      }

      @Override
      public void e() {
         this.c--;
         pr ☃ = this.a.u();
         double ☃x = this.a.h(☃);
         if (☃x < 4.0) {
            if (this.c <= 0) {
               this.c = 20;
               this.a.r(☃);
            }

            this.a.q().a(☃.s, ☃.t, ☃.u, 1.0);
         } else if (☃x < 256.0) {
            double ☃xx = ☃.s - this.a.s;
            double ☃xxx = ☃.aR().b + ☃.K / 2.0F - (this.a.t + this.a.K / 2.0F);
            double ☃xxxx = ☃.u - this.a.u;
            if (this.c <= 0) {
               this.b++;
               if (this.b == 1) {
                  this.c = 60;
                  this.a.a(true);
               } else if (this.b <= 4) {
                  this.c = 6;
               } else {
                  this.c = 100;
                  this.b = 0;
                  this.a.a(false);
               }

               if (this.b > 1) {
                  float ☃xxxxx = ns.c(ns.a(☃x)) * 0.5F;
                  this.a.o.a(null, 1009, new cj((int)this.a.s, (int)this.a.t, (int)this.a.u), 0);

                  for (int ☃xxxxxx = 0; ☃xxxxxx < 1; ☃xxxxxx++) {
                     ww ☃xxxxxxx = new ww(this.a.o, this.a, ☃xx + this.a.bc().nextGaussian() * ☃xxxxx, ☃xxx, ☃xxxx + this.a.bc().nextGaussian() * ☃xxxxx);
                     ☃xxxxxxx.t = this.a.t + this.a.K / 2.0F + 0.5;
                     this.a.o.d(☃xxxxxxx);
                  }
               }
            }

            this.a.p().a(☃, 10.0F, 10.0F);
         } else {
            this.a.s().n();
            this.a.q().a(☃.s, ☃.t, ☃.u, 1.0);
         }

         super.e();
      }
   }
}
