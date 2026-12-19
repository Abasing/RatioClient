public class bkj extends bjo<uk> {
   private static final jy a = new jy("textures/entity/wither/wither_invulnerable.png");
   private static final jy e = new jy("textures/entity/wither/wither.png");

   public bkj(biu var1) {
      super(snowman, new bcl(0.0F), 1.0F);
      this.a(new blj(this));
   }

   public void a(uk var1, double var2, double var4, double var6, float var8, float var9) {
      bfc.a(snowman, true);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(uk var1) {
      int snowman = snowman.cl();
      return snowman > 0 && (snowman > 80 || snowman / 5 % 2 != 1) ? a : e;
   }

   protected void a(uk var1, float var2) {
      float snowman = 2.0F;
      int snowmanx = snowman.cl();
      if (snowmanx > 0) {
         snowman -= (snowmanx - snowman) / 220.0F * 0.5F;
      }

      bfl.a(snowman, snowman, snowman);
   }
}
