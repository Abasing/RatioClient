public class bji extends bjo<vu> {
   private static final jy a = new jy("textures/entity/slime/magmacube.png");

   public bji(biu var1) {
      super(☃, new bbl(), 0.25F);
   }

   protected jy a(vu var1) {
      return a;
   }

   protected void a(vu var1, float var2) {
      int ☃ = ☃.cm();
      float ☃x = (☃.c + (☃.b - ☃.c) * ☃) / (☃ * 0.5F + 1.0F);
      float ☃xx = 1.0F / (☃x + 1.0F);
      float ☃xxx = ☃;
      bfl.a(☃xx * ☃xxx, 1.0F / ☃xx * ☃xxx, ☃xx * ☃xxx);
   }
}
