public class bdo extends beb {
   private float a;
   private double az;
   private double aA;
   private double aB;

   protected bdo(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      this.az = snowman;
      this.aA = snowman;
      this.aB = snowman;
      this.s = this.p = snowman + snowman;
      this.t = this.q = snowman + snowman;
      this.u = this.r = snowman + snowman;
      float snowman = this.V.nextFloat() * 0.6F + 0.4F;
      this.a = this.h = this.V.nextFloat() * 0.5F + 0.2F;
      this.ar = this.as = this.at = 1.0F * snowman;
      this.as *= 0.9F;
      this.ar *= 0.9F;
      this.g = (int)(Math.random() * 10.0) + 30;
      this.T = true;
      this.k((int)(Math.random() * 26.0 + 1.0 + 224.0));
   }

   @Override
   public int b(float var1) {
      int snowman = super.b(snowman);
      float snowmanx = (float)this.f / this.g;
      snowmanx *= snowmanx;
      snowmanx *= snowmanx;
      int snowmanxx = snowman & 0xFF;
      int snowmanxxx = snowman >> 16 & 0xFF;
      snowmanxxx += (int)(snowmanx * 15.0F * 16.0F);
      if (snowmanxxx > 240) {
         snowmanxxx = 240;
      }

      return snowmanxx | snowmanxxx << 16;
   }

   @Override
   public float c(float var1) {
      float snowman = super.c(snowman);
      float snowmanx = (float)this.f / this.g;
      snowmanx *= snowmanx;
      snowmanx *= snowmanx;
      return snowman * (1.0F - snowmanx) + snowmanx;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      float snowman = (float)this.f / this.g;
      snowman = 1.0F - snowman;
      float snowmanx = 1.0F - snowman;
      snowmanx *= snowmanx;
      snowmanx *= snowmanx;
      this.s = this.az + this.v * snowman;
      this.t = this.aA + this.w * snowman - snowmanx * 1.2F;
      this.u = this.aB + this.x * snowman;
      if (this.f++ >= this.g) {
         this.J();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdo(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
