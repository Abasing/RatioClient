public class bjy extends bjo<wb> {
   private static final jy a = new jy("textures/entity/slime/slime.png");

   public bjy(biu var1, bbo var2, float var3) {
      super(snowman, snowman, snowman);
      this.a(new bld(this));
   }

   public void a(wb var1, double var2, double var4, double var6, float var8, float var9) {
      this.c = 0.25F * snowman.cm();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected void a(wb var1, float var2) {
      float snowman = snowman.cm();
      float snowmanx = (snowman.c + (snowman.b - snowman.c) * snowman) / (snowman * 0.5F + 1.0F);
      float snowmanxx = 1.0F / (snowmanx + 1.0F);
      bfl.a(snowmanxx * snowman, 1.0F / snowmanxx * snowman, snowmanxx * snowman);
   }

   protected jy a(wb var1) {
      return a;
   }
}
