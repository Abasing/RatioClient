public class bio extends bjo<vn> {
   private static final jy a = new jy("textures/entity/creeper/creeper.png");

   public bio(biu var1) {
      super(snowman, new bbc(), 0.5F);
      this.a(new bkr(this));
   }

   protected void a(vn var1, float var2) {
      float snowman = snowman.a(snowman);
      float snowmanx = 1.0F + ns.a(snowman * 100.0F) * snowman * 0.01F;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      snowman *= snowman;
      snowman *= snowman;
      float snowmanxx = (1.0F + snowman * 0.4F) * snowmanx;
      float snowmanxxx = (1.0F + snowman * 0.1F) / snowmanx;
      bfl.a(snowmanxx, snowmanxxx, snowmanxx);
   }

   protected int a(vn var1, float var2, float var3) {
      float snowman = snowman.a(snowman);
      if ((int)(snowman * 10.0F) % 2 == 0) {
         return 0;
      } else {
         int snowmanx = (int)(snowman * 0.2F * 255.0F);
         snowmanx = ns.a(snowmanx, 0, 255);
         return snowmanx << 24 | 16777215;
      }
   }

   protected jy a(vn var1) {
      return a;
   }
}
