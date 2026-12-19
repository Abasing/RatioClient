public class bhf extends bhd<ale> {
   private static final jy c = new jy("textures/entity/enchanting_table_book.png");
   private bay d = new bay();

   public void a(ale var1, double var2, double var4, double var6, float var8, int var9) {
      bfl.E();
      bfl.b((float)snowman + 0.5F, (float)snowman + 0.75F, (float)snowman + 0.5F);
      float snowman = snowman.a + snowman;
      bfl.b(0.0F, 0.1F + ns.a(snowman * 0.1F) * 0.01F, 0.0F);
      float snowmanx = snowman.l - snowman.m;

      while (snowmanx >= (float) Math.PI) {
         snowmanx -= (float) (Math.PI * 2);
      }

      while (snowmanx < (float) -Math.PI) {
         snowmanx += (float) (Math.PI * 2);
      }

      float snowmanxx = snowman.m + snowmanx * snowman;
      bfl.b(-snowmanxx * 180.0F / (float) Math.PI, 0.0F, 1.0F, 0.0F);
      bfl.b(80.0F, 0.0F, 0.0F, 1.0F);
      this.a(c);
      float snowmanxxx = snowman.g + (snowman.f - snowman.g) * snowman + 0.25F;
      float snowmanxxxx = snowman.g + (snowman.f - snowman.g) * snowman + 0.75F;
      snowmanxxx = (snowmanxxx - ns.b((double)snowmanxxx)) * 1.6F - 0.3F;
      snowmanxxxx = (snowmanxxxx - ns.b((double)snowmanxxxx)) * 1.6F - 0.3F;
      if (snowmanxxx < 0.0F) {
         snowmanxxx = 0.0F;
      }

      if (snowmanxxxx < 0.0F) {
         snowmanxxxx = 0.0F;
      }

      if (snowmanxxx > 1.0F) {
         snowmanxxx = 1.0F;
      }

      if (snowmanxxxx > 1.0F) {
         snowmanxxxx = 1.0F;
      }

      float snowmanxxxxx = snowman.k + (snowman.j - snowman.k) * snowman;
      bfl.o();
      this.d.a(null, snowman, snowmanxxx, snowmanxxxx, snowmanxxxxx, 0.0F, 0.0625F);
      bfl.F();
   }
}
