public class bax extends bbo {
   public bct[] a = new bct[5];

   public bax() {
      this.a[0] = new bct(this, 0, 8);
      this.a[1] = new bct(this, 0, 0);
      this.a[2] = new bct(this, 0, 0);
      this.a[3] = new bct(this, 0, 0);
      this.a[4] = new bct(this, 0, 0);
      int ☃ = 24;
      int ☃x = 6;
      int ☃xx = 20;
      int ☃xxx = 4;
      this.a[0].a(-☃ / 2, -☃xx / 2 + 2, -3.0F, ☃, ☃xx - 4, 4, 0.0F);
      this.a[0].a(0.0F, ☃xxx, 0.0F);
      this.a[1].a(-☃ / 2 + 2, -☃x - 1, -1.0F, ☃ - 4, ☃x, 2, 0.0F);
      this.a[1].a(-☃ / 2 + 1, ☃xxx, 0.0F);
      this.a[2].a(-☃ / 2 + 2, -☃x - 1, -1.0F, ☃ - 4, ☃x, 2, 0.0F);
      this.a[2].a(☃ / 2 - 1, ☃xxx, 0.0F);
      this.a[3].a(-☃ / 2 + 2, -☃x - 1, -1.0F, ☃ - 4, ☃x, 2, 0.0F);
      this.a[3].a(0.0F, ☃xxx, -☃xx / 2 + 1);
      this.a[4].a(-☃ / 2 + 2, -☃x - 1, -1.0F, ☃ - 4, ☃x, 2, 0.0F);
      this.a[4].a(0.0F, ☃xxx, ☃xx / 2 - 1);
      this.a[0].f = (float) (Math.PI / 2);
      this.a[1].g = (float) (Math.PI * 3.0 / 2.0);
      this.a[2].g = (float) (Math.PI / 2);
      this.a[3].g = (float) Math.PI;
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      for (int ☃ = 0; ☃ < 5; ☃++) {
         this.a[☃].a(☃);
      }
   }
}
