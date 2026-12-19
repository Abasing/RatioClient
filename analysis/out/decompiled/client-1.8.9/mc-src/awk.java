public class awk {
   private static final jy a = new jy("textures/gui/stream_indicator.png");
   private final ave b;
   private float c = 1.0F;
   private int d = 1;

   public awk(ave var1) {
      this.b = ☃;
   }

   public void a(int var1, int var2) {
      if (this.b.Y().k()) {
         bfl.l();
         int ☃ = this.b.Y().x();
         if (☃ > 0) {
            String ☃x = "" + ☃;
            int ☃xx = this.b.k.a(☃x);
            int ☃xxx = 20;
            int ☃xxxx = ☃ - ☃xx - 1;
            int ☃xxxxx = ☃ + 20 - 1;
            int ☃xxxxxx = ☃ + 20 + this.b.k.a - 1;
            bfl.x();
            bfx ☃xxxxxxx = bfx.a();
            bfd ☃xxxxxxxx = ☃xxxxxxx.c();
            bfl.c(0.0F, 0.0F, 0.0F, (0.65F + 0.35000002F * this.c) / 2.0F);
            ☃xxxxxxxx.a(7, bms.e);
            ☃xxxxxxxx.b((double)☃xxxx, (double)☃xxxxxx, 0.0).d();
            ☃xxxxxxxx.b((double)☃, (double)☃xxxxxx, 0.0).d();
            ☃xxxxxxxx.b((double)☃, (double)☃xxxxx, 0.0).d();
            ☃xxxxxxxx.b((double)☃xxxx, (double)☃xxxxx, 0.0).d();
            ☃xxxxxxx.b();
            bfl.w();
            this.b.k.a(☃x, ☃ - ☃xx, ☃ + 20, 16777215);
         }

         this.a(☃, ☃, this.b(), 0);
         this.a(☃, ☃, this.c(), 17);
      }
   }

   private void a(int var1, int var2, int var3, int var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 0.65F + 0.35000002F * this.c);
      this.b.P().a(a);
      float ☃ = 150.0F;
      float ☃x = 0.0F;
      float ☃xx = ☃ * 0.015625F;
      float ☃xxx = 1.0F;
      float ☃xxxx = (☃ + 16) * 0.015625F;
      bfx ☃xxxxx = bfx.a();
      bfd ☃xxxxxx = ☃xxxxx.c();
      ☃xxxxxx.a(7, bms.g);
      ☃xxxxxx.b((double)(☃ - 16 - ☃), (double)(☃ + 16), (double)☃).a((double)☃x, (double)☃xxxx).d();
      ☃xxxxxx.b((double)(☃ - ☃), (double)(☃ + 16), (double)☃).a((double)☃xxx, (double)☃xxxx).d();
      ☃xxxxxx.b((double)(☃ - ☃), (double)(☃ + 0), (double)☃).a((double)☃xxx, (double)☃xx).d();
      ☃xxxxxx.b((double)(☃ - 16 - ☃), (double)(☃ + 0), (double)☃).a((double)☃x, (double)☃xx).d();
      ☃xxxxx.b();
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private int b() {
      return this.b.Y().l() ? 16 : 0;
   }

   private int c() {
      return this.b.Y().D() ? 48 : 32;
   }

   public void a() {
      if (this.b.Y().k()) {
         this.c = this.c + 0.025F * this.d;
         if (this.c < 0.0F) {
            this.d *= -1;
            this.c = 0.0F;
         } else if (this.c > 1.0F) {
            this.d *= -1;
            this.c = 1.0F;
         }
      } else {
         this.c = 1.0F;
         this.d = 1;
      }
   }
}
