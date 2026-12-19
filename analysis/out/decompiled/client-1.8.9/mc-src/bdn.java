public class bdn extends beb {
   private arm a;
   private int az;

   protected bdn(adm var1, double var2, double var4, double var6, arm var8) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
      this.v = this.w = this.x = 0.0;
      if (☃ == arm.h) {
         this.ar = 0.0F;
         this.as = 0.0F;
         this.at = 1.0F;
      } else {
         this.ar = 1.0F;
         this.as = 0.0F;
         this.at = 0.0F;
      }

      this.k(113);
      this.a(0.01F, 0.01F);
      this.i = 0.06F;
      this.a = ☃;
      this.az = 40;
      this.g = (int)(64.0 / (Math.random() * 0.8 + 0.2));
      this.v = this.w = this.x = 0.0;
   }

   @Override
   public int b(float var1) {
      return this.a == arm.h ? super.b(☃) : 257;
   }

   @Override
   public float c(float var1) {
      return this.a == arm.h ? super.c(☃) : 1.0F;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.a == arm.h) {
         this.ar = 0.2F;
         this.as = 0.3F;
         this.at = 1.0F;
      } else {
         this.ar = 1.0F;
         this.as = 16.0F / (40 - this.az + 16);
         this.at = 4.0F / (40 - this.az + 8);
      }

      this.w = this.w - this.i;
      if (this.az-- > 0) {
         this.v *= 0.02;
         this.w *= 0.02;
         this.x *= 0.02;
         this.k(113);
      } else {
         this.k(112);
      }

      this.d(this.v, this.w, this.x);
      this.v *= 0.98F;
      this.w *= 0.98F;
      this.x *= 0.98F;
      if (this.g-- <= 0) {
         this.J();
      }

      if (this.C) {
         if (this.a == arm.h) {
            this.J();
            this.o.a(cy.f, this.s, this.t, this.u, 0.0, 0.0, 0.0);
         } else {
            this.k(114);
         }

         this.v *= 0.7F;
         this.x *= 0.7F;
      }

      cj ☃ = new cj(this);
      alz ☃x = this.o.p(☃);
      arm ☃xx = ☃x.c().t();
      if (☃xx.d() || ☃xx.a()) {
         double ☃xxx = 0.0;
         if (☃x.c() instanceof ahv) {
            ☃xxx = ahv.b(☃x.b(ahv.b));
         }

         double ☃xxxx = ns.c(this.t) + 1 - ☃xxx;
         if (this.t < ☃xxxx) {
            this.J();
         }
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdn(☃, ☃, ☃, ☃, arm.i);
      }
   }

   public static class b implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdn(☃, ☃, ☃, ☃, arm.h);
      }
   }
}
