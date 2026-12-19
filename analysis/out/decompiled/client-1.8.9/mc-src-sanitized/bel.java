public class bel extends beb {
   protected bel(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman - 0.125, snowman, snowman, snowman, snowman);
      this.ar = 0.4F;
      this.as = 0.4F;
      this.at = 0.7F;
      this.k(0);
      this.a(0.01F, 0.01F);
      this.h = this.h * (this.V.nextFloat() * 0.6F + 0.2F);
      this.v = snowman * 0.0;
      this.w = snowman * 0.0;
      this.x = snowman * 0.0;
      this.g = (int)(16.0 / (Math.random() * 0.8 + 0.2));
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.d(this.v, this.w, this.x);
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
         return new bel(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
