public class bdo extends beb {
   private float a;
   private double az;
   private double aA;
   private double aB;

   protected bdo(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      this.az = ☃;
      this.aA = ☃;
      this.aB = ☃;
      this.s = this.p = ☃ + ☃;
      this.t = this.q = ☃ + ☃;
      this.u = this.r = ☃ + ☃;
      float ☃ = this.V.nextFloat() * 0.6F + 0.4F;
      this.a = this.h = this.V.nextFloat() * 0.5F + 0.2F;
      this.ar = this.as = this.at = 1.0F * ☃;
      this.as *= 0.9F;
      this.ar *= 0.9F;
      this.g = (int)(Math.random() * 10.0) + 30;
      this.T = true;
      this.k((int)(Math.random() * 26.0 + 1.0 + 224.0));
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
      ☃x *= ☃x;
      ☃x *= ☃x;
      return ☃ * (1.0F - ☃x) + ☃x;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      float ☃ = (float)this.f / this.g;
      ☃ = 1.0F - ☃;
      float ☃x = 1.0F - ☃;
      ☃x *= ☃x;
      ☃x *= ☃x;
      this.s = this.az + this.v * ☃;
      this.t = this.aA + this.w * ☃ - ☃x * 1.2F;
      this.u = this.aB + this.x * ☃;
      if (this.f++ >= this.g) {
         this.J();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdo(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }
}
