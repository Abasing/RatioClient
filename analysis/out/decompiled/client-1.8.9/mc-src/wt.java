public class wt extends pk {
   private int a;
   private int b;

   public wt(adm var1) {
      super(☃);
      this.a(0.25F, 0.25F);
   }

   @Override
   protected void h() {
      this.ac.a(8, 5);
   }

   @Override
   public boolean a(double var1) {
      return ☃ < 4096.0;
   }

   public wt(adm var1, double var2, double var4, double var6, zx var8) {
      super(☃);
      this.a = 0;
      this.a(0.25F, 0.25F);
      this.b(☃, ☃, ☃);
      int ☃ = 1;
      if (☃ != null && ☃.n()) {
         this.ac.b(8, ☃);
         dn ☃x = ☃.o();
         dn ☃xx = ☃x.m("Fireworks");
         if (☃xx != null) {
            ☃ += ☃xx.d("Flight");
         }
      }

      this.v = this.V.nextGaussian() * 0.001;
      this.x = this.V.nextGaussian() * 0.001;
      this.w = 0.05;
      this.b = 10 * ☃ + this.V.nextInt(6) + this.V.nextInt(7);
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
      this.v *= 1.15;
      this.x *= 1.15;
      this.w += 0.04;
      this.d(this.v, this.w, this.x);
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
      if (this.a == 0 && !this.R()) {
         this.o.a(this, "fireworks.launch", 3.0F, 1.0F);
      }

      this.a++;
      if (this.o.D && this.a % 2 < 2) {
         this.o.a(cy.d, this.s, this.t - 0.3, this.u, this.V.nextGaussian() * 0.05, -this.w * 0.5, this.V.nextGaussian() * 0.05);
      }

      if (!this.o.D && this.a > this.b) {
         this.o.a(this, (byte)17);
         this.J();
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 17 && this.o.D) {
         zx ☃ = this.ac.f(8);
         dn ☃x = null;
         if (☃ != null && ☃.n()) {
            ☃x = ☃.o().m("Fireworks");
         }

         this.o.a(this.s, this.t, this.u, this.v, this.w, this.x, ☃x);
      }

      super.a(☃);
   }

   @Override
   public void b(dn var1) {
      ☃.a("Life", this.a);
      ☃.a("LifeTime", this.b);
      zx ☃ = this.ac.f(8);
      if (☃ != null) {
         dn ☃x = new dn();
         ☃.b(☃x);
         ☃.a("FireworksItem", ☃x);
      }
   }

   @Override
   public void a(dn var1) {
      this.a = ☃.f("Life");
      this.b = ☃.f("LifeTime");
      dn ☃ = ☃.m("FireworksItem");
      if (☃ != null) {
         zx ☃x = zx.a(☃);
         if (☃x != null) {
            this.ac.b(8, ☃x);
         }
      }
   }

   @Override
   public float c(float var1) {
      return super.c(☃);
   }

   @Override
   public int b(float var1) {
      return super.b(☃);
   }

   @Override
   public boolean aD() {
      return false;
   }
}
