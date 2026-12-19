public class bkk extends biv<xd> {
   private static final jy a = new jy("textures/entity/wither/wither_invulnerable.png");
   private static final jy e = new jy("textures/entity/wither/wither.png");
   private final bbz f = new bbz();

   public bkk(biu var1) {
      super(☃);
   }

   private float a(float var1, float var2, float var3) {
      float ☃ = ☃ - ☃;

      while (☃ < -180.0F) {
         ☃ += 360.0F;
      }

      while (☃ >= 180.0F) {
         ☃ -= 360.0F;
      }

      return ☃ + ☃ * ☃;
   }

   public void a(xd var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.p();
      float ☃ = this.a(☃.A, ☃.y, ☃);
      float ☃x = ☃.B + (☃.z - ☃.B) * ☃;
      bfl.b((float)☃, (float)☃, (float)☃);
      float ☃xx = 0.0625F;
      bfl.B();
      bfl.a(-1.0F, -1.0F, 1.0F);
      bfl.d();
      this.c(☃);
      this.f.a(☃, 0.0F, 0.0F, 0.0F, ☃, ☃x, ☃xx);
      bfl.F();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(xd var1) {
      return ☃.l() ? a : e;
   }
}
