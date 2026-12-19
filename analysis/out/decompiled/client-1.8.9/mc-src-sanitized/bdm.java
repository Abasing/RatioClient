public class bdm extends beb {
   float a;

   protected bdm(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(snowman, snowman, snowman, snowman, snowman, snowman, snowman, 1.0F);
   }

   protected bdm(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.v *= 0.1F;
      this.w *= 0.1F;
      this.x *= 0.1F;
      this.v += snowman * 0.4;
      this.w += snowman * 0.4;
      this.x += snowman * 0.4;
      this.ar = this.as = this.at = (float)(Math.random() * 0.3F + 0.6F);
      this.h *= 0.75F;
      this.h *= snowman;
      this.a = this.h;
      this.g = (int)(6.0 / (Math.random() * 0.8 + 0.6));
      this.g = (int)(this.g * snowman);
      this.T = false;
      this.k(65);
      this.t_();
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float snowman = (this.f + snowman) / this.g * 32.0F;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      this.h = this.a * snowman;
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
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
      this.as = (float)(this.as * 0.96);
      this.at = (float)(this.at * 0.9);
      this.v *= 0.7F;
      this.w *= 0.7F;
      this.x *= 0.7F;
      this.w -= 0.02F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         beb snowman = new bdm(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         snowman.b(snowman.b() * 0.3F, snowman.g() * 0.8F, snowman.i());
         snowman.k();
         return snowman;
      }
   }

   public static class b implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdm(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
