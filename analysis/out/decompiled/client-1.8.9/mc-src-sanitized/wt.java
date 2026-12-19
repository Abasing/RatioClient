public class wt extends pk {
   private int a;
   private int b;

   public wt(adm var1) {
      super(snowman);
      this.a(0.25F, 0.25F);
   }

   @Override
   protected void h() {
      this.ac.a(8, 5);
   }

   @Override
   public boolean a(double var1) {
      return snowman < 4096.0;
   }

   public wt(adm var1, double var2, double var4, double var6, zx var8) {
      super(snowman);
      this.a = 0;
      this.a(0.25F, 0.25F);
      this.b(snowman, snowman, snowman);
      int snowman = 1;
      if (snowman != null && snowman.n()) {
         this.ac.b(8, snowman);
         dn snowmanx = snowman.o();
         dn snowmanxx = snowmanx.m("Fireworks");
         if (snowmanxx != null) {
            snowman += snowmanxx.d("Flight");
         }
      }

      this.v = this.V.nextGaussian() * 0.001;
      this.x = this.V.nextGaussian() * 0.001;
      this.w = 0.05;
      this.b = 10 * snowman + this.V.nextInt(6) + this.V.nextInt(7);
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      if (this.B == 0.0F && this.A == 0.0F) {
         float snowman = ns.a(snowman * snowman + snowman * snowman);
         this.A = this.y = (float)(ns.b(snowman, snowman) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(snowman, (double)snowman) * 180.0 / (float) Math.PI);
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
      float snowman = ns.a(this.v * this.v + this.x * this.x);
      this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
      this.z = (float)(ns.b(this.w, (double)snowman) * 180.0 / (float) Math.PI);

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
      if (snowman == 17 && this.o.D) {
         zx snowman = this.ac.f(8);
         dn snowmanx = null;
         if (snowman != null && snowman.n()) {
            snowmanx = snowman.o().m("Fireworks");
         }

         this.o.a(this.s, this.t, this.u, this.v, this.w, this.x, snowmanx);
      }

      super.a(snowman);
   }

   @Override
   public void b(dn var1) {
      snowman.a("Life", this.a);
      snowman.a("LifeTime", this.b);
      zx snowman = this.ac.f(8);
      if (snowman != null) {
         dn snowmanx = new dn();
         snowman.b(snowmanx);
         snowman.a("FireworksItem", snowmanx);
      }
   }

   @Override
   public void a(dn var1) {
      this.a = snowman.f("Life");
      this.b = snowman.f("LifeTime");
      dn snowman = snowman.m("FireworksItem");
      if (snowman != null) {
         zx snowmanx = zx.a(snowman);
         if (snowmanx != null) {
            this.ac.b(8, snowmanx);
         }
      }
   }

   @Override
   public float c(float var1) {
      return super.c(snowman);
   }

   @Override
   public int b(float var1) {
      return super.b(snowman);
   }

   @Override
   public boolean aD() {
      return false;
   }
}
