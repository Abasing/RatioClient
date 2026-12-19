public class bir extends bjo<ug> {
   private static final jy e = new jy("textures/entity/endercrystal/endercrystal_beam.png");
   private static final jy j = new jy("textures/entity/enderdragon/dragon_exploding.png");
   private static final jy k = new jy("textures/entity/enderdragon/dragon.png");
   protected bco a = (bco)this.f;

   public bir(biu var1) {
      super(snowman, new bco(0.0F), 0.5F);
      this.a(new bkv(this));
      this.a(new bku());
   }

   protected void a(ug var1, float var2, float var3, float var4) {
      float snowman = (float)snowman.b(7, snowman)[0];
      float snowmanx = (float)(snowman.b(5, snowman)[1] - snowman.b(10, snowman)[1]);
      bfl.b(-snowman, 0.0F, 1.0F, 0.0F);
      bfl.b(snowmanx * 10.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(0.0F, 0.0F, 1.0F);
      if (snowman.ax > 0) {
         float snowmanxx = (snowman.ax + snowman - 1.0F) / 20.0F * 1.6F;
         snowmanxx = ns.c(snowmanxx);
         if (snowmanxx > 1.0F) {
            snowmanxx = 1.0F;
         }

         bfl.b(snowmanxx * this.b(snowman), 0.0F, 0.0F, 1.0F);
      }
   }

   protected void a(ug var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (snowman.by > 0) {
         float snowman = snowman.by / 200.0F;
         bfl.c(515);
         bfl.d();
         bfl.a(516, snowman);
         this.a(j);
         this.f.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         bfl.a(516, 0.1F);
         bfl.c(514);
      }

      this.c(snowman);
      this.f.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (snowman.au > 0) {
         bfl.c(514);
         bfl.x();
         bfl.l();
         bfl.b(770, 771);
         bfl.c(1.0F, 0.0F, 0.0F, 0.5F);
         this.f.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         bfl.w();
         bfl.k();
         bfl.c(515);
      }
   }

   public void a(ug var1, double var2, double var4, double var6, float var8, float var9) {
      bfc.a(snowman, false);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      if (snowman.bz != null) {
         this.a(snowman, snowman, snowman, snowman, snowman);
      }
   }

   protected void a(ug var1, double var2, double var4, double var6, float var8) {
      float snowman = snowman.bz.a + snowman;
      float snowmanx = ns.a(snowman * 0.2F) / 2.0F + 0.5F;
      snowmanx = (snowmanx * snowmanx + snowmanx) * 0.2F;
      float snowmanxx = (float)(snowman.bz.s - snowman.s - (snowman.p - snowman.s) * (1.0F - snowman));
      float snowmanxxx = (float)(snowmanx + snowman.bz.t - 1.0 - snowman.t - (snowman.q - snowman.t) * (1.0F - snowman));
      float snowmanxxxx = (float)(snowman.bz.u - snowman.u - (snowman.r - snowman.u) * (1.0F - snowman));
      float snowmanxxxxx = ns.c(snowmanxx * snowmanxx + snowmanxxxx * snowmanxxxx);
      float snowmanxxxxxx = ns.c(snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx);
      bfl.E();
      bfl.b((float)snowman, (float)snowman + 2.0F, (float)snowman);
      bfl.b((float)(-Math.atan2(snowmanxxxx, snowmanxx)) * 180.0F / (float) Math.PI - 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b((float)(-Math.atan2(snowmanxxxxx, snowmanxxx)) * 180.0F / (float) Math.PI - 90.0F, 1.0F, 0.0F, 0.0F);
      bfx snowmanxxxxxxx = bfx.a();
      bfd snowmanxxxxxxxx = snowmanxxxxxxx.c();
      avc.a();
      bfl.p();
      this.a(e);
      bfl.j(7425);
      float snowmanxxxxxxxxx = 0.0F - (snowman.W + snowman) * 0.01F;
      float snowmanxxxxxxxxxx = ns.c(snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx) / 32.0F - (snowman.W + snowman) * 0.01F;
      snowmanxxxxxxxx.a(5, bms.i);
      int snowmanxxxxxxxxxxx = 8;

      for (int snowmanxxxxxxxxxxxx = 0; snowmanxxxxxxxxxxxx <= 8; snowmanxxxxxxxxxxxx++) {
         float snowmanxxxxxxxxxxxxx = ns.a(snowmanxxxxxxxxxxxx % 8 * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
         float snowmanxxxxxxxxxxxxxx = ns.b(snowmanxxxxxxxxxxxx % 8 * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
         float snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx % 8 * 1.0F / 8.0F;
         snowmanxxxxxxxx.b((double)(snowmanxxxxxxxxxxxxx * 0.2F), (double)(snowmanxxxxxxxxxxxxxx * 0.2F), 0.0)
            .a((double)snowmanxxxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxx)
            .b(0, 0, 0, 255)
            .d();
         snowmanxxxxxxxx.b((double)snowmanxxxxxxxxxxxxx, (double)snowmanxxxxxxxxxxxxxx, (double)snowmanxxxxxx)
            .a((double)snowmanxxxxxxxxxxxxxxx, (double)snowmanxxxxxxxxx)
            .b(255, 255, 255, 255)
            .d();
      }

      snowmanxxxxxxx.b();
      bfl.o();
      bfl.j(7424);
      avc.b();
      bfl.F();
   }

   protected jy a(ug var1) {
      return k;
   }
}
