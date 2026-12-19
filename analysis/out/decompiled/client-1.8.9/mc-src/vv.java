public abstract class vv extends py implements vq {
   public vv(adm var1) {
      super(☃);
      this.b_ = 5;
   }

   @Override
   public void m() {
      this.bx();
      float ☃ = this.c(1.0F);
      if (☃ > 0.5F) {
         this.aQ += 2;
      }

      super.m();
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D && this.o.aa() == oj.a) {
         this.J();
      }
   }

   @Override
   protected String P() {
      return "game.hostile.swim";
   }

   @Override
   protected String aa() {
      return "game.hostile.swim.splash";
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else if (super.a(☃, ☃)) {
         pk ☃ = ☃.j();
         return this.l != ☃ && this.m != ☃ ? true : true;
      } else {
         return false;
      }
   }

   @Override
   protected String bo() {
      return "game.hostile.hurt";
   }

   @Override
   protected String bp() {
      return "game.hostile.die";
   }

   @Override
   protected String n(int var1) {
      return ☃ > 4 ? "game.hostile.hurt.fall.big" : "game.hostile.hurt.fall.small";
   }

   @Override
   public boolean r(pk var1) {
      float ☃ = (float)this.a(vy.e).e();
      int ☃x = 0;
      if (☃ instanceof pr) {
         ☃ += ack.a(this.bA(), ((pr)☃).bz());
         ☃x += ack.a((pr)this);
      }

      boolean ☃xx = ☃.a(ow.a((pr)this), ☃);
      if (☃xx) {
         if (☃x > 0) {
            ☃.g(-ns.a(this.y * (float) Math.PI / 180.0F) * ☃x * 0.5F, 0.1, ns.b(this.y * (float) Math.PI / 180.0F) * ☃x * 0.5F);
            this.v *= 0.6;
            this.x *= 0.6;
         }

         int ☃xxx = ack.b((pr)this);
         if (☃xxx > 0) {
            ☃.e(☃xxx * 4);
         }

         this.a(this, ☃);
      }

      return ☃xx;
   }

   @Override
   public float a(cj var1) {
      return 0.5F - this.o.o(☃);
   }

   protected boolean n_() {
      cj ☃ = new cj(this.s, this.aR().b, this.u);
      if (this.o.b(ads.a, ☃) > this.V.nextInt(32)) {
         return false;
      } else {
         int ☃x = this.o.l(☃);
         if (this.o.R()) {
            int ☃xx = this.o.ab();
            this.o.c(10);
            ☃x = this.o.l(☃);
            this.o.c(☃xx);
         }

         return ☃x <= this.V.nextInt(8);
      }
   }

   @Override
   public boolean bR() {
      return this.o.aa() != oj.a && this.n_() && super.bR();
   }

   @Override
   protected void aX() {
      super.aX();
      this.by().b(vy.e);
   }

   @Override
   protected boolean ba() {
      return true;
   }
}
