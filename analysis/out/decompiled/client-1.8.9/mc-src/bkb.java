public class bkb extends bjo<tx> {
   private static final jy a = new jy("textures/entity/squid.png");

   public bkb(biu var1, bbo var2, float var3) {
      super(☃, ☃, ☃);
   }

   protected jy a(tx var1) {
      return a;
   }

   protected void a(tx var1, float var2, float var3, float var4) {
      float ☃ = ☃.b + (☃.a - ☃.b) * ☃;
      float ☃x = ☃.bk + (☃.c - ☃.bk) * ☃;
      bfl.b(0.0F, 0.5F, 0.0F);
      bfl.b(180.0F - ☃, 0.0F, 1.0F, 0.0F);
      bfl.b(☃, 1.0F, 0.0F, 0.0F);
      bfl.b(☃x, 0.0F, 1.0F, 0.0F);
      bfl.b(0.0F, -1.2F, 0.0F);
   }

   protected float a(tx var1, float var2) {
      return ☃.bo + (☃.bn - ☃.bo) * ☃;
   }
}
