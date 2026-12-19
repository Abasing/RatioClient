public class bki extends bjo<wd> {
   private static final jy a = new jy("textures/entity/witch.png");

   public bki(biu var1) {
      super(snowman, new bck(0.0F), 0.5F);
      this.a(new bli(this));
   }

   public void a(wd var1, double var2, double var4, double var6, float var8, float var9) {
      ((bck)this.f).g = snowman.bA() != null;
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(wd var1) {
      return a;
   }

   @Override
   public void C_() {
      bfl.b(0.0F, 0.1875F, 0.0F);
   }

   protected void a(wd var1, float var2) {
      float snowman = 0.9375F;
      bfl.a(snowman, snowman, snowman);
   }
}
