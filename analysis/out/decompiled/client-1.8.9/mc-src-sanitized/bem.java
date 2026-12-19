public class bem extends beb {
   protected bem(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      float snowman = this.V.nextFloat() * 0.1F + 0.2F;
      this.ar = snowman;
      this.as = snowman;
      this.at = snowman;
      this.k(0);
      this.a(0.02F, 0.02F);
      this.h = this.h * (this.V.nextFloat() * 0.6F + 0.5F);
      this.v *= 0.02F;
      this.w *= 0.02F;
      this.x *= 0.02F;
      this.g = (int)(20.0 / (Math.random() * 0.8 + 0.2));
      this.T = true;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.d(this.v, this.w, this.x);
      this.v *= 0.99;
      this.w *= 0.99;
      this.x *= 0.99;
      if (this.g-- <= 0) {
         this.J();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         beb snowman = new bem(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         snowman.k(82);
         snowman.b(1.0F, 1.0F, 1.0F);
         return snowman;
      }
   }

   public static class b implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bem(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
