public class bkg extends bjo<ty> {
   private static final jy a = new jy("textures/entity/iron_golem.png");

   public bkg(biu var1) {
      super(snowman, new bch(), 0.5F);
      this.a(new blh(this));
   }

   protected jy a(ty var1) {
      return a;
   }

   protected void a(ty var1, float var2, float var3, float var4) {
      super.a(snowman, snowman, snowman, snowman);
      if (!(snowman.aB < 0.01)) {
         float snowman = 13.0F;
         float snowmanx = snowman.aC - snowman.aB * (1.0F - snowman) + 6.0F;
         float snowmanxx = (Math.abs(snowmanx % snowman - snowman * 0.5F) - snowman * 0.25F) / (snowman * 0.25F);
         bfl.b(6.5F * snowmanxx, 0.0F, 0.0F, 1.0F);
      }
   }
}
