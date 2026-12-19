public class bbl extends bbo {
   bct[] a = new bct[8];
   bct b;

   public bbl() {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         int ☃x = 0;
         int ☃xx = ☃;
         if (☃ == 2) {
            ☃x = 24;
            ☃xx = 10;
         } else if (☃ == 3) {
            ☃x = 24;
            ☃xx = 19;
         }

         this.a[☃] = new bct(this, ☃x, ☃xx);
         this.a[☃].a(-4.0F, 16 + ☃, -4.0F, 8, 1, 8);
      }

      this.b = new bct(this, 0, 16);
      this.b.a(-2.0F, 18.0F, -2.0F, 4, 4, 4);
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      vu ☃ = (vu)☃;
      float ☃x = ☃.c + (☃.b - ☃.c) * ☃;
      if (☃x < 0.0F) {
         ☃x = 0.0F;
      }

      for (int ☃xx = 0; ☃xx < this.a.length; ☃xx++) {
         this.a[☃xx].d = -(4 - ☃xx) * ☃x * 1.7F;
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.b.a(☃);

      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃].a(☃);
      }
   }
}
