public class biw extends biv<pp> {
   private static final jy a = new jy("textures/entity/experience_orb.png");

   public biw(biu var1) {
      super(snowman);
      this.c = 0.15F;
      this.d = 0.75F;
   }

   public void a(pp var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)snowman, (float)snowman, (float)snowman);
      this.c(snowman);
      int snowman = snowman.l();
      float snowmanx = (snowman % 4 * 16 + 0) / 64.0F;
      float snowmanxx = (snowman % 4 * 16 + 16) / 64.0F;
      float snowmanxxx = (snowman / 4 * 16 + 0) / 64.0F;
      float snowmanxxxx = (snowman / 4 * 16 + 16) / 64.0F;
      float snowmanxxxxx = 1.0F;
      float snowmanxxxxxx = 0.5F;
      float snowmanxxxxxxx = 0.25F;
      int snowmanxxxxxxxx = snowman.b(snowman);
      int snowmanxxxxxxxxx = snowmanxxxxxxxx % 65536;
      int snowmanxxxxxxxxxx = snowmanxxxxxxxx / 65536;
      bqs.a(bqs.r, snowmanxxxxxxxxx / 1.0F, snowmanxxxxxxxxxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float snowmanxxxxxxxxxxx = 255.0F;
      float snowmanxxxxxxxxxxxx = (snowman.a + snowman) / 2.0F;
      snowmanxxxxxxxxxx = (int)((ns.a(snowmanxxxxxxxxxxxx + 0.0F) + 1.0F) * 0.5F * 255.0F);
      int snowmanxxxxxxxxxxxxx = 255;
      int snowmanxxxxxxxxxxxxxx = (int)((ns.a(snowmanxxxxxxxxxxxx + (float) (Math.PI * 4.0 / 3.0)) + 1.0F) * 0.1F * 255.0F);
      bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
      float snowmanxxxxxxxxxxxxxxx = 0.3F;
      bfl.a(0.3F, 0.3F, 0.3F);
      bfx snowmanxxxxxxxxxxxxxxxx = bfx.a();
      bfd snowmanxxxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxxxxx.c();
      snowmanxxxxxxxxxxxxxxxxx.a(7, bms.l);
      snowmanxxxxxxxxxxxxxxxxx.b((double)(0.0F - snowmanxxxxxx), (double)(0.0F - snowmanxxxxxxx), 0.0)
         .a((double)snowmanx, (double)snowmanxxxx)
         .b(snowmanxxxxxxxxxx, 255, snowmanxxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      snowmanxxxxxxxxxxxxxxxxx.b((double)(snowmanxxxxx - snowmanxxxxxx), (double)(0.0F - snowmanxxxxxxx), 0.0)
         .a((double)snowmanxx, (double)snowmanxxxx)
         .b(snowmanxxxxxxxxxx, 255, snowmanxxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      snowmanxxxxxxxxxxxxxxxxx.b((double)(snowmanxxxxx - snowmanxxxxxx), (double)(1.0F - snowmanxxxxxxx), 0.0)
         .a((double)snowmanxx, (double)snowmanxxx)
         .b(snowmanxxxxxxxxxx, 255, snowmanxxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      snowmanxxxxxxxxxxxxxxxxx.b((double)(0.0F - snowmanxxxxxx), (double)(1.0F - snowmanxxxxxxx), 0.0)
         .a((double)snowmanx, (double)snowmanxxx)
         .b(snowmanxxxxxxxxxx, 255, snowmanxxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      snowmanxxxxxxxxxxxxxxxx.b();
      bfl.k();
      bfl.C();
      bfl.F();
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(pp var1) {
      return a;
   }
}
