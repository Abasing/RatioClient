public abstract class vv extends py implements vq {
   public vv(adm var1) {
      super(snowman);
      this.b_ = 5;
   }

   @Override
   public void m() {
      this.bx();
      float snowman = this.c(1.0F);
      if (snowman > 0.5F) {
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
      if (this.b(snowman)) {
         return false;
      } else if (super.a(snowman, snowman)) {
         pk snowman = snowman.j();
         return this.l != snowman && this.m != snowman ? true : true;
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
      return snowman > 4 ? "game.hostile.hurt.fall.big" : "game.hostile.hurt.fall.small";
   }

   @Override
   public boolean r(pk var1) {
      float snowman = (float)this.a(vy.e).e();
      int snowmanx = 0;
      if (snowman instanceof pr) {
         snowman += ack.a(this.bA(), ((pr)snowman).bz());
         snowmanx += ack.a((pr)this);
      }

      boolean snowmanxx = snowman.a(ow.a((pr)this), snowman);
      if (snowmanxx) {
         if (snowmanx > 0) {
            snowman.g(-ns.a(this.y * (float) Math.PI / 180.0F) * snowmanx * 0.5F, 0.1, ns.b(this.y * (float) Math.PI / 180.0F) * snowmanx * 0.5F);
            this.v *= 0.6;
            this.x *= 0.6;
         }

         int snowmanxxx = ack.b((pr)this);
         if (snowmanxxx > 0) {
            snowman.e(snowmanxxx * 4);
         }

         this.a(this, snowman);
      }

      return snowmanxx;
   }

   @Override
   public float a(cj var1) {
      return 0.5F - this.o.o(snowman);
   }

   protected boolean n_() {
      cj snowman = new cj(this.s, this.aR().b, this.u);
      if (this.o.b(ads.a, snowman) > this.V.nextInt(32)) {
         return false;
      } else {
         int snowmanx = this.o.l(snowman);
         if (this.o.R()) {
            int snowmanxx = this.o.ab();
            this.o.c(10);
            snowmanx = this.o.l(snowman);
            this.o.c(snowmanxx);
         }

         return snowmanx <= this.V.nextInt(8);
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
