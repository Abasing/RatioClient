public class bhf extends bhd<ale> {
   private static final jy c = new jy("textures/entity/enchanting_table_book.png");
   private bay d = new bay();

   public void a(ale var1, double var2, double var4, double var6, float var8, int var9) {
      bfl.E();
      bfl.b((float)☃ + 0.5F, (float)☃ + 0.75F, (float)☃ + 0.5F);
      float ☃ = ☃.a + ☃;
      bfl.b(0.0F, 0.1F + ns.a(☃ * 0.1F) * 0.01F, 0.0F);
      float ☃x = ☃.l - ☃.m;

      while (☃x >= (float) Math.PI) {
         ☃x -= (float) (Math.PI * 2);
      }

      while (☃x < (float) -Math.PI) {
         ☃x += (float) (Math.PI * 2);
      }

      float ☃xx = ☃.m + ☃x * ☃;
      bfl.b(-☃xx * 180.0F / (float) Math.PI, 0.0F, 1.0F, 0.0F);
      bfl.b(80.0F, 0.0F, 0.0F, 1.0F);
      this.a(c);
      float ☃xxx = ☃.g + (☃.f - ☃.g) * ☃ + 0.25F;
      float ☃xxxx = ☃.g + (☃.f - ☃.g) * ☃ + 0.75F;
      ☃xxx = (☃xxx - ns.b((double)☃xxx)) * 1.6F - 0.3F;
      ☃xxxx = (☃xxxx - ns.b((double)☃xxxx)) * 1.6F - 0.3F;
      if (☃xxx < 0.0F) {
         ☃xxx = 0.0F;
      }

      if (☃xxxx < 0.0F) {
         ☃xxxx = 0.0F;
      }

      if (☃xxx > 1.0F) {
         ☃xxx = 1.0F;
      }

      if (☃xxxx > 1.0F) {
         ☃xxxx = 1.0F;
      }

      float ☃xxxxx = ☃.k + (☃.j - ☃.k) * ☃;
      bfl.o();
      this.d.a(null, ☃, ☃xxx, ☃xxxx, ☃xxxxx, 0.0F, 0.0625F);
      bfl.F();
   }
}
