public class awk {
   private static final jy a = new jy("textures/gui/stream_indicator.png");
   private final ave b;
   private float c = 1.0F;
   private int d = 1;

   public awk(ave var1) {
      this.b = snowman;
   }

   public void a(int var1, int var2) {
      if (this.b.Y().k()) {
         bfl.l();
         int snowman = this.b.Y().x();
         if (snowman > 0) {
            String snowmanx = "" + snowman;
            int snowmanxx = this.b.k.a(snowmanx);
            int snowmanxxx = 20;
            int snowmanxxxx = snowman - snowmanxx - 1;
            int snowmanxxxxx = snowman + 20 - 1;
            int snowmanxxxxxx = snowman + 20 + this.b.k.a - 1;
            bfl.x();
            bfx snowmanxxxxxxx = bfx.a();
            bfd snowmanxxxxxxxx = snowmanxxxxxxx.c();
            bfl.c(0.0F, 0.0F, 0.0F, (0.65F + 0.35000002F * this.c) / 2.0F);
            snowmanxxxxxxxx.a(7, bms.e);
            snowmanxxxxxxxx.b((double)snowmanxxxx, (double)snowmanxxxxxx, 0.0).d();
            snowmanxxxxxxxx.b((double)snowman, (double)snowmanxxxxxx, 0.0).d();
            snowmanxxxxxxxx.b((double)snowman, (double)snowmanxxxxx, 0.0).d();
            snowmanxxxxxxxx.b((double)snowmanxxxx, (double)snowmanxxxxx, 0.0).d();
            snowmanxxxxxxx.b();
            bfl.w();
            this.b.k.a(snowmanx, snowman - snowmanxx, snowman + 20, 16777215);
         }

         this.a(snowman, snowman, this.b(), 0);
         this.a(snowman, snowman, this.c(), 17);
      }
   }

   private void a(int var1, int var2, int var3, int var4) {
      bfl.c(1.0F, 1.0F, 1.0F, 0.65F + 0.35000002F * this.c);
      this.b.P().a(a);
      float snowman = 150.0F;
      float snowmanx = 0.0F;
      float snowmanxx = snowman * 0.015625F;
      float snowmanxxx = 1.0F;
      float snowmanxxxx = (snowman + 16) * 0.015625F;
      bfx snowmanxxxxx = bfx.a();
      bfd snowmanxxxxxx = snowmanxxxxx.c();
      snowmanxxxxxx.a(7, bms.g);
      snowmanxxxxxx.b((double)(snowman - 16 - snowman), (double)(snowman + 16), (double)snowman).a((double)snowmanx, (double)snowmanxxxx).d();
      snowmanxxxxxx.b((double)(snowman - snowman), (double)(snowman + 16), (double)snowman).a((double)snowmanxxx, (double)snowmanxxxx).d();
      snowmanxxxxxx.b((double)(snowman - snowman), (double)(snowman + 0), (double)snowman).a((double)snowmanxxx, (double)snowmanxx).d();
      snowmanxxxxxx.b((double)(snowman - 16 - snowman), (double)(snowman + 0), (double)snowman).a((double)snowmanx, (double)snowmanxx).d();
      snowmanxxxxx.b();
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
