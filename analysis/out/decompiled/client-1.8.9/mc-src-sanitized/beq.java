public class beq extends beb {
   protected beq(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.v *= 0.3F;
      this.w = Math.random() * 0.2F + 0.1F;
      this.x *= 0.3F;
      this.ar = 1.0F;
      this.as = 1.0F;
      this.at = 1.0F;
      this.k(19);
      this.a(0.01F, 0.01F);
      this.g = (int)(8.0 / (Math.random() * 0.8 + 0.2));
      this.i = 0.0F;
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.w = this.w - this.i;
      this.d(this.v, this.w, this.x);
      this.v *= 0.98F;
      this.w *= 0.98F;
      this.x *= 0.98F;
      int snowman = 60 - this.g;
      float snowmanx = snowman * 0.001F;
      this.a(snowmanx, snowmanx);
      this.k(19 + snowman % 4);
      if (this.g-- <= 0) {
         this.J();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new beq(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
