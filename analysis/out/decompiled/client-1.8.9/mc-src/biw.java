public class biw extends biv<pp> {
   private static final jy a = new jy("textures/entity/experience_orb.png");

   public biw(biu var1) {
      super(☃);
      this.c = 0.15F;
      this.d = 0.75F;
   }

   public void a(pp var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)☃, (float)☃, (float)☃);
      this.c(☃);
      int ☃ = ☃.l();
      float ☃x = (☃ % 4 * 16 + 0) / 64.0F;
      float ☃xx = (☃ % 4 * 16 + 16) / 64.0F;
      float ☃xxx = (☃ / 4 * 16 + 0) / 64.0F;
      float ☃xxxx = (☃ / 4 * 16 + 16) / 64.0F;
      float ☃xxxxx = 1.0F;
      float ☃xxxxxx = 0.5F;
      float ☃xxxxxxx = 0.25F;
      int ☃xxxxxxxx = ☃.b(☃);
      int ☃xxxxxxxxx = ☃xxxxxxxx % 65536;
      int ☃xxxxxxxxxx = ☃xxxxxxxx / 65536;
      bqs.a(bqs.r, ☃xxxxxxxxx / 1.0F, ☃xxxxxxxxxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float ☃xxxxxxxxxxx = 255.0F;
      float ☃xxxxxxxxxxxx = (☃.a + ☃) / 2.0F;
      ☃xxxxxxxxxx = (int)((ns.a(☃xxxxxxxxxxxx + 0.0F) + 1.0F) * 0.5F * 255.0F);
      int ☃xxxxxxxxxxxxx = 255;
      int ☃xxxxxxxxxxxxxx = (int)((ns.a(☃xxxxxxxxxxxx + (float) (Math.PI * 4.0 / 3.0)) + 1.0F) * 0.1F * 255.0F);
      bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
      float ☃xxxxxxxxxxxxxxx = 0.3F;
      bfl.a(0.3F, 0.3F, 0.3F);
      bfx ☃xxxxxxxxxxxxxxxx = bfx.a();
      bfd ☃xxxxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxxxxx.c();
      ☃xxxxxxxxxxxxxxxxx.a(7, bms.l);
      ☃xxxxxxxxxxxxxxxxx.b((double)(0.0F - ☃xxxxxx), (double)(0.0F - ☃xxxxxxx), 0.0)
         .a((double)☃x, (double)☃xxxx)
         .b(☃xxxxxxxxxx, 255, ☃xxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      ☃xxxxxxxxxxxxxxxxx.b((double)(☃xxxxx - ☃xxxxxx), (double)(0.0F - ☃xxxxxxx), 0.0)
         .a((double)☃xx, (double)☃xxxx)
         .b(☃xxxxxxxxxx, 255, ☃xxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      ☃xxxxxxxxxxxxxxxxx.b((double)(☃xxxxx - ☃xxxxxx), (double)(1.0F - ☃xxxxxxx), 0.0)
         .a((double)☃xx, (double)☃xxx)
         .b(☃xxxxxxxxxx, 255, ☃xxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      ☃xxxxxxxxxxxxxxxxx.b((double)(0.0F - ☃xxxxxx), (double)(1.0F - ☃xxxxxxx), 0.0)
         .a((double)☃x, (double)☃xxx)
         .b(☃xxxxxxxxxx, 255, ☃xxxxxxxxxxxxxx, 128)
         .c(0.0F, 1.0F, 0.0F)
         .d();
      ☃xxxxxxxxxxxxxxxx.b();
      bfl.k();
      bfl.C();
      bfl.F();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(pp var1) {
      return a;
   }
}
