public class bef extends beb {
   private float a;
   private double az;
   private double aA;
   private double aB;

   protected bef(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      this.az = this.s = ☃;
      this.aA = this.t = ☃;
      this.aB = this.u = ☃;
      float ☃ = this.V.nextFloat() * 0.6F + 0.4F;
      this.a = this.h = this.V.nextFloat() * 0.2F + 0.5F;
      this.ar = this.as = this.at = 1.0F * ☃;
      this.as *= 0.3F;
      this.ar *= 0.9F;
      this.g = (int)(Math.random() * 10.0) + 40;
      this.T = true;
      this.k((int)(Math.random() * 8.0));
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float ☃ = (this.f + ☃) / this.g;
      ☃ = 1.0F - ☃;
      ☃ *= ☃;
      ☃ = 1.0F - ☃;
      this.h = this.a * ☃;
      super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public int b(float var1) {
      int ☃ = super.b(☃);
      float ☃x = (float)this.f / this.g;
      ☃x *= ☃x;
      ☃x *= ☃x;
      int ☃xx = ☃ & 0xFF;
      int ☃xxx = ☃ >> 16 & 0xFF;
      ☃xxx += (int)(☃x * 15.0F * 16.0F);
      if (☃xxx > 240) {
         ☃xxx = 240;
      }

      return ☃xx | ☃xxx << 16;
   }

   @Override
   public float c(float var1) {
      float ☃ = super.c(☃);
      float ☃x = (float)this.f / this.g;
      ☃x = ☃x * ☃x * ☃x * ☃x;
      return ☃ * (1.0F - ☃x) + ☃x;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      float ☃ = (float)this.f / this.g;
      float var3 = -☃ + ☃ * ☃ * 2.0F;
      float var4 = 1.0F - var3;
      this.s = this.az + this.v * var4;
      this.t = this.aA + this.w * var4 + (1.0F - ☃);
      this.u = this.aB + this.x * var4;
      if (this.f++ >= this.g) {
         this.J();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bef(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }
}
