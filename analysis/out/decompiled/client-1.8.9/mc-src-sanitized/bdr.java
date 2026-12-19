public class bdr extends beb {
   private float a;

   protected bdr(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.v = this.v * 0.01F + snowman;
      this.w = this.w * 0.01F + snowman;
      this.x = this.x * 0.01F + snowman;
      this.s = this.s + (this.V.nextFloat() - this.V.nextFloat()) * 0.05F;
      this.t = this.t + (this.V.nextFloat() - this.V.nextFloat()) * 0.05F;
      this.u = this.u + (this.V.nextFloat() - this.V.nextFloat()) * 0.05F;
      this.a = this.h;
      this.ar = this.as = this.at = 1.0F;
      this.g = (int)(8.0 / (Math.random() * 0.8 + 0.2)) + 4;
      this.T = true;
      this.k(48);
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float snowman = (this.f + snowman) / this.g;
      this.h = this.a * (1.0F - snowman * snowman * 0.5F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public int b(float var1) {
      float snowman = (this.f + snowman) / this.g;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      int snowmanx = super.b(snowman);
      int snowmanxx = snowmanx & 0xFF;
      int snowmanxxx = snowmanx >> 16 & 0xFF;
      snowmanxx += (int)(snowman * 15.0F * 16.0F);
      if (snowmanxx > 240) {
         snowmanxx = 240;
      }

      return snowmanxx | snowmanxxx << 16;
   }

   @Override
   public float c(float var1) {
      float snowman = (this.f + snowman) / this.g;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      float snowmanx = super.c(snowman);
      return snowmanx * snowman + (1.0F - snowman);
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.f++ >= this.g) {
         this.J();
      }

      this.d(this.v, this.w, this.x);
      this.v *= 0.96F;
      this.w *= 0.96F;
      this.x *= 0.96F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdr(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
