public class bax extends bbo {
   public bct[] a = new bct[5];

   public bax() {
      this.a[0] = new bct(this, 0, 8);
      this.a[1] = new bct(this, 0, 0);
      this.a[2] = new bct(this, 0, 0);
      this.a[3] = new bct(this, 0, 0);
      this.a[4] = new bct(this, 0, 0);
      int snowman = 24;
      int snowmanx = 6;
      int snowmanxx = 20;
      int snowmanxxx = 4;
      this.a[0].a(-snowman / 2, -snowmanxx / 2 + 2, -3.0F, snowman, snowmanxx - 4, 4, 0.0F);
      this.a[0].a(0.0F, snowmanxxx, 0.0F);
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
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      for (int snowman = 0; snowman < 5; snowman++) {
         this.a[snowman].a(snowman);
      }
   }
}
