public class wr extends pk {
   private double a;
   private double b;
   private double c;
   private int d;
   private boolean e;

   public wr(adm var1) {
      super(☃);
      this.a(0.25F, 0.25F);
   }

   @Override
   protected void h() {
   }

   @Override
   public boolean a(double var1) {
      double ☃ = this.aR().a() * 4.0;
      if (Double.isNaN(☃)) {
         ☃ = 4.0;
      }

      ☃ *= 64.0;
      return ☃ < ☃ * ☃;
   }

   public wr(adm var1, double var2, double var4, double var6) {
      super(☃);
      this.d = 0;
      this.a(0.25F, 0.25F);
      this.b(☃, ☃, ☃);
   }

   public void a(cj var1) {
      double ☃ = ☃.n();
      int ☃x = ☃.o();
      double ☃xx = ☃.p();
      double ☃xxx = ☃ - this.s;
      double ☃xxxx = ☃xx - this.u;
      float ☃xxxxx = ns.a(☃xxx * ☃xxx + ☃xxxx * ☃xxxx);
      if (☃xxxxx > 12.0F) {
         this.a = this.s + ☃xxx / ☃xxxxx * 12.0;
         this.c = this.u + ☃xxxx / ☃xxxxx * 12.0;
         this.b = this.t + 8.0;
      } else {
         this.a = ☃;
         this.b = ☃x;
         this.c = ☃xx;
      }

      this.d = 0;
      this.e = this.V.nextInt(5) > 0;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      if (this.B == 0.0F && this.A == 0.0F) {
         float ☃ = ns.a(☃ * ☃ + ☃ * ☃);
         this.A = this.y = (float)(ns.b(☃, ☃) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(☃, (double)☃) * 180.0 / (float) Math.PI);
      }
   }

   @Override
   public void t_() {
      this.P = this.s;
      this.Q = this.t;
      this.R = this.u;
      super.t_();
      this.s = this.s + this.v;
      this.t = this.t + this.w;
      this.u = this.u + this.x;
      float ☃ = ns.a(this.v * this.v + this.x * this.x);
      this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
      this.z = (float)(ns.b(this.w, (double)☃) * 180.0 / (float) Math.PI);

      while (this.z - this.B < -180.0F) {
         this.B -= 360.0F;
      }

      while (this.z - this.B >= 180.0F) {
         this.B += 360.0F;
      }

      while (this.y - this.A < -180.0F) {
         this.A -= 360.0F;
      }

      while (this.y - this.A >= 180.0F) {
         this.A += 360.0F;
      }

      this.z = this.B + (this.z - this.B) * 0.2F;
      this.y = this.A + (this.y - this.A) * 0.2F;
      if (!this.o.D) {
         double ☃x = this.a - this.s;
         double ☃xx = this.c - this.u;
         float ☃xxx = (float)Math.sqrt(☃x * ☃x + ☃xx * ☃xx);
         float ☃xxxx = (float)ns.b(☃xx, ☃x);
         double ☃xxxxx = ☃ + (☃xxx - ☃) * 0.0025;
         if (☃xxx < 1.0F) {
            ☃xxxxx *= 0.8;
            this.w *= 0.8;
         }

         this.v = Math.cos(☃xxxx) * ☃xxxxx;
         this.x = Math.sin(☃xxxx) * ☃xxxxx;
         if (this.t < this.b) {
            this.w = this.w + (1.0 - this.w) * 0.015F;
         } else {
            this.w = this.w + (-1.0 - this.w) * 0.015F;
         }
      }

      float ☃xxxxxx = 0.25F;
      if (this.V()) {
         for (int ☃xxxxxxx = 0; ☃xxxxxxx < 4; ☃xxxxxxx++) {
            this.o.a(cy.e, this.s - this.v * ☃xxxxxx, this.t - this.w * ☃xxxxxx, this.u - this.x * ☃xxxxxx, this.v, this.w, this.x);
         }
      } else {
         this.o
            .a(
               cy.y,
               this.s - this.v * ☃xxxxxx + this.V.nextDouble() * 0.6 - 0.3,
               this.t - this.w * ☃xxxxxx - 0.5,
               this.u - this.x * ☃xxxxxx + this.V.nextDouble() * 0.6 - 0.3,
               this.v,
               this.w,
               this.x
            );
      }

      if (!this.o.D) {
         this.b(this.s, this.t, this.u);
         this.d++;
         if (this.d > 80 && !this.o.D) {
            this.J();
            if (this.e) {
               this.o.d(new uz(this.o, this.s, this.t, this.u, new zx(zy.bH)));
            } else {
               this.o.b(2003, new cj(this), 0);
            }
         }
      }
   }

   @Override
   public void b(dn var1) {
   }

   @Override
   public void a(dn var1) {
   }

   @Override
   public float c(float var1) {
      return 1.0F;
   }

   @Override
   public int b(float var1) {
      return 15728880;
   }

   @Override
   public boolean aD() {
      return false;
   }
}
