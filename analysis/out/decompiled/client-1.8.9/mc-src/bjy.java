public class bjy extends bjo<wb> {
   private static final jy a = new jy("textures/entity/slime/slime.png");

   public bjy(biu var1, bbo var2, float var3) {
      super(☃, ☃, ☃);
      this.a(new bld(this));
   }

   public void a(wb var1, double var2, double var4, double var6, float var8, float var9) {
      this.c = 0.25F * ☃.cm();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected void a(wb var1, float var2) {
      float ☃ = ☃.cm();
      float ☃x = (☃.c + (☃.b - ☃.c) * ☃) / (☃ * 0.5F + 1.0F);
      float ☃xx = 1.0F / (☃x + 1.0F);
      bfl.a(☃xx * ☃, 1.0F / ☃xx * ☃, ☃xx * ☃);
   }

   protected jy a(wb var1) {
      return a;
   }
}
