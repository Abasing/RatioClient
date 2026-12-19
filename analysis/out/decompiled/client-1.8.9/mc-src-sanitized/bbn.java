public class bbn extends bbo {
   public bct[] a = new bct[7];

   public bbn() {
      this.a[0] = new bct(this, 0, 10);
      this.a[1] = new bct(this, 0, 0);
      this.a[2] = new bct(this, 0, 0);
      this.a[3] = new bct(this, 0, 0);
      this.a[4] = new bct(this, 0, 0);
      this.a[5] = new bct(this, 44, 10);
      int snowman = 20;
      int snowmanx = 8;
      int snowmanxx = 16;
      int snowmanxxx = 4;
      this.a[0].a(-snowman / 2, -snowmanxx / 2, -1.0F, snowman, snowmanxx, 2, 0.0F);
      this.a[0].a(0.0F, snowmanxxx, 0.0F);
      this.a[5].a(-snowman / 2 + 1, -snowmanxx / 2 + 1, -1.0F, snowman - 2, snowmanxx - 2, 1, 0.0F);
      this.a[5].a(0.0F, snowmanxxx, 0.0F);
      this.a[1].a(-snowman / 2 + 2, -snowmanx - 1, -1.0F, snowman - 4, snowmanx, 2, 0.0F);
      this.a[1].a(-snowman / 2 + 1, snowmanxxx, 0.0F);
      this.a[2].a(-snowman / 2 + 2, -snowmanx - 1, -1.0F, snowman - 4, snowmanx, 2, 0.0F);
      this.a[2].a(snowman / 2 - 1, snowmanxxx, 0.0F);
      this.a[3].a(-snowman / 2 + 2, -snowmanx - 1, -1.0F, snowman - 4, snowmanx, 2, 0.0F);
      this.a[3].a(0.0F, snowmanxxx, -snowmanxx / 2 + 1);
      this.a[4].a(-snowman / 2 + 2, -snowmanx - 1, -1.0F, snowman - 4, snowmanx, 2, 0.0F);
      this.a[4].a(0.0F, snowmanxxx, snowmanxx / 2 - 1);
      this.a[0].f = (float) (Math.PI / 2);
      this.a[1].g = (float) (Math.PI * 3.0 / 2.0);
      this.a[2].g = (float) (Math.PI / 2);
      this.a[3].g = (float) Math.PI;
      this.a[5].f = (float) (-Math.PI / 2);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a[5].d = 4.0F - snowman;

      for (int snowman = 0; snowman < 6; snowman++) {
         this.a[snowman].a(snowman);
      }
   }
}
