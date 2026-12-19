public abstract class pq extends ps {
   public pq(adm var1) {
      super(☃);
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
         this.a(☃, ☃, 0.02F);
         this.d(this.v, this.w, this.x);
         this.v *= 0.8F;
         this.w *= 0.8F;
         this.x *= 0.8F;
      } else if (this.ab()) {
         this.a(☃, ☃, 0.02F);
         this.d(this.v, this.w, this.x);
         this.v *= 0.5;
         this.w *= 0.5;
         this.x *= 0.5;
      } else {
         float ☃ = 0.91F;
         if (this.C) {
            ☃ = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
         }

         float ☃x = 0.16277136F / (☃ * ☃ * ☃);
         this.a(☃, ☃, this.C ? 0.1F * ☃x : 0.02F);
         ☃ = 0.91F;
         if (this.C) {
            ☃ = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.91F;
         }

         this.d(this.v, this.w, this.x);
         this.v *= ☃;
         this.w *= ☃;
         this.x *= ☃;
      }

      this.aA = this.aB;
      double ☃x = this.s - this.p;
      double ☃xx = this.u - this.r;
      float ☃xxx = ns.a(☃x * ☃x + ☃xx * ☃xx) * 4.0F;
      if (☃xxx > 1.0F) {
         ☃xxx = 1.0F;
      }

      this.aB = this.aB + (☃xxx - this.aB) * 0.4F;
      this.aC = this.aC + this.aB;
   }

   @Override
   public boolean k_() {
      return false;
   }
}
