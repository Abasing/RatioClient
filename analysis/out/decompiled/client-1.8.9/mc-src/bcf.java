public class bcf extends bbo {
   bct a;
   bct[] b = new bct[8];

   public bcf() {
      int ☃ = -16;
      this.a = new bct(this, 0, 0);
      this.a.a(-6.0F, -8.0F, -6.0F, 12, 16, 12);
      this.a.d += 24 + ☃;

      for (int ☃x = 0; ☃x < this.b.length; ☃x++) {
         this.b[☃x] = new bct(this, 48, 0);
         double ☃xx = ☃x * Math.PI * 2.0 / this.b.length;
         float ☃xxx = (float)Math.cos(☃xx) * 5.0F;
         float ☃xxxx = (float)Math.sin(☃xx) * 5.0F;
         this.b[☃x].a(-1.0F, 0.0F, -1.0F, 2, 18, 2);
         this.b[☃x].c = ☃xxx;
         this.b[☃x].e = ☃xxxx;
         this.b[☃x].d = 31 + ☃;
         ☃xx = ☃x * Math.PI * -2.0 / this.b.length + (Math.PI / 2);
         this.b[☃x].g = (float)☃xx;
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (bct ☃ : this.b) {
         ☃.f = ☃;
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.a.a(☃);

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃].a(☃);
      }
   }
}
