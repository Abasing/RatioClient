public abstract class pq extends ps {
   public pq(adm var1) {
      super(snowman);
   }

   @Override
   public void e(float var1, float var2) {
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
   }

   @Override
   public void g(float var1, float var2) {
      if (this.V()) {
         this.a(snowman, snowman, 0.02F);
         this.d(this.v, this.w, this.x);
         this.v *= 0.8F;
         this.w *= 0.8F;
         this.x *= 0.8F;
      } else if (this.ab()) {
         this.a(snowman, snowman, 0.02F);
         this.d(this.v, this.w, this.x);
         this.v *= 0.5;
         this.w *= 0.5;
         this.x *= 0.5;
      } else {
         float snowman = 0.91F;
         if (this.C) {
            snowman = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
         }

         float snowmanx = 0.16277136F / (snowman * snowman * snowman);
         this.a(snowman, snowman, this.C ? 0.1F * snowmanx : 0.02F);
         snowman = 0.91F;
         if (this.C) {
            snowman = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
         }

         this.d(this.v, this.w, this.x);
         this.v *= snowman;
         this.w *= snowman;
         this.x *= snowman;
      }

      this.aA = this.aB;
      double snowmanx = this.s - this.p;
      double snowmanxx = this.u - this.r;
      float snowmanxxx = ns.a(snowmanx * snowmanx + snowmanxx * snowmanxx) * 4.0F;
      if (snowmanxxx > 1.0F) {
         snowmanxxx = 1.0F;
      }

      this.aB = this.aB + (snowmanxxx - this.aB) * 0.4F;
      this.aC = this.aC + this.aB;
   }

   @Override
   public boolean k_() {
      return false;
   }
}
