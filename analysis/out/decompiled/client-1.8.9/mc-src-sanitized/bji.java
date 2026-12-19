public class bji extends bjo<vu> {
   private static final jy a = new jy("textures/entity/slime/magmacube.png");

   public bji(biu var1) {
      super(snowman, new bbl(), 0.25F);
   }

   protected jy a(vu var1) {
      return a;
   }

   protected void a(vu var1, float var2) {
      int snowman = snowman.cm();
      float snowmanx = (snowman.c + (snowman.b - snowman.c) * snowman) / (snowman * 0.5F + 1.0F);
      float snowmanxx = 1.0F / (snowmanx + 1.0F);
      float snowmanxxx = snowman;
      bfl.a(snowmanxx * snowmanxxx, 1.0F / snowmanxx * snowmanxxx, snowmanxx * snowmanxxx);
   }
}
