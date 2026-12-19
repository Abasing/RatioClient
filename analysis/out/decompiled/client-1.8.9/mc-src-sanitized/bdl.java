public class bdl extends beb {
   protected bdl(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.ar = 1.0F;
      this.as = 1.0F;
      this.at = 1.0F;
      this.k(32);
      this.a(0.02F, 0.02F);
      this.h = this.h * (this.V.nextFloat() * 0.6F + 0.2F);
      this.v = snowman * 0.2F + (Math.random() * 2.0 - 1.0) * 0.02F;
      this.w = snowman * 0.2F + (Math.random() * 2.0 - 1.0) * 0.02F;
      this.x = snowman * 0.2F + (Math.random() * 2.0 - 1.0) * 0.02F;
      this.g = (int)(8.0 / (Math.random() * 0.8 + 0.2));
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.w += 0.002;
      this.d(this.v, this.w, this.x);
      this.v *= 0.85F;
      this.w *= 0.85F;
      this.x *= 0.85F;
      if (this.o.p(new cj(this)).c().t() != arm.h) {
         this.J();
      }

      if (this.g-- <= 0) {
         this.J();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdl(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
