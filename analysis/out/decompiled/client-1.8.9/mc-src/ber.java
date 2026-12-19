public class ber extends beb {
   protected ber(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
      this.v *= 0.3F;
      this.w = Math.random() * 0.2F + 0.1F;
      this.x *= 0.3F;
      this.ar = 1.0F;
      this.as = 1.0F;
      this.at = 1.0F;
      this.k(19 + this.V.nextInt(4));
      this.a(0.01F, 0.01F);
      this.i = 0.06F;
      this.g = (int)(8.0 / (Math.random() * 0.8 + 0.2));
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.w = this.w - this.i;
      this.d(this.v, this.w, this.x);
      this.v *= 0.98F;
      this.w *= 0.98F;
      this.x *= 0.98F;
      if (this.g-- <= 0) {
         this.J();
      }

      if (this.C) {
         if (Math.random() < 0.5) {
            this.J();
         }

         this.v *= 0.7F;
         this.x *= 0.7F;
      }

      cj ☃ = new cj(this);
      alz ☃x = this.o.p(☃);
      afh ☃xx = ☃x.c();
      ☃xx.a((adq)this.o, ☃);
      arm ☃xxx = ☃x.c().t();
      if (☃xxx.d() || ☃xxx.a()) {
         double ☃xxxx = 0.0;
         if (☃x.c() instanceof ahv) {
            ☃xxxx = 1.0F - ahv.b(☃x.b(ahv.b));
         } else {
            ☃xxxx = ☃xx.E();
         }

         double ☃xxxxx = ns.c(this.t) + ☃xxxx;
         if (this.t < ☃xxxxx) {
            this.J();
         }
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new ber(☃, ☃, ☃, ☃);
      }
   }
}
