public class bkb extends bjo<tx> {
   private static final jy a = new jy("textures/entity/squid.png");

   public bkb(biu var1, bbo var2, float var3) {
      super(snowman, snowman, snowman);
   }

   protected jy a(tx var1) {
      return a;
   }

   protected void a(tx var1, float var2, float var3, float var4) {
      float snowman = snowman.b + (snowman.a - snowman.b) * snowman;
      float snowmanx = snowman.bk + (snowman.c - snowman.bk) * snowman;
      bfl.b(0.0F, 0.5F, 0.0F);
      bfl.b(180.0F - snowman, 0.0F, 1.0F, 0.0F);
      bfl.b(snowman, 1.0F, 0.0F, 0.0F);
      bfl.b(snowmanx, 0.0F, 1.0F, 0.0F);
      bfl.b(0.0F, -1.2F, 0.0F);
   }

   protected float a(tx var1, float var2) {
      return snowman.bo + (snowman.bn - snowman.bo) * snowman;
   }
}
