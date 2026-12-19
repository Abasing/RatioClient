public class bcf extends bbo {
   bct a;
   bct[] b = new bct[8];

   public bcf() {
      int snowman = -16;
      this.a = new bct(this, 0, 0);
      this.a.a(-6.0F, -8.0F, -6.0F, 12, 16, 12);
      this.a.d += 24 + snowman;

      for (int snowmanx = 0; snowmanx < this.b.length; snowmanx++) {
         this.b[snowmanx] = new bct(this, 48, 0);
         double snowmanxx = snowmanx * Math.PI * 2.0 / this.b.length;
         float snowmanxxx = (float)Math.cos(snowmanxx) * 5.0F;
         float snowmanxxxx = (float)Math.sin(snowmanxx) * 5.0F;
         this.b[snowmanx].a(-1.0F, 0.0F, -1.0F, 2, 18, 2);
         this.b[snowmanx].c = snowmanxxx;
         this.b[snowmanx].e = snowmanxxxx;
         this.b[snowmanx].d = 31 + snowman;
         snowmanxx = snowmanx * Math.PI * -2.0 / this.b.length + (Math.PI / 2);
         this.b[snowmanx].g = (float)snowmanxx;
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (bct snowman : this.b) {
         snowman.f = snowman;
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a.a(snowman);

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman].a(snowman);
      }
   }
}
