public class bdy extends beb {
   private float a;

   protected bdy(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
      this.v *= 0.8F;
      this.w *= 0.8F;
      this.x *= 0.8F;
      this.w = this.V.nextFloat() * 0.4F + 0.05F;
      this.ar = this.as = this.at = 1.0F;
      this.h = this.h * (this.V.nextFloat() * 2.0F + 0.2F);
      this.a = this.h;
      this.g = (int)(16.0 / (Math.random() * 0.8 + 0.2));
      this.T = false;
      this.k(49);
   }

   @Override
   public int b(float var1) {
      float ☃ = (this.f + ☃) / this.g;
      ☃ = ns.a(☃, 0.0F, 1.0F);
      int ☃x = super.b(☃);
      int ☃xx = 240;
      int ☃xxx = ☃x >> 16 & 0xFF;
      return ☃xx | ☃xxx << 16;
   }

   @Override
   public float c(float var1) {
      return 1.0F;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float ☃ = (this.f + ☃) / this.g;
      this.h = this.a * (1.0F - ☃ * ☃);
      super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.f++ >= this.g) {
         this.J();
      }

      float ☃ = (float)this.f / this.g;
      if (this.V.nextFloat() > ☃) {
         this.o.a(cy.l, this.s, this.t, this.u, this.v, this.w, this.x);
      }

      this.w -= 0.03;
      this.d(this.v, this.w, this.x);
      this.v *= 0.999F;
      this.w *= 0.999F;
      this.x *= 0.999F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdy(☃, ☃, ☃, ☃);
      }
   }
}
