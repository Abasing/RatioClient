public class bee extends beb {
   float a;

   protected bee(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
      float ☃ = 2.5F;
      this.v *= 0.1F;
      this.w *= 0.1F;
      this.x *= 0.1F;
      this.v += ☃;
      this.w += ☃;
      this.x += ☃;
      this.ar = this.as = this.at = 1.0F - (float)(Math.random() * 0.3F);
      this.h *= 0.75F;
      this.h *= ☃;
      this.a = this.h;
      this.g = (int)(8.0 / (Math.random() * 0.8 + 0.3));
      this.g = (int)(this.g * ☃);
      this.T = false;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float ☃ = (this.f + ☃) / this.g * 32.0F;
      ☃ = ns.a(☃, 0.0F, 1.0F);
      this.h = this.a * ☃;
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

      this.k(7 - this.f * 8 / this.g);
      this.d(this.v, this.w, this.x);
      this.v *= 0.96F;
      this.w *= 0.96F;
      this.x *= 0.96F;
      wn ☃ = this.o.a(this, 2.0);
      if (☃ != null && this.t > ☃.aR().b) {
         this.t = this.t + (☃.aR().b - this.t) * 0.2;
         this.w = this.w + (☃.w - this.w) * 0.2;
         this.b(this.s, this.t, this.u);
      }

      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bee(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }
}
