public class bkl extends bjo<ua> {
   private static final jy a = new jy("textures/entity/wolf/wolf.png");
   private static final jy e = new jy("textures/entity/wolf/wolf_tame.png");
   private static final jy j = new jy("textures/entity/wolf/wolf_angry.png");

   public bkl(biu var1, bbo var2, float var3) {
      super(snowman, snowman, snowman);
      this.a(new blk(this));
   }

   protected float a(ua var1, float var2) {
      return snowman.cu();
   }

   public void a(ua var1, double var2, double var4, double var6, float var8, float var9) {
      if (snowman.ct()) {
         float snowman = snowman.c(snowman) * snowman.p(snowman);
         bfl.c(snowman, snowman, snowman);
      }

      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(ua var1) {
      if (snowman.cl()) {
         return e;
      } else {
         return snowman.cv() ? j : a;
      }
   }
}
