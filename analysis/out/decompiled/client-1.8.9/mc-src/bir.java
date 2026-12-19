public class bir extends bjo<ug> {
   private static final jy e = new jy("textures/entity/endercrystal/endercrystal_beam.png");
   private static final jy j = new jy("textures/entity/enderdragon/dragon_exploding.png");
   private static final jy k = new jy("textures/entity/enderdragon/dragon.png");
   protected bco a = (bco)this.f;

   public bir(biu var1) {
      super(☃, new bco(0.0F), 0.5F);
      this.a(new bkv(this));
      this.a(new bku());
   }

   protected void a(ug var1, float var2, float var3, float var4) {
      float ☃ = (float)☃.b(7, ☃)[0];
      float ☃x = (float)(☃.b(5, ☃)[1] - ☃.b(10, ☃)[1]);
      bfl.b(-☃, 0.0F, 1.0F, 0.0F);
      bfl.b(☃x * 10.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(0.0F, 0.0F, 1.0F);
      if (☃.ax > 0) {
         float ☃xx = (☃.ax + ☃ - 1.0F) / 20.0F * 1.6F;
         ☃xx = ns.c(☃xx);
         if (☃xx > 1.0F) {
            ☃xx = 1.0F;
         }

         bfl.b(☃xx * this.b(☃), 0.0F, 0.0F, 1.0F);
      }
   }

   protected void a(ug var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (☃.by > 0) {
         float ☃ = ☃.by / 200.0F;
         bfl.c(515);
         bfl.d();
         bfl.a(516, ☃);
         this.a(j);
         this.f.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         bfl.a(516, 0.1F);
         bfl.c(514);
      }

      this.c(☃);
      this.f.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      if (☃.au > 0) {
         bfl.c(514);
         bfl.x();
         bfl.l();
         bfl.b(770, 771);
         bfl.c(1.0F, 0.0F, 0.0F, 0.5F);
         this.f.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         bfl.w();
         bfl.k();
         bfl.c(515);
      }
   }

   public void a(ug var1, double var2, double var4, double var6, float var8, float var9) {
      bfc.a(☃, false);
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
      if (☃.bz != null) {
         this.a(☃, ☃, ☃, ☃, ☃);
      }
   }

   protected void a(ug var1, double var2, double var4, double var6, float var8) {
      float ☃ = ☃.bz.a + ☃;
      float ☃x = ns.a(☃ * 0.2F) / 2.0F + 0.5F;
      ☃x = (☃x * ☃x + ☃x) * 0.2F;
      float ☃xx = (float)(☃.bz.s - ☃.s - (☃.p - ☃.s) * (1.0F - ☃));
      float ☃xxx = (float)(☃x + ☃.bz.t - 1.0 - ☃.t - (☃.q - ☃.t) * (1.0F - ☃));
      float ☃xxxx = (float)(☃.bz.u - ☃.u - (☃.r - ☃.u) * (1.0F - ☃));
      float ☃xxxxx = ns.c(☃xx * ☃xx + ☃xxxx * ☃xxxx);
      float ☃xxxxxx = ns.c(☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx);
      bfl.E();
      bfl.b((float)☃, (float)☃ + 2.0F, (float)☃);
      bfl.b((float)(-Math.atan2(☃xxxx, ☃xx)) * 180.0F / (float) Math.PI - 90.0F, 0.0F, 1.0F, 0.0F);
      bfl.b((float)(-Math.atan2(☃xxxxx, ☃xxx)) * 180.0F / (float) Math.PI - 90.0F, 1.0F, 0.0F, 0.0F);
      bfx ☃xxxxxxx = bfx.a();
      bfd ☃xxxxxxxx = ☃xxxxxxx.c();
      avc.a();
      bfl.p();
      this.a(e);
      bfl.j(7425);
      float ☃xxxxxxxxx = 0.0F - (☃.W + ☃) * 0.01F;
      float ☃xxxxxxxxxx = ns.c(☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx) / 32.0F - (☃.W + ☃) * 0.01F;
      ☃xxxxxxxx.a(5, bms.i);
      int ☃xxxxxxxxxxx = 8;

      for (int ☃xxxxxxxxxxxx = 0; ☃xxxxxxxxxxxx <= 8; ☃xxxxxxxxxxxx++) {
         float ☃xxxxxxxxxxxxx = ns.a(☃xxxxxxxxxxxx % 8 * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
         float ☃xxxxxxxxxxxxxx = ns.b(☃xxxxxxxxxxxx % 8 * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
         float ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx % 8 * 1.0F / 8.0F;
         ☃xxxxxxxx.b((double)(☃xxxxxxxxxxxxx * 0.2F), (double)(☃xxxxxxxxxxxxxx * 0.2F), 0.0)
            .a((double)☃xxxxxxxxxxxxxxx, (double)☃xxxxxxxxxx)
            .b(0, 0, 0, 255)
            .d();
         ☃xxxxxxxx.b((double)☃xxxxxxxxxxxxx, (double)☃xxxxxxxxxxxxxx, (double)☃xxxxxx)
            .a((double)☃xxxxxxxxxxxxxxx, (double)☃xxxxxxxxx)
            .b(255, 255, 255, 255)
            .d();
      }

      ☃xxxxxxx.b();
      bfl.o();
      bfl.j(7424);
      avc.b();
      bfl.F();
   }

   protected jy a(ug var1) {
      return k;
   }
}
