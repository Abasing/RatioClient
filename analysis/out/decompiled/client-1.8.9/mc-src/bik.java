public class bik extends biv<ux> {
   private static final jy e = new jy("textures/entity/boat.png");
   protected bbo a = new bax();

   public bik(biu var1) {
      super(☃);
      this.c = 0.5F;
   }

   public void a(ux var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)☃, (float)☃ + 0.25F, (float)☃);
      bfl.b(180.0F - ☃, 0.0F, 1.0F, 0.0F);
      float ☃ = ☃.l() - ☃;
      float ☃x = ☃.j() - ☃;
      if (☃x < 0.0F) {
         ☃x = 0.0F;
      }

      if (☃ > 0.0F) {
         bfl.b(ns.a(☃) * ☃ * ☃x / 10.0F * ☃.m(), 1.0F, 0.0F, 0.0F);
      }

      float ☃xx = 0.75F;
      bfl.a(☃xx, ☃xx, ☃xx);
      bfl.a(1.0F / ☃xx, 1.0F / ☃xx, 1.0F / ☃xx);
      this.c(☃);
      bfl.a(-1.0F, -1.0F, 1.0F);
      this.a.a(☃, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      bfl.F();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(ux var1) {
      return e;
   }
}
