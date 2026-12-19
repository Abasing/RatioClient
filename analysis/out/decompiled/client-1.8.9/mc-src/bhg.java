public class bhg extends bhd<alf> {
   private static final jy c = new jy("textures/entity/chest/ender.png");
   private baz d = new baz();

   public void a(alf var1, double var2, double var4, double var6, float var8, int var9) {
      int ☃ = 0;
      if (☃.t()) {
         ☃ = ☃.u();
      }

      if (☃ >= 0) {
         this.a(a[☃]);
         bfl.n(5890);
         bfl.E();
         bfl.a(4.0F, 4.0F, 1.0F);
         bfl.b(0.0625F, 0.0625F, 0.0625F);
         bfl.n(5888);
      } else {
         this.a(c);
      }

      bfl.E();
      bfl.B();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.b((float)☃, (float)☃ + 1.0F, (float)☃ + 1.0F);
      bfl.a(1.0F, -1.0F, -1.0F);
      bfl.b(0.5F, 0.5F, 0.5F);
      int ☃x = 0;
      if (☃ == 2) {
         ☃x = 180;
      }

      if (☃ == 3) {
         ☃x = 0;
      }

      if (☃ == 4) {
         ☃x = 90;
      }

      if (☃ == 5) {
         ☃x = -90;
      }

      bfl.b((float)☃x, 0.0F, 1.0F, 0.0F);
      bfl.b(-0.5F, -0.5F, -0.5F);
      float ☃xx = ☃.f + (☃.a - ☃.f) * ☃;
      ☃xx = 1.0F - ☃xx;
      ☃xx = 1.0F - ☃xx * ☃xx * ☃xx;
      this.d.a.f = -(☃xx * (float) Math.PI / 2.0F);
      this.d.a();
      bfl.C();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      if (☃ >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }
}
