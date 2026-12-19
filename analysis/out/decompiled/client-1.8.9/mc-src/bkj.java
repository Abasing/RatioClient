public class bkj extends bjo<uk> {
   private static final jy a = new jy("textures/entity/wither/wither_invulnerable.png");
   private static final jy e = new jy("textures/entity/wither/wither.png");

   public bkj(biu var1) {
      super(☃, new bcl(0.0F), 1.0F);
      this.a(new blj(this));
   }

   public void a(uk var1, double var2, double var4, double var6, float var8, float var9) {
      bfc.a(☃, true);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(uk var1) {
      int ☃ = ☃.cl();
      return ☃ > 0 && (☃ > 80 || ☃ / 5 % 2 != 1) ? a : e;
   }

   protected void a(uk var1, float var2) {
      float ☃ = 2.0F;
      int ☃x = ☃.cl();
      if (☃x > 0) {
         ☃ -= (☃x - ☃) / 220.0F * 0.5F;
      }

      bfl.a(☃, ☃, ☃);
   }
}
