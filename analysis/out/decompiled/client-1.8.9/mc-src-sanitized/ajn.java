public class ajn extends ahj {
   public ajn() {
      super(arm.B, false, arn.c);
      this.a(yz.c);
      this.L = 0.8F;
   }

   @Override
   public adf m() {
      return adf.d;
   }

   @Override
   public void a(adm var1, cj var2, pk var3, float var4) {
      if (snowman.av()) {
         super.a(snowman, snowman, snowman, snowman);
      } else {
         snowman.e(snowman, 0.0F);
      }
   }

   @Override
   public void a(adm var1, pk var2) {
      if (snowman.av()) {
         super.a(snowman, snowman);
      } else if (snowman.w < 0.0) {
         snowman.w = -snowman.w;
      }
   }

   @Override
   public void a(adm var1, cj var2, pk var3) {
      if (Math.abs(snowman.w) < 0.1 && !snowman.av()) {
         double snowman = 0.4 + Math.abs(snowman.w) * 0.2;
         snowman.v *= snowman;
         snowman.x *= snowman;
      }

      super.a(snowman, snowman, snowman);
   }
}
